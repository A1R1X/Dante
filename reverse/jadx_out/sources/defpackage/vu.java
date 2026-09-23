package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vu extends uu implements ao {
    public final Executor f;

    public vu(Executor executor) {
        Method method;
        this.f = executor;
        Method method2 = sh.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = sh.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.ao
    public final void e(long j, mc mcVar) {
        Executor executor = this.f;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        int i = 0;
        if (scheduledExecutorService != null) {
            w1 w1Var = new w1(this, mcVar, 11, false);
            bl blVar = mcVar.h;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(w1Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                a40.c(blVar, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            mcVar.t(new hc(i, scheduledFutureSchedule));
        } else {
            cn.l.e(j, mcVar);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vu) && ((vu) obj).f == this.f;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f);
    }

    @Override // defpackage.fl
    public final String toString() {
        return this.f.toString();
    }

    @Override // defpackage.fl
    public final void z(bl blVar, Runnable runnable) {
        try {
            this.f.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            a40.c(blVar, cancellationException);
            xp.b.z(blVar, runnable);
        }
    }
}
