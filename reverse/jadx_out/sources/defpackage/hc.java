package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hc implements xd0, cz {
    public final /* synthetic */ int d;
    public final Object e;

    public /* synthetic */ hc(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    public final void c(Throwable th) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                if (th != null) {
                    ((ScheduledFuture) obj).cancel(false);
                    break;
                }
                break;
            case 1:
                ((ku) obj).c();
                break;
            default:
                ((cz) obj).h(th);
                break;
        }
    }

    @Override // defpackage.cz
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        int i = this.d;
        r21 r21Var = r21.a;
        switch (i) {
            case 0:
                c((Throwable) obj);
                break;
            case 1:
                c((Throwable) obj);
                break;
            default:
                c((Throwable) obj);
                break;
        }
        return r21Var;
    }

    public final String toString() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "DisposeOnCancel[" + ((ku) obj) + ']';
            default:
                return "InvokeOnCancel[" + ((cz) obj).getClass().getSimpleName() + '@' + ym.s(this) + ']';
        }
    }
}
