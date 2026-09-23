package defpackage;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p10 extends my0 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ s10 f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p10(String str, s10 s10Var, int i, List list, boolean z) {
        super(true, str);
        this.f = s10Var;
        this.g = i;
    }

    @Override // defpackage.my0
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.n.getClass();
                try {
                    this.f.z.A(this.g, 9);
                    synchronized (this.f) {
                        this.f.B.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.n.getClass();
                try {
                    this.f.z.A(this.g, 9);
                    synchronized (this.f) {
                        this.f.B.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p10(String str, s10 s10Var, int i, List list) {
        super(true, str);
        this.f = s10Var;
        this.g = i;
    }
}
