package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class iv0 {
    public static final iv0 d;
    public static final iv0 e;
    public static final iv0 f;
    public static final /* synthetic */ iv0[] g;

    static {
        iv0 iv0Var = new iv0("WHITELIST", 0);
        d = iv0Var;
        iv0 iv0Var2 = new iv0("BLACKLIST", 1);
        e = iv0Var2;
        iv0 iv0Var3 = new iv0("UNKNOWN", 2);
        f = iv0Var3;
        g = new iv0[]{iv0Var, iv0Var2, iv0Var3};
    }

    public static iv0 valueOf(String str) {
        return (iv0) Enum.valueOf(iv0.class, str);
    }

    public static iv0[] values() {
        return (iv0[]) g.clone();
    }
}
