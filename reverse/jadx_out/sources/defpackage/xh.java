package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xh {
    public static final xh d;
    public static final xh e;
    public static final xh f;
    public static final xh g;
    public static final /* synthetic */ xh[] h;

    static {
        xh xhVar = new xh("TOP", 0);
        d = xhVar;
        xh xhVar2 = new xh("UP", 1);
        e = xhVar2;
        xh xhVar3 = new xh("DOWN", 2);
        f = xhVar3;
        xh xhVar4 = new xh("BOTTOM", 3);
        g = xhVar4;
        h = new xh[]{xhVar, xhVar2, xhVar3, xhVar4};
    }

    public static xh valueOf(String str) {
        return (xh) Enum.valueOf(xh.class, str);
    }

    public static xh[] values() {
        return (xh[]) h.clone();
    }
}
