package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yu {
    public static final yu d;
    public static final yu e;
    public static final /* synthetic */ yu[] f;

    static {
        yu yuVar = new yu("KEEP", 0);
        d = yuVar;
        yu yuVar2 = new yu("SWITCH", 1);
        e = yuVar2;
        f = new yu[]{yuVar, yuVar2};
    }

    public static yu valueOf(String str) {
        return (yu) Enum.valueOf(yu.class, str);
    }

    public static yu[] values() {
        return (yu[]) f.clone();
    }
}
