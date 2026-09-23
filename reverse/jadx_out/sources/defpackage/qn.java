package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qn extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ sv0 d;
    public final /* synthetic */ sn e;

    public qn(ViewGroup viewGroup, View view, boolean z, sv0 sv0Var, sn snVar) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = sv0Var;
        this.e = snVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        sv0 sv0Var = this.d;
        if (z) {
            c40.a(view, sv0Var.a);
        }
        this.e.d();
        if (wx.F(2)) {
            Log.v("FragmentManager", "Animator from operation " + sv0Var + " has ended.");
        }
    }
}
