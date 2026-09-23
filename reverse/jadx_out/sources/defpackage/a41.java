package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a41 {
    public static final a41 d;
    public static final a41 e;
    public static final a41 f;
    public static final a41 g;
    public static final a41 h;
    public static final a41 i;
    public static final a41 j;
    public static final a41 k;
    public static final /* synthetic */ a41[] l;

    static {
        a41 a41Var = new a41("MIUI", 0);
        d = a41Var;
        a41 a41Var2 = new a41("EMUI", 1);
        e = a41Var2;
        a41 a41Var3 = new a41("MAGICOS", 2);
        f = a41Var3;
        a41 a41Var4 = new a41("COLOROS", 3);
        g = a41Var4;
        a41 a41Var5 = new a41("VIVO", 4);
        h = a41Var5;
        a41 a41Var6 = new a41("FLYME", 5);
        i = a41Var6;
        a41 a41Var7 = new a41("TRANSSION", 6);
        j = a41Var7;
        a41 a41Var8 = new a41("NONE", 7);
        k = a41Var8;
        l = new a41[]{a41Var, a41Var2, a41Var3, a41Var4, a41Var5, a41Var6, a41Var7, a41Var8};
    }

    public static a41 valueOf(String str) {
        return (a41) Enum.valueOf(a41.class, str);
    }

    public static a41[] values() {
        return (a41[]) l.clone();
    }
}
