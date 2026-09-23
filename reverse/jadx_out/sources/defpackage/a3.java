package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import go.kiberportal.gojni.R;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a3 extends mh implements DialogInterface, m4 {
    public j5 g;
    public final k5 h;
    public final z2 i;

    /* JADX WARN: Type inference failed for: r2v2, types: [k5] */
    public a3(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int iH = h(contextThemeWrapper, i);
        if (iH == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iH;
        }
        super(contextThemeWrapper, i2);
        this.h = new h50() { // from class: k5
            @Override // defpackage.h50
            public final boolean b(KeyEvent keyEvent) {
                return this.d.j(keyEvent);
            }
        };
        v4 v4VarD = d();
        if (iH == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iH = typedValue2.resourceId;
        }
        ((j5) v4VarD).V = iH;
        v4VarD.c();
        this.i = new z2(getContext(), this, getWindow());
    }

    public static int h(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.mh, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        j5 j5Var = (j5) d();
        j5Var.v();
        ((ViewGroup) j5Var.C.findViewById(android.R.id.content)).addView(view, layoutParams);
        j5Var.p.a(j5Var.o.getCallback());
    }

    public final v4 d() {
        if (this.g == null) {
            js0 js0Var = v4.d;
            this.g = new j5(getContext(), getWindow(), this, this);
        }
        return this.g;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return sn0.j(this.h, getWindow().getDecorView(), this, keyEvent);
    }

    public final void f() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        j5 j5Var = (j5) d();
        j5Var.v();
        return j5Var.o.findViewById(i);
    }

    public final void g(Bundle bundle) {
        d().a();
        super.onCreate(bundle);
        d().c();
    }

    public final void i(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().l(charSequence);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        j5 j5Var = (j5) d();
        if (j5Var.q != null) {
            j5Var.z();
            j5Var.q.getClass();
            j5Var.A(0);
        }
    }

    public final boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.mh, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        g(bundle);
        z2 z2Var = this.i;
        z2Var.b.setContentView(z2Var.z);
        Context context = z2Var.a;
        Window window = z2Var.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = z2Var.g;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !z2.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (z2Var.h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (z2Var.f != null) {
                ((LinearLayout.LayoutParams) ((k60) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = z2.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = z2.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = z2.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        z2Var.r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        z2Var.r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        z2Var.v = textView;
        if (textView != null) {
            String str = z2Var.e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                z2Var.r.removeView(z2Var.v);
                if (z2Var.f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) z2Var.r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(z2Var.r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(z2Var.f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        z2Var.i = button;
        l1 l1Var = z2Var.F;
        button.setOnClickListener(l1Var);
        boolean zIsEmpty = TextUtils.isEmpty(z2Var.j);
        Button button2 = z2Var.i;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText(z2Var.j);
            z2Var.i.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        z2Var.l = button3;
        button3.setOnClickListener(l1Var);
        boolean zIsEmpty2 = TextUtils.isEmpty(z2Var.m);
        Button button4 = z2Var.l;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(z2Var.m);
            z2Var.l.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        z2Var.o = button5;
        button5.setOnClickListener(l1Var);
        boolean zIsEmpty3 = TextUtils.isEmpty(z2Var.p);
        Button button6 = z2Var.o;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(z2Var.p);
            z2Var.o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = z2Var.i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = z2Var.l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = z2Var.o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (z2Var.w != null) {
            viewGroupB.addView(z2Var.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            z2Var.t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(z2Var.d) || !z2Var.D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                z2Var.t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                z2Var.u = textView2;
                textView2.setText(z2Var.d);
                Drawable drawable = z2Var.s;
                if (drawable != null) {
                    z2Var.t.setImageDrawable(drawable);
                } else {
                    z2Var.u.setPadding(z2Var.t.getPaddingLeft(), z2Var.t.getPaddingTop(), z2Var.t.getPaddingRight(), z2Var.t.getPaddingBottom());
                    z2Var.t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupB3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = z2Var.r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (z2Var.e == null && z2Var.f == null) ? null : viewGroupB.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = z2Var.f;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.d, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.e);
        }
        if (!z2) {
            View view2 = z2Var.f;
            if (view2 == null) {
                view2 = z2Var.r;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = w41.a;
                m41.d(view2, i2 | i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = z2Var.f;
        if (alertController$RecycleListView2 == null || (listAdapter = z2Var.x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = z2Var.y;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.i.r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.i.r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.mh, android.app.Dialog
    public final void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onStop();
        j5 j5Var = (j5) d();
        j5Var.z();
        v81 v81Var = j5Var.q;
        if (v81Var != null) {
            v81Var.t = false;
            m51 m51Var = v81Var.s;
            if (m51Var != null) {
                m51Var.a();
            }
        }
    }

    @Override // defpackage.mh, android.app.Dialog
    public final void setContentView(int i) {
        f();
        d().h(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        d().l(getContext().getString(i));
    }

    @Override // defpackage.mh, android.app.Dialog
    public final void setContentView(View view) {
        f();
        d().i(view);
    }

    @Override // defpackage.mh, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        d().j(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        i(charSequence);
        z2 z2Var = this.i;
        z2Var.d = charSequence;
        TextView textView = z2Var.u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
