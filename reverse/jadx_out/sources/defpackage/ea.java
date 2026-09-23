package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ea extends q9 {
    public final /* synthetic */ int b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(gj gjVar, int i) {
        super(gjVar);
        this.b = i;
        gjVar.getClass();
        switch (i) {
            case 2:
                super(gjVar);
                this.c = 7;
                break;
            case 3:
                super(gjVar);
                this.c = 7;
                break;
            case 4:
                super(gjVar);
                this.c = 9;
                break;
            default:
                this.c = 6;
                break;
        }
    }

    @Override // defpackage.ri
    public final boolean b(la1 la1Var) {
        int i = this.b;
        la1Var.getClass();
        switch (i) {
            case 0:
                return la1Var.j.c;
            case 1:
                return la1Var.j.e;
            case 2:
                return la1Var.j.a == 2;
            case 3:
                int i2 = la1Var.j.a;
                if (i2 != 3) {
                    return Build.VERSION.SDK_INT >= 30 && i2 == 6;
                }
                return true;
            default:
                return la1Var.j.f;
        }
    }

    @Override // defpackage.q9
    public final int d() {
        switch (this.b) {
        }
        return this.c;
    }

    @Override // defpackage.q9
    public final boolean e(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                qd0 qd0Var = (qd0) obj;
                qd0Var.getClass();
                int i = Build.VERSION.SDK_INT;
                boolean z = qd0Var.a;
                if (i >= 26) {
                    if (z && qd0Var.b) {
                        return false;
                    }
                } else if (z) {
                    return false;
                }
                return true;
            case 3:
                qd0 qd0Var2 = (qd0) obj;
                qd0Var2.getClass();
                return !qd0Var2.a || qd0Var2.c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(fa faVar) {
        super(faVar);
        this.b = 1;
        faVar.getClass();
        this.c = 5;
    }
}
