package defpackage;

import android.os.Build;
import com.kiberportal.lite.DiagnosticsActivity;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.XrayBridge;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class yo implements ry {
    public final /* synthetic */ int d;

    public /* synthetic */ yo(int i) {
        this.d = i;
    }

    @Override // defpackage.ry
    public final Object b() throws NoSuchAlgorithmException, KeyManagementException {
        int i = this.d;
        int i2 = 0;
        int i3 = 10;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        switch (i) {
            case 0:
                int i4 = DiagnosticsActivity.k;
                return "1.0.0 (155)";
            case 1:
                int i5 = DiagnosticsActivity.k;
                System.loadLibrary("gojni");
                return "ok";
            case 2:
                int i6 = DiagnosticsActivity.k;
                System.loadLibrary("tun2proxy_jni");
                return "ok";
            case 3:
                int i7 = DiagnosticsActivity.k;
                System.loadLibrary("novaxrayjni");
                return "ok";
            case 4:
                int i8 = DiagnosticsActivity.k;
                return Build.MANUFACTURER + ' ' + Build.MODEL + " / " + Build.DEVICE;
            case 5:
                int i9 = DiagnosticsActivity.k;
                StringBuilder sb = new StringBuilder();
                sb.append(Build.VERSION.RELEASE);
                sb.append(" (SDK ");
                return gg0.f(sb, Build.VERSION.SDK_INT, ')');
            case 6:
                int i10 = DiagnosticsActivity.k;
                String[] strArr = Build.SUPPORTED_ABIS;
                strArr.getClass();
                return o8.V(strArr, null, 62);
            case 7:
                int i11 = MainActivity.J1;
                se0 se0Var = new se0();
                se0Var.a(4L, timeUnit);
                se0Var.y = j31.b(4L, timeUnit);
                se0Var.w = j31.b(6L, timeUnit);
                return new te0(se0Var);
            case 8:
                int i12 = MainActivity.J1;
                return Executors.newCachedThreadPool(new y3(2));
            case 9:
                se0 se0Var2 = new se0();
                se0Var2.a(6L, timeUnit);
                se0Var2.y = j31.b(10L, timeUnit);
                se0Var2.w = j31.b(12L, timeUnit);
                se0Var2.f = true;
                return new te0(se0Var2);
            case 10:
                se0 se0Var3 = new se0();
                se0Var3.a(5L, timeUnit);
                se0Var3.y = j31.b(8L, timeUnit);
                se0Var3.w = j31.b(12L, timeUnit);
                return new te0(se0Var3);
            case 11:
                km0 km0Var = new km0();
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{km0Var}, new SecureRandom());
                se0 se0Var4 = new se0();
                SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                socketFactory.getClass();
                if (!socketFactory.equals(se0Var4.p) || km0Var != se0Var4.q) {
                    se0Var4.B = null;
                }
                se0Var4.p = socketFactory;
                ch0 ch0Var = ch0.a;
                se0Var4.v = ch0.a.b(km0Var);
                se0Var4.q = km0Var;
                jm0 jm0Var = new jm0();
                if (jm0Var != se0Var4.t) {
                    se0Var4.B = null;
                }
                se0Var4.t = jm0Var;
                se0Var4.a(6L, timeUnit);
                se0Var4.y = j31.b(12L, timeUnit);
                se0Var4.w = j31.b(15L, timeUnit);
                return new te0(se0Var4);
            case 12:
                return Executors.newCachedThreadPool(new y3(7));
            case 13:
                List list = mh0.a;
                ArrayList arrayList = new ArrayList(kg.h0(list, 10));
                for (Object obj : list) {
                    int i13 = i2 + 1;
                    if (i2 < 0) {
                        jg.g0();
                        throw null;
                    }
                    ug0 ug0Var = (ug0) obj;
                    arrayList.add(new zm0(((String) ug0Var.d) + ':' + ((Number) ug0Var.e).intValue(), new wz0(c40.k("proton-relay-", i2))));
                    i2 = i13;
                }
                return arrayList;
            case 14:
                se0 se0Var5 = new se0();
                se0Var5.a(15L, timeUnit);
                se0Var5.y = j31.b(30L, timeUnit);
                TimeUnit timeUnit2 = TimeUnit.MINUTES;
                timeUnit2.getClass();
                se0Var5.w = j31.b(3L, timeUnit2);
                se0Var5.h = true;
                return new te0(se0Var5);
            case 15:
                XrayBridge xrayBridge = XrayBridge.a;
                return Executors.newSingleThreadExecutor(new y3(i3));
            case 16:
                XrayBridge.c();
                return r21.a;
            default:
                return XrayBridge.a();
        }
    }
}
