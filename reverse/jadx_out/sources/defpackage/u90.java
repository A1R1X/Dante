package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u90 {
    public static final u90 d;
    public static final u90 e;
    public static final u90 f;
    public static final /* synthetic */ u90[] g;

    static {
        u90 u90Var = new u90("OURS", 0);
        d = u90Var;
        u90 u90Var2 = new u90("FOREIGN", 1);
        e = u90Var2;
        u90 u90Var3 = new u90("UNKNOWN", 2);
        f = u90Var3;
        g = new u90[]{u90Var, u90Var2, u90Var3};
    }

    public static u90 valueOf(String str) {
        return (u90) Enum.valueOf(u90.class, str);
    }

    public static u90[] values() {
        return (u90[]) g.clone();
    }
}
