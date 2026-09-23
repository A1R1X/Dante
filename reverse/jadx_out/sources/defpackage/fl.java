package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class fl extends p implements zk {
    public static final el e = new el(vs.d, dl.f);

    public fl() {
        super(vs.d);
    }

    public void A(bl blVar, Runnable runnable) {
        z(blVar, runnable);
    }

    public boolean B(bl blVar) {
        return !(this instanceof j21);
    }

    @Override // defpackage.p, defpackage.bl
    public final zk l(al alVar) {
        zk zkVar;
        alVar.getClass();
        if (alVar instanceof el) {
            el elVar = (el) alVar;
            al alVar2 = this.d;
            if ((alVar2 == elVar || elVar.e == alVar2) && (zkVar = (zk) elVar.d.h(this)) != null) {
                return zkVar;
            }
        } else if (vs.d == alVar) {
            return this;
        }
        return null;
    }

    @Override // defpackage.p, defpackage.bl
    public final bl p(al alVar) {
        alVar.getClass();
        if (alVar instanceof el) {
            el elVar = (el) alVar;
            al alVar2 = this.d;
            if ((alVar2 != elVar && elVar.e != alVar2) || ((zk) elVar.d.h(this)) == null) {
                return this;
            }
        } else if (vs.d != alVar) {
            return this;
        }
        return yt.d;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ym.s(this);
    }

    public abstract void z(bl blVar, Runnable runnable);
}
