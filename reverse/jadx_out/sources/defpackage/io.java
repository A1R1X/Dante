package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class io extends InputStream {
    public InputStream d;
    public final ir e;
    public IOException f = null;
    public final byte[] g = new byte[1];

    public io(InputStream inputStream, int i) {
        inputStream.getClass();
        this.d = inputStream;
        this.e = new ir(i);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        InputStream inputStream = this.d;
        if (inputStream == null) {
            throw new qs("Stream closed");
        }
        IOException iOException = this.f;
        if (iOException == null) {
            return inputStream.available();
        }
        throw iOException;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.d = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = this.d;
        if (inputStream == null) {
            throw new qs("Stream closed");
        }
        IOException iOException = this.f;
        if (iOException != null) {
            throw iOException;
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                return -1;
            }
            ir irVar = this.e;
            byte[] bArr2 = (byte[]) irVar.e;
            int i4 = irVar.d;
            int iMin = Math.min(i3, i4);
            int i5 = 0;
            while (i5 < iMin) {
                int i6 = i + i5;
                bArr[i6] = (byte) (bArr[i6] + bArr2[i5]);
                i5++;
            }
            while (i5 < i3) {
                int i7 = i + i5;
                bArr[i7] = (byte) (bArr[i7] + bArr[i7 - i4]);
                i5++;
            }
            if (i3 >= i4) {
                System.arraycopy(bArr, (i + i3) - i4, bArr2, 0, i4);
                return i3;
            }
            int i8 = i4 - i5;
            System.arraycopy(bArr2, i5, bArr2, 0, i8);
            System.arraycopy(bArr, i, bArr2, i8, i3);
            return i3;
        } catch (IOException e) {
            this.f = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.g;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
