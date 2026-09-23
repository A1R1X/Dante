package com.kiberportal.lite;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import defpackage.is;
import defpackage.l4;
import defpackage.ym;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class GlowPillButton extends l4 {
    public static final /* synthetic */ int q = 0;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public int m;
    public float n;
    public boolean o;
    public final ValueAnimator p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlowPillButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        context.getClass();
        this.g = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.h = paint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        this.k = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.l = paint2;
        this.m = Color.parseColor("#E53935");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1800L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new is(1, this));
        this.p = valueAnimatorOfFloat;
        setLayerType(2, null);
        setBackground(null);
        setStateListAnimator(null);
        setAllCaps(false);
        setMinWidth(0);
        setMinHeight(0);
    }

    public static int a(int i) {
        return Color.rgb(ym.m((int) (Color.red(i) * 0.78f), 0, 255), ym.m((int) (Color.green(i) * 0.78f), 0, 255), ym.m((int) (Color.blue(i) * 0.78f), 0, 255));
    }

    public static int b(int i) {
        return Color.rgb(ym.m((int) (((255 - Color.red(i)) * 0.38f) + Color.red(i)), 0, 255), ym.m((int) (((255 - Color.green(i)) * 0.38f) + Color.green(i)), 0, 255), ym.m((int) (((255 - Color.blue(i)) * 0.38f) + Color.blue(i)), 0, 255));
    }

    public final void c(int i, long j) {
        this.m = i;
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator.getDuration() != j) {
            valueAnimator.setDuration(j);
            if (this.o) {
                valueAnimator.cancel();
                valueAnimator.start();
            }
        }
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.o) {
            return;
        }
        this.o = true;
        this.p.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.o = false;
        this.p.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float width = getWidth();
        float height = getHeight();
        if (width > 0.0f && height > 0.0f) {
            float f = width * 0.5f;
            float f2 = height * 0.5f;
            float fMin = Math.min(width, height) * 0.31f;
            float f3 = getResources().getDisplayMetrics().density;
            float fMin2 = Math.min(width, height) * 0.48f;
            RadialGradient radialGradient = new RadialGradient(f, f2, fMin2, new int[]{Color.argb(100, Color.red(this.m), Color.green(this.m), Color.blue(this.m)), 0}, new float[]{0.32f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.g;
            paint.setShader(radialGradient);
            canvas.drawCircle(f, f2, fMin2, paint);
            for (int i = 0; i < 3; i++) {
                float f4 = ((i / 3.0f) + this.n) % 1.0f;
                Paint paint2 = this.h;
                paint2.setStrokeWidth((1.0f - (0.7f * f4)) * 2.8f * f3);
                float f5 = 1.0f - f4;
                paint2.setColor(Color.argb(ym.m((int) (f5 * f5 * 200.0f), 0, 255), Color.red(this.m), Color.green(this.m), Color.blue(this.m)));
                canvas.drawCircle(f, f2, ((fMin2 - fMin) * f4) + fMin, paint2);
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            RadialGradient radialGradient2 = new RadialGradient(f - (0.18f * fMin), f2 - (0.38f * fMin), fMin * 1.25f, new int[]{Color.argb(235, Color.red(b(this.m)), Color.green(b(this.m)), Color.blue(b(this.m))), Color.argb(210, Color.red(this.m), Color.green(this.m), Color.blue(this.m)), Color.argb(230, Color.red(a(this.m)), Color.green(a(this.m)), Color.blue(a(this.m)))}, new float[]{0.0f, 0.48f, 1.0f}, tileMode);
            Paint paint3 = this.i;
            paint3.setShader(radialGradient2);
            canvas.drawCircle(f, f2, fMin, paint3);
            RadialGradient radialGradient3 = new RadialGradient(f, f2, fMin, new int[]{Color.argb(55, 255, 255, 255), 0}, new float[]{0.0f, 1.0f}, tileMode);
            Paint paint4 = this.j;
            paint4.setShader(radialGradient3);
            canvas.drawCircle(f, f2, fMin, paint4);
            LinearGradient linearGradient = new LinearGradient(f, f2 - fMin, f, (0.15f * fMin) + f2, new int[]{Color.argb(150, 255, 255, 255), Color.argb(28, 255, 255, 255), 0}, new float[]{0.0f, 0.42f, 1.0f}, tileMode);
            Paint paint5 = this.k;
            paint5.setShader(linearGradient);
            canvas.drawCircle(f, f2, fMin, paint5);
            Paint paint6 = this.l;
            paint6.setStrokeWidth(1.6f * f3);
            paint6.setColor(Color.argb(160, 255, 255, 255));
            canvas.drawCircle(f, f2, fMin - paint6.getStrokeWidth(), paint6);
            paint6.setStrokeWidth(1.1f * f3);
            paint6.setColor(Color.argb(120, Color.red(this.m), Color.green(this.m), Color.blue(this.m)));
            canvas.drawCircle(f, f2, fMin - (f3 * 2.4f), paint6);
        }
        super.onDraw(canvas);
    }
}
