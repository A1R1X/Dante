package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class q10 extends my0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q10(String str, Object obj, int i) {
        super(true, str);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.my0
    public final long a() throws IOException {
        int i = 0;
        switch (this.e) {
            case 0:
                s10 s10Var = (s10) this.f;
                s10Var.getClass();
                try {
                    s10Var.z.z(2, 0, false);
                } catch (IOException e) {
                    s10Var.e(2, 2, e);
                }
                return -1L;
            case 1:
                ao0 ao0Var = (ao0) this.f;
                long jNanoTime = System.nanoTime();
                Iterator it = ao0Var.d.iterator();
                long j = Long.MIN_VALUE;
                zn0 zn0Var = null;
                int i2 = 0;
                while (it.hasNext()) {
                    zn0 zn0Var2 = (zn0) it.next();
                    zn0Var2.getClass();
                    synchronized (zn0Var2) {
                        if (ao0Var.b(zn0Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - zn0Var2.q;
                            if (j2 > j) {
                                zn0Var = zn0Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = ao0Var.a;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                zn0Var.getClass();
                synchronized (zn0Var) {
                    if (!zn0Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (zn0Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    zn0Var.j = true;
                    ao0Var.d.remove(zn0Var);
                    Socket socket = zn0Var.d;
                    socket.getClass();
                    j31.e(socket);
                    if (!ao0Var.d.isEmpty()) {
                        return 0L;
                    }
                    ao0Var.b.a();
                    return 0L;
                }
            default:
                ((ry) this.f).b();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q10(ao0 ao0Var, String str) {
        super(true, str);
        this.e = 1;
        this.f = ao0Var;
    }
}
