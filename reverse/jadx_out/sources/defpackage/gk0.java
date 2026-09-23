package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gk0 {
    public static final gk0 d;
    public static final gk0 e;
    public static final gk0 f;
    public static final gk0 g;
    public static final /* synthetic */ gk0[] h;

    static {
        gk0 gk0Var = new gk0("RELEASED", 0);
        d = gk0Var;
        gk0 gk0Var2 = new gk0("DATA_PLANE_LOST", 1);
        e = gk0Var2;
        gk0 gk0Var3 = new gk0("TUNNEL_GONE", 2);
        f = gk0Var3;
        gk0 gk0Var4 = new gk0("SWITCH_REQUESTED", 3);
        g = gk0Var4;
        h = new gk0[]{gk0Var, gk0Var2, gk0Var3, gk0Var4};
    }

    public static gk0 valueOf(String str) {
        return (gk0) Enum.valueOf(gk0.class, str);
    }

    public static gk0[] values() {
        return (gk0[]) h.clone();
    }
}
