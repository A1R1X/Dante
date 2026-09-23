package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rt extends sn0 {
    public final TextView u;
    public final mt v;
    public boolean w = true;

    public rt(TextView textView) {
        this.u = textView;
        this.v = new mt(textView);
    }

    @Override // defpackage.sn0
    public final void O(boolean z) {
        if (z) {
            TextView textView = this.u;
            textView.setTransformationMethod(a0(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.sn0
    public final void P(boolean z) {
        this.w = z;
        TextView textView = this.u;
        textView.setTransformationMethod(a0(textView.getTransformationMethod()));
        textView.setFilters(m(textView.getFilters()));
    }

    @Override // defpackage.sn0
    public final TransformationMethod a0(TransformationMethod transformationMethod) {
        return this.w ? ((transformationMethod instanceof vt) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new vt(transformationMethod) : transformationMethod instanceof vt ? ((vt) transformationMethod).d : transformationMethod;
    }

    @Override // defpackage.sn0
    public final InputFilter[] m(InputFilter[] inputFilterArr) {
        if (!this.w) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof mt) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            mt mtVar = this.v;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = mtVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == mtVar) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.sn0
    public final boolean w() {
        return this.w;
    }
}
