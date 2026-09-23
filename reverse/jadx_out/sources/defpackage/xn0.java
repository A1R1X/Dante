package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xn0 implements Cloneable {
    public final te0 d;
    public final l5 e;
    public final ao0 f;
    public final wn0 g;
    public final AtomicBoolean h;
    public Object i;
    public su j;
    public zn0 k;
    public qu l;
    public boolean m;
    public boolean n;
    public boolean o;
    public volatile boolean p;
    public volatile qu q;
    public volatile zn0 r;

    public xn0(te0 te0Var, l5 l5Var) {
        te0Var.getClass();
        this.d = te0Var;
        this.e = l5Var;
        this.f = (ao0) te0Var.e.e;
        te0Var.h.getClass();
        wn0 wn0Var = new wn0(this);
        wn0Var.g(te0Var.z);
        this.g = wn0Var;
        this.h = new AtomicBoolean();
        this.o = true;
    }

    public final void a(zn0 zn0Var) {
        byte[] bArr = j31.a;
        if (this.k != null) {
            s7.q("Check failed.");
        } else {
            this.k = zn0Var;
            zn0Var.p.add(new vn0(this, this.i));
        }
    }

    public final IOException b(IOException iOException) throws IOException {
        IOException interruptedIOException;
        Socket socketI;
        byte[] bArr = j31.a;
        zn0 zn0Var = this.k;
        if (zn0Var != null) {
            synchronized (zn0Var) {
                socketI = i();
            }
            if (this.k == null) {
                if (socketI != null) {
                    j31.e(socketI);
                }
            } else if (socketI != null) {
                s7.q("Check failed.");
                return null;
            }
        }
        if (this.g.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    public final void c() throws IOException {
        Socket socket;
        if (this.p) {
            return;
        }
        this.p = true;
        qu quVar = this.q;
        if (quVar != null) {
            quVar.c.cancel();
        }
        zn0 zn0Var = this.r;
        if (zn0Var == null || (socket = zn0Var.c) == null) {
            return;
        }
        j31.e(socket);
    }

    public final Object clone() {
        return new xn0(this.d, this.e);
    }

    public final lq0 d() {
        if (!this.h.compareAndSet(false, true)) {
            s7.q("Already Executed");
            return null;
        }
        this.g.h();
        ch0 ch0Var = ch0.a;
        this.i = ch0.a.g();
        try {
            vx0 vx0Var = this.d.d;
            synchronized (vx0Var) {
                ((ArrayDeque) vx0Var.h).add(this);
            }
            return f();
        } finally {
            this.d.d.g(this);
        }
    }

    public final void e(boolean z) {
        qu quVar;
        synchronized (this) {
            if (!this.o) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (quVar = this.q) != null) {
            quVar.c.cancel();
            quVar.a.g(quVar, true, true, null);
        }
        this.l = null;
    }

    public final lq0 f() {
        ArrayList arrayList = new ArrayList();
        og.i0(this.d.f, arrayList);
        arrayList.add(new eb(this.d));
        arrayList.add(new eb(this.d.m));
        this.d.getClass();
        int i = 0;
        arrayList.add(new ub(i));
        arrayList.add(ub.b);
        og.i0(this.d.g, arrayList);
        arrayList.add(new ub(2));
        l5 l5Var = this.e;
        te0 te0Var = this.d;
        try {
            try {
                lq0 lq0VarB = new bo0(this, arrayList, 0, null, l5Var, te0Var.A, te0Var.B, te0Var.C).b(l5Var);
                if (this.p) {
                    j31.d(lq0VarB);
                    throw new IOException("Canceled");
                }
                h(null);
                return lq0VarB;
            } catch (IOException e) {
                i = 1;
                IOException iOExceptionH = h(e);
                iOExceptionH.getClass();
                throw iOExceptionH;
            }
        } catch (Throwable th) {
            if (i == 0) {
                h(null);
            }
            throw th;
        }
    }

    public final IOException g(qu quVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        quVar.getClass();
        if (quVar.equals(this.q)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (!this.m) {
                            if (z2 || !this.n) {
                                z4 = false;
                            }
                        }
                        if (z) {
                            this.m = false;
                        }
                        if (z2) {
                            this.n = false;
                        }
                        boolean z5 = this.m;
                        boolean z6 = (z5 || this.n) ? false : true;
                        if (!z5 && !this.n) {
                            if (!this.o) {
                                z3 = true;
                            }
                        }
                        z4 = z3;
                        z3 = z6;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.q = null;
                zn0 zn0Var = this.k;
                if (zn0Var != null) {
                    synchronized (zn0Var) {
                        zn0Var.m++;
                    }
                }
            }
            if (z4) {
                return b(iOException);
            }
        }
        return iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.o) {
                this.o = false;
                if (!this.m) {
                    if (!this.n) {
                        z = true;
                    }
                }
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket i() {
        zn0 zn0Var = this.k;
        zn0Var.getClass();
        byte[] bArr = j31.a;
        ArrayList arrayList = zn0Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (a40.a(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            s7.q("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.k = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        zn0Var.q = System.nanoTime();
        ao0 ao0Var = this.f;
        ConcurrentLinkedQueue concurrentLinkedQueue = ao0Var.d;
        py0 py0Var = ao0Var.b;
        byte[] bArr2 = j31.a;
        if (!zn0Var.j) {
            py0Var.c(ao0Var.c, 0L);
            return null;
        }
        zn0Var.j = true;
        concurrentLinkedQueue.remove(zn0Var);
        if (concurrentLinkedQueue.isEmpty()) {
            py0Var.a();
        }
        Socket socket = zn0Var.d;
        socket.getClass();
        return socket;
    }
}
