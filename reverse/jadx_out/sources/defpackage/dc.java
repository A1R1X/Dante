package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dc extends g0 {
    public final /* synthetic */ ec k;

    public dc(ec ecVar) {
        this.k = ecVar;
    }

    @Override // defpackage.g0
    public final String g() {
        bc bcVar = (bc) this.k.d.get();
        if (bcVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + bcVar.a + "]";
    }
}
