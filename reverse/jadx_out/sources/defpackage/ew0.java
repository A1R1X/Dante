package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ew0 {
    public static final ew0 d;
    public static final ew0 e;
    public static final /* synthetic */ ew0[] f;

    /* JADX INFO: Fake field, exist only in values array */
    ew0 EF0;

    static {
        ew0 ew0Var = new ew0("CR", 0);
        ew0 ew0Var2 = new ew0("CRLF", 1);
        d = ew0Var2;
        ew0 ew0Var3 = new ew0("LF", 2);
        e = ew0Var3;
        f = new ew0[]{ew0Var, ew0Var2, ew0Var3};
    }

    public static ew0 valueOf(String str) {
        return (ew0) Enum.valueOf(ew0.class, str);
    }

    public static ew0[] values() {
        return (ew0[]) f.clone();
    }
}
