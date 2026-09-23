package defpackage;

import android.util.Log;
import android.view.View;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sv0 {
    public int a;
    public int b;
    public final hx c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final a h;

    public sv0(int i, int i2, a aVar, oc ocVar) {
        hx hxVar = aVar.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.a = i;
        this.b = i2;
        this.c = hxVar;
        ocVar.a(new mf0(this));
        this.h = aVar;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.e.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(this.e);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oc ocVar = (oc) obj;
            synchronized (ocVar) {
                try {
                    if (!ocVar.a) {
                        ocVar.a = true;
                        ocVar.c = true;
                        nc ncVar = ocVar.b;
                        if (ncVar != null) {
                            try {
                                ncVar.onCancel();
                            } catch (Throwable th) {
                                synchronized (ocVar) {
                                    ocVar.c = false;
                                    ocVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (ocVar) {
                            ocVar.c = false;
                            ocVar.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (wx.F(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        int iU = gg0.u(i2);
        hx hxVar = this.c;
        if (iU == 0) {
            if (this.a != 1) {
                if (wx.F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + hxVar + " mFinalState = " + c40.v(this.a) + " -> " + c40.v(i) + ". ");
                }
                this.a = i;
                return;
            }
            return;
        }
        if (iU == 1) {
            if (this.a == 1) {
                if (wx.F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + hxVar + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + c40.u(this.b) + " to ADDING.");
                }
                this.a = 2;
                this.b = 2;
                return;
            }
            return;
        }
        if (iU != 2) {
            return;
        }
        if (wx.F(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + hxVar + " mFinalState = " + c40.v(this.a) + " -> REMOVED. mLifecycleImpact  = " + c40.u(this.b) + " to REMOVING.");
        }
        this.a = 1;
        this.b = 3;
    }

    public final void d() {
        int i = this.b;
        a aVar = this.h;
        if (i != 2) {
            if (i == 3) {
                hx hxVar = aVar.c;
                View viewC = hxVar.C();
                if (wx.F(2)) {
                    Log.v("FragmentManager", "Clearing focus " + viewC.findFocus() + " on view " + viewC + " for Fragment " + hxVar);
                }
                viewC.clearFocus();
                return;
            }
            return;
        }
        hx hxVar2 = aVar.c;
        View viewFindFocus = hxVar2.H.findFocus();
        if (viewFindFocus != null) {
            hxVar2.f().k = viewFindFocus;
            if (wx.F(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + hxVar2);
            }
        }
        View viewC2 = this.c.C();
        if (viewC2.getParent() == null) {
            aVar.b();
            viewC2.setAlpha(0.0f);
        }
        if (viewC2.getAlpha() == 0.0f && viewC2.getVisibility() == 0) {
            viewC2.setVisibility(4);
        }
        gx gxVar = hxVar2.K;
        viewC2.setAlpha(gxVar == null ? 1.0f : gxVar.j);
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + c40.v(this.a) + "} {mLifecycleImpact = " + c40.u(this.b) + "} {mFragment = " + this.c + "}";
    }
}
