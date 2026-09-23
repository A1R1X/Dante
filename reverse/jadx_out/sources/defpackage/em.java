package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class em extends lb0 {
    public final RectF q;

    public em(em emVar) {
        super(emVar);
        this.q = emVar.q;
    }

    @Override // defpackage.lb0, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        fm fmVar = new fm(this);
        fmVar.A = this;
        fmVar.invalidateSelf();
        return fmVar;
    }

    public em(hu0 hu0Var, RectF rectF) {
        super(hu0Var);
        this.q = rectF;
    }
}
