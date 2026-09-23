package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fp0 extends m0 {
    public final gp0 d;
    public final WeakHashMap e = new WeakHashMap();

    public fp0(gp0 gp0Var) {
        this.d = gp0Var;
    }

    @Override // defpackage.m0
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        m0 m0Var = (m0) this.e.get(view);
        return m0Var != null ? m0Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.m0
    public final g81 b(View view) {
        m0 m0Var = (m0) this.e.get(view);
        return m0Var != null ? m0Var.b(view) : super.b(view);
    }

    @Override // defpackage.m0
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        m0 m0Var = (m0) this.e.get(view);
        if (m0Var != null) {
            m0Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.m0
    public final void d(View view, z0 z0Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = z0Var.a;
        gp0 gp0Var = this.d;
        RecyclerView recyclerView = gp0Var.d;
        RecyclerView recyclerView2 = gp0Var.d;
        boolean zL = recyclerView.L();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (zL || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().Z(view, z0Var);
        m0 m0Var = (m0) this.e.get(view);
        if (m0Var != null) {
            m0Var.d(view, z0Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.m0
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        m0 m0Var = (m0) this.e.get(view);
        if (m0Var != null) {
            m0Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.m0
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        m0 m0Var = (m0) this.e.get(viewGroup);
        return m0Var != null ? m0Var.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.m0
    public final boolean g(View view, int i, Bundle bundle) {
        gp0 gp0Var = this.d;
        RecyclerView recyclerView = gp0Var.d;
        RecyclerView recyclerView2 = gp0Var.d;
        if (recyclerView.L() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        m0 m0Var = (m0) this.e.get(view);
        if (m0Var != null) {
            if (m0Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        vo0 vo0Var = recyclerView2.getLayoutManager().b.e;
        return false;
    }

    @Override // defpackage.m0
    public final void h(View view, int i) {
        m0 m0Var = (m0) this.e.get(view);
        if (m0Var != null) {
            m0Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.m0
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        m0 m0Var = (m0) this.e.get(view);
        if (m0Var != null) {
            m0Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
