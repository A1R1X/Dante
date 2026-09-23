package com.kiberportal.lite;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import defpackage.s5;
import defpackage.ym;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class BackdropRevealImageView extends s5 {
    public final boolean g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final float l;
    public final Path m;
    public final Paint n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackdropRevealImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        this.g = Build.VERSION.SDK_INT <= 28;
        this.l = Math.max(context.getResources().getDisplayMetrics().density * 88.0f, 72.0f);
        this.m = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.n = paint;
    }

    public final float getRevealProgress() {
        return this.h;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float f = this.h;
        if (f <= 0.0f) {
            return;
        }
        if (f < 0.999f && getWidth() > 0 && getHeight() > 0) {
            float f2 = this.k;
            if (f2 > 0.0f) {
                float f3 = this.h;
                if (f3 < 0.02f) {
                    f3 = 0.02f;
                }
                float f4 = f2 * f3;
                if (this.g) {
                    int iSave = canvas.save();
                    Path path = this.m;
                    path.reset();
                    path.addCircle(this.i, this.j, f4, Path.Direction.CW);
                    canvas.clipPath(path);
                    super.onDraw(canvas);
                    canvas.restoreToCount(iSave);
                    return;
                }
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
                super.onDraw(canvas);
                float f5 = f4 + this.l;
                RadialGradient radialGradient = new RadialGradient(this.i, this.j, f5, new int[]{-1, -1, 0}, new float[]{0.0f, ym.l(f4 / f5, 0.06f, 0.96f), 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = this.n;
                paint.setShader(radialGradient);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                paint.setShader(null);
                canvas.restoreToCount(iSaveLayer);
                return;
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = i / 2.0f;
        this.j = i2 * 0.43f;
        this.k = ((float) Math.hypot(i, i2)) * 1.08f;
    }

    public final void setRevealProgress(float f) {
        float fL = ym.l(f, 0.0f, 1.0f);
        if (this.h == fL) {
            return;
        }
        this.h = fL;
        if (this.g && getLayerType() != 0) {
            setLayerType(0, null);
        }
        postInvalidateOnAnimation();
    }
}
