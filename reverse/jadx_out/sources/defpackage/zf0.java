package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zf0 {
    public static final zf0 d;
    public static final zf0 e;
    public static final zf0 f;
    public static final /* synthetic */ zf0[] g;

    static {
        zf0 zf0Var = new zf0("ALREADY_RUNNING", 0);
        d = zf0Var;
        zf0 zf0Var2 = new zf0("STARTED_INTERNAL", 1);
        e = zf0Var2;
        zf0 zf0Var3 = new zf0("FAILED", 2);
        f = zf0Var3;
        g = new zf0[]{zf0Var, zf0Var2, zf0Var3};
    }

    public static zf0 valueOf(String str) {
        return (zf0) Enum.valueOf(zf0.class, str);
    }

    public static zf0[] values() {
        return (zf0[]) g.clone();
    }
}
