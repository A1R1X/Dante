package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vx implements ux {
    public final int a;
    public final /* synthetic */ wx b;

    public vx(wx wxVar, int i) {
        this.b = wxVar;
        this.a = i;
    }

    @Override // defpackage.ux
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        wx wxVar = this.b;
        hx hxVar = wxVar.w;
        int i = this.a;
        if (hxVar == null || i >= 0 || !hxVar.g().N(-1, 0)) {
            return wxVar.O(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
