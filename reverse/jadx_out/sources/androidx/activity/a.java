package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import defpackage.a60;
import defpackage.bh0;
import defpackage.bk;
import defpackage.d60;
import defpackage.dd0;
import defpackage.e2;
import defpackage.ed0;
import defpackage.ef0;
import defpackage.f60;
import defpackage.fh;
import defpackage.ga1;
import defpackage.gh;
import defpackage.h51;
import defpackage.hh;
import defpackage.i51;
import defpackage.ih;
import defpackage.ik;
import defpackage.j4;
import defpackage.jh;
import defpackage.k2;
import defpackage.kh;
import defpackage.lh;
import defpackage.m2;
import defpackage.nr0;
import defpackage.p4;
import defpackage.pg;
import defpackage.q00;
import defpackage.qp0;
import defpackage.qx;
import defpackage.qy;
import defpackage.ry;
import defpackage.s7;
import defpackage.sn0;
import defpackage.sp0;
import defpackage.tr0;
import defpackage.vs;
import defpackage.ym;
import defpackage.z50;
import defpackage.z8;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class a extends lh implements i51, q00, tr0 {
    public final ik e = new ik();
    public final ga1 f;
    public final androidx.lifecycle.a g;
    public final qy h;
    public h51 i;
    public b j;
    public final kh k;
    public final qy l;
    public final AtomicInteger m;
    public final hh n;
    public final CopyOnWriteArrayList o;
    public final CopyOnWriteArrayList p;
    public final CopyOnWriteArrayList q;
    public final CopyOnWriteArrayList r;
    public final CopyOnWriteArrayList s;
    public boolean t;
    public boolean u;

    public a() {
        final j4 j4Var = (j4) this;
        this.f = new ga1(new e2(3, j4Var));
        androidx.lifecycle.a aVar = new androidx.lifecycle.a(this);
        this.g = aVar;
        qy qyVar = new qy(this);
        this.h = qyVar;
        this.j = null;
        kh khVar = new kh(j4Var);
        this.k = khVar;
        this.l = new qy(khVar, new pg(1, j4Var));
        this.m = new AtomicInteger();
        this.n = new hh(j4Var);
        this.o = new CopyOnWriteArrayList();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        this.r = new CopyOnWriteArrayList();
        this.s = new CopyOnWriteArrayList();
        this.t = false;
        this.u = false;
        aVar.a(new d60() { // from class: androidx.activity.ComponentActivity$2
            @Override // defpackage.d60
            public final void c(f60 f60Var, z50 z50Var) {
                if (z50Var == z50.ON_STOP) {
                    Window window = j4Var.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        aVar.a(new d60() { // from class: androidx.activity.ComponentActivity$3
            @Override // defpackage.d60
            public final void c(f60 f60Var, z50 z50Var) {
                if (z50Var == z50.ON_DESTROY) {
                    j4Var.e.b = null;
                    if (!j4Var.isChangingConfigurations()) {
                        j4Var.d().a();
                    }
                    kh khVar2 = j4Var.k;
                    j4 j4Var2 = khVar2.g;
                    j4Var2.getWindow().getDecorView().removeCallbacks(khVar2);
                    j4Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(khVar2);
                }
            }
        });
        aVar.a(new d60() { // from class: androidx.activity.ComponentActivity$4
            @Override // defpackage.d60
            public final void c(f60 f60Var, z50 z50Var) {
                j4 j4Var2 = j4Var;
                if (j4Var2.i == null) {
                    jh jhVar = (jh) j4Var2.getLastNonConfigurationInstance();
                    if (jhVar != null) {
                        j4Var2.i = jhVar.a;
                    }
                    if (j4Var2.i == null) {
                        j4Var2.i = new h51();
                    }
                }
                j4Var2.g.f(this);
            }
        });
        qyVar.a();
        nr0.a(this);
        ((p4) qyVar.c).e("android:support:activity-result", new fh(0, j4Var));
        h(new gh(j4Var, 0));
    }

    @Override // defpackage.tr0
    public final p4 a() {
        return (p4) this.h.c;
    }

    @Override // defpackage.q00
    public final ed0 c() {
        ed0 ed0Var = new ed0();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = ed0Var.a;
        if (application != null) {
            linkedHashMap.put(vs.r, getApplication());
        }
        linkedHashMap.put(nr0.a, this);
        linkedHashMap.put(nr0.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(nr0.c, getIntent().getExtras());
        }
        return ed0Var;
    }

    @Override // defpackage.i51
    public final h51 d() {
        if (getApplication() == null) {
            s7.q("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this.i == null) {
            jh jhVar = (jh) getLastNonConfigurationInstance();
            if (jhVar != null) {
                this.i = jhVar.a;
            }
            if (this.i == null) {
                this.i = new h51();
            }
        }
        return this.i;
    }

    @Override // defpackage.f60
    public final androidx.lifecycle.a e() {
        return this.g;
    }

    public final void g(bk bkVar) {
        this.o.add(bkVar);
    }

    public final void h(ef0 ef0Var) {
        ik ikVar = this.e;
        ikVar.getClass();
        if (ikVar.b != null) {
            ef0Var.a();
        }
        ikVar.a.add(ef0Var);
    }

    public final b i() {
        if (this.j == null) {
            this.j = new b(new z8(2, this));
            this.g.a(new d60() { // from class: androidx.activity.ComponentActivity$6
                @Override // defpackage.d60
                public final void c(f60 f60Var, z50 z50Var) {
                    if (z50Var != z50.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    b bVar = this.d.j;
                    OnBackInvokedDispatcher onBackInvokedDispatcherA = ih.a((a) f60Var);
                    bVar.getClass();
                    onBackInvokedDispatcherA.getClass();
                    bVar.e = onBackInvokedDispatcherA;
                    bVar.c(bVar.g);
                }
            });
        }
        return this.j;
    }

    public final m2 j(k2 k2Var, sn0 sn0Var) {
        return this.n.c("activity_rq#" + this.m.getAndIncrement(), this, sn0Var, k2Var);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.n.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        i().b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((bk) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.lh, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.h.b(bundle);
        ik ikVar = this.e;
        ikVar.getClass();
        ikVar.b = this;
        Iterator it = ikVar.a.iterator();
        while (it.hasNext()) {
            ((ef0) it.next()).a();
        }
        super.onCreate(bundle);
        int i = sp0.e;
        qp0.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f.b).iterator();
        while (it.hasNext()) {
            ((qx) it.next()).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f.b).iterator();
            while (it.hasNext()) {
                if (((qx) it.next()).a.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.t = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.t = false;
            Iterator it = this.r.iterator();
            while (it.hasNext()) {
                bk bkVar = (bk) it.next();
                configuration.getClass();
                bkVar.accept(new dd0(z));
            }
        } catch (Throwable th) {
            this.t = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((bk) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f.b).iterator();
        while (it.hasNext()) {
            ((qx) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.u = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.u = false;
            Iterator it = this.s.iterator();
            while (it.hasNext()) {
                bk bkVar = (bk) it.next();
                configuration.getClass();
                bkVar.accept(new bh0(z));
            }
        } catch (Throwable th) {
            this.u = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f.b).iterator();
        while (it.hasNext()) {
            ((qx) it.next()).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.n.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        jh jhVar;
        h51 h51Var = this.i;
        if (h51Var == null && (jhVar = (jh) getLastNonConfigurationInstance()) != null) {
            h51Var = jhVar.a;
        }
        if (h51Var == null) {
            return null;
        }
        jh jhVar2 = new jh();
        jhVar2.a = h51Var;
        return jhVar2;
    }

    @Override // defpackage.lh, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.a aVar = this.g;
        if (aVar != null) {
            aVar.c("setCurrentState");
            aVar.e(a60.f);
        }
        super.onSaveInstanceState(bundle);
        this.h.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((bk) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (ym.w()) {
                Trace.beginSection(ym.O("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            qy qyVar = this.l;
            synchronized (qyVar.b) {
                try {
                    qyVar.a = true;
                    ArrayList arrayList = (ArrayList) qyVar.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ry) obj).b();
                    }
                    ((ArrayList) qyVar.c).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        kh khVar = this.k;
        if (!khVar.f) {
            khVar.f = true;
            decorView6.getViewTreeObserver().addOnDrawListener(khVar);
        }
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.t) {
            return;
        }
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            ((bk) it.next()).accept(new dd0(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.u) {
            return;
        }
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((bk) it.next()).accept(new bh0(z));
        }
    }
}
