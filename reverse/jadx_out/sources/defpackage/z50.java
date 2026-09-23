package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z50 {
    private static final /* synthetic */ z50[] $VALUES;
    public static final x50 Companion;
    public static final z50 ON_ANY;
    public static final z50 ON_CREATE;
    public static final z50 ON_DESTROY;
    public static final z50 ON_PAUSE;
    public static final z50 ON_RESUME;
    public static final z50 ON_START;
    public static final z50 ON_STOP;

    static {
        z50 z50Var = new z50("ON_CREATE", 0);
        ON_CREATE = z50Var;
        z50 z50Var2 = new z50("ON_START", 1);
        ON_START = z50Var2;
        z50 z50Var3 = new z50("ON_RESUME", 2);
        ON_RESUME = z50Var3;
        z50 z50Var4 = new z50("ON_PAUSE", 3);
        ON_PAUSE = z50Var4;
        z50 z50Var5 = new z50("ON_STOP", 4);
        ON_STOP = z50Var5;
        z50 z50Var6 = new z50("ON_DESTROY", 5);
        ON_DESTROY = z50Var6;
        z50 z50Var7 = new z50("ON_ANY", 6);
        ON_ANY = z50Var7;
        $VALUES = new z50[]{z50Var, z50Var2, z50Var3, z50Var4, z50Var5, z50Var6, z50Var7};
        Companion = new x50();
    }

    public static z50 valueOf(String str) {
        return (z50) Enum.valueOf(z50.class, str);
    }

    public static z50[] values() {
        return (z50[]) $VALUES.clone();
    }

    public final a60 a() {
        switch (y50.a[ordinal()]) {
            case 1:
            case 2:
                return a60.f;
            case 3:
            case 4:
                return a60.g;
            case 5:
                return a60.h;
            case 6:
                return a60.d;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
