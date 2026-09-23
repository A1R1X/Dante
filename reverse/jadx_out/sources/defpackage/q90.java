package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class q90 {
    public static final q90 d;
    public static final q90 e;
    public static final q90 f;
    public static final /* synthetic */ q90[] g;

    static {
        q90 q90Var = new q90("STOPPED", 0);
        d = q90Var;
        q90 q90Var2 = new q90("CONNECTING", 1);
        e = q90Var2;
        q90 q90Var3 = new q90("CONNECTED", 2);
        f = q90Var3;
        g = new q90[]{q90Var, q90Var2, q90Var3};
    }

    public static q90 valueOf(String str) {
        return (q90) Enum.valueOf(q90.class, str);
    }

    public static q90[] values() {
        return (q90[]) g.clone();
    }
}
