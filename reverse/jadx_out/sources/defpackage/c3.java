package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c3 extends ch0 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = gq.l() && Build.VERSION.SDK_INT >= 29;
    }

    public c3() {
        int i = 0;
        ArrayList arrayListS = o8.S(new jv0[]{(!gq.l() || Build.VERSION.SDK_INT < 29) ? null : new d3(), new yn(l3.f), new yn(ni.a), new yn(za.a)});
        ArrayList arrayList = new ArrayList();
        int size = arrayListS.size();
        while (i < size) {
            Object obj = arrayListS.get(i);
            i++;
            if (((jv0) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.ch0
    public final z11 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        e3 e3Var = x509TrustManagerExtensions != null ? new e3(x509TrustManager, x509TrustManagerExtensions) : null;
        return e3Var != null ? e3Var : new aa(c(x509TrustManager));
    }

    @Override // defpackage.ch0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        list.getClass();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((jv0) obj).b(sSLSocket)) {
                break;
            }
        }
        jv0 jv0Var = (jv0) obj;
        if (jv0Var != null) {
            jv0Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.ch0
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((jv0) obj).b(sSLSocket)) {
                break;
            }
        }
        jv0 jv0Var = (jv0) obj;
        if (jv0Var != null) {
            return jv0Var.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.ch0
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
