package defpackage;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t7 extends z7 {
    public static final Pattern m = Pattern.compile("^#1/\\d+");
    public static final Pattern n = Pattern.compile("^/\\d+");
    public long g;
    public boolean h;
    public r7 i;
    public byte[] j;
    public long k;
    public final byte[] l;

    public t7(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream, StandardCharsets.US_ASCII.name());
        this.k = -1L;
        this.l = new byte[58];
    }

    public static int p(byte[] bArr, int i, int i2, int i3, boolean z) {
        String strTrim = new String(bArr, i, i2, StandardCharsets.US_ASCII).trim();
        if (strTrim.isEmpty() && z) {
            return 0;
        }
        return z11.A(strTrim, i3);
    }

    public final void A(long j) {
        h(j);
        if (j > 0) {
            this.g += j;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.h) {
            this.h = true;
            ((FilterInputStream) this).in.close();
        }
        this.i = null;
    }

    @Override // defpackage.z7
    public final x7 j() {
        return z();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        r7 r7Var = this.i;
        if (r7Var == null) {
            s7.q("No current ar entry");
            return 0;
        }
        long j = this.k + r7Var.e;
        if (i2 < 0) {
            return -1;
        }
        long j2 = this.g;
        if (j2 >= j) {
            return -1;
        }
        int i3 = ((FilterInputStream) this).in.read(bArr, i, (int) Math.min(i2, j - j2));
        A(i3);
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.r7 z() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7.z():r7");
    }
}
