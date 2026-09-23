package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.AtomicFile;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.SecureRandom;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tf {
    public static volatile JSONObject F;
    public static volatile String H;
    public static volatile List K;
    public static vq N;
    public static long O;
    public static final List V;
    public static final List W;
    public static final List X;
    public static final List Y;
    public static final List Z;
    public static final List a0;
    public static final Set b0;
    public static final Set c0;
    public final long A;
    public final Context a;
    public final SharedPreferences b;
    public final AtomicFile c;
    public final AtomicFile d;
    public final AtomicFile e;
    public final AtomicFile f;
    public final AtomicFile g;
    public final AtomicFile h;
    public final AtomicFile i;
    public final AtomicFile j;
    public final AtomicFile k;
    public final AtomicFile l;
    public final AtomicFile m;
    public final AtomicFile n;
    public final AtomicFile o;
    public final AtomicFile p;
    public final AtomicFile q;
    public final AtomicFile r;
    public final Object s;
    public final AtomicFile t;
    public final Object u;
    public final AtomicFile v;
    public final AtomicFile w;
    public final AtomicFile x;
    public final AtomicFile y;
    public final File z;
    public static final AtomicBoolean B = new AtomicBoolean(false);
    public static final Object C = new Object();
    public static final Object D = new Object();
    public static final Object E = new Object();
    public static volatile ug0 G = new ug0(0L, 0L);
    public static volatile long I = -1;
    public static volatile long J = -1;
    public static final SecureRandom L = new SecureRandom();
    public static final Object M = new Object();
    public static long P = -1;
    public static final Object Q = new Object();
    public static final Object R = new Object();
    public static final Object S = new Object();
    public static final Set T = qs0.V("8.6.112.0", "8.47.69.0");
    public static final List U = jg.c0("1.1.1.1", "1.0.0.1", "2606:4700:4700::1111", "2606:4700:4700::1001");

    static {
        jg.c0("8.8.8.8", "8.8.4.4", "2001:4860:4860::8888", "2001:4860:4860::8844");
        V = jg.c0("https://1.1.1.1/dns-query", "https://dns.google/dns-query", "tls://1.1.1.1:853", "tls://8.8.8.8:853");
        W = jg.c0("111.88.96.50", "111.88.96.51", "2a00:ab00:1233:26::50", "2a00:ab00:1233:26::51");
        X = sn0.z("https://dns.dns-ai.ru/dns-query");
        Y = jg.c0("dns://111.88.96.50", "dns://111.88.96.51");
        Z = jg.c0("94.140.14.14", "94.140.15.15", "2a10:50c0::ad1:ff", "2a10:50c0::ad2:ff");
        List listC0 = jg.c0("dns://1.1.1.1", "dns://8.8.8.8", "https://1.1.1.1/dns-query", "https://dns.google/dns-query", "tls://1.1.1.1:853", "tls://8.8.8.8:853");
        a0 = listC0;
        ig.x0(listC0, ",", null, 62);
        b0 = qs0.V("AL", "AD", "AM", "AT", "AZ", "BA", "BE", "BG", "BY", "CH", "CY", "CZ", "DE", "DK", "EE", "ES", "FI", "FR", "GB", "GE", "GR", "HR", "HU", "IE", "IS", "IT", "LI", "LT", "LU", "LV", "MC", "MD", "ME", "MK", "MT", "NL", "NO", "PL", "PT", "RO", "RS", "SE", "SI", "SK", "SM", "TR", "UA", "VA");
        c0 = qs0.V("Europe/Kaliningrad", "Europe/Moscow", "Europe/Kirov", "Europe/Volgograd", "Asia/Yekaterinburg", "Asia/Omsk", "Asia/Novosibirsk", "Asia/Barnaul", "Asia/Tomsk", "Asia/Krasnoyarsk", "Asia/Irkutsk", "Asia/Yakutsk", "Asia/Chita", "Asia/Vladivostok", "Asia/Ust-Nera", "Asia/Magadan", "Asia/Sakhalin", "Asia/Srednekolymsk", "Asia/Kamchatka", "Asia/Anadyr");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x053f A[Catch: all -> 0x0555, TryCatch #1 {all -> 0x0555, blocks: (B:172:0x051e, B:176:0x0525, B:177:0x0539, B:179:0x053f, B:181:0x054a, B:183:0x054e, B:188:0x0558, B:189:0x055c, B:191:0x0566, B:199:0x0589, B:201:0x058f, B:202:0x05c0, B:204:0x05c6, B:206:0x05d0, B:192:0x056b, B:193:0x0574, B:195:0x057a, B:197:0x0584, B:171:0x0518, B:158:0x04d9, B:163:0x04e9, B:169:0x0513, B:166:0x04f1, B:168:0x050f), top: B:226:0x04d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0566 A[Catch: all -> 0x0555, TryCatch #1 {all -> 0x0555, blocks: (B:172:0x051e, B:176:0x0525, B:177:0x0539, B:179:0x053f, B:181:0x054a, B:183:0x054e, B:188:0x0558, B:189:0x055c, B:191:0x0566, B:199:0x0589, B:201:0x058f, B:202:0x05c0, B:204:0x05c6, B:206:0x05d0, B:192:0x056b, B:193:0x0574, B:195:0x057a, B:197:0x0584, B:171:0x0518, B:158:0x04d9, B:163:0x04e9, B:169:0x0513, B:166:0x04f1, B:168:0x050f), top: B:226:0x04d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x056b A[Catch: all -> 0x0555, TryCatch #1 {all -> 0x0555, blocks: (B:172:0x051e, B:176:0x0525, B:177:0x0539, B:179:0x053f, B:181:0x054a, B:183:0x054e, B:188:0x0558, B:189:0x055c, B:191:0x0566, B:199:0x0589, B:201:0x058f, B:202:0x05c0, B:204:0x05c6, B:206:0x05d0, B:192:0x056b, B:193:0x0574, B:195:0x057a, B:197:0x0584, B:171:0x0518, B:158:0x04d9, B:163:0x04e9, B:169:0x0513, B:166:0x04f1, B:168:0x050f), top: B:226:0x04d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x058f A[Catch: all -> 0x0555, TryCatch #1 {all -> 0x0555, blocks: (B:172:0x051e, B:176:0x0525, B:177:0x0539, B:179:0x053f, B:181:0x054a, B:183:0x054e, B:188:0x0558, B:189:0x055c, B:191:0x0566, B:199:0x0589, B:201:0x058f, B:202:0x05c0, B:204:0x05c6, B:206:0x05d0, B:192:0x056b, B:193:0x0574, B:195:0x057a, B:197:0x0584, B:171:0x0518, B:158:0x04d9, B:163:0x04e9, B:169:0x0513, B:166:0x04f1, B:168:0x050f), top: B:226:0x04d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05d0 A[Catch: all -> 0x0555, TRY_LEAVE, TryCatch #1 {all -> 0x0555, blocks: (B:172:0x051e, B:176:0x0525, B:177:0x0539, B:179:0x053f, B:181:0x054a, B:183:0x054e, B:188:0x0558, B:189:0x055c, B:191:0x0566, B:199:0x0589, B:201:0x058f, B:202:0x05c0, B:204:0x05c6, B:206:0x05d0, B:192:0x056b, B:193:0x0574, B:195:0x057a, B:197:0x0584, B:171:0x0518, B:158:0x04d9, B:163:0x04e9, B:169:0x0513, B:166:0x04f1, B:168:0x050f), top: B:226:0x04d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x022a A[LOOP:0: B:29:0x0224->B:31:0x022a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tf(android.content.Context r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.<init>(android.content.Context):void");
    }

    public static final void A5(JSONObject jSONObject, String str, String str2, boolean z) throws JSONException {
        if (str2 == "\u0000") {
            return;
        }
        if (str2 == null || pw0.s0(str2)) {
            jSONObject.remove(str);
        } else if (z) {
            jSONObject.put(str, h3(str2));
        } else {
            jSONObject.put(str, str2);
        }
    }

    public static void B4(tf tfVar, String str, String str2, String str3, String str4, String str5) throws JSONException, IOException {
        String upperCase;
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        JSONObject jSONObject = new JSONObject();
        String string2 = str != null ? pw0.L0(str).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        jSONObject.put("ipv4", string2);
        String string3 = str2 != null ? pw0.L0(str2).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        jSONObject.put("ipv6", string3);
        if (str3 == null || (string = pw0.L0(str3).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        if (upperCase == null) {
            upperCase = "";
        }
        jSONObject.put("country", upperCase);
        String string4 = str4 != null ? pw0.L0(str4).toString() : null;
        if (string4 == null) {
            string4 = "";
        }
        if (pw0.s0(string4)) {
            string4 = "WARP";
        }
        jSONObject.put("backend", string4);
        String string5 = str5 != null ? pw0.L0(str5).toString() : null;
        String strF1 = string5 != null ? string5 : "";
        if (pw0.s0(strF1)) {
            strF1 = tfVar.f1();
        }
        jSONObject.put("transport", strF1);
        jSONObject.put("observed_at", jCurrentTimeMillis);
        String string6 = jSONObject.toString();
        string6.getClass();
        tfVar.b.edit().putString("tunnel_ui_snapshot", string6).commit();
        K5(tfVar.f, string6);
    }

    public static void B5(int i, tf tfVar, String str, String str2, String str3, String str4, String str5) throws JSONException, IOException {
        if ((i & 1) != 0) {
            str = "\u0000";
        }
        if ((i & 2) != 0) {
            str2 = "\u0000";
        }
        if ((i & 4) != 0) {
            str3 = "\u0000";
        }
        JSONObject jSONObjectJ3 = tfVar.J3();
        A5(jSONObjectJ3, "active_host", str, false);
        A5(jSONObjectJ3, "active_pool", str2, true);
        A5(jSONObjectJ3, "warp_active_host", str3, false);
        A5(jSONObjectJ3, "recent_probe_host", str4, false);
        A5(jSONObjectJ3, "recent_probe_pool", str5, true);
        jSONObjectJ3.put("updated_at", System.currentTimeMillis());
        tfVar.N5(jSONObjectJ3);
    }

    public static void C2(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = tfVar.b;
        long j = sharedPreferences.getLong("masque_transport_failed_at", 0L);
        int i = 0;
        if (j > 0 && jCurrentTimeMillis - j < 600000) {
            i = sharedPreferences.getInt("masque_transport_failed_count", 0);
        }
        int i2 = i + 1;
        if (i2 > 8) {
            i2 = 8;
        }
        sharedPreferences.edit().putLong("masque_transport_failed_at", jCurrentTimeMillis).putInt("masque_transport_failed_count", i2).apply();
    }

    public static void D2(tf tfVar, String str, String str2, int i) {
        final long j = (i & 4) != 0 ? 90000L : 45000L;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strY2 = Y2(str);
        final String strV2 = V2(str2);
        if (pw0.s0(strY2) || pw0.s0(strV2)) {
            return;
        }
        final String strJ3 = j3(strY2, strV2);
        final String strK3 = k3(strY2);
        tfVar.J(new cz() { // from class: xe
            @Override // defpackage.cz
            public final Object h(Object obj) throws JSONException {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                long j2 = j;
                if (j2 < 10000) {
                    j2 = 10000;
                }
                jSONObject.put(strJ3, jCurrentTimeMillis + j2);
                String str3 = strK3;
                if (a40.a(jSONObject.optString(str3), strV2)) {
                    jSONObject.remove(str3);
                }
                return r21.a;
            }
        });
    }

    public static void D4(tf tfVar, boolean z, int i, String str, int i2, int i3) throws JSONException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("running", z);
        if (i < 0) {
            i = 0;
        }
        jSONObject.put("found_count", i);
        jSONObject.put("message", str);
        if (i2 < 0) {
            i2 = 0;
        }
        jSONObject.put("ordinal", i2);
        if (i3 < 0) {
            i3 = 0;
        }
        jSONObject.put("total", i3);
        jSONObject.put("observed_at", jCurrentTimeMillis);
        String string = jSONObject.toString();
        string.getClass();
        tfVar.b.edit().putString("warp_discovery_snapshot", string).commit();
        AtomicFile atomicFile = tfVar.d;
        byte[] bytes = string.getBytes(rd.a);
        bytes.getClass();
        try {
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                fileOutputStreamStartWrite.write(bytes);
                fileOutputStreamStartWrite.flush();
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception unused) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } catch (Exception unused2) {
        }
    }

    public static void D5(int i, int i2, tf tfVar, String str, String str2, String str3, String str4, String str5, String str6) {
        LinkedHashMap linkedHashMap;
        boolean z;
        String str7;
        int i3;
        String str8;
        int i4;
        String str9 = (i2 & 512) != 0 ? null : str6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        synchronized (E) {
            if (1 > i || i >= 65536) {
                return;
            }
            try {
                String string = pw0.L0(str2).toString();
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str3).toString(), "["), "]");
                String string2 = pw0.L0(str4).toString();
                if (!pw0.s0(string) && !pw0.s0(strY0) && !pw0.s0(str5)) {
                    if (W1(string)) {
                        if (n2(str, strY0, false, false, string2)) {
                            String strU1 = U1(string, "default");
                            String strH = h(i, string, strY0, strU1);
                            List listD1 = tfVar.D1(null);
                            int iU = na0.U(kg.h0(listD1, 10));
                            if (iU < 16) {
                                iU = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iU);
                            for (Object obj : listD1) {
                                linkedHashMap2.put(((m81) obj).a, obj);
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                            m81 m81Var = (m81) linkedHashMap3.get(strH);
                            boolean z2 = (m81Var == null || !Z1(m81Var) || xw0.d0(string2, "bundled-seed")) ? false : true;
                            String string3 = pw0.L0(str5).toString();
                            String strZ2 = Z2(str9);
                            if (pw0.s0(strZ2)) {
                                strZ2 = m81Var != null ? m81Var.A : null;
                                if (strZ2 == null) {
                                    strZ2 = "";
                                }
                            }
                            String str10 = strZ2;
                            if (m81Var != null && Z1(m81Var) && !pw0.s0(m81Var.g)) {
                                string3 = m81Var.g;
                            } else if (z2) {
                                string3 = m81Var != null ? m81Var.g : null;
                                if (string3 == null) {
                                    string3 = "";
                                }
                            } else if (m81Var != null && pw0.l0(m81Var.g, "[Interface]", true) && !pw0.l0(string3, "[Interface]", true)) {
                                string3 = m81Var.g;
                            }
                            String str11 = string3;
                            String string4 = pw0.L0(str).toString();
                            if (pw0.s0(string4)) {
                                string4 = "wireguard";
                            }
                            String str12 = string4;
                            if (z2) {
                                string2 = m81Var != null ? m81Var.f : null;
                                if (string2 == null) {
                                    string2 = "";
                                }
                            }
                            String str13 = string2;
                            long j = m81Var != null ? m81Var.h : jCurrentTimeMillis;
                            int i5 = m81Var != null ? m81Var.k : Integer.MAX_VALUE;
                            int i6 = (m81Var != null ? m81Var.l : 0) + 1;
                            if (m81Var == null || !m81Var.o) {
                                linkedHashMap = linkedHashMap3;
                                z = false;
                            } else {
                                linkedHashMap = linkedHashMap3;
                                z = true;
                            }
                            if (m81Var != null) {
                                str7 = str11;
                                i3 = m81Var.p;
                            } else {
                                str7 = str11;
                                i3 = 0;
                            }
                            if (m81Var != null) {
                                str8 = str13;
                                i4 = m81Var.q;
                            } else {
                                str8 = str13;
                                i4 = 0;
                            }
                            double d = m81Var != null ? m81Var.r : 0.0d;
                            long j2 = m81Var != null ? m81Var.s : 0L;
                            int i7 = m81Var != null ? m81Var.t : 0;
                            List list = m81Var != null ? m81Var.B : null;
                            if (list == null) {
                                list = au.d;
                            }
                            LinkedHashMap linkedHashMap4 = linkedHashMap;
                            linkedHashMap4.put(strH, k(new m81(strH, str12, string, strY0, i, str8, str7, j, jCurrentTimeMillis, i5, i6, strU1, z, i3, i4, d, j2, i7, str10, tfVar.C5(list, i, true, 0, 0, 0.0d, jCurrentTimeMillis), 66060800), m81Var));
                            tfVar.F4(ig.M0(linkedHashMap4.values()));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static pq0 E(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!pw0.s0(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("kind");
                strOptString.getClass();
                String string2 = pw0.L0(strOptString).toString();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = string2.toLowerCase(locale);
                lowerCase.getClass();
                String strC = np0.c(jSONObject.optString("region"));
                String strOptString2 = jSONObject.optString("private_key");
                String str2 = pw0.s0(strOptString2) ? null : strOptString2;
                String strOptString3 = jSONObject.optString("ipv4");
                String str3 = pw0.s0(strOptString3) ? null : strOptString3;
                String strOptString4 = jSONObject.optString("ipv6");
                String str4 = pw0.s0(strOptString4) ? null : strOptString4;
                String strOptString5 = jSONObject.optString("peer_public_key");
                String str5 = pw0.s0(strOptString5) ? null : strOptString5;
                String strOptString6 = jSONObject.optString("peer_endpoint");
                String str6 = pw0.s0(strOptString6) ? null : strOptString6;
                String strOptString7 = jSONObject.optString("reserved");
                if (pw0.s0(strOptString7)) {
                    strOptString7 = null;
                }
                String strA3 = a3(strOptString7);
                int iOptInt = jSONObject.optInt("saved_port", -1);
                Integer numValueOf = (1 > iOptInt || iOptInt >= 65536) ? null : Integer.valueOf(iOptInt);
                String strOptString8 = jSONObject.optString("saved_proto");
                pq0 pq0Var = new pq0(lowerCase, strC, str2, str3, str4, str5, str6, strA3, numValueOf, pw0.s0(strOptString8) ? null : strOptString8);
                if (!lowerCase.equals("opera")) {
                    if (lowerCase.equals("warp") && str2 != null && !pw0.s0(str2) && str3 != null && !pw0.s0(str3) && str4 != null && !pw0.s0(str4) && str5 != null && !pw0.s0(str5) && str6 != null) {
                        if (pw0.s0(str6)) {
                        }
                    }
                }
                return pq0Var;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static /* synthetic */ List E1(tf tfVar) {
        return tfVar.D1(null);
    }

    public static void E2(tf tfVar, String str, String str2, long j, int i) {
        if ((i & 4) != 0) {
            j = 300000;
        }
        final long j2 = j;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strY2 = Y2(str);
        String strW2 = W2(str2);
        if (pw0.s0(strY2) || pw0.s0(strW2)) {
            return;
        }
        final String strM3 = m3(strY2, strW2);
        tfVar.J(new cz() { // from class: ue
            @Override // defpackage.cz
            public final Object h(Object obj) throws JSONException {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                long j3 = j2;
                if (j3 < 15000) {
                    j3 = 15000;
                }
                jSONObject.put(strM3, jCurrentTimeMillis + j3);
                return r21.a;
            }
        });
    }

    public static String E5(int i, String str, String str2, String str3, String str4) {
        if (1 > i || i >= 65536) {
            return null;
        }
        String strE3 = e3(str);
        String strE32 = e3(str2);
        String strT2 = T2(str3);
        String strZ2 = Z2(str4);
        if (pw0.s0(strE3) || pw0.s0(strE32) || pw0.s0(strT2)) {
            return null;
        }
        return "warp_attempt_cooldown|" + strE3 + '|' + strE32 + '|' + strT2 + '|' + i + '|' + strZ2;
    }

    public static double F1(tf tfVar, m81 m81Var) {
        System.currentTimeMillis();
        tfVar.getClass();
        m81Var.getClass();
        int iO = tfVar.O(m81Var);
        double d = 0.0d;
        if (iO <= 0) {
            return 0.0d;
        }
        int iN = tfVar.N(m81Var);
        double dK = tfVar.K(m81Var);
        double d2 = iN / iO;
        List listD1 = tfVar.D1(null);
        ArrayList arrayList = new ArrayList(kg.h0(listD1, 10));
        Iterator it = listD1.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(tfVar.K((m81) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((Number) obj).doubleValue() > 0.0d) {
                arrayList2.add(obj);
            }
        }
        Double dA0 = ig.A0(arrayList2);
        double dDoubleValue = dA0 != null ? dA0.doubleValue() : 100.0d;
        if (dDoubleValue > 0.0d && dK > 0.0d) {
            double d3 = dDoubleValue / dK;
            d = d3 > 1.0d ? 1.0d : d3;
        }
        return d2 * d * 100.0d;
    }

    public static int F5(m81 m81Var, long j) {
        m81Var.getClass();
        int i = m81Var.w;
        long j2 = m81Var.x;
        long j3 = m81Var.y;
        long j4 = m81Var.z;
        if (j4 > 0 && j - j4 > 21600000) {
            return 1;
        }
        double d = (i <= 0 || j3 < 12000 || j2 < 0) ? -1.0d : (j2 / j3) * 17500.0d;
        if (d < 0.0d) {
            return 1;
        }
        if (d <= 3000.0d) {
            return 3;
        }
        return d <= 7000.0d ? 2 : 0;
    }

    public static double G4(gf gfVar, long j) {
        double d;
        int i = gfVar.a;
        int i2 = gfVar.d;
        double d2 = 0.0d;
        if (i <= 0) {
            return 0.0d;
        }
        int i3 = gfVar.b;
        if (i3 <= 0) {
            int i4 = gfVar.c;
            if (i4 > 6) {
                i4 = 6;
            }
            double d3 = i4 * 2.5d;
            if (i2 > 6) {
                i2 = 6;
            }
            return -((i2 * 4.0d) + d3);
        }
        double d4 = (i3 + 0.75d) / (i + 1.5d);
        double d5 = gfVar.e;
        if (d5 <= 0.0d) {
            d = 0.35d;
        } else {
            if (d5 > 20000.0d) {
                d5 = 20000.0d;
            }
            d = 1.0d - (d5 / 20000.0d);
        }
        long j2 = gfVar.f;
        if (j2 > 0) {
            long j3 = j - j2;
            long j4 = j3 >= 0 ? j3 : 0L;
            if (j4 > 604800000) {
                j4 = 604800000;
            }
            d2 = 1.0d - (j4 / 6.048E8d);
        }
        double d6 = (d2 * 6.0d) + (d * 14.0d) + (d4 * 24.0d);
        if (i2 > 6) {
            i2 = 6;
        }
        return d6 - (i2 * 3.5d);
    }

    public static /* synthetic */ int G5(tf tfVar, m81 m81Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        return F5(m81Var, jCurrentTimeMillis);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List H1(tf tfVar) {
        Object rq0Var;
        String str;
        au auVar;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        String str6;
        String str7;
        tf tfVar2 = tfVar;
        List listG1 = tfVar2.G1(null);
        List<m81> listD1 = tfVar2.D1(null);
        if (listG1.isEmpty()) {
            return listD1;
        }
        if (listD1.isEmpty()) {
            try {
                InputStream inputStreamOpen = tfVar2.a.getAssets().open("warp_verified_seeds.json");
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, rd.a), 8192);
                try {
                    rq0Var = nf0.I(bufferedReader);
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            String str8 = (String) (rq0Var instanceof rq0 ? null : rq0Var);
            if (str8 == null) {
                str8 = "";
            }
            boolean zS0 = pw0.s0(str8);
            au<m81> auVar2 = au.d;
            if (!zS0) {
                List listA2 = tfVar2.A2(str8);
                ArrayList arrayList = new ArrayList(kg.h0(listA2, 10));
                Iterator it = listA2.iterator();
                while (it.hasNext()) {
                    df dfVar = (df) it.next();
                    String str9 = dfVar.b;
                    String str10 = dfVar.i;
                    String str11 = dfVar.c;
                    String strH = h(dfVar.d, str9, str11, str10);
                    String str12 = dfVar.a;
                    String str13 = dfVar.b;
                    int i2 = dfVar.d;
                    String str14 = dfVar.e;
                    String str15 = dfVar.f;
                    long j = dfVar.h;
                    Iterator it2 = it;
                    int i3 = dfVar.g;
                    int i4 = i3 < 1 ? 1 : i3;
                    int i5 = dfVar.l;
                    String str16 = dfVar.j;
                    List listC5 = dfVar.k;
                    if (listC5.isEmpty()) {
                        au auVar3 = auVar2;
                        int i6 = dfVar.d;
                        str = str16;
                        long j2 = dfVar.h;
                        str4 = str11;
                        str5 = str13;
                        i = i2;
                        str2 = str12;
                        str3 = str10;
                        str6 = str14;
                        str7 = str15;
                        auVar = auVar3;
                        tfVar2 = tfVar;
                        listC5 = tfVar2.C5(auVar, i6, true, 0, 0, 0.0d, j2);
                    } else {
                        str = str16;
                        auVar = auVar2;
                        str2 = str12;
                        str3 = str10;
                        str4 = str11;
                        str5 = str13;
                        i = i2;
                        str6 = str14;
                        str7 = str15;
                        tfVar2 = tfVar;
                    }
                    arrayList.add(new m81(strH, str2, str5, str4, i, str6, str7, j, j, i5, i4, str3, false, 0, 0, 0.0d, 0L, 0, str, listC5, 67092992));
                    auVar2 = auVar;
                    it = it2;
                }
                auVar2 = arrayList;
            }
            if (!auVar2.isEmpty()) {
                int iU = na0.U(kg.h0(listG1, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iU < 16 ? 16 : iU);
                for (Object obj : listG1) {
                    linkedHashMap.put(((m81) obj).a, obj);
                }
                ArrayList arrayList2 = new ArrayList(kg.h0(auVar2, 10));
                for (m81 m81VarN2 : auVar2) {
                    m81 m81Var = (m81) linkedHashMap.get(m81VarN2.a);
                    if (m81Var != null) {
                        m81VarN2 = tfVar2.N2(m81VarN2, m81Var);
                    }
                    arrayList2.add(m81VarN2);
                }
                return p5(tfVar2, arrayList2);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = listD1.iterator();
        while (it3.hasNext()) {
            linkedHashSet.add(((m81) it3.next()).a);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listG1) {
            m81 m81Var2 = (m81) obj2;
            if (!Z1(m81Var2) || linkedHashSet.contains(m81Var2.a)) {
                arrayList3.add(obj2);
            }
        }
        int iU2 = na0.U(kg.h0(arrayList3, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iU2 < 16 ? 16 : iU2);
        int size = arrayList3.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj3 = arrayList3.get(i8);
            i8++;
            linkedHashMap2.put(((m81) obj3).a, obj3);
        }
        ArrayList arrayList4 = new ArrayList(kg.h0(listD1, 10));
        for (m81 m81VarN22 : listD1) {
            m81 m81Var3 = (m81) linkedHashMap2.get(m81VarN22.a);
            if (m81Var3 != null) {
                m81VarN22 = tfVar2.N2(m81VarN22, m81Var3);
            }
            arrayList4.add(m81VarN22);
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size2 = arrayList4.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj4 = arrayList4.get(i9);
            i9++;
            linkedHashSet2.add(((m81) obj4).a);
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList3.size();
        while (i7 < size3) {
            Object obj5 = arrayList3.get(i7);
            i7++;
            if (!linkedHashSet2.contains(((m81) obj5).a)) {
                arrayList5.add(obj5);
            }
        }
        return p5(tfVar2, ig.C0(arrayList4, arrayList5));
    }

    public static double H4(hf hfVar, long j) {
        double d;
        int i = hfVar.a;
        int i2 = hfVar.d;
        double d2 = 0.0d;
        if (i <= 0) {
            return 0.0d;
        }
        int i3 = hfVar.b;
        if (i3 <= 0) {
            int i4 = hfVar.c;
            if (i4 > 6) {
                i4 = 6;
            }
            double d3 = i4 * 3.0d;
            if (i2 > 6) {
                i2 = 6;
            }
            return -((i2 * 4.5d) + d3);
        }
        double d4 = (i3 + 0.75d) / (i + 1.5d);
        double d5 = hfVar.e;
        if (d5 <= 0.0d) {
            d = 0.35d;
        } else {
            if (d5 > 15000.0d) {
                d5 = 15000.0d;
            }
            d = 1.0d - (d5 / 15000.0d);
        }
        long j2 = hfVar.f;
        if (j2 > 0) {
            long j3 = j - j2;
            long j4 = j3 >= 0 ? j3 : 0L;
            if (j4 > 604800000) {
                j4 = 604800000;
            }
            d2 = 1.0d - (j4 / 6.048E8d);
        }
        double d6 = (d2 * 6.0d) + (d * 16.0d) + (d4 * 28.0d);
        if (i2 > 6) {
            i2 = 6;
        }
        return d6 - (i2 * 4.0d);
    }

    public static double H5(m81 m81Var) {
        int i = m81Var.w;
        long j = m81Var.x;
        long j2 = m81Var.y;
        if (i <= 0 || j2 < 12000 || j < 0) {
            return -1.0d;
        }
        return (j / j2) * 17500.0d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String I(defpackage.lf r18) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.I(lf):java.lang.String");
    }

    public static long I0(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = tfVar.b.getLong("masque_transport_failed_at", 0L);
        if (j > 0) {
            long j2 = (j + 600000) - jCurrentTimeMillis;
            if (j2 >= 0) {
                return j2;
            }
        }
        return 0L;
    }

    public static void I2(tf tfVar, String str, String str2, String str3, int i, String str4, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        str.getClass();
        str2.getClass();
        String strE5 = E5(i, str, str2, str3, str4);
        if (strE5 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        if (j < 20000) {
            j = 20000;
        }
        editorEdit.putLong(strE5, jCurrentTimeMillis + j).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Double I4(defpackage.lf r33, long r34) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.I4(lf, long):java.lang.Double");
    }

    public static /* synthetic */ double J1(tf tfVar, m81 m81Var) {
        return tfVar.I1(m81Var, System.currentTimeMillis());
    }

    public static void J2(tf tfVar) {
        tfVar.b.edit().putLong("warp_identity_backfill_failed_at", System.currentTimeMillis()).commit();
    }

    public static m81 J5(m81 m81Var, m81 m81Var2, m81 m81Var3) {
        m81 m81Var4 = m81Var2;
        m81 m81Var5 = m81Var3.u > m81Var4.u ? m81Var3 : m81Var4;
        if (m81Var3.w > m81Var4.w) {
            m81Var4 = m81Var3;
        }
        return m81.a(m81Var, null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, m81Var5.u, m81Var5.v, m81Var4.w, m81Var4.x, m81Var4.y, m81Var4.z, null, null, 202375167);
    }

    public static double K0(tf tfVar, String str, String str2, String str3, String str4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strL3 = l3(str, str2, str3, str4);
        if (pw0.s0(strL3)) {
            return 0.0d;
        }
        return G4(tfVar.B3(strL3), jCurrentTimeMillis);
    }

    public static void K5(AtomicFile atomicFile, String str) throws IOException {
        byte[] bytes = str.getBytes(rd.a);
        bytes.getClass();
        try {
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                fileOutputStreamStartWrite.write(bytes);
                fileOutputStreamStartWrite.flush();
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception unused) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } catch (Exception unused2) {
        }
    }

    public static double M2(m81 m81Var, m81 m81Var2) {
        List listC0 = jg.c0(m81Var, m81Var2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC0) {
            m81 m81Var3 = (m81) obj;
            if (m81Var3.q > 0 && m81Var3.r > 0.0d) {
                arrayList.add(obj);
            }
        }
        m81 m81Var4 = (m81) ig.B0(arrayList, new e9(6, new c4(7)));
        if (m81Var4 != null) {
            return m81Var4.r;
        }
        return 0.0d;
    }

    public static double N0(tf tfVar, String str, String str2, String str3, String str4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strN3 = n3(str, str2, str3, str4);
        if (pw0.s0(strN3)) {
            return 0.0d;
        }
        return H4(tfVar.C3(strN3), jCurrentTimeMillis);
    }

    public static /* synthetic */ boolean N1(tf tfVar) {
        return tfVar.M1(System.currentTimeMillis());
    }

    public static String O2(String str) {
        String string;
        String strY0 = (str == null || (string = pw0.L0(str).toString()) == null) ? null : pw0.y0(pw0.x0(string, "["), "]");
        return strY0 == null ? "" : strY0;
    }

    public static String P(pq0 pq0Var) throws JSONException {
        Object objA3 = a3(pq0Var.h);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("kind", pq0Var.a);
        jSONObject.put("region", np0.c(pq0Var.b));
        String str = pq0Var.c;
        if (str == null) {
            str = "";
        }
        jSONObject.put("private_key", str);
        String str2 = pq0Var.d;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("ipv4", str2);
        String str3 = pq0Var.e;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("ipv6", str3);
        String str4 = pq0Var.f;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("peer_public_key", str4);
        String str5 = pq0Var.g;
        jSONObject.put("peer_endpoint", str5 != null ? str5 : "");
        if (objA3 == null) {
            objA3 = JSONObject.NULL;
        }
        jSONObject.put("reserved", objA3);
        Object obj = pq0Var.i;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("saved_port", obj);
        Object obj2 = pq0Var.j;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("saved_proto", obj2);
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public static String P0(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = tfVar.b;
        if (sharedPreferences.getLong("opera_bootstrap_warp_pending_until", 0L) > jCurrentTimeMillis) {
            String strC = np0.c(sharedPreferences.getString("opera_bootstrap_warp_pending_region", ""));
            if (!strC.equals("eu") && !strC.equals("us")) {
                strC = null;
            }
            if (strC != null) {
                return strC;
            }
        }
        return "";
    }

    public static /* synthetic */ boolean P1(tf tfVar) {
        return tfVar.O1(System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String P2(java.lang.String r2) {
        /*
            if (r2 == 0) goto L13
            java.lang.CharSequence r2 = defpackage.pw0.L0(r2)
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L13
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r2 = defpackage.gg0.j(r0, r2, r0)
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 == 0) goto L45
            int r0 = r2.hashCode()
            java.lang.String r1 = "warn"
            switch(r0) {
                case 3237038: goto L3b;
                case 3641990: goto L33;
                case 95458899: goto L29;
                case 1124446108: goto L20;
                default: goto L1f;
            }
        L1f:
            goto L45
        L20:
            java.lang.String r0 = "warning"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3a
            goto L45
        L29:
            java.lang.String r0 = "debug"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
            goto L45
        L32:
            return r0
        L33:
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3a
            goto L45
        L3a:
            return r1
        L3b:
            java.lang.String r0 = "info"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L44
            goto L45
        L44:
            return r0
        L45:
            java.lang.String r2 = "error"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.P2(java.lang.String):java.lang.String");
    }

    public static boolean Q1(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = tfVar.b.getLong("warp_full_cycle_failed_at", 0L);
        if (j <= 0) {
            return false;
        }
        long j2 = jCurrentTimeMillis - j;
        return j2 >= 0 && j2 <= 21600000;
    }

    public static String Q2(String... strArr) {
        int i;
        String string;
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = listAsList.iterator();
        while (true) {
            i = 0;
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null) {
                str = str2;
            }
            String strReplace = str.replace(';', ',');
            strReplace.getClass();
            og.i0(pw0.B0(strReplace, new char[]{','}, 6), arrayList);
        }
        ArrayList arrayList2 = new ArrayList(kg.h0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            String strY0 = null;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            String str3 = (String) obj;
            if (str3 != null && (string = pw0.L0(str3).toString()) != null) {
                strY0 = pw0.y0(pw0.x0(pw0.x0(string, "dns://"), "["), "]");
            }
            if (strY0 == null) {
                strY0 = "";
            }
            arrayList2.add(strY0);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (!pw0.s0((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        return ig.x0(ig.M0(ig.O0(arrayList3)), ",", null, 62);
    }

    public static boolean R1(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = tfVar.b.getLong("warp_last_success_at", 0L);
        return j > 0 && jCurrentTimeMillis - j <= 259200000;
    }

    public static String R2(String str) {
        if (str == null) {
            str = "";
        }
        String strReplace = str.replace(';', ',');
        strReplace.getClass();
        int i = 0;
        List listB0 = pw0.B0(strReplace, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList(kg.h0(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            gg0.p((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!pw0.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return ig.x0(ig.M0(ig.O0(arrayList2)), ",", null, 62);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static String S2(String str) {
        String strJ;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            strJ = null;
        } else {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        }
        if (strJ != null) {
            switch (strJ.hashCode()) {
                case -1331586071:
                    if (strJ.equals("direct")) {
                        return "direct";
                    }
                    break;
                case -1077115990:
                    strJ.equals("fastest");
                    return "auto";
                case -862547864:
                    if (strJ.equals("tunnel")) {
                        return "tunnel";
                    }
                    break;
                case 3005871:
                    strJ.equals("auto");
                    return "auto";
            }
        }
        return "auto";
    }

    public static void S3(tf tfVar, String str, String str2, String str3, int i, String str4, long j, long j2, String str5, String str6, String str7) throws JSONException {
        SharedPreferences.Editor editor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        str.getClass();
        str2.getClass();
        if (1 > i || i >= 65536) {
            return;
        }
        String strT2 = T2(str3);
        String strE3 = e3(str);
        String strE32 = e3(str2);
        String strD3 = d3(str5);
        String strC3 = c3(str6);
        if (pw0.s0(strT2) || pw0.s0(strE3) || pw0.s0(strE32)) {
            return;
        }
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        String strR5 = r5(i, strE3, strE32, strT2, strD3);
        String strU5 = u5(i, strE3, strE32, strD3);
        String strT5 = t5(strE3, strE32, strD3);
        String strX2 = strD3.equals("default") ? x2(i, strE3, strE32, strT2) : null;
        String strZ2 = strD3.equals("default") ? z2(i, strE3, strE32) : null;
        String strY2 = strD3.equals("default") ? y2(strE3, strE32) : null;
        editorEdit.getClass();
        tfVar.z5(editorEdit, strR5, strX2, str4, j, j2, str7, jCurrentTimeMillis);
        tfVar.z5(editorEdit, strU5, strZ2, str4, j, j2, str7, jCurrentTimeMillis);
        tfVar.z5(editorEdit, strT5, strY2, str4, j, j2, str7, jCurrentTimeMillis);
        if (strC3 != null) {
            tfVar.z5(editorEdit, v5(strE3, strE32, strT2, i, strC3, strD3), null, str4, j, j2, str7, jCurrentTimeMillis);
            tfVar.z5(editorEdit, x5(i, strE3, strE32, strC3, strD3), null, str4, j, j2, str7, jCurrentTimeMillis);
            tfVar.z5(editorEdit, w5(strE3, strE32, strC3, strD3), null, str4, j, j2, str7, jCurrentTimeMillis);
            editor = editorEdit;
        } else {
            editor = editorEdit;
        }
        editor.apply();
    }

    public static double T(double d, long j) {
        if (j <= 0) {
            return d;
        }
        if (d <= 0.0d) {
            return j;
        }
        return (j * 0.35d) + (d * 0.65d);
    }

    public static List T0(tf tfVar, String str) {
        JSONObject jSONObjectOptJSONObject;
        int iOptInt;
        int iOptInt2;
        JSONObject jSONObjectY3 = y3(tfVar.l);
        if (jSONObjectY3 == null || (jSONObjectOptJSONObject = jSONObjectY3.optJSONObject(b3(str))) == null) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject2 != null && (iOptInt = jSONObjectOptJSONObject2.optInt("ok", 0)) > 0 && (iOptInt2 = iOptInt - jSONObjectOptJSONObject2.optInt("fail", 0)) > 0) {
                next.getClass();
                arrayList.add(new rf(iOptInt2, jSONObjectOptJSONObject2.optLong("last_ok_at", 0L), next));
            }
        }
        List listH0 = ig.H0(ig.G0(arrayList, new e9(3, new c4(5))), 8);
        ArrayList arrayList2 = new ArrayList(kg.h0(listH0, 10));
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            arrayList2.add(((rf) it.next()).a);
        }
        return arrayList2;
    }

    public static String T1(m81 m81Var) {
        m81Var.getClass();
        String strE3 = e3(m81Var.b);
        String strE32 = e3(m81Var.c);
        String str = m81Var.g;
        if (strE3.equals("vless")) {
            return "vless";
        }
        String str2 = "masque";
        if (!strE3.equals("masque") && !xw0.j0(strE32, "masque", false)) {
            Pattern patternCompile = Pattern.compile("(?im)^(Jc|Jmin|Jmax|S[1-4]|H[1-4]|I[1-5])\\s*=");
            patternCompile.getClass();
            str.getClass();
            boolean zFind = patternCompile.matcher(str).find();
            str2 = "awg";
            if (!zFind && !pw0.l0(strE32, "awg", false)) {
                return (pw0.l0(strE32, "obfs", false) || pw0.l0(strE32, "fake", false) || pw0.l0(strE32, "quic", false) || pw0.l0(strE32, "trick", false) || pw0.l0(strE32, "random", false) || pw0.l0(strE32, "reserved", false)) ? "warp" : "wireguard";
            }
        }
        return str2;
    }

    public static String T2(String str) {
        String lowerCase;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = pw0.y0(pw0.x0(string, "["), "]").toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public static void T3(tf tfVar, String str, boolean z, String str2, int i) throws IOException {
        mf mfVarA;
        if ((i & 4) != 0) {
            str2 = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || pw0.s0(str)) {
            return;
        }
        String strF3 = f3(str);
        if (pw0.s0(strF3)) {
            return;
        }
        String strL4 = tfVar.l4(strF3, str2);
        mf mfVarK3 = tfVar.K3(strF3);
        if (z) {
            mfVarA = mf.a(mfVarK3, mfVarK3.a + 1, 0, jCurrentTimeMillis, 0L, 10);
        } else {
            mfVarA = mf.a(mfVarK3, 0, mfVarK3.b + 1, 0L, jCurrentTimeMillis, 5);
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        editorEdit.putString("traffic_mask_stats|".concat(strF3), ig.x0(jg.c0(Integer.valueOf(mfVarA.a), Integer.valueOf(mfVarA.b), Long.valueOf(mfVarA.c), Long.valueOf(mfVarA.d)), "|", null, 62));
        if (z) {
            editorEdit.putString("traffic_mask_last_success_host", strF3);
            editorEdit.putLong("traffic_mask_last_success_at", jCurrentTimeMillis);
            if (strL4.equals("global")) {
                editorEdit.putString("traffic_mask_last_success_host_global", strF3);
                editorEdit.putLong("traffic_mask_last_success_at_global", jCurrentTimeMillis);
            } else if (strL4.equals("russia")) {
                editorEdit.putString("traffic_mask_last_success_host_russia", strF3);
                editorEdit.putLong("traffic_mask_last_success_at_russia", jCurrentTimeMillis);
            }
        }
        editorEdit.commit();
    }

    public static String U(String str) {
        String strU2 = U2(str);
        switch (strU2.hashCode()) {
            case -1081270014:
                return !strU2.equals("masque") ? "AUTO" : "MASQUE";
            case -940771008:
                return !strU2.equals("wireguard") ? "AUTO" : "WIREGUARD";
            case 97009:
                return !strU2.equals("awg") ? "AUTO" : "AWG";
            case 3641992:
                return !strU2.equals("warp") ? "AUTO" : "WARP";
            case 112293647:
                return !strU2.equals("vless") ? "AUTO" : "VLESS";
            default:
                return "AUTO";
        }
    }

    public static String U1(String str, String str2) {
        String strD3 = d3(str2);
        return !strD3.equals("default") ? strD3 : pw0.l0(e3(str), "chat", false) ? "messenger" : "default";
    }

    public static String U2(String str) {
        String strJ;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            strJ = null;
        } else {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        }
        if (strJ == null) {
            return "auto";
        }
        switch (strJ.hashCode()) {
            case -1081270014:
                return !strJ.equals("masque") ? "auto" : "masque";
            case -940771008:
                return !strJ.equals("wireguard") ? "auto" : "wireguard";
            case 97009:
                return !strJ.equals("awg") ? "auto" : "awg";
            case 3641992:
                return !strJ.equals("warp") ? "auto" : "warp";
            case 112293647:
                return !strJ.equals("vless") ? "auto" : "vless";
            default:
                return "auto";
        }
    }

    public static void U3(int i, int i2, tf tfVar, String str) {
        System.currentTimeMillis();
        str.getClass();
        synchronized (E) {
            try {
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str).toString(), "["), "]");
                if (!pw0.s0(strY0) && 1 <= i && i < 65536 && i2 >= 0) {
                    List listD1 = tfVar.D1(null);
                    int iU = na0.U(kg.h0(listD1, 10));
                    if (iU < 16) {
                        iU = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                    for (Object obj : listD1) {
                        linkedHashMap.put(((m81) obj).a, obj);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                    boolean z = false;
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        m81 m81Var = (m81) entry.getValue();
                        if (pw0.y0(pw0.x0(pw0.L0(m81Var.d).toString(), "["), "]").equalsIgnoreCase(strY0) && m81Var.e == i) {
                            int i3 = m81Var.u;
                            entry.setValue(i3 >= 12 ? m81.a(m81Var, null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, (i3 / 2) + 1, (m81Var.v / 2) + i2, 0, 0L, 0L, 0L, null, null, 265289727) : m81.a(m81Var, null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, i3 + 1, m81Var.v + i2, 0, 0L, 0L, 0L, null, null, 265289727));
                            z = true;
                        }
                    }
                    if (z) {
                        tfVar.F4(ig.M0(linkedHashMap2.values()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String V(tf tfVar) {
        StringBuilder sb = new StringBuilder(4);
        for (int i = 0; i < 4; i++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(L.nextInt(36)));
        }
        return sb.toString();
    }

    public static boolean V1(String str, String str2, boolean z, boolean z2, String str3) {
        String strE3 = e3(str);
        if (pw0.s0(strE3)) {
            strE3 = "wireguard";
        }
        String strT2 = T2(str2);
        if (!pw0.s0(strT2)) {
            if (z || z2 || xw0.d0(str3, "bundled-seed")) {
                return true;
            }
            if (strE3.equals("wireguard") || strE3.equals("masque")) {
                String strT22 = T2(strT2);
                if (!pw0.s0(strT22)) {
                    if (strT22.equals("engage.cloudflareclient.com")) {
                        return true;
                    }
                    List listC0 = jg.c0("162.159.192.", "162.159.193.", "162.159.195.", "162.159.197.", "162.159.198.", "162.159.204.", "188.114.96.", "188.114.97.", "188.114.98.", "188.114.99.", "2606:4700:d0:", "2606:4700:d1:");
                    if (!listC0.isEmpty()) {
                        Iterator it = listC0.iterator();
                        while (it.hasNext()) {
                            if (xw0.j0(strT22, (String) it.next(), false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String V2(String str) {
        String strJ;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            strJ = null;
        } else {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        }
        if (strJ == null) {
            strJ = "";
        }
        Pattern patternCompile = Pattern.compile("^[a-z0-9_-]{1,32}$");
        patternCompile.getClass();
        return patternCompile.matcher(strJ).matches() ? strJ : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    public static boolean V3(tf tfVar, String str, int i, ns0 ns0Var) {
        String str2;
        boolean z;
        boolean z2;
        int i2;
        int i3 = i;
        ns0 ns0Var2 = ns0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        str.getClass();
        synchronized (E) {
            try {
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str).toString(), "["), "]");
                boolean z3 = false;
                if (!pw0.s0(strY0)) {
                    boolean z4 = true;
                    if (1 <= i3 && i3 < 65536) {
                        if (!(ns0Var2.b >= 12000 && (i2 = ns0Var2.a) >= 5 && ns0Var2.d * 2 <= i2)) {
                            return false;
                        }
                        List listD1 = tfVar.D1(null);
                        int iU = na0.U(kg.h0(listD1, 10));
                        if (iU < 16) {
                            iU = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                        for (Object obj : listD1) {
                            linkedHashMap.put(((m81) obj).a, obj);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                        boolean z5 = false;
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            m81 m81Var = (m81) entry.getValue();
                            if (pw0.y0(pw0.x0(pw0.L0(m81Var.d).toString(), "["), "]").equalsIgnoreCase(strY0) && m81Var.e == i3) {
                                int i4 = m81Var.w;
                                z2 = z3;
                                str2 = strY0;
                                long j = m81Var.x;
                                long j2 = m81Var.y;
                                z = z4;
                                long j3 = ns0Var2.b;
                                ?? r11 = i4;
                                if (i4 < 0) {
                                    r11 = z2;
                                }
                                long j4 = 0;
                                if (j < 0) {
                                    j = 0;
                                }
                                if (j2 >= 0) {
                                    j4 = j2;
                                }
                                long j5 = ns0Var2.c;
                                ls0 ls0Var = r11 >= 12 ? new ls0((r11 / 2) + 1, (j / 2) + j5, (j4 / 2) + j3) : new ls0(r11 + 1, j + j5, j4 + j3);
                                entry.setValue(m81.a(m81Var, null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, 0, 0, ls0Var.a, ls0Var.b, ls0Var.c, Math.max(m81Var.z, jCurrentTimeMillis), null, null, 205520895));
                                z5 = z;
                            } else {
                                str2 = strY0;
                                z = z4;
                                z2 = z3;
                            }
                            z3 = z2;
                            i3 = i;
                            ns0Var2 = ns0Var;
                            strY0 = str2;
                            z4 = z;
                        }
                        boolean z6 = z4;
                        boolean z7 = z3;
                        if (!z5) {
                            return z7;
                        }
                        tfVar.F4(ig.M0(linkedHashMap2.values()));
                        return z6;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean W1(String str) {
        String strE3 = e3(str);
        if (!pw0.s0(strE3)) {
            int iHashCode = strE3.hashCode();
            if (iHashCode != -1117067167) {
                if (iHashCode != -1081270014) {
                    if (iHashCode == 139780069 && strE3.equals("masque-zt")) {
                        return true;
                    }
                } else if (strE3.equals("masque")) {
                    return true;
                }
            } else if (strE3.equals("masque-consumer")) {
                return true;
            }
            if (qs0.V("warp-awg-exact", "warp-awg-v2", "warp-awg", "warp-awg-lite", "warp-awg-max", "warp-v1", "warp-v2", "warp-v3", "reserved-only").contains(strE3)) {
                return true;
            }
            if (!xw0.j0(strE3, "quic-", false) && !pw0.l0(strE3, "fake", false) && !pw0.l0(strE3, "obfs", false) && !pw0.l0(strE3, "random", false) && !pw0.l0(strE3, "trick", false) && !pw0.l0(strE3, "chat", false) && !pw0.l0(strE3, "dnsmix", false)) {
                pw0.l0(strE3, "quicmix", false);
            }
        }
        return false;
    }

    public static String W2(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String strC = gg0.c(pw0.H0(pw0.H0(pw0.x0(pw0.x0(string, "http://"), "https://"), '/'), '?'), '#');
        if (!pw0.s0(strC)) {
            String strM0 = pw0.M0(pw0.L0(pw0.I0(strC)).toString(), '[', ']');
            Integer numZ = ww0.Z(pw0.L0(pw0.F0(strC, ':', "")).toString());
            if (numZ != null) {
                int iIntValue = numZ.intValue();
                if (!pw0.s0(strM0) && 1 <= iIntValue && iIntValue < 65536) {
                    Pattern patternCompile = Pattern.compile("^[a-zA-Z0-9.:-]+$");
                    patternCompile.getClass();
                    if (patternCompile.matcher(strM0).matches() && !pw0.l0(strM0, "..", false)) {
                        return strM0 + ':' + iIntValue;
                    }
                }
            }
        }
        return "";
    }

    public static void W3(tf tfVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (pw0.s0(str)) {
            return;
        }
        String strF3 = f3(str);
        if (pw0.s0(strF3)) {
            return;
        }
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        editorEdit.putString("warp_traffic_mask_last_success_host", strF3);
        editorEdit.putLong("warp_traffic_mask_last_success_at", jCurrentTimeMillis);
        editorEdit.commit();
    }

    public static String X2(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String strM0 = pw0.M0(gg0.c(pw0.H0(pw0.H0(pw0.x0(pw0.x0(string, "https://"), "http://"), '/'), '?'), '#'), '.');
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strM0, locale);
        if (!pw0.s0(strJ)) {
            Pattern patternCompile = Pattern.compile("^[a-z0-9.-]+$");
            patternCompile.getClass();
            if (patternCompile.matcher(strJ).matches() && pw0.m0(strJ, '.') && !pw0.l0(strJ, "..", false) && !xw0.j0(strJ, "-", false) && !xw0.c0(strJ, "-", false)) {
                return strJ;
            }
        }
        return "";
    }

    public static void X3(tf tfVar, String str, String str2, String str3, int i, int i2, int i3, double d, String str4, String str5, String str6) {
        int i4;
        double dDoubleValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        str.getClass();
        str2.getClass();
        str3.getClass();
        synchronized (E) {
            if (1 > i || i >= 65536) {
                return;
            }
            try {
                String string = pw0.L0(str2).toString();
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str3).toString(), "["), "]");
                if (!pw0.s0(string) && !pw0.s0(strY0)) {
                    if (W1(string)) {
                        String string2 = pw0.L0(str).toString();
                        if (pw0.s0(string2)) {
                            string2 = "wireguard";
                        }
                        String strH = h(i, string, strY0, U1(string, str6));
                        List listD1 = tfVar.D1(null);
                        int iU = na0.U(kg.h0(listD1, 10));
                        if (iU < 16) {
                            iU = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                        for (Object obj : listD1) {
                            linkedHashMap.put(((m81) obj).a, obj);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                        m81 m81Var = (m81) linkedHashMap2.get(strH);
                        if (m81Var == null) {
                            return;
                        }
                        String string3 = pw0.L0(str4).toString();
                        if (pw0.s0(string3)) {
                            string3 = m81Var.f;
                            if (pw0.s0(string3)) {
                                string3 = "runtime-quality-degraded";
                            }
                        }
                        String str7 = string3;
                        if (n2(string2, strY0, m81Var.n, m81Var.o, str7)) {
                            int i5 = m81Var.p;
                            if (i5 < 1) {
                                i5 = 1;
                            }
                            if (i2 >= i5) {
                                i5 = i2;
                            }
                            int iM = ym.m(i3, 0, i5 < i3 ? i3 : i5);
                            int i6 = iM < 1 ? 1 : iM;
                            Double dValueOf = Double.valueOf(d);
                            if (Math.abs(d) > Double.MAX_VALUE || d <= 0.0d) {
                                dValueOf = null;
                            }
                            if (dValueOf != null) {
                                dDoubleValue = dValueOf.doubleValue();
                                i4 = i5;
                            } else {
                                i4 = i5;
                                double d2 = m81Var.r;
                                Double dValueOf2 = Double.valueOf(d2);
                                if (Math.abs(d2) > Double.MAX_VALUE || d2 <= 0.0d) {
                                    dValueOf2 = null;
                                }
                                dDoubleValue = dValueOf2 != null ? dValueOf2.doubleValue() : 480.0d;
                            }
                            double d3 = dDoubleValue;
                            String string4 = str5 != null ? pw0.L0(str5).toString() : null;
                            if (string4 == null) {
                                string4 = "";
                            }
                            if (Z1(m81Var) && !pw0.s0(m81Var.g)) {
                                string4 = m81Var.g;
                            } else if ((pw0.l0(m81Var.g, "[Interface]", true) && !pw0.l0(string4, "[Interface]", true)) || pw0.s0(string4)) {
                                string4 = m81Var.g;
                            }
                            String str8 = m81Var.b;
                            String str9 = pw0.s0(str8) ? string2 : str8;
                            if (pw0.s0(string4)) {
                                string4 = m81Var.g;
                            }
                            String str10 = string4;
                            int i7 = m81Var.t + 1;
                            List list = m81Var.B;
                            if (list == null) {
                                list = au.d;
                            }
                            linkedHashMap2.put(strH, m81.a(m81Var, null, str9, null, null, 0, str7, str10, 0L, 0L, 0L, 0, null, false, i4, i6, d3, jCurrentTimeMillis, i7, 0, 0, 0, 0L, 0L, 0L, null, tfVar.C5(list, i, false, i4, i6, d3, jCurrentTimeMillis), 133201821));
                            tfVar.F4(ig.M0(linkedHashMap2.values()));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String Y2(String str) {
        String strN;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            strN = null;
        } else {
            Locale locale = Locale.US;
            strN = c40.n(locale, string, locale);
        }
        if (strN == null) {
            return "";
        }
        int iHashCode = strN.hashCode();
        if (iHashCode != 2092) {
            if (iHashCode == 2098) {
                return !strN.equals("AS") ? "" : "AS";
            }
            if (iHashCode == 2224) {
                return !strN.equals("EU") ? "" : "EU";
            }
            if (iHashCode != 2718 || !strN.equals("US")) {
                return "";
            }
        } else if (!strN.equals("AM")) {
            return "";
        }
        return "AM";
    }

    public static void Y3(tf tfVar, String str, String str2, String str3, int i, boolean z, int i2, int i3, double d, String str4, String str5, String str6) {
        int i4;
        boolean z2;
        int i5;
        int i6;
        LinkedHashMap linkedHashMap;
        String str7;
        double d2;
        long j;
        String str8;
        String str9;
        String str10;
        String str11;
        char c;
        String string;
        int i7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        str.getClass();
        str2.getClass();
        str3.getClass();
        synchronized (E) {
            if (1 > i || i >= 65536) {
                return;
            }
            try {
                String string2 = pw0.L0(str2).toString();
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str3).toString(), "["), "]");
                if (!pw0.s0(string2) && !pw0.s0(strY0)) {
                    if (W1(string2)) {
                        String string3 = pw0.L0(str).toString();
                        if (pw0.s0(string3)) {
                            string3 = "wireguard";
                        }
                        String strU1 = U1(string2, str6);
                        String strH = h(i, string2, strY0, strU1);
                        List listD1 = tfVar.D1(null);
                        int iU = na0.U(kg.h0(listD1, 10));
                        if (iU < 16) {
                            iU = 16;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iU);
                        for (Object obj : listD1) {
                            linkedHashMap2.put(((m81) obj).a, obj);
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                        m81 m81Var = (m81) linkedHashMap3.get(strH);
                        String string4 = pw0.L0(str4).toString();
                        if (pw0.s0(string4) && (m81Var == null || (string4 = m81Var.f) == null)) {
                            string4 = "runtime-quality";
                        }
                        if (n2(string3, strY0, m81Var != null ? m81Var.n : false, m81Var != null ? m81Var.o : false, string4)) {
                            if (m81Var != null || z) {
                                int i8 = i2 < 0 ? 0 : i2;
                                int iM = ym.m(i3, 0, i8 < i3 ? i3 : i8);
                                Double dValueOf = Double.valueOf(d);
                                double d3 = 0.0d;
                                if (Math.abs(d) > Double.MAX_VALUE || d <= 0.0d) {
                                    dValueOf = null;
                                }
                                double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
                                Log.w("PortalAdapt", "recordWarpVerifiedQualityResult: mode=" + string2 + " host=" + strY0 + " port=" + i + " probeCount=" + i8 + " pingSuccesses=" + iM + " avgPing=" + dDoubleValue);
                                String string5 = str5 != null ? pw0.L0(str5).toString() : null;
                                if (string5 == null) {
                                    string5 = "";
                                }
                                if (m81Var == null || !Z1(m81Var) || pw0.s0(m81Var.g)) {
                                    if (m81Var != null) {
                                        i4 = iM;
                                        z2 = true;
                                        if (pw0.l0(m81Var.g, "[Interface]", true) && !pw0.l0(string5, "[Interface]", true)) {
                                            string5 = m81Var.g;
                                        }
                                    } else {
                                        i4 = iM;
                                        z2 = true;
                                    }
                                    if (pw0.s0(string5)) {
                                        string5 = m81Var != null ? m81Var.g : null;
                                        if (string5 == null) {
                                            string5 = "";
                                        }
                                    }
                                } else {
                                    string5 = m81Var.g;
                                    i4 = iM;
                                    z2 = true;
                                }
                                if (z && pw0.s0(string5)) {
                                    return;
                                }
                                boolean z3 = (!z || i4 <= 0) ? z2 : false;
                                if (m81Var == null) {
                                    j = jCurrentTimeMillis;
                                    String str12 = string4;
                                    linkedHashMap = linkedHashMap3;
                                    d2 = dDoubleValue;
                                    i5 = i4;
                                    i6 = i8;
                                    str8 = string5;
                                    c = '\n';
                                    str11 = strH;
                                    str9 = string2;
                                    str10 = strY0;
                                    str7 = str12;
                                    m81Var = new m81(strH, string3, string2, strY0, i, str12, str8, j, j, 0, 0, strU1, false, 0, 0, 0.0d, 0L, 0, null, null, 268430848);
                                } else {
                                    i5 = i4;
                                    i6 = i8;
                                    linkedHashMap = linkedHashMap3;
                                    str7 = string4;
                                    d2 = dDoubleValue;
                                    j = jCurrentTimeMillis;
                                    str8 = string5;
                                    str9 = string2;
                                    str10 = strY0;
                                    str11 = strH;
                                    c = '\n';
                                }
                                String str13 = m81Var.b;
                                String str14 = pw0.s0(str13) ? string3 : str13;
                                if (pw0.s0(str8)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("HOST=" + str10);
                                    sb.append(c);
                                    sb.append("PORT=" + i);
                                    sb.append(c);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("PROTOCOL=");
                                    String upperCase = string3.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    sb2.append(upperCase);
                                    sb.append(sb2.toString());
                                    sb.append(c);
                                    sb.append("STRATEGY=" + str9);
                                    sb.append(c);
                                    sb.append("SOURCE=" + str7);
                                    sb.append(c);
                                    string = pw0.L0(sb.toString()).toString();
                                } else {
                                    string = str8;
                                }
                                long j2 = !z3 ? j : m81Var.i;
                                long j3 = z3 ? 0L : m81Var.j;
                                int iMax = m81Var.l;
                                if (z3) {
                                    i7 = 1;
                                } else {
                                    i7 = 1;
                                    iMax = Math.max(iMax, 1) + 1;
                                }
                                int i9 = iMax;
                                String str15 = str14;
                                int i10 = z3 ? 0 : i5;
                                if (!z3) {
                                    d3 = d2;
                                }
                                long j4 = j;
                                int i11 = i6;
                                String str16 = str11;
                                m81 m81VarA = m81.a(m81Var, str16, str15, str9, str10, i, str7, string, 0L, j2, j3, i9, strU1, false, i11, i10, d3, j4, z3 ? m81Var.t + i7 : 0, 0, 0, 0, 0L, 0L, 0L, null, tfVar.C5(m81Var.B, i, !z3, i11, i5, d2, j4), 133194880);
                                LinkedHashMap linkedHashMap4 = linkedHashMap;
                                linkedHashMap4.put(str16, m81VarA);
                                tfVar.F4(ig.M0(linkedHashMap4.values()));
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean Z1(m81 m81Var) {
        m81Var.getClass();
        return (m81Var.n || m81Var.o || !xw0.d0(m81Var.f, "bundled-seed")) ? false : true;
    }

    public static String Z2(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String strM0 = pw0.M0(gg0.c(pw0.H0(pw0.H0(pw0.x0(pw0.x0(string, "https://"), "http://"), '/'), '?'), '#'), '.');
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strM0, locale);
        if (!pw0.s0(strJ)) {
            Pattern patternCompile = Pattern.compile("^[a-z0-9.-]+$");
            patternCompile.getClass();
            if (patternCompile.matcher(strJ).matches() && pw0.m0(strJ, '.') && !pw0.l0(strJ, "..", false) && !xw0.j0(strJ, "-", false) && !xw0.c0(strJ, "-", false)) {
                return strJ;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0267 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02fd A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0303 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x030d A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031a A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0320 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x032a A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:12:0x002b, B:14:0x004d, B:17:0x0055, B:21:0x005d, B:26:0x0071, B:29:0x0085, B:30:0x008e, B:32:0x0094, B:33:0x00a1, B:36:0x00c4, B:39:0x00ca, B:43:0x0106, B:45:0x0112, B:48:0x0119, B:50:0x011e, B:55:0x0128, B:63:0x017e, B:65:0x0184, B:68:0x018b, B:71:0x0199, B:73:0x01a1, B:75:0x01a9, B:86:0x01cc, B:91:0x01d6, B:93:0x01fe, B:123:0x0261, B:125:0x0267, B:131:0x0303, B:135:0x030d, B:138:0x031a, B:140:0x0320, B:144:0x032a, B:147:0x0337, B:129:0x02fd, B:102:0x022a, B:106:0x0237, B:107:0x023a, B:76:0x01ac, B:78:0x01b6, B:80:0x01be, B:81:0x01c1, B:84:0x01c8), top: B:156:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Z3(defpackage.tf r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, int r44, boolean r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, int r49) {
        /*
            Method dump skipped, instructions count: 919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.Z3(tf, java.lang.String, java.lang.String, java.lang.String, int, boolean, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public static final double a(tf tfVar, String str, long j) {
        Double dValueOf;
        SharedPreferences sharedPreferences = tfVar.b;
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String str2 = "opera_registration_plan_" + strY2 + '_';
        String str3 = "opera_launch_plan_" + strY2 + '_';
        Iterator it = new vv(ig.m0(sharedPreferences.getAll().keySet()), true, new te(str2, 4)).iterator();
        Double dValueOf2 = null;
        if (it.hasNext()) {
            String str4 = (String) it.next();
            str4.getClass();
            double dH4 = H4(tfVar.C3(str4), j);
            while (it.hasNext()) {
                String str5 = (String) it.next();
                str5.getClass();
                dH4 = Math.max(dH4, H4(tfVar.C3(str5), j));
            }
            dValueOf = Double.valueOf(dH4);
        } else {
            dValueOf = null;
        }
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
        if (dDoubleValue > 0.0d) {
            return dDoubleValue;
        }
        Iterator it2 = new vv(ig.m0(sharedPreferences.getAll().keySet()), true, new te(str3, 5)).iterator();
        if (it2.hasNext()) {
            String str6 = (String) it2.next();
            str6.getClass();
            double dG4 = G4(tfVar.B3(str6), j);
            while (it2.hasNext()) {
                String str7 = (String) it2.next();
                str7.getClass();
                dG4 = Math.max(dG4, G4(tfVar.B3(str7), j));
            }
            dValueOf2 = Double.valueOf(dG4);
        }
        if (dValueOf2 != null) {
            return dValueOf2.doubleValue();
        }
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a3(java.lang.String r9) {
        /*
            r0 = 0
            if (r9 == 0) goto Lc
            java.lang.CharSequence r9 = defpackage.pw0.L0(r9)
            java.lang.String r9 = r9.toString()
            goto Ld
        Lc:
            r9 = r0
        Ld:
            if (r9 != 0) goto L11
            java.lang.String r9 = ""
        L11:
            boolean r1 = defpackage.pw0.s0(r9)
            if (r1 == 0) goto L19
            goto Lc3
        L19:
            java.lang.String r1 = "null"
            boolean r1 = r9.equalsIgnoreCase(r1)
            if (r1 != 0) goto Lc3
            java.lang.String r1 = "none"
            boolean r1 = r9.equalsIgnoreCase(r1)
            if (r1 != 0) goto Lc3
            java.lang.String r1 = "<none>"
            boolean r1 = r9.equalsIgnoreCase(r1)
            if (r1 == 0) goto L33
            goto Lc3
        L33:
            r1 = 1
            char[] r1 = new char[r1]
            r2 = 44
            r3 = 0
            r1[r3] = r2
            r2 = 6
            java.util.List r1 = defpackage.pw0.B0(r9, r1, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r5 = defpackage.kg.h0(r1, r4)
            r2.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L4f:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r1.next()
            java.lang.String r5 = (java.lang.String) r5
            defpackage.gg0.p(r5, r2)
            goto L4f
        L5f:
            int r1 = r2.size()
            r5 = 3
            if (r1 != r5) goto Lc2
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = defpackage.kg.h0(r2, r4)
            r1.<init>(r4)
            int r4 = r2.size()
            r5 = r3
        L74:
            if (r5 >= r4) goto L9c
            java.lang.Object r6 = r2.get(r5)
            int r5 = r5 + 1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Integer r6 = defpackage.ww0.Z(r6)
            if (r6 == 0) goto L97
            int r7 = r6.intValue()
            if (r7 < 0) goto L8f
            r8 = 256(0x100, float:3.59E-43)
            if (r7 >= r8) goto L8f
            goto L90
        L8f:
            r6 = r0
        L90:
            if (r6 == 0) goto L97
            java.lang.String r6 = r6.toString()
            goto L98
        L97:
            r6 = r0
        L98:
            r1.add(r6)
            goto L74
        L9c:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto La3
            goto Lb4
        La3:
            int r0 = r1.size()
        La7:
            if (r3 >= r0) goto Lb4
            java.lang.Object r2 = r1.get(r3)
            int r3 = r3 + 1
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lc2
            goto La7
        Lb4:
            j7 r9 = new j7
            r0 = 7
            r9.<init>(r0)
            r0 = 30
            java.lang.String r2 = ","
            java.lang.String r9 = defpackage.ig.x0(r1, r2, r9, r0)
        Lc2:
            return r9
        Lc3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.a3(java.lang.String):java.lang.String");
    }

    public static final double b(tf tfVar, String str, long j) {
        double d;
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, string, locale);
        double d2 = 0.0d;
        if (!pw0.s0(strJ)) {
            jf jfVarF3 = tfVar.F3(b4(strJ));
            int i = jfVarF3.d;
            int i2 = jfVarF3.a;
            if (i2 > 0) {
                int i3 = jfVarF3.b;
                if (i3 <= 0) {
                    int i4 = jfVarF3.c;
                    if (i4 > 6) {
                        i4 = 6;
                    }
                    double d3 = i4 * 3.0d;
                    if (i > 6) {
                        i = 6;
                    }
                    return -((i * 4.5d) + d3);
                }
                double d4 = (i3 + 0.75d) / (i2 + 1.5d);
                double d5 = jfVarF3.e;
                if (d5 <= 0.0d) {
                    d = 0.35d;
                } else {
                    if (d5 > 90000.0d) {
                        d5 = 90000.0d;
                    }
                    d = 1.0d - (d5 / 90000.0d);
                }
                long j2 = jfVarF3.f;
                if (j2 > 0) {
                    long j3 = j - j2;
                    d2 = 1.0d - (((j3 >= 0 ? j3 : 0L) <= 604800000 ? r16 : 604800000L) / 6.048E8d);
                }
                double d6 = (d2 * 6.0d) + (d * 12.0d) + (d4 * 28.0d);
                if (i > 6) {
                    i = 6;
                }
                return d6 - (i * 4.5d);
            }
        }
        return 0.0d;
    }

    public static String b3(String str) {
        String strJ;
        String string = pw0.L0(str).toString();
        if (string != null) {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        } else {
            strJ = null;
        }
        return a40.a(strJ, "opera") ? "opera" : "masque";
    }

    public static String b4(String str) {
        StringBuilder sb = new StringBuilder("registration_profile|");
        sb.append(q5());
        sb.append('|');
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        return sb.toString();
    }

    public static final double c(tf tfVar, String str, long j) {
        double d;
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strC4 = c4(strY2);
        String strY22 = Y2(strY2);
        if (pw0.s0(strY22)) {
            strY22 = "EU";
        }
        kf kfVarG3 = tfVar.G3(strC4, "registration_route|".concat(strY22));
        int i = kfVarG3.a;
        if (i <= 0) {
            return strY2.equals("EU") ? 1.0d : 0.5d;
        }
        double d2 = (kfVarG3.b + 0.8d) / (i + 1.6d);
        double d3 = kfVarG3.e;
        double d4 = 0.0d;
        if (d3 <= 0.0d) {
            d = 0.45d;
        } else {
            if (d3 > 30000.0d) {
                d3 = 30000.0d;
            }
            d = 1.0d - (d3 / 30000.0d);
        }
        long j2 = kfVarG3.f;
        if (j2 > 0) {
            long j3 = j - j2;
            long j4 = j3 >= 0 ? j3 : 0L;
            if (j4 > 604800000) {
                j4 = 604800000;
            }
            d4 = 1.0d - (j4 / 6.048E8d);
        }
        double d5 = (d4 * 6.0d) + (d * 10.0d) + (d2 * 24.0d);
        int i2 = kfVarG3.d;
        if (i2 > 6) {
            i2 = 6;
        }
        return d5 - (i2 * 4.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c3(java.lang.String r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L14
            java.lang.CharSequence r4 = defpackage.pw0.L0(r4)
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L14
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r4 = defpackage.gg0.j(r1, r4, r1)
            goto L15
        L14:
            r4 = r0
        L15:
            if (r4 == 0) goto L62
            int r1 = r4.hashCode()
            java.lang.String r2 = "eth"
            java.lang.String r3 = "cell"
            switch(r1) {
                case -1419358249: goto L58;
                case -1068855134: goto L4e;
                case -916596374: goto L45;
                case 100761: goto L3e;
                case 3049826: goto L37;
                case 3649301: goto L2d;
                case 106069776: goto L23;
                default: goto L22;
            }
        L22:
            goto L62
        L23:
            java.lang.String r1 = "other"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L2c
            goto L62
        L2c:
            return r1
        L2d:
            java.lang.String r1 = "wifi"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L36
            goto L62
        L36:
            return r1
        L37:
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L57
            goto L62
        L3e:
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L61
            goto L62
        L45:
            java.lang.String r1 = "cellular"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L57
            goto L62
        L4e:
            java.lang.String r1 = "mobile"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L57
            goto L62
        L57:
            return r3
        L58:
            java.lang.String r1 = "ethernet"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L61
            goto L62
        L61:
            return r2
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.c3(java.lang.String):java.lang.String");
    }

    public static String c4(String str) {
        StringBuilder sb = new StringBuilder("registration_route|");
        sb.append(q5());
        sb.append('|');
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        sb.append(strY2);
        return sb.toString();
    }

    public static final int d(tf tfVar, int i) {
        switch (i) {
            case 443:
                return 12;
            case 500:
                return 0;
            case 878:
                return 7;
            case 880:
                return 6;
            case 894:
                return 8;
            case 908:
                return 9;
            case 934:
                return 5;
            case 942:
                return 4;
            case 988:
                return 3;
            case 1002:
                return 11;
            case 1701:
                return 1;
            case 2408:
                return 10;
            case 4443:
                return 14;
            case 4500:
                return 2;
            case 8095:
                return 15;
            case 8443:
                return 13;
            default:
                return i + 100;
        }
    }

    public static String d3(String str) {
        String strJ;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            strJ = null;
        } else {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        }
        return a40.a(strJ, "messenger") ? "messenger" : "default";
    }

    public static /* synthetic */ void d5(tf tfVar) throws JSONException, IOException {
        tfVar.c5(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static m81 e(int i, tf tfVar, String str, String str2, String str3, String str4, String str5) {
        String str6;
        List list;
        int i2;
        String str7;
        int i3;
        int i4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        str.getClass();
        synchronized (E) {
            List list2 = null;
            int i5 = 1;
            if (1 > i || i >= 65536) {
                return null;
            }
            try {
                String string = pw0.L0(str3).toString();
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str4).toString(), "["), "]");
                String string2 = pw0.L0(str).toString();
                if (pw0.s0(string) || pw0.s0(strY0) || pw0.s0(string2)) {
                    return null;
                }
                if (!W1(string)) {
                    return null;
                }
                if (!V1(str2, strY0, false, true, "")) {
                    return null;
                }
                String strU1 = U1(string, "default");
                String strG = g(i, string, strY0, strU1, string2);
                List listD1 = tfVar.D1(null);
                int iU = na0.U(kg.h0(listD1, 10));
                if (iU < 16) {
                    iU = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                for (Object obj : listD1) {
                    linkedHashMap.put(((m81) obj).a, obj);
                    list2 = list2;
                }
                List list3 = list2;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                m81 m81Var = (m81) linkedHashMap2.get(strG);
                ?? Z2 = Z2(str5);
                if (pw0.s0(Z2)) {
                    Z2 = m81Var != null ? m81Var.A : list3;
                    if (Z2 == 0) {
                        Z2 = "";
                    }
                }
                String str8 = Z2;
                String string3 = pw0.L0(str2).toString();
                if (pw0.s0(string3)) {
                    string3 = "wireguard";
                }
                String str9 = string3;
                if (m81Var == null || (str6 = m81Var.f) == null || pw0.s0(str6)) {
                    str6 = "verified-config";
                }
                String str10 = str6;
                long j = m81Var != null ? m81Var.h : jCurrentTimeMillis;
                if (m81Var != null && (i4 = m81Var.l) >= 1) {
                    i5 = i4;
                }
                int i6 = i5;
                if (m81Var != null) {
                    i2 = m81Var.p;
                    list = list3;
                } else {
                    list = list3;
                    i2 = 0;
                }
                if (m81Var != null) {
                    str7 = str9;
                    i3 = m81Var.q;
                } else {
                    str7 = str9;
                    i3 = 0;
                }
                double d = m81Var != null ? m81Var.r : 0.0d;
                long j2 = m81Var != null ? m81Var.s : 0L;
                int i7 = m81Var != null ? m81Var.t : 0;
                if (m81Var != null) {
                    list = m81Var.B;
                }
                if (list == null) {
                    list = au.d;
                }
                m81 m81VarK = k(new m81(strG, str7, string, strY0, i, str10, string2, j, jCurrentTimeMillis, 0, i6, strU1, true, i2, i3, d, j2, i7, str8, tfVar.C5(list, i, true, 0, 0, 0.0d, jCurrentTimeMillis), 66061824), m81Var);
                linkedHashMap2.put(strG, m81VarK);
                tfVar.F4(ig.M0(linkedHashMap2.values()));
                return m81VarK;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String e3(String str) {
        String lowerCase;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public static void e4(tf tfVar) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (E) {
            try {
                List listD1 = tfVar.D1(null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD1) {
                    if (((m81) obj).n) {
                        arrayList.add(obj);
                    }
                }
                List listD12 = tfVar.D1(null);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listD12) {
                    if (((m81) obj2).o) {
                        arrayList2.add(obj2);
                    }
                }
                List listC0 = jg.c0("strategy_exact|", "strategy_mode_port|", "strategy_mode|", "strategy_net_exact|", "strategy_net_mode_port|", "strategy_net_mode|", "strategy_exit|", "registration_route|", "traffic_mask_stats|");
                List listC02 = jg.c0("wifi_stable_last_success_", "cell_stable_last_success_", "eth_stable_last_success_", "other_stable_last_success_");
                SharedPreferences.Editor editorEdit = tfVar.b.edit();
                editorEdit.remove("last_success_port");
                editorEdit.remove("last_success_protocol");
                editorEdit.remove("last_success_at");
                editorEdit.remove("last_success_endpoint");
                editorEdit.remove("last_success_mode");
                editorEdit.remove("stable_last_success_port");
                editorEdit.remove("stable_last_success_protocol");
                editorEdit.remove("stable_last_success_at");
                editorEdit.remove("stable_last_success_endpoint");
                editorEdit.remove("stable_last_success_mode");
                editorEdit.remove("stable_last_success_network_signature");
                editorEdit.remove("masque_transport_failed_at");
                editorEdit.remove("masque_transport_failed_count");
                editorEdit.remove("masque_bootstrap_failed_at");
                editorEdit.remove("warp_verified_seeds_version");
                editorEdit.remove("restart_session_json");
                editorEdit.remove("soft_reapply_pending_until");
                editorEdit.remove("transient_connecting_pending_until");
                editorEdit.remove("restricted_mobile_network_id");
                editorEdit.remove("restricted_mobile_detected");
                editorEdit.remove("restricted_mobile_checked_at");
                Set<String> setKeySet = tfVar.b.getAll().keySet();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = setKeySet.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = (String) next;
                    if (!listC0.isEmpty()) {
                        Iterator it2 = listC0.iterator();
                        while (it2.hasNext()) {
                            if (xw0.j0(str, (String) it2.next(), false)) {
                                break;
                            }
                        }
                    }
                    if (!listC02.isEmpty()) {
                        Iterator it3 = listC02.iterator();
                        while (it3.hasNext()) {
                            if (xw0.j0(str, (String) it3.next(), false)) {
                                arrayList3.add(next);
                                break;
                            }
                        }
                    }
                }
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    editorEdit.remove((String) obj3);
                }
                editorEdit.remove("private_key");
                editorEdit.remove("public_key");
                editorEdit.remove("ipv4");
                editorEdit.remove("ipv6");
                editorEdit.remove("peer_pub");
                editorEdit.remove("peer_endpoint");
                editorEdit.remove("reserved");
                editorEdit.remove("access_token");
                editorEdit.remove("device_id");
                editorEdit.remove("license");
                editorEdit.remove("is_registered");
                editorEdit.apply();
                tfVar.t4(null);
                ArrayList arrayListC0 = ig.C0(arrayList, arrayList2);
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayListC0.size();
                while (i < size2) {
                    Object obj4 = arrayListC0.get(i);
                    i++;
                    if (hashSet.add(((m81) obj4).a)) {
                        arrayList4.add(obj4);
                    }
                }
                tfVar.F4(arrayList4);
                tfVar.R();
                tfVar.y();
                tfVar.c5(null, null);
                tfVar.h5(null);
                tfVar.b.edit().putLong("warp_cold_reset_at", jCurrentTimeMillis).remove("warp_full_cycle_failed_count").remove("warp_full_cycle_failed_at").apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String f3(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String lowerCase = pw0.H0(pw0.H0(pw0.H0(pw0.x0(pw0.x0(string, "https://"), "http://"), '/'), '?'), '#').toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (pw0.s0(lowerCase)) {
            return "ads.max.ru";
        }
        String strM0 = pw0.M0(lowerCase, '.');
        if (pw0.s0(strM0)) {
            return "ads.max.ru";
        }
        Pattern patternCompile = Pattern.compile("^[a-z0-9.-]+$");
        patternCompile.getClass();
        return (!patternCompile.matcher(strM0).matches() || !pw0.m0(strM0, '.') || pw0.l0(strM0, "..", false) || xw0.j0(strM0, "-", false) || xw0.c0(strM0, "-", false)) ? "ads.max.ru" : strM0;
    }

    public static String g(int i, String str, String str2, String str3, String str4) {
        String strH = h(i, str, str2, str3);
        byte[] bytes = pw0.L0(str4).toString().getBytes(rd.a);
        bytes.getClass();
        String string = UUID.nameUUIDFromBytes(bytes).toString();
        string.getClass();
        return "user|" + strH + '|' + pw0.H0(string, '-');
    }

    public static String g3(String str) {
        String lowerCase;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return a40.a(lowerCase, "custom") ? "custom" : "auto";
    }

    public static String h(int i, String str, String str2, String str3) {
        String strD3 = d3(str3);
        String str4 = e3(str) + '|' + T2(str2) + '|' + i;
        if (strD3.equals("default")) {
            return str4;
        }
        return strD3 + '|' + str4;
    }

    public static boolean h2(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = tfVar.b.getLong("masque_transport_failed_at", 0L);
        return j > 0 && jCurrentTimeMillis - j < 600000;
    }

    public static String h3(String str) {
        String lowerCase;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            return "";
        }
        int iHashCode = lowerCase.hashCode();
        return iHashCode != -1349088399 ? iHashCode != -1243020381 ? (iHashCode == -919652293 && lowerCase.equals("russia")) ? "russia" : "" : lowerCase.equals("global") ? "global" : "" : !lowerCase.equals("custom") ? "" : "custom";
    }

    public static List h4(String str, String str2) {
        int i = 0;
        List listB0 = pw0.B0(Q2(str, str2), new char[]{','}, 6);
        ArrayList arrayList = new ArrayList(kg.h0(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            gg0.p((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!pw0.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return ig.M0(ig.O0(arrayList2));
    }

    public static void i(tf tfVar, String str, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        tfVar.b.edit().putString("restricted_mobile_network_id", str).putBoolean("restricted_mobile_detected", z).putLong("restricted_mobile_checked_at", jCurrentTimeMillis).commit();
    }

    public static int i3(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = tfVar.b;
        int i = sharedPreferences.getInt("warp_full_cycle_failed_count", 0) + 1;
        if (i > 8) {
            i = 8;
        }
        sharedPreferences.edit().putInt("warp_full_cycle_failed_count", i).putLong("warp_full_cycle_failed_at", jCurrentTimeMillis).apply();
        return i;
    }

    public static boolean j(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = tfVar.b.getLong("warp_cold_reset_at", 0L);
        return j <= 0 || jCurrentTimeMillis - j >= 600000;
    }

    public static boolean j2(tf tfVar, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strY2 = Y2(str);
        String strV2 = V2(str2);
        if (!pw0.s0(strY2) && !pw0.s0(strV2)) {
            String strJ3 = j3(strY2, strV2);
            long jO3 = tfVar.o3(strJ3);
            if (jO3 > 0) {
                if (jO3 > jCurrentTimeMillis) {
                    return true;
                }
                tfVar.J(new te(strJ3, 3));
                return false;
            }
        }
        return false;
    }

    public static String j3(String str, String str2) {
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strV2 = V2(str2);
        if (pw0.s0(strV2)) {
            strV2 = "unknown";
        }
        return "opera_api_profile_failure_" + strY2 + '_' + strV2;
    }

    public static boolean j5(tf tfVar, boolean z) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strH0 = tfVar.H0();
        if (strH0 != null && !pw0.s0(strH0)) {
            return false;
        }
        if (z) {
            return true;
        }
        long j = tfVar.b.getLong("warp_identity_backfill_failed_at", 0L);
        return j <= 0 || jCurrentTimeMillis - j >= tfVar.A;
    }

    public static m81 k(m81 m81Var, m81 m81Var2) {
        return m81Var2 == null ? m81Var : m81.a(m81Var, null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, m81Var2.u, m81Var2.v, m81Var2.w, m81Var2.x, m81Var2.y, m81Var2.z, null, null, 202375167);
    }

    public static boolean k2(String str) {
        String string = pw0.L0(str).toString();
        if (string != null) {
            String upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (xw0.j0(upperCase, "OPERA", false)) {
                return true;
            }
        }
        return false;
    }

    public static String k3(String str) {
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        return "opera_api_profile_".concat(strY2);
    }

    public static String k4(JSONObject jSONObject, int i, String str, String str2, int i2, String str3, boolean z, boolean z2, String str4) {
        String strOptString = jSONObject.optString("id");
        if (strOptString == null) {
            strOptString = "";
        }
        String string = pw0.L0(strOptString).toString();
        return z ? pw0.s0(string) ? c40.k("manual-", i) : string : z2 ? xw0.j0(string, "user|", false) ? string : g(i2, str, str2, str3, str4) : pw0.s0(string) ? h(i2, str, str2, str3) : string;
    }

    public static String l(m81 m81Var, m81 m81Var2) {
        String strZ2 = Z2(m81Var.A);
        String strZ22 = Z2(m81Var2.A);
        if (!pw0.s0(strZ22)) {
            if (!pw0.s0(strZ2)) {
                if (Math.max(m81Var2.i, m81Var2.s) >= Math.max(m81Var.i, m81Var.s)) {
                }
            }
            return strZ22;
        }
        return strZ2;
    }

    public static boolean l2(tf tfVar, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        str2.getClass();
        String strY2 = Y2(str);
        String strW2 = W2(str2);
        if (!pw0.s0(strY2) && !pw0.s0(strW2)) {
            String strM3 = m3(strY2, strW2);
            long jO3 = tfVar.o3(strM3);
            if (jO3 > 0) {
                if (jO3 > jCurrentTimeMillis) {
                    return true;
                }
                tfVar.J(new te(strM3, 2));
                return false;
            }
        }
        return false;
    }

    public static String l3(String str, String str2, String str3, String str4) {
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strV2 = V2(str4);
        if (pw0.s0(strV2)) {
            strV2 = "unknown";
        }
        String strW2 = W2(str3);
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strW2, locale);
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strJ).replaceAll("_");
        strReplaceAll.getClass();
        String strM0 = pw0.M0(strReplaceAll, '_');
        if (pw0.s0(strM0)) {
            strM0 = "direct";
        }
        String strX2 = X2(str2);
        Pattern patternCompile2 = Pattern.compile("[^a-z0-9]+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strX2).replaceAll("_");
        strReplaceAll2.getClass();
        String strM02 = pw0.M0(strReplaceAll2, '_');
        if (pw0.s0(strM02)) {
            strM02 = "hostless";
        }
        return "opera_launch_plan_" + strY2 + '_' + strV2 + '_' + strM0 + '_' + strM02;
    }

    public static boolean l5(tf tfVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = tfVar.b;
        long j = sharedPreferences.getLong("masque_transport_failed_at", 0L);
        return j > 0 && sharedPreferences.getInt("masque_transport_failed_count", 0) >= 2 && jCurrentTimeMillis - j < 25000;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02f2 A[PHI: r4
      0x02f2: PHI (r4v13 int) = (r4v8 int), (r4v14 int) binds: [B:142:0x035e, B:111:0x02f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0309 A[PHI: r4
      0x0309: PHI (r4v11 int) = (r4v8 int), (r4v14 int) binds: [B:138:0x0356, B:116:0x0307] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0330 A[PHI: r4
      0x0330: PHI (r4v10 int) = (r4v8 int), (r4v14 int) binds: [B:134:0x034e, B:125:0x032e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0341 A[PHI: r4
      0x0341: PHI (r4v9 int) = (r4v8 int), (r4v14 int) binds: [B:136:0x0352, B:129:0x033f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0657  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double m1(defpackage.tf r55, java.lang.String r56, java.lang.String r57, java.lang.String r58, int r59, java.lang.String r60, int r61) {
        /*
            Method dump skipped, instructions count: 1687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.m1(tf, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int):double");
    }

    public static boolean m2(String str, String str2) {
        if (e3(str).equalsIgnoreCase("masque")) {
            return qs0.V("masque-v4", "masque-v6").contains(e3(str2));
        }
        return false;
    }

    public static String m3(String str, String str2) {
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strW2 = W2(str2);
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strW2, locale);
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strJ).replaceAll("_");
        strReplaceAll.getClass();
        String strM0 = pw0.M0(strReplaceAll, '_');
        if (pw0.s0(strM0)) {
            strM0 = "unknown";
        }
        return "opera_pinned_endpoint_failure_" + strY2 + '_' + strM0;
    }

    public static boolean n2(String str, String str2, boolean z, boolean z2, String str3) {
        if (!V1(str, str2, z, z2, str3)) {
            return false;
        }
        if (z || z2 || m2(str, str3)) {
            return true;
        }
        return xw0.d0(str3, "bundled-seed");
    }

    public static String n3(String str, String str2, String str3, String str4) {
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strV2 = V2(str4);
        if (pw0.s0(strV2)) {
            strV2 = "unknown";
        }
        String strW2 = W2(str3);
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strW2, locale);
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strJ).replaceAll("_");
        strReplaceAll.getClass();
        String strM0 = pw0.M0(strReplaceAll, '_');
        if (pw0.s0(strM0)) {
            strM0 = "direct";
        }
        String strX2 = X2(str2);
        Pattern patternCompile2 = Pattern.compile("[^a-z0-9]+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strX2).replaceAll("_");
        strReplaceAll2.getClass();
        String strM02 = pw0.M0(strReplaceAll2, '_');
        if (pw0.s0(strM02)) {
            strM02 = "hostless";
        }
        return "opera_registration_plan_" + strY2 + '_' + strV2 + '_' + strM0 + '_' + strM02;
    }

    public static List p5(tf tfVar, AbstractList abstractList) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : abstractList) {
            if (hashSet.add(((m81) obj).a)) {
                arrayList.add(obj);
            }
        }
        return ig.G0(arrayList, new e9(16, new e9(15, new e9(14, new e9(13, new e9(19, new of(new e9(18, new sf(new of(new of(new of(new sf(new sf(new sf(new e9(17, new c4(9)), tfVar, jCurrentTimeMillis, 0), tfVar, jCurrentTimeMillis, 1), tfVar, jCurrentTimeMillis, 2), 8, tfVar), 5, tfVar), 6, tfVar), tfVar, jCurrentTimeMillis, 3)), 7, tfVar)))))));
    }

    public static final boolean q(int i, int i2, tf tfVar, String str, String str2, String str3, String str4, String str5, String str6) {
        if (i2 == i && T2(str5).equalsIgnoreCase(str) && e3(str4).equalsIgnoreCase(str2)) {
            return pw0.s0(str3) || e3(str6).equalsIgnoreCase(str3);
        }
        return false;
    }

    public static List q3(JSONArray jSONArray) {
        Object rq0Var;
        if (jSONArray == null) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("host");
                strOptString.getClass();
                String string = pw0.L0(strOptString).toString();
                if (!pw0.s0(string)) {
                    try {
                        String strOptString2 = jSONObjectOptJSONObject.optString("kind");
                        strOptString2.getClass();
                        rq0Var = vz.valueOf(strOptString2);
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    if (rq0Var instanceof rq0) {
                        rq0Var = vz.k;
                    }
                    String strOptString3 = jSONObjectOptJSONObject.optString("iface");
                    strOptString3.getClass();
                    arrayList.add(new tz(string, pw0.L0(strOptString3).toString(), (vz) rq0Var));
                }
            }
        }
        return arrayList;
    }

    public static String q5() {
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String str = (String) o8.T(strArr);
        if (str == null) {
            str = "";
        }
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, str, locale);
        String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
        strArr2.getClass();
        return (strArr2.length != 0 && pw0.l0(strJ, "arm", false)) ? "arm64" : (strArr2.length == 0 && pw0.l0(strJ, "arm", false)) ? "arm32" : pw0.l0(strJ, "x86_64", false) ? "x64" : pw0.l0(strJ, "x86", false) ? "x86" : pw0.s0(strJ) ? "generic" : strJ;
    }

    public static void r4(tf tfVar, String str, String str2, String str3) throws JSONException, IOException {
        String upperCase;
        String upperCase2;
        String string;
        String string2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        String strS5 = null;
        String string3 = str != null ? pw0.L0(str).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        if (str2 == null || (string2 = pw0.L0(str2).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        if (upperCase == null) {
            upperCase = "";
        }
        if (str3 == null || (string = pw0.L0(str3).toString()) == null) {
            upperCase2 = null;
        } else {
            upperCase2 = string.toUpperCase(Locale.ROOT);
            upperCase2.getClass();
        }
        String str4 = upperCase2 != null ? upperCase2 : "";
        if (pw0.s0(string3) && pw0.s0(upperCase) && pw0.s0(str4)) {
            return;
        }
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        editorEdit.putString("last_exit_ip", string3);
        editorEdit.putString("last_exit_country", upperCase);
        editorEdit.putString("last_exit_colo", str4);
        editorEdit.putLong("last_exit_observed_at", jCurrentTimeMillis);
        String strE3 = e3(tfVar.w0());
        String strT2 = T2(tfVar.v0());
        int iX0 = tfVar.x0();
        if (!pw0.s0(strE3) && !pw0.s0(strT2) && 1 <= iX0 && iX0 < 65536) {
            String str5 = "masque";
            if (!e3(tfVar.y0()).equals("masque") && !xw0.j0(strE3, "masque", false)) {
                str5 = "wireguard";
            }
            strS5 = s5(iX0, str5, strE3, strT2);
        }
        if (strS5 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("country", upperCase);
            jSONObject.put("colo", str4);
            jSONObject.put("ip", string3);
            jSONObject.put("observed_at", jCurrentTimeMillis);
            String string4 = jSONObject.toString();
            string4.getClass();
            editorEdit.putString(strS5, string4);
        }
        editorEdit.apply();
        AtomicFile atomicFile = tfVar.i;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ip", string3);
        jSONObject2.put("country", upperCase);
        jSONObject2.put("colo", str4);
        jSONObject2.put("observed_at", jCurrentTimeMillis);
        String string5 = jSONObject2.toString();
        string5.getClass();
        K5(atomicFile, string5);
    }

    public static String r5(int i, String str, String str2, String str3, String str4) {
        String strD3 = d3(str4);
        if (strD3.equals("default")) {
            return "strategy_exact|" + q5() + '|' + str + '|' + str2 + '|' + str3 + '|' + i;
        }
        return "strategy_exact|" + q5() + '|' + strD3 + '|' + str + '|' + str2 + '|' + str3 + '|' + i;
    }

    public static void s4(tf tfVar, boolean z, String str, String str2, List list, int i) throws JSONException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((i & 32) != 0) {
            list = au.d;
        }
        tfVar.getClass();
        str2.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enabled", tfVar.g2());
        jSONObject.put("running", z);
        jSONObject.put("backend", pw0.L0(str).toString());
        String string = pw0.L0(str2).toString();
        if (pw0.s0(string)) {
            string = "127.0.0.1";
        }
        jSONObject.put("host", string);
        jSONObject.put("port", 1370);
        jSONObject.put("observed_at", jCurrentTimeMillis);
        JSONArray jSONArray = new JSONArray();
        for (tz tzVar : list) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("host", tzVar.a);
            jSONObject2.put("iface", tzVar.b);
            jSONObject2.put("kind", tzVar.c.name());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("endpoints", jSONArray);
        String string2 = jSONObject.toString();
        string2.getClass();
        tfVar.b.edit().putString("local_proxy_status_json", string2).commit();
        K5(tfVar.g, string2);
    }

    public static String s5(int i, String str, String str2, String str3) {
        return "strategy_exit|" + q5() + '|' + str + '|' + str2 + '|' + str3 + '|' + i;
    }

    public static String t5(String str, String str2, String str3) {
        String strD3 = d3(str3);
        if (strD3.equals("default")) {
            return "strategy_mode|" + q5() + '|' + str + '|' + str2;
        }
        return "strategy_mode|" + q5() + '|' + strD3 + '|' + str + '|' + str2;
    }

    public static l11 u1(tf tfVar) {
        int iOptInt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectY3 = y3(tfVar.w);
        if (jSONObjectY3 == null) {
            return null;
        }
        long jOptLong = jSONObjectY3.optLong("observed_at", 0L);
        if (jOptLong <= 0 || jCurrentTimeMillis - jOptLong > 8000 || (iOptInt = jSONObjectY3.optInt("latency_ms", -1)) < 0) {
            return null;
        }
        String strOptString = jSONObjectY3.optString("transport");
        if (strOptString == null) {
            strOptString = "";
        }
        return new l11(iOptInt, jOptLong, strOptString);
    }

    public static String u5(int i, String str, String str2, String str3) {
        String strD3 = d3(str3);
        if (strD3.equals("default")) {
            return "strategy_mode_port|" + q5() + '|' + str + '|' + str2 + '|' + i;
        }
        return "strategy_mode_port|" + q5() + '|' + strD3 + '|' + str + '|' + str2 + '|' + i;
    }

    public static void v3(int i, tf tfVar, String str) throws JSONException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicFile atomicFile = tfVar.w;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("latency_ms", i);
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        jSONObject.put("transport", upperCase);
        jSONObject.put("observed_at", jCurrentTimeMillis);
        String string2 = jSONObject.toString();
        string2.getClass();
        K5(atomicFile, string2);
    }

    public static void v4(tf tfVar, g71 g71Var) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tfVar.getClass();
        String str = g71Var.i;
        String str2 = g71Var.h;
        if (str2 == null || pw0.s0(str2) || str == null || pw0.s0(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("private_key", g71Var.a);
        jSONObject.put("public_key", g71Var.b);
        jSONObject.put("ipv4", g71Var.c);
        jSONObject.put("ipv6", g71Var.d);
        jSONObject.put("peer_pub", g71Var.e);
        jSONObject.put("peer_endpoint", g71Var.f);
        String strA3 = a3(g71Var.g);
        if (strA3 == null) {
            strA3 = "";
        }
        jSONObject.put("reserved", strA3);
        jSONObject.put("access_token", str2);
        jSONObject.put("device_id", str);
        String str3 = g71Var.j;
        jSONObject.put("license", str3 != null ? str3 : "");
        jSONObject.put("obtained_at", jCurrentTimeMillis);
        tfVar.b.edit().putString("reserve_warp_identity_json", jSONObject.toString()).remove("warp_identity_backfill_failed_at").commit();
    }

    public static String v5(String str, String str2, String str3, int i, String str4, String str5) {
        String strD3 = d3(str5);
        if (strD3.equals("default")) {
            return "strategy_net_exact|" + q5() + '|' + str4 + '|' + str + '|' + str2 + '|' + str3 + '|' + i;
        }
        return "strategy_net_exact|" + q5() + '|' + str4 + '|' + strD3 + '|' + str + '|' + str2 + '|' + str3 + '|' + i;
    }

    public static String w5(String str, String str2, String str3, String str4) {
        String strD3 = d3(str4);
        if (strD3.equals("default")) {
            return "strategy_net_mode|" + q5() + '|' + str3 + '|' + str + '|' + str2;
        }
        return "strategy_net_mode|" + q5() + '|' + str3 + '|' + strD3 + '|' + str + '|' + str2;
    }

    public static String x2(int i, String str, String str2, String str3) {
        return "strategy_exact|" + str + '|' + str2 + '|' + str3 + '|' + i;
    }

    public static String x3(AtomicFile atomicFile) {
        Object rq0Var;
        Object rq0Var2;
        try {
            File baseFile = atomicFile.getBaseFile();
            baseFile.getClass();
            rq0Var = rv.i0(baseFile, rd.a);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        String str = (String) rq0Var;
        if (str != null && !pw0.s0(str)) {
            return str;
        }
        File file = new File(atomicFile.getBaseFile().getPath() + ".bak");
        try {
            if (!file.exists()) {
                file = null;
            }
            rq0Var2 = file != null ? rv.i0(file, rd.a) : null;
        } catch (Throwable th2) {
            rq0Var2 = new rq0(th2);
        }
        String str2 = (String) (rq0Var2 instanceof rq0 ? null : rq0Var2);
        return str2 == null ? "" : str2;
    }

    public static String x5(int i, String str, String str2, String str3, String str4) {
        String strD3 = d3(str4);
        if (strD3.equals("default")) {
            return "strategy_net_mode_port|" + q5() + '|' + str3 + '|' + str + '|' + str2 + '|' + i;
        }
        return "strategy_net_mode_port|" + q5() + '|' + str3 + '|' + strD3 + '|' + str + '|' + str2 + '|' + i;
    }

    public static String y2(String str, String str2) {
        return "strategy_mode|" + str + '|' + str2;
    }

    public static JSONObject y3(AtomicFile atomicFile) {
        String strX3 = x3(atomicFile);
        if (pw0.s0(strX3)) {
            return null;
        }
        try {
            return new JSONObject(strX3);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void y4(tf tfVar, String str, String str2, int i, int i2, String str3, String str4, int i3) {
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        tfVar.x4(str, str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4, null);
    }

    public static String z2(int i, String str, String str2) {
        return "strategy_mode_port|" + str + '|' + str2 + '|' + i;
    }

    public static void z4(tf tfVar, int i, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        str.getClass();
        SharedPreferences.Editor editorEdit = tfVar.b.edit();
        editorEdit.putInt("stable_last_success_port", i);
        editorEdit.putString("stable_last_success_protocol", str);
        editorEdit.putLong("stable_last_success_at", jCurrentTimeMillis);
        if (str3 == null || pw0.s0(str3)) {
            editorEdit.remove("stable_last_success_mode");
        } else {
            editorEdit.putString("stable_last_success_mode", str3);
        }
        if (pw0.s0(str2)) {
            editorEdit.remove("stable_last_success_endpoint");
        } else {
            editorEdit.putString("stable_last_success_endpoint", str2);
        }
        if (pw0.s0("")) {
            editorEdit.remove("stable_last_success_network_signature");
        } else {
            editorEdit.putString("stable_last_success_network_signature", "");
        }
        String strC3 = c3(null);
        if (strC3 != null) {
            editorEdit.putInt(strC3.concat("_stable_last_success_port"), i);
            editorEdit.putString(strC3.concat("_stable_last_success_protocol"), str);
            editorEdit.putLong(strC3.concat("_stable_last_success_at"), jCurrentTimeMillis);
            if (str3 == null || pw0.s0(str3)) {
                editorEdit.remove(strC3.concat("_stable_last_success_mode"));
            } else {
                editorEdit.putString(strC3.concat("_stable_last_success_mode"), str3);
            }
            if (pw0.s0(str2)) {
                editorEdit.remove(strC3.concat("_stable_last_success_endpoint"));
            } else {
                editorEdit.putString(strC3.concat("_stable_last_success_endpoint"), str2);
            }
            if (pw0.s0("")) {
                editorEdit.remove(strC3.concat("_stable_last_success_network_signature"));
            } else {
                editorEdit.putString(strC3.concat("_stable_last_success_network_signature"), "");
            }
        }
        editorEdit.apply();
    }

    public final void A() {
        this.b.edit().remove("warp_full_cycle_failed_count").remove("warp_full_cycle_failed_at").apply();
    }

    public final String A0() {
        String string = this.b.getString("app_update_last_version", "");
        return string == null ? "" : string;
    }

    public final z71 A1() {
        String strX3 = x3(this.d);
        if (pw0.s0(strX3)) {
            strX3 = null;
        }
        if (strX3 == null && (strX3 = this.b.getString("warp_discovery_snapshot", null)) == null) {
            strX3 = "";
        }
        if (!pw0.s0(strX3)) {
            try {
                JSONObject jSONObject = new JSONObject(strX3);
                boolean zOptBoolean = jSONObject.optBoolean("running", false);
                int iOptInt = jSONObject.optInt("found_count", 0);
                if (iOptInt < 0) {
                    iOptInt = 0;
                }
                String strOptString = jSONObject.optString("message");
                if (strOptString == null) {
                    strOptString = "";
                }
                int iOptInt2 = jSONObject.optInt("ordinal", 0);
                int i = iOptInt2 < 0 ? 0 : iOptInt2;
                int iOptInt3 = jSONObject.optInt("total", 0);
                return new z71(zOptBoolean, iOptInt, strOptString, i, iOptInt3 < 0 ? 0 : iOptInt3, jSONObject.optLong("observed_at", 0L));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List A2(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.A2(java.lang.String):java.util.List");
    }

    public final JSONObject A3() throws JSONException, IOException {
        AtomicFile atomicFile = this.k;
        JSONObject jSONObjectY3 = y3(atomicFile);
        if (jSONObjectY3 != null) {
            return jSONObjectY3;
        }
        if (atomicFile.getBaseFile().exists()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("only_mode", false);
            jSONObject.put("protocol", "auto");
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        SharedPreferences sharedPreferences = this.b;
        jSONObject2.put("only_mode", sharedPreferences.getBoolean("warp_imported_only_mode", false));
        jSONObject2.put("protocol", U2(sharedPreferences.getString("imported_protocol_preference", "auto")));
        String string = jSONObject2.toString();
        string.getClass();
        K5(atomicFile, string);
        return jSONObject2;
    }

    public final void A4(int i, String str, String str2, String str3) {
        str.getClass();
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putInt("last_success_port", i);
        editorEdit.putString("last_success_protocol", str);
        editorEdit.putLong("last_success_at", System.currentTimeMillis());
        if (str3 == null || pw0.s0(str3)) {
            editorEdit.remove("last_success_mode");
        } else {
            editorEdit.putString("last_success_mode", str3);
        }
        if (str.equalsIgnoreCase("MASQUE")) {
            editorEdit.remove("masque_transport_failed_at");
            editorEdit.remove("masque_transport_failed_count");
        }
        if (!pw0.s0(str2)) {
            editorEdit.putString("last_success_endpoint", str2);
        }
        editorEdit.apply();
    }

    public final void B(int i, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        synchronized (E) {
            if (1 > i || i >= 65536) {
                return;
            }
            try {
                String string = pw0.L0(str2).toString();
                String strY0 = pw0.y0(pw0.x0(pw0.L0(str3).toString(), "["), "]");
                if (!pw0.s0(string) && !pw0.s0(strY0)) {
                    if (W1(string)) {
                        String string2 = pw0.L0(str).toString();
                        if (pw0.s0(string2)) {
                            string2 = "wireguard";
                        }
                        String strH = h(i, string, strY0, U1(string, str4));
                        List listD1 = D1(null);
                        int iU = na0.U(kg.h0(listD1, 10));
                        if (iU < 16) {
                            iU = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                        for (Object obj : listD1) {
                            linkedHashMap.put(((m81) obj).a, obj);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                        m81 m81Var = (m81) linkedHashMap2.get(strH);
                        if (m81Var == null) {
                            return;
                        }
                        if (n2(string2, strY0, m81Var.n, m81Var.o, m81Var.f)) {
                            if (pw0.s0(m81Var.A)) {
                                return;
                            }
                            linkedHashMap2.put(strH, m81.a(m81Var, null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, 0, 0, 0, 0L, 0L, 0L, "", null, 201326591));
                            F4(ig.M0(linkedHashMap2.values()));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Boolean B0(long j) {
        SharedPreferences sharedPreferences = this.b;
        long j2 = sharedPreferences.getLong("restricted_mobile_checked_at", 0L);
        if (j2 <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        long j3 = jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L;
        if (j < 1000) {
            j = 1000;
        }
        if (j3 > j) {
            return null;
        }
        return Boolean.valueOf(sharedPreferences.getBoolean("restricted_mobile_detected", false));
    }

    public final String B1() {
        String strOptString = M3().optString("license");
        strOptString.getClass();
        return pw0.L0(strOptString).toString();
    }

    public final g71 B2() {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences.getBoolean("is_registered", false)) {
            String string = sharedPreferences.getString("private_key", "");
            if (string == null) {
                string = "";
            }
            String string2 = sharedPreferences.getString("public_key", "");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = sharedPreferences.getString("ipv4", "");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = sharedPreferences.getString("ipv6", "");
            if (string4 == null) {
                string4 = "";
            }
            String string5 = sharedPreferences.getString("peer_pub", "");
            if (string5 == null) {
                string5 = "";
            }
            String string6 = sharedPreferences.getString("peer_endpoint", "");
            if (string6 == null) {
                string6 = "";
            }
            String str = string;
            g71 g71Var = new g71(str, string2, string3, string4, string5, string6, a3(sharedPreferences.getString("reserved", null)), sharedPreferences.getString("access_token", null), sharedPreferences.getString("device_id", null), sharedPreferences.getString("license", null), H0());
            if (!pw0.s0(str) && !pw0.s0(string2) && !pw0.s0(string3) && !pw0.s0(string4) && !pw0.s0(string5) && !pw0.s0(string6)) {
                return g71Var;
            }
        }
        return null;
    }

    public final gf B3(String str) {
        String strP3 = p3(str);
        if (pw0.s0(strP3)) {
            return new gf();
        }
        try {
            JSONObject jSONObject = new JSONObject(strP3);
            return new gf(jSONObject.optInt("attempts", 0), jSONObject.optInt("successes", 0), jSONObject.optInt("failures", 0), jSONObject.optInt("consecutive_failures", 0), jSONObject.optDouble("avg_success_ms", 0.0d), jSONObject.optLong("last_success_at", 0L), jSONObject.optLong("last_failure_at", 0L));
        } catch (Exception unused) {
            return new gf();
        }
    }

    public final boolean C() {
        SharedPreferences sharedPreferences = this.b;
        if (!sharedPreferences.getBoolean("warp_debug_skip_fast_proxy_once", false)) {
            return false;
        }
        gg0.l(sharedPreferences, "warp_debug_skip_fast_proxy_once", false);
        return true;
    }

    public final String C0() {
        String strOptString;
        JSONObject jSONObjectY3 = y3(this.h);
        if (jSONObjectY3 != null && (strOptString = jSONObjectY3.optString("password")) != null) {
            if (pw0.s0(strOptString)) {
                strOptString = null;
            }
            if (strOptString != null) {
                return strOptString;
            }
        }
        String string = this.b.getString("local_proxy_password", "");
        return string == null ? "" : string;
    }

    public final String C1() {
        String strOptString = J3().optString("warp_active_host");
        if (!pw0.s0(strOptString)) {
            return strOptString;
        }
        String string = this.b.getString("warp_traffic_mask_active_host", "");
        return string == null ? "" : string;
    }

    public final hf C3(String str) {
        String strP3 = p3(str);
        if (pw0.s0(strP3)) {
            return new hf();
        }
        try {
            JSONObject jSONObject = new JSONObject(strP3);
            return new hf(jSONObject.optInt("attempts", 0), jSONObject.optInt("successes", 0), jSONObject.optInt("failures", 0), jSONObject.optInt("consecutive_failures", 0), jSONObject.optDouble("avg_success_ms", 0.0d), jSONObject.optLong("last_success_at", 0L), jSONObject.optLong("last_failure_at", 0L));
        } catch (Exception unused) {
            return new hf();
        }
    }

    public final void C4(u61 u61Var) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", pw0.L0(u61Var.a).toString());
        jSONObject.put("title", pw0.L0(u61Var.b).toString());
        jSONObject.put("etag", u61Var.c);
        jSONObject.put("last_modified", u61Var.d);
        int i = u61Var.e;
        if (i < 0) {
            i = 0;
        }
        jSONObject.put("update_interval_hours", i);
        jSONObject.put("last_checked_at", u61Var.f);
        jSONObject.put("last_changed_at", u61Var.g);
        jSONObject.put("last_status", u61Var.h);
        jSONObject.put("known_identities", new JSONArray((Collection) u61Var.i).toString());
        String string = jSONObject.toString();
        string.getClass();
        K5(this.x, string);
    }

    public final List C5(List list, int i, boolean z, int i2, int i3, double d, long j) {
        Object next;
        Double d2 = null;
        if (1 > i || i >= 65536) {
            return o5(list, null);
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((j81) next).a == i) {
                break;
            }
        }
        j81 j81Var = (j81) next;
        if (j81Var == null) {
            j81Var = new j81(i, 0, 0, 0, 0, 0.0d, 0L, 0L);
        }
        double d3 = j81Var.f;
        int i4 = i2 < 0 ? 0 : i2;
        int iM = ym.m(i3, 0, i4 < i3 ? i3 : i4);
        Double dValueOf = Double.valueOf(d);
        if (Math.abs(d) <= Double.MAX_VALUE && d > 0.0d) {
            d2 = dValueOf;
        }
        double dDoubleValue = d2 != null ? d2.doubleValue() : d3;
        int i5 = j81Var.b;
        if (z) {
            i5++;
        }
        j81 j81Var2 = new j81(j81Var.a, i5, z ? 0 : j81Var.c + 1, i4 > 0 ? i4 : j81Var.d, i4 > 0 ? iM : j81Var.e, (iM <= 0 || dDoubleValue <= 0.0d) ? d3 : dDoubleValue, z ? j : j81Var.g, j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((j81) obj).a != i) {
                arrayList.add(obj);
            }
        }
        return o5(ig.D0(arrayList, j81Var2), Integer.valueOf(i));
    }

    public final int D() {
        List listD1 = D1(null);
        int i = 0;
        if (!listD1.isEmpty()) {
            Iterator it = listD1.iterator();
            while (it.hasNext()) {
                if (((m81) it.next()).o && (i = i + 1) < 0) {
                    jg.f0();
                    throw null;
                }
            }
        }
        return y1().size() + i;
    }

    public final o80 D0() {
        String strX3 = x3(this.g);
        if (pw0.s0(strX3)) {
            strX3 = null;
        }
        if (strX3 == null) {
            String string = this.b.getString("local_proxy_status_json", null);
            strX3 = string != null ? pw0.L0(string).toString() : null;
            if (strX3 == null) {
                strX3 = "";
            }
        }
        if (pw0.s0(strX3)) {
            return new o80(g2(), false, c1(), "127.0.0.1", 1370, 0L, au.d);
        }
        try {
            JSONObject jSONObject = new JSONObject(strX3);
            boolean zOptBoolean = jSONObject.optBoolean("enabled", g2());
            boolean zOptBoolean2 = jSONObject.optBoolean("running", false);
            String strOptString = jSONObject.optString("backend");
            strOptString.getClass();
            String string2 = pw0.L0(strOptString).toString();
            String strOptString2 = jSONObject.optString("host");
            strOptString2.getClass();
            String string3 = pw0.L0(strOptString2).toString();
            if (pw0.s0(string3)) {
                string3 = "127.0.0.1";
            }
            return new o80(zOptBoolean, zOptBoolean2, string2, string3, ym.m(jSONObject.optInt("port", 1370), 1, 65535), jSONObject.optLong("observed_at", 0L), q3(jSONObject.optJSONArray("endpoints")));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List D1(java.lang.String r50) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.D1(java.lang.String):java.util.List");
    }

    public final JSONObject D3() {
        File baseFile = this.y.getBaseFile();
        ug0 ug0Var = baseFile.exists() ? new ug0(Long.valueOf(baseFile.lastModified()), Long.valueOf(baseFile.length())) : new ug0(0L, 0L);
        JSONObject jSONObject = F;
        if (jSONObject != null && a40.a(G, ug0Var)) {
            return jSONObject;
        }
        JSONObject jSONObjectY3 = y3(this.y);
        if (jSONObjectY3 == null) {
            jSONObjectY3 = new JSONObject();
        }
        F = jSONObjectY3;
        G = ug0Var;
        return jSONObjectY3;
    }

    public final List E0(int i) {
        String string = this.b.getString("local_proxy_unauthorized_attempts_json", null);
        String string2 = string != null ? pw0.L0(string).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        if (!pw0.s0(string2)) {
            try {
                JSONArray jSONArray = new JSONArray(string2);
                w60 w60VarG = sn0.g();
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        long jOptLong = jSONObjectOptJSONObject.optLong("observed_at", 0L);
                        String strOptString = jSONObjectOptJSONObject.optString("protocol");
                        strOptString.getClass();
                        String string3 = pw0.L0(strOptString).toString();
                        String strOptString2 = jSONObjectOptJSONObject.optString("package_name");
                        strOptString2.getClass();
                        String string4 = pw0.L0(strOptString2).toString();
                        String strOptString3 = jSONObjectOptJSONObject.optString("app_label");
                        strOptString3.getClass();
                        String string5 = pw0.L0(strOptString3).toString();
                        String strOptString4 = jSONObjectOptJSONObject.optString("reason");
                        strOptString4.getClass();
                        w60VarG.add(new p80(jOptLong, string3, string4, string5, pw0.L0(strOptString4).toString()));
                    }
                }
                w60 w60VarD = sn0.d(w60VarG);
                if (i < 1) {
                    i = 1;
                }
                return ig.H0(w60VarD, i);
            } catch (Exception unused) {
            }
        }
        return au.d;
    }

    public final Set E3() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectY3 = y3(this.n);
        if (jSONObjectY3 == null || (jSONArrayOptJSONArray = jSONObjectY3.optJSONArray("ids")) == null) {
            return du.d;
        }
        w30 w30VarP = ym.P(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = w30VarP.iterator();
        while (true) {
            v30 v30Var = (v30) it;
            if (!v30Var.f) {
                return ig.P0(arrayList);
            }
            String strOptString = jSONArrayOptJSONArray.optString(v30Var.nextInt());
            strOptString.getClass();
            String string = pw0.L0(strOptString).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
    }

    public final void E4(int i, String str, String str2, String str3) {
        str.getClass();
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putInt("warp_last_success_port", i);
        editorEdit.putString("warp_last_success_protocol", str);
        editorEdit.putLong("warp_last_success_at", System.currentTimeMillis());
        if (str3 == null || pw0.s0(str3)) {
            editorEdit.remove("warp_last_success_mode");
        } else {
            editorEdit.putString("warp_last_success_mode", str3);
        }
        if (pw0.s0(str2)) {
            editorEdit.remove("warp_last_success_endpoint");
        } else {
            editorEdit.putString("warp_last_success_endpoint", str2);
        }
        editorEdit.apply();
    }

    public final void F(String str, String str2) {
        str2.getClass();
        String strW2 = W2(str2);
        if (pw0.s0(strW2)) {
            return;
        }
        List listL0 = L0(str);
        if (listL0.contains(strW2)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listL0) {
                if (!a40.a((String) obj, strW2)) {
                    arrayList.add(obj);
                }
            }
            u4(str, ig.D0(arrayList, strW2));
        }
    }

    public final String F0() {
        String strOptString;
        JSONObject jSONObjectY3 = y3(this.h);
        if (jSONObjectY3 != null && (strOptString = jSONObjectY3.optString("username")) != null) {
            if (pw0.s0(strOptString)) {
                strOptString = null;
            }
            if (strOptString != null) {
                return strOptString;
            }
        }
        String string = this.b.getString("local_proxy_username", "");
        return string == null ? "" : string;
    }

    public final void F2(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 1000) {
            j = 1000;
        }
        this.b.edit().putLong("soft_reapply_pending_until", jCurrentTimeMillis + j).commit();
    }

    public final jf F3(String str) {
        String string = this.b.getString(str, null);
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            return new jf();
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            return new jf(jSONObject.optInt("attempts", 0), jSONObject.optInt("successes", 0), jSONObject.optInt("failures", 0), jSONObject.optInt("consecutive_failures", 0), jSONObject.optDouble("avg_success_ms", 0.0d), jSONObject.optLong("last_success_at", 0L), jSONObject.optLong("last_failure_at", 0L));
        } catch (Exception unused) {
            return new jf();
        }
    }

    public final void F4(List list) throws Throwable {
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            m81 m81Var = (m81) obj;
            if (n2(m81Var.b, m81Var.d, m81Var.n, m81Var.o, m81Var.f)) {
                arrayList.add(obj);
            }
        }
        List<m81> listP5 = p5(this, arrayList);
        for (m81 m81Var2 : listP5) {
            JSONObject jSONObject = new JSONObject();
            String str = m81Var2.a;
            int i = m81Var2.e;
            jSONObject.put("id", str);
            jSONObject.put("engine", m81Var2.b);
            jSONObject.put("mode", m81Var2.c);
            jSONObject.put("host", m81Var2.d);
            jSONObject.put("port", i);
            jSONObject.put("endpoint_source", m81Var2.f);
            jSONObject.put("raw_config", m81Var2.g);
            jSONObject.put("created_at", m81Var2.h);
            jSONObject.put("last_verified_at", m81Var2.i);
            jSONObject.put("promoted_at", m81Var2.j);
            jSONObject.put("seed_order", m81Var2.k);
            jSONObject.put("success_count", m81Var2.l);
            jSONObject.put("scope", m81Var2.m);
            jSONObject.put("manual", m81Var2.n);
            jSONObject.put("user_imported", m81Var2.o);
            jSONObject.put("quality_probe_count", m81Var2.p);
            jSONObject.put("quality_ping_successes", m81Var2.q);
            jSONObject.put("quality_avg_ping_ms", m81Var2.r);
            jSONObject.put("quality_last_checked_at", m81Var2.s);
            jSONObject.put("quality_failure_count", m81Var2.t);
            jSONObject.put("churn_windows", m81Var2.u);
            jSONObject.put("churn_rekeys", m81Var2.v);
            jSONObject.put("hold_windows", m81Var2.w);
            jSONObject.put("hold_stall_ms", m81Var2.x);
            jSONObject.put("hold_span_ms", m81Var2.y);
            jSONObject.put("hold_checked_at", m81Var2.z);
            jSONObject.put("preferred_sni", m81Var2.A);
            w3(jSONObject, m81Var2.B, i);
            jSONArray.put(jSONObject);
        }
        this.b.edit().putString("warp_verified_configs", jSONArray.toString()).commit();
        y5(listP5);
    }

    public final boolean G(List list) {
        List list2;
        if (!list.isEmpty()) {
            List listY1 = y1();
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String string = pw0.L0((String) it.next()).toString();
                if (string.length() != 0) {
                    listY1.getClass();
                    int iIndexOf = listY1.indexOf(string);
                    if (iIndexOf < 0 || iIndexOf == listY1.size() - 1) {
                        list2 = listY1;
                    } else {
                        ArrayList arrayList = new ArrayList(listY1.size());
                        arrayList.addAll(listY1);
                        arrayList.remove(iIndexOf);
                        arrayList.add(string);
                        list2 = arrayList;
                    }
                    if (list2 != listY1) {
                        z = true;
                        listY1 = list2;
                    }
                }
            }
            if (z) {
                O5(x1(), listY1);
                return true;
            }
        }
        return false;
    }

    public final String G0() {
        String lowerCase;
        String string;
        String string2 = this.b.getString("main_background_mode", "animation");
        if (string2 == null || (string = pw0.L0(string2).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        String str = "image";
        if (!a40.a(lowerCase, "image")) {
            str = "none";
            if (!a40.a(lowerCase, "none")) {
                return "animation";
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056 A[Catch: all -> 0x0023, DONT_GENERATE, TryCatch #1 {all -> 0x0023, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x000e, B:8:0x001f, B:13:0x0026, B:14:0x0027, B:15:0x0028, B:16:0x003c, B:24:0x0051, B:28:0x0056, B:29:0x0057, B:30:0x005f, B:32:0x0066, B:35:0x006a, B:36:0x006b, B:37:0x006c, B:38:0x006d, B:17:0x003d, B:19:0x0045, B:21:0x004b, B:7:0x000f, B:31:0x0060), top: B:189:0x0004, inners: #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List G1(java.lang.String r52) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.G1(java.lang.String):java.util.List");
    }

    public final void G2() {
        this.b.edit().putLong("support_dialog_last_shown_ms", System.currentTimeMillis()).commit();
    }

    public final kf G3(String str, String str2) {
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            String string2 = sharedPreferences.getString(str2, null);
            string = string2 != null ? string2 : "";
        }
        if (pw0.s0(string)) {
            return new kf();
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            return new kf(jSONObject.optInt("attempts", 0), jSONObject.optInt("successes", 0), jSONObject.optInt("failures", 0), jSONObject.optInt("consecutive_failures", 0), jSONObject.optDouble("avg_success_ms", 0.0d), jSONObject.optLong("last_success_at", 0L), jSONObject.optLong("last_failure_at", 0L));
        } catch (Exception unused) {
            return new kf();
        }
    }

    public final String H() {
        pc0 pc0Var = pc0.a;
        Context context = this.a;
        context.getClass();
        Set setA = pc0Var.a(context);
        if (setA.isEmpty()) {
            return "на устройстве нет ни одного известного мессенджера";
        }
        return "мессенджеры (" + setA.size() + ") не попали в раздельное туннелирование (режим " + l1() + ')';
    }

    public final String H0() throws IOException {
        AtomicFile atomicFile = this.p;
        String string = pw0.L0(x3(atomicFile)).toString();
        if (string.length() > 0) {
            return string;
        }
        if (!atomicFile.getBaseFile().exists()) {
            SharedPreferences sharedPreferences = this.b;
            String string2 = sharedPreferences.getString("masque_config_json", null);
            String string3 = string2 != null ? pw0.L0(string2).toString() : null;
            if (string3 == null) {
                string3 = "";
            }
            if (string3.length() != 0) {
                K5(atomicFile, string3);
                sharedPreferences.edit().remove("masque_config_json").commit();
                return string3;
            }
        }
        return null;
    }

    public final void H2(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 1000) {
            j = 1000;
        }
        this.b.edit().putLong("transient_connecting_pending_until", jCurrentTimeMillis + j).commit();
    }

    public final JSONObject H3() {
        try {
            String strX3 = x3(this.c);
            return pw0.s0(strX3) ? new JSONObject() : new JSONObject(strX3);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final double I1(defpackage.m81 r83, long r84) {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.I1(m81, long):double");
    }

    public final lf I3(String str, String str2) {
        SharedPreferences sharedPreferences = this.b;
        String str3 = null;
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            if (str2 != null) {
                String string2 = sharedPreferences.getString(str2, null);
                str3 = string2 == null ? "" : string2;
            }
            string = str3 == null ? "" : str3;
        }
        if (pw0.s0(string)) {
            return new lf();
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            int iOptInt = jSONObject.optInt("attempts", 0);
            int iOptInt2 = jSONObject.optInt("successes", 0);
            int iOptInt3 = jSONObject.optInt("stable_successes", 0);
            int iOptInt4 = jSONObject.optInt("handshakes", 0);
            int iOptInt5 = jSONObject.optInt("failures", 0);
            int iOptInt6 = jSONObject.optInt("consecutive_failures", 0);
            double dOptDouble = jSONObject.optDouble("avg_success_ms", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("avg_stable_ms", 0.0d);
            long jOptLong = jSONObject.optLong("last_success_at", 0L);
            long jOptLong2 = jSONObject.optLong("last_failure_at", 0L);
            int iOptInt7 = jSONObject.optInt("validated_no_traffic_failures", 0);
            int iOptInt8 = jSONObject.optInt("control_plane_only_failures", 0);
            int iOptInt9 = jSONObject.optInt("no_inbound_after_handshake_failures", 0);
            int iOptInt10 = jSONObject.optInt("no_traffic_failures", 0);
            int iOptInt11 = jSONObject.optInt("engine_crash_failures", 0);
            int iOptInt12 = jSONObject.optInt("underlying_loss_failures", 0);
            String strOptString = jSONObject.optString("last_failure_reason", "");
            strOptString.getClass();
            return new lf(iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5, iOptInt6, dOptDouble, dOptDouble2, jOptLong, jOptLong2, iOptInt7, iOptInt8, iOptInt9, iOptInt10, iOptInt11, iOptInt12, strOptString);
        } catch (Exception unused) {
            return new lf();
        }
    }

    public final List I5(m81 m81Var) {
        int i = m81Var.e;
        int i2 = m81Var.l;
        int i3 = m81Var.t;
        int i4 = m81Var.p;
        int i5 = m81Var.q;
        double d = m81Var.r;
        long j = m81Var.i;
        return o5(ig.C0(sn0.z(new j81(i, i2, i3, i4, i5, d, j, Math.max(m81Var.s, j))), m81Var.B), Integer.valueOf(m81Var.e));
    }

    public final void J(cz czVar) {
        synchronized (D) {
            try {
                JSONObject jSONObjectD3 = D3();
                czVar.h(jSONObjectD3);
                AtomicFile atomicFile = this.y;
                String string = jSONObjectD3.toString();
                string.getClass();
                K5(atomicFile, string);
                F = jSONObjectD3;
                File baseFile = this.y.getBaseFile();
                G = baseFile.exists() ? new ug0(Long.valueOf(baseFile.lastModified()), Long.valueOf(baseFile.length())) : new ug0(0L, 0L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int J0() {
        Integer numValueOf = Integer.valueOf(this.b.getInt("opera_internal_proxy_port", 0));
        int iIntValue = numValueOf.intValue();
        if (1024 > iIntValue || iIntValue >= 65536) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final JSONObject J3() {
        try {
            String strX3 = x3(this.e);
            return pw0.s0(strX3) ? new JSONObject() : new JSONObject(strX3);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public final void J4(Set set) {
        this.b.edit().putStringSet("direct_apps", ig.P0(set)).commit();
    }

    public final double K(m81 m81Var) {
        if (m81Var.q > 0) {
            double d = m81Var.r;
            if (d > 0.0d) {
                return d;
            }
        }
        j81 j81VarF = f(m81Var);
        if (j81VarF != null && j81VarF.e > 0) {
            double d2 = j81VarF.f;
            if (d2 > 0.0d) {
                return d2;
            }
        }
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int K1(defpackage.m81 r16, long r17) {
        /*
            r15 = this;
            r0 = r16
            r0.getClass()
            long r1 = r0.i
            long r3 = r15.M(r16)
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r8 = 2
            r9 = 1
            r10 = 0
            if (r7 > 0) goto L17
        L14:
            r1 = r10
            goto L7d
        L17:
            long r11 = r17 - r3
            int r7 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r7 >= 0) goto L1e
            r11 = r5
        L1e:
            r13 = 21600000(0x1499700, double:1.0671818E-316)
            int r7 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r7 <= 0) goto L26
            goto L14
        L26:
            lf r7 = r15.N3(r16)
            int r11 = r7.c
            if (r11 > 0) goto L3a
            int r7 = r7.b
            if (r7 > 0) goto L3a
            int r7 = r0.l
            if (r7 >= r8) goto L3a
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 <= 0) goto L14
        L3a:
            int r5 = r15.L(r16)
            int r6 = r15.O(r16)
            int r7 = r15.N(r16)
            double r11 = r15.K(r16)
            if (r5 <= 0) goto L14
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 < 0) goto L14
            r1 = 4
            if (r6 < r1) goto L5d
            if (r7 <= 0) goto L5d
            int r1 = r7 * 100
            int r6 = r6 * 60
            if (r1 >= r6) goto L5d
            r1 = r9
            goto L5e
        L5d:
            r1 = r10
        L5e:
            if (r7 <= 0) goto L71
            r2 = 0
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 <= 0) goto L71
            r2 = 4646096334330265600(0x407a400000000000, double:420.0)
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 < 0) goto L71
            r2 = r9
            goto L72
        L71:
            r2 = r10
        L72:
            boolean r3 = r15.w2(r16, r17)
            if (r3 == 0) goto L7c
            if (r1 != 0) goto L7c
            if (r2 == 0) goto L14
        L7c:
            r1 = r9
        L7d:
            boolean r15 = r15.w2(r16, r17)
            if (r15 == 0) goto L86
            if (r1 != 0) goto L86
            return r8
        L86:
            if (r1 == 0) goto L89
            return r9
        L89:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.K1(m81, long):int");
    }

    public final List K2(String str, List list) {
        str.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(W2((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!pw0.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        List listM0 = ig.M0(ig.O0(arrayList2));
        List listL0 = L0(str);
        if (listM0.isEmpty()) {
            return listL0;
        }
        listL0.getClass();
        if (!listM0.isEmpty()) {
            Set setP0 = ig.P0(listM0);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listL0) {
                if (setP0.contains(obj2)) {
                    arrayList3.add(obj2);
                }
            }
            Set setP02 = ig.P0(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listM0) {
                if (!setP02.contains(obj3)) {
                    arrayList4.add(obj3);
                }
            }
            listL0 = ig.C0(arrayList3, arrayList4);
        }
        u4(str, listL0);
        return L0(str);
    }

    public final mf K3(String str) {
        Long lB0;
        Long lB02;
        Integer numA0;
        Integer numA02;
        String string = this.b.getString("traffic_mask_stats|".concat(str), null);
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            return new mf(0, 0, 0L, 0L);
        }
        int iIntValue = 0;
        List listB0 = pw0.B0(string, new char[]{'|'}, 6);
        String str2 = (String) ig.u0(listB0, 0);
        int iIntValue2 = (str2 == null || (numA02 = ww0.a0(str2, 10)) == null) ? 0 : numA02.intValue();
        String str3 = (String) ig.u0(listB0, 1);
        if (str3 != null && (numA0 = ww0.a0(str3, 10)) != null) {
            iIntValue = numA0.intValue();
        }
        int i = iIntValue;
        String str4 = (String) ig.u0(listB0, 2);
        long jLongValue = 0;
        long jLongValue2 = (str4 == null || (lB02 = ww0.b0(str4)) == null) ? 0L : lB02.longValue();
        String str5 = (String) ig.u0(listB0, 3);
        if (str5 != null && (lB0 = ww0.b0(str5)) != null) {
            jLongValue = lB0.longValue();
        }
        return new mf(iIntValue2, i, jLongValue2, jLongValue);
    }

    public final void K4(String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        String string = pw0.L0(str).toString();
        if (string == null) {
            string = "";
        }
        editorEdit.putString("domain_bypass_custom", string).commit();
    }

    public final int L(m81 m81Var) {
        int i = m81Var.t;
        if (i > 0) {
            return i;
        }
        j81 j81VarF = f(m81Var);
        if (j81VarF != null) {
            return j81VarF.c;
        }
        return 0;
    }

    public final List L0(String str) {
        str.getClass();
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strConcat = "opera_pinned_endpoints_".concat(strY2);
        String strP3 = p3(strConcat);
        if (pw0.s0(strP3)) {
            String string = this.b.getString(strConcat, null);
            if (string == null) {
                string = "";
            }
            strP3 = string;
        }
        if (!pw0.s0(strP3)) {
            try {
                JSONArray jSONArray = new JSONArray(strP3);
                w60 w60VarG = sn0.g();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strW2 = W2(jSONArray.optString(i));
                    if (!pw0.s0(strW2) && !w60VarG.contains(strW2)) {
                        w60VarG.add(strW2);
                    }
                }
                return sn0.d(w60VarG);
            } catch (Exception unused) {
            }
        }
        return au.d;
    }

    public final List L2(m81 m81Var, m81 m81Var2) {
        ArrayList arrayListC0 = ig.C0(m81Var.B, m81Var2.B);
        int i = m81Var2.e;
        Integer numValueOf = Integer.valueOf(i);
        if (1 > i || i >= 65536) {
            numValueOf = null;
        }
        return o5(arrayListC0, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : m81Var.e));
    }

    public final JSONObject L3() throws JSONException, IOException {
        AtomicFile atomicFile = this.j;
        JSONObject jSONObjectY3 = y3(atomicFile);
        if (jSONObjectY3 != null) {
            return jSONObjectY3;
        }
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences.getString("vless_profile_links", "");
        if (string == null) {
            string = "";
        }
        jSONObject.put("links", string);
        String string2 = sharedPreferences.getString("vless_config_link", "");
        jSONObject.put("active", string2 != null ? string2 : "");
        String string3 = jSONObject.toString();
        string3.getClass();
        K5(atomicFile, string3);
        return jSONObject;
    }

    public final void L4(String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        editorEdit.putString("domain_bypass_zones", string).commit();
    }

    public final void L5(ug0... ug0VarArr) throws JSONException, IOException {
        AtomicFile atomicFile = this.h;
        JSONObject jSONObjectY3 = y3(atomicFile);
        if (jSONObjectY3 == null) {
            jSONObjectY3 = new JSONObject();
        }
        for (ug0 ug0Var : ug0VarArr) {
            jSONObjectY3.put((String) ug0Var.d, ug0Var.e);
        }
        String string = jSONObjectY3.toString();
        string.getClass();
        K5(atomicFile, string);
    }

    public final long M(m81 m81Var) {
        long j = m81Var.s;
        j81 j81VarF = f(m81Var);
        return Math.max(j, j81VarF != null ? j81VarF.h : 0L);
    }

    public final String M0() {
        String string = this.b.getString("opera_proxy_country", "");
        return string == null ? "" : string;
    }

    public final boolean M1(long j) {
        long j2 = this.b.getLong("last_success_at", 0L);
        return j2 > 0 && j - j2 <= 259200000;
    }

    public final JSONObject M3() throws JSONException, IOException {
        AtomicFile atomicFile = this.r;
        JSONObject jSONObjectY3 = y3(atomicFile);
        if (jSONObjectY3 != null) {
            return jSONObjectY3;
        }
        if (atomicFile.getBaseFile().exists()) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences.getString("warp_plus_license", "");
        if (string == null) {
            string = "";
        }
        jSONObject.put("license", pw0.L0(string).toString());
        String string2 = sharedPreferences.getString("warp_account_type", "");
        jSONObject.put("account_type", pw0.L0(string2 != null ? string2 : "").toString());
        String string3 = jSONObject.toString();
        string3.getClass();
        K5(atomicFile, string3);
        return jSONObject;
    }

    public final void M4(String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (str == null || pw0.s0(str)) {
            editorEdit.remove("app_update_downloaded_path");
        } else {
            editorEdit.putString("app_update_downloaded_path", str);
        }
        editorEdit.commit();
    }

    public final void M5(ug0... ug0VarArr) throws JSONException, IOException {
        JSONObject jSONObjectA3 = A3();
        for (ug0 ug0Var : ug0VarArr) {
            jSONObjectA3.put((String) ug0Var.d, ug0Var.e);
        }
        String string = jSONObjectA3.toString();
        string.getClass();
        K5(this.k, string);
    }

    public final int N(m81 m81Var) {
        int i = m81Var.q;
        if (i > 0) {
            return i;
        }
        j81 j81VarF = f(m81Var);
        if (j81VarF != null) {
            return j81VarF.e;
        }
        return 0;
    }

    public final m81 N2(m81 m81Var, m81 m81Var2) {
        double d;
        long j = m81Var.i;
        double dMax = m81Var.r;
        long j2 = m81Var.s;
        long j3 = m81Var2.i;
        long j4 = m81Var2.s;
        double d2 = m81Var2.r;
        long jMax = Math.max(j, j3);
        long jMax2 = Math.max(m81Var.j, m81Var2.j);
        int iMax = Math.max(m81Var.l, m81Var2.l);
        int iMax2 = Math.max(m81Var.p, m81Var2.p);
        int i = m81Var.q;
        int i2 = m81Var2.q;
        int iMax3 = Math.max(i, i2);
        if (i2 <= 0 || d2 <= 0.0d || j4 < j2) {
            if (i <= 0 || dMax <= 0.0d) {
                dMax = Math.max(dMax, d2);
            }
            d = dMax;
        } else {
            d = d2;
        }
        long jMax3 = Math.max(j2, j4);
        int iMax4 = Math.max(m81Var.t, m81Var2.t);
        String str = m81Var.A;
        if (pw0.s0(str)) {
            str = m81Var2.A;
        }
        return J5(m81.a(m81Var, null, null, null, null, 0, null, null, 0L, jMax, jMax2, iMax, null, false, iMax2, iMax3, d, jMax3, iMax4, 0, 0, 0, 0L, 0L, 0L, str, L2(m81Var, m81Var2), 66090239), m81Var, m81Var2);
    }

    public final lf N3(m81 m81Var) {
        String str = m81Var.b;
        int i = m81Var.e;
        String strE3 = e3(str);
        String str2 = m81Var.c;
        String strE32 = e3(str2);
        String strT2 = T2(m81Var.d);
        String strU1 = U1(str2, m81Var.m);
        return (pw0.s0(strE3) || pw0.s0(strE32) || pw0.s0(strT2) || 1 > i || i >= 65536) ? new lf() : strU1.equals("default") ? I3(r5(i, strE3, strE32, strT2, "default"), x2(i, strE3, strE32, strT2)) : I3(r5(i, strE3, strE32, strT2, strU1), null);
    }

    public final void N4(String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (str == null || pw0.s0(str)) {
            editorEdit.remove("app_update_downloaded_version");
        } else {
            editorEdit.putString("app_update_downloaded_version", str);
        }
        editorEdit.commit();
    }

    public final void N5(JSONObject jSONObject) throws IOException {
        AtomicFile atomicFile = this.e;
        String string = jSONObject.toString();
        string.getClass();
        byte[] bytes = string.getBytes(rd.a);
        bytes.getClass();
        try {
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                fileOutputStreamStartWrite.write(bytes);
                fileOutputStreamStartWrite.flush();
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception unused) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } catch (Exception unused2) {
        }
    }

    public final int O(m81 m81Var) {
        int i = m81Var.p;
        if (i > 0) {
            return i;
        }
        j81 j81VarF = f(m81Var);
        if (j81VarF != null) {
            return j81VarF.d;
        }
        return 0;
    }

    public final String O0() throws JSONException, IOException {
        JSONObject jSONObjectZ3 = z3();
        String strOptString = jSONObjectZ3.optString("opera_sub_region");
        strOptString.getClass();
        if (!pw0.s0(strOptString)) {
            return ei.c(strOptString);
        }
        String strC = np0.c(jSONObjectZ3.optString("region"));
        return (strC.equals("eu") || strC.equals("us")) ? strC : "eu";
    }

    public final boolean O1(long j) {
        long j2 = this.b.getLong("stable_last_success_at", 0L);
        return j2 > 0 && j - j2 <= 259200000;
    }

    public final void O3(String str, String str2, String str3, String str4, boolean z, long j) {
        gf gfVarA;
        String strL3 = l3(str, str2, str3, str4);
        if (pw0.s0(strL3)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        gf gfVarB3 = B3(strL3);
        int i = gfVarB3.a;
        if (z) {
            gfVarA = gf.a(gfVarB3, i + 1, gfVarB3.b + 1, 0, 0, T(gfVarB3.e, j), jCurrentTimeMillis, 0L, 68);
        } else {
            int i2 = i + 1;
            int i3 = gfVarB3.c + 1;
            int i4 = gfVarB3.d + 1;
            gfVarA = gf.a(gfVarB3, i2, 0, i3, i4 > 8 ? 8 : i4, 0.0d, 0L, jCurrentTimeMillis, 50);
        }
        J(new ve(strL3, this, gfVarA, 3));
    }

    public final void O4(String str) {
        str.getClass();
        String strC = np0.c(str);
        synchronized (this.u) {
            try {
                JSONObject jSONObjectPut = z3().put("region", strC);
                if (strC.equals("eu") || strC.equals("us")) {
                    jSONObjectPut.put("opera_sub_region", strC);
                }
                AtomicFile atomicFile = this.t;
                String string = jSONObjectPut.toString();
                string.getClass();
                K5(atomicFile, string);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O5(String str, List list) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("links", new JSONArray((Collection) list).toString());
        jSONObject.put("active", str);
        String string = jSONObject.toString();
        string.getClass();
        K5(this.j, string);
    }

    public final void P3(String str, String str2, String str3, String str4, boolean z, long j) {
        hf hfVarA;
        String strN3 = n3(str, str2, str3, str4);
        if (pw0.s0(strN3)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        hf hfVarC3 = C3(strN3);
        int i = hfVarC3.a;
        if (z) {
            hfVarA = hf.a(hfVarC3, i + 1, hfVarC3.b + 1, 0, 0, T(hfVarC3.e, j), jCurrentTimeMillis, 0L, 68);
        } else {
            int i2 = i + 1;
            int i3 = hfVarC3.c + 1;
            int i4 = hfVarC3.d + 1;
            hfVarA = hf.a(hfVarC3, i2, 0, i3, i4 > 8 ? 8 : i4, 0.0d, 0L, jCurrentTimeMillis, 50);
        }
        J(new ve(strN3, this, hfVarA, 4));
    }

    public final void P4(boolean z, String str) {
        String strD = gg0.d(str, str);
        if (strD.length() == 0) {
            return;
        }
        synchronized (R) {
            try {
                Set setO0 = ig.O0(E3());
                if (z ? setO0.add(strD) : setO0.remove(strD)) {
                    AtomicFile atomicFile = this.n;
                    String string = new JSONObject().put("ids", new JSONArray((Collection) ig.M0(setO0))).toString();
                    string.getClass();
                    K5(atomicFile, string);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void P5(ug0... ug0VarArr) {
        synchronized (this.s) {
            try {
                JSONObject jSONObjectM3 = M3();
                for (ug0 ug0Var : ug0VarArr) {
                    jSONObjectM3.put((String) ug0Var.d, (String) ug0Var.e);
                }
                AtomicFile atomicFile = this.r;
                String string = jSONObjectM3.toString();
                string.getClass();
                K5(atomicFile, string);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Q() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.Q():boolean");
    }

    public final pq0 Q0(long j) {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences.getLong("pending_warp_bootstrap_restart_until", 0L) <= j) {
            t();
            return null;
        }
        pq0 pq0VarE = E(sharedPreferences.getString("pending_warp_bootstrap_restart_json", null));
        if (pq0VarE == null || !a40.a(pq0VarE.a, "warp")) {
            return null;
        }
        return pq0VarE;
    }

    public final void Q3(String str, boolean z, long j) throws JSONException {
        kf kfVarA;
        str.getClass();
        String strY2 = Y2(str);
        if (strY2.equals("EU") || strY2.equals("AM")) {
            String strC4 = c4(strY2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strY22 = Y2(strY2);
            kf kfVarG3 = G3(strC4, "registration_route|".concat(pw0.s0(strY22) ? "EU" : strY22));
            int i = kfVarG3.a;
            if (z) {
                kfVarA = kf.a(kfVarG3, i + 1, kfVarG3.b + 1, 0, 0, T(kfVarG3.e, j), jCurrentTimeMillis, 0L, 68);
            } else {
                int i2 = i + 1;
                int i3 = kfVarG3.c + 1;
                int i4 = kfVarG3.d + 1;
                kfVarA = kf.a(kfVarG3, i2, 0, i3, i4 > 8 ? 8 : i4, 0.0d, 0L, jCurrentTimeMillis, 50);
            }
            SharedPreferences.Editor editorEdit = this.b.edit();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("attempts", kfVarA.a);
            jSONObject.put("successes", kfVarA.b);
            jSONObject.put("failures", kfVarA.c);
            jSONObject.put("consecutive_failures", kfVarA.d);
            jSONObject.put("avg_success_ms", kfVarA.e);
            jSONObject.put("last_success_at", kfVarA.f);
            jSONObject.put("last_failure_at", kfVarA.g);
            String string = jSONObject.toString();
            string.getClass();
            editorEdit.putString(strC4, string).commit();
        }
    }

    public final void Q4(String str) throws JSONException, IOException {
        String strU2 = U2(str);
        M5(new ug0("protocol", strU2));
        this.b.edit().putString("imported_protocol_preference", strU2).commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R() {
        Object rq0Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        long j;
        tf tfVar;
        List listC5;
        tf tfVar2 = this;
        synchronized (E) {
            try {
                try {
                    InputStream inputStreamOpen = tfVar2.a.getAssets().open("warp_verified_seeds.json");
                    inputStreamOpen.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, rd.a), 8192);
                    try {
                        rq0Var = nf0.I(bufferedReader);
                        bufferedReader.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (rq0Var instanceof rq0) {
                    rq0Var = null;
                }
                String str6 = (String) rq0Var;
                if (str6 == null) {
                    str6 = "";
                }
                if (pw0.s0(str6)) {
                    return;
                }
                String strValueOf = String.valueOf(str6.hashCode());
                String string = tfVar2.b.getString("warp_verified_seeds_version", null);
                if (string == null) {
                    string = "";
                }
                List<df> listA2 = tfVar2.A2(str6);
                if (listA2.isEmpty()) {
                    return;
                }
                List listD1 = tfVar2.D1(null);
                int iU = na0.U(kg.h0(listD1, 10));
                int i2 = 16;
                if (iU < 16) {
                    iU = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
                for (Object obj : listD1) {
                    linkedHashMap.put(((m81) obj).a, obj);
                }
                List listG1 = tfVar2.G1(null);
                int iU2 = na0.U(kg.h0(listG1, 10));
                if (iU2 < 16) {
                    iU2 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iU2);
                for (Object obj2 : listG1) {
                    linkedHashMap2.put(((m81) obj2).a, obj2);
                }
                LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                for (df dfVar : listA2) {
                    linkedHashSet.add(h(dfVar.d, dfVar.b, dfVar.c, dfVar.i));
                }
                Collection collectionValues = linkedHashMap.values();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : collectionValues) {
                    if (Z1((m81) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    linkedHashSet2.add(((m81) obj4).a);
                }
                int iU3 = na0.U(kg.h0(listA2, 10));
                if (iU3 >= 16) {
                    i2 = iU3;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i2);
                for (df dfVar2 : listA2) {
                    linkedHashMap3.put(h(dfVar2.d, dfVar2.b, dfVar2.c, dfVar2.i), pw0.L0(dfVar2.f).toString());
                    listA2 = listA2;
                }
                List<df> list = listA2;
                int i4 = 1;
                if (!linkedHashSet2.equals(linkedHashSet)) {
                    z = false;
                    break;
                }
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj5 = arrayList.get(i5);
                        i5++;
                        m81 m81Var = (m81) obj5;
                        if (!a40.a(pw0.L0(m81Var.g).toString(), linkedHashMap3.get(m81Var.a))) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                if (linkedHashSet.isEmpty()) {
                    z2 = true;
                } else {
                    for (String str7 : linkedHashSet) {
                        m81 m81Var2 = (m81) linkedHashMap.get(str7);
                        m81 m81Var3 = (m81) linkedHashMap2.get(str7);
                        if (m81Var3 != null && (m81Var2 == null || m81Var2.l < m81Var3.l || m81Var2.i < m81Var3.i || m81Var2.p < m81Var3.p || m81Var2.q < m81Var3.q || m81Var2.s < m81Var3.s)) {
                            z2 = false;
                            break;
                        }
                    }
                    z2 = true;
                }
                if (a40.a(strValueOf, string) && z && z2) {
                    return;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMap);
                Collection collectionValues2 = linkedHashMap4.values();
                collectionValues2.getClass();
                Iterator it = collectionValues2.iterator();
                while (it.hasNext()) {
                    m81 m81Var4 = (m81) it.next();
                    m81Var4.getClass();
                    if (Z1(m81Var4)) {
                        it.remove();
                    }
                }
                for (df dfVar3 : list) {
                    String strH = h(dfVar3.d, dfVar3.b, dfVar3.c, dfVar3.i);
                    String str8 = dfVar3.a;
                    String str9 = dfVar3.b;
                    String str10 = dfVar3.c;
                    int i6 = dfVar3.d;
                    String str11 = dfVar3.e;
                    String str12 = dfVar3.f;
                    long j2 = dfVar3.h;
                    int i7 = dfVar3.g;
                    int i8 = i7 < i4 ? i4 : i7;
                    String str13 = dfVar3.i;
                    int i9 = i4;
                    int i10 = dfVar3.l;
                    String str14 = dfVar3.j;
                    List list2 = dfVar3.k;
                    if (list2.isEmpty()) {
                        str = str8;
                        i = i6;
                        str4 = str11;
                        str5 = str12;
                        str2 = str14;
                        str3 = str10;
                        j = j2;
                        tfVar = this;
                        listC5 = C5(au.d, dfVar3.d, true, 0, 0, 0.0d, dfVar3.h);
                    } else {
                        str = str8;
                        str2 = str14;
                        str3 = str10;
                        i = i6;
                        str4 = str11;
                        str5 = str12;
                        j = j2;
                        tfVar = this;
                        listC5 = list2;
                    }
                    m81 m81Var5 = new m81(strH, str, str9, str3, i, str4, str5, j, j, i10, i8, str13, false, 0, 0, 0.0d, 0L, 0, str2, listC5, 67092992);
                    m81[] m81VarArr = new m81[2];
                    m81VarArr[0] = linkedHashMap.get(strH);
                    m81VarArr[i9] = linkedHashMap2.get(strH);
                    ArrayList arrayListS = o8.S(m81VarArr);
                    int size3 = arrayListS.size();
                    int i11 = 0;
                    m81 m81VarN2 = m81Var5;
                    while (i11 < size3) {
                        Object obj6 = arrayListS.get(i11);
                        i11++;
                        m81VarN2 = tfVar.N2(m81VarN2, (m81) obj6);
                    }
                    linkedHashMap4.put(strH, m81VarN2);
                    tfVar2 = tfVar;
                    i4 = i9;
                }
                tf tfVar3 = tfVar2;
                tfVar3.F4(ig.M0(linkedHashMap4.values()));
                tfVar3.b.edit().putString("warp_verified_seeds_version", strValueOf).apply();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String R0() throws org.json.JSONException, java.io.IOException {
        /*
            r7 = this;
            org.json.JSONObject r0 = r7.z3()
            java.lang.String r1 = "opera_sub_region"
            java.lang.String r0 = r0.optString(r1)
            u70 r1 = defpackage.u70.a
            java.lang.String r2 = r7.s0()
            java.lang.String r2 = defpackage.np0.c(r2)
            r0.getClass()
            boolean r3 = defpackage.pw0.s0(r0)
            if (r3 != 0) goto L1e
            goto L1f
        L1e:
            r0 = 0
        L1f:
            android.content.Context r7 = r7.a
            r7.getClass()
            t70 r7 = r1.e(r7)
            java.lang.String r7 = r7.f
            java.lang.String r1 = defpackage.np0.c(r2)
            int r2 = r1.hashCode()
            java.lang.String r3 = "EU"
            java.lang.String r4 = "us"
            java.lang.String r5 = "US"
            java.lang.String r6 = "AM"
            switch(r2) {
                case -1081270014: goto L87;
                case -979799162: goto L7e;
                case 3248: goto L6b;
                case 3651: goto L62;
                case 3742: goto L50;
                case 115031: goto L47;
                case 112293647: goto L3e;
                default: goto L3d;
            }
        L3d:
            goto L8f
        L3e:
            java.lang.String r2 = "vless"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lcd
            goto L8f
        L47:
            java.lang.String r2 = "tor"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lcd
            goto L8f
        L50:
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L57
            goto L8f
        L57:
            ug0 r7 = new ug0
            r7.<init>(r6, r5)
            java.util.List r7 = defpackage.sn0.z(r7)
            goto Lcf
        L62:
            java.lang.String r2 = "ru"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lcd
            goto L8f
        L6b:
            java.lang.String r2 = "eu"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L74
            goto L8f
        L74:
            ug0 r7 = new ug0
            r7.<init>(r3, r3)
            java.util.List r7 = defpackage.sn0.z(r7)
            goto Lcf
        L7e:
            java.lang.String r2 = "proton"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lcd
            goto L8f
        L87:
            java.lang.String r2 = "masque"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lcd
        L8f:
            if (r0 == 0) goto La1
            boolean r1 = defpackage.pw0.s0(r0)
            if (r1 == 0) goto L98
            goto La1
        L98:
            java.lang.String r7 = defpackage.ei.c(r0)
            boolean r7 = r7.equals(r4)
            goto La5
        La1:
            boolean r7 = r7.equalsIgnoreCase(r6)
        La5:
            if (r7 == 0) goto Lba
            ug0 r7 = new ug0
            r7.<init>(r6, r5)
            ug0 r0 = new ug0
            r0.<init>(r3, r3)
            ug0[] r7 = new defpackage.ug0[]{r7, r0}
            java.util.List r7 = defpackage.jg.c0(r7)
            goto Lcf
        Lba:
            ug0 r7 = new ug0
            r7.<init>(r3, r3)
            ug0 r0 = new ug0
            r0.<init>(r6, r5)
            ug0[] r7 = new defpackage.ug0[]{r7, r0}
            java.util.List r7 = defpackage.jg.c0(r7)
            goto Lcf
        Lcd:
            au r7 = defpackage.au.d
        Lcf:
            java.lang.Object r7 = defpackage.ig.t0(r7)
            ug0 r7 = (defpackage.ug0) r7
            if (r7 == 0) goto Ldf
            java.lang.Object r7 = r7.e
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto Lde
            goto Ldf
        Lde:
            return r7
        Ldf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.R0():java.lang.String");
    }

    public final void R3(String str, String str2, boolean z) {
        str2.getClass();
        String strY = nf0.y(str2);
        if (pw0.s0(strY)) {
            return;
        }
        String strB3 = b3(str);
        synchronized (Q) {
            try {
                JSONObject jSONObjectY3 = y3(this.l);
                if (jSONObjectY3 == null) {
                    jSONObjectY3 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectY3.optJSONObject(strB3);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strY);
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                if (z) {
                    jSONObjectOptJSONObject2.put("ok", jSONObjectOptJSONObject2.optInt("ok", 0) + 1);
                    jSONObjectOptJSONObject2.put("last_ok_at", System.currentTimeMillis());
                } else {
                    jSONObjectOptJSONObject2.put("fail", jSONObjectOptJSONObject2.optInt("fail", 0) + 1);
                }
                jSONObjectOptJSONObject.put(strY, jSONObjectOptJSONObject2);
                if (jSONObjectOptJSONObject.length() > 256) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    itKeys.getClass();
                    Iterator it = ig.H0(hs0.H(new vv(new oi(new p8(4, itKeys)), true, new n(3, jSONObjectOptJSONObject))), jSONObjectOptJSONObject.length() - 256).iterator();
                    while (it.hasNext()) {
                        jSONObjectOptJSONObject.remove((String) it.next());
                    }
                }
                jSONObjectY3.put(strB3, jSONObjectOptJSONObject);
                AtomicFile atomicFile = this.l;
                String string = jSONObjectY3.toString();
                string.getClass();
                K5(atomicFile, string);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R4(boolean z) throws JSONException, IOException {
        M5(new ug0("only_mode", Boolean.valueOf(z)));
        gg0.l(this.b, "warp_imported_only_mode", z);
    }

    public final ug0 S() {
        String strF0 = F0();
        String strC0 = C0();
        return (strF0.length() == 4 && strC0.length() == 4) ? new ug0(strF0, strC0) : a4();
    }

    public final List S0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List listC0 = jg.c0("EU", "AM");
        return ig.G0(listC0, new of(new qf(this, jCurrentTimeMillis, 0), 1, listC0));
    }

    public final boolean S1(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        String string = pw0.L0(str).toString();
        String strE = gg0.e(str2, "[", "]");
        List<m81> listD1 = D1(null);
        if (listD1.isEmpty()) {
            return false;
        }
        for (m81 m81Var : listD1) {
            if (!m81Var.n && xw0.d0(m81Var.c, string) && xw0.d0(m81Var.d, strE) && m81Var.e == i) {
                return true;
            }
        }
        return false;
    }

    public final void S4(String str) {
        str.getClass();
        this.b.edit().putString("last_transport_notice", pw0.L0(str).toString()).commit();
    }

    public final void T4(String str) {
        String lowerCase;
        SharedPreferences.Editor editorEdit = this.b.edit();
        String string = pw0.L0(str).toString();
        if (string != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        String str2 = "image";
        if (!a40.a(lowerCase, "image")) {
            str2 = "none";
            if (!a40.a(lowerCase, "none")) {
                str2 = "animation";
            }
        }
        editorEdit.putString("main_background_mode", str2).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List U0(java.util.List r12, int r13) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.U0(java.util.List, int):java.util.List");
    }

    public final void U4() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putBoolean("masque_identity_wanted", true);
        editorEdit.commit();
    }

    public final List V0(int i, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        String string = pw0.L0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = pw0.L0(str2).toString().toLowerCase(locale);
        lowerCase2.getClass();
        String lowerCase3 = pw0.y0(pw0.x0(pw0.L0(str3).toString(), "["), "]").toLowerCase(locale);
        lowerCase3.getClass();
        String strU1 = U1(str2, str4);
        if (pw0.s0(lowerCase2) || pw0.s0(lowerCase3) || i <= 0) {
            return au.d;
        }
        List listD1 = D1(null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD1) {
            m81 m81Var = (m81) obj;
            String str5 = m81Var.b;
            String str6 = m81Var.c;
            String string2 = pw0.L0(str5).toString();
            Locale locale2 = Locale.ROOT;
            String lowerCase4 = string2.toLowerCase(locale2);
            lowerCase4.getClass();
            if (pw0.s0(lowerCase4)) {
                lowerCase4 = lowerCase;
            }
            if (lowerCase4.equals(lowerCase)) {
                String lowerCase5 = pw0.L0(str6).toString().toLowerCase(locale2);
                lowerCase5.getClass();
                if (lowerCase5.equals(lowerCase2)) {
                    String lowerCase6 = pw0.y0(pw0.x0(pw0.L0(m81Var.d).toString(), "["), "]").toLowerCase(locale2);
                    lowerCase6.getClass();
                    if (lowerCase6.equals(lowerCase3) && U1(str6, m81Var.m).equals(strU1)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            og.i0(I5((m81) obj2), arrayList2);
        }
        List listO5 = o5(arrayList2, null);
        ArrayList arrayList3 = new ArrayList(kg.h0(listO5, 10));
        Iterator it = listO5.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((j81) it.next()).a));
        }
        return ig.H0(ig.M0(ig.O0(arrayList3)), i);
    }

    public final void V4(Integer num) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (num == null || !new w30(1024, 65535, 1).a(num.intValue())) {
            editorEdit.remove("opera_internal_proxy_port");
        } else {
            editorEdit.putInt("opera_internal_proxy_port", num.intValue());
        }
        editorEdit.commit();
    }

    public final String W() {
        String str;
        String string = this.b.getString("access_token", null);
        if (string != null) {
            if (pw0.s0(string)) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        g71 g71VarY0 = Y0();
        if (g71VarY0 == null || (str = g71VarY0.h) == null || pw0.s0(str)) {
            return null;
        }
        return str;
    }

    public final List W0() {
        List list = sl.a;
        Context context = this.a;
        context.getClass();
        vm0 vm0Var = new vm0(context);
        List listF = vm0Var.f(vm0Var.b);
        ArrayList arrayList = new ArrayList(kg.h0(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add(((mm0) it.next()).b);
        }
        return sl.a(arrayList);
    }

    public final void W4(String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (pw0.s0(str)) {
            editorEdit.remove("opera_proxy_country");
        } else {
            String upperCase = pw0.L0(str).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            editorEdit.putString("opera_proxy_country", upperCase);
        }
        editorEdit.commit();
    }

    public final iq X() {
        iq iqVarY = Y();
        if (iqVarY == null || h4(iqVarY.d, iqVarY.e).isEmpty()) {
            return null;
        }
        Set setK1 = k1();
        if (l1() == 1 && setK1.size() == 1 && setK1.contains(iqVarY.b)) {
            return iqVarY;
        }
        return null;
    }

    public final String X0() {
        String strOptString = z3().optString("proton_country");
        strOptString.getClass();
        String string = pw0.L0(strOptString).toString();
        Locale locale = Locale.US;
        String strN = c40.n(locale, string, locale);
        if (strN.length() != 2) {
            strN = null;
        }
        return strN == null ? "" : strN;
    }

    public final boolean X1() {
        Context context = this.a;
        context.getClass();
        return new g81(context, 0).C().d.b;
    }

    public final void X4(String str, String str2) {
        J(new ve(V2(str2), k3(str)));
    }

    public final iq Y() {
        iq iqVar = o0().g;
        boolean z = iqVar.a;
        String str = iqVar.b;
        if (!z || pw0.s0(str)) {
            return null;
        }
        Set setK1 = k1();
        int iL1 = l1();
        boolean zContains = true;
        if (iL1 == 1) {
            zContains = setK1.contains(str);
        } else if (iL1 == 2 && setK1.contains(str)) {
            zContains = false;
        }
        if (zContains && !h4(iqVar.d, iqVar.e).isEmpty()) {
            return iqVar;
        }
        return null;
    }

    public final g71 Y0() {
        String string = this.b.getString("reserve_warp_identity_json", null);
        if (string != null) {
            if (pw0.s0(string)) {
                string = null;
            }
            if (string != null) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("private_key");
                    strOptString.getClass();
                    String strOptString2 = jSONObject.optString("public_key");
                    strOptString2.getClass();
                    String strOptString3 = jSONObject.optString("ipv4");
                    strOptString3.getClass();
                    String strOptString4 = jSONObject.optString("ipv6");
                    strOptString4.getClass();
                    String strOptString5 = jSONObject.optString("peer_pub");
                    strOptString5.getClass();
                    String strOptString6 = jSONObject.optString("peer_endpoint");
                    strOptString6.getClass();
                    String strOptString7 = jSONObject.optString("reserved");
                    strOptString7.getClass();
                    String str = !pw0.s0(strOptString7) ? strOptString7 : null;
                    String strOptString8 = jSONObject.optString("access_token");
                    String strOptString9 = jSONObject.optString("device_id");
                    String strOptString10 = jSONObject.optString("license");
                    strOptString10.getClass();
                    g71 g71Var = new g71(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, str, strOptString8, strOptString9, !pw0.s0(strOptString10) ? strOptString10 : null, null);
                    if (strOptString8 != null && !pw0.s0(strOptString8) && strOptString9 != null) {
                        if (!pw0.s0(strOptString9)) {
                            return g71Var;
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public final boolean Y1() {
        JSONObject jSONObjectY3 = y3(this.o);
        if (jSONObjectY3 != null) {
            return jSONObjectY3.optBoolean("enabled", false);
        }
        return false;
    }

    public final void Y4(boolean z) throws IOException {
        String string = new JSONObject().put("requested", z).put("at", System.currentTimeMillis()).toString();
        string.getClass();
        K5(this.v, string);
    }

    public final boolean Z() {
        return this.b.getBoolean("auto_reconnect", true);
    }

    public final pq0 Z0() {
        return E(this.b.getString("restart_session_json", null));
    }

    public final void Z4(String str) {
        String strJ;
        SharedPreferences.Editor editorEdit = this.b.edit();
        String string = pw0.L0(str).toString();
        if (string != null) {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        } else {
            strJ = null;
        }
        editorEdit.putString("sni_mask_mode", a40.a(strJ, "custom") ? "custom" : "auto").commit();
    }

    public final List a0() {
        List listZ;
        ArrayList arrayListC0 = ig.C0(G1(null), D1(null));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size = arrayListC0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC0.get(i);
            i++;
            if (hashSet.add(((m81) obj).a)) {
                arrayList.add(obj);
            }
        }
        vv vvVar = new vv(new fq(new vv(new p8(1, arrayList), true, new j7(11)), new pf(1, this, tf.class, "inferImportedProtocolFamily", "inferImportedProtocolFamily(Lcom/kiberportal/lite/WarpVerifiedConfig;)Ljava/lang/String;", 0, 0, 0), 1), true, new j7(12));
        eq eqVar = new eq(vvVar.iterator(), new gj0(5));
        boolean zHasNext = eqVar.hasNext();
        List listZ2 = au.d;
        if (zHasNext) {
            Object next = eqVar.next();
            if (eqVar.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(next);
                while (eqVar.hasNext()) {
                    arrayList2.add(eqVar.next());
                }
                listZ = arrayList2;
            } else {
                listZ = sn0.z(next);
            }
        } else {
            listZ = listZ2;
        }
        if (!y1().isEmpty()) {
            listZ2 = sn0.z("vless");
        }
        return ig.M0(ig.O0(ig.C0(listZ2, listZ)));
    }

    public final int a1() {
        Integer numValueOf = Integer.valueOf(H3().optInt("attempt_ordinal", -1));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.b.getInt("service_attempt_ordinal", 0);
    }

    public final boolean a2() {
        return this.b.getBoolean("domain_bypass_enabled", false);
    }

    public final ug0 a4() throws JSONException, IOException {
        String strV = V(this);
        String strV2 = V(this);
        this.b.edit().putString("local_proxy_username", strV).putString("local_proxy_password", strV2).commit();
        L5(new ug0("username", strV), new ug0("password", strV2));
        return new ug0(strV, strV2);
    }

    public final void a5(Set set) {
        this.b.edit().putStringSet("split_apps", set).commit();
    }

    public final Map b0() {
        JSONObject jSONObjectY3 = y3(this.o);
        if (jSONObjectY3 == null) {
            return bu.d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = jSONObjectY3.optJSONObject("items");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                linkedHashMap.put(next, Integer.valueOf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("attempts", 0) : 0));
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectY3.optJSONObject("attempts");
        if (jSONObjectOptJSONObject3 != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
            itKeys2.getClass();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                int iOptInt = jSONObjectOptJSONObject3.optInt(next2, 0);
                Integer num = (Integer) linkedHashMap.get(next2);
                if (iOptInt > (num != null ? num.intValue() : 0)) {
                    linkedHashMap.put(next2, Integer.valueOf(iOptInt));
                }
            }
        }
        return linkedHashMap;
    }

    public final int b1() {
        Integer numValueOf = Integer.valueOf(H3().optInt("attempt_total", -1));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.b.getInt("service_attempt_total", 0);
    }

    public final boolean b2(m81 m81Var, long j) {
        String strY0;
        String strW0;
        m81Var.getClass();
        int i = m81Var.e;
        String strE3 = e3(m81Var.b);
        String strE32 = e3(m81Var.c);
        String strT2 = T2(m81Var.d);
        if (pw0.s0(strE3) || pw0.s0(strE32) || pw0.s0(strT2) || 1 > i || i >= 65536) {
            return false;
        }
        boolean zO1 = O1(j);
        if (!(zO1 ? true : M1(j))) {
            return false;
        }
        SharedPreferences sharedPreferences = this.b;
        String strT22 = T2(zO1 ? sharedPreferences.getString("stable_last_success_endpoint", null) : v0());
        int i2 = zO1 ? sharedPreferences.getInt("stable_last_success_port", -1) : x0();
        if (zO1) {
            strY0 = sharedPreferences.getString("stable_last_success_protocol", null);
            if (strY0 == null) {
                strY0 = "";
            }
        } else {
            strY0 = y0();
        }
        String strE33 = e3(strY0);
        if (zO1) {
            strW0 = sharedPreferences.getString("stable_last_success_mode", null);
            if (strW0 == null) {
                strW0 = "";
            }
            if (pw0.s0(strW0)) {
                String string = sharedPreferences.getString("stable_last_success_protocol", null);
                strW0 = string != null ? string : "";
            }
        } else {
            strW0 = w0();
        }
        String strE34 = e3(strW0);
        if (strT2.equals(strT22) && i == i2) {
            return strE32.equals(strE34) || strE3.equals(strE33) || strE32.equals(strE33);
        }
        return false;
    }

    public final void b5(int i) {
        this.b.edit().putInt("split_mode", i).commit();
    }

    public final Map c0() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectY3 = y3(this.o);
        if (jSONObjectY3 == null || (jSONObjectOptJSONObject = jSONObjectY3.optJSONObject("items")) == null) {
            return bu.d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("i1");
                strOptString.getClass();
                if (!pw0.s0(strOptString)) {
                    next.getClass();
                    String strOptString2 = jSONObjectOptJSONObject2.optString("sni");
                    strOptString2.getClass();
                    linkedHashMap.put(next, new af(jSONObjectOptJSONObject2.optInt("attempts", 0), jSONObjectOptJSONObject2.optLong("at", 0L), next, strOptString2, strOptString));
                }
            }
        }
        return linkedHashMap;
    }

    public final String c1() {
        String strOptString = H3().optString("backend");
        if (!pw0.s0(strOptString)) {
            return strOptString;
        }
        String string = this.b.getString("service_backend", "WARP");
        return string == null ? "WARP" : string;
    }

    public final boolean c2() {
        JSONObject jSONObjectY3 = y3(this.h);
        return (jSONObjectY3 == null || !jSONObjectY3.has("allow_direct")) ? this.b.getBoolean("gateway_allow_direct_without_vpn", false) : jSONObjectY3.optBoolean("allow_direct", false);
    }

    public final void c5(String str, String str2) throws JSONException, IOException {
        String strF3 = f3(str);
        String strL4 = l4(strF3, str2);
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (str == null || pw0.s0(str)) {
            editorEdit.remove("traffic_mask_active_host");
            editorEdit.remove("traffic_mask_active_pool");
        } else {
            editorEdit.putString("traffic_mask_active_host", strF3);
            editorEdit.putString("traffic_mask_recent_probe_host", strF3);
            if (pw0.s0(strL4)) {
                editorEdit.remove("traffic_mask_active_pool");
            } else {
                editorEdit.putString("traffic_mask_active_pool", strL4);
                editorEdit.putString("traffic_mask_recent_probe_pool", strL4);
            }
        }
        editorEdit.commit();
        B5(4, this, !pw0.s0(strF3) ? strF3 : null, !pw0.s0(strL4) ? strL4 : null, null, !pw0.s0(strF3) ? strF3 : null, !pw0.s0(strL4) ? strL4 : null);
    }

    public final Map d0() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectY3 = y3(this.o);
        if (jSONObjectY3 == null || (jSONObjectOptJSONObject = jSONObjectY3.optJSONObject("pending")) == null) {
            return bu.d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("prev");
                af afVar = null;
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString = jSONObjectOptJSONObject3.optString("i1");
                    strOptString.getClass();
                    if (!pw0.s0(strOptString)) {
                        next.getClass();
                        String strOptString2 = jSONObjectOptJSONObject3.optString("sni");
                        strOptString2.getClass();
                        af afVar2 = new af(jSONObjectOptJSONObject3.optInt("attempts", 0), jSONObjectOptJSONObject3.optLong("at", 0L), next, strOptString2, strOptString);
                        next = next;
                        afVar = afVar2;
                    }
                }
                af afVar3 = afVar;
                next.getClass();
                String strOptString3 = jSONObjectOptJSONObject2.optString("sni");
                strOptString3.getClass();
                linkedHashMap.put(next, new bf(next, strOptString3, afVar3, jSONObjectOptJSONObject2.optLong("at", 0L)));
            }
        }
        return linkedHashMap;
    }

    public final String d1() {
        String strOptString = H3().optString("state");
        if (!pw0.s0(strOptString)) {
            return strOptString;
        }
        String string = this.b.getString("service_state", "STOPPED");
        return string == null ? "STOPPED" : string;
    }

    public final boolean d2() {
        JSONObject jSONObjectY3 = y3(this.h);
        return (jSONObjectY3 == null || !jSONObjectY3.has("open_for_tethered")) ? this.b.getBoolean("gateway_open_for_tethered", false) : jSONObjectY3.optBoolean("open_for_tethered", false);
    }

    public final void d4() throws IOException {
        AtomicFile atomicFile = this.q;
        JSONObject jSONObjectY3 = y3(atomicFile);
        Integer num = null;
        if (jSONObjectY3 != null) {
            int iOptInt = jSONObjectY3.optInt("version_code", -1);
            Integer numValueOf = Integer.valueOf(iOptInt);
            if (iOptInt > 0) {
                num = numValueOf;
            }
        }
        if (num != null && num.intValue() == 155) {
            return;
        }
        String string = new JSONObject().put("version_code", 155).toString();
        string.getClass();
        K5(atomicFile, string);
        if (num == null) {
            z80 z80Var = z80.a;
            z80.c("Первый запуск на этой установке: сбрасывать нечего, отмечаем versionCode 155.");
            return;
        }
        z80 z80Var2 = z80.a;
        z80.c("Обновление " + num + " → 155: стираем замеры, рейтинги профилей, последний удачный режим и ключ MASQUE, чтобы подбор начался с начала.");
        e4(this);
    }

    public final Boolean e0(long j, String str) {
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences.getString("restricted_mobile_network_id", null);
        String string2 = string != null ? pw0.L0(string).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        if (!pw0.s0(string2) && string2.equals(str)) {
            long j2 = sharedPreferences.getLong("restricted_mobile_checked_at", 0L);
            if (j2 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                long j3 = jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L;
                if (j < 1000) {
                    j = 1000;
                }
                if (j3 <= j) {
                    return Boolean.valueOf(sharedPreferences.getBoolean("restricted_mobile_detected", false));
                }
            }
        }
        return null;
    }

    public final long e1() {
        Long lValueOf = Long.valueOf(H3().optLong("updated_at", -1L));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        return lValueOf != null ? lValueOf.longValue() : this.b.getLong("service_state_updated_at", 0L);
    }

    public final boolean e2() {
        return f2() && !a0().isEmpty();
    }

    public final void e5(boolean z, String str, long j, long j2, String str2) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putBoolean("app_update_repair_active", z);
        if (str == null || pw0.s0(str)) {
            editorEdit.remove("app_update_repair_version");
        } else {
            editorEdit.putString("app_update_repair_version", pw0.L0(str).toString());
        }
        if (j < 0) {
            j = 0;
        }
        editorEdit.putLong("app_update_repair_downloaded_bytes", j);
        if (j2 < 0) {
            j2 = 0;
        }
        editorEdit.putLong("app_update_repair_total_bytes", j2);
        if (pw0.s0(str2)) {
            editorEdit.remove("app_update_repair_status");
        } else {
            editorEdit.putString("app_update_repair_status", pw0.L0(str2).toString());
        }
        editorEdit.commit();
    }

    public final j81 f(m81 m81Var) {
        List listO5 = o5(m81Var.B, Integer.valueOf(m81Var.e));
        if (listO5.isEmpty()) {
            return null;
        }
        return (j81) ig.B0(listO5, z11.g(new j7(1), new j7(2), new j7(3), new j7(4), new j7(5), new se(m81Var, 0), new j7(6)));
    }

    public final iq f0() {
        iq iqVar = o0().g;
        if (!iqVar.a || pw0.s0(iqVar.b) || h4(iqVar.d, iqVar.e).isEmpty()) {
            return null;
        }
        return iqVar;
    }

    public final String f1() {
        String strOptString = H3().optString("transport");
        if (pw0.s0(strOptString)) {
            String string = this.b.getString("service_transport", "");
            strOptString = string == null ? "" : string;
        }
        String string2 = pw0.L0(strOptString).toString();
        Locale locale = Locale.US;
        return c40.n(locale, string2, locale);
    }

    public final boolean f2() {
        return A3().optBoolean("only_mode", false);
    }

    public final void f4() throws JSONException, IOException {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.remove("private_key");
        editorEdit.remove("public_key");
        editorEdit.remove("ipv4");
        editorEdit.remove("ipv6");
        editorEdit.remove("peer_pub");
        editorEdit.remove("peer_endpoint");
        editorEdit.remove("reserved");
        editorEdit.remove("access_token");
        editorEdit.remove("device_id");
        editorEdit.remove("license");
        editorEdit.remove("is_registered");
        editorEdit.remove("restart_session_json");
        editorEdit.remove("pending_warp_bootstrap_restart_json");
        editorEdit.remove("pending_warp_bootstrap_restart_until");
        editorEdit.remove("soft_reapply_pending_until");
        editorEdit.remove("transient_connecting_pending_until");
        editorEdit.remove("masque_bootstrap_failed_at");
        editorEdit.remove("warp_full_cycle_failed_count");
        editorEdit.remove("warp_full_cycle_failed_at");
        editorEdit.remove("reserve_warp_identity_json");
        editorEdit.remove("warp_identity_backfill_failed_at");
        editorEdit.commit();
        t4(null);
        y();
        c5(null, null);
        h5(null);
    }

    public final void f5(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.equals(x1())) {
            return;
        }
        O5(string, y1());
    }

    public final String g0() {
        String str;
        String string = this.b.getString("device_id", null);
        if (string != null) {
            if (pw0.s0(string)) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        g71 g71VarY0 = Y0();
        if (g71VarY0 == null || (str = g71VarY0.i) == null || pw0.s0(str)) {
            return null;
        }
        return str;
    }

    public final List g1() {
        String strH1 = h1();
        if (pw0.s0(strH1)) {
            return au.d;
        }
        List listB0 = pw0.B0(strH1, new char[]{',', ';', '\n', '\r', ' ', '\t'}, 6);
        ArrayList arrayList = new ArrayList(kg.h0(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(nf0.y((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!pw0.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return ig.M0(ig.O0(arrayList2));
    }

    public final boolean g2() {
        JSONObject jSONObjectY3 = y3(this.h);
        return (jSONObjectY3 == null || !jSONObjectY3.has("enabled")) ? this.b.getBoolean("local_proxy_enabled", false) : jSONObjectY3.optBoolean("enabled", false);
    }

    public final void g4() {
        int i;
        synchronized (E) {
            try {
                List listD1 = D1(null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD1) {
                    if (((m81) obj).n) {
                        arrayList.add(obj);
                    }
                }
                List listD12 = D1(null);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listD12) {
                    if (((m81) obj2).o) {
                        arrayList2.add(obj2);
                    }
                }
                List listC0 = jg.c0("strategy_exact|", "strategy_mode_port|", "strategy_mode|", "strategy_net_exact|", "strategy_net_mode_port|", "strategy_net_mode|", "strategy_exit|", "traffic_mask_stats|");
                List listC02 = jg.c0("wifi_stable_last_success_", "cell_stable_last_success_", "eth_stable_last_success_", "other_stable_last_success_");
                SharedPreferences.Editor editorEdit = this.b.edit();
                editorEdit.remove("last_success_port");
                editorEdit.remove("last_success_protocol");
                editorEdit.remove("last_success_at");
                editorEdit.remove("last_success_endpoint");
                editorEdit.remove("last_success_mode");
                editorEdit.remove("stable_last_success_port");
                editorEdit.remove("stable_last_success_protocol");
                editorEdit.remove("stable_last_success_at");
                editorEdit.remove("stable_last_success_endpoint");
                editorEdit.remove("stable_last_success_mode");
                editorEdit.remove("stable_last_success_network_signature");
                editorEdit.remove("masque_transport_failed_at");
                editorEdit.remove("masque_transport_failed_count");
                editorEdit.remove("masque_bootstrap_failed_at");
                editorEdit.remove("warp_verified_seeds_version");
                Set<String> setKeySet = this.b.getAll().keySet();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = setKeySet.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = (String) next;
                    if (!listC0.isEmpty()) {
                        Iterator it2 = listC0.iterator();
                        while (it2.hasNext()) {
                            if (xw0.j0(str, (String) it2.next(), false)) {
                                break;
                            }
                        }
                    }
                    if (!listC02.isEmpty()) {
                        Iterator it3 = listC02.iterator();
                        while (it3.hasNext()) {
                            if (xw0.j0(str, (String) it3.next(), false)) {
                                arrayList3.add(next);
                                break;
                            }
                        }
                    }
                }
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    editorEdit.remove((String) obj3);
                }
                editorEdit.apply();
                ArrayList arrayListC0 = ig.C0(arrayList, arrayList2);
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayListC0.size();
                while (i < size2) {
                    Object obj4 = arrayListC0.get(i);
                    i++;
                    if (hashSet.add(((m81) obj4).a)) {
                        arrayList4.add(obj4);
                    }
                }
                F4(arrayList4);
                R();
                c5(null, null);
                h5(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g5(String str) {
        P5(new ug0("account_type", gg0.d(str, str)), new ug0("last_error", ""));
    }

    public final wo h0() {
        String string = this.b.getString("diagnostic_log_settings_json", null);
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            return new wo();
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            return new wo(jSONObject.optBoolean("enabled", false), P2(jSONObject.optString("level")));
        } catch (Exception unused) {
            return new wo();
        }
    }

    public final String h1() {
        String string = this.b.getString("sni_mask_custom_list", "");
        return string == null ? "" : string;
    }

    public final void h5(String str) throws JSONException, IOException {
        String strF3 = f3(str);
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (str == null || pw0.s0(str)) {
            editorEdit.remove("warp_traffic_mask_active_host");
        } else {
            editorEdit.putString("warp_traffic_mask_active_host", strF3);
            editorEdit.putString("traffic_mask_recent_probe_host", strF3);
            editorEdit.putString("traffic_mask_recent_probe_pool", "russia");
        }
        editorEdit.commit();
        B5(3, this, null, null, !pw0.s0(strF3) ? strF3 : null, !pw0.s0(strF3) ? strF3 : null, "russia");
    }

    public final String i0() {
        wo woVarH0 = h0();
        if (!woVarH0.a) {
            return "Выключено";
        }
        String str = woVarH0.b;
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        return "Включено • ".concat(upperCase);
    }

    public final String i1() {
        String strJ;
        String string;
        String string2 = this.b.getString("sni_mask_mode", "auto");
        if (string2 == null || (string = pw0.L0(string2).toString()) == null) {
            strJ = null;
        } else {
            Locale locale = Locale.US;
            strJ = gg0.j(locale, string, locale);
        }
        return a40.a(strJ, "custom") ? "custom" : "auto";
    }

    public final boolean i2(String str, String str2) {
        String upperCase;
        String upperCase2;
        boolean zEquals;
        String string;
        String string2;
        String string3;
        String strC = np0.c(s0());
        if (!strC.equals("ru")) {
            if (!strC.equals("eu") && !strC.equals("us") && !k2(str)) {
                String upperCase3 = null;
                if (str2 == null || (string3 = pw0.L0(str2).toString()) == null) {
                    upperCase = null;
                } else {
                    upperCase = string3.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
                if (upperCase == null) {
                    upperCase = "";
                }
                if (pw0.s0(upperCase)) {
                    upperCase = pw0.L0(u0().a).toString().toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
                if (pw0.s0(upperCase)) {
                    v11 v11VarV1 = v1();
                    if (v11VarV1 == null || (string2 = pw0.L0(v11VarV1.d).toString()) == null) {
                        upperCase2 = null;
                    } else {
                        upperCase2 = string2.toUpperCase(Locale.ROOT);
                        upperCase2.getClass();
                    }
                    if (upperCase2 == null) {
                        upperCase2 = "";
                    }
                    v11 v11VarV12 = v1();
                    if (v11VarV12 != null && (string = pw0.L0(v11VarV12.c).toString()) != null) {
                        upperCase3 = string.toUpperCase(Locale.ROOT);
                        upperCase3.getClass();
                    }
                    String str3 = upperCase3 != null ? upperCase3 : "";
                    if (!xw0.j0(upperCase2, "OPERA", false)) {
                        if (!pw0.s0(str3)) {
                            zEquals = str3.equals("RU");
                        }
                    }
                } else {
                    zEquals = upperCase.equals("RU");
                }
                return !zEquals;
            }
            return true;
        }
        return false;
    }

    public final String i4() {
        String str;
        String strJ;
        String string;
        String strT0 = t0();
        List listA0 = a0();
        ArrayList arrayList = new ArrayList(kg.h0(listA0, 10));
        Iterator it = listA0.iterator();
        while (true) {
            str = "";
            strJ = null;
            String strJ2 = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null && (string = pw0.L0(str2).toString()) != null) {
                Locale locale = Locale.US;
                strJ2 = gg0.j(locale, string, locale);
            }
            if (strJ2 != null) {
                str = strJ2;
            }
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str3 = (String) obj;
            if (str3.length() > 0 && !str3.equals("auto")) {
                arrayList2.add(obj);
            }
        }
        List listM0 = ig.M0(ig.O0(arrayList2));
        if (!listM0.isEmpty()) {
            String string2 = pw0.L0(strT0).toString();
            if (string2 != null) {
                Locale locale2 = Locale.US;
                strJ = gg0.j(locale2, string2, locale2);
            } else {
                strJ = null;
            }
            str = strJ != null ? strJ : "";
            if (str.length() <= 0 || str.equals("auto") || !listM0.contains(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
            String str4 = (String) (listM0.size() == 1 ? listM0.get(0) : null);
            if (str4 != null) {
                return str4;
            }
        }
        return "auto";
    }

    public final boolean i5() {
        u70 u70Var = u70.a;
        Context context = this.a;
        context.getClass();
        if (!u70Var.e(context).d) {
            return false;
        }
        Set set = np0.a;
        String strB = np0.b(s0());
        return (strB.equals("eu") || strB.equals("us")) ? true : np0.a(strB) ^ true;
    }

    public final Set j0() {
        SharedPreferences sharedPreferences = this.b;
        du duVar = du.d;
        Set<String> stringSet = sharedPreferences.getStringSet("direct_apps", duVar);
        return stringSet != null ? ig.P0(stringSet) : duVar;
    }

    public final hv0 j1() throws IOException {
        Context context = this.a;
        context.getClass();
        List listH = z30.H(context);
        Context context2 = this.a;
        context2.getClass();
        List listH0 = ig.H0(z30.D(context2), 512);
        Context context3 = this.a;
        context3.getClass();
        List listX = z30.x(context3);
        Context context4 = this.a;
        context4.getClass();
        List listN = z30.j;
        if (listN == null) {
            listN = z30.N(context4, "proven_ru.sni", false);
            z30.j = listN;
        }
        List list = listN;
        Context context5 = this.a;
        context5.getClass();
        List listN2 = z30.k;
        if (listN2 == null) {
            listN2 = z30.N(context5, "proven_global.sni", false);
            z30.k = listN2;
        }
        return new hv0(listH, listH0, listX, list, listN2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d8 A[EDGE_INSN: B:84:0x01d8->B:102:0x0213 BREAK  A[LOOP:0: B:96:0x01ff->B:177:?]] */
    /* JADX WARN: Type inference failed for: r13v1, types: [au] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.nf j4(java.lang.String r19, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.j4(java.lang.String, java.lang.String, boolean):nf");
    }

    public final Set k0() {
        SharedPreferences sharedPreferences = this.b;
        du duVar = du.d;
        Set<String> stringSet = sharedPreferences.getStringSet("direct_apps_excluded", duVar);
        return stringSet != null ? ig.P0(stringSet) : duVar;
    }

    public final Set k1() {
        SharedPreferences sharedPreferences = this.b;
        du duVar = du.d;
        Set<String> stringSet = sharedPreferences.getStringSet("split_apps", duVar);
        return stringSet == null ? duVar : stringSet;
    }

    public final boolean k5() {
        pc0 pc0Var = pc0.a;
        Context context = this.a;
        context.getClass();
        Set setA = pc0Var.a(context);
        if (!setA.isEmpty()) {
            Set setK1 = k1();
            ArrayList arrayList = new ArrayList(kg.h0(setK1, 10));
            Iterator it = setK1.iterator();
            while (it.hasNext()) {
                gg0.p((String) it.next(), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!pw0.s0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Set setP0 = ig.P0(arrayList2);
            int iL1 = l1();
            if (iL1 != 1) {
                if (iL1 == 2) {
                    if (!setA.isEmpty()) {
                        Iterator it2 = setA.iterator();
                        while (it2.hasNext()) {
                            if (!setP0.contains((String) it2.next())) {
                            }
                        }
                    }
                }
                return true;
            }
            if (!setA.isEmpty()) {
                Iterator it3 = setA.iterator();
                while (it3.hasNext()) {
                    if (setP0.contains((String) it3.next())) {
                        break;
                    }
                }
            }
            pc0 pc0Var2 = pc0.a;
            if (!setP0.isEmpty()) {
                Iterator it4 = setP0.iterator();
                while (it4.hasNext()) {
                    if (pc0.b((String) it4.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final rp l0() {
        String string = this.b.getString("direct_ui_snapshot", null);
        if (string == null) {
            string = "";
        }
        if (!pw0.s0(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("ipv4");
                String str = strOptString == null ? "" : strOptString;
                String strOptString2 = jSONObject.optString("ipv6");
                String str2 = strOptString2 == null ? "" : strOptString2;
                String strOptString3 = jSONObject.optString("country");
                String str3 = strOptString3 == null ? "" : strOptString3;
                rp rpVar = new rp(str, str2, jSONObject.optLong("observed_at", 0L), str3);
                if (pw0.s0(str) && pw0.s0(str2)) {
                    if (!pw0.s0(str3)) {
                    }
                }
                return rpVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final int l1() {
        return this.b.getInt("split_mode", 0);
    }

    public final String l4(String str, String str2) throws IOException {
        String strH3 = h3(str2);
        if (!pw0.s0(strH3)) {
            return strH3;
        }
        if (pw0.s0(str)) {
            return "";
        }
        String strF3 = f3(str);
        if (pw0.s0(strF3)) {
            return "";
        }
        if (s1().equals("custom") && strF3.equals(q1())) {
            return "custom";
        }
        Context context = this.a;
        context.getClass();
        return z30.x(context).contains(strF3) ? "global" : z30.D(context).contains(strF3) ? "russia" : "";
    }

    public final int m() {
        int i;
        synchronized (E) {
            List listD1 = D1(null);
            if (listD1.isEmpty()) {
                i = 0;
            } else {
                Iterator it = listD1.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!pw0.s0(((m81) it.next()).A) && (i = i + 1) < 0) {
                        jg.f0();
                        throw null;
                    }
                }
            }
            if (i == 0) {
                return 0;
            }
            ArrayList arrayList = new ArrayList(kg.h0(listD1, 10));
            Iterator it2 = listD1.iterator();
            while (it2.hasNext()) {
                arrayList.add(m81.a((m81) it2.next(), null, null, null, null, 0, null, null, 0L, 0L, 0L, 0, null, false, 0, 0, 0.0d, 0L, 0, 0, 0, 0, 0L, 0L, 0L, "", null, 201326591));
            }
            F4(arrayList);
            return i;
        }
    }

    public final jq m0() {
        iq iqVarF0 = f0();
        if (iqVarF0 == null) {
            return new jq(false, false, false, "", "");
        }
        iq iqVarX = X();
        boolean z = true;
        boolean z2 = iqVarX != null;
        if (iqVarX != null) {
            z = false;
        }
        return new jq(true, z2, z, iqVarF0.b, iqVarF0.c);
    }

    public final yp0 m4(boolean z) {
        g71 g71VarB2;
        g71 g71VarB22 = B2();
        if (g71VarB22 != null) {
            return new yp0(g71VarB22, "saved-config", true);
        }
        g71 g71VarN4 = n4(Z0());
        if (g71VarN4 != null) {
            return new yp0(g71VarN4, "restart-session", false);
        }
        g71 g71VarN42 = n4(Q0(System.currentTimeMillis()));
        if (g71VarN42 != null) {
            return new yp0(g71VarN42, "pending-bootstrap-restart", false);
        }
        if (z && Q() && (g71VarB2 = B2()) != null) {
            return new yp0(g71VarB2, "bootstrap-seed", true);
        }
        return null;
    }

    public final boolean m5() {
        if (y1().isEmpty()) {
            Set set = g61.v;
            if (v21.g(x1()) == null) {
                return false;
            }
        }
        return t2();
    }

    public final void n(String str) {
        String strD = gg0.d(str, str);
        if (strD.length() == 0) {
            return;
        }
        synchronized (S) {
            JSONObject jSONObjectY3 = y3(this.o);
            if (jSONObjectY3 == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectY3.optJSONObject("pending");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            if (jSONObjectOptJSONObject.has(strD)) {
                jSONObjectOptJSONObject.remove(strD);
                jSONObjectY3.put("pending", jSONObjectOptJSONObject);
                AtomicFile atomicFile = this.o;
                String string = jSONObjectY3.toString();
                string.getClass();
                K5(atomicFile, string);
            }
        }
    }

    public final tv0 n0() {
        SharedPreferences sharedPreferences = this.b;
        boolean zContains = sharedPreferences.contains("dns_exclusive_restore_mode");
        String string = sharedPreferences.getString("dns_exclusive_restore_target", "");
        String str = string != null ? string : "";
        if (!zContains || pw0.s0(str)) {
            return null;
        }
        int i = sharedPreferences.getInt("dns_exclusive_restore_mode", 0);
        Set<String> set = du.d;
        Set<String> stringSet = sharedPreferences.getStringSet("dns_exclusive_restore_apps", set);
        if (stringSet != null) {
            set = stringSet;
        }
        return new tv0(i, set, str);
    }

    public final String n1() {
        String strOptString = J3().optString("active_host");
        if (!pw0.s0(strOptString)) {
            return strOptString;
        }
        String string = this.b.getString("traffic_mask_active_host", "");
        return string == null ? "" : string;
    }

    public final g71 n4(pq0 pq0Var) {
        pq0 pq0Var2 = pq0Var;
        if (pq0Var2 != null) {
            if (!a40.a(pq0Var2.a, "warp")) {
                pq0Var2 = null;
            }
            if (pq0Var2 != null) {
                String str = pq0Var2.c;
                if (str == null) {
                    str = "";
                }
                String string = pw0.L0(str).toString();
                String str2 = pq0Var2.d;
                if (str2 == null) {
                    str2 = "";
                }
                String string2 = pw0.L0(str2).toString();
                String str3 = pq0Var2.e;
                if (str3 == null) {
                    str3 = "";
                }
                String string3 = pw0.L0(str3).toString();
                String str4 = pq0Var2.f;
                if (str4 == null) {
                    str4 = "";
                }
                String string4 = pw0.L0(str4).toString();
                String str5 = pq0Var2.g;
                if (str5 == null) {
                    str5 = "";
                }
                String string5 = pw0.L0(str5).toString();
                if (!pw0.s0(string) && !pw0.s0(string2) && !pw0.s0(string3) && !pw0.s0(string4) && !pw0.s0(string5)) {
                    SharedPreferences sharedPreferences = this.b;
                    String string6 = sharedPreferences.getString("public_key", "");
                    return new g71(string, string6 != null ? string6 : "", string2, string3, string4, string5, a3(pq0Var2.h), sharedPreferences.getString("access_token", null), sharedPreferences.getString("device_id", null), sharedPreferences.getString("license", null), H0());
                }
            }
        }
        return null;
    }

    public final boolean n5() {
        if (e2()) {
            return true;
        }
        u70 u70Var = u70.a;
        Context context = this.a;
        context.getClass();
        if (!u70Var.e(context).b) {
            return false;
        }
        String strS0 = s0();
        int iHashCode = strS0.hashCode();
        return iHashCode == 3248 ? !strS0.equals("eu") : !(iHashCode == 3742 ? strS0.equals("us") : iHashCode == 115031 && strS0.equals("tor"));
    }

    public final void o() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.remove("app_update_download_id");
        editorEdit.remove("app_update_downloaded_path");
        editorEdit.remove("app_update_downloaded_version");
        editorEdit.commit();
    }

    public final mr o0() {
        String string = this.b.getString("dns_settings_json", null);
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = pw0.L0(string).toString();
        if (pw0.s0(string2)) {
            return new mr();
        }
        try {
            JSONObject jSONObject = new JSONObject(string2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_override");
            boolean z = false;
            boolean zOptBoolean = jSONObject.optBoolean("global_enabled", false);
            String strQ2 = Q2(jSONObject.optString("global_primary_dns"), jSONObject.optString("global_secondary_dns"));
            String strR2 = R2(jSONObject.optString("global_encrypted_fallback"));
            boolean zOptBoolean2 = jSONObject.optBoolean("allow_plain_fallback", true);
            String strS2 = S2(jSONObject.optString("route_mode"));
            boolean z2 = jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enabled", false);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("package_name") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            String string3 = pw0.L0(strOptString).toString();
            String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("app_label") : null;
            if (strOptString2 != null) {
                str = strOptString2;
            }
            String string4 = pw0.L0(str).toString();
            String strQ22 = Q2(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("primary_dns") : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("secondary_dns") : null);
            String strR22 = R2(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("encrypted_fallback") : null);
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.optBoolean("allow_plain_fallback", true)) {
                z = true;
            }
            return new mr(zOptBoolean, strQ2, "", strR2, zOptBoolean2, strS2, new iq(z2, string3, string4, strQ22, "", strR22, !z));
        } catch (Exception unused) {
            return new mr();
        }
    }

    public final String o1() {
        String strOptString = J3().optString("active_pool");
        if (pw0.s0(strOptString)) {
            String string = this.b.getString("traffic_mask_active_pool", null);
            if (string == null) {
                string = "";
            }
            strOptString = string;
        }
        return h3(strOptString);
    }

    public final boolean o2() {
        JSONObject jSONObjectY3 = y3(this.v);
        if (jSONObjectY3 != null) {
            return jSONObjectY3.optBoolean("requested", false);
        }
        return false;
    }

    public final long o3(String str) {
        long jOptLong;
        synchronized (D) {
            jOptLong = D3().optLong(str, 0L);
        }
        return jOptLong;
    }

    public final void o4(String str, af afVar) {
        String strD = gg0.d(str, str);
        if (strD.length() == 0) {
            return;
        }
        synchronized (S) {
            try {
                JSONObject jSONObjectY3 = y3(this.o);
                if (jSONObjectY3 == null) {
                    jSONObjectY3 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectY3.optJSONObject("items");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                if (afVar == null) {
                    jSONObjectOptJSONObject.remove(strD);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sni", afVar.b);
                    jSONObject.put("i1", afVar.c);
                    jSONObject.put("at", afVar.d);
                    jSONObject.put("attempts", afVar.e);
                    jSONObjectOptJSONObject.put(strD, jSONObject);
                }
                jSONObjectY3.put("items", jSONObjectOptJSONObject);
                AtomicFile atomicFile = this.o;
                String string = jSONObjectY3.toString();
                string.getClass();
                K5(atomicFile, string);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List o5(List list, Integer num) {
        double dDoubleValue;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i = ((j81) obj).a;
            if (1 <= i && i < 65536) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            Integer numValueOf = Integer.valueOf(((j81) obj2).a);
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            Iterator it2 = ((List) entry.getValue()).iterator();
            if (!it2.hasNext()) {
                s7.u("Empty collection can't be reduced.");
                return null;
            }
            Object next = it2.next();
            while (it2.hasNext()) {
                j81 j81Var = (j81) it2.next();
                j81 j81Var2 = (j81) next;
                int i3 = j81Var2.b;
                int iIntValue2 = j81Var2.c;
                int i4 = j81Var.b;
                int i5 = j81Var.c;
                int iMax = Math.max(i3, i4);
                Integer numValueOf2 = Integer.valueOf(iIntValue2);
                if (iIntValue2 <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : i5;
                Integer numValueOf3 = Integer.valueOf(i5);
                if (i5 <= 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    iIntValue2 = numValueOf3.intValue();
                }
                int iMin = Math.min(iIntValue3, iIntValue2);
                if (iMin < 0) {
                    iMin = 0;
                }
                int iMax2 = Math.max(j81Var2.d, j81Var.d);
                int iMax3 = Math.max(j81Var2.e, j81Var.e);
                List listC0 = jg.c0(Double.valueOf(j81Var2.f), Double.valueOf(j81Var.f));
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = listC0.iterator();
                while (true) {
                    dDoubleValue = 0.0d;
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    double dDoubleValue2 = ((Number) next2).doubleValue();
                    if (Math.abs(dDoubleValue2) <= Double.MAX_VALUE && dDoubleValue2 > 0.0d) {
                        arrayList4.add(next2);
                    }
                }
                Double dA0 = ig.A0(arrayList4);
                if (dA0 != null) {
                    dDoubleValue = dA0.doubleValue();
                }
                it = it;
                next = new j81(iIntValue, iMax, iMin, iMax2, iMax3, dDoubleValue, Math.max(j81Var2.g, j81Var.g), Math.max(j81Var2.h, j81Var.h));
                it2 = it2;
            }
            arrayList3.add((j81) next);
        }
        int i6 = 8;
        return ig.G0(arrayList3, new e9(9, new of(new of(new e9(12, new e9(i6, new e9(11, new e9(7, new e9(10, new c4(i6)))))), 3, num), 4, this)));
    }

    public final void p() {
        int i;
        List listC0 = jg.c0("wifi_stable_last_success_", "cell_stable_last_success_", "eth_stable_last_success_", "other_stable_last_success_");
        SharedPreferences sharedPreferences = this.b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove("last_success_port");
        editorEdit.remove("last_success_protocol");
        editorEdit.remove("last_success_at");
        editorEdit.remove("last_success_endpoint");
        editorEdit.remove("last_success_mode");
        editorEdit.remove("warp_last_success_port");
        editorEdit.remove("warp_last_success_protocol");
        editorEdit.remove("warp_last_success_at");
        editorEdit.remove("warp_last_success_endpoint");
        editorEdit.remove("warp_last_success_mode");
        editorEdit.remove("stable_last_success_port");
        editorEdit.remove("stable_last_success_protocol");
        editorEdit.remove("stable_last_success_at");
        editorEdit.remove("stable_last_success_endpoint");
        editorEdit.remove("stable_last_success_mode");
        editorEdit.remove("stable_last_success_network_signature");
        Set<String> setKeySet = sharedPreferences.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (!listC0.isEmpty()) {
                Iterator it2 = listC0.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (xw0.j0(str, (String) it2.next(), false)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            editorEdit.remove((String) obj);
        }
        editorEdit.apply();
    }

    public final String p0() {
        String string = this.b.getString("domain_bypass_custom", "");
        return string == null ? "" : string;
    }

    public final boolean p1() {
        return this.b.getBoolean("traffic_mask_enabled", true);
    }

    public final boolean p2() {
        return np0.c(s0()).equals("proton");
    }

    public final String p3(String str) {
        String strOptString;
        synchronized (D) {
            strOptString = D3().optString(str);
        }
        strOptString.getClass();
        return strOptString;
    }

    public final void p4(String str, String str2, long j, String str3) {
        String strD = gg0.d(str, str);
        if (strD.length() == 0 || pw0.s0(str3)) {
            return;
        }
        synchronized (S) {
            try {
                JSONObject jSONObjectY3 = y3(this.o);
                if (jSONObjectY3 == null) {
                    jSONObjectY3 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectY3.optJSONObject("items");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectY3.optJSONObject("attempts");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(strD);
                int iMax = Math.max(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("attempts", 0) : 0, jSONObjectOptJSONObject2.optInt(strD, 0));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sni", str2);
                jSONObject.put("i1", str3);
                jSONObject.put("at", j);
                int i = iMax + 1;
                jSONObject.put("attempts", i);
                jSONObjectOptJSONObject.put(strD, jSONObject);
                jSONObjectOptJSONObject2.put(strD, i);
                jSONObjectY3.put("items", jSONObjectOptJSONObject);
                jSONObjectY3.put("attempts", jSONObjectOptJSONObject2);
                jSONObjectY3.put("last_step_at", j);
                AtomicFile atomicFile = this.o;
                String string = jSONObjectY3.toString();
                string.getClass();
                K5(atomicFile, string);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String q0() {
        String string = this.b.getString("domain_bypass_zones", "");
        return string == null ? "" : string;
    }

    public final String q1() {
        return f3(this.b.getString("traffic_mask_host", "ads.max.ru"));
    }

    public final boolean q2() {
        return this.b.getBoolean("russian_direct_apps_enabled", true);
    }

    public final void q4(g71 g71Var) {
        g71Var.getClass();
        String strA3 = a3(g71Var.g);
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putString("private_key", g71Var.a);
        editorEdit.putString("public_key", g71Var.b);
        editorEdit.putString("ipv4", g71Var.c);
        editorEdit.putString("ipv6", g71Var.d);
        editorEdit.putString("peer_pub", g71Var.e);
        editorEdit.putString("peer_endpoint", g71Var.f);
        editorEdit.putString("reserved", strA3);
        String str = g71Var.h;
        editorEdit.putString("access_token", str);
        String str2 = g71Var.i;
        editorEdit.putString("device_id", str2);
        editorEdit.putString("license", g71Var.j);
        editorEdit.putBoolean("is_registered", true);
        if (str != null && !pw0.s0(str) && str2 != null && !pw0.s0(str2)) {
            editorEdit.remove("masque_bootstrap_failed_at");
        }
        editorEdit.commit();
    }

    public final void r() {
        String string = pw0.L0("MASQUE").toString();
        if (string == null) {
            string = "";
        }
        if (!pw0.s0(string) && y0().equalsIgnoreCase(string)) {
            p();
        }
    }

    public final String r0() {
        String string = this.b.getString("app_update_downloaded_version", "");
        return string == null ? "" : string;
    }

    public final String r1(String str) {
        String strH3 = h3(str);
        boolean zEquals = strH3.equals("global");
        SharedPreferences sharedPreferences = this.b;
        if (zEquals) {
            String string = sharedPreferences.getString("traffic_mask_last_success_host_global", "");
            if (string != null) {
                return string;
            }
        } else {
            if (!strH3.equals("russia")) {
                String string2 = sharedPreferences.getString("traffic_mask_last_success_host", "");
                return string2 == null ? "" : string2;
            }
            String string3 = sharedPreferences.getString("traffic_mask_last_success_host_russia", "");
            if (string3 != null) {
                return string3;
            }
        }
        return "";
    }

    public final boolean r2() {
        long j = this.b.getLong("soft_reapply_pending_until", 0L);
        return j > 0 && j > System.currentTimeMillis();
    }

    public final List r3(JSONObject jSONObject, int i) {
        int iOptInt;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("preferred_ports");
        if (jSONArrayOptJSONArray == null) {
            return au.d;
        }
        w60 w60VarG = sn0.g();
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && 1 <= (iOptInt = jSONObjectOptJSONObject.optInt("port", -1)) && iOptInt < 65536) {
                int iOptInt2 = jSONObjectOptJSONObject.optInt("success_count", 0);
                int i3 = iOptInt2 < 0 ? 0 : iOptInt2;
                int iOptInt3 = jSONObjectOptJSONObject.optInt("failure_count", 0);
                int i4 = iOptInt3 < 0 ? 0 : iOptInt3;
                int iOptInt4 = jSONObjectOptJSONObject.optInt("probe_count", 0);
                int i5 = iOptInt4 < 0 ? 0 : iOptInt4;
                int iOptInt5 = jSONObjectOptJSONObject.optInt("ping_successes", 0);
                int i6 = iOptInt5 < 0 ? 0 : iOptInt5;
                double dOptDouble = jSONObjectOptJSONObject.optDouble("avg_ping_ms", 0.0d);
                Double dValueOf = Double.valueOf(dOptDouble);
                if (Math.abs(dOptDouble) > Double.MAX_VALUE) {
                    dValueOf = null;
                }
                w60VarG.add(new j81(iOptInt, i3, i4, i5, i6, dValueOf != null ? dValueOf.doubleValue() : 0.0d, jSONObjectOptJSONObject.optLong("last_success_at", 0L), jSONObjectOptJSONObject.optLong("last_checked_at", 0L)));
            }
        }
        return o5(sn0.d(w60VarG), Integer.valueOf(i));
    }

    public final void s() {
        this.b.edit().remove("opera_bootstrap_warp_pending_region").remove("opera_bootstrap_warp_pending_until").commit();
    }

    public final String s0() {
        String strOptString = z3().optString("region");
        if (pw0.s0(strOptString)) {
            strOptString = "auto";
        }
        return np0.c(strOptString);
    }

    public final String s1() {
        return g3(this.b.getString("traffic_mask_mode", "auto"));
    }

    public final boolean s2() {
        long j = this.b.getLong("transient_connecting_pending_until", 0L);
        return j > 0 && j > System.currentTimeMillis();
    }

    public final void s3(String str, String str2) {
        String strW2 = W2(str2);
        if (pw0.s0(strW2)) {
            return;
        }
        List listZ = sn0.z(strW2);
        List listL0 = L0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (!a40.a((String) obj, strW2)) {
                arrayList.add(obj);
            }
        }
        u4(str, ig.C0(listZ, arrayList));
    }

    public final void t() {
        this.b.edit().remove("pending_warp_bootstrap_restart_json").remove("pending_warp_bootstrap_restart_until").commit();
    }

    public final String t0() {
        return U2(A3().optString("protocol", "auto"));
    }

    public final String t1() {
        String strOptString = J3().optString("recent_probe_pool");
        if (pw0.s0(strOptString)) {
            String string = this.b.getString("traffic_mask_recent_probe_pool", null);
            if (string == null) {
                string = "";
            }
            strOptString = string;
        }
        return h3(strOptString);
    }

    public final boolean t2() {
        boolean zE2 = e2();
        String strI4 = i4();
        String strC = np0.c(s0());
        String strJ = null;
        if (zE2) {
            String string = pw0.L0(strI4).toString();
            if (string != null) {
                Locale locale = Locale.US;
                strJ = gg0.j(locale, string, locale);
            }
            return (strJ != null ? strJ : "").equals("vless");
        }
        String string2 = pw0.L0(strC).toString();
        if (string2 != null) {
            Locale locale2 = Locale.US;
            strJ = gg0.j(locale2, string2, locale2);
        }
        return (strJ != null ? strJ : "").equals("vless");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t3(String str) {
        ArrayList arrayList;
        String strD = gg0.d(str, str);
        if (strD.length() == 0) {
            return false;
        }
        List listY1 = y1();
        listY1.getClass();
        int iIndexOf = listY1.indexOf(strD);
        if (iIndexOf <= 0) {
            arrayList = listY1;
        } else {
            arrayList = new ArrayList(listY1.size());
            arrayList.add(strD);
            int i = 0;
            for (Object obj : listY1) {
                int i2 = i + 1;
                if (i < 0) {
                    jg.g0();
                    throw null;
                }
                if (i != iIndexOf) {
                    arrayList.add(obj);
                }
                i = i2;
            }
        }
        if (arrayList == listY1) {
            return false;
        }
        O5(x1(), arrayList);
        return true;
    }

    public final void t4(String str) throws IOException {
        int i;
        K5(this.p, str == null ? "" : str);
        SharedPreferences sharedPreferences = this.b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove("masque_config_json");
        if (str != null && !pw0.s0(str)) {
            editorEdit.remove("masque_identity_wanted");
        }
        if (str != null && !pw0.s0(str)) {
            Set<String> setKeySet = sharedPreferences.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str2 = (String) next;
                str2.getClass();
                if (xw0.j0(str2, "warp_attempt_cooldown|masque|", false)) {
                    arrayList.add(next);
                }
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                editorEdit.remove((String) obj);
            }
        }
        editorEdit.commit();
    }

    public final void u() {
        this.b.edit().remove("reserve_warp_identity_json").remove("warp_identity_backfill_failed_at").commit();
    }

    public final ef u0() {
        JSONObject jSONObjectY3 = y3(this.i);
        if (jSONObjectY3 != null) {
            String strOptString = jSONObjectY3.optString("country");
            strOptString.getClass();
            String strOptString2 = jSONObjectY3.optString("colo");
            strOptString2.getClass();
            String strOptString3 = jSONObjectY3.optString("ip");
            strOptString3.getClass();
            return new ef(strOptString, strOptString2, jSONObjectY3.optLong("observed_at", 0L), strOptString3);
        }
        SharedPreferences sharedPreferences = this.b;
        String string = sharedPreferences.getString("last_exit_country", "");
        String str = string == null ? "" : string;
        String string2 = sharedPreferences.getString("last_exit_colo", "");
        String str2 = string2 == null ? "" : string2;
        String string3 = sharedPreferences.getString("last_exit_ip", "");
        return new ef(str, str2, sharedPreferences.getLong("last_exit_observed_at", 0L), string3 == null ? "" : string3);
    }

    public final boolean u2() {
        return t2();
    }

    public final void u3(String str) {
        str.getClass();
        synchronized (E) {
            try {
                ArrayList arrayList = new ArrayList(D1(null));
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        i = -1;
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (a40.a(((m81) obj).a, str)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    arrayList.set(i, m81.a((m81) arrayList.get(i), null, null, null, null, 0, null, null, 0L, 0L, System.currentTimeMillis(), 0, null, false, 0, 0, 0.0d, 0L, 0, 0, 0, 0, 0L, 0L, 0L, null, null, 268434943));
                    F4(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u4(String str, List list) {
        str.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(W2((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!pw0.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        List listH0 = ig.H0(ig.M0(ig.O0(arrayList2)), 16);
        String strY2 = Y2(str);
        if (pw0.s0(strY2)) {
            strY2 = "EU";
        }
        String strConcat = "opera_pinned_endpoints_".concat(strY2);
        J(new ve(listH0, i, strConcat));
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences.contains(strConcat)) {
            sharedPreferences.edit().remove(strConcat).commit();
        }
    }

    public final void v() {
        this.b.edit().remove("soft_reapply_pending_until").commit();
    }

    public final String v0() {
        return this.b.getString("last_success_endpoint", null);
    }

    public final v11 v1() {
        String strX3 = x3(this.f);
        if (pw0.s0(strX3)) {
            strX3 = null;
        }
        if (strX3 == null && (strX3 = this.b.getString("tunnel_ui_snapshot", null)) == null) {
            strX3 = "";
        }
        if (!pw0.s0(strX3)) {
            try {
                JSONObject jSONObject = new JSONObject(strX3);
                String strOptString = jSONObject.optString("ipv4");
                String str = strOptString == null ? "" : strOptString;
                String strOptString2 = jSONObject.optString("ipv6");
                String str2 = strOptString2 == null ? "" : strOptString2;
                String strOptString3 = jSONObject.optString("country");
                String str3 = strOptString3 == null ? "" : strOptString3;
                String strOptString4 = jSONObject.optString("backend");
                if (pw0.s0(strOptString4)) {
                    strOptString4 = "WARP";
                }
                String str4 = strOptString4;
                String strOptString5 = jSONObject.optString("transport");
                v11 v11Var = new v11(str, str2, str3, str4, strOptString5 == null ? "" : strOptString5, jSONObject.optLong("observed_at", 0L));
                if (pw0.s0(str) && pw0.s0(str2)) {
                    if (!pw0.s0(str3)) {
                    }
                }
                return v11Var;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean v2(String str, String str2, String str3, int i, String str4, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        String strE5 = E5(i, str, str2, str3, str4);
        if (strE5 != null) {
            SharedPreferences sharedPreferences = this.b;
            long j2 = sharedPreferences.getLong(strE5, 0L);
            if (j2 > 0) {
                if (j2 > j) {
                    return true;
                }
                sharedPreferences.edit().remove(strE5).apply();
                return false;
            }
        }
        return false;
    }

    public final void w() {
        this.b.edit().remove("transient_connecting_pending_until").commit();
    }

    public final String w0() {
        String string = this.b.getString("last_success_mode", y0());
        return string == null ? y0() : string;
    }

    public final long w1() {
        return this.b.getLong("app_update_download_id", -1L);
    }

    public final boolean w2(m81 m81Var, long j) {
        m81Var.getClass();
        long j2 = m81Var.i;
        lf lfVarN3 = N3(m81Var);
        long jM = M(m81Var);
        int iL = L(m81Var);
        int iN = N(m81Var);
        double dK = K(m81Var);
        if (jM > 0 && iL > 0 && iN <= 0 && jM >= j2) {
            return false;
        }
        if (iN >= 3 && dK > 0.0d) {
            return true;
        }
        long j3 = lfVarN3.j;
        long j4 = lfVarN3.i;
        if (j3 > j4 && lfVarN3.f > 0) {
            return false;
        }
        if (lfVarN3.c > 0 && j4 >= j3) {
            return true;
        }
        if (lfVarN3.b <= 0 || j4 < j3) {
            return m81Var.l >= 2 && j2 > 0 && j - j2 <= 2592000000L;
        }
        return true;
    }

    public final void w3(JSONObject jSONObject, List list, int i) throws JSONException {
        List<j81> listO5 = o5(list, Integer.valueOf(i));
        if (listO5.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (j81 j81Var : listO5) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("port", j81Var.a);
            jSONObject2.put("success_count", j81Var.b);
            jSONObject2.put("failure_count", j81Var.c);
            jSONObject2.put("probe_count", j81Var.d);
            jSONObject2.put("ping_successes", j81Var.e);
            jSONObject2.put("avg_ping_ms", j81Var.f);
            jSONObject2.put("last_success_at", j81Var.g);
            jSONObject2.put("last_checked_at", j81Var.h);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("preferred_ports", jSONArray);
    }

    public final void w4(pq0 pq0Var) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (pq0Var == null) {
            editorEdit.remove("restart_session_json");
        } else {
            editorEdit.putString("restart_session_json", P(pq0Var));
        }
        editorEdit.commit();
    }

    public final void x() throws IOException {
        K5(this.w, "");
    }

    public final int x0() {
        return this.b.getInt("last_success_port", -1);
    }

    public final String x1() {
        String strOptString = L3().optString("active");
        strOptString.getClass();
        return pw0.L0(strOptString).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x4(java.lang.String r15, java.lang.String r16, int r17, int r18, java.lang.String r19, java.lang.String r20, java.lang.Boolean r21) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.x4(java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.Boolean):void");
    }

    public final void y() throws IOException {
        this.b.edit().remove("tunnel_ui_snapshot").commit();
        K5(this.f, "");
    }

    public final String y0() {
        String string = this.b.getString("last_success_protocol", "MASQUE");
        return string == null ? "MASQUE" : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [rq0] */
    public final List y1() {
        List rq0Var;
        String strOptString = L3().optString("links");
        strOptString.getClass();
        boolean zS0 = pw0.s0(strOptString);
        List list = au.d;
        if (zS0) {
            return list;
        }
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            w60 w60Var = new w60(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString2 = jSONArray.optString(i);
                strOptString2.getClass();
                String string = pw0.L0(strOptString2).toString();
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    w60Var.add(string);
                }
            }
            rq0Var = sn0.d(w60Var);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (!(rq0Var instanceof rq0)) {
            list = rq0Var;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Double] */
    public final void y5(List list) throws Throwable {
        Throwable th = null;
        List listD1 = list == null ? D1(null) : list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD1) {
            m81 m81Var = (m81) obj;
            if (n2(m81Var.b, m81Var.d, m81Var.n, m81Var.o, m81Var.f)) {
                arrayList.add(obj);
            }
        }
        List listP5 = p5(this, arrayList);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("generated_at", System.currentTimeMillis());
        jSONObject.put("stats_profile", q5());
        jSONObject.put("count", listP5.size());
        String str = "items";
        JSONArray jSONArray = new JSONArray();
        Iterator it = listP5.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                Throwable th2 = th;
                jg.g0();
                throw th2;
            }
            m81 m81Var2 = (m81) next;
            double dJ1 = J1(this, m81Var2);
            ?? ValueOf = Double.valueOf(dJ1);
            if (Math.abs(dJ1) > Double.MAX_VALUE) {
                ValueOf = th;
            }
            double dDoubleValue = ValueOf != 0 ? ValueOf.doubleValue() : 0.0d;
            int iO = O(m81Var2);
            int iN = N(m81Var2);
            double dK = K(m81Var2);
            Throwable th3 = th;
            long jM = M(m81Var2);
            int iL = L(m81Var2);
            Iterator it2 = it;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("rank", i2);
            jSONObject2.put("id", m81Var2.a);
            jSONObject2.put("engine", m81Var2.b);
            jSONObject2.put("mode", m81Var2.c);
            jSONObject2.put("host", m81Var2.d);
            jSONObject2.put("port", m81Var2.e);
            jSONObject2.put("endpoint_source", m81Var2.f);
            jSONObject2.put("raw_config", m81Var2.g);
            JSONArray jSONArray2 = jSONArray;
            jSONObject2.put("created_at", m81Var2.h);
            jSONObject2.put("last_verified_at", m81Var2.i);
            jSONObject2.put("promoted_at", m81Var2.j);
            jSONObject2.put("seed_order", m81Var2.k);
            jSONObject2.put("success_count", m81Var2.l);
            jSONObject2.put("scope", m81Var2.m);
            jSONObject2.put("manual", m81Var2.n);
            jSONObject2.put("user_imported", m81Var2.o);
            jSONObject2.put("priority_score", dDoubleValue);
            jSONObject2.put("quality_probe_count", iO);
            jSONObject2.put("quality_ping_successes", iN);
            jSONObject2.put("quality_avg_ping_ms", dK);
            jSONObject2.put("quality_last_checked_at", jM);
            jSONObject2.put("quality_failure_count", iL);
            jSONObject2.put("churn_windows", m81Var2.u);
            jSONObject2.put("churn_rekeys", m81Var2.v);
            jSONObject2.put("hold_windows", m81Var2.w);
            jSONObject2.put("hold_stall_ms", m81Var2.x);
            jSONObject2.put("hold_span_ms", m81Var2.y);
            jSONObject2.put("hold_checked_at", m81Var2.z);
            jSONObject2.put("hold_stall_normalized_ms", H5(m81Var2));
            jSONObject2.put("hold_grade", G5(this, m81Var2));
            jSONObject2.put("preferred_sni", m81Var2.A);
            w3(jSONObject2, m81Var2.B, m81Var2.e);
            jSONArray2.put(jSONObject2);
            listP5 = listP5;
            jSONArray = jSONArray2;
            str = str;
            th = th3;
            it = it2;
            jSONObject = jSONObject;
            i = i2;
        }
        Object objI0 = th;
        List list2 = listP5;
        JSONObject jSONObject3 = jSONObject;
        jSONObject3.put(str, jSONArray);
        String str2 = "release_seed_items";
        JSONArray jSONArray3 = new JSONArray();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            m81 m81Var3 = (m81) obj2;
            if (!m81Var3.n && !m81Var3.o && xw0.d0(m81Var3.f, "bundled-seed")) {
                arrayList2.add(obj2);
            }
        }
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            int i5 = i3 + 1;
            int i6 = i4 + 1;
            if (i4 < 0) {
                jg.g0();
                throw objI0;
            }
            m81 m81Var4 = (m81) obj3;
            int iO2 = O(m81Var4);
            int iN2 = N(m81Var4);
            double dK2 = K(m81Var4);
            long jM2 = M(m81Var4);
            int iL2 = L(m81Var4);
            ArrayList arrayList3 = arrayList2;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("rank", i6);
            jSONObject4.put("engine", m81Var4.b);
            jSONObject4.put("mode", m81Var4.c);
            jSONObject4.put("host", m81Var4.d);
            jSONObject4.put("port", m81Var4.e);
            jSONObject4.put("scope", m81Var4.m);
            jSONObject4.put("endpoint_source", "bundled-seed");
            jSONObject4.put("success_count", m81Var4.l);
            jSONObject4.put("last_verified_at", m81Var4.i);
            jSONObject4.put("raw_config", m81Var4.g);
            jSONObject4.put("quality_probe_count", iO2);
            jSONObject4.put("quality_ping_successes", iN2);
            jSONObject4.put("quality_avg_ping_ms", dK2);
            jSONObject4.put("quality_last_checked_at", jM2);
            jSONObject4.put("quality_failure_count", iL2);
            jSONObject4.put("churn_windows", m81Var4.u);
            jSONObject4.put("churn_rekeys", m81Var4.v);
            jSONObject4.put("hold_windows", m81Var4.w);
            jSONObject4.put("hold_stall_ms", m81Var4.x);
            jSONObject4.put("hold_span_ms", m81Var4.y);
            jSONObject4.put("hold_checked_at", m81Var4.z);
            jSONObject4.put("preferred_sni", m81Var4.A);
            w3(jSONObject4, m81Var4.B, m81Var4.e);
            jSONArray3.put(jSONObject4);
            jSONObject3 = jSONObject3;
            i4 = i6;
            arrayList2 = arrayList3;
            size = size;
            i3 = i5;
            str2 = str2;
        }
        jSONObject3.put(str2, jSONArray3);
        String string = jSONObject3.toString(2);
        try {
            File parentFile = this.z.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = this.z;
            if (!file.exists()) {
                file = objI0;
            }
            if (file != null) {
                objI0 = rv.i0(file, rd.a);
            }
            if (objI0 == 0) {
                objI0 = "";
            }
            if (!objI0.equals(string)) {
                File file2 = this.z;
                string.getClass();
                rv.j0(file2, string, rd.a);
            }
            synchronized (C) {
                H = this.z.getAbsolutePath();
                I = this.z.lastModified();
                J = this.z.length();
                K = list2;
            }
        } catch (Throwable unused) {
        }
    }

    public final void z() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.remove("app_update_repair_active");
        editorEdit.remove("app_update_repair_version");
        editorEdit.remove("app_update_repair_downloaded_bytes");
        editorEdit.remove("app_update_repair_total_bytes");
        editorEdit.remove("app_update_repair_status");
        editorEdit.commit();
    }

    public final String z0() {
        String string = this.b.getString("app_update_last_sha256", "");
        return string == null ? "" : string;
    }

    public final u61 z1() {
        Object rq0Var;
        JSONObject jSONObjectY3 = y3(this.x);
        if (jSONObjectY3 != null) {
            String strOptString = jSONObjectY3.optString("url");
            strOptString.getClass();
            String string = pw0.L0(strOptString).toString();
            if (!pw0.s0(string)) {
                try {
                    JSONArray jSONArray = new JSONArray(jSONObjectY3.optString("known_identities"));
                    w60 w60Var = new w60(jSONArray.length());
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString2 = jSONArray.optString(i);
                        strOptString2.getClass();
                        if (strOptString2.length() <= 0) {
                            strOptString2 = null;
                        }
                        if (strOptString2 != null) {
                            w60Var.add(strOptString2);
                        }
                    }
                    rq0Var = sn0.d(w60Var);
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (rq0Var instanceof rq0) {
                    rq0Var = au.d;
                }
                List list = (List) rq0Var;
                String strOptString3 = jSONObjectY3.optString("title");
                strOptString3.getClass();
                String strOptString4 = jSONObjectY3.optString("etag");
                strOptString4.getClass();
                String strOptString5 = jSONObjectY3.optString("last_modified");
                strOptString5.getClass();
                int iOptInt = jSONObjectY3.optInt("update_interval_hours", 0);
                long jOptLong = jSONObjectY3.optLong("last_checked_at", 0L);
                long jOptLong2 = jSONObjectY3.optLong("last_changed_at", 0L);
                String strOptString6 = jSONObjectY3.optString("last_status");
                strOptString6.getClass();
                return new u61(string, strOptString3, strOptString4, strOptString5, iOptInt, jOptLong, jOptLong2, strOptString6, list);
            }
        }
        return null;
    }

    public final JSONObject z3() throws JSONException, IOException {
        AtomicFile atomicFile = this.t;
        JSONObject jSONObjectY3 = y3(atomicFile);
        if (jSONObjectY3 != null) {
            return jSONObjectY3;
        }
        if (atomicFile.getBaseFile().exists()) {
            JSONObject jSONObjectPut = new JSONObject().put("region", "auto");
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("region", np0.c(this.b.getString("exit_region_preference", "auto")));
        String string = jSONObjectPut2.toString();
        string.getClass();
        K5(atomicFile, string);
        return jSONObjectPut2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x014d A[PHI: r6
      0x014d: PHI (r6v4 lf) = (r6v2 lf), (r6v7 lf), (r6v19 lf) binds: [B:25:0x0113, B:17:0x00b3, B:8:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z5(android.content.SharedPreferences.Editor r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, long r29, long r31, java.lang.String r33, long r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.z5(android.content.SharedPreferences$Editor, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, long):void");
    }
}
