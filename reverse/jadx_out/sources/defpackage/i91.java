package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class i91 extends n91 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public t30[] d;
    public t30 e;
    public q91 f;
    public t30 g;

    public i91(q91 q91Var, WindowInsets windowInsets) {
        super(q91Var);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private t30 r(int i2, boolean z) {
        t30 t30VarA = t30.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                t30VarA = t30.a(t30VarA, s(i3, z));
            }
        }
        return t30VarA;
    }

    private t30 t() {
        q91 q91Var = this.f;
        return q91Var != null ? q91Var.a.h() : t30.e;
    }

    private t30 u(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            s7.u("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!h) {
            v();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return t30.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void v() throws ClassNotFoundException, SecurityException {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        h = true;
    }

    @Override // defpackage.n91
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        t30 t30VarU = u(view);
        if (t30VarU == null) {
            t30VarU = t30.e;
        }
        w(t30VarU);
    }

    @Override // defpackage.n91
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((i91) obj).g);
        }
        return false;
    }

    @Override // defpackage.n91
    public t30 f(int i2) {
        return r(i2, false);
    }

    @Override // defpackage.n91
    public final t30 j() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = t30.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.n91
    public q91 l(int i2, int i3, int i4, int i5) {
        q91 q91VarG = q91.g(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        h91 g91Var = i6 >= 30 ? new g91(q91VarG) : i6 >= 29 ? new f91(q91VarG) : new e91(q91VarG);
        g91Var.g(q91.e(j(), i2, i3, i4, i5));
        g91Var.e(q91.e(h(), i2, i3, i4, i5));
        return g91Var.b();
    }

    @Override // defpackage.n91
    public boolean n() {
        return this.c.isRound();
    }

    @Override // defpackage.n91
    public void o(t30[] t30VarArr) {
        this.d = t30VarArr;
    }

    @Override // defpackage.n91
    public void p(q91 q91Var) {
        this.f = q91Var;
    }

    public t30 s(int i2, boolean z) {
        t30 t30VarH;
        int i3;
        if (i2 == 1) {
            return z ? t30.b(0, Math.max(t().b, j().b), 0, 0) : t30.b(0, j().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                t30 t30VarT = t();
                t30 t30VarH2 = h();
                return t30.b(Math.max(t30VarT.a, t30VarH2.a), 0, Math.max(t30VarT.c, t30VarH2.c), Math.max(t30VarT.d, t30VarH2.d));
            }
            t30 t30VarJ = j();
            q91 q91Var = this.f;
            t30VarH = q91Var != null ? q91Var.a.h() : null;
            int iMin = t30VarJ.d;
            if (t30VarH != null) {
                iMin = Math.min(iMin, t30VarH.d);
            }
            return t30.b(t30VarJ.a, 0, t30VarJ.c, iMin);
        }
        t30 t30Var = t30.e;
        if (i2 == 8) {
            t30[] t30VarArr = this.d;
            t30VarH = t30VarArr != null ? t30VarArr[a40.t(8)] : null;
            if (t30VarH != null) {
                return t30VarH;
            }
            t30 t30VarJ2 = j();
            t30 t30VarT2 = t();
            int i4 = t30VarJ2.d;
            if (i4 > t30VarT2.d) {
                return t30.b(0, 0, 0, i4);
            }
            t30 t30Var2 = this.g;
            if (t30Var2 != null && !t30Var2.equals(t30Var) && (i3 = this.g.d) > t30VarT2.d) {
                return t30.b(0, 0, 0, i3);
            }
        } else {
            if (i2 == 16) {
                return i();
            }
            if (i2 == 32) {
                return g();
            }
            if (i2 == 64) {
                return k();
            }
            if (i2 == 128) {
                q91 q91Var2 = this.f;
                zp zpVarE = q91Var2 != null ? q91Var2.a.e() : e();
                if (zpVarE != null) {
                    int i5 = Build.VERSION.SDK_INT;
                    return t30.b(i5 >= 28 ? yp.d(zpVarE.a) : 0, i5 >= 28 ? yp.f(zpVarE.a) : 0, i5 >= 28 ? yp.e(zpVarE.a) : 0, i5 >= 28 ? yp.c(zpVarE.a) : 0);
                }
            }
        }
        return t30Var;
    }

    public void w(t30 t30Var) {
        this.g = t30Var;
    }
}
