package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hu0 {
    public a40 a = new wq0();
    public a40 b = new wq0();
    public a40 c = new wq0();
    public a40 d = new wq0();
    public yk e = new k(0.0f);
    public yk f = new k(0.0f);
    public yk g = new k(0.0f);
    public yk h = new k(0.0f);
    public vs i = new vs();
    public vs j = new vs();
    public vs k = new vs();
    public vs l = new vs();

    public static gu0 a(Context context, int i, int i2, k kVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(kn0.v);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            yk ykVarC = c(typedArrayObtainStyledAttributes, 5, kVar);
            yk ykVarC2 = c(typedArrayObtainStyledAttributes, 8, ykVarC);
            yk ykVarC3 = c(typedArrayObtainStyledAttributes, 9, ykVarC);
            yk ykVarC4 = c(typedArrayObtainStyledAttributes, 7, ykVarC);
            yk ykVarC5 = c(typedArrayObtainStyledAttributes, 6, ykVarC);
            gu0 gu0Var = new gu0();
            gu0Var.a = wa.e(i4);
            gu0Var.e = ykVarC2;
            gu0Var.b = wa.e(i5);
            gu0Var.f = ykVarC3;
            gu0Var.c = wa.e(i6);
            gu0Var.g = ykVarC4;
            gu0Var.d = wa.e(i7);
            gu0Var.h = ykVarC5;
            return gu0Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static gu0 b(Context context, AttributeSet attributeSet, int i, int i2) {
        k kVar = new k(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kn0.p, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, kVar);
    }

    public static yk c(TypedArray typedArray, int i, yk ykVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new k(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new op0(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return ykVar;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(vs.class) && this.j.getClass().equals(vs.class) && this.i.getClass().equals(vs.class) && this.k.getClass().equals(vs.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof wq0) && (this.a instanceof wq0) && (this.c instanceof wq0) && (this.d instanceof wq0));
    }

    public final gu0 e() {
        gu0 gu0Var = new gu0();
        gu0Var.a = this.a;
        gu0Var.b = this.b;
        gu0Var.c = this.c;
        gu0Var.d = this.d;
        gu0Var.e = this.e;
        gu0Var.f = this.f;
        gu0Var.g = this.g;
        gu0Var.h = this.h;
        gu0Var.i = this.i;
        gu0Var.j = this.j;
        gu0Var.k = this.k;
        gu0Var.l = this.l;
        return gu0Var;
    }
}
