package androidx.lifecycle;

import android.os.Looper;
import defpackage.a00;
import defpackage.a60;
import defpackage.d60;
import defpackage.e60;
import defpackage.f60;
import defpackage.g60;
import defpackage.gg0;
import defpackage.i60;
import defpackage.jr0;
import defpackage.jv;
import defpackage.nn;
import defpackage.s7;
import defpackage.v7;
import defpackage.x50;
import defpackage.xy0;
import defpackage.z50;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a {
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final AtomicReference a = new AtomicReference();
    public final boolean b = true;
    public jv c = new jv();
    public a60 d = a60.e;
    public final ArrayList i = new ArrayList();

    public a(f60 f60Var) {
        this.e = new WeakReference(f60Var);
    }

    public final void a(e60 e60Var) {
        d60 reflectiveGenericLifecycleObserver;
        Object obj;
        f60 f60Var;
        c("addObserver");
        a60 a60Var = this.d;
        a60 a60Var2 = a60.d;
        if (a60Var != a60Var2) {
            a60Var2 = a60.e;
        }
        g60 g60Var = new g60();
        HashMap map = i60.a;
        boolean z = e60Var instanceof d60;
        boolean z2 = e60Var instanceof nn;
        if (z && z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((nn) e60Var, (d60) e60Var);
        } else if (z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((nn) e60Var, null);
        } else if (z) {
            reflectiveGenericLifecycleObserver = (d60) e60Var;
        } else {
            Class<?> cls = e60Var.getClass();
            if (i60.b(cls) == 2) {
                Object obj2 = i60.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    i60.a((Constructor) list.get(0), e60Var);
                    throw null;
                }
                int size = list.size();
                a00[] a00VarArr = new a00[size];
                if (size > 0) {
                    i60.a((Constructor) list.get(0), e60Var);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(a00VarArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(e60Var);
            }
        }
        g60Var.b = reflectiveGenericLifecycleObserver;
        g60Var.a = a60Var2;
        jv jvVar = this.c;
        jr0 jr0VarA = jvVar.a(e60Var);
        if (jr0VarA != null) {
            obj = jr0VarA.e;
        } else {
            HashMap map2 = jvVar.h;
            jr0 jr0Var = new jr0(e60Var, g60Var);
            jvVar.g++;
            jr0 jr0Var2 = jvVar.e;
            if (jr0Var2 == null) {
                jvVar.d = jr0Var;
                jvVar.e = jr0Var;
            } else {
                jr0Var2.f = jr0Var;
                jr0Var.g = jr0Var2;
                jvVar.e = jr0Var;
            }
            map2.put(e60Var, jr0Var);
            obj = null;
        }
        if (((g60) obj) == null && (f60Var = (f60) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            a60 a60VarB = b(e60Var);
            this.f++;
            while (g60Var.a.compareTo(a60VarB) < 0 && this.c.h.containsKey(e60Var)) {
                a60 a60Var3 = g60Var.a;
                ArrayList arrayList = this.i;
                arrayList.add(a60Var3);
                x50 x50Var = z50.Companion;
                a60 a60Var4 = g60Var.a;
                x50Var.getClass();
                a60Var4.getClass();
                int iOrdinal = a60Var4.ordinal();
                z50 z50Var = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : z50.ON_RESUME : z50.ON_START : z50.ON_CREATE;
                if (z50Var == null) {
                    s7.B(g60Var.a, "no event up from ");
                    return;
                } else {
                    g60Var.a(f60Var, z50Var);
                    arrayList.remove(arrayList.size() - 1);
                    a60VarB = b(e60Var);
                }
            }
            if (!z3) {
                g();
            }
            this.f--;
        }
    }

    public final a60 b(e60 e60Var) {
        HashMap map = this.c.h;
        jr0 jr0Var = map.containsKey(e60Var) ? ((jr0) map.get(e60Var)).g : null;
        a60 a60Var = jr0Var != null ? ((g60) jr0Var.e).a : null;
        ArrayList arrayList = this.i;
        a60 a60Var2 = arrayList.isEmpty() ? null : (a60) arrayList.get(arrayList.size() - 1);
        a60 a60Var3 = this.d;
        a60Var3.getClass();
        if (a60Var == null || a60Var.compareTo(a60Var3) >= 0) {
            a60Var = a60Var3;
        }
        return (a60Var2 == null || a60Var2.compareTo(a60Var) >= 0) ? a60Var : a60Var2;
    }

    public final void c(String str) {
        if (this.b) {
            v7.T().n.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            xy0.a(gg0.s("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(z50 z50Var) {
        z50Var.getClass();
        c("handleLifecycleEvent");
        e(z50Var.a());
    }

    public final void e(a60 a60Var) {
        a60 a60Var2 = this.d;
        if (a60Var2 == a60Var) {
            return;
        }
        a60 a60Var3 = a60.e;
        a60 a60Var4 = a60.d;
        if (a60Var2 == a60Var3 && a60Var == a60Var4) {
            StringBuilder sb = new StringBuilder("no event down from ");
            sb.append(this.d);
            Object obj = this.e.get();
            sb.append(" in component ");
            sb.append(obj);
            throw new IllegalStateException(sb.toString().toString());
        }
        this.d = a60Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        g();
        this.g = false;
        if (this.d == a60Var4) {
            this.c = new jv();
        }
    }

    public final void f(e60 e60Var) {
        e60Var.getClass();
        c("removeObserver");
        this.c.b(e60Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r11.h = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.a.g():void");
    }
}
