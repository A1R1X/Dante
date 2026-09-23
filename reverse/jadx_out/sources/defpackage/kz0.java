package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class kz0 {
    public static final ThreadLocal a = new ThreadLocal();

    public static nu a() {
        ThreadLocal threadLocal = a;
        nu nuVar = (nu) threadLocal.get();
        if (nuVar != null) {
            return nuVar;
        }
        oa oaVar = new oa(Thread.currentThread());
        threadLocal.set(oaVar);
        return oaVar;
    }
}
