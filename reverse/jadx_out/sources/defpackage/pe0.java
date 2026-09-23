package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pe0 extends ProxySelector {
    public static final pe0 a = new pe0();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return sn0.z(Proxy.NO_PROXY);
        }
        s7.h("uri must not be null");
        return null;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
