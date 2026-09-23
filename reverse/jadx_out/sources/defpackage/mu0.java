package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mu0 extends qu0 {
    public final ou0 c;
    public final float d;
    public final float e;

    public mu0(ou0 ou0Var, float f, float f2) {
        this.c = ou0Var;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.qu0
    public final void a(Matrix matrix, fu0 fu0Var, int i, Canvas canvas) {
        ou0 ou0Var = this.c;
        float f = ou0Var.c;
        float f2 = this.e;
        float f3 = ou0Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        fu0Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = fu0Var.f;
        int[] iArr = fu0.i;
        iArr[0] = i2;
        iArr[1] = fu0Var.e;
        iArr[2] = fu0Var.d;
        Paint paint = fu0Var.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, fu0.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        ou0 ou0Var = this.c;
        return (float) Math.toDegrees(Math.atan((ou0Var.c - this.e) / (ou0Var.b - this.d)));
    }
}
