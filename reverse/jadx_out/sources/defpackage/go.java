package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class go implements Iterator, f50 {
    public int d = -1;
    public int e;
    public int f;
    public w30 g;
    public int h;
    public final /* synthetic */ ho i;

    public go(ho hoVar) {
        this.i = hoVar;
        int iM = ym.m(0, 0, hoVar.a.length());
        this.e = iM;
        this.f = iM;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r8 = this;
            ho r0 = r8.i
            java.lang.CharSequence r1 = r0.a
            int r2 = r8.f
            r3 = 0
            if (r2 >= 0) goto Lf
            r8.d = r3
            r0 = 0
            r8.g = r0
            return
        Lf:
            int r4 = r0.b
            r5 = -1
            r6 = 1
            if (r4 <= 0) goto L1c
            int r7 = r8.h
            int r7 = r7 + r6
            r8.h = r7
            if (r7 >= r4) goto L22
        L1c:
            int r4 = r1.length()
            if (r2 <= r4) goto L36
        L22:
            w30 r0 = new w30
            int r2 = r8.e
            r1.getClass()
            int r1 = r1.length()
            int r1 = r1 - r6
            r0.<init>(r2, r1, r6)
            r8.g = r0
            r8.f = r5
            goto L7b
        L36:
            gz r0 = r0.c
            int r2 = r8.f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.g(r1, r2)
            ug0 r0 = (defpackage.ug0) r0
            if (r0 != 0) goto L5a
            w30 r0 = new w30
            int r2 = r8.e
            r1.getClass()
            int r1 = r1.length()
            int r1 = r1 - r6
            r0.<init>(r2, r1, r6)
            r8.g = r0
            r8.f = r5
            goto L7b
        L5a:
            java.lang.Object r1 = r0.d
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.e
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r2 = r8.e
            w30 r2 = defpackage.ym.P(r2, r1)
            r8.g = r2
            int r1 = r1 + r0
            r8.e = r1
            if (r0 != 0) goto L78
            r3 = r6
        L78:
            int r1 = r1 + r3
            r8.f = r1
        L7b:
            r8.d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.d == -1) {
            a();
        }
        return this.d == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.d == -1) {
            a();
        }
        if (this.d == 0) {
            throw new NoSuchElementException();
        }
        w30 w30Var = this.g;
        w30Var.getClass();
        this.g = null;
        this.d = -1;
        return w30Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
