package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uc(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 1:
                hu huVar = (hu) obj;
                AccessibilityManager accessibilityManager = huVar.w;
                if (huVar.x != null && accessibilityManager != null) {
                    WeakHashMap weakHashMap = w41.a;
                    if (huVar.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new n0(huVar.x));
                        break;
                    }
                }
                break;
            case 2:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap2 = w41.a;
                j41.c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                xc xcVar = (xc) obj;
                ViewTreeObserver viewTreeObserver = xcVar.A;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        xcVar.A = view.getViewTreeObserver();
                    }
                    xcVar.A.removeGlobalOnLayoutListener(xcVar.l);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                hu huVar = (hu) obj;
                ls lsVar = huVar.x;
                if (lsVar != null && (accessibilityManager = huVar.w) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new n0(lsVar));
                    break;
                }
                break;
            case 2:
                break;
            default:
                fw0 fw0Var = (fw0) obj;
                ViewTreeObserver viewTreeObserver2 = fw0Var.r;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        fw0Var.r = view.getViewTreeObserver();
                    }
                    fw0Var.r.removeGlobalOnLayoutListener(fw0Var.l);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
