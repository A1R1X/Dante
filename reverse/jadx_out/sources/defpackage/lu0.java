package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lu0 extends qu0 {
    public final nu0 c;

    public lu0(nu0 nu0Var) {
        this.c = nu0Var;
    }

    @Override // defpackage.qu0
    public final void a(Matrix matrix, fu0 fu0Var, int i, Canvas canvas) {
        nu0 nu0Var = this.c;
        float f = nu0Var.f;
        float f2 = nu0Var.g;
        RectF rectF = new RectF(nu0Var.b, nu0Var.c, nu0Var.d, nu0Var.e);
        Paint paint = fu0Var.b;
        boolean z = f2 < 0.0f;
        Path path = fu0Var.g;
        int[] iArr = fu0.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = fu0Var.f;
            iArr[2] = fu0Var.e;
            iArr[3] = fu0Var.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = fu0Var.d;
            iArr[2] = fu0Var.e;
            iArr[3] = fu0Var.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = fu0.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, fu0Var.h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
