package defpackage;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class k11 {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static boolean a(List list) {
        Object rq0Var;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                return false;
            }
            try {
                URLConnection uRLConnectionOpenConnection = new URL((String) it.next()).openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setConnectTimeout(2500);
                    httpURLConnection.setReadTimeout(2500);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestProperty("User-Agent", "KiberportalAndroid");
                    boolean z = httpURLConnection.getResponseCode() == 200;
                    httpURLConnection.disconnect();
                    rq0Var = Boolean.valueOf(z);
                } catch (Throwable th) {
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Throwable th2) {
                rq0Var = new rq0(th2);
            }
            Object obj = Boolean.FALSE;
            if (rq0Var instanceof rq0) {
                rq0Var = obj;
            }
        } while (!((Boolean) rq0Var).booleanValue());
        return true;
    }
}
