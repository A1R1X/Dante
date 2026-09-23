package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z00 {
    public final hb a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public r00[] e = new r00[8];
    public int f = 7;

    public z00(hb hbVar) {
        this.a = hbVar;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                r00 r00Var = this.e[length];
                r00Var.getClass();
                i -= r00Var.c;
                int i4 = this.h;
                r00 r00Var2 = this.e[length];
                r00Var2.getClass();
                this.h = i4 - r00Var2.c;
                this.g--;
                i3++;
                length--;
            }
            r00[] r00VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(r00VarArr, i5, r00VarArr, i5 + i3, this.g);
            r00[] r00VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(r00VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(r00 r00Var) {
        int i = r00Var.c;
        int i2 = this.d;
        if (i > i2) {
            r00[] r00VarArr = this.e;
            o8.Q(r00VarArr, null, 0, r00VarArr.length);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        r00[] r00VarArr2 = this.e;
        if (i3 > r00VarArr2.length) {
            r00[] r00VarArr3 = new r00[r00VarArr2.length * 2];
            System.arraycopy(r00VarArr2, 0, r00VarArr3, r00VarArr2.length, r00VarArr2.length);
            this.f = this.e.length - 1;
            this.e = r00VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = r00Var;
        this.g++;
        this.h += i;
    }

    public final void c(rb rbVar) throws EOFException {
        rbVar.getClass();
        int[] iArr = e20.a;
        int iB = rbVar.b();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iB; i++) {
            byte bE = rbVar.e(i);
            byte[] bArr = j31.a;
            j2 += e20.b[bE & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iB2 = rbVar.b();
        hb hbVar = this.a;
        if (i2 >= iB2) {
            e(rbVar.b(), 127, 0);
            rbVar.j(hbVar, rbVar.b());
            return;
        }
        hb hbVar2 = new hb();
        int[] iArr2 = e20.a;
        int iB3 = rbVar.b();
        int i3 = 0;
        for (int i4 = 0; i4 < iB3; i4++) {
            byte bE2 = rbVar.e(i4);
            byte[] bArr2 = j31.a;
            int i5 = bE2 & 255;
            int i6 = e20.a[i5];
            byte b = e20.b[i5];
            j = (j << b) | i6;
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                hbVar2.E((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            hbVar2.E((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        rb rbVarD = hbVar2.d(hbVar2.e);
        e(rbVarD.b(), 127, 128);
        rbVarD.j(hbVar, rbVarD.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.util.ArrayList r14) throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z00.d(java.util.ArrayList):void");
    }

    public final void e(int i, int i2, int i3) {
        hb hbVar = this.a;
        if (i < i2) {
            hbVar.E(i | i3);
            return;
        }
        hbVar.E(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            hbVar.E(128 | (i4 & 127));
            i4 >>>= 7;
        }
        hbVar.E(i4);
    }
}
