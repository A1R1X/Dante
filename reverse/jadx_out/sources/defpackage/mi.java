package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mi implements xn {
    @Override // defpackage.xn
    public final boolean b(SSLSocket sSLSocket) {
        return li.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.xn
    public final jv0 c(SSLSocket sSLSocket) {
        return new ni();
    }
}
