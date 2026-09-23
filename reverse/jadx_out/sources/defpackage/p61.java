package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class p61 {
    public static final ox0 a = new ox0(new yo(14));

    public static i61 a(i61 i61Var, i61 i61Var2) {
        String str = i61Var.a;
        if (pw0.s0(str)) {
            str = i61Var2.a;
        }
        String str2 = str;
        int i = i61Var.b;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i61Var2.b;
        long j = i61Var.c;
        Long lValueOf = Long.valueOf(j);
        if (j < 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : i61Var2.c;
        long j2 = i61Var.d;
        Long lValueOf2 = Long.valueOf(j2);
        if (j2 < 0) {
            lValueOf2 = null;
        }
        long jLongValue2 = lValueOf2 != null ? lValueOf2.longValue() : i61Var2.d;
        long j3 = i61Var.e;
        Long lValueOf3 = Long.valueOf(j3);
        if (j3 < 0) {
            lValueOf3 = null;
        }
        long jLongValue3 = lValueOf3 != null ? lValueOf3.longValue() : i61Var2.e;
        long j4 = i61Var.f;
        Long lValueOf4 = j4 >= 0 ? Long.valueOf(j4) : null;
        long jLongValue4 = lValueOf4 != null ? lValueOf4.longValue() : i61Var2.f;
        String str3 = i61Var.g;
        if (pw0.s0(str3)) {
            str3 = i61Var2.g;
        }
        return new i61(str2, iIntValue, jLongValue, jLongValue2, jLongValue3, jLongValue4, str3);
    }
}
