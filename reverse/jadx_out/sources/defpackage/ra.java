package defpackage;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ra implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ra(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mb0 mb0Var = ((BottomSheetBehavior) obj).i;
                if (mb0Var != null) {
                    lb0 lb0Var = mb0Var.d;
                    if (lb0Var.i != fFloatValue) {
                        lb0Var.i = fFloatValue;
                        mb0Var.h = true;
                        mb0Var.invalidateSelf();
                        break;
                    }
                }
                break;
            case 1:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                mv mvVar = (mv) obj;
                mvVar.c.setAlpha(iFloatValue);
                mvVar.d.setAlpha(iFloatValue);
                mvVar.s.invalidate();
                break;
            case 2:
                ((j40) obj).m = valueAnimator.getAnimatedFraction();
                break;
            default:
                ((TextInputLayout) obj).y0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
