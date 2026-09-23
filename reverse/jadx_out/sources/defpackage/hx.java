package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.a;
import androidx.lifecycle.b;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class hx implements ComponentCallbacks, View.OnCreateContextMenuListener, f60, i51, q00, tr0 {
    public static final Object V = new Object();
    public String A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean F;
    public ViewGroup G;
    public View H;
    public boolean I;
    public gx K;
    public boolean L;
    public boolean M;
    public String N;
    public a P;
    public gy Q;
    public qy S;
    public final ArrayList T;
    public final ex U;
    public Bundle e;
    public SparseArray f;
    public Bundle g;
    public Bundle i;
    public hx j;
    public int l;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public wx u;
    public jx v;
    public hx x;
    public int y;
    public int z;
    public int d = -1;
    public String h = UUID.randomUUID().toString();
    public String k = null;
    public Boolean m = null;
    public wx w = new wx();
    public final boolean E = true;
    public boolean J = true;
    public a60 O = a60.h;
    public final b R = new b();

    public hx() {
        new AtomicInteger();
        this.T = new ArrayList();
        this.U = new ex(this);
        k();
    }

    public void A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.w.L();
        this.s = true;
        this.Q = new gy(this, d());
        View viewS = s(layoutInflater, viewGroup);
        this.H = viewS;
        gy gyVar = this.Q;
        if (viewS == null) {
            if (gyVar.f == null) {
                this.Q = null;
                return;
            } else {
                s7.q("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        gyVar.f();
        View view = this.H;
        gy gyVar2 = this.Q;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, gyVar2);
        View view2 = this.H;
        gy gyVar3 = this.Q;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, gyVar3);
        View view3 = this.H;
        gy gyVar4 = this.Q;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, gyVar4);
        this.R.f(this.Q);
    }

    public final Context B() {
        Context contextH = h();
        if (contextH != null) {
            return contextH;
        }
        s7.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final View C() {
        View view = this.H;
        if (view != null) {
            return view;
        }
        s7.f(this, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        return null;
    }

    public final void D(int i, int i2, int i3, int i4) {
        if (this.K == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().b = i;
        f().c = i2;
        f().d = i3;
        f().e = i4;
    }

    public final void E(Bundle bundle) {
        wx wxVar = this.u;
        if (wxVar == null || !(wxVar.E || wxVar.F)) {
            this.i = bundle;
        } else {
            s7.q("Fragment already added and state has been saved");
        }
    }

    @Override // defpackage.tr0
    public final p4 a() {
        return (p4) this.S.c;
    }

    public c b() {
        return new fx(this);
    }

    @Override // defpackage.q00
    public final ed0 c() {
        Application application;
        Context applicationContext = B().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && wx.F(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + B().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ed0 ed0Var = new ed0();
        LinkedHashMap linkedHashMap = ed0Var.a;
        if (application != null) {
            linkedHashMap.put(vs.r, application);
        }
        linkedHashMap.put(nr0.a, this);
        linkedHashMap.put(nr0.b, this);
        Bundle bundle = this.i;
        if (bundle != null) {
            linkedHashMap.put(nr0.c, bundle);
        }
        return ed0Var;
    }

    @Override // defpackage.i51
    public final h51 d() {
        if (this.u == null) {
            s7.q("Can't access ViewModels from detached fragment");
            return null;
        }
        if (i() == 1) {
            s7.q("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.u.L.e;
        h51 h51Var = (h51) map.get(this.h);
        if (h51Var != null) {
            return h51Var;
        }
        h51 h51Var2 = new h51();
        map.put(this.h, h51Var2);
        return h51Var2;
    }

    @Override // defpackage.f60
    public final a e() {
        return this.P;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final gx f() {
        if (this.K == null) {
            gx gxVar = new gx();
            Object obj = V;
            gxVar.g = obj;
            gxVar.h = obj;
            gxVar.i = obj;
            gxVar.j = 1.0f;
            gxVar.k = null;
            this.K = gxVar;
        }
        return this.K;
    }

    public final wx g() {
        if (this.v != null) {
            return this.w;
        }
        s7.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public final Context h() {
        jx jxVar = this.v;
        if (jxVar == null) {
            return null;
        }
        return jxVar.v;
    }

    public final int i() {
        a60 a60Var = this.O;
        return (a60Var == a60.e || this.x == null) ? a60Var.ordinal() : Math.min(a60Var.ordinal(), this.x.i());
    }

    public final wx j() {
        wx wxVar = this.u;
        if (wxVar != null) {
            return wxVar;
        }
        s7.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final void k() {
        this.P = new a(this);
        this.S = new qy(this);
        ArrayList arrayList = this.T;
        ex exVar = this.U;
        if (arrayList.contains(exVar)) {
            return;
        }
        if (this.d < 0) {
            arrayList.add(exVar);
            return;
        }
        hx hxVar = exVar.a;
        hxVar.S.a();
        nr0.a(hxVar);
    }

    public final void l() {
        k();
        this.N = this.h;
        this.h = UUID.randomUUID().toString();
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.t = 0;
        this.u = null;
        this.w = new wx();
        this.v = null;
        this.y = 0;
        this.z = 0;
        this.A = null;
        this.B = false;
        this.C = false;
    }

    public final boolean m() {
        if (this.B) {
            return true;
        }
        wx wxVar = this.u;
        if (wxVar != null) {
            hx hxVar = this.x;
            wxVar.getClass();
            if (hxVar == null ? false : hxVar.m()) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        return this.t > 0;
    }

    public void o() {
        this.F = true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.F = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        jx jxVar = this.v;
        j4 j4Var = jxVar == null ? null : jxVar.u;
        if (j4Var != null) {
            j4Var.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            s7.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.F = true;
    }

    public final void p(int i, int i2, Intent intent) {
        if (wx.F(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void q(Context context) {
        this.F = true;
        jx jxVar = this.v;
        if ((jxVar == null ? null : jxVar.u) != null) {
            this.F = true;
        }
    }

    public void r(Bundle bundle) {
        Parcelable parcelable;
        this.F = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.w.R(parcelable);
            wx wxVar = this.w;
            wxVar.E = false;
            wxVar.F = false;
            wxVar.L.h = false;
            wxVar.t(1);
        }
        wx wxVar2 = this.w;
        if (wxVar2.s >= 1) {
            return;
        }
        wxVar2.E = false;
        wxVar2.F = false;
        wxVar2.L.h = false;
        wxVar2.t(1);
    }

    public View s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void t() {
        this.F = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.h);
        if (this.y != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.y));
        }
        if (this.A != null) {
            sb.append(" tag=");
            sb.append(this.A);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.F = true;
    }

    public LayoutInflater v(Bundle bundle) {
        jx jxVar = this.v;
        if (jxVar == null) {
            s7.q("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        j4 j4Var = jxVar.y;
        LayoutInflater layoutInflaterCloneInContext = j4Var.getLayoutInflater().cloneInContext(j4Var);
        layoutInflaterCloneInContext.setFactory2(this.w.f);
        return layoutInflaterCloneInContext;
    }

    public abstract void w(Bundle bundle);

    public void x() {
        this.F = true;
    }

    public void y() {
        this.F = true;
    }

    public void z(Bundle bundle) {
        this.F = true;
    }
}
