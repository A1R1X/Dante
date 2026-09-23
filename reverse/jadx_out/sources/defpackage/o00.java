package defpackage;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o00 extends p50 implements ry {
    public final /* synthetic */ int e;
    public final /* synthetic */ ry f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o00(int i, ry ryVar) {
        super(0);
        this.e = i;
        this.f = ryVar;
    }

    @Override // defpackage.ry
    public final Object b() {
        int i = this.e;
        ry ryVar = this.f;
        switch (i) {
            case 0:
                try {
                    return (List) ryVar.b();
                } catch (SSLPeerUnverifiedException unused) {
                    return au.d;
                }
            default:
                ryVar.b();
                return r21.a;
        }
    }
}
