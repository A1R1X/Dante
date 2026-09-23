package defpackage;

import android.content.Context;
import android.util.AtomicFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u70 {
    public static final u70 a = new u70();
    public static final t70 b;
    public static volatile t70 c;
    public static volatile boolean d;
    public static volatile long e;

    static {
        t70 t70Var = new t70(1L, true, true, true, true, "EU", bu.d, "", "", "", "", "", false, true);
        b = t70Var;
        new AtomicBoolean(false);
        c = t70Var;
    }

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

    public static t70 b(String str) throws JSONException {
        Map mapB;
        String strN;
        String strOptString;
        String string;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("deck");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObject;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("channels");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("opera");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("labels");
            if (jSONObjectOptJSONObject3 != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("eu");
                if (jSONArrayOptJSONArray != null) {
                    jSONObject2.put("EU", jSONArrayOptJSONArray);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("am");
                if (jSONArrayOptJSONArray2 != null) {
                    jSONObject2.put("AM", jSONArrayOptJSONArray2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("as");
                if (jSONArrayOptJSONArray3 != null) {
                    jSONObject2.put("AS", jSONArrayOptJSONArray3);
                }
                ArrayList arrayList = rf0.a;
                String string2 = new JSONObject().put("regions", jSONObject2).toString();
                string2.getClass();
                mapB = rf0.b(string2);
            } else {
                mapB = bu.d;
            }
            Map mapB2 = !mapB.isEmpty() ? mapB : rf0.b(str);
            if (jSONObjectOptJSONObject3 == null || (strOptString = jSONObjectOptJSONObject3.optString("defaultRegion")) == null || (string = pw0.L0(strOptString).toString()) == null) {
                strN = null;
            } else {
                Locale locale = Locale.US;
                strN = c40.n(locale, string, locale);
            }
            if (strN == null) {
                strN = "";
            }
            String str2 = (strN.equals("AM") || strN.equals("US")) ? "AM" : "EU";
            long jOptLong = jSONObjectOptJSONObject.has("revision") ? jSONObjectOptJSONObject.optLong("revision", 1L) : jSONObject.has("revision") ? jSONObject.optLong("revision", 1L) : 1L;
            long j = jOptLong < 1 ? 1L : jOptLong;
            boolean zOptBoolean = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("warp", true) : true;
            boolean zOptBoolean2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("masque", true) : true;
            boolean zOptBoolean3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("connect", true) : true;
            boolean zOptBoolean4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("gate", true) : true;
            String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("idle") : null;
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strJ0 = pw0.J0(pw0.L0(strOptString2).toString(), 48);
            String strOptString3 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("connecting") : null;
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strJ02 = pw0.J0(pw0.L0(strOptString3).toString(), 48);
            String strOptString4 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("connected") : null;
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            String strJ03 = pw0.J0(pw0.L0(strOptString4).toString(), 48);
            String strOptString5 = jSONObjectOptJSONObject.optString("banner");
            if (strOptString5 == null) {
                strOptString5 = "";
            }
            String strJ04 = pw0.J0(pw0.L0(strOptString5).toString(), 180);
            String strOptString6 = jSONObjectOptJSONObject.optString("notice");
            return new t70(j, zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, str2, mapB2, strJ0, strJ02, strJ03, strJ04, pw0.J0(pw0.L0(strOptString6 != null ? strOptString6 : "").toString(), 180), jSONObjectOptJSONObject.optBoolean("maintenance", false), jSONObjectOptJSONObject.optBoolean("backgroundIssuance", true));
        } catch (Exception unused) {
            return b;
        }
    }

    public static void c(Context context, t70 t70Var) throws Exception {
        AtomicFile atomicFile = new AtomicFile(new File(context.getApplicationContext().getFilesDir(), "lite_remote_deck.json"));
        JSONObject jSONObjectPut = new JSONObject().put("revision", t70Var.a).put("channels", new JSONObject().put("warp", t70Var.b).put("masque", t70Var.c).put("connect", t70Var.d).put("gate", t70Var.e));
        JSONObject jSONObjectPut2 = new JSONObject().put("defaultRegion", t70Var.f);
        Map map = t70Var.g;
        List list = (List) map.get("EU");
        List list2 = au.d;
        if (list == null) {
            list = list2;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("eu", new JSONArray((Collection) list));
        List list3 = (List) map.get("AM");
        if (list3 == null) {
            list3 = list2;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("am", new JSONArray((Collection) list3));
        List list4 = (List) map.get("AS");
        if (list4 != null) {
            list2 = list4;
        }
        JSONObject jSONObjectPut5 = jSONObjectPut.put("opera", jSONObjectPut4.put("as", new JSONArray((Collection) list2))).put("labels", new JSONObject().put("idle", t70Var.h).put("connecting", t70Var.i).put("connected", t70Var.j)).put("banner", t70Var.k).put("notice", t70Var.l).put("maintenance", t70Var.m).put("backgroundIssuance", t70Var.n);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            String string = jSONObjectPut5.toString();
            string.getClass();
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = string.getBytes(charset);
            bytes.getClass();
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e2) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0111, code lost:
    
        r12.h("Пульт Lite недоступен (" + r3 + "). Каналы — как в последнем снимке.");
        defpackage.u70.e = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012d, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean d(android.content.Context r10, defpackage.tf r11, defpackage.j11 r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u70.d(android.content.Context, tf, j11):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [rq0] */
    public final t70 e(Context context) {
        t70 rq0Var;
        context.getClass();
        if (d) {
            return c;
        }
        synchronized (this) {
            if (d) {
                return c;
            }
            File file = new File(context.getApplicationContext().getFilesDir(), "lite_remote_deck.json");
            t70 t70Var = null;
            if (file.isFile()) {
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    charset.getClass();
                    rq0Var = b(rv.i0(file, charset));
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (!(rq0Var instanceof rq0)) {
                    t70Var = rq0Var;
                }
                t70Var = t70Var;
            }
            if (t70Var == null) {
                t70Var = b;
            }
            c = t70Var;
            d = true;
            return c;
        }
    }
}
