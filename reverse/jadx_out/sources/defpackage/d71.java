package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d71 {
    public static final d71 d;
    public static final d71 e;
    public static final /* synthetic */ d71[] f;

    static {
        d71 d71Var = new d71("BEFORE_FAST_PROXY", 0);
        d = d71Var;
        d71 d71Var2 = new d71("AFTER_FAST_PROXY", 1);
        e = d71Var2;
        f = new d71[]{d71Var, d71Var2};
    }

    public static d71 valueOf(String str) {
        return (d71) Enum.valueOf(d71.class, str);
    }

    public static d71[] values() {
        return (d71[]) f.clone();
    }
}
