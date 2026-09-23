package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class oq {
    public static final oq d;
    public static final oq e;
    public static final oq f;
    public static final oq g;
    public static final oq h;
    public static final /* synthetic */ oq[] i;

    static {
        oq oqVar = new oq("PLAIN", 0);
        d = oqVar;
        oq oqVar2 = new oq("DOH", 1);
        e = oqVar2;
        oq oqVar3 = new oq("DOT", 2);
        f = oqVar3;
        oq oqVar4 = new oq("AUTO", 3);
        g = oqVar4;
        oq oqVar5 = new oq("PROVIDER", 4);
        h = oqVar5;
        i = new oq[]{oqVar, oqVar2, oqVar3, oqVar4, oqVar5};
    }

    public static oq valueOf(String str) {
        return (oq) Enum.valueOf(oq.class, str);
    }

    public static oq[] values() {
        return (oq[]) i.clone();
    }
}
