package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class j5 extends v4 implements rb0, LayoutInflater.Factory2 {
    public static final zu0 j0 = new zu0();
    public static final int[] k0 = {R.attr.windowBackground};
    public static final boolean l0 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean B;
    public ViewGroup C;
    public TextView D;
    public View E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public i5[] N;
    public i5 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public Configuration T;
    public final int U;
    public int V;
    public int W;
    public boolean X;
    public e5 Y;
    public e5 Z;
    public boolean a0;
    public int b0;
    public boolean d0;
    public Rect e0;
    public Rect f0;
    public d7 g0;
    public OnBackInvokedDispatcher h0;
    public OnBackInvokedCallback i0;
    public final Object m;
    public final Context n;
    public Window o;
    public d5 p;
    public v81 q;
    public fx0 r;
    public CharSequence s;
    public ActionBarOverlayLayout t;
    public x4 u;
    public x4 v;
    public c2 w;
    public ActionBarContextView x;
    public PopupWindow y;
    public w4 z;
    public l51 A = null;
    public final w4 c0 = new w4(this, 0);

    public j5(Context context, Window window, m4 m4Var, Object obj) {
        j4 j4Var;
        this.U = -100;
        this.n = context;
        this.m = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof j4)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    j4Var = (j4) context;
                    break;
                }
            }
            j4Var = null;
            if (j4Var != null) {
                this.U = ((j5) j4Var.k()).U;
            }
        }
        if (this.U == -100) {
            String name = this.m.getClass().getName();
            zu0 zu0Var = j0;
            Integer num = (Integer) zu0Var.getOrDefault(name, null);
            if (num != null) {
                this.U = num.intValue();
                zu0Var.remove(this.m.getClass().getName());
            }
        }
        if (window != null) {
            n(window);
        }
        m5.d();
    }

    public static s80 o(Context context) {
        s80 s80Var;
        s80 s80Var2;
        if (Build.VERSION.SDK_INT >= 33 || (s80Var = v4.f) == null) {
            return null;
        }
        t80 t80Var = s80Var.a;
        s80 s80VarB = a5.b(context.getApplicationContext().getResources().getConfiguration());
        if (t80Var.a.isEmpty()) {
            s80Var2 = s80.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < s80VarB.a.a.size() + t80Var.a.size()) {
                Locale locale = i < t80Var.a.size() ? t80Var.a.get(i) : s80VarB.a.a.get(i - t80Var.a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            s80Var2 = new s80(new t80(r80.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return s80Var2.a.a.isEmpty() ? s80VarB : s80Var2;
    }

    public static Configuration s(Context context, int i, s80 s80Var, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (s80Var != null) {
            a5.d(configuration2, s80Var);
        }
        return configuration2;
    }

    public final void A(int i) {
        this.b0 = (1 << i) | this.b0;
        if (this.a0) {
            return;
        }
        View decorView = this.o.getDecorView();
        WeakHashMap weakHashMap = w41.a;
        decorView.postOnAnimation(this.c0);
        this.a0 = true;
    }

    public final int B(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            s7.q("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.Z == null) {
                            this.Z = new e5(this, context);
                        }
                        return this.Z.f();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return x(context).f();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean C() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        an anVar;
        c01 c01Var;
        boolean z = this.P;
        this.P = false;
        i5 i5VarY = y(0);
        if (!i5VarY.m) {
            c2 c2Var = this.w;
            if (c2Var != null) {
                c2Var.a();
                return true;
            }
            z();
            v81 v81Var = this.q;
            if (v81Var == null || (anVar = v81Var.e) == null || (c01Var = ((h01) anVar).a.O) == null || c01Var.e == null) {
                return false;
            }
            c01 c01Var2 = ((h01) anVar).a.O;
            xb0 xb0Var = c01Var2 == null ? null : c01Var2.e;
            if (xb0Var != null) {
                xb0Var.collapseActionView();
            }
        } else if (!z) {
            r(i5VarY, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r2.i.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(defpackage.i5 r18, android.view.KeyEvent r19) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.D(i5, android.view.KeyEvent):void");
    }

    public final boolean E(i5 i5Var, int i, KeyEvent keyEvent) {
        tb0 tb0Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((i5Var.k || F(i5Var, keyEvent)) && (tb0Var = i5Var.h) != null) {
            return tb0Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean F(defpackage.i5 r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.F(i5, android.view.KeyEvent):boolean");
    }

    public final void G() {
        if (this.B) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.h0 != null && (y(0).m || this.w != null)) {
                z = true;
            }
            if (z && this.i0 == null) {
                this.i0 = c5.b(this.h0, this);
            } else {
                if (z || (onBackInvokedCallback = this.i0) == null) {
                    return;
                }
                c5.c(this.h0, onBackInvokedCallback);
                this.i0 = null;
            }
        }
    }

    @Override // defpackage.v4
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.n);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof j5) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.v4
    public final void c() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        String strT;
        this.Q = true;
        m(false, true);
        w();
        Object obj = this.m;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strT = z11.t(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strT = null;
            }
            if (strT != null) {
                v81 v81Var = this.q;
                if (v81Var == null) {
                    this.d0 = true;
                } else {
                    v81Var.d(true);
                }
            }
            synchronized (v4.k) {
                v4.f(this);
                v4.j.add(new WeakReference(this));
            }
        }
        this.T = new Configuration(this.n.getResources().getConfiguration());
        this.R = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // defpackage.v4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.m
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = defpackage.v4.k
            monitor-enter(r0)
            defpackage.v4.f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.a0
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.o
            android.view.View r0 = r0.getDecorView()
            w4 r1 = r3.c0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.S = r0
            int r0 = r3.U
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.m
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            zu0 r0 = defpackage.j5.j0
            java.lang.Object r1 = r3.m
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.U
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            zu0 r0 = defpackage.j5.j0
            java.lang.Object r1 = r3.m
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            e5 r0 = r3.Y
            if (r0 == 0) goto L63
            r0.c()
        L63:
            e5 r3 = r3.Z
            if (r3 == 0) goto L6a
            r3.c()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.d():void");
    }

    @Override // defpackage.rb0
    public final boolean e(tb0 tb0Var, MenuItem menuItem) {
        i5 i5Var;
        Window.Callback callback = this.o.getCallback();
        if (callback != null && !this.S) {
            tb0 tb0VarK = tb0Var.k();
            i5[] i5VarArr = this.N;
            int length = i5VarArr != null ? i5VarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    i5Var = i5VarArr[i];
                    if (i5Var != null && i5Var.h == tb0VarK) {
                        break;
                    }
                    i++;
                } else {
                    i5Var = null;
                    break;
                }
            }
            if (i5Var != null) {
                return callback.onMenuItemSelected(i5Var.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.v4
    public final boolean g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.L && i == 108) {
            return false;
        }
        if (this.H && i == 1) {
            this.H = false;
        }
        if (i == 1) {
            G();
            this.L = true;
            return true;
        }
        if (i == 2) {
            G();
            this.F = true;
            return true;
        }
        if (i == 5) {
            G();
            this.G = true;
            return true;
        }
        if (i == 10) {
            G();
            this.J = true;
            return true;
        }
        if (i == 108) {
            G();
            this.H = true;
            return true;
        }
        if (i != 109) {
            return this.o.requestFeature(i);
        }
        G();
        this.I = true;
        return true;
    }

    @Override // defpackage.v4
    public final void h(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.n).inflate(i, viewGroup);
        this.p.a(this.o.getCallback());
    }

    @Override // defpackage.v4
    public final void i(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.p.a(this.o.getCallback());
    }

    @Override // defpackage.v4
    public final void j(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.p.a(this.o.getCallback());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // defpackage.rb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(defpackage.tb0 r6) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.k(tb0):void");
    }

    @Override // defpackage.v4
    public final void l(CharSequence charSequence) {
        this.s = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.t;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        v81 v81Var = this.q;
        if (v81Var == null) {
            TextView textView = this.D;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        h01 h01Var = (h01) v81Var.e;
        if (h01Var.g) {
            return;
        }
        Toolbar toolbar = h01Var.a;
        h01Var.h = charSequence;
        if ((h01Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (h01Var.g) {
                w41.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m(boolean r14, boolean r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.pm.PackageManager.NameNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.m(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(android.view.Window r8) {
        /*
            r7 = this;
            java.lang.String r0 = "AppCompat has already installed itself into the Window"
            android.view.Window r1 = r7.o
            if (r1 != 0) goto L7e
            android.view.Window$Callback r1 = r8.getCallback()
            boolean r2 = r1 instanceof defpackage.d5
            if (r2 != 0) goto L7a
            d5 r0 = new d5
            r0.<init>(r7, r1)
            r7.p = r0
            r8.setCallback(r0)
            android.content.Context r0 = r7.n
            int[] r1 = defpackage.j5.k0
            r2 = 0
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r2, r1)
            r3 = 0
            boolean r4 = r1.hasValue(r3)
            if (r4 == 0) goto L3f
            int r3 = r1.getResourceId(r3, r3)
            if (r3 == 0) goto L3f
            m5 r4 = defpackage.m5.a()
            monitor-enter(r4)
            bq0 r5 = r4.a     // Catch: java.lang.Throwable -> L3c
            r6 = 1
            android.graphics.drawable.Drawable r0 = r5.d(r0, r3, r6)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            goto L40
        L3c:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r7
        L3f:
            r0 = r2
        L40:
            if (r0 == 0) goto L45
            r8.setBackgroundDrawable(r0)
        L45:
            r1.recycle()
            r7.o = r8
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r8 < r0) goto L79
            android.window.OnBackInvokedDispatcher r8 = r7.h0
            if (r8 != 0) goto L79
            java.lang.Object r0 = r7.m
            if (r8 == 0) goto L61
            android.window.OnBackInvokedCallback r1 = r7.i0
            if (r1 == 0) goto L61
            defpackage.c5.c(r8, r1)
            r7.i0 = r2
        L61:
            boolean r8 = r0 instanceof android.app.Activity
            if (r8 == 0) goto L74
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r8 = r0.getWindow()
            if (r8 == 0) goto L74
            android.window.OnBackInvokedDispatcher r8 = defpackage.c5.a(r0)
            r7.h0 = r8
            goto L76
        L74:
            r7.h0 = r2
        L76:
            r7.H()
        L79:
            return
        L7a:
            defpackage.s7.q(r0)
            return
        L7e:
            defpackage.s7.q(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.n(android.view.Window):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final void p(int i, i5 i5Var, tb0 tb0Var) {
        if (tb0Var == null) {
            if (i5Var == null && i >= 0) {
                i5[] i5VarArr = this.N;
                if (i < i5VarArr.length) {
                    i5Var = i5VarArr[i];
                }
            }
            if (i5Var != null) {
                tb0Var = i5Var.h;
            }
        }
        if ((i5Var == null || i5Var.m) && !this.S) {
            d5 d5Var = this.p;
            Window.Callback callback = this.o.getCallback();
            d5Var.getClass();
            try {
                d5Var.g = true;
                callback.onPanelClosed(i, tb0Var);
            } finally {
                d5Var.g = false;
            }
        }
    }

    public final void q(tb0 tb0Var) {
        y1 y1Var;
        if (this.M) {
            return;
        }
        this.M = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.t;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((h01) actionBarOverlayLayout.h).a.d;
        if (actionMenuView != null && (y1Var = actionMenuView.w) != null) {
            y1Var.d();
            u1 u1Var = y1Var.w;
            if (u1Var != null && u1Var.b()) {
                u1Var.i.dismiss();
            }
        }
        Window.Callback callback = this.o.getCallback();
        if (callback != null && !this.S) {
            callback.onPanelClosed(108, tb0Var);
        }
        this.M = false;
    }

    public final void r(i5 i5Var, boolean z) {
        h5 h5Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        y1 y1Var;
        if (z && i5Var.a == 0 && (actionBarOverlayLayout = this.t) != null) {
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((h01) actionBarOverlayLayout.h).a.d;
            if (actionMenuView != null && (y1Var = actionMenuView.w) != null && y1Var.h()) {
                q(i5Var.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.n.getSystemService("window");
        if (windowManager != null && i5Var.m && (h5Var = i5Var.e) != null) {
            windowManager.removeView(h5Var);
            if (z) {
                p(i5Var.a, i5Var, null);
            }
        }
        i5Var.k = false;
        i5Var.l = false;
        i5Var.m = false;
        i5Var.f = null;
        i5Var.n = true;
        if (this.O == i5Var) {
            this.O = null;
        }
        if (i5Var.a == 0) {
            H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(android.view.KeyEvent r7) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5.t(android.view.KeyEvent):boolean");
    }

    public final void u(int i) {
        i5 i5VarY = y(i);
        if (i5VarY.h != null) {
            Bundle bundle = new Bundle();
            i5VarY.h.t(bundle);
            if (bundle.size() > 0) {
                i5VarY.p = bundle;
            }
            i5VarY.h.w();
            i5VarY.h.clear();
        }
        i5VarY.o = true;
        i5VarY.n = true;
        if ((i == 108 || i == 0) && this.t != null) {
            i5 i5VarY2 = y(0);
            i5VarY2.k = false;
            F(i5VarY2, null);
        }
    }

    public final void v() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (this.B) {
            return;
        }
        Context context = this.n;
        int[] iArr = ln0.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            s7.q("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        int i = 0;
        int i2 = 1;
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.K = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.o.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.L) {
            viewGroup = this.J ? (ViewGroup) layoutInflaterFrom.inflate(go.kiberportal.gojni.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(go.kiberportal.gojni.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.K) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(go.kiberportal.gojni.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.I = false;
            this.H = false;
        } else if (this.H) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(go.kiberportal.gojni.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new nk(context, typedValue.resourceId) : context).inflate(go.kiberportal.gojni.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(go.kiberportal.gojni.R.id.decor_content_parent);
            this.t = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.o.getCallback());
            if (this.I) {
                this.t.j(109);
            }
            if (this.F) {
                this.t.j(2);
            }
            if (this.G) {
                this.t.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.H + ", windowActionBarOverlay: " + this.I + ", android:windowIsFloating: " + this.K + ", windowActionModeOverlay: " + this.J + ", windowNoTitle: " + this.L + " }");
        }
        x4 x4Var = new x4(this, i);
        WeakHashMap weakHashMap = w41.a;
        l41.u(viewGroup, x4Var);
        if (this.t == null) {
            this.D = (TextView) viewGroup.findViewById(go.kiberportal.gojni.R.id.title);
        }
        boolean z = t51.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(go.kiberportal.gojni.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.o.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.o.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new x4(this, i2));
        this.C = viewGroup;
        Object obj = this.m;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.s;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.t;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                v81 v81Var = this.q;
                if (v81Var != null) {
                    h01 h01Var = (h01) v81Var.e;
                    if (!h01Var.g) {
                        Toolbar toolbar = h01Var.a;
                        h01Var.h = title;
                        if ((h01Var.b & 8) != 0) {
                            toolbar.setTitle(title);
                            if (h01Var.g) {
                                w41.m(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.D;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.C.findViewById(R.id.content);
        View decorView = this.o.getDecorView();
        contentFrameLayout2.j.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.B = true;
        i5 i5VarY = y(0);
        if (this.S || i5VarY.h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.o == null) {
            Object obj = this.m;
            if (obj instanceof Activity) {
                n(((Activity) obj).getWindow());
            }
        }
        if (this.o != null) {
            return;
        }
        s7.q("We have not been given a Window");
    }

    public final g5 x(Context context) {
        if (this.Y == null) {
            if (pa1.e == null) {
                Context applicationContext = context.getApplicationContext();
                pa1.e = new pa1(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.Y = new e5(this, pa1.e);
        }
        return this.Y;
    }

    public final i5 y(int i) {
        i5[] i5VarArr = this.N;
        if (i5VarArr == null || i5VarArr.length <= i) {
            i5[] i5VarArr2 = new i5[i + 1];
            if (i5VarArr != null) {
                System.arraycopy(i5VarArr, 0, i5VarArr2, 0, i5VarArr.length);
            }
            this.N = i5VarArr2;
            i5VarArr = i5VarArr2;
        }
        i5 i5Var = i5VarArr[i];
        if (i5Var != null) {
            return i5Var;
        }
        i5 i5Var2 = new i5();
        i5Var2.a = i;
        i5Var2.n = false;
        i5VarArr[i] = i5Var2;
        return i5Var2;
    }

    public final void z() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        if (this.H && this.q == null) {
            Object obj = this.m;
            if (obj instanceof Activity) {
                this.q = new v81((Activity) obj, this.I);
            } else if (obj instanceof Dialog) {
                this.q = new v81((Dialog) obj);
            }
            v81 v81Var = this.q;
            if (v81Var != null) {
                v81Var.d(this.d0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
