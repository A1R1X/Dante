package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class md0 extends q9 {
    public static final String c = sb.i("NetworkMeteredCtrlr");
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md0(gj gjVar) {
        super(gjVar);
        gjVar.getClass();
        this.b = 7;
    }

    @Override // defpackage.ri
    public final boolean b(la1 la1Var) {
        la1Var.getClass();
        return la1Var.j.a == 5;
    }

    @Override // defpackage.q9
    public final int d() {
        return this.b;
    }

    @Override // defpackage.q9
    public final boolean e(Object obj) {
        qd0 qd0Var = (qd0) obj;
        qd0Var.getClass();
        boolean z = qd0Var.a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z && qd0Var.c) ? false : true;
        }
        sb.g().c(c, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !z;
    }
}
