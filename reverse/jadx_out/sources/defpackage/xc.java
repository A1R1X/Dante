package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import go.kiberportal.gojni.R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xc extends cc0 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public ViewTreeObserver A;
    public PopupWindow.OnDismissListener B;
    public boolean C;
    public final Context e;
    public final int f;
    public final int g;
    public final boolean h;
    public final Handler i;
    public View q;
    public View r;
    public int s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public boolean y;
    public jc0 z;
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final b6 l = new b6(2, this);
    public final uc m = new uc(0, this);
    public final g81 n = new g81(8, this);
    public int o = 0;
    public int p = 0;
    public boolean x = false;

    public xc(Context context, View view, int i, boolean z) {
        this.e = context;
        this.q = view;
        this.g = i;
        this.h = z;
        this.s = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.i = new Handler();
    }

    @Override // defpackage.kc0
    public final void a(tb0 tb0Var, boolean z) {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (tb0Var == ((wc) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((wc) arrayList.get(i2)).b.c(false);
        }
        wc wcVar = (wc) arrayList.remove(i);
        tb0 tb0Var2 = wcVar.b;
        ic0 ic0Var = wcVar.a;
        u5 u5Var = ic0Var.C;
        tb0Var2.r(this);
        if (this.C) {
            fc0.b(u5Var, null);
            u5Var.setAnimationStyle(0);
        }
        ic0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.s = ((wc) arrayList.get(size2 - 1)).c;
        } else {
            this.s = this.q.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((wc) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        jc0 jc0Var = this.z;
        if (jc0Var != null) {
            jc0Var.a(tb0Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.A;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.A.removeGlobalOnLayoutListener(this.l);
            }
            this.A = null;
        }
        this.r.removeOnAttachStateChangeListener(this.m);
        this.B.onDismiss();
    }

    @Override // defpackage.wu0
    public final boolean b() {
        ArrayList arrayList = this.k;
        return arrayList.size() > 0 && ((wc) arrayList.get(0)).a.C.isShowing();
    }

    @Override // defpackage.wu0
    public final void d() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((tb0) obj);
        }
        arrayList.clear();
        View view = this.q;
        this.r = view;
        if (view != null) {
            boolean z = this.A == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.A = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.l);
            }
            this.r.addOnAttachStateChangeListener(this.m);
        }
    }

    @Override // defpackage.wu0
    public final void dismiss() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        if (size > 0) {
            wc[] wcVarArr = (wc[]) arrayList.toArray(new wc[size]);
            for (int i = size - 1; i >= 0; i--) {
                wc wcVar = wcVarArr[i];
                if (wcVar.a.C.isShowing()) {
                    wcVar.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.kc0
    public final void e(jc0 jc0Var) {
        this.z = jc0Var;
    }

    @Override // defpackage.kc0
    public final void g() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((wc) obj).a.f.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((qb0) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.wu0
    public final es h() {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((wc) arrayList.get(arrayList.size() - 1)).a.f;
    }

    @Override // defpackage.kc0
    public final boolean j(yw0 yw0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wc wcVar = (wc) obj;
            if (yw0Var == wcVar.b) {
                wcVar.a.f.requestFocus();
                return true;
            }
        }
        if (!yw0Var.hasVisibleItems()) {
            return false;
        }
        l(yw0Var);
        jc0 jc0Var = this.z;
        if (jc0Var != null) {
            jc0Var.p(yw0Var);
        }
        return true;
    }

    @Override // defpackage.kc0
    public final boolean k() {
        return false;
    }

    @Override // defpackage.cc0
    public final void l(tb0 tb0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        tb0Var.b(this, this.e);
        if (b()) {
            u(tb0Var);
        } else {
            this.j.add(tb0Var);
        }
    }

    @Override // defpackage.cc0
    public final void n(View view) {
        if (this.q != view) {
            this.q = view;
            this.p = Gravity.getAbsoluteGravity(this.o, view.getLayoutDirection());
        }
    }

    @Override // defpackage.cc0
    public final void o(boolean z) {
        this.x = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        wc wcVar;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                wcVar = null;
                break;
            }
            wcVar = (wc) arrayList.get(i);
            if (!wcVar.a.C.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (wcVar != null) {
            wcVar.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.cc0
    public final void p(int i) {
        if (this.o != i) {
            this.o = i;
            this.p = Gravity.getAbsoluteGravity(i, this.q.getLayoutDirection());
        }
    }

    @Override // defpackage.cc0
    public final void q(int i) {
        this.t = true;
        this.v = i;
    }

    @Override // defpackage.cc0
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.B = onDismissListener;
    }

    @Override // defpackage.cc0
    public final void s(boolean z) {
        this.y = z;
    }

    @Override // defpackage.cc0
    public final void t(int i) {
        this.u = true;
        this.w = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cd  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(defpackage.tb0 r20) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc.u(tb0):void");
    }
}
