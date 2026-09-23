package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rl {
    public static final rl d;
    public static final rl e;
    public static final rl f;
    public static final rl g;
    public static final /* synthetic */ rl[] h;

    static {
        rl rlVar = new rl("EUROPE", 0);
        d = rlVar;
        rl rlVar2 = new rl("AMERICA", 1);
        e = rlVar2;
        rl rlVar3 = new rl("ASIA", 2);
        f = rlVar3;
        rl rlVar4 = new rl("OTHER", 3);
        g = rlVar4;
        h = new rl[]{rlVar, rlVar2, rlVar3, rlVar4};
    }

    public static rl valueOf(String str) {
        return (rl) Enum.valueOf(rl.class, str);
    }

    public static rl[] values() {
        return (rl[]) h.clone();
    }
}
