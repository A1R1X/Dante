package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pd extends bs0 {
    public final lb h;
    public final AtomicReferenceArray i;

    public pd(long j, pd pdVar, lb lbVar, int i) {
        super(j, pdVar, i);
        this.h = lbVar;
        this.i = new AtomicReferenceArray(nb.b * 2);
    }

    @Override // defpackage.bs0
    public final int f() {
        return nb.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0047, code lost:
    
        m(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004a, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004c, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // defpackage.bs0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r5, defpackage.bl r6) {
        /*
            r4 = this;
            int r6 = defpackage.nb.b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.i
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.k(r5)
            boolean r1 = r6 instanceof defpackage.v61
            lb r2 = r4.h
            r3 = 0
            if (r1 != 0) goto L50
            boolean r1 = r6 instanceof defpackage.w61
            if (r1 == 0) goto L21
            goto L50
        L21:
            pt r1 = defpackage.nb.j
            if (r6 == r1) goto L47
            pt r1 = defpackage.nb.k
            if (r6 != r1) goto L2a
            goto L47
        L2a:
            pt r1 = defpackage.nb.g
            if (r6 == r1) goto L11
            pt r1 = defpackage.nb.f
            if (r6 != r1) goto L33
            goto L11
        L33:
            pt r4 = defpackage.nb.i
            if (r6 == r4) goto L6a
            pt r4 = defpackage.nb.d
            if (r6 != r4) goto L3c
            goto L6a
        L3c:
            pt r4 = defpackage.nb.l
            if (r6 != r4) goto L41
            goto L6a
        L41:
            java.lang.String r4 = "unexpected state: "
            defpackage.s7.t(r6, r4)
            return
        L47:
            r4.m(r5, r3)
            if (r0 == 0) goto L6a
            r2.getClass()
            return
        L50:
            if (r0 == 0) goto L55
            pt r1 = defpackage.nb.j
            goto L57
        L55:
            pt r1 = defpackage.nb.k
        L57:
            boolean r6 = r4.j(r6, r5, r1)
            if (r6 == 0) goto L11
            r4.m(r5, r3)
            r6 = r0 ^ 1
            r4.l(r5, r6)
            if (r0 == 0) goto L6a
            r2.getClass()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd.g(int, bl):void");
    }

    public final boolean j(Object obj, int i, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.i;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object k(int i) {
        return this.i.get((i * 2) + 1);
    }

    public final void l(int i, boolean z) {
        if (z) {
            lb lbVar = this.h;
            lbVar.getClass();
            lbVar.G((this.f * nb.b) + i);
        }
        h();
    }

    public final void m(int i, Object obj) {
        this.i.lazySet(i * 2, obj);
    }

    public final void n(int i, Object obj) {
        this.i.set((i * 2) + 1, obj);
    }
}
