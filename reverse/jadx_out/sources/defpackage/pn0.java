package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class pn0 {
    public int a = 0;
    public int b = 0;

    public static final void c(short[] sArr) {
        Arrays.fill(sArr, (short) 1024);
    }

    public final int a(short[] sArr, int i) {
        d();
        short s = sArr[i];
        int i2 = (this.a >>> 11) * s;
        if (Integer.compare(this.b ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) < 0) {
            this.a = i2;
            sArr[i] = (short) (s + ((2048 - s) >>> 5));
            return 0;
        }
        this.a -= i2;
        this.b -= i2;
        sArr[i] = (short) (s - (s >>> 5));
        return 1;
    }

    public final int b(short[] sArr) {
        int iA = 1;
        do {
            iA = a(sArr, iA) | (iA << 1);
        } while (iA < sArr.length);
        return iA - sArr.length;
    }

    public abstract void d();
}
