package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e31 {
    public static final e31 d;
    public static final e31 e;
    public static final e31 f;
    public static final e31 g;
    public static final e31 h;
    public static final e31 i;
    public static final e31 j;
    public static final /* synthetic */ e31[] k;

    static {
        e31 e31Var = new e31("IDLE", 0);
        d = e31Var;
        e31 e31Var2 = new e31("CHECKING", 1);
        e = e31Var2;
        e31 e31Var3 = new e31("DOWNLOADING", 2);
        f = e31Var3;
        e31 e31Var4 = new e31("PAUSED", 3);
        g = e31Var4;
        e31 e31Var5 = new e31("READY", 4);
        h = e31Var5;
        e31 e31Var6 = new e31("INSTALLING", 5);
        i = e31Var6;
        e31 e31Var7 = new e31("FAILED", 6);
        j = e31Var7;
        k = new e31[]{e31Var, e31Var2, e31Var3, e31Var4, e31Var5, e31Var6, e31Var7};
    }

    public static e31 valueOf(String str) {
        return (e31) Enum.valueOf(e31.class, str);
    }

    public static e31[] values() {
        return (e31[]) k.clone();
    }
}
