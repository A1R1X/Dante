package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v81 implements o1 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public an e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public u81 i;
    public u81 j;
    public bl0 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public m51 s;
    public boolean t;
    public boolean u;
    public final t81 v;
    public final t81 w;
    public final mf0 x;

    public v81(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new t81(this, 0);
        this.w = new t81(this, 1);
        this.x = new mf0(this);
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z2) {
        l51 l51VarI;
        l51 l51VarI2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                f(false);
            }
        } else if (z3) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            f(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        an anVar = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((h01) anVar).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((h01) anVar).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            h01 h01Var = (h01) anVar;
            l51VarI = w41.a(h01Var.a);
            l51VarI.a(0.0f);
            l51VarI.c(100L);
            l51VarI.d(new g01(h01Var, 4));
            l51VarI2 = this.f.i(0, 200L);
        } else {
            h01 h01Var2 = (h01) anVar;
            l51 l51VarA = w41.a(h01Var2.a);
            l51VarA.a(1.0f);
            l51VarA.c(200L);
            l51VarA.d(new g01(h01Var2, 0));
            l51VarI = this.f.i(8, 100L);
            l51VarI2 = l51VarA;
        }
        m51 m51Var = new m51();
        ArrayList arrayList = m51Var.a;
        arrayList.add(l51VarI);
        View view = (View) l51VarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) l51VarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(l51VarI2);
        m51Var.b();
    }

    public final Context b() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(go.kiberportal.gojni.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    public final void c(View view) {
        an wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(go.kiberportal.gojni.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(go.kiberportal.gojni.R.id.action_bar);
        if (callbackFindViewById instanceof an) {
            wrapper = (an) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(go.kiberportal.gojni.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(go.kiberportal.gojni.R.id.action_bar_container);
        this.d = actionBarContainer;
        an anVar = this.e;
        if (anVar == null || this.f == null || actionBarContainer == null) {
            s7.q(v81.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((h01) anVar).a.getContext();
        this.a = context;
        if ((((h01) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        e(context.getResources().getBoolean(go.kiberportal.gojni.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, ln0.a, go.kiberportal.gojni.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.j) {
                s7.q("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = w41.a;
            l41.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        h01 h01Var = (h01) this.e;
        int i2 = h01Var.b;
        this.h = true;
        h01Var.a((i & 4) | (i2 & (-5)));
    }

    public final void e(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((h01) this.e).getClass();
        } else {
            ((h01) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((h01) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void f(boolean z2) {
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        mf0 mf0Var = this.x;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.r = false;
                m51 m51Var = this.s;
                if (m51Var != null) {
                    m51Var.a();
                }
                int i = this.n;
                t81 t81Var = this.v;
                if (i != 0 || (!this.t && !z2)) {
                    t81Var.a();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                m51 m51Var2 = new m51();
                float f = -this.d.getHeight();
                if (z2) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                l51 l51VarA = w41.a(this.d);
                l51VarA.e(f);
                View view2 = (View) l51VarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(mf0Var != null ? new is(mf0Var, view2) : null);
                }
                boolean z5 = m51Var2.e;
                ArrayList arrayList = m51Var2.a;
                if (!z5) {
                    arrayList.add(l51VarA);
                }
                if (this.o && view != null) {
                    l51 l51VarA2 = w41.a(view);
                    l51VarA2.e(f);
                    if (!m51Var2.e) {
                        arrayList.add(l51VarA2);
                    }
                }
                boolean z6 = m51Var2.e;
                if (!z6) {
                    m51Var2.c = y;
                }
                if (!z6) {
                    m51Var2.b = 250L;
                }
                if (!z6) {
                    m51Var2.d = t81Var;
                }
                this.s = m51Var2;
                m51Var2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        m51 m51Var3 = this.s;
        if (m51Var3 != null) {
            m51Var3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        t81 t81Var2 = this.w;
        if (i2 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r12[1];
            }
            this.d.setTranslationY(f2);
            m51 m51Var4 = new m51();
            l51 l51VarA3 = w41.a(this.d);
            l51VarA3.e(0.0f);
            View view3 = (View) l51VarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(mf0Var != null ? new is(mf0Var, view3) : null);
            }
            boolean z7 = m51Var4.e;
            ArrayList arrayList2 = m51Var4.a;
            if (!z7) {
                arrayList2.add(l51VarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                l51 l51VarA4 = w41.a(view);
                l51VarA4.e(0.0f);
                if (!m51Var4.e) {
                    arrayList2.add(l51VarA4);
                }
            }
            boolean z8 = m51Var4.e;
            if (!z8) {
                m51Var4.c = z;
            }
            if (!z8) {
                m51Var4.b = 250L;
            }
            if (!z8) {
                m51Var4.d = t81Var2;
            }
            this.s = m51Var4;
            m51Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            t81Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = w41.a;
            j41.c(actionBarOverlayLayout);
        }
    }

    public v81(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new t81(this, 0);
        this.w = new t81(this, 1);
        this.x = new mf0(this);
        c(dialog.getWindow().getDecorView());
    }
}
