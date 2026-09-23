package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class vl {
    public static final String a = StandardCharsets.US_ASCII.name();

    public static long a(byte[] bArr, boolean z) {
        if (bArr.length % 2 != 0) {
            throw new UnsupportedOperationException();
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (!z) {
            for (int i = 0; i < bArrCopyOf.length; i += 2) {
                byte b = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b;
            }
        }
        long j = bArrCopyOf[0] & 255;
        for (int i3 = 1; i3 < bArrCopyOf.length; i3++) {
            j = (j << 8) | (bArrCopyOf[i3] & 255);
        }
        return j;
    }
}
