package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m10 extends my0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ s10 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m10(String str, s10 s10Var, int i, int i2, int i3) {
        super(true, str);
        this.e = i3;
        this.f = s10Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.my0
    public final long a() throws IOException {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                s10 s10Var = this.f;
                try {
                    s10Var.z.z(this.g, this.h, true);
                } catch (IOException e) {
                    s10Var.e(2, 2, e);
                }
                return -1L;
            case 1:
                vs vsVar = this.f.n;
                int i3 = this.h;
                vsVar.getClass();
                if (i3 == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.B.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                s10 s10Var2 = this.f;
                try {
                    i = this.g;
                    i2 = this.h;
                } catch (IOException e2) {
                    s10Var2.e(2, 2, e2);
                }
                if (i2 == 0) {
                    throw null;
                }
                s10Var2.z.A(i, i2);
                return -1L;
        }
    }
}
