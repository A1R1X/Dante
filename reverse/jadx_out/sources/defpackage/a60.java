package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a60 {
    public static final a60 d;
    public static final a60 e;
    public static final a60 f;
    public static final a60 g;
    public static final a60 h;
    public static final /* synthetic */ a60[] i;

    static {
        a60 a60Var = new a60("DESTROYED", 0);
        d = a60Var;
        a60 a60Var2 = new a60("INITIALIZED", 1);
        e = a60Var2;
        a60 a60Var3 = new a60("CREATED", 2);
        f = a60Var3;
        a60 a60Var4 = new a60("STARTED", 3);
        g = a60Var4;
        a60 a60Var5 = new a60("RESUMED", 4);
        h = a60Var5;
        i = new a60[]{a60Var, a60Var2, a60Var3, a60Var4, a60Var5};
    }

    public static a60 valueOf(String str) {
        return (a60) Enum.valueOf(a60.class, str);
    }

    public static a60[] values() {
        return (a60[]) i.clone();
    }
}
