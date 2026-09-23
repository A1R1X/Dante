package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class v00 extends sj {
    public sj[] q0 = new sj[4];
    public int r0 = 0;

    public final void R(int i, n81 n81Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            sj sjVar = this.q0[i2];
            ArrayList arrayList2 = n81Var.a;
            if (!arrayList2.contains(sjVar)) {
                arrayList2.add(sjVar);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            wa.f(this.q0[i3], i, arrayList, n81Var);
        }
    }

    public void S() {
    }
}
