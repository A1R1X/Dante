package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jk0 {
    public static final jk0 d;
    public static final jk0 e;
    public static final jk0 f;
    public static final /* synthetic */ jk0[] g;

    static {
        jk0 jk0Var = new jk0("OURS", 0);
        d = jk0Var;
        jk0 jk0Var2 = new jk0("FOREIGN", 1);
        e = jk0Var2;
        jk0 jk0Var3 = new jk0("UNKNOWN", 2);
        f = jk0Var3;
        g = new jk0[]{jk0Var, jk0Var2, jk0Var3};
    }

    public static jk0 valueOf(String str) {
        return (jk0) Enum.valueOf(jk0.class, str);
    }

    public static jk0[] values() {
        return (jk0[]) g.clone();
    }
}
