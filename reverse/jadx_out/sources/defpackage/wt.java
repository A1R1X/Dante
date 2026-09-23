package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wt implements b30 {
    public final boolean d;

    public wt(boolean z) {
        this.d = z;
    }

    @Override // defpackage.b30
    public final boolean e() {
        return this.d;
    }

    @Override // defpackage.b30
    public final ud0 i() {
        return null;
    }

    public final String toString() {
        return c40.l(new StringBuilder("Empty{"), this.d ? "Active" : "New", '}');
    }
}
