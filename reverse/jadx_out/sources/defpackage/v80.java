package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class v80 {
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(v80.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(v80.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(v80.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        r6 = ((defpackage.pp0) r6).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.v80 k() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.v80.e
            java.lang.Object r1 = r0.get(r9)
            v80 r1 = (defpackage.v80) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.v80.d
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            goto L2d
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            goto L2d
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.o()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            if (r6 != 0) goto L2e
        L2d:
            return r3
        L2e:
            boolean r7 = r6 instanceof defpackage.v8
            if (r7 == 0) goto L38
            v8 r6 = (defpackage.v8) r6
            r6.b(r3)
            goto L0
        L38:
            boolean r7 = r6 instanceof defpackage.pp0
            if (r7 == 0) goto L58
            if (r4 == 0) goto L51
            pp0 r6 = (defpackage.pp0) r6
            v80 r6 = r6.a
        L42:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L4a
            r3 = r4
            goto La
        L4a:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L42
            goto L0
        L51:
            java.lang.Object r3 = r0.get(r3)
            v80 r3 = (defpackage.v80) r3
            goto Lb
        L58:
            r6.getClass()
            r4 = r6
            v80 r4 = (defpackage.v80) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v80.k():v80");
    }

    public final void l(v80 v80Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            v80 v80Var2 = (v80) atomicReferenceFieldUpdater.get(v80Var);
            if (m() != v80Var) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(v80Var, v80Var2, this)) {
                if (atomicReferenceFieldUpdater.get(v80Var) != v80Var2) {
                    break;
                }
            }
            if (o()) {
                v80Var.k();
                return;
            }
            return;
        }
    }

    public final Object m() {
        while (true) {
            Object obj = d.get(this);
            if (!(obj instanceof v8)) {
                return obj;
            }
            ((v8) obj).b(this);
        }
    }

    public final v80 n() {
        Object objM = m();
        pp0 pp0Var = objM instanceof pp0 ? (pp0) objM : null;
        if (pp0Var != null) {
            return pp0Var.a;
        }
        objM.getClass();
        return (v80) objM;
    }

    public boolean o() {
        return m() instanceof pp0;
    }

    public String toString() {
        return new u80(this) + '@' + ym.s(this);
    }
}
