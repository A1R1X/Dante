package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hn extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ep0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ mn e;

    public hn(mn mnVar, ep0 ep0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = mnVar;
        this.b = ep0Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        ep0 ep0Var = this.b;
        mn mnVar = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                mnVar.c(ep0Var);
                mnVar.q.remove(ep0Var);
                mnVar.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                mnVar.c(ep0Var);
                mnVar.o.remove(ep0Var);
                mnVar.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public hn(mn mnVar, ep0 ep0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = mnVar;
        this.b = ep0Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
