package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.lifecycle.a;
import androidx.work.impl.WorkDatabase_Impl;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import kiberportal.Kiberportal;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ga1 {
    public static volatile ga1 d = null;
    public static final Object e = new Object();
    public static volatile boolean f = true;
    public Object a;
    public Object b;
    public Object c;

    public ga1(Runnable runnable) {
        this.b = new CopyOnWriteArrayList();
        this.c = new HashMap();
        this.a = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x02fb, code lost:
    
        r31.H(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02fe, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0365 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.g71 B(defpackage.ga1 r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, defpackage.f71 r36, defpackage.ip0 r37, defpackage.cz r38, defpackage.c31 r39, int r40, java.lang.String r41, java.lang.String r42, long r43, java.lang.String r45, int r46) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga1.B(ga1, java.lang.String, java.lang.String, java.lang.String, java.lang.String, f71, ip0, cz, c31, int, java.lang.String, java.lang.String, long, java.lang.String, int):g71");
    }

    public static /* synthetic */ g71 C(ga1 ga1Var, cz czVar, int i) {
        if ((i & 1) != 0) {
            czVar = new gj0(27);
        }
        return ga1Var.A(czVar, 0);
    }

    public static final void D(hp0 hp0Var, tf tfVar, f71 f71Var, long j, boolean z) throws JSONException {
        jf jfVarA;
        if (hp0Var.d) {
            return;
        }
        hp0Var.d = true;
        String str = f71Var.a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, string, locale);
        if (pw0.s0(strJ)) {
            return;
        }
        String strB4 = tf.b4(strJ);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        jf jfVarF3 = tfVar.F3(strB4);
        int i = jfVarF3.a;
        if (z) {
            jfVarA = jf.a(jfVarF3, i + 1, jfVarF3.b + 1, 0, 0, tf.T(jfVarF3.e, jCurrentTimeMillis), jCurrentTimeMillis2, 0L, 68);
        } else {
            int i2 = i + 1;
            int i3 = jfVarF3.c + 1;
            int i4 = jfVarF3.d + 1;
            jfVarA = jf.a(jfVarF3, i2, 0, i3, i4 > 8 ? 8 : i4, 0.0d, 0L, jCurrentTimeMillis2, 50);
        }
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("attempts", jfVarA.a);
        jSONObject.put("successes", jfVarA.b);
        jSONObject.put("failures", jfVarA.c);
        jSONObject.put("consecutive_failures", jfVarA.d);
        jSONObject.put("avg_success_ms", jfVarA.e);
        jSONObject.put("last_success_at", jfVarA.f);
        jSONObject.put("last_failure_at", jfVarA.g);
        String string2 = jSONObject.toString();
        string2.getClass();
        editorEdit.putString(strB4, string2).commit();
    }

    public static final void E(ip0 ip0Var, cz czVar, ga1 ga1Var, int i, String str) {
        if (i > ip0Var.d) {
            ip0Var.d = i;
            czVar.h(Integer.valueOf(i));
        }
        if (str == null || pw0.s0(str)) {
            return;
        }
        ((cz) ga1Var.b).h(str);
    }

    public static g71 G(ga1 ga1Var) throws JSONException {
        ry ryVar = (ry) ga1Var.c;
        if (!((Boolean) ryVar.b()).booleanValue()) {
            ug0 ug0VarM = m();
            String str = (String) ug0VarM.d;
            String str2 = (String) ug0VarM.e;
            String languageTag = Locale.getDefault().toLanguageTag();
            if (pw0.s0(languageTag)) {
                languageTag = "en-US";
            }
            String str3 = Build.MODEL;
            String string = str3 != null ? pw0.L0(str3).toString() : null;
            if (string == null || pw0.s0(string)) {
                string = null;
            }
            if (string == null) {
                string = "Android";
            }
            String strB = b(str2, e(), languageTag, string);
            se0 se0Var = new se0();
            se0Var.b(Proxy.NO_PROXY);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            se0Var.a(9L, timeUnit);
            se0Var.y = j31.b(25L, timeUnit);
            se0Var.w = j31.b(25L, timeUnit);
            se0Var.f = false;
            try {
                String strK = k(new te0(se0Var), strB);
                if (!((Boolean) ryVar.b()).booleanValue()) {
                    return ga1Var.w(strK, str, str2, "через туннель");
                }
            } catch (Exception e2) {
                ((cz) ga1Var.b).h("Регистрация через туннель не удалась: " + e2.getMessage());
                return null;
            }
        }
        return null;
    }

    public static String b(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        jSONObject.put("install_id", "");
        jSONObject.put("fcm_token", "");
        jSONObject.put("tos", str2);
        jSONObject.put("model", str4);
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        jSONObject.put("serial_number", o8.U(bArr, "", new gj0(29)));
        jSONObject.put("os_version", "");
        jSONObject.put("key_type", "curve25519");
        jSONObject.put("tunnel_type", "wireguard");
        jSONObject.put("locale", str3);
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public static List c(List list, b71 b71Var) {
        List listU = u(list);
        int iOrdinal = b71Var.ordinal();
        if (iOrdinal == 0) {
            return listU;
        }
        if (iOrdinal == 1) {
            if (listU.size() <= 1) {
                return ig.M0(listU);
            }
            List listN0 = ig.N0(listU);
            Collections.reverse(listN0);
            return listN0;
        }
        if (iOrdinal == 2) {
            List listC0 = jg.c0("EU", "AM");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC0) {
                if (listU.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listU) {
                String str = (String) obj2;
                if (!a40.a(str, "EU") && !a40.a(str, "AM")) {
                    arrayList2.add(obj2);
                }
            }
            return ig.M0(ig.O0(ig.C0(arrayList, arrayList2)));
        }
        if (iOrdinal != 3) {
            s7.s();
            return null;
        }
        List listC02 = jg.c0("AM", "EU");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listC02) {
            if (listU.contains((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listU) {
            String str2 = (String) obj4;
            if (!a40.a(str2, "EU") && !a40.a(str2, "AM")) {
                arrayList4.add(obj4);
            }
        }
        return ig.M0(ig.O0(ig.C0(arrayList3, arrayList4)));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015c A[LOOP:0: B:65:0x0156->B:67:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b A[LOOP:1: B:69:0x0179->B:70:0x017b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0220 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0221 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List d(defpackage.tf r44, java.util.List r45, boolean r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga1.d(tf, java.util.List, boolean, boolean):java.util.List");
    }

    public static String e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        str.getClass();
        return str;
    }

    public static boolean g(Editable editable, KeyEvent keyEvent, boolean z) {
        h21[] h21VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (h21VarArr = (h21[]) editable.getSpans(selectionStart, selectionEnd, h21.class)) != null && h21VarArr.length > 0) {
                for (h21 h21Var : h21VarArr) {
                    int spanStart = editable.getSpanStart(h21Var);
                    int spanEnd = editable.getSpanEnd(h21Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String k(te0 te0Var, String str) {
        yh yhVar = new yh(4);
        yhVar.g("https://api.cloudflareclient.com/v0a4471/reg");
        Pattern pattern = pb0.c;
        yhVar.e("POST", a40.l(str, z30.t("application/json; charset=UTF-8")));
        yhVar.d("Content-Type", "application/json; charset=UTF-8");
        yhVar.d("Accept", "application/json");
        yhVar.d("Accept-Encoding", "identity");
        yhVar.d("User-Agent", "WARP for Android");
        yhVar.d("CF-Client-Version", "a-6.35-4471");
        yhVar.d("Connection", "Keep-Alive");
        lq0 lq0VarD = new xn0(te0Var, yhVar.b()).d();
        int i = lq0VarD.g;
        try {
            oq0 oq0Var = lq0VarD.j;
            String strL = oq0Var != null ? oq0Var.l() : null;
            if (strL == null) {
                strL = "";
            }
            if (i == 200) {
                if (pw0.s0(strL)) {
                    throw new IllegalStateException("Empty registration response body");
                }
                lq0VarD.close();
                return strL;
            }
            throw new IllegalStateException("HTTP " + i + ": " + pw0.J0(strL, 160));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nf0.h(lq0VarD, th);
                throw th2;
            }
        }
    }

    public static byte[] l(byte[] bArr) {
        int length = bArr.length - 33;
        for (int i = 0; i < length; i++) {
            if (bArr[i] == 4 && bArr[i + 1] == 32) {
                return o8.P(bArr, i + 2, i + 34);
            }
        }
        return o8.P(bArr, bArr.length - 32, bArr.length);
    }

    public static ug0 m() {
        try {
            KeyPair keyPairGenerateKeyPair = KeyPairGenerator.getInstance("X25519").generateKeyPair();
            byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
            encoded.getClass();
            byte[] bArrL = l(encoded);
            byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
            encoded2.getClass();
            return new ug0(Base64.encodeToString(bArrL, 2), Base64.encodeToString(o8.P(encoded2, encoded2.length - 32, encoded2.length), 2));
        } catch (Exception e2) {
            Log.d("WarpClient", "X25519 direct not available: " + e2.getMessage());
            try {
                KeyPair keyPairGenerateKeyPair2 = KeyPairGenerator.getInstance("XDH").generateKeyPair();
                byte[] encoded3 = keyPairGenerateKeyPair2.getPrivate().getEncoded();
                encoded3.getClass();
                byte[] bArrL2 = l(encoded3);
                byte[] encoded4 = keyPairGenerateKeyPair2.getPublic().getEncoded();
                encoded4.getClass();
                return new ug0(Base64.encodeToString(bArrL2, 2), Base64.encodeToString(o8.P(encoded4, encoded4.length - 32, encoded4.length), 2));
            } catch (Exception e3) {
                Log.d("WarpClient", "XDH default not available: " + e3.getMessage());
                byte[] bArr = new byte[32];
                byte[] bArr2 = new byte[32];
                new SecureRandom().nextBytes(bArr);
                bArr[0] = (byte) (bArr[0] & 248);
                byte b = (byte) (bArr[31] & 127);
                bArr[31] = b;
                bArr[31] = (byte) (b | 64);
                wa.u(bArr, bArr2);
                return new ug0(Base64.encodeToString(bArr, 2), Base64.encodeToString(bArr2, 2));
            }
        }
    }

    public static ga1 r(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        ga1 ga1Var = new ga1();
                        ga1Var.c = context.getApplicationContext();
                        ga1Var.b = new HashSet();
                        ga1Var.a = new HashMap();
                        d = ga1Var;
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public static List u(List list) {
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = pw0.L0((String) it.next()).toString();
            Locale locale = Locale.US;
            locale.getClass();
            String upperCase = string.toUpperCase(locale);
            upperCase.getClass();
            arrayList.add(upperCase);
        }
        ArrayList arrayList2 = new ArrayList(kg.h0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = "AM";
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            if (!a40.a(str2, "US")) {
                str = str2;
            }
            arrayList2.add(str);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String str3 = (String) obj2;
            if (a40.a(str3, "EU") || a40.a(str3, "AM")) {
                arrayList3.add(obj2);
            }
        }
        List listM0 = ig.M0(ig.O0(arrayList3));
        return listM0.isEmpty() ? jg.c0("EU", "AM") : listM0;
    }

    public static ga1 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new ga1(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07af A[Catch: all -> 0x07d4, Exception -> 0x07d7, TryCatch #46 {Exception -> 0x07d7, all -> 0x07d4, blocks: (B:319:0x07a3, B:321:0x07af, B:323:0x07bc), top: B:435:0x07a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x07ee A[Catch: all -> 0x0804, Exception -> 0x0807, TRY_LEAVE, TryCatch #24 {Exception -> 0x0807, blocks: (B:333:0x07e0, B:335:0x07ee), top: B:399:0x07e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x05bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:448:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:449:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d5 A[Catch: all -> 0x082c, Exception -> 0x0833, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x082c, blocks: (B:7:0x006b, B:10:0x007b, B:21:0x00c3, B:32:0x00e6, B:39:0x0135, B:41:0x013b, B:43:0x0148, B:45:0x014e, B:47:0x0156, B:58:0x017b, B:60:0x019d, B:67:0x01d5, B:38:0x012f), top: B:376:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x026f  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.g71 A(defpackage.cz r81, int r82) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga1.A(cz, int):g71");
    }

    public void H(String str) {
        if (f) {
            if (str == null) {
                str = "";
            }
            try {
                Kiberportal.setTrafficCamouflageHost(str);
            } catch (Throwable th) {
                f = false;
                ((cz) this.b).h("Optional JNI setTrafficCamouflageHost недоступен для registration path: " + th.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.e71 I(java.lang.String r37, java.lang.String r38, java.lang.String r39, java.util.List r40, java.lang.String r41, defpackage.te0 r42, long r43, int r45, java.lang.Integer r46, defpackage.wf0 r47, boolean r48, int r49, defpackage.hz r50) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga1.I(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, te0, long, int, java.lang.Integer, wf0, boolean, int, hz):e71");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Throwable] */
    public g71 J(String str, String str2, String str3) {
        g71 g71Var;
        cz czVar = (cz) this.b;
        g71 g71Var2 = null;
        if (!mh0.c()) {
            czVar.h("Релей API не настроен — регистрация Cloudflare через него пропущена.");
            return null;
        }
        if (mh0.d()) {
            czVar.h("Релей API: Регистрация через наш relay доступна только для последней версии приложения, обновите его и повторите попытку.");
            return null;
        }
        wz0 wz0Var = new wz0("warp-relay");
        String strE = mh0.e();
        String string = pw0.L0("PkZoJVMNlwnnmDWXobQbTVGPDCT53yeH").toString();
        Charset charset = StandardCharsets.ISO_8859_1;
        charset.getClass();
        strE.getClass();
        string.getClass();
        byte[] bytes = (strE + ':' + string).getBytes(charset);
        bytes.getClass();
        String strConcat = "Basic ".concat(new rb(bytes).a());
        try {
            int i = 0;
            for (Object obj : mh0.a) {
                int i2 = i + 1;
                if (i < 0) {
                    ?? r16 = g71Var2;
                    jg.g0();
                    throw r16;
                }
                ug0 ug0Var = (ug0) obj;
                String str4 = (String) ug0Var.d;
                int iIntValue = ((Number) ug0Var.e).intValue();
                if (((Boolean) ((ry) this.c).b()).booleanValue()) {
                    wz0Var.e(czVar);
                    return g71Var2;
                }
                uz0 uz0VarD = wz0Var.d("https://" + str4 + ':' + iIntValue, czVar);
                if (uz0VarD == null) {
                    czVar.h("Релей " + mh0.b(i) + ": мост не поднялся, пробуем следующий.");
                    g71Var = g71Var2;
                } else {
                    se0 se0Var = new se0();
                    g71Var = g71Var2;
                    se0Var.b(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", uz0VarD.a)));
                    se0Var.c(new n01(strConcat, 1));
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    se0Var.a(8L, timeUnit);
                    se0Var.y = j31.b(20L, timeUnit);
                    se0Var.w = j31.b(30L, timeUnit);
                    try {
                        String strK = k(new te0(se0Var), str);
                        mh0.a();
                        czVar.h("Регистрация Cloudflare прошла через релей " + mh0.b(i) + '.');
                        try {
                            g71 g71VarW = w(strK, str2, str3, "nova-relay-" + mh0.b(i));
                            wz0Var.e(czVar);
                            return g71VarW;
                        } catch (Exception e2) {
                            e = e2;
                            if (mh0.d()) {
                                czVar.h("Релей API: Регистрация через наш relay доступна только для последней версии приложения, обновите его и повторите попытку.");
                                wz0Var.e(czVar);
                                return g71Var;
                            }
                            czVar.h("Релей " + mh0.b(i) + ": регистрация не прошла — " + e.getMessage());
                            i = i2;
                            g71Var2 = g71Var;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
                i = i2;
                g71Var2 = g71Var;
            }
            g71 g71Var3 = g71Var2;
            try {
                wz0Var.e(czVar);
            } catch (Throwable unused) {
            }
            return g71Var3;
        } catch (Throwable th) {
            try {
                wz0Var.e(czVar);
            } catch (Throwable unused2) {
            }
            throw th;
        }
    }

    public te0 a(boolean z) {
        se0 se0Var = new se0();
        Proxy.Type type = Proxy.Type.HTTP;
        Object obj = dg0.a;
        se0Var.b(new Proxy(type, dg0.s((Context) this.a)));
        long j = z ? 8L : 6L;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        se0Var.a(j, timeUnit);
        se0Var.y = j31.b(z ? 18L : 12L, timeUnit);
        se0Var.w = j31.b(z ? 24L : 16L, timeUnit);
        return new te0(se0Var);
    }

    public void f(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.b;
        py pyVarA = ux0Var.a();
        pyVarA.r(str, 1);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public void h(Bundle bundle) throws ClassNotFoundException {
        HashSet hashSet = (HashSet) this.b;
        String string = ((Context) this.c).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (l30.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    i((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new eh(e2);
            }
        }
    }

    public Object i(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.a;
        if (ym.w()) {
            try {
                Trace.beginSection(ym.O(cls.getSimpleName()));
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                l30 l30Var = (l30) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = l30Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            i(cls2, hashSet);
                        }
                    }
                }
                objB = l30Var.b((Context) this.c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th) {
                throw new eh(th);
            }
        }
        return objB;
    }

    public String j(String str, String str2, long j, String str3) throws Exception {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new y3(9));
        try {
            try {
                try {
                    return (String) executorServiceNewSingleThreadExecutor.submit(new ki0(str, str2, str3, 3)).get(j, TimeUnit.SECONDS);
                } catch (Throwable unused) {
                    ((cz) this.b).h("Прямая obfuscated registration слишком долго не отвечает. Переходим к proxy fallback...");
                    return null;
                }
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                Exception exc = cause instanceof Exception ? (Exception) cause : null;
                if (exc != null) {
                    throw exc;
                }
                throw new Exception(e2.getCause());
            } catch (TimeoutException unused2) {
                Thread thread = new Thread(new h90(1), "PortalCancelRegisterWarp");
                thread.setDaemon(true);
                thread.start();
                ((cz) this.b).h("Прямая obfuscated registration слишком долго не отвечает. Переходим к proxy fallback...");
                return null;
            }
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public ColorStateList n(int i) {
        int resourceId;
        ColorStateList colorStateListR;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListR = ym.r((Context) this.a, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListR;
    }

    public Drawable o(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : wa.i((Context) this.a, resourceId);
    }

    public Drawable p(int i) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.b).hasValue(i) || (resourceId = ((TypedArray) this.b).getResourceId(i, 0)) == 0) {
            return null;
        }
        m5 m5VarA = m5.a();
        Context context = (Context) this.a;
        synchronized (m5VarA) {
            drawableD = m5VarA.a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public Typeface q(int i, int i2, m6 m6Var) {
        int resourceId = ((TypedArray) this.b).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.c) == null) {
            this.c = new TypedValue();
        }
        Context context = (Context) this.a;
        TypedValue typedValue = (TypedValue) this.c;
        ThreadLocal threadLocal = iq0.a;
        if (context.isRestricted()) {
            return null;
        }
        return iq0.b(context, resourceId, typedValue, i2, m6Var, true, false);
    }

    public boolean s(CharSequence charSequence, int i, int i2, g21 g21Var) {
        if ((g21Var.c & 3) == 0) {
            en enVar = (en) this.c;
            qc0 qc0VarB = g21Var.b();
            int iA = qc0VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) qc0VarB.g).getShort(iA + qc0VarB.d);
            }
            enVar.getClass();
            ThreadLocal threadLocal = en.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = enVar.a;
            String string = sb.toString();
            int i3 = tg0.a;
            boolean zA = sg0.a(textPaint, string);
            int i4 = g21Var.c & 4;
            g21Var.c = zA ? i4 | 2 : i4 | 1;
        }
        return (g21Var.c & 3) == 2;
    }

    public boolean t() throws IOException {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        boolean zIsConnected;
        ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) this.a).getSystemService(ConnectivityManager.class);
        boolean z = false;
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasTransport(0)) {
            return false;
        }
        List listC0 = jg.c0(new ug0("1.1.1.1", 443), new ug0("1.0.0.1", 443), new ug0("8.8.8.8", 443));
        if (!listC0.isEmpty()) {
            Iterator it = listC0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ug0 ug0Var = (ug0) it.next();
                String str = (String) ug0Var.d;
                int iIntValue = ((Number) ug0Var.e).intValue();
                try {
                    Socket socketCreateSocket = activeNetwork.getSocketFactory().createSocket();
                    try {
                        socketCreateSocket.connect(new InetSocketAddress(str, iIntValue), 350);
                        zIsConnected = socketCreateSocket.isConnected();
                        socketCreateSocket.close();
                    } finally {
                    }
                } catch (Exception unused) {
                    zIsConnected = false;
                }
                if (zIsConnected) {
                    z = true;
                    break;
                }
            }
        }
        if (!z) {
            ((cz) this.b).h("Обнаружен режим белых списков на мобильной сети. Для регистрации WARP сразу смещаем приоритет к прямой obfuscated попытке.");
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.g71 w(java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga1.w(java.lang.String, java.lang.String, java.lang.String, java.lang.String):g71");
    }

    public void x(z50 z50Var) {
        ks0 ks0Var = (ks0) this.c;
        if (ks0Var != null) {
            ks0Var.run();
        }
        ks0 ks0Var2 = new ks0((a) this.a, z50Var);
        this.c = ks0Var2;
        ((Handler) this.b).postAtFrontOfQueue(ks0Var2);
    }

    public Object y(CharSequence charSequence, int i, int i2, int i3, boolean z, ot otVar) {
        int i4;
        char c;
        qt qtVar = new qt((sc0) ((vx0) this.b).g);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zB = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zB) {
                SparseArray sparseArray = qtVar.c.a;
                sc0 sc0Var = sparseArray == null ? null : (sc0) sparseArray.get(iCodePointAt);
                if (qtVar.a == 2) {
                    if (sc0Var != null) {
                        qtVar.c = sc0Var;
                        qtVar.f++;
                    } else {
                        if (iCodePointAt == 65038) {
                            qtVar.a();
                        } else if (iCodePointAt != 65039) {
                            sc0 sc0Var2 = qtVar.c;
                            if (sc0Var2.b != null) {
                                if (qtVar.f != 1) {
                                    qtVar.d = sc0Var2;
                                    qtVar.a();
                                } else if (qtVar.b()) {
                                    qtVar.d = qtVar.c;
                                    qtVar.a();
                                } else {
                                    qtVar.a();
                                }
                                c = 3;
                            } else {
                                qtVar.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (sc0Var == null) {
                    qtVar.a();
                    c = 1;
                } else {
                    qtVar.a = 2;
                    qtVar.c = sc0Var;
                    qtVar.f = 1;
                    c = 2;
                }
                qtVar.e = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !s(charSequence, i4, iCharCount, qtVar.d.b)) {
                        zB = otVar.b(charSequence, i4, iCharCount, qtVar.d.b);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (qtVar.a == 2 && qtVar.c.b != null && ((qtVar.f > 1 || qtVar.b()) && i5 < i3 && zB && (z || !s(charSequence, i4, iCharCount, qtVar.c.b)))) {
            otVar.b(charSequence, i4, iCharCount, qtVar.c.b);
        }
        return otVar.a();
    }

    public void z() {
        ((TypedArray) this.b).recycle();
    }

    public /* synthetic */ ga1(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public ga1(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }
}
