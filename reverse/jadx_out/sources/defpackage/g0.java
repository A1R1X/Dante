package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class g0 implements i70 {
    public static final boolean g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger h = Logger.getLogger(g0.class.getName());
    public static final z30 i;
    public static final Object j;
    public volatile Object d;
    public volatile c0 e;
    public volatile f0 f;

    static {
        z30 e0Var;
        try {
            e0Var = new d0(AtomicReferenceFieldUpdater.newUpdater(f0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f0.class, f0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g0.class, f0.class, "f"), AtomicReferenceFieldUpdater.newUpdater(g0.class, c0.class, "e"), AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "d"));
            th = null;
        } catch (Throwable th) {
            th = th;
            e0Var = new e0();
        }
        i = e0Var;
        if (th != null) {
            h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        j = new Object();
    }

    public static void c(g0 g0Var) {
        f0 f0Var;
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        do {
            f0Var = g0Var.f;
        } while (!i.h(g0Var, f0Var, f0.c));
        while (true) {
            c0Var = null;
            if (f0Var == null) {
                break;
            }
            Thread thread = f0Var.a;
            if (thread != null) {
                f0Var.a = null;
                LockSupport.unpark(thread);
            }
            f0Var = f0Var.b;
        }
        do {
            c0Var2 = g0Var.e;
        } while (!i.f(g0Var, c0Var2, c0.d));
        while (true) {
            c0Var3 = c0Var;
            c0Var = c0Var2;
            if (c0Var == null) {
                break;
            }
            c0Var2 = c0Var.c;
            c0Var.c = c0Var3;
        }
        while (c0Var3 != null) {
            c0 c0Var4 = c0Var3.c;
            d(c0Var3.a, c0Var3.b);
            c0Var3 = c0Var4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof z) {
            Throwable th = ((z) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof b0) {
            throw new ExecutionException(((b0) obj).a);
        }
        if (obj == j) {
            return null;
        }
        return obj;
    }

    public static Object f(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.i70
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        c0 c0Var = this.e;
        c0 c0Var2 = c0.d;
        if (c0Var != c0Var2) {
            c0 c0Var3 = new c0(runnable, executor);
            do {
                c0Var3.c = c0Var;
                if (i.f(this, c0Var, c0Var3)) {
                    return;
                } else {
                    c0Var = this.e;
                }
            } while (c0Var != c0Var2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.d;
        if (obj != null) {
            return false;
        }
        if (!i.g(this, obj, g ? new z(new CancellationException("Future.cancel() was called."), z) : z ? z.b : z.c)) {
            return false;
        }
        c(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        f0 f0Var = f0.c;
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.d;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f0 f0Var2 = this.f;
            if (f0Var2 != f0Var) {
                f0 f0Var3 = new f0();
                do {
                    z30 z30Var = i;
                    z30Var.V(f0Var3, f0Var2);
                    if (z30Var.h(this, f0Var2, f0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(f0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.d;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(f0Var3);
                    } else {
                        f0Var2 = this.f;
                    }
                } while (f0Var2 != f0Var);
            }
            return e(this.d);
        }
        while (nanos > 0) {
            Object obj3 = this.d;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(strConcat + " for " + string);
    }

    public final void h(f0 f0Var) {
        f0Var.a = null;
        while (true) {
            f0 f0Var2 = this.f;
            if (f0Var2 == f0.c) {
                return;
            }
            f0 f0Var3 = null;
            while (f0Var2 != null) {
                f0 f0Var4 = f0Var2.b;
                if (f0Var2.a != null) {
                    f0Var3 = f0Var2;
                } else if (f0Var3 != null) {
                    f0Var3.b = f0Var4;
                    if (f0Var3.a == null) {
                        break;
                    }
                } else if (!i.h(this, f0Var2, f0Var4)) {
                    break;
                }
                f0Var2 = f0Var4;
            }
            return;
        }
    }

    public boolean i(Throwable th) {
        if (!i.g(this, null, new b0(th))) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.d instanceof z;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.d != null;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.d instanceof z) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        f0 f0Var = f0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.d;
            if (obj2 != null) {
                return e(obj2);
            }
            f0 f0Var2 = this.f;
            if (f0Var2 != f0Var) {
                f0 f0Var3 = new f0();
                do {
                    z30 z30Var = i;
                    z30Var.V(f0Var3, f0Var2);
                    if (z30Var.h(this, f0Var2, f0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.d;
                            } else {
                                h(f0Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    f0Var2 = this.f;
                } while (f0Var2 != f0Var);
            }
            return e(this.d);
        }
        throw new InterruptedException();
    }
}
