package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a20 implements Closeable {
    public static final Logger i = Logger.getLogger(i10.class.getName());
    public final ob d;
    public final hb e;
    public int f;
    public boolean g;
    public final z00 h;

    public a20(tn0 tn0Var) {
        tn0Var.getClass();
        this.d = tn0Var;
        hb hbVar = new hb();
        this.e = hbVar;
        this.f = 16384;
        this.h = new z00(hbVar);
    }

    public final synchronized void A(int i2, int i3) {
        if (i3 == 0) {
            throw null;
        }
        if (this.g) {
            throw new IOException("closed");
        }
        if (gg0.u(i3) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        j(i2, 4, 3, 0);
        this.d.writeInt(gg0.u(i3));
        this.d.flush();
    }

    public final synchronized void B(int i2, long j) {
        if (this.g) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        j(i2, 4, 8, 0);
        this.d.writeInt((int) j);
        this.d.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.g = true;
        this.d.close();
    }

    public final synchronized void e(rs0 rs0Var) {
        try {
            rs0Var.getClass();
            if (this.g) {
                throw new IOException("closed");
            }
            int i2 = this.f;
            int i3 = rs0Var.a;
            if ((i3 & 32) != 0) {
                i2 = rs0Var.b[5];
            }
            this.f = i2;
            if (((i3 & 2) != 0 ? rs0Var.b[1] : -1) != -1) {
                z00 z00Var = this.h;
                int i4 = (i3 & 2) != 0 ? rs0Var.b[1] : -1;
                z00Var.getClass();
                int iMin = Math.min(i4, 16384);
                int i5 = z00Var.d;
                if (i5 != iMin) {
                    if (iMin < i5) {
                        z00Var.b = Math.min(z00Var.b, iMin);
                    }
                    z00Var.c = true;
                    z00Var.d = iMin;
                    int i6 = z00Var.h;
                    if (iMin < i6) {
                        if (iMin == 0) {
                            r00[] r00VarArr = z00Var.e;
                            o8.Q(r00VarArr, null, 0, r00VarArr.length);
                            z00Var.f = z00Var.e.length - 1;
                            z00Var.g = 0;
                            z00Var.h = 0;
                        } else {
                            z00Var.a(i6 - iMin);
                        }
                    }
                }
            }
            j(0, 0, 4, 1);
            this.d.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() {
        if (this.g) {
            throw new IOException("closed");
        }
        this.d.flush();
    }

    public final synchronized void h(boolean z, int i2, hb hbVar, int i3) {
        if (this.g) {
            throw new IOException("closed");
        }
        j(i2, i3, 0, z ? 1 : 0);
        if (i3 > 0) {
            ob obVar = this.d;
            hbVar.getClass();
            obVar.k(i3, hbVar);
        }
    }

    public final void j(int i2, int i3, int i4, int i5) {
        Level level = Level.FINE;
        Logger logger = i;
        if (logger.isLoggable(level)) {
            logger.fine(i10.a(false, i2, i3, i4, i5));
        }
        if (i3 > this.f) {
            s7.j("FRAME_SIZE_ERROR length > ", this.f, ": ", i3);
            return;
        }
        if ((Integer.MIN_VALUE & i2) != 0) {
            s7.c(c40.k("reserved bit set: ", i2));
            return;
        }
        byte[] bArr = j31.a;
        ob obVar = this.d;
        obVar.getClass();
        obVar.writeByte((i3 >>> 16) & 255);
        obVar.writeByte((i3 >>> 8) & 255);
        obVar.writeByte(i3 & 255);
        obVar.writeByte(i4 & 255);
        obVar.writeByte(i5 & 255);
        obVar.writeInt(i2 & Integer.MAX_VALUE);
    }

    public final synchronized void l(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            throw null;
        }
        if (this.g) {
            throw new IOException("closed");
        }
        if (gg0.u(i3) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        j(0, bArr.length + 8, 7, 0);
        this.d.writeInt(i2);
        this.d.writeInt(gg0.u(i3));
        if (bArr.length != 0) {
            this.d.write(bArr);
        }
        this.d.flush();
    }

    public final synchronized void p(boolean z, int i2, ArrayList arrayList) {
        if (this.g) {
            throw new IOException("closed");
        }
        this.h.d(arrayList);
        long j = this.e.e;
        long jMin = Math.min(this.f, j);
        int i3 = j == jMin ? 4 : 0;
        if (z) {
            i3 |= 1;
        }
        j(i2, (int) jMin, 1, i3);
        this.d.k(jMin, this.e);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.f, j2);
                j2 -= jMin2;
                j(i2, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.d.k(jMin2, this.e);
            }
        }
    }

    public final synchronized void z(int i2, int i3, boolean z) {
        if (this.g) {
            throw new IOException("closed");
        }
        j(0, 8, 6, z ? 1 : 0);
        this.d.writeInt(i2);
        this.d.writeInt(i3);
        this.d.flush();
    }
}
