package defpackage;

import java.io.Serializable;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bg0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ tf b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Comparator d;

    public /* synthetic */ bg0(Comparator comparator, tf tfVar, Serializable serializable, int i) {
        this.a = i;
        this.d = comparator;
        this.b = tfVar;
        this.c = serializable;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        Comparator comparator = this.d;
        Serializable serializable = this.c;
        tf tfVar = this.b;
        switch (i) {
            case 0:
                String str = (String) serializable;
                int iCompare = ((c4) comparator).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                yf0 yf0Var = (yf0) ((d30) obj2).b;
                String strL3 = tf.l3(str, yf0Var.a, yf0Var.b, yf0Var.c.a);
                String strConcat = pw0.s0(strL3) ? "" : strL3.concat("|promoted_at");
                Long lValueOf = Long.valueOf(pw0.s0(strConcat) ? 0L : tfVar.o3(strConcat));
                yf0 yf0Var2 = (yf0) ((d30) obj).b;
                String strL32 = tf.l3(str, yf0Var2.a, yf0Var2.b, yf0Var2.c.a);
                String strConcat2 = pw0.s0(strL32) ? "" : strL32.concat("|promoted_at");
                return z11.h(lValueOf, Long.valueOf(pw0.s0(strConcat2) ? 0L : tfVar.o3(strConcat2)));
            case 1:
                String str2 = (String) serializable;
                int iCompare2 = ((bg0) comparator).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                d30 d30Var = (d30) obj2;
                yf0 yf0Var3 = (yf0) d30Var.b;
                double dK0 = tf.K0(tfVar, str2, yf0Var3.a, yf0Var3.b, yf0Var3.c.a);
                yf0 yf0Var4 = (yf0) d30Var.b;
                Double dValueOf = Double.valueOf((tf.N0(tfVar, str2, yf0Var4.a, yf0Var4.b, yf0Var4.c.a) * 1.7d) + dK0);
                d30 d30Var2 = (d30) obj;
                yf0 yf0Var5 = (yf0) d30Var2.b;
                double dK02 = tf.K0(tfVar, str2, yf0Var5.a, yf0Var5.b, yf0Var5.c.a);
                yf0 yf0Var6 = (yf0) d30Var2.b;
                return z11.h(dValueOf, Double.valueOf((tf.N0(tfVar, str2, yf0Var6.a, yf0Var6.b, yf0Var6.c.a) * 1.7d) + dK02));
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) serializable;
                int iCompare3 = ((lk0) comparator).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                m81 m81Var = (m81) obj2;
                double dJ1 = tf.J1(tfVar, m81Var);
                Double d = (Double) linkedHashMap.get(m81Var.a);
                Double dValueOf2 = Double.valueOf(((d != null ? d.doubleValue() : 0.0d) * 0.55d) + dJ1);
                m81 m81Var2 = (m81) obj;
                double dJ12 = tf.J1(tfVar, m81Var2);
                Double d2 = (Double) linkedHashMap.get(m81Var2.a);
                return z11.h(dValueOf2, Double.valueOf(((d2 != null ? d2.doubleValue() : 0.0d) * 0.55d) + dJ12));
        }
    }
}
