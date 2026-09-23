package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g21 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final vx0 b;
    public volatile int c = 0;

    public g21(vx0 vx0Var, int i) {
        this.b = vx0Var;
        this.a = i;
    }

    public final int a(int i) {
        qc0 qc0VarB = b();
        int iA = qc0VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) qc0VarB.g;
        int i2 = iA + qc0VarB.d;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final qc0 b() {
        ThreadLocal threadLocal = d;
        qc0 qc0Var = (qc0) threadLocal.get();
        if (qc0Var == null) {
            qc0Var = new qc0();
            threadLocal.set(qc0Var);
        }
        rc0 rc0Var = (rc0) this.b.e;
        int iA = rc0Var.a(6);
        if (iA != 0) {
            int i = iA + rc0Var.d;
            int i2 = (this.a * 4) + ((ByteBuffer) rc0Var.g).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) rc0Var.g).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) rc0Var.g;
            qc0Var.g = byteBuffer;
            if (byteBuffer != null) {
                qc0Var.d = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                qc0Var.e = i4;
                qc0Var.f = ((ByteBuffer) qc0Var.g).getShort(i4);
                return qc0Var;
            }
            qc0Var.d = 0;
            qc0Var.e = 0;
            qc0Var.f = 0;
        }
        return qc0Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        qc0 qc0VarB = b();
        int iA = qc0VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) qc0VarB.g).getInt(iA + qc0VarB.d) : 0));
        sb.append(", codepoints:");
        qc0 qc0VarB2 = b();
        int iA2 = qc0VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + qc0VarB2.d;
            i = ((ByteBuffer) qc0VarB2.g).getInt(((ByteBuffer) qc0VarB2.g).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
