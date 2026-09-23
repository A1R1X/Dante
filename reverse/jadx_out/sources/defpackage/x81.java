package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x81 implements View.OnApplyWindowInsetsListener {
    public final fk a;
    public q91 b;

    public x81(View view, fk fkVar) {
        q91 q91VarB;
        this.a = fkVar;
        WeakHashMap weakHashMap = w41.a;
        q91 q91VarA = m41.a(view);
        if (q91VarA != null) {
            int i = Build.VERSION.SDK_INT;
            q91VarB = (i >= 30 ? new g91(q91VarA) : i >= 29 ? new f91(q91VarA) : new e91(q91VarA)).b();
        } else {
            q91VarB = null;
        }
        this.b = q91VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.b = q91.g(view, windowInsets);
            return y81.i(view, windowInsets);
        }
        q91 q91VarG = q91.g(view, windowInsets);
        n91 n91Var = q91VarG.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = w41.a;
            this.b = m41.a(view);
        }
        if (this.b == null) {
            this.b = q91VarG;
            return y81.i(view, windowInsets);
        }
        fk fkVarJ = y81.j(view);
        if (fkVarJ != null && Objects.equals((WindowInsets) fkVarJ.e, windowInsets)) {
            return y81.i(view, windowInsets);
        }
        q91 q91Var = this.b;
        int i = 0;
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if (!n91Var.f(i2).equals(q91Var.a.f(i2))) {
                i |= i2;
            }
        }
        if (i == 0) {
            return y81.i(view, windowInsets);
        }
        q91 q91Var2 = this.b;
        c91 c91Var = new c91(i, (i & 8) != 0 ? n91Var.f(8).d > q91Var2.a.f(8).d ? y81.e : y81.f : y81.g, 160L);
        c91Var.a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c91Var.a.a());
        t30 t30VarF = n91Var.f(i);
        t30 t30VarF2 = q91Var2.a.f(i);
        int iMin = Math.min(t30VarF.a, t30VarF2.a);
        int i3 = t30VarF.b;
        int i4 = t30VarF2.b;
        int iMin2 = Math.min(i3, i4);
        int i5 = t30VarF.c;
        int i6 = t30VarF2.c;
        int iMin3 = Math.min(i5, i6);
        int i7 = t30VarF.d;
        int i8 = i;
        int i9 = t30VarF2.d;
        fa1 fa1Var = new fa1(t30.b(iMin, iMin2, iMin3, Math.min(i7, i9)), t30.b(Math.max(t30VarF.a, t30VarF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
        y81.f(view, windowInsets, false);
        duration.addUpdateListener(new w81(c91Var, q91VarG, q91Var2, i8, view));
        duration.addListener(new x01(c91Var, view));
        jf0.a(view, new yi(view, c91Var, fa1Var, duration));
        this.b = q91VarG;
        return y81.i(view, windowInsets);
    }
}
