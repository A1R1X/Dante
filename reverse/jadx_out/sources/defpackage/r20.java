package defpackage;

import java.io.File;
import java.io.InputStream;
import java.util.function.Supplier;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class r20 {
    public static final byte[] a;
    public static final q20 b;
    public static final byte[] c;

    /* JADX WARN: Type inference failed for: r1v1, types: [q20] */
    static {
        char c2 = File.separatorChar;
        a = new byte[0];
        System.lineSeparator();
        ew0.e.getClass();
        ew0.d.getClass();
        final dv dvVar = new dv(15);
        final int i = 0;
        b = new ThreadLocal() { // from class: q20
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                int i2 = i;
                ((dv) dvVar).getClass();
                switch (i2) {
                    case 0:
                        return new byte[8192];
                    default:
                        return new char[8192];
                }
            }
        };
        c = new byte[8192];
        final dv dvVar2 = new dv(16);
        final int i2 = 1;
        new ThreadLocal() { // from class: q20
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                int i22 = i2;
                ((dv) dvVar2).getClass();
                switch (i22) {
                    case 0:
                        return new byte[8192];
                    default:
                        return new char[8192];
                }
            }
        };
    }

    public static long a(InputStream inputStream, long j, Supplier supplier) {
        if (j < 0) {
            throw new IllegalArgumentException("Skip count must be non-negative, actual: " + j);
        }
        long j2 = j;
        while (j2 > 0) {
            long j3 = inputStream.read((byte[]) supplier.get(), 0, (int) Math.min(j2, r4.length));
            if (j3 < 0) {
                break;
            }
            j2 -= j3;
        }
        return j - j2;
    }
}
