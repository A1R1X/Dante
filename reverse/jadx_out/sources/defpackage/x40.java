package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class x40 extends d50 {
    public final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x40() {
        super(true);
        boolean z = true;
        F(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d50.e;
        xd xdVar = (xd) atomicReferenceFieldUpdater.get(this);
        yd ydVar = xdVar instanceof yd ? (yd) xdVar : null;
        if (ydVar == null) {
            z = false;
            break;
        }
        d50 d50VarP = ydVar.p();
        while (!d50VarP.z()) {
            xd xdVar2 = (xd) atomicReferenceFieldUpdater.get(d50VarP);
            yd ydVar2 = xdVar2 instanceof yd ? (yd) xdVar2 : null;
            if (ydVar2 == null) {
                z = false;
                break;
            }
            d50VarP = ydVar2.p();
        }
        this.f = z;
    }

    @Override // defpackage.d50
    public final boolean A() {
        return true;
    }

    @Override // defpackage.d50
    public final boolean z() {
        return this.f;
    }
}
