package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public m1(n51 n51Var, View view) {
        this.a = 5;
        this.b = n51Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.z = null;
                actionBarOverlayLayout.m = false;
                break;
            case 5:
                ((n51) obj).b();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.z = null;
                actionBarOverlayLayout.m = false;
                break;
            case 1:
                q3 q3Var = (q3) obj;
                ArrayList arrayList = new ArrayList(q3Var.h);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((eb0) arrayList.get(i2)).b.r;
                    if (colorStateList != null) {
                        sr.h(q3Var, colorStateList);
                    }
                }
                break;
            case 2:
                ms msVar = (ms) obj;
                msVar.p();
                msVar.r.start();
                break;
            case 3:
                ((HideBottomViewOnScrollBehavior) obj).h = null;
                break;
            case 4:
                ((a11) obj).m();
                animator.removeListener(this);
                break;
            default:
                ((n51) obj).a();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                q3 q3Var = (q3) obj;
                ArrayList arrayList = new ArrayList(q3Var.h);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    gb0 gb0Var = ((eb0) arrayList.get(i2)).b;
                    ColorStateList colorStateList = gb0Var.r;
                    if (colorStateList != null) {
                        sr.g(q3Var, colorStateList.getColorForState(gb0Var.v, colorStateList.getDefaultColor()));
                    }
                }
                break;
            case 5:
                ((n51) obj).c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ m1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
