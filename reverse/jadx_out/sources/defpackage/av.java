package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class av extends InputStream {
    public final wb1 d;
    public ma e;
    public final int f;
    public final int g;
    public final int h;
    public g81 i;
    public g81 j;
    public g81 k;
    public final ge l = new ge(0);

    public av(int i, int i2, wb1 wb1Var) {
        if (i != 4096 && i != 8192) {
            s7.h("The dictionary size must be 4096 or 8192");
            throw null;
        }
        if (i2 != 2 && i2 != 3) {
            s7.h("The number of trees must be 2 or 3");
            throw null;
        }
        this.f = i;
        this.g = i2;
        this.h = i2;
        this.d = wb1Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    public final void e() throws IOException {
        if (this.e == null) {
            ab abVarH = bb.h();
            wb1 wb1Var = this.d;
            abVarH.g = new x(vf.h(wb1Var));
            bb bbVarL = abVarH.L();
            try {
                if (this.g == 3) {
                    this.i = g81.t(bbVarL, 256);
                }
                this.j = g81.t(bbVarL, 64);
                this.k = g81.t(bbVarL, 64);
                bbVarL.j();
                bbVarL.close();
                this.e = new ma(wb1Var, ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                try {
                    bbVarL.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        int iE = (int) this.e.e(1);
        if (iE == -1) {
            return;
        }
        ge geVar = this.l;
        if (iE == 1) {
            g81 g81Var = this.i;
            ma maVar = this.e;
            int iB = g81Var != null ? g81Var.B(maVar) : (int) maVar.e(8);
            if (iB == -1) {
                return;
            }
            byte[] bArr = (byte[]) geVar.c;
            int i = geVar.b;
            bArr[i] = (byte) iB;
            geVar.b = (i + 1) % 32768;
            return;
        }
        int i2 = this.f == 4096 ? 6 : 7;
        int iJ = (int) this.e.j(i2);
        int iB2 = this.k.B(this.e);
        if (iB2 != -1 || iJ > 0) {
            int i3 = (iB2 << i2) | iJ;
            int iB3 = this.j.B(this.e);
            if (iB3 == 63) {
                long j = this.e.j(8);
                if (j == -1) {
                    return;
                } else {
                    iB3 = c.h(iB3, j);
                }
            }
            int i4 = iB3 + this.h;
            int i5 = geVar.b - (i3 + 1);
            int i6 = i4 + i5;
            while (i5 < i6) {
                byte[] bArr2 = (byte[]) geVar.c;
                int i7 = geVar.b;
                bArr2[i7] = bArr2[(i5 + 32768) % 32768];
                geVar.b = (i7 + 1) % 32768;
                i5++;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        ge geVar = this.l;
        if (geVar.a == geVar.b) {
            try {
                e();
            } catch (IllegalArgumentException e) {
                throw new IOException("bad IMPLODE stream", e);
            }
        }
        int i = geVar.a;
        if (i == geVar.b) {
            return -1;
        }
        byte b = ((byte[]) geVar.c)[i];
        geVar.a = (i + 1) % 32768;
        return b & 255;
    }
}
