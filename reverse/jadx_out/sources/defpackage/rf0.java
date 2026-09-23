package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class rf0 {
    public static final ArrayList a = lh0.a;
    public static final Set b = qs0.V("EU", "AM", "AS");
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static String a(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        uRLConnectionOpenConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            httpURLConnection.setConnectTimeout(2500);
            httpURLConnection.setReadTimeout(2500);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("User-Agent", "KiberportalAndroid/1.0.0");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                throw new IllegalStateException("HTTP " + responseCode);
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, rd.a), 8192);
            try {
                String strI = nf0.I(bufferedReader);
                bufferedReader.close();
                return strI;
            } finally {
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r1 == null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map b(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf0.b(java.lang.String):java.util.Map");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009d, code lost:
    
        r14.h("Лента адресов Opera недоступна (" + r5 + "). Работаем на своём кэше и discover.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b3, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(defpackage.tf r13, defpackage.cz r14) {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            ye r2 = new ye
            r3 = 1
            r2.<init>(r3, r0)
            r13.J(r2)
            java.util.ArrayList r2 = defpackage.rf0.a
            int r4 = r2.size()
            java.lang.String r5 = "нет ответа"
            r6 = 0
            r7 = r6
        L17:
            if (r7 >= r4) goto L9d
            java.lang.Object r8 = r2.get(r7)
            int r7 = r7 + 1
            java.lang.String r8 = (java.lang.String) r8
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r0
            r11 = 6000(0x1770, double:2.9644E-320)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 <= 0) goto L32
            java.lang.String r13 = "Лента адресов Opera: бюджет опроса исчерпан, оставшиеся адреса не пробуем."
            r14.h(r13)
            goto L9d
        L32:
            java.lang.String r5 = a(r8)     // Catch: java.lang.Exception -> L7a
            java.util.Map r5 = b(r5)
            boolean r9 = r5.isEmpty()
            if (r9 == 0) goto L43
            java.lang.String r5 = "файл получен, но списка адресов в нём нет"
            goto L17
        L43:
            java.util.Set r0 = r5.entrySet()
            s70 r1 = new s70
            r1.<init>(r13, r3)
            r2 = 30
            java.lang.String r4 = "; "
            java.lang.String r0 = defpackage.ig.x0(r0, r4, r1, r2)
            long r1 = java.lang.System.currentTimeMillis()
            ye r4 = new ye
            r4.<init>(r6, r1)
            r13.J(r4)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "Лента адресов Opera получена из "
            r13.<init>(r1)
            r13.append(r8)
            java.lang.String r1 = ". "
            r13.append(r1)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            r14.h(r13)
            return r3
        L7a:
            r5 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.Class r9 = r5.getClass()
            java.lang.String r9 = r9.getSimpleName()
            r8.append(r9)
            java.lang.String r9 = ": "
            r8.append(r9)
            java.lang.String r5 = r5.getMessage()
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            goto L17
        L9d:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Лента адресов Opera недоступна ("
            r13.<init>(r0)
            r13.append(r5)
            java.lang.String r0 = "). Работаем на своём кэше и discover."
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            r14.h(r13)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf0.c(tf, cz):boolean");
    }

    public static void d(tf tfVar, boolean z, n nVar) {
        if (e(tfVar, z)) {
            if (!z) {
                c(tfVar, nVar);
            } else if (c.compareAndSet(false, true)) {
                z11.P("nova-opera-feed", new wz(tfVar, 3, nVar));
            }
        }
    }

    public static boolean e(tf tfVar, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jO3 = tfVar.o3("opera_endpoint_feed_attempt_at");
        boolean z2 = false;
        if (jCurrentTimeMillis - 900000 <= jO3 && jO3 <= jCurrentTimeMillis) {
            return false;
        }
        if (!z) {
            return true;
        }
        long jO32 = tfVar.o3("opera_endpoint_feed_synced_at");
        if (jCurrentTimeMillis - 10800000 <= jO32 && jO32 <= jCurrentTimeMillis) {
            z2 = true;
        }
        return !z2;
    }
}
