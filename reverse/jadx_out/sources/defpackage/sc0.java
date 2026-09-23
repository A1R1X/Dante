package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sc0 {
    public final SparseArray a;
    public g21 b;

    public sc0(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(g21 g21Var, int i, int i2) {
        int iA = g21Var.a(i);
        SparseArray sparseArray = this.a;
        sc0 sc0Var = sparseArray == null ? null : (sc0) sparseArray.get(iA);
        if (sc0Var == null) {
            sc0Var = new sc0(1);
            sparseArray.put(g21Var.a(i), sc0Var);
        }
        if (i2 > i) {
            sc0Var.a(g21Var, i + 1, i2);
        } else {
            sc0Var.b = g21Var;
        }
    }
}
