package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class g70 implements wu0 {
    public static final Method D;
    public static final Method E;
    public Rect A;
    public boolean B;
    public final u5 C;
    public final Context d;
    public ListAdapter e;
    public es f;
    public int i;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public d70 q;
    public View r;
    public AdapterView.OnItemClickListener s;
    public AdapterView.OnItemSelectedListener t;
    public final Handler y;
    public final int g = -2;
    public int h = -2;
    public final int k = 1002;
    public int o = 0;
    public final int p = Integer.MAX_VALUE;
    public final c70 u = new c70(this, 1);
    public final f70 v = new f70(0, this);
    public final e70 w = new e70(this);
    public final c70 x = new c70(this, 0);
    public final Rect z = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                D = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                E = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public g70(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.d = context;
        this.y = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ln0.o, i, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        u5 u5Var = new u5(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ln0.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            ih0.c(u5Var, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        u5Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : wa.i(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.C = u5Var;
        u5Var.setInputMethodMode(1);
    }

    public es a(Context context, boolean z) {
        return new es(context, z);
    }

    @Override // defpackage.wu0
    public final boolean b() {
        return this.C.isShowing();
    }

    public final int c() {
        return this.i;
    }

    @Override // defpackage.wu0
    public final void d() {
        int i;
        int paddingBottom;
        es esVar;
        es esVar2 = this.f;
        Context context = this.d;
        u5 u5Var = this.C;
        if (esVar2 == null) {
            es esVarA = a(context, !this.B);
            this.f = esVarA;
            esVarA.setAdapter(this.e);
            this.f.setOnItemClickListener(this.s);
            this.f.setFocusable(true);
            this.f.setFocusableInTouchMode(true);
            this.f.setOnItemSelectedListener(new z60(this));
            this.f.setOnScrollListener(this.w);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.t;
            if (onItemSelectedListener != null) {
                this.f.setOnItemSelectedListener(onItemSelectedListener);
            }
            u5Var.setContentView(this.f);
        }
        Drawable background = u5Var.getBackground();
        Rect rect = this.z;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.l) {
                this.j = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = a70.a(u5Var, this.r, this.j, u5Var.getInputMethodMode() == 2);
        int i3 = this.g;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.h;
            int iA2 = this.f.a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f.getPaddingBottom() + this.f.getPaddingTop() + i : 0);
        }
        boolean z = u5Var.getInputMethodMode() == 2;
        ih0.d(u5Var, this.k);
        if (u5Var.isShowing()) {
            if (this.r.isAttachedToWindow()) {
                int width = this.h;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.r.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.h;
                    if (z) {
                        u5Var.setWidth(i5 == -1 ? -1 : 0);
                        u5Var.setHeight(0);
                    } else {
                        u5Var.setWidth(i5 == -1 ? -1 : 0);
                        u5Var.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                u5Var.setOutsideTouchable(true);
                int i6 = width;
                View view = this.r;
                int i7 = this.i;
                int i8 = this.j;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                u5Var.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.h;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.r.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        u5Var.setWidth(width2);
        u5Var.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = D;
            if (method != null) {
                try {
                    method.invoke(u5Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            b70.b(u5Var, true);
        }
        u5Var.setOutsideTouchable(true);
        u5Var.setTouchInterceptor(this.v);
        if (this.n) {
            ih0.c(u5Var, this.m);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = E;
            if (method2 != null) {
                try {
                    method2.invoke(u5Var, this.A);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            b70.a(u5Var, this.A);
        }
        u5Var.showAsDropDown(this.r, this.i, this.j, this.o);
        this.f.setSelection(-1);
        if ((!this.B || this.f.isInTouchMode()) && (esVar = this.f) != null) {
            esVar.setListSelectionHidden(true);
            esVar.requestLayout();
        }
        if (this.B) {
            return;
        }
        this.y.post(this.x);
    }

    @Override // defpackage.wu0
    public final void dismiss() {
        u5 u5Var = this.C;
        u5Var.dismiss();
        u5Var.setContentView(null);
        this.f = null;
        this.y.removeCallbacks(this.u);
    }

    public final Drawable e() {
        return this.C.getBackground();
    }

    @Override // defpackage.wu0
    public final es h() {
        return this.f;
    }

    public final void i(Drawable drawable) {
        this.C.setBackgroundDrawable(drawable);
    }

    public final void k(int i) {
        this.j = i;
        this.l = true;
    }

    public final void m(int i) {
        this.i = i;
    }

    public final int o() {
        if (this.l) {
            return this.j;
        }
        return 0;
    }

    public void q(ListAdapter listAdapter) {
        d70 d70Var = this.q;
        if (d70Var == null) {
            this.q = new d70(this);
        } else {
            ListAdapter listAdapter2 = this.e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(d70Var);
            }
        }
        this.e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.q);
        }
        es esVar = this.f;
        if (esVar != null) {
            esVar.setAdapter(this.e);
        }
    }

    public final void r(int i) {
        Drawable background = this.C.getBackground();
        if (background == null) {
            this.h = i;
            return;
        }
        Rect rect = this.z;
        background.getPadding(rect);
        this.h = rect.left + rect.right + i;
    }
}
