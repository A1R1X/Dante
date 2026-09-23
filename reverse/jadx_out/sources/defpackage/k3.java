package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class k3 extends ch0 {
    public static final boolean e;
    public final ArrayList c;
    public final ga1 d;

    static {
        boolean z = false;
        if (gq.l() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public k3() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        dw0 dw0Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            dw0Var = new dw0(cls);
        } catch (Exception e2) {
            ch0.a.getClass();
            ch0.i("unable to load android socket classes", 5, e2);
            dw0Var = null;
        }
        int i = 0;
        ArrayList arrayListS = o8.S(new jv0[]{dw0Var, new yn(l3.f), new yn(ni.a), new yn(za.a)});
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
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new ga1(method3, method2, method);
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
    public final q11 c(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new j3(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ga1 ga1Var = this.d;
        ga1Var.getClass();
        Method method = (Method) ga1Var.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = (Method) ga1Var.b;
                method2.getClass();
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.ch0
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.ch0
    public final void j(Object obj, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ga1 ga1Var = this.d;
        ga1Var.getClass();
        if (obj != null) {
            try {
                Method method = (Method) ga1Var.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        ch0.i(str, 5, null);
    }
}
