package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ku extends lu {
    public final mc f;
    public final /* synthetic */ nu g;

    public ku(nu nuVar, long j, mc mcVar) {
        this.g = nuVar;
        this.d = j;
        this.e = -1;
        this.f = mcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.z(this.g);
    }

    @Override // defpackage.lu
    public final String toString() {
        return super.toString() + this.f;
    }
}
