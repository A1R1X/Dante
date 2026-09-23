package defpackage;

import androidx.activity.b;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bf0 implements lc {
    public final px d;
    public final /* synthetic */ b e;

    public bf0(b bVar, px pxVar) {
        pxVar.getClass();
        this.e = bVar;
        this.d = pxVar;
    }

    @Override // defpackage.lc
    public final void cancel() {
        b bVar = this.e;
        i8 i8Var = bVar.b;
        px pxVar = this.d;
        i8Var.remove(pxVar);
        if (a40.a(bVar.c, pxVar)) {
            pxVar.getClass();
            bVar.c = null;
        }
        pxVar.getClass();
        pxVar.b.remove(this);
        ry ryVar = pxVar.c;
        if (ryVar != null) {
            ryVar.b();
        }
        pxVar.c = null;
    }
}
