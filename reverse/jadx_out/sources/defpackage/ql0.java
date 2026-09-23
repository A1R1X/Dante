package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ql0 {
    public static final ql0 d;
    public static final ql0 e;
    public static final ql0 f;
    public static final /* synthetic */ ql0[] g;

    static {
        ql0 ql0Var = new ql0("CLOUDFLARE", 0);
        d = ql0Var;
        ql0 ql0Var2 = new ql0("PROTON", 1);
        e = ql0Var2;
        ql0 ql0Var3 = new ql0("NONE", 2);
        f = ql0Var3;
        g = new ql0[]{ql0Var, ql0Var2, ql0Var3};
    }

    public static ql0 valueOf(String str) {
        return (ql0) Enum.valueOf(ql0.class, str);
    }

    public static ql0[] values() {
        return (ql0[]) g.clone();
    }
}
