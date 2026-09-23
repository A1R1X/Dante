package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p3 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public p3(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        q3 q3Var = new q3(null);
        Drawable drawableNewDrawable = this.a.newDrawable();
        q3Var.d = drawableNewDrawable;
        drawableNewDrawable.setCallback(q3Var.i);
        return q3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        q3 q3Var = new q3(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources);
        q3Var.d = drawableNewDrawable;
        drawableNewDrawable.setCallback(q3Var.i);
        return q3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        q3 q3Var = new q3(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources, theme);
        q3Var.d = drawableNewDrawable;
        drawableNewDrawable.setCallback(q3Var.i);
        return q3Var;
    }
}
