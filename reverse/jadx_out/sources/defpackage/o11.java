package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o11 {
    public static final o11 d;
    public static final o11 e;
    public static final /* synthetic */ o11[] f;

    static {
        o11 o11Var = new o11("STOPPED", 0);
        d = o11Var;
        o11 o11Var2 = new o11("CONNECTING", 1);
        e = o11Var2;
        f = new o11[]{o11Var, o11Var2};
    }

    public static o11 valueOf(String str) {
        return (o11) Enum.valueOf(o11.class, str);
    }

    public static o11[] values() {
        return (o11[]) f.clone();
    }
}
