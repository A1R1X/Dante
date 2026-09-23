package com.kiberportal.lite;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import defpackage.ig;
import defpackage.n11;
import defpackage.nb1;
import defpackage.o11;
import defpackage.p11;
import defpackage.ug0;
import defpackage.xk0;
import defpackage.ym;
import defpackage.z8;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class TronRingsView extends View {
    public final float A;
    public final float B;
    public final float C;
    public final float D;
    public final float E;
    public final Paint F;
    public final Paint G;
    public final Paint H;
    public final Paint I;
    public final ArrayList J;
    public final ArrayList K;
    public final z8 L;
    public o11 d;
    public long e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    public final boolean n;
    public final float o;
    public final int[] p;
    public final int[] q;
    public final int[] r;
    public final float[] s;
    public final float t;
    public final long u;
    public final float v;
    public final float w;
    public final float x;
    public final int[] y;
    public final float[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TronRingsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        this.d = o11.d;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        boolean z = (activityManager != null ? activityManager.isLowRamDevice() : false) || Build.VERSION.SDK_INT <= 28 || Runtime.getRuntime().availableProcessors() <= 4;
        this.n = z;
        float f = context.getResources().getDisplayMetrics().density;
        this.o = f;
        this.p = new int[]{112, 198, 112};
        this.q = new int[]{228, 176, 228};
        this.r = new int[]{255, 255, 255};
        this.s = z ? new float[]{0.0f, 0.5f} : new float[]{0.0f, 0.25f, 0.5f, 0.75f};
        this.t = z ? 8600.0f : 7200.0f;
        this.u = 32L;
        this.v = 2.15f * f;
        this.w = 1.3f * f;
        this.x = 2.4f;
        this.y = new int[]{Color.rgb(191, 177, 216)};
        this.z = z ? new float[]{0.0f, 0.5f} : new float[]{0.0f, 0.25f, 0.5f, 0.75f};
        this.A = z ? 12740.0f : 11180.0f;
        this.B = 2.65f;
        this.C = z ? 0.15f : 0.19f;
        this.D = f * 5.5f;
        this.E = z ? 0.5f : 0.72f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.F = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        this.G = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        this.H = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.FILL);
        this.I = paint4;
        this.J = new ArrayList(64);
        this.K = new ArrayList(128);
        this.L = new z8(20, this);
    }

    public static void b(TronRingsView tronRingsView) {
        tronRingsView.getClass();
        o11 o11Var = tronRingsView.d;
        o11 o11Var2 = o11.d;
        if (o11Var == o11Var2) {
            return;
        }
        tronRingsView.d = o11Var2;
        tronRingsView.setLayerType(0, null);
        tronRingsView.e = 0L;
        tronRingsView.f = 0.0f;
        if (tronRingsView.l) {
            tronRingsView.l = false;
            tronRingsView.removeCallbacks(tronRingsView.L);
        }
        tronRingsView.invalidate();
    }

    public final void a() {
        if (!this.l && this.d == o11.e && isAttachedToWindow()) {
            this.l = true;
            boolean z = this.n;
            z8 z8Var = this.L;
            if (z) {
                postOnAnimationDelayed(z8Var, this.u);
            } else {
                postOnAnimation(z8Var);
            }
        }
    }

    public final void c(int i, int i2) {
        float f;
        float f2 = i;
        this.g = f2;
        float f3 = i2;
        this.h = f3;
        this.i = f2 / 2.0f;
        this.j = (this.m ? 0.52f : 0.43f) * f3;
        this.k = ((float) Math.hypot(f2, f3)) * 1.1f;
        ArrayList arrayList = this.J;
        arrayList.clear();
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int i3 = 0;
        nb1 nb1Var = new nb1(1498367829, 0);
        int i4 = this.n ? 36 : i < i2 ? 44 : 62;
        int i5 = 0;
        while (true) {
            f = this.o;
            if (i5 >= i4) {
                break;
            }
            arrayList.add(new p11(nb1Var.b() * f2, nb1Var.b() * f3, ((nb1Var.b() * 1.35f) + 0.65f) * f));
            i5++;
        }
        float fMin = Math.min(170.0f * f, Math.max(f * 118.0f, Math.min(i, i2) * 0.17f));
        int size = arrayList.size();
        while (i3 < size) {
            ArrayList arrayList3 = new ArrayList(4);
            Object obj = arrayList.get(i3);
            obj.getClass();
            p11 p11Var = (p11) obj;
            int i6 = i3 + 1;
            int size2 = arrayList.size();
            for (int i7 = i6; i7 < size2; i7++) {
                Object obj2 = arrayList.get(i7);
                obj2.getClass();
                p11 p11Var2 = (p11) obj2;
                float fHypot = (float) Math.hypot(p11Var.a - p11Var2.a, p11Var.b - p11Var2.b);
                if (fHypot <= fMin) {
                    arrayList3.add(new ug0(Integer.valueOf(i7), Float.valueOf(fHypot)));
                }
            }
            Iterator it = ig.H0(ig.G0(arrayList3, new xk0(12)), 2).iterator();
            while (it.hasNext()) {
                arrayList2.add(new n11(i3, ((Number) ((ug0) it.next()).d).intValue()));
            }
            i3 = i6;
        }
    }

    public final float d(float f, float f2) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        return (float) Math.pow(1.0f - ym.l((ym.l(f / f2, 0.0f, 1.0f) - 0.44f) / 0.56f, 0.0f, 1.0f), this.B);
    }

    public final float e() {
        float f = this.i;
        double dMax = Math.max(f, this.g - f);
        float f2 = this.j;
        return (this.o * 72.0f) + ((float) Math.hypot(dMax, Math.max(f2, this.h - f2)));
    }

    public final float f(float f, float f2) {
        float fE = e();
        float fHypot = (float) Math.hypot(f - this.i, (f2 - this.j) * 1.025f);
        float f3 = this.D * 3.2f;
        float fMax = 0.0f;
        for (float f4 : this.z) {
            float f5 = ((((this.f - f4) % 1.0f) + 1.0f) % 1.0f) * fE;
            float fAbs = Math.abs(fHypot - f5);
            if (fAbs <= f3) {
                float fL = ym.l(1.0f - (fAbs / f3), 0.0f, 1.0f);
                fMax = Math.max(fMax, d(f5, fE) * (3.0f - (fL * 2.0f)) * fL * fL);
            }
        }
        return fMax;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == o11.e) {
            a();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (this.l) {
            this.l = false;
            removeCallbacks(this.L);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ArrayList arrayList;
        p11 p11Var;
        float f2;
        canvas.getClass();
        if (this.d == o11.e && this.g > 0.0f && this.h > 0.0f && this.k > 0.0f) {
            int i = 255;
            int i2 = 0;
            float f3 = 1.0f;
            if (!this.m) {
                float[] fArr = this.s;
                int length = fArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    float f4 = (((this.f - fArr[i3]) % 1.0f) + 1.0f) % 1.0f;
                    float f5 = this.k * f4;
                    float f6 = 1.0f - f4;
                    int iM = ym.m((int) ((f6 * f6 * 128.0f) + 16.0f), 0, 255);
                    int[] iArr = this.p;
                    int i4 = iArr[i3 % iArr.length];
                    int[] iArr2 = this.q;
                    int i5 = iArr2[i3 % iArr2.length];
                    int[] iArr3 = this.r;
                    int i6 = iArr3[i3 % iArr3.length];
                    float f7 = this.v;
                    float f8 = f7 - ((f4 * 0.2f) * f7);
                    float f9 = this.w;
                    if (f8 < f9) {
                        f8 = f9;
                    }
                    boolean z = this.n;
                    Paint paint = this.F;
                    if (!z) {
                        paint.setColor(Color.argb(ym.m((int) (iM * 0.28f), 0, 255), i4, i5, i6));
                        paint.setStrokeWidth(this.x * f8);
                        canvas.drawCircle(this.i, this.j, f5, paint);
                    }
                    paint.setColor(Color.argb(iM, i4, i5, i6));
                    paint.setStrokeWidth(f8);
                    canvas.drawCircle(this.i, this.j, f5, paint);
                }
                return;
            }
            float fE = e();
            float[] fArr2 = this.z;
            int length2 = fArr2.length;
            int i7 = 0;
            while (i7 < length2) {
                float f10 = ((((this.f - fArr2[i7]) % f3) + f3) % f3) * fE;
                float fD = d(f10, fE);
                if (fD > 0.001f) {
                    int[] iArr4 = this.y;
                    int i8 = iArr4[i7 % iArr4.length];
                    int iM2 = ym.m((int) (this.C * 255.0f * fD), i2, i);
                    float f11 = this.D;
                    float f12 = f10 + f11;
                    float f13 = f12 < f3 ? f3 : f12;
                    float f14 = this.i;
                    float f15 = this.j;
                    float f16 = iM2;
                    f2 = fE;
                    int[] iArr5 = {0, Color.argb(ym.m((int) (f16 * 0.14f), i2, i), Color.red(i8), Color.green(i8), Color.blue(i8)), Color.argb(iM2, Color.red(i8), Color.green(i8), Color.blue(i8)), Color.argb(ym.m((int) (f16 * 0.1f), 0, 255), Color.red(i8), Color.green(i8), Color.blue(i8)), 0};
                    float f17 = 0.26f * f11;
                    RadialGradient radialGradient = new RadialGradient(f14, f15, f13, iArr5, new float[]{ym.l((f10 - f11) / f13, 0.0f, 1.0f), ym.l((f10 - f17) / f13, 0.0f, 1.0f), ym.l(f10 / f13, 0.0f, 1.0f), ym.l((f17 + f10) / f13, 0.0f, 1.0f), 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint2 = this.G;
                    paint2.setShader(radialGradient);
                    paint2.setStrokeWidth(f11);
                    canvas.drawCircle(this.i, this.j, f10, paint2);
                    paint2.setShader(null);
                } else {
                    f2 = fE;
                }
                i7++;
                fE = f2;
                i = 255;
                i2 = 0;
                f3 = 1.0f;
            }
            int i9 = 3;
            Iterator it = this.K.iterator();
            it.getClass();
            while (true) {
                boolean zHasNext = it.hasNext();
                f = this.E;
                arrayList = this.J;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                next.getClass();
                n11 n11Var = (n11) next;
                p11 p11Var2 = (p11) ig.u0(arrayList, n11Var.a);
                if (p11Var2 != null && (p11Var = (p11) ig.u0(arrayList, n11Var.b)) != null) {
                    float f18 = f((p11Var2.a + p11Var.a) * 0.5f, (p11Var2.b + p11Var.b) * 0.5f);
                    int iM3 = ym.m((int) (((f * f18 * 0.3f) + 0.0f) * 255.0f), 0, 92);
                    int i10 = i9;
                    if (iM3 > i10) {
                        int iArgb = Color.argb(iM3, 191, 177, 216);
                        Paint paint3 = this.H;
                        paint3.setColor(iArgb);
                        float f19 = this.o;
                        paint3.setStrokeWidth((f18 * 0.45f * f19) + (0.75f * f19));
                        canvas.drawLine(p11Var2.a, p11Var2.b, p11Var.a, p11Var.b, paint3);
                    }
                    i9 = i10;
                }
            }
            Iterator it2 = arrayList.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                next2.getClass();
                p11 p11Var3 = (p11) next2;
                float f20 = p11Var3.b;
                float f21 = p11Var3.a;
                float f22 = f(f21, f20);
                int iArgb2 = Color.argb(ym.m((int) (((f22 * f * 0.5f) + 0.0f) * 255.0f), 0, 184), 191, 177, 216);
                Paint paint4 = this.I;
                paint4.setColor(iArgb2);
                canvas.drawCircle(f21, f20, ((f22 * 1.5f) + 1.0f) * p11Var3.c, paint4);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c(i, i2);
    }

    public final void setYogurtIndigoEnabled(boolean z) {
        if (this.m == z) {
            return;
        }
        this.m = z;
        c(getWidth(), getHeight());
        if (this.d == o11.e) {
            this.e = 0L;
            this.f = 0.0f;
            invalidate();
        }
    }
}
