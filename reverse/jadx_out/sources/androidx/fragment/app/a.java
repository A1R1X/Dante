package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.a60;
import defpackage.ay;
import defpackage.c40;
import defpackage.c80;
import defpackage.cy;
import defpackage.d60;
import defpackage.dy;
import defpackage.ex;
import defpackage.ey;
import defpackage.f51;
import defpackage.f60;
import defpackage.fa1;
import defpackage.gg0;
import defpackage.gy;
import defpackage.h51;
import defpackage.hx;
import defpackage.j41;
import defpackage.jx;
import defpackage.nr0;
import defpackage.qv0;
import defpackage.rx;
import defpackage.s7;
import defpackage.sv0;
import defpackage.uc;
import defpackage.un;
import defpackage.vs;
import defpackage.vx0;
import defpackage.w41;
import defpackage.wl;
import defpackage.wx;
import defpackage.yx;
import defpackage.z50;
import defpackage.zx;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a {
    public final fa1 a;
    public final vx0 b;
    public final hx c;
    public boolean d = false;
    public int e = -1;

    public a(fa1 fa1Var, vx0 vx0Var, ClassLoader classLoader, rx rxVar, cy cyVar) {
        this.a = fa1Var;
        this.b = vx0Var;
        hx hxVarA = rxVar.a(cyVar.d);
        Bundle bundle = cyVar.m;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        hxVarA.E(bundle);
        hxVarA.h = cyVar.e;
        hxVarA.p = cyVar.f;
        hxVarA.r = true;
        hxVarA.y = cyVar.g;
        hxVarA.z = cyVar.h;
        hxVarA.A = cyVar.i;
        hxVarA.D = cyVar.j;
        hxVarA.o = cyVar.k;
        hxVarA.C = cyVar.l;
        hxVarA.B = cyVar.n;
        hxVarA.O = a60.values()[cyVar.o];
        Bundle bundle2 = cyVar.p;
        if (bundle2 != null) {
            hxVarA.e = bundle2;
        } else {
            hxVarA.e = new Bundle();
        }
        this.c = hxVarA;
        if (wx.F(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + hxVarA);
        }
    }

    public final void a() {
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + hxVar);
        }
        Bundle bundle = hxVar.e;
        hxVar.w.L();
        hxVar.d = 3;
        hxVar.F = false;
        hxVar.o();
        if (!hxVar.F) {
            s7.d(hxVar, " did not call through to super.onActivityCreated()");
            return;
        }
        if (wx.F(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + hxVar);
        }
        View view = hxVar.H;
        if (view != null) {
            Bundle bundle2 = hxVar.e;
            SparseArray<Parcelable> sparseArray = hxVar.f;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                hxVar.f = null;
            }
            if (hxVar.H != null) {
                hxVar.Q.g.b(hxVar.g);
                hxVar.g = null;
            }
            hxVar.F = false;
            hxVar.z(bundle2);
            if (!hxVar.F) {
                s7.d(hxVar, " did not call through to super.onViewStateRestored()");
                return;
            } else if (hxVar.H != null) {
                hxVar.Q.b(z50.ON_CREATE);
            }
        }
        hxVar.e = null;
        wx wxVar = hxVar.w;
        wxVar.E = false;
        wxVar.F = false;
        wxVar.L.h = false;
        wxVar.t(4);
        this.a.a(false);
    }

    public final void b() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.b.e;
        hx hxVar = this.c;
        ViewGroup viewGroup = hxVar.G;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(hxVar);
            int i = iIndexOf - 1;
            while (true) {
                if (i < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        hx hxVar2 = (hx) arrayList.get(iIndexOf);
                        if (hxVar2.G == viewGroup && (view = hxVar2.H) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    hx hxVar3 = (hx) arrayList.get(i);
                    if (hxVar3.G == viewGroup && (view2 = hxVar3.H) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i--;
                }
            }
        }
        hxVar.G.addView(hxVar.H, iIndexOfChild);
    }

    public final void c() {
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto ATTACHED: " + hxVar);
        }
        hx hxVar2 = hxVar.j;
        a aVar = null;
        vx0 vx0Var = this.b;
        if (hxVar2 != null) {
            a aVar2 = (a) ((HashMap) vx0Var.f).get(hxVar2.h);
            if (aVar2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(hxVar);
                hx hxVar3 = hxVar.j;
                sb.append(" declared target fragment ");
                sb.append(hxVar3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            hxVar.k = hxVar.j.h;
            hxVar.j = null;
            aVar = aVar2;
        } else {
            String str = hxVar.k;
            if (str != null && (aVar = (a) ((HashMap) vx0Var.f).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(hxVar);
                sb2.append(" declared target fragment ");
                s7.q(gg0.i(sb2, hxVar.k, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (aVar != null) {
            aVar.k();
        }
        wx wxVar = hxVar.u;
        hxVar.v = wxVar.t;
        hxVar.x = wxVar.v;
        fa1 fa1Var = this.a;
        fa1Var.g(false);
        ArrayList arrayList = hxVar.T;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hx hxVar4 = ((ex) obj).a;
            hxVar4.S.a();
            nr0.a(hxVar4);
        }
        arrayList.clear();
        hxVar.w.b(hxVar.v, hxVar.b(), hxVar);
        hxVar.d = 0;
        hxVar.F = false;
        hxVar.q(hxVar.v.v);
        if (!hxVar.F) {
            s7.d(hxVar, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = hxVar.u.m.iterator();
        while (it.hasNext()) {
            ((zx) it.next()).b();
        }
        wx wxVar2 = hxVar.w;
        wxVar2.E = false;
        wxVar2.F = false;
        wxVar2.L.h = false;
        wxVar2.t(0);
        fa1Var.b(false);
    }

    public final int d() {
        sv0 sv0Var;
        hx hxVar = this.c;
        if (hxVar.u == null) {
            return hxVar.d;
        }
        int iMin = this.e;
        int iOrdinal = hxVar.O.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (hxVar.p) {
            boolean z = hxVar.q;
            int i2 = this.e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = hxVar.H;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, hxVar.d) : Math.min(iMin, 1);
            }
        }
        if (!hxVar.n) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = hxVar.G;
        if (viewGroup != null) {
            un unVarF = un.f(viewGroup, hxVar.j().D());
            sv0 sv0VarD = unVarF.d(hxVar);
            int i3 = sv0VarD != null ? sv0VarD.b : 0;
            ArrayList arrayList = unVarF.c;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    sv0Var = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                sv0Var = (sv0) obj;
                hx hxVar2 = sv0Var.c;
                hxVar2.getClass();
                if (hxVar2 == hxVar && !sv0Var.f) {
                    break;
                }
            }
            i = (sv0Var == null || !(i3 == 0 || i3 == 1)) ? i3 : sv0Var.b;
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (hxVar.o) {
            iMin = hxVar.n() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (hxVar.I && hxVar.d < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (wx.F(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + hxVar);
        }
        return iMin;
    }

    public final void e() {
        Parcelable parcelable;
        boolean zF = wx.F(3);
        final hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto CREATED: " + hxVar);
        }
        boolean z = hxVar.M;
        Bundle bundle = hxVar.e;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                hxVar.w.R(parcelable);
                wx wxVar = hxVar.w;
                wxVar.E = false;
                wxVar.F = false;
                wxVar.L.h = false;
                wxVar.t(1);
            }
            hxVar.d = 1;
            return;
        }
        fa1 fa1Var = this.a;
        fa1Var.h(false);
        Bundle bundle2 = hxVar.e;
        hxVar.w.L();
        hxVar.d = 1;
        hxVar.F = false;
        hxVar.P.a(new d60() { // from class: androidx.fragment.app.Fragment$6
            @Override // defpackage.d60
            public final void c(f60 f60Var, z50 z50Var) {
                View view;
                if (z50Var != z50.ON_STOP || (view = hxVar.H) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        hxVar.S.b(bundle2);
        hxVar.r(bundle2);
        hxVar.M = true;
        if (!hxVar.F) {
            s7.d(hxVar, " did not call through to super.onCreate()");
        } else {
            hxVar.P.d(z50.ON_CREATE);
            fa1Var.c(false);
        }
    }

    public final void f() throws Resources.NotFoundException {
        String resourceName;
        hx hxVar = this.c;
        if (hxVar.p) {
            return;
        }
        if (wx.F(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + hxVar);
        }
        LayoutInflater layoutInflaterV = hxVar.v(hxVar.e);
        ViewGroup viewGroup = hxVar.G;
        if (viewGroup == null) {
            int i = hxVar.z;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + hxVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) hxVar.u.u.H(i);
                if (viewGroup == null) {
                    if (!hxVar.r) {
                        try {
                            resourceName = hxVar.B().getResources().getResourceName(hxVar.z);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(hxVar.z) + " (" + resourceName + ") for fragment " + hxVar);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    dy dyVar = ey.a;
                    ey.b(new ay(hxVar, "Attempting to add fragment " + hxVar + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    ey.a(hxVar).getClass();
                }
            }
        }
        hxVar.G = viewGroup;
        hxVar.A(layoutInflaterV, viewGroup, hxVar.e);
        View view = hxVar.H;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            hxVar.H.setTag(R.id.fragment_container_view_tag, hxVar);
            if (viewGroup != null) {
                b();
            }
            if (hxVar.B) {
                hxVar.H.setVisibility(8);
            }
            View view2 = hxVar.H;
            WeakHashMap weakHashMap = w41.a;
            boolean zIsAttachedToWindow = view2.isAttachedToWindow();
            View view3 = hxVar.H;
            if (zIsAttachedToWindow) {
                j41.c(view3);
            } else {
                view3.addOnAttachStateChangeListener(new uc(2, view3));
            }
            hxVar.w.t(2);
            this.a.m(false);
            int visibility = hxVar.H.getVisibility();
            hxVar.f().j = hxVar.H.getAlpha();
            if (hxVar.G != null && visibility == 0) {
                View viewFindFocus = hxVar.H.findFocus();
                if (viewFindFocus != null) {
                    hxVar.f().k = viewFindFocus;
                    if (wx.F(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + hxVar);
                    }
                }
                hxVar.H.setAlpha(0.0f);
            }
        }
        hxVar.d = 2;
    }

    public final void g() {
        boolean z;
        hx hxVarE;
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom CREATED: " + hxVar);
        }
        int i = 0;
        boolean z2 = hxVar.o && !hxVar.n();
        vx0 vx0Var = this.b;
        if (z2) {
        }
        if (!z2) {
            yx yxVar = (yx) vx0Var.h;
            if (!((yxVar.c.containsKey(hxVar.h) && yxVar.f) ? yxVar.g : true)) {
                String str = hxVar.k;
                if (str != null && (hxVarE = vx0Var.e(str)) != null && hxVarE.D) {
                    hxVar.j = hxVarE;
                }
                hxVar.d = 0;
                return;
            }
        }
        jx jxVar = hxVar.v;
        if (jxVar != null) {
            z = ((yx) vx0Var.h).g;
        } else {
            z = jxVar.v != null ? !r5.isChangingConfigurations() : true;
        }
        if (z2 || z) {
            ((yx) vx0Var.h).b(hxVar);
        }
        hxVar.w.k();
        hxVar.P.d(z50.ON_DESTROY);
        hxVar.d = 0;
        hxVar.M = false;
        hxVar.F = true;
        this.a.d(false);
        ArrayList arrayListI = vx0Var.i();
        int size = arrayListI.size();
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            a aVar = (a) obj;
            if (aVar != null) {
                hx hxVar2 = aVar.c;
                if (hxVar.h.equals(hxVar2.k)) {
                    hxVar2.j = hxVar;
                    hxVar2.k = null;
                }
            }
        }
        String str2 = hxVar.k;
        if (str2 != null) {
            hxVar.j = vx0Var.e(str2);
        }
        vx0Var.o(this);
    }

    public final void h() {
        c80 c80Var;
        View view;
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + hxVar);
        }
        ViewGroup viewGroup = hxVar.G;
        if (viewGroup != null && (view = hxVar.H) != null) {
            viewGroup.removeView(view);
        }
        hxVar.w.t(1);
        if (hxVar.H != null) {
            gy gyVar = hxVar.Q;
            gyVar.f();
            if (gyVar.f.d.compareTo(a60.f) >= 0) {
                hxVar.Q.b(z50.ON_DESTROY);
            }
        }
        hxVar.d = 1;
        hxVar.F = false;
        hxVar.t();
        if (!hxVar.F) {
            s7.d(hxVar, " did not call through to super.onDestroyView()");
            return;
        }
        h51 h51VarD = hxVar.d();
        h51VarD.getClass();
        wl wlVar = wl.b;
        wlVar.getClass();
        String canonicalName = c80.class.getCanonicalName();
        if (canonicalName == null) {
            s7.h("Local and anonymous classes can not be ViewModels");
            return;
        }
        String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
        LinkedHashMap linkedHashMap = h51VarD.a;
        f51 f51Var = (f51) linkedHashMap.get(strConcat);
        if (c80.class.isInstance(f51Var)) {
            f51Var.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(wlVar.a);
            linkedHashMap2.put(vs.s, strConcat);
            try {
                c80Var = new c80();
            } catch (AbstractMethodError unused) {
                c80Var = new c80();
            }
            f51Var = c80Var;
            f51 f51Var2 = (f51) linkedHashMap.put(strConcat, f51Var);
            if (f51Var2 != null) {
                f51Var2.a();
            }
        }
        qv0 qv0Var = ((c80) f51Var).c;
        if (qv0Var.f > 0) {
            qv0Var.e[0].getClass();
            s7.m();
            return;
        }
        hxVar.s = false;
        this.a.n(false);
        hxVar.G = null;
        hxVar.H = null;
        hxVar.Q = null;
        hxVar.R.f(null);
        hxVar.q = false;
    }

    public final void i() {
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + hxVar);
        }
        hxVar.d = -1;
        hxVar.F = false;
        hxVar.u();
        if (!hxVar.F) {
            s7.d(hxVar, " did not call through to super.onDetach()");
            return;
        }
        wx wxVar = hxVar.w;
        if (!wxVar.G) {
            wxVar.k();
            hxVar.w = new wx();
        }
        this.a.e(false);
        hxVar.d = -1;
        hxVar.v = null;
        hxVar.x = null;
        hxVar.u = null;
        if (!hxVar.o || hxVar.n()) {
            yx yxVar = (yx) this.b.h;
            if (!((yxVar.c.containsKey(hxVar.h) && yxVar.f) ? yxVar.g : true)) {
                return;
            }
        }
        if (wx.F(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + hxVar);
        }
        hxVar.l();
    }

    public final void j() {
        hx hxVar = this.c;
        if (hxVar.p && hxVar.q && !hxVar.s) {
            if (wx.F(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + hxVar);
            }
            hxVar.A(hxVar.v(hxVar.e), null, hxVar.e);
            View view = hxVar.H;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                hxVar.H.setTag(R.id.fragment_container_view_tag, hxVar);
                if (hxVar.B) {
                    hxVar.H.setVisibility(8);
                }
                hxVar.w.t(2);
                this.a.m(false);
                hxVar.d = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        vx0 vx0Var = this.b;
        boolean z = this.d;
        hx hxVar = this.c;
        if (z) {
            if (wx.F(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + hxVar);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = hxVar.d;
                if (iD == i) {
                    if (!z2 && i == -1 && hxVar.o && !hxVar.n()) {
                        if (wx.F(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + hxVar);
                        }
                        ((yx) vx0Var.h).b(hxVar);
                        vx0Var.o(this);
                        if (wx.F(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + hxVar);
                        }
                        hxVar.l();
                    }
                    if (hxVar.L) {
                        if (hxVar.H != null && (viewGroup = hxVar.G) != null) {
                            un unVarF = un.f(viewGroup, hxVar.j().D());
                            if (hxVar.B) {
                                if (wx.F(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + hxVar);
                                }
                                unVarF.a(3, 1, this);
                            } else {
                                if (wx.F(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + hxVar);
                                }
                                unVarF.a(2, 1, this);
                            }
                        }
                        wx wxVar = hxVar.u;
                        if (wxVar != null && hxVar.n && wx.G(hxVar)) {
                            wxVar.D = true;
                        }
                        hxVar.L = false;
                        hxVar.w.n();
                    }
                    this.d = false;
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            hxVar.d = 1;
                            break;
                        case 2:
                            hxVar.q = false;
                            hxVar.d = 2;
                            break;
                        case 3:
                            if (wx.F(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + hxVar);
                            }
                            if (hxVar.H != null && hxVar.f == null) {
                                o();
                            }
                            if (hxVar.H != null && (viewGroup2 = hxVar.G) != null) {
                                un unVarF2 = un.f(viewGroup2, hxVar.j().D());
                                if (wx.F(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + hxVar);
                                }
                                unVarF2.a(1, 3, this);
                            }
                            hxVar.d = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            hxVar.d = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (hxVar.H != null && (viewGroup3 = hxVar.G) != null) {
                                un unVarF3 = un.f(viewGroup3, hxVar.j().D());
                                int iB = c40.b(hxVar.H.getVisibility());
                                if (wx.F(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + hxVar);
                                }
                                unVarF3.a(iB, 2, this);
                            }
                            hxVar.d = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            hxVar.d = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom RESUMED: " + hxVar);
        }
        hxVar.w.t(5);
        if (hxVar.H != null) {
            hxVar.Q.b(z50.ON_PAUSE);
        }
        hxVar.P.d(z50.ON_PAUSE);
        hxVar.d = 6;
        hxVar.F = true;
        this.a.f(false);
    }

    public final void m(ClassLoader classLoader) {
        hx hxVar = this.c;
        Bundle bundle = hxVar.e;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        hxVar.f = hxVar.e.getSparseParcelableArray("android:view_state");
        hxVar.g = hxVar.e.getBundle("android:view_registry_state");
        String string = hxVar.e.getString("android:target_state");
        hxVar.k = string;
        if (string != null) {
            hxVar.l = hxVar.e.getInt("android:target_req_state", 0);
        }
        boolean z = hxVar.e.getBoolean("android:user_visible_hint", true);
        hxVar.J = z;
        if (z) {
            return;
        }
        hxVar.I = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            r7 = this;
            r0 = 3
            boolean r0 = defpackage.wx.F(r0)
            java.lang.String r1 = "FragmentManager"
            hx r2 = r7.c
            if (r0 == 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "moveto RESUMED: "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L1c:
            gx r0 = r2.K
            r3 = 0
            if (r0 != 0) goto L23
            r0 = r3
            goto L25
        L23:
            android.view.View r0 = r0.k
        L25:
            if (r0 == 0) goto L7d
            android.view.View r4 = r2.H
            if (r0 != r4) goto L2c
            goto L36
        L2c:
            android.view.ViewParent r4 = r0.getParent()
        L30:
            if (r4 == 0) goto L7d
            android.view.View r5 = r2.H
            if (r4 != r5) goto L78
        L36:
            boolean r4 = r0.requestFocus()
            r5 = 2
            boolean r5 = defpackage.wx.F(r5)
            if (r5 == 0) goto L7d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "requestFocus: Restoring focused view "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = " "
            r5.append(r0)
            if (r4 == 0) goto L55
            java.lang.String r0 = "succeeded"
            goto L57
        L55:
            java.lang.String r0 = "failed"
        L57:
            r5.append(r0)
            java.lang.String r0 = " on Fragment "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = " resulting in focused view "
            r5.append(r0)
            android.view.View r0 = r2.H
            android.view.View r0 = r0.findFocus()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            android.util.Log.v(r1, r0)
            goto L7d
        L78:
            android.view.ViewParent r4 = r4.getParent()
            goto L30
        L7d:
            gx r0 = r2.f()
            r0.k = r3
            wx r0 = r2.w
            r0.L()
            wx r0 = r2.w
            r1 = 1
            r0.y(r1)
            r0 = 7
            r2.d = r0
            r2.F = r1
            androidx.lifecycle.a r1 = r2.P
            z50 r4 = defpackage.z50.ON_RESUME
            r1.d(r4)
            android.view.View r1 = r2.H
            if (r1 == 0) goto La5
            gy r1 = r2.Q
            androidx.lifecycle.a r1 = r1.f
            r1.d(r4)
        La5:
            wx r1 = r2.w
            r4 = 0
            r1.E = r4
            r1.F = r4
            yx r5 = r1.L
            r5.h = r4
            r1.t(r0)
            fa1 r7 = r7.a
            r7.i(r4)
            r2.e = r3
            r2.f = r3
            r2.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.n():void");
    }

    public final void o() {
        hx hxVar = this.c;
        if (hxVar.H == null) {
            return;
        }
        if (wx.F(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + hxVar + " with view " + hxVar.H);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        hxVar.H.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            hxVar.f = sparseArray;
        }
        Bundle bundle = new Bundle();
        hxVar.Q.g.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        hxVar.g = bundle;
    }

    public final void p() {
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto STARTED: " + hxVar);
        }
        hxVar.w.L();
        hxVar.w.y(true);
        hxVar.d = 5;
        hxVar.F = false;
        hxVar.x();
        if (!hxVar.F) {
            s7.d(hxVar, " did not call through to super.onStart()");
            return;
        }
        androidx.lifecycle.a aVar = hxVar.P;
        z50 z50Var = z50.ON_START;
        aVar.d(z50Var);
        if (hxVar.H != null) {
            hxVar.Q.f.d(z50Var);
        }
        wx wxVar = hxVar.w;
        wxVar.E = false;
        wxVar.F = false;
        wxVar.L.h = false;
        wxVar.t(5);
        this.a.k(false);
    }

    public final void q() {
        boolean zF = wx.F(3);
        hx hxVar = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom STARTED: " + hxVar);
        }
        wx wxVar = hxVar.w;
        wxVar.F = true;
        wxVar.L.h = true;
        wxVar.t(4);
        if (hxVar.H != null) {
            hxVar.Q.b(z50.ON_STOP);
        }
        hxVar.P.d(z50.ON_STOP);
        hxVar.d = 4;
        hxVar.F = false;
        hxVar.y();
        if (hxVar.F) {
            this.a.l(false);
        } else {
            s7.d(hxVar, " did not call through to super.onStop()");
        }
    }

    public a(fa1 fa1Var, vx0 vx0Var, hx hxVar) {
        this.a = fa1Var;
        this.b = vx0Var;
        this.c = hxVar;
    }

    public a(fa1 fa1Var, vx0 vx0Var, hx hxVar, cy cyVar) {
        this.a = fa1Var;
        this.b = vx0Var;
        this.c = hxVar;
        hxVar.f = null;
        hxVar.g = null;
        hxVar.t = 0;
        hxVar.q = false;
        hxVar.n = false;
        hx hxVar2 = hxVar.j;
        hxVar.k = hxVar2 != null ? hxVar2.h : null;
        hxVar.j = null;
        Bundle bundle = cyVar.p;
        if (bundle != null) {
            hxVar.e = bundle;
        } else {
            hxVar.e = new Bundle();
        }
    }
}
