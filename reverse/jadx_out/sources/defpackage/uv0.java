package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uv0 implements ok, ll {
    public final ok d;
    public final bl e;

    public uv0(ok okVar, bl blVar) {
        this.d = okVar;
        this.e = blVar;
    }

    @Override // defpackage.ll
    public final ll c() {
        ok okVar = this.d;
        if (okVar instanceof ll) {
            return (ll) okVar;
        }
        return null;
    }

    @Override // defpackage.ok
    public final bl e() {
        return this.e;
    }

    @Override // defpackage.ok
    public final void f(Object obj) {
        this.d.f(obj);
    }
}
