package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w81 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ c91 a;
    public final /* synthetic */ q91 b;
    public final /* synthetic */ q91 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public w81(c91 c91Var, q91 q91Var, q91 q91Var2, int i, View view) {
        this.a = c91Var;
        this.b = q91Var;
        this.c = q91Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        c91 c91Var = this.a;
        b91 b91Var = c91Var.a;
        b91Var.d(animatedFraction);
        float fB = b91Var.b();
        PathInterpolator pathInterpolator = y81.e;
        int i = Build.VERSION.SDK_INT;
        q91 q91Var = this.b;
        h91 g91Var = i >= 30 ? new g91(q91Var) : i >= 29 ? new f91(q91Var) : new e91(q91Var);
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            int i3 = this.d & i2;
            n91 n91Var = q91Var.a;
            if (i3 == 0) {
                g91Var.c(i2, n91Var.f(i2));
            } else {
                t30 t30VarF = n91Var.f(i2);
                t30 t30VarF2 = this.c.a.f(i2);
                float f = 1.0f - fB;
                g91Var.c(i2, q91.e(t30VarF, (int) (((t30VarF.a - t30VarF2.a) * f) + 0.5d), (int) (((t30VarF.b - t30VarF2.b) * f) + 0.5d), (int) (((t30VarF.c - t30VarF2.c) * f) + 0.5d), (int) (((t30VarF.d - t30VarF2.d) * f) + 0.5d)));
            }
        }
        y81.g(this.e, g91Var.b(), Collections.singletonList(c91Var));
    }
}
