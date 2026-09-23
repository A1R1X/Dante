package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import defpackage.ey;
import defpackage.fy;
import defpackage.gg0;
import defpackage.h9;
import defpackage.hx;
import defpackage.in0;
import defpackage.j4;
import defpackage.j41;
import defpackage.jx;
import defpackage.q91;
import defpackage.rx;
import defpackage.s7;
import defpackage.w41;
import defpackage.wx;
import go.kiberportal.gojni.R;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {
    public final ArrayList d;
    public final ArrayList e;
    public View.OnApplyWindowInsetsListener f;
    public boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, wx wxVar) {
        View view;
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in0.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        hx hxVarA = wxVar.A(id);
        if (classAttribute != null && hxVarA == null) {
            if (id == -1) {
                s7.q(gg0.s("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            rx rxVarC = wxVar.C();
            context.getClassLoader();
            hx hxVarA2 = rxVarC.a(classAttribute);
            hxVarA2.getClass();
            hxVarA2.F = true;
            jx jxVar = hxVarA2.v;
            if ((jxVar == null ? null : jxVar.u) != null) {
                hxVarA2.F = true;
            }
            h9 h9Var = new h9(wxVar);
            h9Var.o = true;
            hxVarA2.G = this;
            int id2 = getId();
            String str = hxVarA2.N;
            if (str != null) {
                ey.c(hxVarA2, str);
            }
            Class<?> cls = hxVarA2.getClass();
            int modifiers = cls.getModifiers();
            if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
                throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
            }
            if (string != null) {
                String str2 = hxVarA2.A;
                if (str2 != null && !string.equals(str2)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(hxVarA2);
                    String str3 = hxVarA2.A;
                    sb.append(": was ");
                    sb.append(str3);
                    sb.append(" now ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                hxVarA2.A = string;
            }
            if (id2 != 0) {
                if (id2 == -1) {
                    throw new IllegalArgumentException("Can't add fragment " + hxVarA2 + " with tag " + string + " to container view with no id");
                }
                int i2 = hxVarA2.y;
                if (i2 != 0 && i2 != id2) {
                    StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                    sb2.append(hxVarA2);
                    int i3 = hxVarA2.y;
                    sb2.append(": was ");
                    sb2.append(i3);
                    sb2.append(" now ");
                    sb2.append(id2);
                    throw new IllegalStateException(sb2.toString());
                }
                hxVarA2.y = id2;
                hxVarA2.z = id2;
            }
            h9Var.b(new fy(1, hxVarA2));
            wx wxVar2 = h9Var.p;
            hxVarA2.u = wxVar2;
            if (h9Var.g) {
                s7.q("This transaction is already being added to the back stack");
                throw null;
            }
            if (wxVar2.t != null && !wxVar2.G) {
                wxVar2.x(true);
                h9Var.a(wxVar2.I, wxVar2.J);
                wxVar2.b = true;
                try {
                    wxVar2.Q(wxVar2.I, wxVar2.J);
                    wxVar2.d();
                    wxVar2.b0();
                    wxVar2.u();
                    ((HashMap) wxVar2.c.f).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    wxVar2.d();
                    throw th;
                }
            }
        }
        ArrayList arrayListI = wxVar.c.i();
        int size = arrayListI.size();
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            a aVar = (a) obj;
            hx hxVar = aVar.c;
            if (hxVar.z == getId() && (view = hxVar.H) != null && view.getParent() == null) {
                hxVar.G = this;
                aVar.b();
            }
        }
    }

    public final void a(View view) {
        if (this.e.contains(view)) {
            this.d.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof hx ? (hx) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            s7.o(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        q91 q91VarG;
        windowInsets.getClass();
        q91 q91VarG2 = q91.g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            q91VarG = q91.g(null, windowInsetsOnApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = w41.a;
            WindowInsets windowInsetsF = q91VarG2.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsB = j41.b(this, windowInsetsF);
                if (!windowInsetsB.equals(windowInsetsF)) {
                    q91VarG2 = q91.g(this, windowInsetsB);
                }
            }
            q91VarG = q91VarG2;
        }
        if (!q91VarG.a.m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                WeakHashMap weakHashMap2 = w41.a;
                WindowInsets windowInsetsF2 = q91VarG.f();
                if (windowInsetsF2 != null) {
                    WindowInsets windowInsetsA = j41.a(childAt, windowInsetsF2);
                    if (!windowInsetsA.equals(windowInsetsF2)) {
                        q91.g(childAt, windowInsetsA);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.g) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.g) {
            ArrayList arrayList = this.d;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.e.remove(view);
        if (this.d.remove(view)) {
            this.g = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends hx> F getFragment() {
        hx hxVar;
        j4 j4Var;
        wx wxVarG;
        View view = this;
        while (true) {
            if (view == null) {
                hxVar = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            hxVar = tag instanceof hx ? (hx) tag : null;
            if (hxVar != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (hxVar == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    j4Var = null;
                    break;
                }
                if (context instanceof j4) {
                    j4Var = (j4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (j4Var == null) {
                s7.f(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            wxVarG = ((jx) j4Var.v.e).x;
        } else {
            if (hxVar.v == null || !hxVar.n) {
                throw new IllegalStateException("The Fragment " + hxVar + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            wxVarG = hxVar.g();
        }
        return (F) wxVarG.A(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.g = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.f = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.e.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        context.getClass();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in0.b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }
}
