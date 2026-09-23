package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uo0 {
    public SparseArray a;
    public int b;

    public final to0 a(int i) {
        SparseArray sparseArray = this.a;
        to0 to0Var = (to0) sparseArray.get(i);
        if (to0Var != null) {
            return to0Var;
        }
        to0 to0Var2 = new to0();
        sparseArray.put(i, to0Var2);
        return to0Var2;
    }
}
