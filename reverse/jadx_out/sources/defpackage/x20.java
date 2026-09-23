package defpackage;

import android.net.Network;
import com.kiberportal.lite.PortalVpnService;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class x20 implements Callable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x20(int i, ry ryVar) {
        this.b = i;
        this.c = ryVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        r5 = r10;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x20.call():java.lang.Object");
    }

    public /* synthetic */ x20(y20 y20Var, int i) {
        this.c = y20Var;
        this.b = i;
    }

    public /* synthetic */ x20(PortalVpnService portalVpnService, Network network, int i) {
        this.c = network;
        this.b = i;
    }
}
