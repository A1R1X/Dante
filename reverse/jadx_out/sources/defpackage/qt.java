package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qt {
    public int a = 1;
    public final sc0 b;
    public sc0 c;
    public sc0 d;
    public int e;
    public int f;

    public qt(sc0 sc0Var) {
        this.b = sc0Var;
        this.c = sc0Var;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        qc0 qc0VarB = this.c.b.b();
        int iA = qc0VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) qc0VarB.g).get(iA + qc0VarB.d) == 0) || this.e == 65039;
    }
}
