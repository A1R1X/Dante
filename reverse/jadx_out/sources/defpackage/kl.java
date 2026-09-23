package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kl {
    public static final kl d;
    public static final /* synthetic */ kl[] e;

    static {
        kl klVar = new kl("COROUTINE_SUSPENDED", 0);
        d = klVar;
        e = new kl[]{klVar, new kl("UNDECIDED", 1), new kl("RESUMED", 2)};
    }

    public static kl valueOf(String str) {
        return (kl) Enum.valueOf(kl.class, str);
    }

    public static kl[] values() {
        return (kl[]) e.clone();
    }
}
