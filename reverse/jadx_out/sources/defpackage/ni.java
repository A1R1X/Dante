package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ni implements jv0 {
    public static final mi a = new mi();

    @Override // defpackage.jv0
    public final String a(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.jv0
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.jv0
    public final boolean c() {
        boolean z = li.d;
        return li.d;
    }

    @Override // defpackage.jv0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ch0 ch0Var = ch0.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) gq.g(list).toArray(new String[0]));
        }
    }
}
