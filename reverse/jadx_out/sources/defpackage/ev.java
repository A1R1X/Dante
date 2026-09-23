package defpackage;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ev {
    public static final ConcurrentHashMap a;
    public static final dc1[] b;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        concurrentHashMap.put(q8.j, new dv(0));
        concurrentHashMap.put(kb1.k, new dv(9));
        concurrentHashMap.put(lb1.g, new dv(10));
        concurrentHashMap.put(r40.d, new dv(11));
        concurrentHashMap.put(q21.g, new dv(12));
        concurrentHashMap.put(p21.g, new dv(13));
        concurrentHashMap.put(rb1.h, new dv(1));
        concurrentHashMap.put(hb1.g, new dv(2));
        concurrentHashMap.put(ib1.f, new dv(3));
        concurrentHashMap.put(ib1.g, new dv(4));
        concurrentHashMap.put(ib1.h, new dv(5));
        concurrentHashMap.put(jb1.g, new dv(6));
        concurrentHashMap.put(ib1.i, new dv(7));
        concurrentHashMap.put(zp0.g, new dv(8));
        b = new dc1[0];
    }

    public static void a(dc1 dc1Var, byte[] bArr, int i, int i2) throws ZipException {
        try {
            dc1Var.e(bArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ((ZipException) new ZipException("Failed to parse corrupt ZIP extra field of type " + Integer.toHexString(dc1Var.a().d)).initCause(e));
        }
    }

    public static dc1[] b(byte[] bArr, ub1 ub1Var) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i > length - 4) {
                break;
            }
            gc1 gc1Var = new gc1(i, bArr);
            int i2 = i + 4;
            int i3 = new gc1(i + 2, bArr).d;
            if (i2 + i3 > length) {
                dc1 dc1VarA = ub1Var.a(i, length - i, i3, bArr);
                if (dc1VarA != null) {
                    arrayList.add(dc1VarA);
                }
            } else {
                try {
                    dc1 dc1VarC = ub1Var.c(gc1Var);
                    Objects.requireNonNull(dc1VarC, "createExtraField must not return null");
                    dc1 dc1VarD = ub1Var.d(dc1VarC, bArr, i2, i3);
                    Objects.requireNonNull(dc1VarD, "fill must not return null");
                    arrayList.add(dc1VarD);
                    i += i3 + 4;
                } catch (IllegalAccessException | InstantiationException e) {
                    throw ((ZipException) new ZipException(e.getMessage()).initCause(e));
                }
            }
        }
        return (dc1[]) arrayList.toArray(b);
    }
}
