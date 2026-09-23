package defpackage;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class j4 extends a implements m4 {
    public j5 A;
    public boolean x;
    public boolean y;
    public final g81 v = new g81(19, new jx(this));
    public final androidx.lifecycle.a w = new androidx.lifecycle.a(this);
    public boolean z = true;

    public j4() {
        ((p4) this.h.c).e("android:support:lifecycle", new fh(1, this));
        final int i = 0;
        g(new bk(this) { // from class: ix
            public final /* synthetic */ j4 b;

            {
                this.b = this;
            }

            @Override // defpackage.bk
            public final void accept(Object obj) {
                int i2 = i;
                j4 j4Var = this.b;
                switch (i2) {
                    case 0:
                        j4Var.v.y();
                        break;
                    default:
                        j4Var.v.y();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.q.add(new bk(this) { // from class: ix
            public final /* synthetic */ j4 b;

            {
                this.b = this;
            }

            @Override // defpackage.bk
            public final void accept(Object obj) {
                int i22 = i2;
                j4 j4Var = this.b;
                switch (i22) {
                    case 0:
                        j4Var.v.y();
                        break;
                    default:
                        j4Var.v.y();
                        break;
                }
            }
        });
        h(new gh(this, 1));
        ((p4) this.h.c).e("androidx:appcompat", new h4(this));
        h(new i4(this));
    }

    public static boolean m(wx wxVar) {
        boolean zM = false;
        for (hx hxVar : wxVar.c.k()) {
            if (hxVar != null) {
                jx jxVar = hxVar.v;
                if ((jxVar == null ? null : jxVar.y) != null) {
                    zM |= m(hxVar.g());
                }
                gy gyVar = hxVar.Q;
                a60 a60Var = a60.f;
                a60 a60Var2 = a60.g;
                if (gyVar != null) {
                    gyVar.f();
                    if (gyVar.f.d.compareTo(a60Var2) >= 0) {
                        androidx.lifecycle.a aVar = hxVar.Q.f;
                        aVar.c("setCurrentState");
                        aVar.e(a60Var);
                        zM = true;
                    }
                }
                if (hxVar.P.d.compareTo(a60Var2) >= 0) {
                    androidx.lifecycle.a aVar2 = hxVar.P;
                    aVar2.c("setCurrentState");
                    aVar2.e(a60Var);
                    zM = true;
                }
            }
        }
        return zM;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        l();
        j5 j5Var = (j5) k();
        j5Var.v();
        ((ViewGroup) j5Var.C.findViewById(R.id.content)).addView(view, layoutParams);
        j5Var.p.a(j5Var.o.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachBaseContext(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4.attachBaseContext(android.content.Context):void");
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ((j5) k()).z();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // defpackage.lh, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        keyEvent.getKeyCode();
        ((j5) k()).z();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.lang.String r8, java.io.FileDescriptor r9, java.io.PrintWriter r10, java.lang.String[] r11) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        j5 j5Var = (j5) k();
        j5Var.v();
        return j5Var.o.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        j5 j5Var = (j5) k();
        if (j5Var.r == null) {
            j5Var.z();
            v81 v81Var = j5Var.q;
            j5Var.r = new fx0(v81Var != null ? v81Var.b() : j5Var.n);
        }
        return j5Var.r;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = u31.a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        j5 j5Var = (j5) k();
        if (j5Var.q != null) {
            j5Var.z();
            j5Var.q.getClass();
            j5Var.A(0);
        }
    }

    public final v4 k() {
        if (this.A == null) {
            js0 js0Var = v4.d;
            this.A = new j5(this, null, this, this);
        }
        return this.A;
    }

    public final void l() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(go.kiberportal.gojni.R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(go.kiberportal.gojni.R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(go.kiberportal.gojni.R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(go.kiberportal.gojni.R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    public final void n() {
        super.onDestroy();
        ((jx) this.v.e).x.k();
        this.w.d(z50.ON_DESTROY);
    }

    public final boolean o(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((jx) this.v.e).x.i();
        }
        return false;
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.v.y();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.a, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onConfigurationChanged(configuration);
        j5 j5Var = (j5) k();
        if (j5Var.H && j5Var.B) {
            j5Var.z();
            v81 v81Var = j5Var.q;
            if (v81Var != null) {
                v81Var.e(v81Var.a.getResources().getBoolean(go.kiberportal.gojni.R.bool.abc_action_bar_embed_tabs));
            }
        }
        m5 m5VarA = m5.a();
        Context context = j5Var.n;
        synchronized (m5VarA) {
            bq0 bq0Var = m5VarA.a;
            synchronized (bq0Var) {
                c90 c90Var = (c90) bq0Var.b.get(context);
                if (c90Var != null) {
                    c90Var.a();
                }
            }
        }
        j5Var.T = new Configuration(j5Var.n.getResources().getConfiguration());
        j5Var.m(false, false);
    }

    @Override // androidx.activity.a, defpackage.lh, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.w.d(z50.ON_CREATE);
        wx wxVar = ((jx) this.v.e).x;
        wxVar.E = false;
        wxVar.F = false;
        wxVar.L.h = false;
        wxVar.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((jx) this.v.e).x.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        n();
        k().d();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // androidx.activity.a, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intent intentR;
        if (!o(i, menuItem)) {
            j5 j5Var = (j5) k();
            j5Var.z();
            v81 v81Var = j5Var.q;
            if (menuItem.getItemId() != 16908332 || v81Var == null || (((h01) v81Var.e).b & 4) == 0 || (intentR = z11.r(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentR)) {
                navigateUpTo(intentR);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentR2 = z11.r(this);
            if (intentR2 == null) {
                intentR2 = z11.r(this);
            }
            if (intentR2 != null) {
                ComponentName component = intentR2.getComponent();
                if (component == null) {
                    component = intentR2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentS = z11.s(this, component);
                    while (intentS != null) {
                        arrayList.add(size, intentS);
                        intentS = z11.s(this, intentS.getComponent());
                    }
                    arrayList.add(intentR2);
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (arrayList.isEmpty()) {
                s7.q("No intents added to TaskStackBuilder; cannot startActivities");
                return false;
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.y = false;
        ((jx) this.v.e).x.t(5);
        this.w.d(z50.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onPostCreate(bundle);
        ((j5) k()).v();
    }

    @Override // android.app.Activity
    public final void onPostResume() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        p();
        j5 j5Var = (j5) k();
        j5Var.z();
        v81 v81Var = j5Var.q;
        if (v81Var != null) {
            v81Var.t = true;
        }
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.v.y();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        g81 g81Var = this.v;
        g81Var.y();
        super.onResume();
        this.y = true;
        ((jx) g81Var.e).x.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        q();
        ((j5) k()).m(true, false);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.v.y();
    }

    @Override // android.app.Activity
    public void onStop() {
        r();
        j5 j5Var = (j5) k();
        j5Var.z();
        v81 v81Var = j5Var.q;
        if (v81Var != null) {
            v81Var.t = false;
            m51 m51Var = v81Var.s;
            if (m51Var != null) {
                m51Var.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        k().l(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ((j5) k()).z();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final void p() {
        super.onPostResume();
        this.w.d(z50.ON_RESUME);
        wx wxVar = ((jx) this.v.e).x;
        wxVar.E = false;
        wxVar.F = false;
        wxVar.L.h = false;
        wxVar.t(7);
    }

    public final void q() {
        g81 g81Var = this.v;
        g81Var.y();
        jx jxVar = (jx) g81Var.e;
        super.onStart();
        this.z = false;
        if (!this.x) {
            this.x = true;
            wx wxVar = jxVar.x;
            wxVar.E = false;
            wxVar.F = false;
            wxVar.L.h = false;
            wxVar.t(4);
        }
        jxVar.x.y(true);
        this.w.d(z50.ON_START);
        wx wxVar2 = jxVar.x;
        wxVar2.E = false;
        wxVar2.F = false;
        wxVar2.L.h = false;
        wxVar2.t(5);
    }

    public final void r() {
        g81 g81Var;
        super.onStop();
        this.z = true;
        do {
            g81Var = this.v;
        } while (m(((jx) g81Var.e).x));
        wx wxVar = ((jx) g81Var.e).x;
        wxVar.F = true;
        wxVar.L.h = true;
        wxVar.t(4);
        this.w.d(z50.ON_STOP);
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        l();
        k().h(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((j5) k()).V = i;
    }

    @Override // androidx.activity.a, android.app.Activity
    public void setContentView(View view) {
        l();
        k().i(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        k().j(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((jx) this.v.e).x.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
