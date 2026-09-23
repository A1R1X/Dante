package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lv extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ mv b;

    public lv(mv mvVar) {
        this.b = mvVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        mv mvVar = this.b;
        if (((Float) mvVar.z.getAnimatedValue()).floatValue() == 0.0f) {
            mvVar.A = 0;
            mvVar.j(0);
        } else {
            mvVar.A = 2;
            mvVar.s.invalidate();
        }
    }
}
