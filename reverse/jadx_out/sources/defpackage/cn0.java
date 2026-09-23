package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cn0 {
    public static final cn0 d;
    public static final cn0 e;
    public static final /* synthetic */ cn0[] f;

    static {
        cn0 cn0Var = new cn0("MODERN", 0);
        d = cn0Var;
        cn0 cn0Var2 = new cn0("LEGACY", 1);
        e = cn0Var2;
        f = new cn0[]{cn0Var, cn0Var2};
    }

    public static cn0 valueOf(String str) {
        return (cn0) Enum.valueOf(cn0.class, str);
    }

    public static cn0[] values() {
        return (cn0[]) f.clone();
    }
}
