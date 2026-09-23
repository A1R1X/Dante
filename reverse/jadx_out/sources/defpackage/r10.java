package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r10 extends my0 {
    public final /* synthetic */ s10 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(String str, s10 s10Var, int i, long j) {
        super(true, str);
        this.e = s10Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.my0
    public final long a() throws IOException {
        s10 s10Var = this.e;
        try {
            s10Var.z.B(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            s10Var.e(2, 2, e);
            return -1L;
        }
    }
}
