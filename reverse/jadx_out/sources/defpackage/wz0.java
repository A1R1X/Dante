package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wz0 {
    public final String a;
    public volatile ServerSocket c;
    public volatile nz0 d;
    public volatile uz0 f;
    public final Object b = new Object();
    public volatile String e = "";

    public wz0(String str) {
        this.a = str;
    }

    public static String a(String str) throws UnsupportedEncodingException {
        if (!pw0.m0(str, '%')) {
            return str;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            Integer numA0 = (cCharAt != '%' || i + 2 >= str.length()) ? null : ww0.a0(str.substring(i + 1, i + 3), 16);
            if (numA0 != null) {
                byteArrayOutputStream.write(numA0.intValue());
                i += 3;
            } else {
                byteArrayOutputStream.write(cCharAt);
                i++;
            }
        }
        String string = byteArrayOutputStream.toString(rd.a.name());
        string.getClass();
        return string;
    }

    public static Socket b(vz0 vz0Var) {
        boolean z = vz0Var.d;
        Socket socketCreateSocket = SocketFactory.getDefault().createSocket();
        try {
            socketCreateSocket.setTcpNoDelay(true);
            int i = vz0Var.b;
            String str = vz0Var.a;
            if (!z) {
                socketCreateSocket.setSoTimeout(45000);
            }
            socketCreateSocket.connect(new InetSocketAddress(str, i), 8000);
            if (!z) {
                return socketCreateSocket;
            }
            SSLSocket sSLSocket = null;
            try {
                SocketFactory socketFactory = SSLSocketFactory.getDefault();
                socketFactory.getClass();
                Socket socketCreateSocket2 = ((SSLSocketFactory) socketFactory).createSocket(socketCreateSocket, str, i, true);
                socketCreateSocket2.getClass();
                SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket2;
                try {
                    sSLSocket2.setSoTimeout(45000);
                    try {
                        SSLParameters sSLParameters = sSLSocket2.getSSLParameters();
                        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
                        sSLSocket2.setSSLParameters(sSLParameters);
                    } catch (Throwable unused) {
                    }
                    sSLSocket2.startHandshake();
                    if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSocket2.getSession())) {
                        return sSLSocket2;
                    }
                    throw new IOException("сертификат релея не соответствует имени ".concat(str));
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        try {
                            sSLSocket.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    try {
                        socketCreateSocket.close();
                        throw th;
                    } catch (Throwable unused3) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                socketCreateSocket.close();
            } catch (Throwable unused4) {
            }
            throw th3;
        }
    }

    public final void c(InputStream inputStream, OutputStream outputStream, Socket socket, Socket socket2) {
        z11.P(gg0.i(new StringBuilder("nova-"), this.a, "-pipe"), new pf0(inputStream, outputStream, this, socket, socket2));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.uz0 d(java.lang.String r15, defpackage.cz r16) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.d(java.lang.String, cz):uz0");
    }

    public final void e(cz czVar) {
        synchronized (this.b) {
            f(czVar);
        }
    }

    public final void f(cz czVar) {
        ServerSocket serverSocket = this.c;
        nz0 nz0Var = this.d;
        this.c = null;
        this.d = null;
        this.e = "";
        this.f = null;
        if (serverSocket == null) {
            return;
        }
        try {
            serverSocket.close();
        } catch (Throwable unused) {
        }
        if (nz0Var != null) {
            nz0Var.interrupt();
        }
        czVar.h("Мост " + this.a + " остановлен.");
    }
}
