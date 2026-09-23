package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class un0 implements pb {
    public final nv0 d;
    public final hb e;
    public boolean f;

    public un0(nv0 nv0Var) {
        nv0Var.getClass();
        this.d = nv0Var;
        this.e = new hb();
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.d.a();
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) {
        hbVar.getClass();
        if (j < 0) {
            s7.n(j, "byteCount < 0: ");
            return 0L;
        }
        if (this.f) {
            s7.q("closed");
            return 0L;
        }
        hb hbVar2 = this.e;
        if (hbVar2.e == 0 && this.d.b(8192L, hbVar2) == -1) {
            return -1L;
        }
        return hbVar2.b(Math.min(j, hbVar2.e), hbVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.d.close();
        hb hbVar = this.e;
        hbVar.skip(hbVar.e);
    }

    @Override // defpackage.pb
    public final rb d(long j) throws EOFException {
        s(j);
        return this.e.d(j);
    }

    public final boolean e() {
        if (this.f) {
            s7.q("closed");
            return false;
        }
        hb hbVar = this.e;
        return hbVar.h() && this.d.b(8192L, hbVar) == -1;
    }

    @Override // defpackage.pb
    public final String g() {
        return m(Long.MAX_VALUE);
    }

    public final long h(byte b, long j, long j2) {
        if (this.f) {
            s7.q("closed");
            return 0L;
        }
        if (0 > j2) {
            s7.n(j2, "fromIndex=0 toIndex=");
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            hb hbVar = this.e;
            byte b2 = b;
            long j3 = j2;
            long jL = hbVar.l(b2, jMax, j3);
            if (jL != -1) {
                return jL;
            }
            long j4 = hbVar.e;
            if (j4 >= j3 || this.d.b(8192L, hbVar) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f;
    }

    public final int j() throws EOFException {
        s(4L);
        int i = this.e.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public final boolean l(long j) {
        hb hbVar;
        if (j < 0) {
            s7.n(j, "byteCount < 0: ");
            return false;
        }
        if (this.f) {
            s7.q("closed");
            return false;
        }
        do {
            hbVar = this.e;
            if (hbVar.e >= j) {
                return true;
            }
        } while (this.d.b(8192L, hbVar) != -1);
        return false;
    }

    @Override // defpackage.pb
    public final String m(long j) throws EOFException {
        if (j < 0) {
            s7.n(j, "limit < 0: ");
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jH = h((byte) 10, 0L, j2);
        hb hbVar = this.e;
        if (jH != -1) {
            return b.a(jH, hbVar);
        }
        if (j2 < Long.MAX_VALUE && l(j2) && hbVar.j(j2 - 1) == 13 && l(j2 + 1) && hbVar.j(j2) == 10) {
            return b.a(j2, hbVar);
        }
        hb hbVar2 = new hb();
        hbVar.e(hbVar2, 0L, Math.min(32L, hbVar.e));
        throw new EOFException("\\n not found: limit=" + Math.min(hbVar.e, j) + " content=" + hbVar2.d(hbVar2.e).c() + (char) 8230);
    }

    @Override // defpackage.pb
    public final int o(ig0 ig0Var) throws EOFException {
        ig0Var.getClass();
        if (this.f) {
            s7.q("closed");
            return 0;
        }
        while (true) {
            hb hbVar = this.e;
            int iB = b.b(hbVar, ig0Var, true);
            if (iB != -2) {
                if (iB != -1) {
                    hbVar.skip(ig0Var.d[iB].b());
                    return iB;
                }
            } else if (this.d.b(8192L, hbVar) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        hb hbVar = this.e;
        if (hbVar.e == 0 && this.d.b(8192L, hbVar) == -1) {
            return -1;
        }
        return hbVar.read(byteBuffer);
    }

    @Override // defpackage.pb
    public final byte readByte() throws EOFException {
        s(1L);
        return this.e.readByte();
    }

    @Override // defpackage.pb
    public final int readInt() throws EOFException {
        s(4L);
        return this.e.readInt();
    }

    @Override // defpackage.pb
    public final short readShort() throws EOFException {
        s(2L);
        return this.e.readShort();
    }

    @Override // defpackage.pb
    public final void s(long j) throws EOFException {
        if (l(j)) {
            return;
        }
        s7.a();
    }

    @Override // defpackage.pb
    public final void skip(long j) throws EOFException {
        if (this.f) {
            s7.q("closed");
            return;
        }
        while (j > 0) {
            hb hbVar = this.e;
            if (hbVar.e == 0 && this.d.b(8192L, hbVar) == -1) {
                s7.a();
                return;
            } else {
                long jMin = Math.min(j, hbVar.e);
                hbVar.skip(jMin);
                j -= jMin;
            }
        }
    }

    public final String toString() {
        return "buffer(" + this.d + ')';
    }

    @Override // defpackage.pb
    public final long w() throws EOFException {
        hb hbVar;
        byte bJ;
        s(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zL = l(i2);
            hbVar = this.e;
            if (!zL) {
                break;
            }
            bJ = hbVar.j(i);
            if ((bJ < 48 || bJ > 57) && ((bJ < 97 || bJ > 102) && (bJ < 65 || bJ > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            z30.j(16);
            z30.j(16);
            String string = Integer.toString(bJ, 16);
            string.getClass();
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return hbVar.w();
    }

    @Override // defpackage.pb
    public final String x(Charset charset) {
        nv0 nv0Var = this.d;
        hb hbVar = this.e;
        hbVar.D(nv0Var);
        return hbVar.z(hbVar.e, charset);
    }

    @Override // defpackage.pb
    public final InputStream y() {
        return new gb(this, 1);
    }
}
