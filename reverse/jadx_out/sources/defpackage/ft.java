package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ft extends a40 {
    public final /* synthetic */ a40 g;
    public final /* synthetic */ ThreadPoolExecutor h;

    public ft(a40 a40Var, ThreadPoolExecutor threadPoolExecutor) {
        this.g = a40Var;
        this.h = threadPoolExecutor;
    }

    @Override // defpackage.a40
    public final void A(vx0 vx0Var) {
        ThreadPoolExecutor threadPoolExecutor = this.h;
        try {
            this.g.A(vx0Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.a40
    public final void x(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.h;
        try {
            this.g.x(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
