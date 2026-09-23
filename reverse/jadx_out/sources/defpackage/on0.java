package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class on0 {
    public static final y d;

    static {
        Integer num = o40.a;
        d = (num == null || num.intValue() >= 34) ? new eh0() : new hv();
    }

    public abstract int a(int i);

    public float b() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int c();

    public int d(int i, int i2) {
        int iC;
        int i3;
        int iA;
        if (i2 <= i) {
            s7.c(wa.c(Integer.valueOf(i), Integer.valueOf(i2)));
            return 0;
        }
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iA = a(31 - Integer.numberOfLeadingZeros(i4));
            } else {
                do {
                    iC = c() >>> 1;
                    i3 = iC % i4;
                } while ((i4 - 1) + (iC - i3) < 0);
                iA = i3;
            }
            return i + iA;
        }
        while (true) {
            int iC2 = c();
            if (i <= iC2 && iC2 < i2) {
                return iC2;
            }
        }
    }

    public long e() {
        return (c() << 32) + c();
    }

    public long f() {
        long jE;
        long j;
        do {
            jE = e() >>> 1;
            j = jE % 8999000000000000L;
        } while ((jE - j) + 8998999999999999L < 0);
        return 1000000000000L + j;
    }
}
