package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class j40 implements Animator.AnimatorListener {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final ep0 e;
    public final int f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public float j;
    public boolean k = false;
    public boolean l = false;
    public float m;
    public final /* synthetic */ int n;
    public final /* synthetic */ ep0 o;
    public final /* synthetic */ m40 p;

    public j40(m40 m40Var, ep0 ep0Var, int i, float f, float f2, float f3, float f4, int i2, ep0 ep0Var2) {
        this.p = m40Var;
        this.n = i2;
        this.o = ep0Var2;
        this.f = i;
        this.e = ep0Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ra(2, this));
        valueAnimatorOfFloat.setTarget(ep0Var.a);
        valueAnimatorOfFloat.addListener(this);
        this.m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.l) {
            this.e.o(true);
        }
        this.l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i = this.n;
        ep0 ep0Var = this.o;
        m40 m40Var = this.p;
        if (i <= 0) {
            m40Var.m.b(m40Var.r, ep0Var);
        } else {
            m40Var.a.add(ep0Var.a);
            this.h = true;
            if (i > 0) {
                m40Var.r.post(new w1(m40Var, this, i));
            }
        }
        View view = m40Var.w;
        View view2 = ep0Var.a;
        if (view == view2 && view2 == view) {
            m40Var.w = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
