package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class aa0 {
    public static final aa0 d;
    public static final /* synthetic */ aa0[] e;

    /* JADX INFO: Fake field, exist only in values array */
    aa0 EF0;

    static {
        aa0 aa0Var = new aa0("CHECKING", 0);
        aa0 aa0Var2 = new aa0("NO_UPDATE", 1);
        d = aa0Var2;
        e = new aa0[]{aa0Var, aa0Var2, new aa0("DOWNLOAD_STARTED", 2), new aa0("DOWNLOAD_IN_PROGRESS", 3), new aa0("READY", 4), new aa0("FAILED", 5)};
    }

    public static aa0 valueOf(String str) {
        return (aa0) Enum.valueOf(aa0.class, str);
    }

    public static aa0[] values() {
        return (aa0[]) e.clone();
    }
}
