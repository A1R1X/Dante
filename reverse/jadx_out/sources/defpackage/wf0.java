package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wf0 {
    public static final wf0 d;
    public static final wf0 e;
    public static final wf0 f;
    public static final /* synthetic */ wf0[] g;

    static {
        wf0 wf0Var = new wf0("WHITE_FIRST", 0);
        d = wf0Var;
        wf0 wf0Var2 = new wf0("GLOBAL_FIRST", 1);
        e = wf0Var2;
        wf0 wf0Var3 = new wf0("WHITE_ONLY", 2);
        f = wf0Var3;
        g = new wf0[]{wf0Var, wf0Var2, wf0Var3, new wf0("GLOBAL_ONLY", 3)};
    }

    public static wf0 valueOf(String str) {
        return (wf0) Enum.valueOf(wf0.class, str);
    }

    public static wf0[] values() {
        return (wf0[]) g.clone();
    }
}
