package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nq {
    public static final gq d;
    public static final nq e;
    public static final nq f;
    public static final nq g;
    public static final /* synthetic */ nq[] h;

    static {
        nq nqVar = new nq("DIRECT", 0);
        e = nqVar;
        nq nqVar2 = new nq("TUNNEL", 1);
        f = nqVar2;
        nq nqVar3 = new nq("AUTO", 2);
        g = nqVar3;
        h = new nq[]{nqVar, nqVar2, nqVar3};
        d = new gq(1);
    }

    public static nq valueOf(String str) {
        return (nq) Enum.valueOf(nq.class, str);
    }

    public static nq[] values() {
        return (nq[]) h.clone();
    }
}
