package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class dn {
    public static final ao a;

    static {
        String property;
        ao aoVar;
        int i = ay0.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            pn pnVar = xp.a;
            m00 m00Var = y90.a;
            m00 m00Var2 = m00Var.h;
            aoVar = m00Var;
            if (m00Var == null) {
                aoVar = cn.l;
            }
        } else {
            aoVar = cn.l;
        }
        a = aoVar;
    }
}
