package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a61 extends z51 {
    @Override // defpackage.z11
    public final void M(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.z51
    public final void X(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.z51
    public final void Y(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.z51
    public final void Z(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.z51
    public final void a0(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }

    @Override // defpackage.z11
    public final float u(View view) {
        return view.getTransitionAlpha();
    }
}
