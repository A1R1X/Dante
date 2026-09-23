package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m3 extends Animatable2.AnimationCallback {
    public final /* synthetic */ eb0 a;

    public m3(eb0 eb0Var) {
        this.a = eb0Var;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.a.b.r;
        if (colorStateList != null) {
            sr.h(drawable, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        gb0 gb0Var = this.a.b;
        ColorStateList colorStateList = gb0Var.r;
        if (colorStateList != null) {
            sr.g(drawable, colorStateList.getColorForState(gb0Var.v, colorStateList.getDefaultColor()));
        }
    }
}
