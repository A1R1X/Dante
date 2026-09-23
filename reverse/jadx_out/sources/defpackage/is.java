package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.kiberportal.lite.GlowPillButton;
import com.kiberportal.lite.SlidingDotsIndicatorView;
import com.kiberportal.lite.UpdateChipView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class is implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ is(mf0 mf0Var, View view) {
        this.a = 4;
        this.b = mf0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ms) obj).d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                GlowPillButton glowPillButton = (GlowPillButton) obj;
                int i2 = GlowPillButton.q;
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                glowPillButton.n = ((Float) animatedValue).floatValue();
                glowPillButton.invalidate();
                break;
            case 2:
                SlidingDotsIndicatorView slidingDotsIndicatorView = (SlidingDotsIndicatorView) obj;
                int i3 = SlidingDotsIndicatorView.k;
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                slidingDotsIndicatorView.i = ((Float) animatedValue2).floatValue();
                slidingDotsIndicatorView.postInvalidateOnAnimation();
                break;
            case 3:
                UpdateChipView updateChipView = (UpdateChipView) obj;
                int i4 = UpdateChipView.k;
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                updateChipView.i = ((Float) animatedValue3).floatValue();
                updateChipView.invalidate();
                break;
            default:
                ((View) ((v81) ((mf0) obj).d).d.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ is(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
