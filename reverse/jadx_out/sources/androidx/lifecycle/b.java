package androidx.lifecycle;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import defpackage.ep;
import defpackage.f60;
import defpackage.fg0;
import defpackage.g81;
import defpackage.gg0;
import defpackage.jr0;
import defpackage.kr0;
import defpackage.mr0;
import defpackage.s7;
import defpackage.v7;
import defpackage.v70;
import defpackage.vs;
import defpackage.w70;
import defpackage.wn;
import defpackage.wx;
import defpackage.z30;
import defpackage.z8;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class b {
    public static final Object k = new Object();
    public final Object a;
    public final mr0 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final z8 j;

    public b(int i) {
        fg0 fg0Var = vs.l;
        this.a = new Object();
        this.b = new mr0();
        this.c = 0;
        this.f = k;
        this.j = new z8(12, this);
        this.e = fg0Var;
        this.g = 0;
    }

    public static void a(String str) {
        v7.T().n.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        s7.q(gg0.s("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(w70 w70Var) {
        if (w70Var.e) {
            if (!w70Var.e()) {
                w70Var.b(false);
                return;
            }
            int i = w70Var.f;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            w70Var.f = i2;
            g81 g81Var = w70Var.d;
            Object obj = this.e;
            g81Var.getClass();
            f60 f60Var = (f60) obj;
            ep epVar = (ep) g81Var.e;
            if (f60Var == null || !epVar.b0) {
                return;
            }
            View viewC = epVar.C();
            if (viewC.getParent() != null) {
                s7.q("DialogFragment can not be attached to a container view");
                return;
            }
            if (epVar.f0 != null) {
                if (wx.F(3)) {
                    Log.d("FragmentManager", "DialogFragment " + g81Var + " setting the content view on " + epVar.f0);
                }
                epVar.f0.setContentView(viewC);
            }
        }
    }

    public final void c(w70 w70Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (w70Var != null) {
                b(w70Var);
                w70Var = null;
            } else {
                mr0 mr0Var = this.b;
                mr0Var.getClass();
                kr0 kr0Var = new kr0(mr0Var);
                mr0Var.f.put(kr0Var, Boolean.FALSE);
                while (kr0Var.hasNext()) {
                    b((w70) ((Map.Entry) kr0Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(g81 g81Var) {
        Object obj;
        a("observeForever");
        v70 v70Var = new v70(this, g81Var);
        mr0 mr0Var = this.b;
        jr0 jr0VarA = mr0Var.a(g81Var);
        if (jr0VarA != null) {
            obj = jr0VarA.e;
        } else {
            jr0 jr0Var = new jr0(g81Var, v70Var);
            mr0Var.g++;
            jr0 jr0Var2 = mr0Var.e;
            if (jr0Var2 == null) {
                mr0Var.d = jr0Var;
                mr0Var.e = jr0Var;
            } else {
                jr0Var2.f = jr0Var;
                jr0Var.g = jr0Var2;
                mr0Var.e = jr0Var;
            }
            obj = null;
        }
        w70 w70Var = (w70) obj;
        if (w70Var instanceof LiveData$LifecycleBoundObserver) {
            s7.h("Cannot add the same observer with different lifecycles");
        } else {
            if (w70Var != null) {
                return;
            }
            v70Var.b(true);
        }
    }

    public final void e(z30 z30Var) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = z30Var;
        }
        if (z) {
            v7 v7VarT = v7.T();
            z8 z8Var = this.j;
            wn wnVar = v7VarT.n;
            if (wnVar.p == null) {
                synchronized (wnVar.n) {
                    try {
                        if (wnVar.p == null) {
                            wnVar.p = wn.T(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            wnVar.p.post(z8Var);
        }
    }

    public final void f(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public b() {
        this.a = new Object();
        this.b = new mr0();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new z8(12, this);
        this.e = obj;
        this.g = -1;
    }
}
