package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import go.kiberportal.gojni.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y1 implements kc0 {
    public final Context d;
    public Context e;
    public tb0 f;
    public final LayoutInflater g;
    public jc0 h;
    public mc0 k;
    public x1 l;
    public Drawable m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public u1 v;
    public u1 w;
    public w1 x;
    public v1 y;
    public final int i = R.layout.abc_action_menu_layout;
    public final int j = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray u = new SparseBooleanArray();
    public final g81 z = new g81(2, this);

    public y1(Context context) {
        this.d = context;
        this.g = LayoutInflater.from(context);
    }

    @Override // defpackage.kc0
    public final void a(tb0 tb0Var, boolean z) {
        d();
        u1 u1Var = this.w;
        if (u1Var != null && u1Var.b()) {
            u1Var.i.dismiss();
        }
        jc0 jc0Var = this.h;
        if (jc0Var != null) {
            jc0Var.a(tb0Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [lc0] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View b(xb0 xb0Var, View view, ViewGroup viewGroup) {
        View actionView = xb0Var.getActionView();
        if (actionView == null || xb0Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof lc0 ? (lc0) view : (lc0) this.g.inflate(this.j, viewGroup, false);
            actionMenuItemView.c(xb0Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.k);
            if (this.y == null) {
                this.y = new v1(this);
            }
            actionMenuItemView2.setPopupCallback(this.y);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(xb0Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof a2)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.kc0
    public final boolean c(xb0 xb0Var) {
        return false;
    }

    public final boolean d() {
        Object obj;
        w1 w1Var = this.x;
        if (w1Var != null && (obj = this.k) != null) {
            ((View) obj).removeCallbacks(w1Var);
            this.x = null;
            return true;
        }
        u1 u1Var = this.v;
        if (u1Var == null) {
            return false;
        }
        if (u1Var.b()) {
            u1Var.i.dismiss();
        }
        return true;
    }

    @Override // defpackage.kc0
    public final void e(jc0 jc0Var) {
        throw null;
    }

    @Override // defpackage.kc0
    public final boolean f(xb0 xb0Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kc0
    public final void g() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.k;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            tb0 tb0Var = this.f;
            if (tb0Var != null) {
                tb0Var.i();
                ArrayList arrayListL = this.f.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    xb0 xb0Var = (xb0) arrayListL.get(i2);
                    if ((xb0Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        xb0 itemData = childAt instanceof lc0 ? ((lc0) childAt).getItemData() : null;
                        View viewB = b(xb0Var, childAt, viewGroup);
                        if (xb0Var != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.k).addView(viewB, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.l) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.k).requestLayout();
        tb0 tb0Var2 = this.f;
        if (tb0Var2 != null) {
            tb0Var2.i();
            ArrayList arrayList2 = tb0Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                yb0 yb0Var = ((xb0) arrayList2.get(i3)).A;
            }
        }
        tb0 tb0Var3 = this.f;
        if (tb0Var3 != null) {
            tb0Var3.i();
            arrayList = tb0Var3.j;
        }
        if (this.o && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((xb0) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        x1 x1Var = this.l;
        if (z) {
            if (x1Var == null) {
                this.l = new x1(this, this.d);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.l.getParent();
            if (viewGroup3 != this.k) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.l);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.k;
                x1 x1Var2 = this.l;
                actionMenuView.getClass();
                a2 a2VarJ = ActionMenuView.j();
                a2VarJ.a = true;
                actionMenuView.addView(x1Var2, a2VarJ);
            }
        } else if (x1Var != null) {
            Object parent = x1Var.getParent();
            Object obj = this.k;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.l);
            }
        }
        ((ActionMenuView) this.k).setOverflowReserved(this.o);
    }

    public final boolean h() {
        u1 u1Var = this.v;
        return u1Var != null && u1Var.b();
    }

    @Override // defpackage.kc0
    public final void i(Context context, tb0 tb0Var) {
        this.e = context;
        LayoutInflater.from(context);
        this.f = tb0Var;
        Resources resources = context.getResources();
        if (!this.p) {
            this.o = true;
        }
        int i = 2;
        this.q = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.s = i;
        int measuredWidth = this.q;
        if (this.o) {
            if (this.l == null) {
                x1 x1Var = new x1(this, this.d);
                this.l = x1Var;
                if (this.n) {
                    x1Var.setImageDrawable(this.m);
                    this.m = null;
                    this.n = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.l.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.l.getMeasuredWidth();
        } else {
            this.l = null;
        }
        this.r = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kc0
    public final boolean j(yw0 yw0Var) {
        boolean z;
        if (yw0Var.hasVisibleItems()) {
            yw0 yw0Var2 = yw0Var;
            while (true) {
                tb0 tb0Var = yw0Var2.z;
                if (tb0Var == this.f) {
                    break;
                }
                yw0Var2 = (yw0) tb0Var;
            }
            xb0 xb0Var = yw0Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.k;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof lc0) && ((lc0) childAt).getItemData() == xb0Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                yw0Var.A.getClass();
                int size = yw0Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = yw0Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                u1 u1Var = new u1(this, this.e, yw0Var, view);
                this.w = u1Var;
                u1Var.g = z;
                cc0 cc0Var = u1Var.i;
                if (cc0Var != null) {
                    cc0Var.o(z);
                }
                u1 u1Var2 = this.w;
                if (!u1Var2.b()) {
                    if (u1Var2.e == null) {
                        s7.q("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    u1Var2.d(0, 0, false, false);
                }
                jc0 jc0Var = this.h;
                if (jc0Var != null) {
                    jc0Var.p(yw0Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kc0
    public final boolean k() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        y1 y1Var = this;
        tb0 tb0Var = y1Var.f;
        if (tb0Var != null) {
            arrayListL = tb0Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = y1Var.s;
        int i3 = y1Var.r;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) y1Var.k;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            xb0 xb0Var = (xb0) arrayListL.get(i4);
            int i7 = xb0Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (y1Var.t && xb0Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (y1Var.o && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = y1Var.u;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            xb0 xb0Var2 = (xb0) arrayListL.get(i9);
            int i11 = xb0Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = xb0Var2.b;
            if (z3) {
                View viewB = y1Var.b(xb0Var2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                xb0Var2.f(z);
            } else if ((i11 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i12);
                boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                if (z5) {
                    View viewB2 = y1Var.b(xb0Var2, null, viewGroup);
                    viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewB2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z5 &= i3 + i10 > 0;
                }
                if (z5 && i12 != 0) {
                    sparseBooleanArray.put(i12, true);
                } else if (z4) {
                    sparseBooleanArray.put(i12, false);
                    for (int i13 = 0; i13 < i9; i13++) {
                        xb0 xb0Var3 = (xb0) arrayListL.get(i13);
                        if (xb0Var3.b == i12) {
                            if ((xb0Var3.x & 32) == 32) {
                                i8++;
                            }
                            xb0Var3.f(false);
                        }
                    }
                }
                if (z5) {
                    i8--;
                }
                xb0Var2.f(z5);
            } else {
                xb0Var2.f(false);
                i9++;
                i = 2;
                y1Var = this;
                z = true;
            }
            i9++;
            i = 2;
            y1Var = this;
            z = true;
        }
        return z;
    }

    public final boolean l() {
        tb0 tb0Var;
        int i = 0;
        if (this.o && !h() && (tb0Var = this.f) != null && this.k != null && this.x == null) {
            tb0Var.i();
            if (!tb0Var.j.isEmpty()) {
                w1 w1Var = new w1(this, i, new u1(this, this.e, this.f, this.l));
                this.x = w1Var;
                ((View) this.k).post(w1Var);
                return true;
            }
        }
        return false;
    }
}
