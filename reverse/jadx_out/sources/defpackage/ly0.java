package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ly0 {
    public static final td0 a = cc1.b(Charset.defaultCharset());
    public static final gq b = new gq(27);

    public static String a(byte[] bArr, int i, int i2) {
        try {
            try {
                return b(bArr, i, i2, a);
            } catch (IOException unused) {
                return b(bArr, i, i2, b);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static String b(byte[] bArr, int i, int i2, bc1 bc1Var) {
        int i3 = 0;
        for (int i4 = i; i3 < i2 && bArr[i4] != 0; i4++) {
            i3++;
        }
        if (i3 <= 0) {
            return "";
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return bc1Var.b(bArr2);
    }

    public static long c(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        long j = 0;
        if (i2 < 2) {
            s7.h(gg0.b(i2, "Length ", " must be at least 2"));
            return 0L;
        }
        if (bArr[i] == 0) {
            return 0L;
        }
        int i4 = i;
        while (i4 < i3 && bArr[i4] == 32) {
            i4++;
        }
        byte b2 = bArr[i3 - 1];
        while (i4 < i3 && (b2 == 0 || b2 == 32)) {
            b2 = bArr[i3 - 2];
            i3--;
        }
        while (i4 < i3) {
            byte b3 = bArr[i4];
            if (b3 < 48 || b3 > 55) {
                throw new IllegalArgumentException("Invalid byte " + ((int) b3) + " at offset " + (i4 - i) + " in '" + new String(bArr, i, i2, Charset.defaultCharset()).replace("\u0000", "{NUL}") + "' len=" + i2);
            }
            j = (j << 3) + (b3 - 48);
            i4++;
        }
        return j;
    }

    public static long d(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i];
        if ((b2 & 128) == 0) {
            return c(bArr, i, i2);
        }
        boolean z = b2 == -1;
        if (i2 < 9) {
            if (i2 >= 9) {
                throw new IllegalArgumentException("At offset " + i + ", " + i2 + " byte binary number exceeds maximum signed long value");
            }
            long jPow = 0;
            for (int i3 = 1; i3 < i2; i3++) {
                jPow = (jPow << 8) + (bArr[i + i3] & 255);
            }
            if (z) {
                jPow = (jPow - 1) ^ (((long) Math.pow(2.0d, (i2 - 1) * 8.0d)) - 1);
            }
            return z ? -jPow : jPow;
        }
        int i4 = i2 - 1;
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i + 1, bArr2, 0, i4);
        BigInteger bigInteger = new BigInteger(bArr2);
        if (z) {
            bigInteger = bigInteger.add(BigInteger.valueOf(-1L)).not();
        }
        if (bigInteger.bitLength() <= 63) {
            long jLongValue = bigInteger.longValue();
            return z ? -jLongValue : jLongValue;
        }
        throw new IllegalArgumentException("At offset " + i + ", " + i2 + " byte binary number exceeds maximum signed long value");
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x012a, code lost:
    
        defpackage.s7.x("Failed to read Paxheader. Encountered a non-number while reading length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x012f, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap e(defpackage.iy0 r18, java.util.ArrayList r19, java.util.HashMap r20, long r21) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly0.e(iy0, java.util.ArrayList, java.util.HashMap, long):java.util.HashMap");
    }

    public static long[] f(InputStream inputStream) {
        long j = 0;
        long j2 = 0;
        while (true) {
            int i = inputStream.read();
            if (i == 10) {
                return new long[]{j2, j + 1};
            }
            j++;
            if (i == -1) {
                s7.x("Unexpected EOF when reading parse information of 1.X PAX format");
                return null;
            }
            if (i < 48 || i > 57) {
                break;
            }
            j2 = (j2 * 10) + (i - 48);
        }
        s7.x("Corrupted TAR archive. Non-numeric value in sparse headers block");
        return null;
    }

    public static List g(byte[] bArr, int i, int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (i3 * 24) + i;
            try {
                long jD = d(bArr, i4, 12);
                long jD2 = d(bArr, i4 + 12, 12);
                ky0 ky0Var = new ky0(jD, jD2);
                if (jD < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative offset");
                }
                if (jD2 < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative numbytes");
                }
                arrayList.add(ky0Var);
            } catch (IllegalArgumentException e) {
                throw new IOException("Corrupted TAR archive, sparse entry is invalid", e);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
