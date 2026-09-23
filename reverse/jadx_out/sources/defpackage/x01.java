package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x01 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public x01(c91 c91Var, View view) {
        this.b = c91Var;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((l8) obj2).remove(animator);
                ((a11) obj).q.remove(animator);
                break;
            default:
                ((c91) obj2).a.d(1.0f);
                y81.e((View) obj);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((a11) this.c).q.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public x01(a11 a11Var, l8 l8Var) {
        this.c = a11Var;
        this.b = l8Var;
    }
}
