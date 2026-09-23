package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import go.kiberportal.gojni.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x4 implements ve0, dk, jc0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ j5 e;

    public /* synthetic */ x4(j5 j5Var, int i) {
        this.d = i;
        this.e = j5Var;
    }

    @Override // defpackage.jc0
    public void a(tb0 tb0Var, boolean z) {
        i5 i5Var;
        int i = this.d;
        j5 j5Var = this.e;
        switch (i) {
            case 2:
                j5Var.q(tb0Var);
                break;
            default:
                tb0 tb0VarK = tb0Var.k();
                int i2 = 0;
                boolean z2 = tb0VarK != tb0Var;
                if (z2) {
                    tb0Var = tb0VarK;
                }
                i5[] i5VarArr = j5Var.N;
                int length = i5VarArr != null ? i5VarArr.length : 0;
                while (true) {
                    if (i2 >= length) {
                        i5Var = null;
                    } else {
                        i5Var = i5VarArr[i2];
                        if (i5Var == null || i5Var.h != tb0Var) {
                            i2++;
                        }
                    }
                }
                if (i5Var != null) {
                    if (!z2) {
                        j5Var.r(i5Var, z);
                        break;
                    } else {
                        j5Var.p(i5Var.a, i5Var, tb0VarK);
                        j5Var.r(i5Var, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.ve0
    public q91 g(View view, q91 q91Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        int i2;
        boolean z;
        q91 q91VarB;
        boolean z2;
        int iD = q91Var.d();
        j5 j5Var = this.e;
        Context context = j5Var.n;
        int iD2 = q91Var.d();
        ActionBarContextView actionBarContextView = j5Var.x;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i = 0;
            i2 = 8;
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) j5Var.x.getLayoutParams();
            if (j5Var.x.isShown()) {
                if (j5Var.e0 == null) {
                    j5Var.e0 = new Rect();
                    j5Var.f0 = new Rect();
                }
                Rect rect = j5Var.e0;
                Rect rect2 = j5Var.f0;
                rect.set(q91Var.b(), q91Var.d(), q91Var.c(), q91Var.a());
                ViewGroup viewGroup = j5Var.C;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z3 = t51.a;
                    q51.a(viewGroup, rect, rect2);
                } else {
                    if (!t51.a) {
                        t51.a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            t51.b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                t51.b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = t51.b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                        }
                    }
                }
                int i3 = rect.top;
                int i4 = rect.left;
                int i5 = rect.right;
                ViewGroup viewGroup2 = j5Var.C;
                WeakHashMap weakHashMap = w41.a;
                q91 q91VarA = m41.a(viewGroup2);
                int iB = q91VarA == null ? 0 : q91VarA.b();
                int iC = q91VarA == null ? 0 : q91VarA.c();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || j5Var.E != null) {
                    i2 = 8;
                    View view2 = j5Var.E;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            j5Var.E.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    j5Var.E = view3;
                    i2 = 8;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    j5Var.C.addView(j5Var.E, -1, layoutParams);
                }
                View view4 = j5Var.E;
                z = view4 != null;
                if (z && view4.getVisibility() != 0) {
                    View view5 = j5Var.E;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? kk.a(context, R.color.abc_decor_view_status_guard_light) : kk.a(context, R.color.abc_decor_view_status_guard));
                }
                if (!j5Var.J && z) {
                    iD2 = 0;
                }
                i = 0;
                z = z;
                z = z2;
            } else {
                i2 = 8;
                i = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z = false;
                } else {
                    z = false;
                    z = false;
                }
            }
            if (z) {
                j5Var.x.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = j5Var.E;
        if (view6 != null) {
            if (z) {
                i2 = i;
            }
            view6.setVisibility(i2);
        }
        if (iD != iD2) {
            int iB2 = q91Var.b();
            int iC2 = q91Var.c();
            int iA = q91Var.a();
            int i8 = Build.VERSION.SDK_INT;
            h91 g91Var = i8 >= 30 ? new g91(q91Var) : i8 >= 29 ? new f91(q91Var) : new e91(q91Var);
            g91Var.g(t30.b(iB2, iD2, iC2, iA));
            q91VarB = g91Var.b();
        } else {
            q91VarB = q91Var;
        }
        WeakHashMap weakHashMap2 = w41.a;
        WindowInsets windowInsetsF = q91VarB.f();
        if (windowInsetsF == null) {
            return q91VarB;
        }
        WindowInsets windowInsetsB = j41.b(view, windowInsetsF);
        return !windowInsetsB.equals(windowInsetsF) ? q91.g(view, windowInsetsB) : q91VarB;
    }

    @Override // defpackage.jc0
    public boolean p(tb0 tb0Var) {
        Window.Callback callback;
        int i = this.d;
        j5 j5Var = this.e;
        switch (i) {
            case 2:
                Window.Callback callback2 = j5Var.o.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, tb0Var);
                    break;
                }
                break;
            default:
                if (tb0Var == tb0Var.k() && j5Var.H && (callback = j5Var.o.getCallback()) != null && !j5Var.S) {
                    callback.onMenuOpened(108, tb0Var);
                    break;
                }
                break;
        }
        return true;
    }
}
