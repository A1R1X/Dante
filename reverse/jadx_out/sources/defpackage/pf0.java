package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf0 implements ry {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ InputStream e;
    public final /* synthetic */ OutputStream f;
    public final /* synthetic */ Socket g;
    public final /* synthetic */ Socket h;

    public /* synthetic */ pf0(InputStream inputStream, OutputStream outputStream, wz0 wz0Var, Socket socket, Socket socket2) {
        this.e = inputStream;
        this.f = outputStream;
        this.g = socket;
        this.h = socket2;
    }

    @Override // defpackage.ry
    public final Object b() {
        int i = this.d;
        r21 r21Var = r21.a;
        Socket socket = this.h;
        Socket socket2 = this.g;
        OutputStream outputStream = this.f;
        InputStream inputStream = this.e;
        switch (i) {
            case 0:
                byte[] bArr = new byte[16384];
                while (true) {
                    try {
                        int i2 = inputStream.read(bArr);
                        if (i2 >= 0) {
                            outputStream.write(bArr, 0, i2);
                            outputStream.flush();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        try {
                            socket2.close();
                        } catch (Throwable unused2) {
                        }
                        try {
                            socket.close();
                            throw th;
                        } catch (Throwable unused3) {
                            throw th;
                        }
                    }
                    try {
                        socket2.close();
                    } catch (Throwable unused4) {
                    }
                    try {
                        socket.close();
                    } catch (Throwable unused5) {
                    }
                    return r21Var;
                }
            default:
                byte[] bArr2 = new byte[16384];
                while (true) {
                    try {
                        int i3 = inputStream.read(bArr2);
                        if (i3 >= 0) {
                            outputStream.write(bArr2, 0, i3);
                            outputStream.flush();
                        }
                    } catch (Exception unused6) {
                    } catch (Throwable th2) {
                        try {
                            socket2.close();
                        } catch (Throwable unused7) {
                        }
                        try {
                            socket.close();
                            throw th2;
                        } catch (Throwable unused8) {
                            throw th2;
                        }
                    }
                    try {
                        socket2.close();
                    } catch (Throwable unused9) {
                    }
                    try {
                        socket.close();
                    } catch (Throwable unused10) {
                    }
                    return r21Var;
                }
        }
    }

    public /* synthetic */ pf0(InputStream inputStream, OutputStream outputStream, Socket socket, Socket socket2) {
        this.e = inputStream;
        this.f = outputStream;
        this.g = socket;
        this.h = socket2;
    }
}
