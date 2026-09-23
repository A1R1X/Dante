package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class k41 implements View.OnApplyWindowInsetsListener {
    public q91 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ ve0 c;

    public k41(View view, ve0 ve0Var) {
        this.b = view;
        this.c = ve0Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        q91 q91VarG = q91.g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        ve0 ve0Var = this.c;
        if (i < 30) {
            l41.a(windowInsets, this.b);
            if (q91VarG.equals(this.a)) {
                return ve0Var.g(view, q91VarG).f();
            }
        }
        this.a = q91VarG;
        q91 q91VarG2 = ve0Var.g(view, q91VarG);
        if (i >= 30) {
            return q91VarG2.f();
        }
        WeakHashMap weakHashMap = w41.a;
        j41.c(view);
        return q91VarG2.f();
    }
}
