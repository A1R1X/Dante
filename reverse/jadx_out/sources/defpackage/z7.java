package defpackage;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class z7 extends FilterInputStream {
    public final byte[] d;
    public long e;
    public final Charset f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(InputStream inputStream, String str) {
        super(inputStream);
        int i = qd.a;
        Charset charsetForName = str != null ? Charset.forName(str) : Charset.defaultCharset();
        this.d = new byte[1];
        this.f = charsetForName == null ? Charset.defaultCharset() : charsetForName;
    }

    public boolean e(x7 x7Var) {
        return true;
    }

    public final void h(long j) {
        if (j != -1) {
            this.e += j;
        }
    }

    public abstract x7 j();

    public final void l(long j) {
        this.e -= j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        byte[] bArr = this.d;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
    }
}
