package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import androidx.work.WorkerParameters;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocket;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class vs implements al, jc0, xn, w8 {
    public static volatile z31 q;
    public static final /* synthetic */ vs d = new vs();
    public static final vs e = new vs();
    public static final /* synthetic */ vs f = new vs();
    public static final vs g = new vs();
    public static final /* synthetic */ vs h = new vs();
    public static final vs i = new vs();
    public static final vs j = new vs();
    public static final fg0 k = new fg0(1);
    public static final fg0 l = new fg0(0);
    public static final vs m = new vs();
    public static final vs n = new vs();
    public static final vs o = new vs();
    public static final vs p = new vs();
    public static final vs r = new vs();
    public static final vs s = new vs();

    public static final fe e(vs vsVar, String str) {
        fe feVar = new fe(str);
        fe.d.put(str, feVar);
        return feVar;
    }

    public static final lq0 f(lq0 lq0Var) {
        if ((lq0Var != null ? lq0Var.j : null) == null) {
            return lq0Var;
        }
        kq0 kq0VarJ = lq0Var.j();
        kq0VarJ.g = null;
        return kq0VarJ.a();
    }

    public static String g(g61 g61Var, int i2) throws JSONException {
        Object obj;
        Object rq0Var;
        g61Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("log", new JSONObject().put("loglevel", "warning"));
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectPut = new JSONObject().put("tag", "socks-in").put("listen", "127.0.0.1").put("port", i2).put("protocol", "socks").put("settings", new JSONObject().put("auth", "noauth").put("udp", true)).put("sniffing", new JSONObject().put("enabled", true).put("destOverride", new JSONArray().put("http").put("tls").put("quic")).put("routeOnly", false));
        jSONObjectPut.getClass();
        jSONObject.put("inbounds", jSONArray.put(jSONObjectPut));
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        String str = g61Var.a;
        String str2 = g61Var.m;
        String str3 = g61Var.b;
        String str4 = g61Var.s;
        JSONObject jSONObjectPut2 = jSONObject2.put("id", str);
        String str5 = g61Var.t;
        if (pw0.s0(str5)) {
            str5 = "none";
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("encryption", str5).put("level", 0);
        if (!pw0.s0(str4)) {
            jSONObjectPut3.put("flow", str4);
        }
        JSONObject jSONObjectPut4 = new JSONObject().put("tag", "proxy").put("protocol", "vless").put("settings", new JSONObject().put("vnext", new JSONArray().put(new JSONObject().put("address", str3).put("port", g61Var.c).put("users", new JSONArray().put(jSONObjectPut3)))));
        JSONObject jSONObject3 = new JSONObject();
        String str6 = g61Var.q;
        String str7 = g61Var.h;
        String str8 = g61Var.f;
        String str9 = g61Var.e;
        String str10 = g61Var.n;
        Map map = g61Var.u;
        String str11 = g61Var.r;
        String str12 = g61Var.o;
        String str13 = str3;
        String str14 = str2.equals("tcp") ? "raw" : str2;
        jSONObject3.put("network", str14);
        if (str9.equals("reality")) {
            jSONObject3.put("security", "reality");
            JSONObject jSONObject4 = new JSONObject();
            String str15 = g61Var.l;
            obj = "raw";
            String str16 = g61Var.k;
            JSONObject jSONObjectPut5 = jSONObject4.put("serverName", str8).put("publicKey", g61Var.j);
            if (str9.equalsIgnoreCase("reality")) {
                Set set = g61.w;
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = str7.toLowerCase(locale);
                lowerCase.getClass();
                if (set.contains(lowerCase) || pw0.s0(str7)) {
                    str7 = "chrome";
                }
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("fingerprint", str7);
            if (!pw0.s0(str16)) {
                jSONObjectPut6.put("shortId", str16);
            }
            if (!pw0.s0(str15)) {
                jSONObjectPut6.put("spiderX", str15);
            }
            String str17 = (String) map.get("mldsa65verify");
            if (str17 != null) {
                jSONObjectPut6.put("mldsa65Verify", str17);
            }
            jSONObjectPut6.getClass();
            jSONObject3.put("realitySettings", jSONObjectPut6);
        } else {
            obj = "raw";
            if (str9.equals("tls")) {
                jSONObject3.put("security", "tls");
                JSONObject jSONObject5 = new JSONObject();
                List list = g61Var.g;
                if (pw0.s0(str8)) {
                    if (!pw0.s0(str12)) {
                        str13 = str12;
                    }
                    str8 = str13;
                }
                JSONObject jSONObjectPut7 = jSONObject5.put("serverName", str8).put("allowInsecure", g61Var.i);
                if (!pw0.s0(str7)) {
                    jSONObjectPut7.put("fingerprint", str7);
                }
                if (!list.isEmpty()) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray3.put((String) it.next());
                    }
                    jSONObjectPut7.put("alpn", jSONArray3);
                }
                jSONObjectPut7.getClass();
                jSONObject3.put("tlsSettings", jSONObjectPut7);
            } else {
                jSONObject3.put("security", "none");
            }
        }
        switch (str14.hashCode()) {
            case -1041340268:
                if (str14.equals("httpupgrade")) {
                    JSONObject jSONObjectPut8 = new JSONObject().put("path", pw0.s0(str10) ? "/" : str10);
                    if (!pw0.s0(str12)) {
                        jSONObjectPut8.put("host", str12);
                    }
                    jSONObject3.put("httpupgradeSettings", jSONObjectPut8);
                    break;
                }
                break;
            case 3804:
                if (str14.equals("ws")) {
                    JSONObject jSONObjectPut9 = new JSONObject().put("path", pw0.s0(str10) ? "/" : str10);
                    if (!pw0.s0(str12)) {
                        jSONObjectPut9.put("host", str12);
                    }
                    jSONObject3.put("wsSettings", jSONObjectPut9);
                    break;
                }
                break;
            case 106008:
                if (str14.equals("kcp")) {
                    JSONObject jSONObject6 = new JSONObject();
                    if (!pw0.s0(str11)) {
                        jSONObject6.put("header", new JSONObject().put("type", str11));
                    }
                    String str18 = (String) map.get("seed");
                    if (str18 != null) {
                        jSONObject6.put("seed", str18);
                    }
                    jSONObject3.put("kcpSettings", jSONObject6);
                    break;
                }
                break;
            case 112680:
                if (str14.equals(obj) && !pw0.s0(str11) && !str11.equals("none")) {
                    jSONObject3.put("rawSettings", new JSONObject().put("header", new JSONObject().put("type", str11)));
                    break;
                }
                break;
            case 3181598:
                if (str14.equals("grpc")) {
                    JSONObject jSONObjectPut10 = new JSONObject().put("serviceName", g61Var.p);
                    if (xw0.d0(str6, "multi")) {
                        jSONObjectPut10.put("multiMode", true);
                    }
                    if (!pw0.s0(str12)) {
                        jSONObjectPut10.put("authority", str12);
                    }
                    jSONObject3.put("grpcSettings", jSONObjectPut10);
                    break;
                }
                break;
            case 114035968:
                if (str14.equals("xhttp")) {
                    JSONObject jSONObjectPut11 = new JSONObject().put("path", pw0.s0(str10) ? "/" : str10);
                    if (pw0.s0(str6)) {
                        str6 = "auto";
                    }
                    JSONObject jSONObjectPut12 = jSONObjectPut11.put("mode", str6);
                    if (!pw0.s0(str12)) {
                        jSONObjectPut12.put("host", str12);
                    }
                    String str19 = (String) map.get("extra");
                    if (str19 != null && !pw0.s0(str19) && !str19.equals("null")) {
                        try {
                            rq0Var = new JSONObject(str19);
                        } catch (Throwable th) {
                            rq0Var = new rq0(th);
                        }
                        if (rq0Var instanceof rq0) {
                            rq0Var = null;
                        }
                        JSONObject jSONObject7 = (JSONObject) rq0Var;
                        if (jSONObject7 != null) {
                            Iterator<String> itKeys = jSONObject7.keys();
                            itKeys.getClass();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                jSONObjectPut12.put(next, jSONObject7.get(next));
                            }
                        }
                    }
                    jSONObjectPut12.getClass();
                    jSONObject3.put("xhttpSettings", jSONObjectPut12);
                    break;
                }
                break;
        }
        JSONObject jSONObjectPut13 = jSONObjectPut4.put("streamSettings", jSONObject3);
        jSONObjectPut13.getClass();
        jSONObject.put("outbounds", jSONArray2.put(jSONObjectPut13));
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public static vs h(Context context, int i2) throws Resources.NotFoundException {
        ym.e(i2 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, kn0.m);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        c.t(context, typedArrayObtainStyledAttributes, 4);
        c.t(context, typedArrayObtainStyledAttributes, 9);
        c.t(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        hu0.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new k(0.0f)).a();
        typedArrayObtainStyledAttributes.recycle();
        vs vsVar = new vs();
        ym.f(rect.left);
        ym.f(rect.top);
        ym.f(rect.right);
        ym.f(rect.bottom);
        return vsVar;
    }

    public static rb j(String str) {
        if (str.length() % 2 != 0) {
            s7.c("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (c.f(str.charAt(i3 + 1)) + (c.f(str.charAt(i3)) << 4));
        }
        return new rb(bArr);
    }

    public static final boolean k(Set set, String... strArr) {
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                for (String str2 : strArr) {
                    if (pw0.l0(str, str2, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static rb l(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(rd.a);
        bytes.getClass();
        rb rbVar = new rb(bytes);
        rbVar.f = str;
        return rbVar;
    }

    public static boolean o(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean r(Context context, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                context.startActivity(new Intent(((y31) it.next()).b).addFlags(268435456));
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.z31 s(android.content.Context r21) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs.s(android.content.Context):z31");
    }

    public static y31 t(String str, String str2, String str3) {
        Intent component = new Intent().setComponent(new ComponentName(str2, str3));
        component.getClass();
        return new y31(str, component);
    }

    public static final boolean u(PackageManager packageManager, y31 y31Var) {
        Object rq0Var;
        boolean z;
        ResolveInfo resolveInfoResolveActivity;
        try {
            z = false;
            resolveInfoResolveActivity = packageManager.resolveActivity(y31Var.b, y31Var.b.getComponent() != null ? 0 : 65536);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (resolveInfoResolveActivity == null) {
            return false;
        }
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        if (activityInfo != null && activityInfo.exported) {
            z = true;
        }
        rq0Var = Boolean.valueOf(z);
        Object obj = Boolean.FALSE;
        if (rq0Var instanceof rq0) {
            rq0Var = obj;
        }
        return ((Boolean) rq0Var).booleanValue();
    }

    public static String v(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            String str2 = objInvoke instanceof String ? (String) objInvoke : null;
            if (str2 == null) {
                str2 = "";
            }
            return pw0.L0(str2).toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // defpackage.xn
    public boolean b(SSLSocket sSLSocket) {
        return xw0.j0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.xn
    public jv0 c(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new l3(superclass);
    }

    @Override // defpackage.w8
    public l5 d(xq0 xq0Var, lq0 lq0Var) {
        lq0Var.getClass();
        return null;
    }

    public r70 i(Context context, String str, WorkerParameters workerParameters) {
        context.getClass();
        str.getClass();
        workerParameters.getClass();
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(r70.class);
            clsAsSubclass.getClass();
            try {
                Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                objNewInstance.getClass();
                r70 r70Var = (r70) objNewInstance;
                if (!r70Var.d) {
                    return r70Var;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th) {
                sb.g().f(ta1.a, "Could not instantiate ".concat(str), th);
                throw th;
            }
        } catch (Throwable th2) {
            sb.g().f(ta1.a, "Invalid class: ".concat(str), th2);
            throw th2;
        }
    }

    public synchronized fe m(String str) {
        fe feVar;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = fe.d;
            feVar = (fe) linkedHashMap.get(str);
            if (feVar == null) {
                feVar = (fe) linkedHashMap.get(xw0.j0(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : xw0.j0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (feVar == null) {
                    feVar = new fe(str);
                }
                linkedHashMap.put(str, feVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return feVar;
    }

    public Signature[] n(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // defpackage.jc0
    public boolean p(tb0 tb0Var) {
        return false;
    }

    public z31 q(Context context) {
        Object rq0Var;
        z31 z31Var = q;
        if (z31Var != null) {
            return z31Var;
        }
        synchronized (this) {
            z31 z31Var2 = q;
            if (z31Var2 != null) {
                return z31Var2;
            }
            try {
                rq0Var = s(context);
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            Object z31Var3 = new z31();
            if (rq0Var instanceof rq0) {
                rq0Var = z31Var3;
            }
            z31 z31Var4 = (z31) rq0Var;
            q = z31Var4;
            return z31Var4;
        }
    }

    @Override // defpackage.jc0
    public void a(tb0 tb0Var, boolean z) {
    }
}
