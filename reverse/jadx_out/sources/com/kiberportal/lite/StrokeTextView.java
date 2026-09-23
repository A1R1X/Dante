package com.kiberportal.lite;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import defpackage.pw0;
import defpackage.v6;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class StrokeTextView extends v6 {
    public float k;
    public boolean l;
    public float m;
    public float n;
    public float o;
    public float p;
    public final Paint q;
    public boolean r;
    public float s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        this.q = new Paint(1);
        new Paint(1);
        new RectF();
        g(4.0f);
        g(6.0f);
        this.s = g(12.0f);
        getPaint().setAntiAlias(true);
        getPaint().setStrokeJoin(Paint.Join.ROUND);
        getPaint().setStrokeMiter(10.0f);
        getPaint().clearShadowLayer();
        setLayerType(2, null);
        setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public final float g(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.r) {
            CharSequence text = getText();
            String string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            if (pw0.s0(string)) {
                string = " ";
            }
            float fMeasureText = getPaint().measureText(string);
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            float f = fontMetrics.descent - fontMetrics.ascent;
            float fG = g(18.0f);
            if (f < fG) {
                f = fG;
            }
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float fG2 = g(12.0f) + (fMeasureText / 2.0f);
            float fG3 = g(6.0f) + (f / 2.0f);
            RectF rectF = new RectF(width - fG2, height - fG3, width + fG2, height + fG3);
            float fHeight = rectF.height() / 2.0f;
            Paint paint = this.q;
            paint.reset();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            if (Color.alpha(0) > 0) {
                paint.setColor(0);
                paint.setMaskFilter(new BlurMaskFilter(this.s, BlurMaskFilter.Blur.NORMAL));
                canvas.drawRoundRect(rectF, fHeight, fHeight, paint);
                paint.setMaskFilter(null);
            }
        }
        int currentTextColor = getCurrentTextColor();
        TextPaint paint2 = getPaint();
        if (this.l && this.k > 0.0f) {
            Paint.Style style = paint2.getStyle();
            float strokeWidth = paint2.getStrokeWidth();
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.k);
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setStrokeMiter(10.0f);
            paint2.setShadowLayer(this.p, 0.0f, 0.0f, 0);
            setTextColor(0);
            super.onDraw(canvas);
            paint2.setStyle(style);
            paint2.setStrokeWidth(strokeWidth);
        }
        paint2.clearShadowLayer();
        if (this.m > 0.5f && Color.alpha(0) > 0) {
            paint2.setShadowLayer(this.m, this.n, this.o, 0);
        }
        setTextColor(currentTextColor);
        super.onDraw(canvas);
        paint2.clearShadowLayer();
    }
}
