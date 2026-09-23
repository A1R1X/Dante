package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class lb0 extends Drawable.ConstantState {
    public hu0 a;
    public ys b;
    public ColorStateList c;
    public ColorStateList d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public Rect g;
    public final float h;
    public float i;
    public float j;
    public int k;
    public float l;
    public float m;
    public int n;
    public int o;
    public final Paint.Style p;

    public lb0(lb0 lb0Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = Paint.Style.FILL_AND_STROKE;
        this.a = lb0Var.a;
        this.b = lb0Var.b;
        this.j = lb0Var.j;
        this.c = lb0Var.c;
        this.d = lb0Var.d;
        this.f = lb0Var.f;
        this.e = lb0Var.e;
        this.k = lb0Var.k;
        this.h = lb0Var.h;
        this.o = lb0Var.o;
        this.i = lb0Var.i;
        this.l = lb0Var.l;
        this.m = lb0Var.m;
        this.n = lb0Var.n;
        this.p = lb0Var.p;
        if (lb0Var.g != null) {
            this.g = new Rect(lb0Var.g);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        mb0 mb0Var = new mb0(this);
        mb0Var.h = true;
        return mb0Var;
    }

    public lb0(hu0 hu0Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = Paint.Style.FILL_AND_STROKE;
        this.a = hu0Var;
        this.b = null;
    }
}
