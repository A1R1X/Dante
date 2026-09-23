package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class st extends sn0 {
    public final rt u;

    public st(TextView textView) {
        this.u = new rt(textView);
    }

    @Override // defpackage.sn0
    public final void O(boolean z) {
        if (et.k != null) {
            this.u.O(z);
        }
    }

    @Override // defpackage.sn0
    public final void P(boolean z) {
        boolean z2 = et.k != null;
        rt rtVar = this.u;
        if (z2) {
            rtVar.P(z);
        } else {
            rtVar.w = z;
        }
    }

    @Override // defpackage.sn0
    public final TransformationMethod a0(TransformationMethod transformationMethod) {
        return !(et.k != null) ? transformationMethod : this.u.a0(transformationMethod);
    }

    @Override // defpackage.sn0
    public final InputFilter[] m(InputFilter[] inputFilterArr) {
        return !(et.k != null) ? inputFilterArr : this.u.m(inputFilterArr);
    }

    @Override // defpackage.sn0
    public final boolean w() {
        return this.u.w;
    }
}
