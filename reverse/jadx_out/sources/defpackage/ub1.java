package defpackage;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.zip.ZipException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class ub1 implements t21 {
    public static final sb1 e;
    public static final /* synthetic */ ub1[] f;
    public final sb d;

    static {
        sb sbVar = sb.i;
        sb1 sb1Var = new sb1("BEST_EFFORT", 0, sbVar);
        e = sb1Var;
        ub1 ub1Var = new ub1("STRICT_FOR_KNOW_EXTRA_FIELDS", 1, sbVar);
        sb sbVar2 = sb.h;
        f = new ub1[]{sb1Var, ub1Var, new tb1("ONLY_PARSEABLE_LENIENT", 2, sbVar2), new ub1("ONLY_PARSEABLE_STRICT", 3, sbVar2), new ub1("DRACONIC", 4, sb.g)};
    }

    public ub1(String str, int i, sb sbVar) {
        this.d = sbVar;
    }

    public static dc1 b(dc1 dc1Var, byte[] bArr, int i, int i2) {
        try {
            ev.a(dc1Var, bArr, i, i2);
            return dc1Var;
        } catch (ZipException unused) {
            y21 y21Var = new y21();
            y21Var.d = dc1Var.a();
            y21Var.e = ic1.a(Arrays.copyOfRange(bArr, i, i2 + i));
            return y21Var;
        }
    }

    public static ub1 valueOf(String str) {
        return (ub1) Enum.valueOf(ub1.class, str);
    }

    public static ub1[] values() {
        return (ub1[]) f.clone();
    }

    @Override // defpackage.t21
    public final dc1 a(int i, int i2, int i3, byte[] bArr) {
        return this.d.a(i, i2, i3, bArr);
    }

    public final dc1 c(gc1 gc1Var) {
        Supplier supplier = (Supplier) ev.a.get(gc1Var);
        dc1 dc1Var = supplier != null ? (dc1) supplier.get() : null;
        if (dc1Var != null) {
            return dc1Var;
        }
        y21 y21Var = new y21();
        y21Var.d = gc1Var;
        return y21Var;
    }

    public dc1 d(dc1 dc1Var, byte[] bArr, int i, int i2) {
        ev.a(dc1Var, bArr, i, i2);
        return dc1Var;
    }
}
