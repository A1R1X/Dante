package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yj0 {
    public static final /* synthetic */ yj0[] d = {new yj0("OFF", 0), new yj0("WIFI", 1), new yj0("MOBILE", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    yj0 EF5;

    public static yj0 valueOf(String str) {
        return (yj0) Enum.valueOf(yj0.class, str);
    }

    public static yj0[] values() {
        return (yj0[]) d.clone();
    }
}
