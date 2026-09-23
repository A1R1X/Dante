package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xv {
    public int a;
    public pi d;
    public pi e;
    public pi f;
    public pi g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ zv r;
    public sj b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public xv(zv zvVar, int i, pi piVar, pi piVar2, pi piVar3, pi piVar4, int i2) {
        this.r = zvVar;
        this.a = i;
        this.d = piVar;
        this.e = piVar2;
        this.f = piVar3;
        this.g = piVar4;
        this.h = zvVar.w0;
        this.i = zvVar.s0;
        this.j = zvVar.x0;
        this.k = zvVar.t0;
        this.q = i2;
    }

    public final void a(sj sjVar) {
        int i = this.a;
        int i2 = this.q;
        zv zvVar = this.r;
        if (i == 0) {
            int iU = zvVar.U(sjVar, i2);
            if (sjVar.p0[0] == 3) {
                this.p++;
                iU = 0;
            }
            this.l = iU + (sjVar.g0 != 8 ? zvVar.P0 : 0) + this.l;
            int iT = zvVar.T(sjVar, this.q);
            if (this.b == null || this.c < iT) {
                this.b = sjVar;
                this.c = iT;
                this.m = iT;
            }
        } else {
            int iU2 = zvVar.U(sjVar, i2);
            int iT2 = zvVar.T(sjVar, this.q);
            if (sjVar.p0[1] == 3) {
                this.p++;
                iT2 = 0;
            }
            this.m = iT2 + (sjVar.g0 != 8 ? zvVar.Q0 : 0) + this.m;
            if (this.b == null || this.c < iU2) {
                this.b = sjVar;
                this.c = iU2;
                this.l = iU2;
            }
        }
        this.o++;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0105 A[PHI: r5 r9
      0x0105: PHI (r5v25 int) = (r5v23 int), (r5v26 int) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r9v24 float) = (r9v22 float), (r9v27 float) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv.b(int, boolean, boolean):void");
    }

    public final int c() {
        int i = this.a;
        int i2 = this.m;
        return i == 1 ? i2 - this.r.Q0 : i2;
    }

    public final int d() {
        int i = this.a;
        int i2 = this.l;
        return i == 0 ? i2 - this.r.P0 : i2;
    }

    public final void e(int i) {
        zv zvVar;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            zvVar = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= zvVar.b1) {
                break;
            }
            sj sjVar = zvVar.a1[i2];
            if (this.a == 0) {
                if (sjVar != null) {
                    int[] iArr = sjVar.p0;
                    if (iArr[0] == 3 && sjVar.r == 0) {
                        zvVar.V(1, i5, iArr[1], sjVar.k(), sjVar);
                    }
                }
            } else if (sjVar != null) {
                int[] iArr2 = sjVar.p0;
                if (iArr2[1] == 3 && sjVar.s == 0) {
                    int i7 = i5;
                    zvVar.V(iArr2[0], sjVar.q(), 1, i7, sjVar);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i8 = this.o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.n + i9;
            if (i10 >= zvVar.b1) {
                return;
            }
            sj sjVar2 = zvVar.a1[i10];
            if (this.a == 0) {
                int iQ = sjVar2.q();
                int i11 = zvVar.P0;
                if (sjVar2.g0 == 8) {
                    i11 = 0;
                }
                this.l = iQ + i11 + this.l;
                int iT = zvVar.T(sjVar2, this.q);
                if (this.b == null || this.c < iT) {
                    this.b = sjVar2;
                    this.c = iT;
                    this.m = iT;
                }
            } else {
                int iU = zvVar.U(sjVar2, this.q);
                int iT2 = zvVar.T(sjVar2, this.q);
                int i12 = zvVar.Q0;
                if (sjVar2.g0 == 8) {
                    i12 = 0;
                }
                this.m = iT2 + i12 + this.m;
                if (this.b == null || this.c < iU) {
                    this.b = sjVar2;
                    this.c = iU;
                    this.l = iU;
                }
            }
        }
    }

    public final void f(int i, pi piVar, pi piVar2, pi piVar3, pi piVar4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = piVar;
        this.e = piVar2;
        this.f = piVar3;
        this.g = piVar4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
