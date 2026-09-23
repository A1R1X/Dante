package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zj0 {
    public static final zj0 d;
    public static final zj0 e;
    public static final zj0 f;
    public static final /* synthetic */ zj0[] g;

    static {
        zj0 zj0Var = new zj0("FAILED", 0);
        d = zj0Var;
        zj0 zj0Var2 = new zj0("CONNECTED", 1);
        e = zj0Var2;
        zj0 zj0Var3 = new zj0("NEED_RECONNECT", 2);
        f = zj0Var3;
        g = new zj0[]{zj0Var, zj0Var2, zj0Var3};
    }

    public static zj0 valueOf(String str) {
        return (zj0) Enum.valueOf(zj0.class, str);
    }

    public static zj0[] values() {
        return (zj0[]) g.clone();
    }
}
