package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class d50 implements zk {
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(d50.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(d50.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public d50(boolean z) {
        this._state = z ? c.m : c.l;
    }

    public static yd L(v80 v80Var) {
        while (v80Var.o()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v80.e;
            v80 v80VarK = v80Var.k();
            if (v80VarK == null) {
                Object obj = atomicReferenceFieldUpdater.get(v80Var);
                while (true) {
                    v80Var = (v80) obj;
                    if (!v80Var.o()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(v80Var);
                }
            } else {
                v80Var = v80VarK;
            }
        }
        while (true) {
            v80Var = v80Var.n();
            if (!v80Var.o()) {
                if (v80Var instanceof yd) {
                    return (yd) v80Var;
                }
                if (v80Var instanceof ud0) {
                    return null;
                }
            }
        }
    }

    public static String Q(Object obj) {
        if (!(obj instanceof b50)) {
            return obj instanceof b30 ? ((b30) obj).e() ? "Active" : "New" : obj instanceof ch ? "Cancelled" : "Completed";
        }
        b50 b50Var = (b50) obj;
        return b50Var.c() ? "Cancelling" : b50Var.d() ? "Completing" : "Active";
    }

    public boolean A() {
        return false;
    }

    public final ud0 B(b30 b30Var) {
        ud0 ud0VarI = b30Var.i();
        if (ud0VarI != null) {
            return ud0VarI;
        }
        if (b30Var instanceof wt) {
            return new ud0();
        }
        if (b30Var instanceof y40) {
            P((y40) b30Var);
            return null;
        }
        s7.t(b30Var, "State should have list: ");
        return null;
    }

    public final Object C() {
        while (true) {
            Object obj = d.get(this);
            if (!(obj instanceof v8)) {
                return obj;
            }
            ((v8) obj).b(this);
        }
    }

    public boolean D(Throwable th) {
        return false;
    }

    public final void F(d50 d50Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        vd0 vd0Var = vd0.d;
        if (d50Var == null) {
            atomicReferenceFieldUpdater.set(this, vd0Var);
            return;
        }
        loop0: while (true) {
            Object objC = d50Var.C();
            boolean z = objC instanceof wt;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = d;
            if (!z) {
                if (!(objC instanceof a30)) {
                    break;
                }
                ud0 ud0Var = ((a30) objC).d;
                while (!atomicReferenceFieldUpdater2.compareAndSet(d50Var, objC, ud0Var)) {
                    if (atomicReferenceFieldUpdater2.get(d50Var) != objC) {
                        break;
                    }
                }
                d50Var.O();
                break loop0;
            }
            if (!((wt) objC).d) {
                wt wtVar = c.m;
                while (!atomicReferenceFieldUpdater2.compareAndSet(d50Var, objC, wtVar)) {
                    if (atomicReferenceFieldUpdater2.get(d50Var) != objC) {
                        break;
                    }
                }
                d50Var.O();
                break loop0;
            }
            break;
        }
        xd xdVar = (xd) d50Var.G((2 & 1) == 0, (2 & 2) != 0, new yd(this));
        atomicReferenceFieldUpdater.set(this, xdVar);
        if (C() instanceof b30) {
            return;
        }
        xdVar.c();
        atomicReferenceFieldUpdater.set(this, vd0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.aq G(boolean r9, boolean r10, defpackage.cz r11) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d50.G(boolean, boolean, cz):aq");
    }

    public boolean H() {
        Object objC = C();
        return (objC instanceof b30) && ((b30) objC).e();
    }

    public final boolean I() {
        Object objC = C();
        if (objC instanceof ch) {
            return true;
        }
        return (objC instanceof b50) && ((b50) objC).c();
    }

    public boolean J() {
        return false;
    }

    public final Object K(Object obj) {
        Object objR;
        do {
            objR = R(C(), obj);
            if (objR == c.g) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ch chVar = obj instanceof ch ? (ch) obj : null;
                throw new IllegalStateException(str, chVar != null ? chVar.a : null);
            }
        } while (objR == c.i);
        return objR;
    }

    public final void M(ud0 ud0Var, Throwable th) {
        Object objM = ud0Var.m();
        objM.getClass();
        eh ehVar = null;
        for (v80 v80VarN = (v80) objM; !v80VarN.equals(ud0Var); v80VarN = v80VarN.n()) {
            if (v80VarN instanceof w40) {
                y40 y40Var = (y40) v80VarN;
                try {
                    y40Var.q(th);
                } catch (Throwable th2) {
                    if (ehVar != null) {
                        wa.b(ehVar, th2);
                    } else {
                        ehVar = new eh("Exception in completion handler " + y40Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ehVar != null) {
            E(ehVar);
        }
        s(th);
    }

    public final void P(y40 y40Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ud0 ud0Var = new ud0();
        y40Var.getClass();
        v80.e.lazySet(ud0Var, y40Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = v80.d;
        atomicReferenceFieldUpdater2.lazySet(ud0Var, y40Var);
        loop0: while (true) {
            if (y40Var.m() == y40Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(y40Var, y40Var, ud0Var)) {
                    if (atomicReferenceFieldUpdater2.get(y40Var) != y40Var) {
                        break;
                    }
                }
                ud0Var.l(y40Var);
                break loop0;
            }
            break;
        }
        v80 v80VarN = y40Var.n();
        do {
            atomicReferenceFieldUpdater = d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, y40Var, v80VarN)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == y40Var);
    }

    public final Object R(Object obj, Object obj2) {
        if (!(obj instanceof b30)) {
            return c.g;
        }
        if (((obj instanceof wt) || (obj instanceof y40)) && !(obj instanceof yd) && !(obj2 instanceof ch)) {
            b30 b30Var = (b30) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object c30Var = obj2 instanceof b30 ? new c30((b30) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, b30Var, c30Var)) {
                if (atomicReferenceFieldUpdater.get(this) != b30Var) {
                    return c.i;
                }
            }
            N(obj2);
            v(b30Var, obj2);
            return obj2;
        }
        b30 b30Var2 = (b30) obj;
        ud0 ud0VarB = B(b30Var2);
        if (ud0VarB == null) {
            return c.i;
        }
        yd ydVarL = null;
        b50 b50Var = b30Var2 instanceof b50 ? (b50) b30Var2 : null;
        if (b50Var == null) {
            b50Var = new b50(ud0VarB, null);
        }
        synchronized (b50Var) {
            if (b50Var.d()) {
                return c.g;
            }
            b50.e.set(b50Var, 1);
            if (b50Var != b30Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = d;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, b30Var2, b50Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != b30Var2) {
                        return c.i;
                    }
                }
            }
            boolean zC = b50Var.c();
            ch chVar = obj2 instanceof ch ? (ch) obj2 : null;
            if (chVar != null) {
                b50Var.a(chVar.a);
            }
            Throwable thB = b50Var.b();
            if (zC) {
                thB = null;
            }
            if (thB != null) {
                M(ud0VarB, thB);
            }
            yd ydVar = b30Var2 instanceof yd ? (yd) b30Var2 : null;
            if (ydVar == null) {
                ud0 ud0VarI = b30Var2.i();
                if (ud0VarI != null) {
                    ydVarL = L(ud0VarI);
                }
            } else {
                ydVarL = ydVar;
            }
            if (ydVarL != null) {
                while (ydVarL.h.G((2 & 1) == 0, (2 & 2) != 0, new a50(this, b50Var, ydVarL, obj2)) == vd0.d) {
                    ydVarL = L(ydVarL);
                    if (ydVarL == null) {
                    }
                }
                return c.h;
            }
            return x(b50Var, obj2);
        }
    }

    @Override // defpackage.zk
    public final al getKey() {
        return vs.h;
    }

    @Override // defpackage.bl
    public final Object h(Object obj, gz gzVar) {
        return gzVar.g(obj, this);
    }

    public void i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new v40(t(), null, this);
        }
        r(cancellationException);
    }

    @Override // defpackage.bl
    public final bl j(bl blVar) {
        return nf0.C(this, blVar);
    }

    @Override // defpackage.bl
    public final zk l(al alVar) {
        alVar.getClass();
        if (a40.a(vs.h, alVar)) {
            return this;
        }
        return null;
    }

    public final boolean m(b30 b30Var, ud0 ud0Var, y40 y40Var) {
        v80 v80VarK;
        c50 c50Var = new c50(y40Var, this, b30Var);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v80.e;
            v80VarK = ud0Var.k();
            if (v80VarK == null) {
                Object obj = atomicReferenceFieldUpdater.get(ud0Var);
                while (true) {
                    v80VarK = (v80) obj;
                    if (!v80VarK.o()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(v80VarK);
                }
            }
            v80.e.lazySet(y40Var, v80VarK);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = v80.d;
            atomicReferenceFieldUpdater2.lazySet(y40Var, ud0Var);
            c50Var.c = ud0Var;
            while (!atomicReferenceFieldUpdater2.compareAndSet(v80VarK, ud0Var, c50Var)) {
                if (atomicReferenceFieldUpdater2.get(v80VarK) != ud0Var) {
                    break;
                }
            }
        }
        return c50Var.b(v80VarK) == null;
    }

    public void o(Object obj) {
        n(obj);
    }

    @Override // defpackage.bl
    public final bl p(al alVar) {
        alVar.getClass();
        return a40.a(vs.h, alVar) ? yt.d : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r0
      0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v9 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d50.q(java.lang.Object):boolean");
    }

    public void r(CancellationException cancellationException) {
        q(cancellationException);
    }

    public final boolean s(Throwable th) {
        if (J()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        xd xdVar = (xd) e.get(this);
        return (xdVar == null || xdVar == vd0.d) ? z : xdVar.f(th) || z;
    }

    public String t() {
        return "Job was cancelled";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + Q(C()) + '}');
        sb.append('@');
        sb.append(ym.s(this));
        return sb.toString();
    }

    public boolean u(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return q(th) && z();
    }

    public final void v(b30 b30Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        xd xdVar = (xd) atomicReferenceFieldUpdater.get(this);
        if (xdVar != null) {
            xdVar.c();
            atomicReferenceFieldUpdater.set(this, vd0.d);
        }
        eh ehVar = null;
        ch chVar = obj instanceof ch ? (ch) obj : null;
        Throwable th = chVar != null ? chVar.a : null;
        if (b30Var instanceof y40) {
            try {
                ((y40) b30Var).q(th);
                return;
            } catch (Throwable th2) {
                E(new eh("Exception in completion handler " + b30Var + " for " + this, th2));
                return;
            }
        }
        ud0 ud0VarI = b30Var.i();
        if (ud0VarI != null) {
            Object objM = ud0VarI.m();
            objM.getClass();
            for (v80 v80VarN = (v80) objM; !v80VarN.equals(ud0VarI); v80VarN = v80VarN.n()) {
                if (v80VarN instanceof y40) {
                    y40 y40Var = (y40) v80VarN;
                    try {
                        y40Var.q(th);
                    } catch (Throwable th3) {
                        if (ehVar != null) {
                            wa.b(ehVar, th3);
                        } else {
                            ehVar = new eh("Exception in completion handler " + y40Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ehVar != null) {
                E(ehVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable w(Object obj) {
        CancellationException cancellationExceptionB;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        d50 d50Var = (d50) obj;
        Object objC = d50Var.C();
        if (objC instanceof b50) {
            cancellationExceptionB = ((b50) objC).b();
        } else if (objC instanceof ch) {
            cancellationExceptionB = ((ch) objC).a;
        } else {
            if (objC instanceof b30) {
                s7.t(objC, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationExceptionB = null;
        }
        CancellationException cancellationException = cancellationExceptionB instanceof CancellationException ? cancellationExceptionB : null;
        return cancellationException == null ? new v40("Parent job is ".concat(Q(objC)), cancellationExceptionB, d50Var) : cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object x(b50 b50Var, Object obj) {
        Throwable v40Var = null;
        ch chVar = obj instanceof ch ? (ch) obj : null;
        Throwable th = chVar != null ? chVar.a : null;
        synchronized (b50Var) {
            b50Var.c();
            ArrayList arrayListF = b50Var.f(th);
            if (!arrayListF.isEmpty()) {
                int size = arrayListF.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj2 = arrayListF.get(i);
                    i++;
                    if (!(((Throwable) obj2) instanceof CancellationException)) {
                        v40Var = obj2;
                        break;
                    }
                }
                v40Var = v40Var;
                if (v40Var == null) {
                    v40Var = (Throwable) arrayListF.get(0);
                }
            } else if (b50Var.c()) {
                v40Var = new v40(t(), null, this);
            }
            if (v40Var != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                int size2 = arrayListF.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayListF.get(i2);
                    i2++;
                    Throwable th2 = (Throwable) obj3;
                    if (th2 != v40Var && th2 != v40Var && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        wa.b(v40Var, th2);
                    }
                }
            }
        }
        if (v40Var != null && v40Var != th) {
            obj = new ch(v40Var, false);
        }
        if (v40Var != null && (s(v40Var) || D(v40Var))) {
            obj.getClass();
            ch.b.compareAndSet((ch) obj, 0, 1);
        }
        N(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        Object c30Var = obj instanceof b30 ? new c30((b30) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, b50Var, c30Var) && atomicReferenceFieldUpdater.get(this) == b50Var) {
        }
        v(b50Var, obj);
        return obj;
    }

    public final CancellationException y() {
        CancellationException cancellationException;
        Object objC = C();
        if (objC instanceof b50) {
            Throwable thB = ((b50) objC).b();
            if (thB == null) {
                s7.t(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
            return cancellationException == null ? new v40(strConcat, thB, this) : cancellationException;
        }
        if (objC instanceof b30) {
            s7.t(this, "Job is still new or active: ");
            return null;
        }
        if (!(objC instanceof ch)) {
            return new v40(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((ch) objC).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new v40(t(), th, this) : cancellationException;
    }

    public boolean z() {
        return true;
    }

    public void O() {
    }

    public void E(eh ehVar) {
        throw ehVar;
    }

    public void N(Object obj) {
    }

    public void n(Object obj) {
    }
}
