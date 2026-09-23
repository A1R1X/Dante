package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class bb extends bn0 {
    public long d;
    public long e;
    public final long f;
    public boolean g;

    public bb(InputStream inputStream, long j, boolean z) {
        super(inputStream);
        this.d = 0L;
        this.f = j;
        this.g = z;
    }

    public static ab h() {
        ab abVar = new ab();
        abVar.h = -1L;
        abVar.i = true;
        return abVar;
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        if (!l()) {
            return ((FilterInputStream) this).in.available();
        }
        j();
        return 0;
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.g) {
            ((FilterInputStream) this).in.close();
        }
    }

    @Override // defpackage.bn0
    public final synchronized void e(int i) {
        if (i != -1) {
            this.d += i;
        }
    }

    public final synchronized long j() {
        return this.d;
    }

    public final boolean l() {
        long j = this.f;
        return j >= 0 && j() >= j;
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.e = this.d;
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (l()) {
            j();
            return -1;
        }
        long jMin = i2;
        long j = this.f;
        if (j >= 0) {
            jMin = Math.min(jMin, j - j());
        }
        return super.read(bArr, i, (int) jMin);
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.d = this.e;
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        long jSkip;
        long j2 = this.f;
        if (j2 >= 0) {
            j = Math.min(j, j2 - j());
        }
        jSkip = ((FilterInputStream) this).in.skip(j);
        this.d += jSkip;
        return jSkip;
    }

    public final String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (l()) {
            j();
            return -1;
        }
        return super.read();
    }
}
