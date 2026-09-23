package com.kiberportal.lite;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import defpackage.pg;
import defpackage.s50;
import defpackage.ym;
import defpackage.z11;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class SlidingDotsIndicatorView extends View {
    public static final /* synthetic */ int k = 0;
    public final float d;
    public final float e;
    public final int f;
    public final Paint g;
    public boolean h;
    public float i;
    public final s50 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingDotsIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        float f = context.getResources().getDisplayMetrics().density;
        this.d = f;
        this.e = Math.max(f * 2.25f, 2.0f);
        this.f = 3;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.argb(148, 170, 196, 230));
        this.g = paint;
        this.j = z11.y(new pg(6, this));
    }

    private final ValueAnimator getAnimator() {
        Object value = this.j.getValue();
        value.getClass();
        return (ValueAnimator) value;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.h || getAnimator().isStarted()) {
            return;
        }
        getAnimator().start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (getAnimator().isStarted()) {
            getAnimator().cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.getClass();
        super.onDraw(canvas);
        if (this.h || this.i > 0.0f) {
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            if (width < 1.0f) {
                width = 1.0f;
            }
            float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            if (height < 1.0f) {
                height = 1.0f;
            }
            float paddingTop = (height / 2.0f) + getPaddingTop();
            float f2 = this.e;
            float f3 = width - (2.0f * f2);
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            for (int i = 0; i < this.f; i++) {
                float f4 = this.i - (i * 0.2f);
                if (f4 < 0.0f) {
                    f4 += 1.0f;
                }
                if (f4 > 0.0f && f4 < 0.5f) {
                    float f5 = f4 / 0.5f;
                    float fL = 1.0f - ym.l(f5, 0.0f, 1.0f);
                    float f6 = 1.0f - (((fL * fL) * fL) * fL);
                    float f7 = 0.16f;
                    if (f5 < 0.16f) {
                        f = f5 / f7;
                        float fL2 = ym.l(f, 0.0f, 1.0f);
                        int iM = ym.m((int) ((156 - (i * 18)) * fL2), 0, 156);
                        Paint paint = this.g;
                        paint.setAlpha(iM);
                        canvas.drawCircle((f6 * f3) + getPaddingLeft() + f2, paddingTop, ((fL2 * 0.12f) + 0.9f) * f2, paint);
                    } else if (f5 > 0.68f) {
                        f5 = 1.0f - f5;
                        f7 = 0.32f;
                        f = f5 / f7;
                        float fL22 = ym.l(f, 0.0f, 1.0f);
                        int iM2 = ym.m((int) ((156 - (i * 18)) * fL22), 0, 156);
                        Paint paint2 = this.g;
                        paint2.setAlpha(iM2);
                        canvas.drawCircle((f6 * f3) + getPaddingLeft() + f2, paddingTop, ((fL22 * 0.12f) + 0.9f) * f2, paint2);
                    } else {
                        f = 1.0f;
                        float fL222 = ym.l(f, 0.0f, 1.0f);
                        int iM22 = ym.m((int) ((156 - (i * 18)) * fL222), 0, 156);
                        Paint paint22 = this.g;
                        paint22.setAlpha(iM22);
                        canvas.drawCircle((f6 * f3) + getPaddingLeft() + f2, paddingTop, ((fL222 * 0.12f) + 0.9f) * f2, paint22);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f = this.d;
        setMeasuredDimension(View.resolveSize((int) (74.0f * f), i), View.resolveSize((int) (f * 11.0f), i2));
    }

    public final void setAnimating(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        if (z) {
            if (!isAttachedToWindow() || getAnimator().isStarted()) {
                return;
            }
            getAnimator().start();
            return;
        }
        if (getAnimator().isStarted()) {
            getAnimator().cancel();
        }
        this.i = 0.0f;
        invalidate();
    }
}
