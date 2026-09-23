package com.kiberportal.lite;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import defpackage.q50;
import defpackage.ym;
import defpackage.z8;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class LatencyGraphView extends View {
    public final int d;
    public final int[] e;
    public int f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Path j;
    public final Path k;
    public final float l;
    public float m;
    public long n;
    public boolean o;
    public final int p;
    public final int q;
    public final z8 r;

    static {
        Color.parseColor("#5EEAD4");
        Color.parseColor("#E8B86D");
        Color.parseColor("#F07178");
        Color.parseColor("#5A6178");
        Color.parseColor("#6C9CFF");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatencyGraphView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        this.d = 40;
        this.e = new int[40];
        this.g = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        this.h = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        this.i = paint2;
        this.j = new Path();
        this.k = new Path();
        this.l = 420.0f;
        this.p = 160;
        this.q = Color.parseColor("#22E38A");
        setLayerType(2, null);
        setWillNotDraw(false);
        this.r = new z8(11, this);
    }

    public final void a(int i) {
        int i2 = this.f;
        int i3 = this.d;
        int[] iArr = this.e;
        if (i2 < i3) {
            iArr[i2] = i;
            this.f = i2 + 1;
        } else {
            int i4 = i3 - 1;
            System.arraycopy(iArr, 1, iArr, 0, i4);
            iArr[i4] = i;
        }
        invalidate();
    }

    public final void b() {
        if (!this.o && getVisibility() == 0 && isAttachedToWindow()) {
            this.o = true;
            postOnAnimationDelayed(this.r, 32L);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = 0L;
        b();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.o = false;
        removeCallbacks(this.r);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float fSin;
        float f2;
        float f3;
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f4 = getResources().getDisplayMetrics().density;
        float f5 = f4 * 8.0f;
        float f6 = height - (4.0f * f4);
        float f7 = f6 - f5;
        if (f7 < f5) {
            f7 = f5;
        }
        int i2 = this.f;
        int i3 = 1;
        boolean z = i2 >= 2;
        if (!z) {
            i2 = this.p;
        }
        float[] fArr = new float[i2];
        float[] fArr2 = new float[i2];
        int i4 = 0;
        while (i4 < i2) {
            if (i2 == i3) {
                f = 0.5f;
                i = 0;
            } else {
                i = 0;
                f = i4 / (i2 - 1.0f);
            }
            fArr[i4] = f * width;
            if (z) {
                int i5 = this.e[i4];
                if (i5 < 0) {
                    i5 = i;
                }
                float fM = ym.m(i5, 8, (int) r9) / this.l;
                f2 = 0.1f;
                f3 = 1.0f;
                fSin = ym.l(fM, 0.1f, 1.0f);
            } else {
                fSin = (((float) Math.sin((this.m * 1.35f) + (f * 6.2831855f * 1.25f))) * 0.26f) + 0.46f;
                f2 = 0.1f;
                f3 = 1.0f;
            }
            fArr2[i4] = f6 - (ym.l(fSin, f2, f3) * f7);
            i4++;
            i3 = 1;
        }
        Path path = this.k;
        path.reset();
        if (i2 > 0) {
            path.moveTo(fArr[0], fArr2[0]);
            if (i2 != 1) {
                if (i2 == 2) {
                    path.lineTo(fArr[1], fArr2[1]);
                } else {
                    int i6 = i2 - 1;
                    int i7 = 0;
                    while (i7 < i6) {
                        int i8 = i7 - 1;
                        if (i8 < 0) {
                            i8 = 0;
                        }
                        int i9 = i7 + 1;
                        int i10 = i7 + 2;
                        if (i10 > i6) {
                            i10 = i6;
                        }
                        float f8 = fArr[i7];
                        float f9 = fArr[i9];
                        float f10 = ((f9 - fArr[i8]) / 6.0f) + f8;
                        float f11 = fArr2[i7];
                        float f12 = fArr2[i9];
                        path.cubicTo(f10, ((f12 - fArr2[i8]) / 6.0f) + f11, f9 - ((fArr[i10] - f8) / 6.0f), f12 - ((fArr2[i10] - f11) / 6.0f), f9, f12);
                        i7 = i9;
                    }
                }
            }
        }
        Path path2 = this.j;
        path2.reset();
        path2.addPath(path);
        path2.lineTo(fArr[i2 - 1], f6);
        path2.lineTo(fArr[0], f6);
        path2.close();
        int i11 = this.q;
        LinearGradient linearGradient = new LinearGradient(0.0f, f5, 0.0f, f6, new int[]{Color.argb(140, Color.red(i11), Color.green(i11), Color.blue(i11)), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = this.g;
        paint.setShader(linearGradient);
        canvas.drawPath(path2, paint);
        Paint paint2 = this.h;
        paint2.setStrokeWidth(12.0f * f4);
        paint2.setColor(Color.argb(70, Color.red(i11), Color.green(i11), Color.blue(i11)));
        canvas.drawPath(path, paint2);
        Paint paint3 = this.i;
        paint3.setStrokeWidth(f4 * 3.0f);
        paint3.setColor(i11);
        canvas.drawPath(path, paint3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof q50)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        q50 q50Var = (q50) parcelable;
        super.onRestoreInstanceState(q50Var.getSuperState());
        this.f = 0;
        for (int i : q50Var.d) {
            int i2 = this.f;
            if (i2 < this.d) {
                this.e[i2] = i;
                this.f = i2 + 1;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        q50 q50Var = new q50(super.onSaveInstanceState());
        q50Var.d = new int[0];
        q50Var.d = Arrays.copyOf(this.e, this.f);
        return q50Var;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        view.getClass();
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            this.n = 0L;
            b();
        } else {
            this.o = false;
            removeCallbacks(this.r);
        }
    }
}
