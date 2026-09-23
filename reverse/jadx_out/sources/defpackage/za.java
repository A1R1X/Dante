package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class za implements jv0 {
    public static final ya a = new ya();

    @Override // defpackage.jv0
    public final String a(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.jv0
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.jv0
    public final boolean c() {
        boolean z = xa.d;
        return xa.d;
    }

    @Override // defpackage.jv0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            ch0 ch0Var = ch0.a;
            parameters.setApplicationProtocols((String[]) gq.g(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
