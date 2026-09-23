package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class bo implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ co e;

    public /* synthetic */ bo(co coVar, int i) {
        this.d = i;
        this.e = coVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        co coVar = this.e;
        switch (i) {
            case 0:
                co.a(coVar);
                break;
            default:
                co.c(coVar);
                break;
        }
    }
}
