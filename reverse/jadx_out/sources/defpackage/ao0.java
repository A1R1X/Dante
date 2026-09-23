package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ao0 {
    public final long a;
    public final py0 b;
    public final q10 c;
    public final ConcurrentLinkedQueue d;

    public ao0(qy0 qy0Var) {
        qy0Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = qy0Var.e();
        this.c = new q10(this, gg0.i(new StringBuilder(), j31.g, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(defpackage.s2 r5, defpackage.xn0 r6, java.util.ArrayList r7, boolean r8) {
        /*
            r4 = this;
            java.util.concurrent.ConcurrentLinkedQueue r4 = r4.d
            java.util.Iterator r4 = r4.iterator()
        L6:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L33
            java.lang.Object r0 = r4.next()
            zn0 r0 = (defpackage.zn0) r0
            r0.getClass()
            monitor-enter(r0)
            r2 = 1
            if (r8 == 0) goto L24
            s10 r3 = r0.g     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L1f
            r1 = r2
        L1f:
            if (r1 == 0) goto L2f
            goto L24
        L22:
            r4 = move-exception
            goto L31
        L24:
            boolean r1 = r0.h(r5, r7)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L2f
            r6.a(r0)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            return r2
        L2f:
            monitor-exit(r0)
            goto L6
        L31:
            monitor-exit(r0)
            throw r4
        L33:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao0.a(s2, xn0, java.util.ArrayList, boolean):boolean");
    }

    public final int b(zn0 zn0Var, long j) {
        byte[] bArr = j31.a;
        ArrayList arrayList = zn0Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + zn0Var.b.a.i + " was leaked. Did you forget to close a response body?";
                ch0 ch0Var = ch0.a;
                ch0.a.j(((vn0) reference).a, str);
                arrayList.remove(i);
                zn0Var.j = true;
                if (arrayList.isEmpty()) {
                    zn0Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
