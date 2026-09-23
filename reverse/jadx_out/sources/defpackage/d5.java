package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import go.kiberportal.gojni.R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d5 implements Window.Callback {
    public final Window.Callback d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ j5 h;

    public d5(j5 j5Var, Window.Callback callback) {
        this.h = j5Var;
        if (callback != null) {
            this.d = callback;
        } else {
            s7.h("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.e = true;
            callback.onContentChanged();
        } finally {
            this.e = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.d.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.d.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        q81.a(this.d, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.d.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f;
        Window.Callback callback = this.d;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.h.t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e A[RETURN] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyShortcutEvent(android.view.KeyEvent r6) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r5 = this;
            android.view.Window$Callback r0 = r5.d
            boolean r0 = r0.dispatchKeyShortcutEvent(r6)
            r1 = 1
            if (r0 != 0) goto L6f
            int r0 = r6.getKeyCode()
            j5 r5 = r5.h
            r5.z()
            v81 r2 = r5.q
            r3 = 0
            if (r2 == 0) goto L3d
            u81 r2 = r2.i
            if (r2 != 0) goto L1d
        L1b:
            r0 = r3
            goto L39
        L1d:
            tb0 r2 = r2.g
            if (r2 == 0) goto L1b
            int r4 = r6.getDeviceId()
            android.view.KeyCharacterMap r4 = android.view.KeyCharacterMap.load(r4)
            int r4 = r4.getKeyboardType()
            if (r4 == r1) goto L31
            r4 = r1
            goto L32
        L31:
            r4 = r3
        L32:
            r2.setQwertyMode(r4)
            boolean r0 = r2.performShortcut(r0, r6, r3)
        L39:
            if (r0 == 0) goto L3d
        L3b:
            r5 = r1
            goto L6b
        L3d:
            i5 r0 = r5.O
            if (r0 == 0) goto L52
            int r2 = r6.getKeyCode()
            boolean r0 = r5.E(r0, r2, r6)
            if (r0 == 0) goto L52
            i5 r5 = r5.O
            if (r5 == 0) goto L3b
            r5.l = r1
            goto L3b
        L52:
            i5 r0 = r5.O
            if (r0 != 0) goto L6a
            i5 r0 = r5.y(r3)
            r5.F(r0, r6)
            int r2 = r6.getKeyCode()
            boolean r5 = r5.E(r0, r2, r6)
            r0.k = r3
            if (r5 == 0) goto L6a
            goto L3b
        L6a:
            r5 = r3
        L6b:
            if (r5 == 0) goto L6e
            goto L6f
        L6e:
            return r3
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.d.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.d.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.d.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.d.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.d.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.d.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.e) {
            this.d.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof tb0)) {
            return this.d.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.d.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.d.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.d.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        b(i, menu);
        if (i == 108) {
            j5 j5Var = this.h;
            j5Var.z();
            v81 v81Var = j5Var.q;
            if (v81Var != null) {
                ArrayList arrayList = v81Var.m;
                if (true != v81Var.l) {
                    v81Var.l = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        s7.m();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.g) {
            this.d.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        j5 j5Var = this.h;
        if (i != 108) {
            if (i == 0) {
                i5 i5VarY = j5Var.y(i);
                if (i5VarY.m) {
                    j5Var.r(i5VarY, false);
                    return;
                }
                return;
            }
            return;
        }
        j5Var.z();
        v81 v81Var = j5Var.q;
        if (v81Var != null) {
            ArrayList arrayList = v81Var.m;
            if (v81Var.l) {
                v81Var.l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                s7.m();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        r81.a(this.d, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        tb0 tb0Var = menu instanceof tb0 ? (tb0) menu : null;
        if (i == 0 && tb0Var == null) {
            return false;
        }
        if (tb0Var != null) {
            tb0Var.x = true;
        }
        boolean zOnPreparePanel = this.d.onPreparePanel(i, view, menu);
        if (tb0Var != null) {
            tb0Var.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        tb0 tb0Var = this.h.y(0).h;
        if (tb0Var != null) {
            d(list, tb0Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return p81.a(this.d, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.d.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.d.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        j5 j5Var = this.h;
        Context context = j5Var.n;
        if (i != 0) {
            return p81.b(this.d, callback, i);
        }
        vx0 vx0Var = new vx0(context, callback);
        c2 c2Var = j5Var.w;
        if (c2Var != null) {
            c2Var.a();
        }
        bl0 bl0Var = new bl0();
        bl0Var.e = j5Var;
        bl0Var.d = vx0Var;
        j5Var.z();
        v81 v81Var = j5Var.q;
        int i2 = 1;
        if (v81Var != null) {
            u81 u81Var = v81Var.i;
            if (u81Var != null) {
                u81Var.a();
            }
            v81Var.c.setHideOnContentScrollEnabled(false);
            v81Var.f.e();
            u81 u81Var2 = new u81(v81Var, v81Var.f.getContext(), bl0Var);
            tb0 tb0Var = u81Var2.g;
            tb0Var.w();
            try {
                if (((vx0) u81Var2.h.d).q(u81Var2, tb0Var)) {
                    v81Var.i = u81Var2;
                    u81Var2.h();
                    v81Var.f.c(u81Var2);
                    v81Var.a(true);
                } else {
                    u81Var2 = null;
                }
                j5Var.w = u81Var2;
            } finally {
                tb0Var.v();
            }
        }
        if (j5Var.w == null) {
            l51 l51Var = j5Var.A;
            if (l51Var != null) {
                l51Var.b();
            }
            c2 c2Var2 = j5Var.w;
            if (c2Var2 != null) {
                c2Var2.a();
            }
            if (j5Var.x == null) {
                if (j5Var.K) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        nk nkVar = new nk(context, 0);
                        nkVar.getTheme().setTo(themeNewTheme);
                        context = nkVar;
                    }
                    j5Var.x = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    j5Var.y = popupWindow;
                    ih0.d(popupWindow, 2);
                    j5Var.y.setContentView(j5Var.x);
                    j5Var.y.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    j5Var.x.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    j5Var.y.setHeight(-2);
                    j5Var.z = new w4(j5Var, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) j5Var.C.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        j5Var.z();
                        v81 v81Var2 = j5Var.q;
                        Context contextB = v81Var2 != null ? v81Var2.b() : null;
                        if (contextB != null) {
                            context = contextB;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        j5Var.x = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (j5Var.x != null) {
                l51 l51Var2 = j5Var.A;
                if (l51Var2 != null) {
                    l51Var2.b();
                }
                j5Var.x.e();
                Context context2 = j5Var.x.getContext();
                ActionBarContextView actionBarContextView = j5Var.x;
                bw0 bw0Var = new bw0();
                bw0Var.f = context2;
                bw0Var.g = actionBarContextView;
                bw0Var.h = bl0Var;
                tb0 tb0Var2 = new tb0(actionBarContextView.getContext());
                tb0Var2.l = 1;
                bw0Var.k = tb0Var2;
                tb0Var2.e = bw0Var;
                if (((vx0) bl0Var.d).q(bw0Var, tb0Var2)) {
                    bw0Var.h();
                    j5Var.x.c(bw0Var);
                    j5Var.w = bw0Var;
                    boolean z = j5Var.B && (viewGroup = j5Var.C) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = j5Var.x;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        l51 l51VarA = w41.a(j5Var.x);
                        l51VarA.a(1.0f);
                        j5Var.A = l51VarA;
                        l51VarA.d(new y4(i2, j5Var));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        j5Var.x.setVisibility(0);
                        if (j5Var.x.getParent() instanceof View) {
                            View view = (View) j5Var.x.getParent();
                            WeakHashMap weakHashMap = w41.a;
                            j41.c(view);
                        }
                    }
                    if (j5Var.y != null) {
                        j5Var.o.getDecorView().post(j5Var.z);
                    }
                } else {
                    j5Var.w = null;
                }
            }
            j5Var.H();
            j5Var.w = j5Var.w;
        }
        j5Var.H();
        c2 c2Var3 = j5Var.w;
        if (c2Var3 != null) {
            return vx0Var.h(c2Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.d.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
