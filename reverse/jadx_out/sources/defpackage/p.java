package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class p implements zk {
    public final al d;

    public p(al alVar) {
        this.d = alVar;
    }

    @Override // defpackage.zk
    public final al getKey() {
        return this.d;
    }

    @Override // defpackage.bl
    public final Object h(Object obj, gz gzVar) {
        return gzVar.g(obj, this);
    }

    @Override // defpackage.bl
    public final bl j(bl blVar) {
        return nf0.C(this, blVar);
    }

    @Override // defpackage.bl
    public zk l(al alVar) {
        alVar.getClass();
        if (a40.a(getKey(), alVar)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.bl
    public bl p(al alVar) {
        alVar.getClass();
        return a40.a(getKey(), alVar) ? yt.d : this;
    }
}
