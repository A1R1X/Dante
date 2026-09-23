package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t11 {
    public static final t11 d;
    public static final t11 e;
    public static final t11 f;
    public static final t11 g;
    public static final /* synthetic */ t11[] h;

    static {
        t11 t11Var = new t11("NOT_INDICATIVE", 0);
        d = t11Var;
        t11 t11Var2 = new t11("FLOWING", 1);
        e = t11Var2;
        t11 t11Var3 = new t11("SUSPECTED", 2);
        f = t11Var3;
        t11 t11Var4 = new t11("STALLED", 3);
        g = t11Var4;
        h = new t11[]{t11Var, t11Var2, t11Var3, t11Var4};
    }

    public static t11 valueOf(String str) {
        return (t11) Enum.valueOf(t11.class, str);
    }

    public static t11[] values() {
        return (t11[]) h.clone();
    }
}
