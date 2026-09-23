package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t31 extends k31 {
    public static final PorterDuff.Mode m = PorterDuff.Mode.SRC_IN;
    public r31 e;
    public PorterDuffColorFilter f;
    public ColorFilter g;
    public boolean h;
    public boolean i;
    public final float[] j;
    public final Matrix k;
    public final Rect l;

    public t31() {
        this.i = true;
        this.j = new float[9];
        this.k = new Matrix();
        this.l = new Rect();
        r31 r31Var = new r31();
        r31Var.c = null;
        r31Var.d = m;
        r31Var.b = new q31();
        this.e = r31Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.d;
        if (drawable == null) {
            return false;
        }
        sr.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.l;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.g;
        if (colorFilter == null) {
            colorFilter = this.f;
        }
        Matrix matrix = this.k;
        canvas.getMatrix(matrix);
        float[] fArr = this.j;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && tr.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        r31 r31Var = this.e;
        Bitmap bitmap = r31Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != r31Var.f.getHeight()) {
            r31Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            r31Var.k = true;
        }
        boolean z = this.i;
        r31 r31Var2 = this.e;
        if (!z) {
            r31Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(r31Var2.f);
            q31 q31Var = r31Var2.b;
            q31Var.a(q31Var.g, q31.p, canvas2, iMin, iMin2);
        } else if (r31Var2.k || r31Var2.g != r31Var2.c || r31Var2.h != r31Var2.d || r31Var2.j != r31Var2.e || r31Var2.i != r31Var2.b.getRootAlpha()) {
            r31 r31Var3 = this.e;
            r31Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(r31Var3.f);
            q31 q31Var2 = r31Var3.b;
            q31Var2.a(q31Var2.g, q31.p, canvas3, iMin, iMin2);
            r31 r31Var4 = this.e;
            r31Var4.g = r31Var4.c;
            r31Var4.h = r31Var4.d;
            r31Var4.i = r31Var4.b.getRootAlpha();
            r31Var4.j = r31Var4.e;
            r31Var4.k = false;
        }
        r31 r31Var5 = this.e;
        if (r31Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (r31Var5.l == null) {
                Paint paint2 = new Paint();
                r31Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            r31Var5.l.setAlpha(r31Var5.b.getRootAlpha());
            r31Var5.l.setColorFilter(colorFilter);
            paint = r31Var5.l;
        }
        canvas.drawBitmap(r31Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.d;
        return drawable != null ? drawable.getAlpha() : this.e.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.d;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.e.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.d;
        return drawable != null ? sr.c(drawable) : this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.d != null) {
            return new s31(this.d.getConstantState());
        }
        this.e.a = getChangingConfigurations();
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.d;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.e.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.d;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.e.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.d;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        char c;
        int i2;
        Drawable drawable = this.d;
        if (drawable != null) {
            sr.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        r31 r31Var = this.e;
        r31Var.b = new q31();
        TypedArray typedArrayF = sn0.F(resources, theme, attributeSet, wa.a);
        r31 r31Var2 = this.e;
        q31 q31Var = r31Var2.b;
        int i3 = !sn0.s(xmlPullParser, "tintMode") ? -1 : typedArrayF.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        r31Var2.d = mode;
        ColorStateList colorStateListA = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal threadLocal = qg.a;
                try {
                    colorStateListA = qg.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            r31Var2.c = colorStateList;
        }
        boolean z = r31Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayF.getBoolean(5, z);
        }
        r31Var2.e = z;
        float f = q31Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayF.getFloat(7, f);
        }
        q31Var.j = f;
        float f2 = q31Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayF.getFloat(8, f2);
        }
        q31Var.k = f2;
        if (q31Var.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        q31Var.h = typedArrayF.getDimension(3, q31Var.h);
        float dimension = typedArrayF.getDimension(2, q31Var.i);
        q31Var.i = dimension;
        if (q31Var.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = q31Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayF.getFloat(4, alpha);
        }
        q31Var.setAlpha(alpha);
        String string = typedArrayF.getString(0);
        if (string != null) {
            q31Var.m = string;
            q31Var.o.put(string, q31Var);
        }
        typedArrayF.recycle();
        r31Var.a = getChangingConfigurations();
        r31Var.k = true;
        r31 r31Var3 = this.e;
        q31 q31Var2 = r31Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        n31 n31Var = q31Var2.g;
        l8 l8Var = q31Var2.o;
        arrayDeque.push(n31Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                n31 n31Var2 = (n31) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    m31 m31Var = new m31();
                    m31Var.e = 0.0f;
                    m31Var.g = 1.0f;
                    m31Var.h = 1.0f;
                    m31Var.i = 0.0f;
                    m31Var.j = 1.0f;
                    m31Var.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    m31Var.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    m31Var.m = join;
                    m31Var.n = 4.0f;
                    TypedArray typedArrayF2 = sn0.F(resources, theme, attributeSet, wa.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayF2.getString(0);
                        if (string2 != null) {
                            m31Var.b = string2;
                        }
                        String string3 = typedArrayF2.getString(2);
                        if (string3 != null) {
                            m31Var.a = jc1.q(string3);
                        }
                        m31Var.f = sn0.o(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = m31Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayF2.getFloat(12, f3);
                        }
                        m31Var.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayF2.getInt(8, -1) : -1;
                        m31Var.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? m31Var.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayF2.getInt(9, -1) : -1;
                        m31Var.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? m31Var.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = m31Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayF2.getFloat(10, f4);
                        }
                        m31Var.n = f4;
                        m31Var.d = sn0.o(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = m31Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayF2.getFloat(11, f5);
                        }
                        m31Var.g = f5;
                        float f6 = m31Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayF2.getFloat(4, f6);
                        }
                        m31Var.e = f6;
                        float f7 = m31Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayF2.getFloat(6, f7);
                        }
                        m31Var.j = f7;
                        float f8 = m31Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayF2.getFloat(7, f8);
                        }
                        m31Var.k = f8;
                        float f9 = m31Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayF2.getFloat(5, f9);
                        }
                        m31Var.i = f9;
                        int i8 = m31Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = typedArrayF2.getInt(13, i8);
                        }
                        m31Var.c = i8;
                    }
                    typedArrayF2.recycle();
                    n31Var2.b.add(m31Var);
                    if (m31Var.getPathName() != null) {
                        l8Var.put(m31Var.getPathName(), m31Var);
                    }
                    r31Var3.a = r31Var3.a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        l31 l31Var = new l31();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayF3 = sn0.F(resources, theme, attributeSet, wa.d);
                            String string4 = typedArrayF3.getString(0);
                            if (string4 != null) {
                                l31Var.b = string4;
                            }
                            String string5 = typedArrayF3.getString(1);
                            if (string5 != null) {
                                l31Var.a = jc1.q(string5);
                            }
                            l31Var.c = !sn0.s(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                            typedArrayF3.recycle();
                        }
                        n31Var2.b.add(l31Var);
                        if (l31Var.getPathName() != null) {
                            l8Var.put(l31Var.getPathName(), l31Var);
                        }
                        r31Var3.a = r31Var3.a;
                    } else if ("group".equals(name)) {
                        n31 n31Var3 = new n31();
                        TypedArray typedArrayF4 = sn0.F(resources, theme, attributeSet, wa.b);
                        float f10 = n31Var3.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = typedArrayF4.getFloat(5, f10);
                        }
                        n31Var3.c = f10;
                        n31Var3.d = typedArrayF4.getFloat(1, n31Var3.d);
                        n31Var3.e = typedArrayF4.getFloat(2, n31Var3.e);
                        float f11 = n31Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayF4.getFloat(3, f11);
                        }
                        n31Var3.f = f11;
                        float f12 = n31Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayF4.getFloat(4, f12);
                        }
                        n31Var3.g = f12;
                        float f13 = n31Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayF4.getFloat(6, f13);
                        }
                        n31Var3.h = f13;
                        float f14 = n31Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayF4.getFloat(7, f14);
                        }
                        n31Var3.i = f14;
                        String string6 = typedArrayF4.getString(0);
                        if (string6 != null) {
                            n31Var3.k = string6;
                        }
                        n31Var3.c();
                        typedArrayF4.recycle();
                        n31Var2.b.add(n31Var3);
                        arrayDeque.push(n31Var3);
                        if (n31Var3.getGroupName() != null) {
                            l8Var.put(n31Var3.getGroupName(), n31Var3);
                        }
                        r31Var3.a = r31Var3.a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.f = a(r31Var.c, r31Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.d;
        return drawable != null ? drawable.isAutoMirrored() : this.e.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.d;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        r31 r31Var = this.e;
        if (r31Var == null) {
            return false;
        }
        q31 q31Var = r31Var.b;
        if (q31Var.n == null) {
            q31Var.n = Boolean.valueOf(q31Var.g.a());
        }
        if (q31Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.e.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.h && super.mutate() == this) {
            r31 r31Var = this.e;
            r31 r31Var2 = new r31();
            r31Var2.c = null;
            r31Var2.d = m;
            if (r31Var != null) {
                r31Var2.a = r31Var.a;
                q31 q31Var = new q31(r31Var.b);
                r31Var2.b = q31Var;
                if (r31Var.b.e != null) {
                    q31Var.e = new Paint(r31Var.b.e);
                }
                if (r31Var.b.d != null) {
                    r31Var2.b.d = new Paint(r31Var.b.d);
                }
                r31Var2.c = r31Var.c;
                r31Var2.d = r31Var.d;
                r31Var2.e = r31Var.e;
            }
            this.e = r31Var2;
            this.h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        r31 r31Var = this.e;
        ColorStateList colorStateList = r31Var.c;
        if (colorStateList == null || (mode = r31Var.d) == null) {
            z = false;
        } else {
            this.f = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        q31 q31Var = r31Var.b;
        if (q31Var.n == null) {
            q31Var.n = Boolean.valueOf(q31Var.g.a());
        }
        if (q31Var.n.booleanValue()) {
            boolean zB = r31Var.b.g.b(iArr);
            r31Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.e.b.getRootAlpha() != i) {
            this.e.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.e.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.g = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.d;
        if (drawable != null) {
            sr.g(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.d;
        if (drawable != null) {
            sr.h(drawable, colorStateList);
            return;
        }
        r31 r31Var = this.e;
        if (r31Var.c != colorStateList) {
            r31Var.c = colorStateList;
            this.f = a(colorStateList, r31Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.d;
        if (drawable != null) {
            sr.i(drawable, mode);
            return;
        }
        r31 r31Var = this.e;
        if (r31Var.d != mode) {
            r31Var.d = mode;
            this.f = a(r31Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.d;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public t31(r31 r31Var) {
        this.i = true;
        this.j = new float[9];
        this.k = new Matrix();
        this.l = new Rect();
        this.e = r31Var;
        this.f = a(r31Var.c, r31Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
