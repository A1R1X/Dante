package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mw implements dt {
    public final Context d;
    public final yh e;
    public final gq f;
    public final Object g = new Object();
    public Handler h;
    public ThreadPoolExecutor i;
    public ThreadPoolExecutor j;
    public a40 k;

    public mw(Context context, yh yhVar) {
        ym.g(context, "Context cannot be null");
        this.d = context.getApplicationContext();
        this.e = yhVar;
        this.f = nw.d;
    }

    public final void a() {
        synchronized (this.g) {
            try {
                this.k = null;
                Handler handler = this.h;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.h = null;
                ThreadPoolExecutor threadPoolExecutor = this.j;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.i = null;
                this.j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final xw b() {
        try {
            gq gqVar = this.f;
            Context context = this.d;
            yh yhVar = this.e;
            gqVar.getClass();
            ir irVarE = jc1.E(context, yhVar);
            int i = irVarE.d;
            if (i != 0) {
                s7.z(gg0.b(i, "fetchFonts failed (", ")"));
                return null;
            }
            xw[] xwVarArr = (xw[]) irVarE.e;
            if (xwVarArr != null && xwVarArr.length != 0) {
                return xwVarArr[0];
            }
            s7.z("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }

    @Override // defpackage.dt
    public final void c(a40 a40Var) {
        synchronized (this.g) {
            this.k = a40Var;
        }
        synchronized (this.g) {
            try {
                if (this.k == null) {
                    return;
                }
                if (this.i == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new qh("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.j = threadPoolExecutor;
                    this.i = threadPoolExecutor;
                }
                this.i.execute(new e2(10, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
