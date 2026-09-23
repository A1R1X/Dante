package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import defpackage.a40;
import defpackage.c;
import defpackage.d7;
import defpackage.gb0;
import defpackage.k4;
import defpackage.kb0;
import defpackage.kn0;
import defpackage.l4;
import defpackage.n4;
import defpackage.nh;
import defpackage.ob0;
import defpackage.ta0;
import defpackage.v5;
import defpackage.v6;
import defpackage.ym;
import defpackage.z11;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends d7 {
    @Override // defpackage.d7
    public final k4 a(Context context, AttributeSet attributeSet) {
        return new ta0(context, attributeSet);
    }

    @Override // defpackage.d7
    public final l4 b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.d7
    public final n4 c(Context context, AttributeSet attributeSet) {
        return new gb0(context, attributeSet);
    }

    @Override // defpackage.d7
    public final v5 d(Context context, AttributeSet attributeSet) {
        kb0 kb0Var = new kb0(ym.S(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = kb0Var.getContext();
        TypedArray typedArrayW = a40.w(context2, attributeSet, kn0.o, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayW.hasValue(0)) {
            nh.c(kb0Var, c.t(context2, typedArrayW, 0));
        }
        kb0Var.i = typedArrayW.getBoolean(1, false);
        typedArrayW.recycle();
        return kb0Var;
    }

    @Override // defpackage.d7
    public final v6 e(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        ob0 ob0Var = new ob0(ym.S(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = ob0Var.getContext();
        if (z11.K(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = kn0.r;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iG = ob0.g(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iG == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, kn0.q);
                    int iG2 = ob0.g(ob0Var.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iG2 >= 0) {
                        ob0Var.setLineHeight(iG2);
                    }
                }
            }
        }
        return ob0Var;
    }
}
