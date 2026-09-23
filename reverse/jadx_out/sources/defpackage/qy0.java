package defpackage;

import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qy0 {
    public static final qy0 h;
    public static final Logger i;
    public final mf0 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final z8 g = new z8(17, this);

    static {
        i31 i31Var = new i31(true, gg0.i(new StringBuilder(), j31.g, " TaskRunner"));
        mf0 mf0Var = new mf0();
        mf0Var.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), i31Var);
        h = new qy0(mf0Var);
        Logger logger = Logger.getLogger(qy0.class.getName());
        logger.getClass();
        i = logger;
    }

    public qy0(mf0 mf0Var) {
        this.a = mf0Var;
    }

    public static final void a(qy0 qy0Var, my0 my0Var) {
        byte[] bArr = j31.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(my0Var.a);
        try {
            long jA = my0Var.a();
            synchronized (qy0Var) {
                qy0Var.b(my0Var, jA);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (qy0Var) {
                qy0Var.b(my0Var, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(my0 my0Var, long j) {
        byte[] bArr = j31.a;
        py0 py0Var = my0Var.c;
        py0Var.getClass();
        if (py0Var.d != my0Var) {
            s7.q("Check failed.");
            return;
        }
        boolean z = py0Var.f;
        py0Var.f = false;
        py0Var.d = null;
        this.e.remove(py0Var);
        if (j != -1 && !z && !py0Var.c) {
            py0Var.d(my0Var, j, true);
        }
        if (py0Var.e.isEmpty()) {
            return;
        }
        this.f.add(py0Var);
    }

    public final my0 c() {
        long j;
        my0 my0Var;
        boolean z;
        byte[] bArr = j31.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            my0 my0Var2 = null;
            while (true) {
                if (i2 >= size) {
                    j = jNanoTime;
                    my0Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                my0 my0Var3 = (my0) ((py0) obj).e.get(0);
                j = jNanoTime;
                my0Var = null;
                long jMax = Math.max(0L, my0Var3.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (my0Var2 != null) {
                        z = true;
                        break;
                    }
                    my0Var2 = my0Var3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.e;
            if (my0Var2 != null) {
                byte[] bArr2 = j31.a;
                my0Var2.d = -1L;
                py0 py0Var = my0Var2.c;
                py0Var.getClass();
                py0Var.e.remove(my0Var2);
                arrayList.remove(py0Var);
                py0Var.d = my0Var2;
                arrayList2.add(py0Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    z8 z8Var = this.g;
                    z8Var.getClass();
                    ((ThreadPoolExecutor) this.a.d).execute(z8Var);
                }
                return my0Var2;
            }
            if (this.c) {
                if (jMin >= this.d - j) {
                    return my0Var;
                }
                notify();
                return my0Var;
            }
            this.c = true;
            this.d = j + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((py0) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        py0 py0Var2 = (py0) arrayList.get(size3);
                        py0Var2.b();
                        if (py0Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
            } finally {
                this.c = false;
            }
        }
    }

    public final void d(py0 py0Var) {
        py0Var.getClass();
        byte[] bArr = j31.a;
        if (py0Var.d == null) {
            boolean zIsEmpty = py0Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(py0Var);
            } else {
                arrayList.getClass();
                if (!arrayList.contains(py0Var)) {
                    arrayList.add(py0Var);
                }
            }
        }
        if (this.c) {
            notify();
            return;
        }
        z8 z8Var = this.g;
        z8Var.getClass();
        ((ThreadPoolExecutor) this.a.d).execute(z8Var);
    }

    public final py0 e() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new py0(this, c40.k("Q", i2));
    }
}
