package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v7 extends ym {
    public static volatile v7 o;
    public static final u7 p = new u7(0);
    public final wn n = new wn();

    public static v7 T() {
        if (o != null) {
            return o;
        }
        synchronized (v7.class) {
            try {
                if (o == null) {
                    o = new v7();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o;
    }
}
