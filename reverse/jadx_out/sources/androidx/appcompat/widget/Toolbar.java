package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import defpackage.a01;
import defpackage.an;
import defpackage.b01;
import defpackage.c;
import defpackage.c01;
import defpackage.d01;
import defpackage.e01;
import defpackage.f01;
import defpackage.fx0;
import defpackage.ga1;
import defpackage.h01;
import defpackage.l1;
import defpackage.ln0;
import defpackage.q5;
import defpackage.qx;
import defpackage.s5;
import defpackage.t51;
import defpackage.tb0;
import defpackage.v6;
import defpackage.w41;
import defpackage.wa;
import defpackage.xb0;
import defpackage.y1;
import defpackage.ya0;
import defpackage.z8;
import defpackage.zq0;
import defpackage.zz0;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public CharSequence A;
    public CharSequence B;
    public ColorStateList C;
    public ColorStateList D;
    public boolean E;
    public boolean F;
    public final ArrayList G;
    public final ArrayList H;
    public final int[] I;
    public final ga1 J;
    public ArrayList K;
    public final a01 L;
    public h01 M;
    public y1 N;
    public c01 O;
    public boolean P;
    public OnBackInvokedCallback Q;
    public OnBackInvokedDispatcher R;
    public boolean S;
    public final z8 T;
    public ActionMenuView d;
    public v6 e;
    public v6 f;
    public q5 g;
    public s5 h;
    public final Drawable i;
    public final CharSequence j;
    public q5 k;
    public View l;
    public Context m;
    public int n;
    public int o;
    public int p;
    public final int q;
    public final int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public zq0 w;
    public int x;
    public int y;
    public final int z;

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.z = 8388627;
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new int[2];
        this.J = new ga1(new zz0(this, 1));
        this.K = new ArrayList();
        this.L = new a01(this);
        this.T = new z8(19, this);
        Context context2 = getContext();
        int[] iArr = ln0.x;
        ga1 ga1VarV = ga1.v(context2, attributeSet, iArr, R.attr.toolbarStyle);
        w41.k(this, context, iArr, attributeSet, (TypedArray) ga1VarV.b, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) ga1VarV.b;
        this.o = typedArray.getResourceId(28, 0);
        this.p = typedArray.getResourceId(19, 0);
        this.z = typedArray.getInteger(0, 8388627);
        this.q = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.v = dimensionPixelOffset;
        this.u = dimensionPixelOffset;
        this.t = dimensionPixelOffset;
        this.s = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.s = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.t = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.u = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.v = dimensionPixelOffset5;
        }
        this.r = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        zq0 zq0Var = this.w;
        zq0Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            zq0Var.e = dimensionPixelSize;
            zq0Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            zq0Var.f = dimensionPixelSize2;
            zq0Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            zq0Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.x = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.y = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.i = ga1VarV.o(4);
        this.j = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.m = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableO = ga1VarV.o(16);
        if (drawableO != null) {
            setNavigationIcon(drawableO);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableO2 = ga1VarV.o(11);
        if (drawableO2 != null) {
            setLogo(drawableO2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(ga1VarV.n(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(ga1VarV.n(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        ga1VarV.z();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new fx0(getContext());
    }

    public static d01 h() {
        d01 d01Var = new d01(-2, -2);
        d01Var.b = 0;
        d01Var.a = 8388627;
        return d01Var;
    }

    public static d01 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof d01;
        if (z) {
            d01 d01Var = (d01) layoutParams;
            d01 d01Var2 = new d01(d01Var);
            d01Var2.b = 0;
            d01Var2.b = d01Var.b;
            return d01Var2;
        }
        if (z) {
            d01 d01Var3 = new d01((d01) layoutParams);
            d01Var3.b = 0;
            return d01Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            d01 d01Var4 = new d01(layoutParams);
            d01Var4.b = 0;
            return d01Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        d01 d01Var5 = new d01(marginLayoutParams);
        d01Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) d01Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) d01Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) d01Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) d01Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return d01Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                d01 d01Var = (d01) childAt.getLayoutParams();
                if (d01Var.b == 0 && t(childAt)) {
                    int i3 = d01Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            d01 d01Var2 = (d01) childAt2.getLayoutParams();
            if (d01Var2.b == 0 && t(childAt2)) {
                int i5 = d01Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        d01 d01VarH = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (d01) layoutParams;
        d01VarH.b = 1;
        if (!z || this.l == null) {
            addView(view, d01VarH);
        } else {
            view.setLayoutParams(d01VarH);
            this.H.add(view);
        }
    }

    public final void c() {
        if (this.k == null) {
            q5 q5Var = new q5(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.k = q5Var;
            q5Var.setImageDrawable(this.i);
            this.k.setContentDescription(this.j);
            d01 d01VarH = h();
            d01VarH.a = (this.q & 112) | 8388611;
            d01VarH.b = 2;
            this.k.setLayoutParams(d01VarH);
            this.k.setOnClickListener(new l1(3, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof d01);
    }

    public final void d() {
        if (this.w == null) {
            zq0 zq0Var = new zq0();
            zq0Var.a = 0;
            zq0Var.b = 0;
            zq0Var.c = Integer.MIN_VALUE;
            zq0Var.d = Integer.MIN_VALUE;
            zq0Var.e = 0;
            zq0Var.f = 0;
            zq0Var.g = false;
            zq0Var.h = false;
            this.w = zq0Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.d;
        if (actionMenuView.s == null) {
            tb0 tb0Var = (tb0) actionMenuView.getMenu();
            if (this.O == null) {
                this.O = new c01(this);
            }
            this.d.setExpandedActionViewsExclusive(true);
            tb0Var.b(this.O, this.m);
            u();
        }
    }

    public final void f() {
        if (this.d == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.d = actionMenuView;
            actionMenuView.setPopupTheme(this.n);
            this.d.setOnMenuItemClickListener(this.L);
            ActionMenuView actionMenuView2 = this.d;
            a01 a01Var = new a01(this);
            actionMenuView2.getClass();
            actionMenuView2.x = a01Var;
            d01 d01VarH = h();
            d01VarH.a = (this.q & 112) | 8388613;
            this.d.setLayoutParams(d01VarH);
            b(this.d, false);
        }
    }

    public final void g() {
        if (this.g == null) {
            this.g = new q5(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            d01 d01VarH = h();
            d01VarH.a = (this.q & 112) | 8388611;
            this.g.setLayoutParams(d01VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        d01 d01Var = new d01(context, attributeSet);
        d01Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ln0.b);
        d01Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        d01Var.b = 0;
        return d01Var;
    }

    public CharSequence getCollapseContentDescription() {
        q5 q5Var = this.k;
        if (q5Var != null) {
            return q5Var.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        q5 q5Var = this.k;
        if (q5Var != null) {
            return q5Var.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        zq0 zq0Var = this.w;
        if (zq0Var != null) {
            return zq0Var.g ? zq0Var.a : zq0Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.y;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        zq0 zq0Var = this.w;
        if (zq0Var != null) {
            return zq0Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        zq0 zq0Var = this.w;
        if (zq0Var != null) {
            return zq0Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        zq0 zq0Var = this.w;
        if (zq0Var != null) {
            return zq0Var.g ? zq0Var.b : zq0Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.x;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        tb0 tb0Var;
        ActionMenuView actionMenuView = this.d;
        return (actionMenuView == null || (tb0Var = actionMenuView.s) == null || !tb0Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.y, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.x, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        s5 s5Var = this.h;
        if (s5Var != null) {
            return s5Var.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        s5 s5Var = this.h;
        if (s5Var != null) {
            return s5Var.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.d.getMenu();
    }

    public View getNavButtonView() {
        return this.g;
    }

    public CharSequence getNavigationContentDescription() {
        q5 q5Var = this.g;
        if (q5Var != null) {
            return q5Var.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        q5 q5Var = this.g;
        if (q5Var != null) {
            return q5Var.getDrawable();
        }
        return null;
    }

    public y1 getOuterActionMenuPresenter() {
        return this.N;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.d.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.m;
    }

    public int getPopupTheme() {
        return this.n;
    }

    public CharSequence getSubtitle() {
        return this.B;
    }

    public final TextView getSubtitleTextView() {
        return this.f;
    }

    public CharSequence getTitle() {
        return this.A;
    }

    public int getTitleMarginBottom() {
        return this.v;
    }

    public int getTitleMarginEnd() {
        return this.t;
    }

    public int getTitleMarginStart() {
        return this.s;
    }

    public int getTitleMarginTop() {
        return this.u;
    }

    public final TextView getTitleTextView() {
        return this.e;
    }

    public an getWrapper() {
        Drawable drawable;
        if (this.M == null) {
            h01 h01Var = new h01();
            h01Var.n = 0;
            h01Var.a = this;
            h01Var.h = getTitle();
            h01Var.i = getSubtitle();
            h01Var.g = h01Var.h != null;
            h01Var.f = getNavigationIcon();
            ga1 ga1VarV = ga1.v(getContext(), null, ln0.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) ga1VarV.b;
            h01Var.o = ga1VarV.o(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                h01Var.g = true;
                h01Var.h = text;
                if ((h01Var.b & 8) != 0) {
                    setTitle(text);
                    if (h01Var.g) {
                        w41.m(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                h01Var.i = text2;
                if ((h01Var.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableO = ga1VarV.o(20);
            if (drawableO != null) {
                h01Var.e = drawableO;
                h01Var.c();
            }
            Drawable drawableO2 = ga1VarV.o(17);
            if (drawableO2 != null) {
                h01Var.d = drawableO2;
                h01Var.c();
            }
            if (h01Var.f == null && (drawable = h01Var.o) != null) {
                h01Var.f = drawable;
                if ((h01Var.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            h01Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = h01Var.c;
                if (view != null && (h01Var.b & 16) != 0) {
                    removeView(view);
                }
                h01Var.c = viewInflate;
                if (viewInflate != null && (h01Var.b & 16) != 0) {
                    addView(viewInflate);
                }
                h01Var.a(h01Var.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.w.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.o = resourceId2;
                v6 v6Var = this.e;
                if (v6Var != null) {
                    v6Var.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.p = resourceId3;
                v6 v6Var2 = this.f;
                if (v6Var2 != null) {
                    v6Var2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            ga1VarV.z();
            if (R.string.abc_action_bar_up_description != h01Var.n) {
                h01Var.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = h01Var.n;
                    h01Var.j = i != 0 ? getContext().getString(i) : null;
                    h01Var.b();
                }
            }
            h01Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new ya0(h01Var));
            this.M = h01Var;
        }
        return this.M;
    }

    public final int j(View view, int i) {
        d01 d01Var = (d01) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = d01Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.z & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) d01Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) d01Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) d01Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final void n() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.J.b).iterator();
        while (it.hasNext()) {
            ((qx) it.next()).a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.K = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.H.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.F = false;
        }
        if (!this.F) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.F = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.F = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = t51.a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (t(this.g)) {
            s(this.g, i, 0, i2, this.r);
            iK = k(this.g) + this.g.getMeasuredWidth();
            iMax = Math.max(0, l(this.g) + this.g.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.g.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (t(this.k)) {
            s(this.k, i, 0, i2, this.r);
            iK = k(this.k) + this.k.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.k) + this.k.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.k.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.I;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (t(this.d)) {
            s(this.d, i, iMax3, i2, this.r);
            iK2 = k(this.d) + this.d.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.d) + this.d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.d.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (t(this.l)) {
            iMax5 += r(this.l, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.l) + this.l.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.l.getMeasuredState());
        }
        if (t(this.h)) {
            iMax5 += r(this.h, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.h) + this.h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((d01) childAt.getLayoutParams()).b == 0 && t(childAt)) {
                iMax5 += r(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.u + this.v;
        int i7 = this.s + this.t;
        if (t(this.e)) {
            r(this.e, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.e) + this.e.getMeasuredWidth();
            iL = l(this.e) + this.e.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.e.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (t(this.f)) {
            iMax2 = Math.max(iMax2, r(this.f, i, i5 + i7, i2, i6 + iL, iArr));
            iL += l(this.f) + this.f.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.P) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (t(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof f01)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f01 f01Var = (f01) parcelable;
        super.onRestoreInstanceState(f01Var.d);
        ActionMenuView actionMenuView = this.d;
        tb0 tb0Var = actionMenuView != null ? actionMenuView.s : null;
        int i = f01Var.f;
        if (i != 0 && this.O != null && tb0Var != null && (menuItemFindItem = tb0Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (f01Var.g) {
            z8 z8Var = this.T;
            removeCallbacks(z8Var);
            post(z8Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        zq0 zq0Var = this.w;
        boolean z = i == 1;
        if (z == zq0Var.g) {
            return;
        }
        zq0Var.g = z;
        if (!zq0Var.h) {
            zq0Var.a = zq0Var.e;
            zq0Var.b = zq0Var.f;
            return;
        }
        if (z) {
            int i2 = zq0Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = zq0Var.e;
            }
            zq0Var.a = i2;
            int i3 = zq0Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = zq0Var.f;
            }
            zq0Var.b = i3;
            return;
        }
        int i4 = zq0Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = zq0Var.e;
        }
        zq0Var.a = i4;
        int i5 = zq0Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = zq0Var.f;
        }
        zq0Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        y1 y1Var;
        xb0 xb0Var;
        f01 f01Var = new f01(super.onSaveInstanceState());
        c01 c01Var = this.O;
        if (c01Var != null && (xb0Var = c01Var.e) != null) {
            f01Var.f = xb0Var.a;
        }
        ActionMenuView actionMenuView = this.d;
        f01Var.g = (actionMenuView == null || (y1Var = actionMenuView.w) == null || !y1Var.h()) ? false : true;
        return f01Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.E = false;
        }
        if (!this.E) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.E = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.E = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        d01 d01Var = (d01) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) d01Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) d01Var).rightMargin + iMax;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        d01 d01Var = (d01) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) d01Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) d01Var).leftMargin);
    }

    public final int r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.S != z) {
            this.S = z;
            u();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        q5 q5Var = this.k;
        if (q5Var != null) {
            q5Var.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.k.setImageDrawable(drawable);
        } else {
            q5 q5Var = this.k;
            if (q5Var != null) {
                q5Var.setImageDrawable(this.i);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.P = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.y) {
            this.y = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.x) {
            this.x = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        s5 s5Var = this.h;
        if (drawable != null) {
            if (s5Var == null) {
                this.h = new s5(getContext(), null, 0);
            }
            if (!o(this.h)) {
                b(this.h, true);
            }
        } else if (s5Var != null && o(s5Var)) {
            removeView(this.h);
            this.H.remove(this.h);
        }
        s5 s5Var2 = this.h;
        if (s5Var2 != null) {
            s5Var2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.h == null) {
            this.h = new s5(getContext(), null, 0);
        }
        s5 s5Var = this.h;
        if (s5Var != null) {
            s5Var.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        q5 q5Var = this.g;
        if (q5Var != null) {
            q5Var.setContentDescription(charSequence);
            c.Q(this.g, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.g)) {
                b(this.g, true);
            }
        } else {
            q5 q5Var = this.g;
            if (q5Var != null && o(q5Var)) {
                removeView(this.g);
                this.H.remove(this.g);
            }
        }
        q5 q5Var2 = this.g;
        if (q5Var2 != null) {
            q5Var2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.g.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.d.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.n != i) {
            this.n = i;
            if (i == 0) {
                this.m = getContext();
            } else {
                this.m = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        v6 v6Var = this.f;
        if (!zIsEmpty) {
            if (v6Var == null) {
                Context context = getContext();
                v6 v6Var2 = new v6(context, null);
                this.f = v6Var2;
                v6Var2.setSingleLine();
                this.f.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.p;
                if (i != 0) {
                    this.f.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.D;
                if (colorStateList != null) {
                    this.f.setTextColor(colorStateList);
                }
            }
            if (!o(this.f)) {
                b(this.f, true);
            }
        } else if (v6Var != null && o(v6Var)) {
            removeView(this.f);
            this.H.remove(this.f);
        }
        v6 v6Var3 = this.f;
        if (v6Var3 != null) {
            v6Var3.setText(charSequence);
        }
        this.B = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.D = colorStateList;
        v6 v6Var = this.f;
        if (v6Var != null) {
            v6Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        v6 v6Var = this.e;
        if (!zIsEmpty) {
            if (v6Var == null) {
                Context context = getContext();
                v6 v6Var2 = new v6(context, null);
                this.e = v6Var2;
                v6Var2.setSingleLine();
                this.e.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.o;
                if (i != 0) {
                    this.e.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    this.e.setTextColor(colorStateList);
                }
            }
            if (!o(this.e)) {
                b(this.e, true);
            }
        } else if (v6Var != null && o(v6Var)) {
            removeView(this.e);
            this.H.remove(this.e);
        }
        v6 v6Var3 = this.e;
        if (v6Var3 != null) {
            v6Var3.setText(charSequence);
        }
        this.A = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.v = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.t = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.u = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.C = colorStateList;
        v6 v6Var = this.e;
        if (v6Var != null) {
            v6Var.setTextColor(colorStateList);
        }
    }

    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void u() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = b01.a(this);
            c01 c01Var = this.O;
            int i = 0;
            boolean z = (c01Var == null || c01Var.e == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.S) ? false : true;
            if (z && this.R == null) {
                if (this.Q == null) {
                    this.Q = b01.b(new zz0(this, i));
                }
                b01.c(onBackInvokedDispatcherA, this.Q);
                this.R = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.R) == null) {
                return;
            }
            b01.d(onBackInvokedDispatcher, this.Q);
            this.R = null;
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(wa.i(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(wa.i(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(wa.i(getContext(), i));
    }

    public void setOnMenuItemClickListener(e01 e01Var) {
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
