package defpackage;

import java.util.Arrays;
import java.util.Calendar;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ic1 {
    public static final long a = b(2162688);
    public static final /* synthetic */ int b = 0;

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public static long b(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static void c(byte[] bArr) {
        int length = bArr.length - 1;
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b2 = bArr[i];
            int i2 = length - i;
            bArr[i] = bArr[i2];
            bArr[i2] = b2;
        }
    }

    public static boolean d(vb1 vb1Var) {
        int i = vb1Var.d;
        if (i != 0) {
            fc1 fc1Var = fc1.e;
            if (i != 1) {
                fc1 fc1Var2 = fc1.e;
                if (i != 6 && i != 8) {
                    fc1 fc1Var3 = fc1.e;
                    if (i != 9) {
                        fc1 fc1Var4 = fc1.e;
                        if (i != 12) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static byte e(int i) {
        if (i <= 255 && i >= 0) {
            return i < 128 ? (byte) i : (byte) (i - 256);
        }
        s7.h(gg0.b(i, "Can only convert non-negative integers between [0,255] to byte: [", "]"));
        return (byte) 0;
    }
}
