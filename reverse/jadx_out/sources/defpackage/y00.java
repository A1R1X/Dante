package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y00 {
    public final un0 c;
    public int f;
    public int g;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public r00[] d = new r00[8];
    public int e = 7;

    public y00(u10 u10Var) {
        this.c = new un0(u10Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                r00 r00Var = this.d[length];
                r00Var.getClass();
                int i4 = r00Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            r00[] r00VarArr = this.d;
            System.arraycopy(r00VarArr, i2 + 1, r00VarArr, i2 + 1 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final rb b(int i) throws IOException {
        if (i >= 0) {
            r00[] r00VarArr = a10.a;
            if (i <= r00VarArr.length - 1) {
                return r00VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - a10.a.length);
        if (length >= 0) {
            r00[] r00VarArr2 = this.d;
            if (length < r00VarArr2.length) {
                r00 r00Var = r00VarArr2[length];
                r00Var.getClass();
                return r00Var.a;
            }
        }
        s7.r("Header index too large ", i + 1);
        return null;
    }

    public final void c(r00 r00Var) {
        this.b.add(r00Var);
        int i = r00Var.c;
        int i2 = this.a;
        if (i > i2) {
            r00[] r00VarArr = this.d;
            o8.Q(r00VarArr, null, 0, r00VarArr.length);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        r00[] r00VarArr2 = this.d;
        if (i3 > r00VarArr2.length) {
            r00[] r00VarArr3 = new r00[r00VarArr2.length * 2];
            System.arraycopy(r00VarArr2, 0, r00VarArr3, r00VarArr2.length, r00VarArr2.length);
            this.e = this.d.length - 1;
            this.d = r00VarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = r00Var;
        this.f++;
        this.g += i;
    }

    public final rb d() {
        un0 un0Var = this.c;
        byte b = un0Var.readByte();
        byte[] bArr = j31.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i, 127);
        if (!z) {
            return un0Var.d(jE);
        }
        hb hbVar = new hb();
        int[] iArr = e20.a;
        un0Var.getClass();
        ge geVar = e20.c;
        ge geVar2 = geVar;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = un0Var.readByte();
            byte[] bArr2 = j31.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                ge[] geVarArr = (ge[]) geVar2.c;
                geVarArr.getClass();
                geVar2 = geVarArr[(i2 >>> (i3 - 8)) & 255];
                geVar2.getClass();
                if (((ge[]) geVar2.c) == null) {
                    hbVar.E(geVar2.a);
                    i3 -= geVar2.b;
                    geVar2 = geVar;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            ge[] geVarArr2 = (ge[]) geVar2.c;
            geVarArr2.getClass();
            ge geVar3 = geVarArr2[(i2 << (8 - i3)) & 255];
            geVar3.getClass();
            int i4 = geVar3.b;
            if (((ge[]) geVar3.c) != null || i4 > i3) {
                break;
            }
            hbVar.E(geVar3.a);
            i3 -= i4;
            geVar2 = geVar;
        }
        return hbVar.d(hbVar.e);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.c.readByte();
            byte[] bArr = j31.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
