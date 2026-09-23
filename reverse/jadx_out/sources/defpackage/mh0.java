package defpackage;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class mh0 {
    public static final List a = jg.c0(new ug0("relay.nova-app.eu", 8443), new ug0("relay.nova-app.eu", 2053));
    public static final Object b = new Object();
    public static volatile Context c;

    public static void a() throws JSONException {
        JSONObject jSONObjectG = g();
        if (jSONObjectG == null || !jSONObjectG.optBoolean("outdated")) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("outdated", false).put("at", System.currentTimeMillis());
        jSONObjectPut.getClass();
        h(jSONObjectPut);
        z80 z80Var = z80.a;
        z80.c("Релей: ключ снова принят, сообщение об устаревшей версии снято.");
    }

    public static String b(int i) {
        ug0 ug0Var = (ug0) ig.u0(a, i);
        if (ug0Var == null) {
            return "?";
        }
        return ((String) ug0Var.d) + ':' + ((Number) ug0Var.e).intValue();
    }

    public static boolean c() {
        return pw0.L0("PkZoJVMNlwnnmDWXobQbTVGPDCT53yeH").toString().length() > 0 && e().length() > 0;
    }

    public static boolean d() {
        JSONObject jSONObjectG = g();
        return jSONObjectG != null && jSONObjectG.optBoolean("outdated");
    }

    public static String e() {
        return pw0.L0("nova-android-155").toString();
    }

    public static boolean f(lq0 lq0Var, String str) throws JSONException {
        String strE;
        String string;
        lq0Var.getClass();
        boolean z = false;
        if (lq0Var.g != 407 || (strE = lq0.e(lq0Var, "X-Киберпортал-Relay-Reason")) == null || (string = pw0.L0(strE).toString()) == null || !string.equalsIgnoreCase("outdated-client")) {
            return false;
        }
        String strE2 = lq0.e(lq0Var, "X-Киберпортал-Relay-Current");
        String string2 = strE2 != null ? pw0.L0(strE2).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        JSONObject jSONObjectG = g();
        if (jSONObjectG != null && jSONObjectG.optBoolean("outdated")) {
            z = true;
        }
        JSONObject jSONObjectPut = new JSONObject().put("outdated", true).put("key_id", e()).put("server_current", string2).put("source", str).put("at", System.currentTimeMillis());
        jSONObjectPut.getClass();
        h(jSONObjectPut);
        if (!z) {
            z80 z80Var = z80.a;
            StringBuilder sbK = gg0.k("Релей: ключ этой сборки погашен сервером (", str, ", ключ ");
            sbK.append(e());
            c40.q(sbK, string2.length() > 0 ? ", актуальная версия ".concat(string2) : "", "). Регистрация через наш relay доступна только для последней версии приложения, обновите его и повторите попытку.");
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(2:57|11)|15|(1:17)|18|(9:20|(1:23)|(0)|53|43|47|(1:50)|51|52)|55|26|(1:28)(1:29)|(1:31)(1:35)|37|(1:39)|40) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        r0 = new defpackage.rq0(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        if (r0 == null) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject g() {
        /*
            android.content.Context r0 = defpackage.mh0.c
            r1 = 0
            if (r0 == 0) goto L19
            java.io.File r0 = r0.getFilesDir()
            if (r0 != 0) goto Lc
            goto L19
        Lc:
            android.util.AtomicFile r2 = new android.util.AtomicFile
            java.io.File r3 = new java.io.File
            java.lang.String r4 = "relay_state.json"
            r3.<init>(r0, r4)
            r2.<init>(r3)
            goto L1a
        L19:
            r2 = r1
        L1a:
            if (r2 != 0) goto L1e
            goto L8b
        L1e:
            java.io.File r0 = r2.getBaseFile()     // Catch: java.lang.Throwable -> L2c
            r0.getClass()     // Catch: java.lang.Throwable -> L2c
            java.nio.charset.Charset r3 = defpackage.rd.a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = defpackage.rv.i0(r0, r3)     // Catch: java.lang.Throwable -> L2c
            goto L33
        L2c:
            r0 = move-exception
            rq0 r3 = new rq0
            r3.<init>(r0)
            r0 = r3
        L33:
            boolean r3 = r0 instanceof defpackage.rq0
            if (r3 == 0) goto L39
            r0 = r1
        L39:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L48
            boolean r3 = defpackage.pw0.s0(r0)
            if (r3 != 0) goto L44
            goto L45
        L44:
            r0 = r1
        L45:
            if (r0 == 0) goto L48
            goto L8c
        L48:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L77
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r3.<init>()     // Catch: java.lang.Throwable -> L77
            java.io.File r2 = r2.getBaseFile()     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = r2.getPath()     // Catch: java.lang.Throwable -> L77
            r3.append(r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = ".bak"
            r3.append(r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L77
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L77
            boolean r2 = r0.exists()     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L6d
            goto L6e
        L6d:
            r0 = r1
        L6e:
            if (r0 == 0) goto L79
            java.nio.charset.Charset r2 = defpackage.rd.a     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = defpackage.rv.i0(r0, r2)     // Catch: java.lang.Throwable -> L77
            goto L81
        L77:
            r0 = move-exception
            goto L7b
        L79:
            r0 = r1
            goto L81
        L7b:
            rq0 r2 = new rq0
            r2.<init>(r0)
            r0 = r2
        L81:
            boolean r2 = r0 instanceof defpackage.rq0
            if (r2 == 0) goto L87
            r0 = r1
        L87:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L8c
        L8b:
            return r1
        L8c:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L92
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L92
            goto L98
        L92:
            r0 = move-exception
            rq0 r2 = new rq0
            r2.<init>(r0)
        L98:
            boolean r0 = r2 instanceof defpackage.rq0
            if (r0 == 0) goto L9d
            goto L9e
        L9d:
            r1 = r2
        L9e:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh0.g():org.json.JSONObject");
    }

    public static void h(JSONObject jSONObject) {
        File filesDir;
        Context context = c;
        FileOutputStream fileOutputStreamStartWrite = null;
        AtomicFile atomicFile = (context == null || (filesDir = context.getFilesDir()) == null) ? null : new AtomicFile(new File(filesDir, "relay_state.json"));
        if (atomicFile == null) {
            return;
        }
        synchronized (b) {
            try {
                fileOutputStreamStartWrite = atomicFile.startWrite();
                String string = jSONObject.toString();
                string.getClass();
                byte[] bytes = string.getBytes(rd.a);
                bytes.getClass();
                fileOutputStreamStartWrite.write(bytes);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e) {
                if (fileOutputStreamStartWrite != null) {
                    try {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                    } catch (Throwable unused) {
                    }
                }
                z80 z80Var = z80.a;
                z80.c("Релей: состояние не записалось — " + e.getMessage());
            }
        }
    }
}
