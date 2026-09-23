package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class b71 {
    public static final b71 d;
    public static final b71 e;
    public static final b71 f;
    public static final b71 g;
    public static final /* synthetic */ b71[] h;

    static {
        b71 b71Var = new b71("PREFERRED", 0);
        d = b71Var;
        b71 b71Var2 = new b71("REVERSED", 1);
        e = b71Var2;
        b71 b71Var3 = new b71("EU_FIRST", 2);
        f = b71Var3;
        b71 b71Var4 = new b71("AM_FIRST", 3);
        g = b71Var4;
        h = new b71[]{b71Var, b71Var2, b71Var3, b71Var4};
    }

    public static b71 valueOf(String str) {
        return (b71) Enum.valueOf(b71.class, str);
    }

    public static b71[] values() {
        return (b71[]) h.clone();
    }
}
