package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fm extends mb0 {
    public static final /* synthetic */ int B = 0;
    public em A;

    @Override // defpackage.mb0
    public final void e(Canvas canvas) {
        if (this.A.q.isEmpty()) {
            super.e(canvas);
            return;
        }
        canvas.save();
        int i = Build.VERSION.SDK_INT;
        em emVar = this.A;
        if (i >= 26) {
            canvas.clipOutRect(emVar.q);
        } else {
            canvas.clipRect(emVar.q, Region.Op.DIFFERENCE);
        }
        super.e(canvas);
        canvas.restore();
    }

    @Override // defpackage.mb0, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.A = new em(this.A);
        return this;
    }

    public final void n(float f, float f2, float f3, float f4) {
        RectF rectF = this.A.q;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
