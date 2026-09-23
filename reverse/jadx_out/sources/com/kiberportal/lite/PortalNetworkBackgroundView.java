package com.kiberportal.lite;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import defpackage.kh0;
import defpackage.wi;
import defpackage.ym;
import defpackage.z8;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class PortalNetworkBackgroundView extends View {
    public final boolean d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Path i;
    public boolean j;
    public long k;
    public float l;
    public final long m;
    public final kh0[] n;
    public final wi[] o;
    public final z8 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortalNetworkBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        this.d = !(activityManager != null && activityManager.isLowRamDevice());
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        this.f = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.h = paint3;
        this.i = new Path();
        this.m = 32L;
        kh0[] kh0VarArr = new kh0[56];
        for (int i = 0; i < 56; i++) {
            kh0 kh0Var = new kh0();
            kh0Var.e = 2.0f;
            kh0Var.f = 120;
            kh0VarArr[i] = kh0Var;
        }
        this.n = kh0VarArr;
        this.o = new wi[]{new wi(0.28f, 0.22f, 0.62f, Color.argb(150, 46, 92, 255), 0.22f), new wi(0.78f, 0.38f, 0.55f, Color.argb(120, 138, 64, 255), 0.17f), new wi(0.52f, 0.78f, 0.58f, Color.argb(110, 16, 186, 176), 0.19f)};
        this.p = new z8(14, this);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        setWillNotDraw(false);
        if (this.d) {
            setLayerType(2, null);
        }
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, int i, float f7) {
        Path path = this.i;
        path.reset();
        boolean z = true;
        for (float f8 = 0.0f; f8 <= f; f8 += 14.0f) {
            float fCos = (((float) Math.cos((f8 / (1.7f * f6)) - ((this.l * f5) * 0.45f))) * f2 * f4 * 0.35f) + (((float) Math.sin((this.l * f5) + (f8 / f6))) * f2 * f4) + (f2 * f3);
            if (z) {
                path.moveTo(f8, fCos);
                z = false;
            } else {
                path.lineTo(f8, fCos);
            }
        }
        Paint paint = this.f;
        paint.setStrokeWidth(5.0f * f7);
        float f9 = 2.0f * f4;
        paint.setShader(new LinearGradient(0.0f, (f3 - f9) * f2, 0.0f, (f3 + f9) * f2, new int[]{Color.argb(50, Color.red(i), Color.green(i), Color.blue(i)), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawPath(path, paint);
        Paint paint2 = this.g;
        paint2.setStrokeWidth(f7);
        paint2.setColor(i);
        canvas.drawPath(path, paint2);
    }

    public final void b() {
        if (!this.j && this.d && getVisibility() == 0 && isAttachedToWindow()) {
            this.j = true;
            postOnAnimationDelayed(this.p, this.m);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            b();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.j = false;
        removeCallbacks(this.p);
        this.k = 0L;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (!this.d || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f = getResources().getDisplayMetrics().density;
        wi[] wiVarArr = this.o;
        int length = wiVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            wi wiVar = wiVarArr[i];
            int i3 = i2 + 1;
            float f2 = wiVar.a;
            float f3 = wiVar.e;
            float f4 = i2;
            float fSin = ((((float) Math.sin((this.l * f3) + f4)) * 0.16f) + f2) * width;
            float fCos = ((((float) Math.cos((f4 * 1.4f) + (this.l * f3 * 0.8f))) * 0.12f) + wiVar.b) * height;
            float fHypot = ((float) Math.hypot(width, height)) * wiVar.c * 0.42f;
            RadialGradient radialGradient = new RadialGradient(fSin, fCos, fHypot, new int[]{wiVar.d, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.e;
            paint.setShader(radialGradient);
            canvas.drawCircle(fSin, fCos, fHypot, paint);
            i++;
            i2 = i3;
        }
        a(canvas, width, height, 0.28f, 0.055f, 1.05f, f * 190.0f, Color.argb(200, 90, 170, 255), f * 2.2f);
        a(canvas, width, height, 0.52f, 0.07f, 0.82f, f * 240.0f, Color.argb(170, 176, 110, 255), f * 1.8f);
        a(canvas, width, height, 0.74f, 0.045f, 1.22f, f * 160.0f, Color.argb(170, 40, 230, 210), f * 1.6f);
        for (kh0 kh0Var : this.n) {
            int iArgb = Color.argb(ym.m((int) (kh0Var.f * ((((float) Math.sin((kh0Var.a * 0.01f) + (this.l * 2.1f))) * 0.45f) + 0.55f)), 20, 255), 210, 230, 255);
            Paint paint2 = this.h;
            paint2.setColor(iArgb);
            canvas.drawCircle(kh0Var.a, kh0Var.b, kh0Var.e, paint2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        kh0[] kh0VarArr = this.n;
        int length = kh0VarArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            kh0 kh0Var = kh0VarArr[i5];
            kh0Var.a = (i6 * 173) % i;
            kh0Var.b = (i6 * 97) % i2;
            kh0Var.e = ((i6 % 4) + 1.4f) * getResources().getDisplayMetrics().density;
            kh0Var.c = ((i6 % 7) * 3.2f) + 8.0f;
            kh0Var.d = (-6.0f) - ((i6 % 5) * 2.4f);
            kh0Var.f = ((i6 * 13) % 110) + 70;
            i5++;
            i6++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        view.getClass();
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            this.j = false;
            removeCallbacks(this.p);
            this.k = 0L;
        } else if (this.d) {
            this.k = 0L;
            b();
        }
    }
}
