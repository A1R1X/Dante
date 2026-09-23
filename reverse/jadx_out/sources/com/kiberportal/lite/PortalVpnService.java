package com.kiberportal.lite;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.VpnService;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.AtomicFile;
import android.util.Log;
import android.widget.RemoteViews;
import com.example.operaproxy.ProxyVpnService;
import com.kiberportal.lite.PortalVpnService;
import defpackage.a40;
import defpackage.ai0;
import defpackage.ak0;
import defpackage.au;
import defpackage.b80;
import defpackage.bg0;
import defpackage.bk0;
import defpackage.bm0;
import defpackage.c;
import defpackage.c31;
import defpackage.c4;
import defpackage.c40;
import defpackage.cf0;
import defpackage.ck0;
import defpackage.cz;
import defpackage.da0;
import defpackage.dg0;
import defpackage.di0;
import defpackage.dk0;
import defpackage.dl0;
import defpackage.dn0;
import defpackage.du;
import defpackage.ef;
import defpackage.ei0;
import defpackage.ek0;
import defpackage.f50;
import defpackage.fi0;
import defpackage.fk0;
import defpackage.fq;
import defpackage.fv0;
import defpackage.g61;
import defpackage.g71;
import defpackage.g81;
import defpackage.ga1;
import defpackage.gg0;
import defpackage.gj0;
import defpackage.gk0;
import defpackage.gv0;
import defpackage.hk0;
import defpackage.hm0;
import defpackage.hs0;
import defpackage.hz;
import defpackage.i80;
import defpackage.i81;
import defpackage.ig;
import defpackage.ik0;
import defpackage.ip0;
import defpackage.iv0;
import defpackage.iz;
import defpackage.j30;
import defpackage.j81;
import defpackage.jc1;
import defpackage.jg;
import defpackage.ji0;
import defpackage.jj0;
import defpackage.jk0;
import defpackage.jp;
import defpackage.k80;
import defpackage.kg;
import defpackage.kk0;
import defpackage.lj0;
import defpackage.lk0;
import defpackage.m81;
import defpackage.mh0;
import defpackage.mm0;
import defpackage.n;
import defpackage.na0;
import defpackage.nf0;
import defpackage.nj0;
import defpackage.nk0;
import defpackage.np0;
import defpackage.ns0;
import defpackage.o8;
import defpackage.oc0;
import defpackage.of;
import defpackage.og;
import defpackage.oi;
import defpackage.oj0;
import defpackage.ok0;
import defpackage.on0;
import defpackage.oq;
import defpackage.p8;
import defpackage.pf;
import defpackage.pg;
import defpackage.pj0;
import defpackage.pk0;
import defpackage.pq;
import defpackage.pq0;
import defpackage.pw0;
import defpackage.q7;
import defpackage.qf;
import defpackage.qh0;
import defpackage.qj0;
import defpackage.qo;
import defpackage.qq0;
import defpackage.qs0;
import defpackage.r21;
import defpackage.ra0;
import defpackage.rd;
import defpackage.rq0;
import defpackage.rv;
import defpackage.ry;
import defpackage.s50;
import defpackage.s60;
import defpackage.s7;
import defpackage.se;
import defpackage.sf0;
import defpackage.sj0;
import defpackage.sm0;
import defpackage.sn0;
import defpackage.sq0;
import defpackage.t01;
import defpackage.t4;
import defpackage.te;
import defpackage.tf;
import defpackage.th0;
import defpackage.tj0;
import defpackage.tk0;
import defpackage.u01;
import defpackage.u11;
import defpackage.u60;
import defpackage.u70;
import defpackage.ug0;
import defpackage.uh0;
import defpackage.uj0;
import defpackage.uk0;
import defpackage.uv;
import defpackage.v11;
import defpackage.v30;
import defpackage.vj0;
import defpackage.vk0;
import defpackage.vm0;
import defpackage.vv;
import defpackage.w30;
import defpackage.w60;
import defpackage.wa;
import defpackage.wh0;
import defpackage.wi0;
import defpackage.wj0;
import defpackage.wk0;
import defpackage.wu;
import defpackage.ww0;
import defpackage.wz;
import defpackage.x20;
import defpackage.xh0;
import defpackage.xj0;
import defpackage.xk0;
import defpackage.xu;
import defpackage.xw0;
import defpackage.y;
import defpackage.y3;
import defpackage.yi0;
import defpackage.ym;
import defpackage.yp0;
import defpackage.yu;
import defpackage.z11;
import defpackage.z30;
import defpackage.z80;
import defpackage.zd0;
import defpackage.zf;
import defpackage.zi0;
import defpackage.zj0;
import defpackage.zu;
import go.kiberportal.gojni.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kiberportal.Kiberportal;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class PortalVpnService extends ProxyVpnService {
    public static boolean Y1;
    public static volatile m81 Z1;
    public static volatile long e2;
    public volatile long A;
    public volatile long A0;
    public volatile boolean A1;
    public volatile boolean B;
    public volatile long B0;
    public volatile long B1;
    public volatile long C;
    public volatile String C0;
    public volatile long C1;
    public volatile boolean D;
    public volatile String D0;
    public volatile boolean E;
    public volatile long E0;
    public volatile int F;
    public volatile long F0;
    public volatile int G;
    public volatile String G0;
    public volatile long H0;
    public volatile int I0;
    public volatile long I1;
    public volatile boolean J;
    public volatile long J0;
    public volatile List K;
    public volatile long K0;
    public volatile boolean K1;
    public volatile long L;
    public volatile long L0;
    public final s50 L1;
    public volatile int M;
    public final pk0 M1;
    public volatile String N;
    public volatile boolean N0;
    public final pk0 N1;
    public volatile String O0;
    public volatile Long O1;
    public volatile int P;
    public volatile long P0;
    public final pk0 P1;
    public volatile int Q;
    public volatile long Q0;
    public volatile boolean R;
    public volatile long R0;
    public volatile String S;
    public volatile String S0;
    public volatile String T;
    public volatile PowerManager.WakeLock T0;
    public volatile boolean U;
    public volatile long U0;
    public volatile List U1;
    public volatile long V;
    public PowerManager.WakeLock V0;
    public volatile long V1;
    public volatile boolean W;
    public volatile long W0;
    public volatile sj0 W1;
    public volatile boolean X;
    public volatile int X0;
    public volatile String Z;
    public volatile long Z0;
    public volatile nj0 a0;
    public j30 a1;
    public volatile boolean b0;
    public volatile long c0;
    public String c1;
    public ParcelFileDescriptor d;
    public volatile ek0 d0;
    public final ai0 d1;
    public volatile boolean e1;
    public volatile bk0 f1;
    public volatile bk0 g1;
    public volatile boolean h;
    public volatile long h1;
    public volatile boolean i;
    public boolean j;
    public volatile boolean j0;
    public boolean k;
    public volatile String l0;
    public final ai0 l1;
    public volatile long m0;
    public volatile ug0 n;
    public volatile boolean n0;
    public final uk0 n1;
    public volatile long o;
    public volatile String p;
    public volatile int p0;
    public long q0;
    public long r0;
    public int s0;
    public long s1;
    public final uk0 t1;
    public volatile long u;
    public int u0;
    public volatile boolean v;
    public long v0;
    public volatile Thread w;
    public long w0;
    public volatile Integer x;
    public volatile Thread y;
    public volatile int y0;
    public volatile boolean y1;
    public volatile boolean z;
    public volatile int z0;
    public volatile boolean z1;
    public static final Set a2 = qs0.V("opera-only", "smart-connect", "warp-connect", "vless-reapply");
    public static final c31 b2 = new c31("^\\d{1,5}(-\\d{1,5})?$", 2, (byte) 0);
    public static final Set c2 = qs0.V("last-success-exact", "last-success", "verified-config", "bundled-seed", "warp-generated");
    public static final List d2 = jg.c0("www.google.com", "static.twitchcdn.net", "4pda.to", "vk.com", "cdn.jsdelivr.net", "www.microsoft.com");
    public static volatile String f2 = "STOPPED";
    public static volatile String g2 = "WARP";
    public final String e = "portal_vpn_channel";
    public final int f = 1;
    public final long g = 2000;
    public final LinkedHashMap l = new LinkedHashMap();
    public final LinkedHashMap m = new LinkedHashMap();
    public final AtomicBoolean q = new AtomicBoolean(false);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final AtomicBoolean s = new AtomicBoolean(false);
    public final AtomicBoolean t = new AtomicBoolean(false);
    public volatile String H = "";
    public volatile String I = "";
    public int O = -1;
    public volatile int Y = -1;
    public volatile int e0 = 1280;
    public volatile boolean f0 = true;
    public volatile boolean g0 = true;
    public volatile boolean h0 = true;
    public volatile boolean i0 = true;
    public final Object k0 = new Object();
    public final AtomicInteger o0 = new AtomicInteger(0);
    public String t0 = "";
    public final ArrayDeque x0 = new ArrayDeque();
    public volatile List M0 = au.d;
    public volatile int Y0 = -1;
    public final Handler b1 = new Handler(Looper.getMainLooper());
    public final ConcurrentHashMap i1 = new ConcurrentHashMap();
    public final Handler j1 = new Handler(Looper.getMainLooper());
    public final Handler k1 = new Handler(Looper.getMainLooper());
    public final Handler m1 = new Handler(Looper.getMainLooper());
    public final Handler o1 = new Handler(Looper.getMainLooper());
    public String p1 = "";
    public long q1 = -1;
    public long r1 = -1;
    public final AtomicBoolean u1 = new AtomicBoolean(false);
    public final u11 v1 = new u11();
    public final b80 w1 = new b80();
    public String x1 = "";
    public final ConcurrentHashMap D1 = new ConcurrentHashMap();
    public final AtomicBoolean E1 = new AtomicBoolean(false);
    public final AtomicBoolean F1 = new AtomicBoolean(false);
    public final AtomicBoolean G1 = new AtomicBoolean(false);
    public final AtomicBoolean H1 = new AtomicBoolean(false);
    public volatile int J1 = -1;
    public final long Q1 = 604800000;
    public final int R1 = 4;
    public final Set S1 = Collections.synchronizedSet(new LinkedHashSet());
    public final AtomicInteger T1 = new AtomicInteger(0);
    public final AtomicBoolean X1 = new AtomicBoolean(false);

    public PortalVpnService() {
        int i = 1;
        int i2 = 0;
        this.d1 = new ai0(this, i);
        int i3 = 2;
        this.l1 = new ai0(this, i3);
        this.n1 = new uk0(this, i);
        this.t1 = new uk0(this, i2);
        this.L1 = z11.y(new wh0(this, i3));
        this.M1 = new pk0(this, i);
        this.N1 = new pk0(this, i3);
        this.P1 = new pk0(this, i2);
    }

    public static List A1(boolean z, String str) {
        List listB0 = pw0.B0(gg0.e(str, "[", "]"), new char[]{'.'}, 6);
        if (listB0.size() == 4) {
            ArrayList arrayList = new ArrayList(kg.h0(listB0, 10));
            Iterator it = listB0.iterator();
            while (true) {
                if (it.hasNext()) {
                    Integer numZ = ww0.Z((String) it.next());
                    if (numZ == null) {
                        break;
                    }
                    arrayList.add(numZ);
                } else {
                    List listH0 = ig.H0(arrayList, 3);
                    int i = 1;
                    if (qs0.V(jg.c0(162, 159, 192), jg.c0(162, 159, 193), jg.c0(162, 159, 195), jg.c0(162, 159, 197), jg.c0(162, 159, 198), jg.c0(188, 114, 96), jg.c0(188, 114, 97), jg.c0(188, 114, 98), jg.c0(188, 114, 99)).contains(listH0)) {
                        int iIntValue = ((Number) arrayList.get(3)).intValue();
                        List listC0 = z ? jg.c0(-3, -2, -1, 1, 2, 3, 4, 5) : jg.c0(-2, -1, 1, 2);
                        ArrayList arrayList2 = new ArrayList(kg.h0(listC0, 10));
                        Iterator it2 = listC0.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Integer.valueOf(((Number) it2.next()).intValue() + iIntValue));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            int iIntValue2 = ((Number) obj).intValue();
                            if (i <= iIntValue2 && iIntValue2 < 255 && iIntValue2 != iIntValue) {
                                arrayList3.add(obj);
                            }
                            i = 1;
                        }
                        ArrayList arrayList4 = new ArrayList(kg.h0(arrayList3, 10));
                        int size2 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList3.get(i3);
                            i3++;
                            int iIntValue3 = ((Number) obj2).intValue();
                            StringBuilder sb = new StringBuilder();
                            sb.append(((Number) listH0.get(0)).intValue());
                            sb.append('.');
                            sb.append(((Number) listH0.get(1)).intValue());
                            sb.append('.');
                            sb.append(((Number) listH0.get(2)).intValue());
                            sb.append('.');
                            sb.append(iIntValue3);
                            arrayList4.add(sb.toString());
                        }
                        return ig.M0(ig.O0(arrayList4));
                    }
                }
            }
        }
        return au.d;
    }

    public static boolean A2(int i) {
        return qs0.V(500, 1701, 4500, 443, 988, 2408).contains(Integer.valueOf(i));
    }

    public static xj0 A3(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ports");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    int iOptInt = jSONArrayOptJSONArray.optInt(i, -1);
                    if (1 <= iOptInt && iOptInt < 65536) {
                        linkedHashSet.add(Integer.valueOf(iOptInt));
                    }
                }
            }
            Iterator it = jg.c0(500, 1701, 8443, 443, 4500, 4443, 8095).iterator();
            while (it.hasNext()) {
                linkedHashSet.add(Integer.valueOf(((Number) it.next()).intValue()));
            }
            String strOptString = jSONObject.optString("private_key");
            strOptString.getClass();
            String strK3 = k3(jSONObject.optString("endpoint_v4", ""));
            String strK32 = k3(jSONObject.optString("endpoint_v6", ""));
            List listY3 = y3("endpoint_v4_candidates", jSONObject);
            List listY32 = y3("endpoint_v6_candidates", jSONObject);
            String strOptString2 = jSONObject.optString("endpoint_pub_key");
            strOptString2.getClass();
            String strOptString3 = jSONObject.optString("ipv4");
            strOptString3.getClass();
            String strOptString4 = jSONObject.optString("ipv6");
            strOptString4.getClass();
            xj0 xj0Var = new xj0(strOptString, strK3, strK32, listY3, listY32, strOptString2, strOptString3, strOptString4, ig.M0(linkedHashSet));
            if (pw0.s0(strOptString) || pw0.s0(strOptString2)) {
                return null;
            }
            if ((strK3 == null || !(!pw0.s0(strK3))) && (strK32 == null || !(!pw0.s0(strK32)))) {
                return null;
            }
            if (pw0.s0(strOptString3)) {
                if (pw0.s0(strOptString4)) {
                    return null;
                }
            }
            return xj0Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String A4(tf tfVar, ConnectivityManager connectivityManager, Network network) {
        if (!tfVar.k5()) {
            return "off";
        }
        String strS = S(connectivityManager, network);
        if (strS == null) {
            strS = "";
        }
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strS, locale);
        return (!pw0.l0(strJ, "cell", false) || pw0.l0(strJ, "wifi", false)) ? "wifi" : "mobile";
    }

    public static String A5(String str, int i) {
        StringBuilder sb = new StringBuilder();
        String strE = gg0.e(str, "[", "]");
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strE.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append(':');
        sb.append(i);
        return sb.toString();
    }

    public static String B1(String str) {
        String strD;
        String string;
        Iterator it = pw0.u0(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                strD = null;
                break;
            }
            String str2 = (String) it.next();
            strD = gg0.d(str2, str2);
            if (xw0.j0(strD, "PrivateKey", true)) {
                break;
            }
        }
        if (strD == null || (string = pw0.L0(pw0.D0(strD, '=', "")).toString()) == null || pw0.s0(string)) {
            return null;
        }
        return string;
    }

    public static ak0 B3(String str, int i) {
        Object rq0Var;
        int i2;
        String strC = gg0.c(str, '/');
        Integer numA0 = ww0.a0(pw0.D0(str, '/', str), 10);
        ak0 ak0Var = null;
        if (numA0 != null) {
            int iIntValue = numA0.intValue();
            try {
                rq0Var = InetAddress.getByName(strC);
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (rq0Var instanceof rq0) {
                rq0Var = null;
            }
            InetAddress inetAddress = (InetAddress) rq0Var;
            if (inetAddress != null) {
                if (!(inetAddress instanceof Inet4Address)) {
                    i2 = inetAddress instanceof Inet6Address ? 128 : 32;
                }
                if (i2 == i && iIntValue >= 0 && iIntValue <= i) {
                    BigInteger bigInteger = new BigInteger(1, inetAddress.getAddress());
                    if (iIntValue <= 0) {
                        bigInteger = BigInteger.ZERO;
                        bigInteger.getClass();
                    } else if (iIntValue < i) {
                        int i3 = i - iIntValue;
                        bigInteger = bigInteger.shiftRight(i3).shiftLeft(i3);
                        bigInteger.getClass();
                    }
                    ak0Var = new ak0(bigInteger, iIntValue, i);
                }
            }
        }
        return ak0Var;
    }

    public static void B5(String str, ry ryVar) {
        Thread thread = new Thread(new t4(ryVar, 9, str), str);
        thread.setDaemon(true);
        thread.start();
    }

    public static final qj0 C0(List list, ArrayList arrayList, PortalVpnService portalVpnService, boolean z, List list2, String str) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            qj0 qj0Var = (qj0) obj;
            if (!arrayList.contains(qj0Var) && xw0.d0(qj0Var.c.a, str) && A2(qj0Var.b)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                qj0 qj0Var2 = (qj0) obj2;
                if (!arrayList.contains(qj0Var2) && xw0.d0(qj0Var2.c.a, str)) {
                    arrayList2.add(obj2);
                }
            }
        }
        return (qj0) ig.B0(arrayList2, z11.g(new di0(z, list2, 1), new xh0(29), new fi0(portalVpnService, 0)));
    }

    public static List C1(String str) {
        Pattern patternCompile = Pattern.compile("(?i)^(Jc|Jmin|Jmax|S[1-4]|H[1-4]|I[1-5]|HeaderProtectionKey|ContentPaddingAddition|RekeyAfterTime|RekeyTimeout|RejectAfterTime|KeepaliveTimeout|MaxHandshakeAttempts|RandomTrailers|DisableCookies)\\s*=");
        patternCompile.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = pw0.u0(str).iterator();
        while (true) {
            s60 s60Var = (s60) it;
            if (!s60Var.hasNext()) {
                Collection collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                return ig.M0(collectionValues);
            }
            String string = pw0.L0((String) s60Var.next()).toString();
            if (!pw0.s0(string) && patternCompile.matcher(string).find()) {
                String strC = gg0.c(string, '=');
                Locale locale = Locale.US;
                locale.getClass();
                String upperCase = strC.toUpperCase(locale);
                upperCase.getClass();
                linkedHashMap.put(upperCase, string);
            }
        }
    }

    public static boolean C2(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1483575746:
                return lowerCase.equals("awg-fallback");
            case 96794:
                return lowerCase.equals("api");
            case 3524221:
                return lowerCase.equals("scan");
            case 516898440:
                return lowerCase.equals("fallback-scan");
            case 853611966:
                return lowerCase.equals("last-success-exact");
            case 856129335:
                return lowerCase.equals("masque-scan-tcp443");
            case 1009549899:
                return lowerCase.equals("api-resolved");
            case 1184438376:
                return lowerCase.equals("masque-scan");
            case 1759756236:
                return lowerCase.equals("last-success");
            case 2042961383:
                return lowerCase.equals("verified-config");
            default:
                return false;
        }
    }

    public static final ck0 D(boolean z, m81 m81Var, ck0 ck0Var) {
        int i = m81Var.e;
        if (!z) {
            return ck0.a(ck0Var, null, null, null, sn0.z(Integer.valueOf(i)), true, null, null, false, false, false, false, 16335);
        }
        String str = m81Var.c;
        String str2 = m81Var.b;
        if (pw0.s0(str2)) {
            str2 = ck0Var.b;
        }
        return ck0.a(ck0Var, str, str2, "off", sn0.z(Integer.valueOf(i)), true, "plain-wireguard", "off", true, true, true, true, 64);
    }

    public static final void D0(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, qj0 qj0Var) {
        ck0 ck0Var = qj0Var.c;
        int i = qj0Var.b;
        String strI3 = i3(ck0Var);
        String lowerCase = pw0.L0(qj0Var.a).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Integer num = (Integer) linkedHashMap.get(strI3);
        linkedHashMap.put(strI3, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        Integer num2 = (Integer) linkedHashMap2.get(lowerCase);
        linkedHashMap2.put(lowerCase, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
        Integer numValueOf = Integer.valueOf(i);
        Integer num3 = (Integer) linkedHashMap3.get(Integer.valueOf(i));
        linkedHashMap3.put(numValueOf, Integer.valueOf((num3 != null ? num3.intValue() : 0) + 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer D1(android.net.NetworkCapabilities r8) {
        /*
            r0 = 0
            r1 = 0
            java.lang.Class r2 = r8.getClass()     // Catch: java.lang.Throwable -> L44
            java.lang.reflect.Method[] r2 = r2.getMethods()     // Catch: java.lang.Throwable -> L44
            r2.getClass()     // Catch: java.lang.Throwable -> L44
            int r3 = r2.length     // Catch: java.lang.Throwable -> L44
            r4 = r0
        Lf:
            if (r4 >= r3) goto L2a
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Throwable -> L44
            java.lang.String r7 = "getOwnerUid"
            boolean r6 = defpackage.a40.a(r6, r7)     // Catch: java.lang.Throwable -> L44
            if (r6 == 0) goto L27
            java.lang.Class[] r6 = r5.getParameterTypes()     // Catch: java.lang.Throwable -> L44
            int r6 = r6.length     // Catch: java.lang.Throwable -> L44
            if (r6 != 0) goto L27
            goto L2b
        L27:
            int r4 = r4 + 1
            goto Lf
        L2a:
            r5 = r1
        L2b:
            if (r5 == 0) goto L32
            java.lang.Object r2 = r5.invoke(r8, r1)     // Catch: java.lang.Throwable -> L44
            goto L33
        L32:
            r2 = r1
        L33:
            boolean r3 = r2 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L44
            if (r3 == 0) goto L3a
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L44
            goto L3b
        L3a:
            r2 = r1
        L3b:
            if (r2 == 0) goto L44
            int r3 = r2.intValue()     // Catch: java.lang.Throwable -> L44
            if (r3 < 0) goto L44
            goto L45
        L44:
            r2 = r1
        L45:
            if (r2 == 0) goto L48
            return r2
        L48:
            java.lang.String r2 = "(?:OwnerUid|EstablishingAppUid):\\s*(\\d+)"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r2.getClass()
            java.lang.String r8 = r8.toString()
            r8.getClass()
            java.util.regex.Matcher r2 = r2.matcher(r8)
            r2.getClass()
            ra0 r8 = defpackage.z30.a(r2, r0, r8)
            if (r8 == 0) goto L81
            java.util.List r8 = r8.a()
            r0 = 1
            java.lang.Object r8 = defpackage.ig.u0(r8, r0)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L81
            r0 = 10
            java.lang.Integer r8 = defpackage.ww0.a0(r8, r0)
            if (r8 == 0) goto L81
            int r0 = r8.intValue()
            if (r0 < 0) goto L81
            r1 = r8
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.D1(android.net.NetworkCapabilities):java.lang.Integer");
    }

    public static BigInteger D4(ak0 ak0Var) {
        int i = ak0Var.c - ak0Var.b;
        BigInteger bigInteger = ak0Var.a;
        if (i <= 0) {
            return bigInteger;
        }
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger2.shiftLeft(i).subtract(bigInteger2);
        bigIntegerSubtract.getClass();
        BigInteger bigIntegerAdd = bigInteger.add(bigIntegerSubtract);
        bigIntegerAdd.getClass();
        return bigIntegerAdd;
    }

    public static ArrayList E(List list, List list2, List list3) {
        Integer num;
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num2 = ((tj0) it.next()).b;
            if (num2 != null) {
                arrayList2.add(num2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            int iIntValue = ((Number) obj).intValue();
            if (1 <= iIntValue && iIntValue < 65536) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            linkedHashSet.add(Integer.valueOf(((Number) obj2).intValue()));
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((ck0) it2.next()).e.iterator();
            while (it3.hasNext()) {
                int iIntValue2 = ((Number) it3.next()).intValue();
                if (list2.contains(Integer.valueOf(iIntValue2))) {
                    linkedHashSet.add(Integer.valueOf(iIntValue2));
                }
            }
        }
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((Number) it4.next()).intValue()));
        }
        Iterator it5 = list3.iterator();
        while (it5.hasNext()) {
            ck0 ck0Var = (ck0) it5.next();
            Iterator it6 = linkedHashSet.iterator();
            it6.getClass();
            while (it6.hasNext()) {
                Object next = it6.next();
                next.getClass();
                int iIntValue3 = ((Number) next).intValue();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list) {
                    Integer num3 = ((tj0) obj3).b;
                    if (num3 != null && num3.intValue() == iIntValue3) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : list) {
                    Integer num4 = ((tj0) obj4).b;
                    if (num4 == null || num4.intValue() != iIntValue3) {
                        arrayList5.add(obj4);
                    }
                }
                ArrayList arrayListC0 = ig.C0(arrayList4, arrayList5);
                int size3 = arrayListC0.size();
                int i4 = 0;
                while (i4 < size3) {
                    int i5 = i4 + 1;
                    tj0 tj0Var = (tj0) arrayListC0.get(i4);
                    if (!ck0Var.f || ck0Var.e.contains(Integer.valueOf(iIntValue3)) || ((num = tj0Var.b) != null && num.intValue() == iIntValue3)) {
                        arrayList.add(new qj0(tj0Var.a, iIntValue3, ck0Var, tj0Var.c, (String) null, (String) null, 112));
                    }
                    i4 = i5;
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList.size();
        while (i < size4) {
            Object obj5 = arrayList.get(i);
            i++;
            qj0 qj0Var = (qj0) obj5;
            if (hashSet.add(qj0Var.c.b + ':' + qj0Var.c.a + ':' + qj0Var.a + ':' + qj0Var.b)) {
                arrayList6.add(obj5);
            }
        }
        return arrayList6;
    }

    public static String E1(NetworkCapabilities networkCapabilities) {
        Method method;
        Method method2;
        if (Build.VERSION.SDK_INT >= 29) {
            int i = 0;
            try {
                Method[] methods = networkCapabilities.getClass().getMethods();
                methods.getClass();
                int length = methods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        method2 = null;
                        break;
                    }
                    method2 = methods[i2];
                    if (a40.a(method2.getName(), "getTransportInfo") && method2.getParameterTypes().length == 0) {
                        break;
                    }
                    i2++;
                }
            } catch (Throwable unused) {
            }
            Object objInvoke = method2 == null ? null : method2.invoke(networkCapabilities, null);
            if (objInvoke != null) {
                try {
                    Method[] methods2 = objInvoke.getClass().getMethods();
                    methods2.getClass();
                    int length2 = methods2.length;
                    while (true) {
                        if (i >= length2) {
                            method = null;
                            break;
                        }
                        method = methods2[i];
                        if (a40.a(method.getName(), "getSessionId") && method.getParameterTypes().length == 0) {
                            break;
                        }
                        i++;
                    }
                    Object objInvoke2 = method != null ? method.invoke(objInvoke, null) : null;
                    String str = objInvoke2 instanceof String ? (String) objInvoke2 : null;
                    if (str != null) {
                        String str2 = pw0.s0(str) ? null : str;
                        if (str2 != null) {
                            return str2;
                        }
                    }
                    String string = objInvoke.toString();
                    if (string != null) {
                        return string;
                    }
                } catch (Throwable unused2) {
                    String string2 = objInvoke.toString();
                    return string2 == null ? "" : string2;
                }
            }
        }
        return "";
    }

    public static boolean E2(m81 m81Var) {
        boolean z = m81Var.o;
        String str = m81Var.g;
        if (z) {
            return e2(str) || g2(str);
        }
        return false;
    }

    public static final List E3(ArrayList arrayList, PortalVpnService portalVpnService, String str) {
        return hs0.H(hs0.G(new fq(new fq(new vv(new p8(1, arrayList), true, new te(str, 13)), new lk0(24, portalVpnService), 2), new fi0(18), 0), portalVpnService.R1));
    }

    public static String E4(ak0 ak0Var) throws UnknownHostException {
        int i = ak0Var.c / 8;
        byte[] byteArray = ak0Var.a.toByteArray();
        byte[] bArr = new byte[i];
        int iMax = Math.max(0, byteArray.length - i);
        int iMin = Math.min(byteArray.length, i);
        System.arraycopy(byteArray, iMax, bArr, i - iMin, iMin);
        InetAddress byAddress = InetAddress.getByAddress(bArr);
        if (byAddress instanceof Inet6Address) {
            String hostAddress = ((Inet6Address) byAddress).getHostAddress();
            String strH0 = hostAddress != null ? pw0.H0(hostAddress, '%') : null;
            if (strH0 != null) {
                return strH0;
            }
        } else {
            String hostAddress2 = byAddress.getHostAddress();
            if (hostAddress2 != null) {
                return hostAddress2;
            }
        }
        return "";
    }

    public static List F(List list) {
        Object next;
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (xw0.d0(((qj0) next).d, "last-success-exact")) {
                break;
            }
        }
        qj0 qj0Var = (qj0) next;
        if (qj0Var != null) {
            arrayList.add(qj0Var);
            String lowerCase = qj0Var.c.a.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashSet.add(lowerCase);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            qj0 qj0Var2 = (qj0) it2.next();
            String lowerCase2 = qj0Var2.c.a.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (!linkedHashSet.contains(lowerCase2) && xw0.d0(qj0Var2.d, "verified-config")) {
                arrayList.add(qj0Var2);
                linkedHashSet.add(lowerCase2);
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            qj0 qj0Var3 = (qj0) it3.next();
            String lowerCase3 = qj0Var3.c.a.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            if (!linkedHashSet.contains(lowerCase3) && (a40.a(qj0Var3.c.b, "masque") || A2(qj0Var3.b))) {
                arrayList.add(qj0Var3);
                linkedHashSet.add(lowerCase3);
            }
        }
        if (arrayList.size() < 18) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                qj0 qj0Var4 = (qj0) it4.next();
                if (!arrayList.contains(qj0Var4)) {
                    arrayList.add(qj0Var4);
                    if (arrayList.size() >= 18) {
                        break;
                    }
                }
            }
        }
        z80 z80Var = z80.a;
        z80.c("WARP diagnostics shortlist: " + arrayList.size() + ". " + ig.x0(arrayList, ",", new xh0(26), 30));
        return arrayList;
    }

    public static boolean F2(int i) {
        return qs0.V(854, 880, 1002).contains(Integer.valueOf(i));
    }

    public static void F5(final int i, final long j, final tf tfVar, final ji0 ji0Var, final qj0 qj0Var, final PortalVpnService portalVpnService, final String str, final AtomicBoolean atomicBoolean, final AtomicBoolean atomicBoolean2, final AtomicBoolean atomicBoolean3) {
        portalVpnService.getClass();
        Thread thread = new Thread(new Runnable() { // from class: pi0
            /* JADX WARN: Removed duplicated region for block: B:130:0x037f  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0384  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0396  */
            /* JADX WARN: Removed duplicated region for block: B:168:0x04c9  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 1604
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pi0.run():void");
            }
        }, "PortalWarpQualitySampler");
        thread.setDaemon(true);
        thread.start();
    }

    public static /* synthetic */ void G0(PortalVpnService portalVpnService, String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, Boolean bool, boolean z, boolean z2, boolean z3, int i2, int i3, int i4) throws Throwable {
        portalVpnService.F0(str, str2, str3, str4, str5, str6, i, str7, str8, bool, z, z2, (i4 & 4096) != 0 ? false : z3, (i4 & 8192) != 0 ? 0 : i2, i3);
    }

    public static boolean G2() {
        String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
        strArr.getClass();
        if (strArr.length == 0) {
            String[] strArr2 = Build.SUPPORTED_ABIS;
            strArr2.getClass();
            for (String str : strArr2) {
                str.getClass();
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (pw0.l0(lowerCase, "armeabi", false) || lowerCase.equals("arm") || xw0.j0(lowerCase, "x86", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.xj0 G3(com.kiberportal.lite.PortalVpnService r41, final defpackage.tf r42, boolean r43, final java.lang.Integer r44, boolean r45, boolean r46, boolean r47, int r48) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.G3(com.kiberportal.lite.PortalVpnService, tf, boolean, java.lang.Integer, boolean, boolean, boolean, int):xj0");
    }

    public static /* synthetic */ void G4(PortalVpnService portalVpnService, ParcelFileDescriptor parcelFileDescriptor, cz czVar, List list, tf tfVar, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, List list2, String str7, long j, boolean z, int i3, ry ryVar, hz hzVar, iz izVar, boolean z2, n nVar, boolean z3, long j2, w60 w60Var, int i4) throws JSONException, InterruptedException, IOException {
        portalVpnService.F4(parcelFileDescriptor, czVar, list, tfVar, str, str2, str3, str4, str5, str6, i, i2, list2, (i4 & 16384) != 0 ? null : str7, (32768 & i4) != 0, (65536 & i4) == 0, (131072 & i4) != 0 ? 3500L : j, (262144 & i4) != 0 ? false : z, i3, (1048576 & i4) != 0 ? null : ryVar, (2097152 & i4) != 0 ? null : hzVar, (4194304 & i4) != 0 ? null : izVar, (8388608 & i4) != 0 ? false : z2, (16777216 & i4) != 0 ? null : nVar, (33554432 & i4) != 0 ? false : z3, (67108864 & i4) != 0 ? 20000L : j2, (i4 & 134217728) != 0 ? null : w60Var);
    }

    public static final void H(LinkedHashMap linkedHashMap, String str, Integer num, String str2) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String strY0 = pw0.y0(pw0.x0(string, "["), "]");
        if (pw0.s0(strY0)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strY0);
        sb.append(':');
        sb.append(num != null ? num.intValue() : 0);
        String string2 = sb.toString();
        if (linkedHashMap.containsKey(string2)) {
            return;
        }
        linkedHashMap.put(string2, new tj0(num, strY0, str2));
    }

    public static final List H0(s50 s50Var) {
        return (List) s50Var.getValue();
    }

    public static ArrayList H1() throws InterruptedException {
        Object next;
        List listC0 = jg.c0("8.6.112.", "8.34.70.", "8.34.146.", "8.35.211.", "8.39.125.", "8.39.204.", "8.39.214.", "8.47.69.", "188.114.96.", "188.114.97.", "188.114.98.", "188.114.99.", "162.159.195.", "162.159.192.");
        List listC02 = jg.c0(500, 854, 859, 864, 878, 880, 890, 891, 894, 903, 908, 928, 934, 939, 942, 943, 945, 946, 955, 968, 987, 988, 1002, 1010, 1014, 1018, 1070, 1074, 1180, 1387, 1701, 1843, 2371, 2408, 2506, 3138, 3476, 3581, 3854, 4177, 4198, 4233, 4500, 5279, 5956, 7103, 7152, 7156, 7281, 7559, 8319, 8742, 8854, 8886);
        ArrayList arrayList = new ArrayList();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(20);
        ArrayList arrayList2 = new ArrayList();
        Log.i("PortalScanner", "Starting endpoint scan with telegra.ph subnets and ports...");
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < 60; i2++) {
            y yVar = on0.d;
            arrayList3.add(new ug0(((String) ig.E0(listC0)) + on0.d.d(0, 256), Integer.valueOf(((Number) ig.E0(listC02)).intValue())));
        }
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ug0 ug0Var = (ug0) obj;
            executorServiceNewFixedThreadPool.execute(new qo((String) ug0Var.d, ((Number) ug0Var.e).intValue(), arrayList2, 5));
        }
        executorServiceNewFixedThreadPool.shutdown();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        executorServiceNewFixedThreadPool.awaitTermination(6L, timeUnit);
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long jLongValue = ((Number) ((ug0) next).e).longValue();
                do {
                    Object next2 = it.next();
                    long jLongValue2 = ((Number) ((ug0) next2).e).longValue();
                    if (jLongValue > jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        ug0 ug0Var2 = (ug0) next;
        ug0 ug0Var3 = ug0Var2 != null ? (ug0) ug0Var2.d : null;
        if (ug0Var3 != null) {
            Log.i("PortalScanner", "Scan finished. Best IP: " + ((String) ug0Var3.d) + ':' + ((Number) ug0Var3.e).intValue());
        } else {
            Log.i("PortalScanner", "Scan finished. No working IP found.");
        }
        String str = ug0Var3 != null ? (String) ug0Var3.d : null;
        Integer num = ug0Var3 != null ? (Integer) ug0Var3.e : null;
        if (str != null && !pw0.s0(str) && num != null) {
            arrayList.add(new tj0(num, str, "fallback-scan"));
        }
        countDownLatch.countDown();
        countDownLatch.await(3L, timeUnit);
        return arrayList;
    }

    public static boolean H2(String str) {
        String strE = gg0.e(str, "[", "]");
        if (pw0.s0(strE)) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[0-9.]+$");
        patternCompile.getClass();
        Pattern patternCompile2 = Pattern.compile("^[0-9a-fA-F:]+$");
        patternCompile2.getClass();
        return patternCompile.matcher(strE).matches() || patternCompile2.matcher(strE).matches();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:3:0x0010, B:13:0x003b, B:17:0x0042, B:21:0x004d, B:23:0x0051, B:24:0x0068, B:12:0x0035, B:8:0x0028), top: B:29:0x0010, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #2 {all -> 0x0026, blocks: (B:3:0x0010, B:13:0x003b, B:17:0x0042, B:21:0x004d, B:23:0x0051, B:24:0x0068, B:12:0x0035, B:8:0x0028), top: B:29:0x0010, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String H3(java.lang.String r6, defpackage.c31 r7, defpackage.c31 r8, long r9) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "MASQUE identity refresh не ответил за "
            java.lang.String r2 = "MASQUE identity не уложился в "
            y3 r3 = new y3
            r4 = 4
            r3.<init>(r4)
            java.util.concurrent.ExecutorService r3 = java.util.concurrent.Executors.newSingleThreadExecutor(r3)
            ki0 r4 = new ki0     // Catch: java.lang.Throwable -> L26 java.util.concurrent.TimeoutException -> L28
            r5 = 0
            r4.<init>(r6, r7, r8, r5)     // Catch: java.lang.Throwable -> L26 java.util.concurrent.TimeoutException -> L28
            java.util.concurrent.Future r6 = r3.submit(r4)     // Catch: java.lang.Throwable -> L26 java.util.concurrent.TimeoutException -> L28
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L26 java.util.concurrent.TimeoutException -> L28
            java.lang.Object r6 = r6.get(r9, r7)     // Catch: java.lang.Throwable -> L26 java.util.concurrent.TimeoutException -> L28
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L26 java.util.concurrent.TimeoutException -> L28
            r3.shutdownNow()
            return r6
        L26:
            r6 = move-exception
            goto L82
        L28:
            java.lang.Object r6 = r8.e     // Catch: java.lang.Throwable -> L34
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L34
            java.lang.String r6 = kiberportal.Kiberportal.lastMasqueEnrollResult(r6)     // Catch: java.lang.Throwable -> L34
            if (r6 != 0) goto L3b
            r6 = r0
            goto L3b
        L34:
            r6 = move-exception
            rq0 r7 = new rq0     // Catch: java.lang.Throwable -> L26
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L26
            r6 = r7
        L3b:
            boolean r7 = r6 instanceof defpackage.rq0     // Catch: java.lang.Throwable -> L26
            if (r7 == 0) goto L41
            goto L42
        L41:
            r0 = r6
        L42:
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L26
            boolean r6 = defpackage.pw0.s0(r6)     // Catch: java.lang.Throwable -> L26
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r0 = 0
        L4d:
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L68
            z80 r6 = defpackage.z80.a     // Catch: java.lang.Throwable -> L26
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L26
            r6.append(r9)     // Catch: java.lang.Throwable -> L26
            java.lang.String r7 = "мс, но ключ ядро уже выпустило — забираем его, иначе он остался бы на сервере без приватной половины."
            r6.append(r7)     // Catch: java.lang.Throwable -> L26
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L26
            defpackage.z80.c(r6)     // Catch: java.lang.Throwable -> L26
            goto L7e
        L68:
            z80 r6 = defpackage.z80.a     // Catch: java.lang.Throwable -> L26
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L26
            r6.append(r9)     // Catch: java.lang.Throwable -> L26
            java.lang.String r7 = "мс. Продолжаем перебор без ожидания."
            r6.append(r7)     // Catch: java.lang.Throwable -> L26
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L26
            defpackage.z80.c(r6)     // Catch: java.lang.Throwable -> L26
        L7e:
            r3.shutdownNow()
            return r0
        L82:
            r3.shutdownNow()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.H3(java.lang.String, c31, c31, long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026b A[PHI: r41
      0x026b: PHI (r41v3 long) = (r41v2 long), (r41v2 long), (r41v7 long), (r41v2 long) binds: [B:98:0x0218, B:99:0x021a, B:113:0x0241, B:109:0x0237] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0272 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x036e A[PHI: r0 r19 r43
      0x036e: PHI (r0v16 int) = (r0v15 int), (r0v15 int), (r0v15 int), (r0v15 int), (r0v285 int), (r0v15 int), (r0v15 int), (r0v15 int) binds: [B:117:0x0270, B:118:0x0272, B:119:0x0274, B:121:0x027a, B:159:0x0349, B:129:0x0296, B:124:0x0286, B:125:0x0288] A[DONT_GENERATE, DONT_INLINE]
      0x036e: PHI (r19v2 int) = (r19v1 int), (r19v1 int), (r19v1 int), (r19v1 int), (r19v15 int), (r19v1 int), (r19v1 int), (r19v1 int) binds: [B:117:0x0270, B:118:0x0272, B:119:0x0274, B:121:0x027a, B:159:0x0349, B:129:0x0296, B:124:0x0286, B:125:0x0288] A[DONT_GENERATE, DONT_INLINE]
      0x036e: PHI (r43v3 long) = (r43v2 long), (r43v2 long), (r43v2 long), (r43v2 long), (r43v12 long), (r43v2 long), (r43v2 long), (r43v2 long) binds: [B:117:0x0270, B:118:0x0272, B:119:0x0274, B:121:0x027a, B:159:0x0349, B:129:0x0296, B:124:0x0286, B:125:0x0288] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0378 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0385 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0397 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ad A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x041d A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0568 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0664 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x06b7 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06cd A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0792 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07ab A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x07ba A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0881 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:484:0x088b A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x097f  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x098e A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x09d2  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x09df A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0ad0 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0ad7  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0af2 A[Catch: all -> 0x1246, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0e74  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x0f6f  */
    /* JADX WARN: Removed duplicated region for block: B:800:0x0f73  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x0f88  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0f92  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0fb0 A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:845:0x100b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:846:0x100d A[Catch: all -> 0x1246, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:848:0x1014  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x1019  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1048  */
    /* JADX WARN: Removed duplicated region for block: B:867:0x104b  */
    /* JADX WARN: Removed duplicated region for block: B:869:0x104e A[Catch: all -> 0x1246, TRY_LEAVE, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:871:0x1071  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020a A[Catch: all -> 0x1246, TRY_LEAVE, TryCatch #1 {all -> 0x1246, blocks: (B:3:0x0014, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:18:0x0044, B:20:0x0050, B:23:0x008a, B:24:0x00c3, B:26:0x00c9, B:28:0x00cf, B:32:0x00d8, B:41:0x00f4, B:44:0x0101, B:46:0x0109, B:48:0x010f, B:49:0x013c, B:52:0x0143, B:54:0x0149, B:56:0x014f, B:59:0x0157, B:63:0x0163, B:65:0x0169, B:66:0x0170, B:75:0x01c5, B:77:0x01df, B:79:0x01e5, B:90:0x01fa, B:91:0x01fe, B:93:0x020a, B:100:0x021c, B:103:0x0228, B:105:0x022e, B:112:0x023d, B:114:0x0243, B:123:0x027e, B:128:0x028e, B:130:0x0298, B:132:0x02a8, B:134:0x02ae, B:143:0x02cf, B:146:0x02db, B:150:0x02e6, B:152:0x02ec, B:154:0x02f3, B:156:0x02fd, B:161:0x0370, B:163:0x0378, B:168:0x0385, B:170:0x038b, B:172:0x0397, B:174:0x039f, B:187:0x03c7, B:192:0x03da, B:194:0x03e2, B:199:0x03f0, B:211:0x0411, B:213:0x041d, B:218:0x042b, B:220:0x0435, B:230:0x044c, B:232:0x0456, B:234:0x045c, B:238:0x0466, B:240:0x046e, B:248:0x047f, B:252:0x04c8, B:256:0x04d7, B:258:0x0510, B:271:0x0531, B:273:0x053b, B:279:0x0551, B:283:0x055e, B:290:0x0572, B:292:0x057a, B:296:0x0585, B:307:0x05b3, B:313:0x05c5, B:316:0x05d9, B:321:0x05e9, B:323:0x05ef, B:334:0x0664, B:336:0x066d, B:338:0x067f, B:343:0x0689, B:384:0x0718, B:389:0x0728, B:396:0x073e, B:402:0x0750, B:404:0x075a, B:409:0x076a, B:411:0x077c, B:454:0x0823, B:459:0x0833, B:465:0x0848, B:467:0x0850, B:474:0x0866, B:478:0x0873, B:489:0x089c, B:491:0x08a6, B:494:0x08ae, B:496:0x08b6, B:502:0x08c7, B:544:0x0948, B:546:0x0952, B:553:0x0962, B:555:0x096a, B:563:0x0981, B:578:0x09af, B:580:0x09b9, B:592:0x09d4, B:611:0x0a0b, B:613:0x0a15, B:625:0x0a30, B:631:0x0a60, B:636:0x0a8c, B:638:0x0a92, B:640:0x0ac8, B:642:0x0ad0, B:646:0x0add, B:653:0x0af2, B:657:0x0afc, B:659:0x0b00, B:663:0x0b11, B:665:0x0b25, B:669:0x0b36, B:671:0x0b49, B:677:0x0b8d, B:681:0x0b9a, B:685:0x0ba8, B:691:0x0c0f, B:697:0x0c34, B:700:0x0c69, B:702:0x0c6f, B:704:0x0c8a, B:706:0x0ccf, B:708:0x0cea, B:711:0x0cf0, B:713:0x0cf6, B:714:0x0cfa, B:716:0x0d00, B:717:0x0d04, B:721:0x0d13, B:723:0x0d35, B:725:0x0d3b, B:727:0x0d45, B:729:0x0d52, B:731:0x0d58, B:733:0x0d5e, B:737:0x0d73, B:739:0x0d80, B:740:0x0d87, B:760:0x0e18, B:762:0x0e1e, B:764:0x0e28, B:766:0x0e35, B:767:0x0e61, B:787:0x0f4f, B:790:0x0f57, B:792:0x0f61, B:826:0x0faa, B:828:0x0fb0, B:832:0x0fbb, B:835:0x0fc3, B:838:0x0fd6, B:842:0x0feb, B:843:0x1003, B:864:0x1034, B:869:0x104e, B:889:0x1202, B:890:0x1218, B:873:0x1077, B:875:0x10ae, B:877:0x10e5, B:879:0x1120, B:881:0x1157, B:885:0x1190, B:887:0x11c9, B:888:0x11e6, B:846:0x100d, B:809:0x0f82, B:736:0x0d6e, B:742:0x0daf, B:744:0x0db7, B:746:0x0dbd, B:748:0x0dc7, B:750:0x0dd4, B:757:0x0deb, B:753:0x0de0, B:696:0x0c31, B:689:0x0bcf, B:690:0x0bef, B:698:0x0c3d, B:675:0x0b5c, B:668:0x0b32, B:662:0x0b0d, B:773:0x0e94, B:775:0x0e9c, B:777:0x0eac, B:779:0x0ee1, B:782:0x0eef, B:784:0x0f44, B:783:0x0f17, B:595:0x09df, B:600:0x09eb, B:566:0x098e, B:506:0x08d9, B:508:0x08e1, B:514:0x08f7, B:520:0x0909, B:484:0x088b, B:417:0x0792, B:424:0x07ab, B:428:0x07ba, B:433:0x07cb, B:435:0x07dc, B:436:0x07e6, B:438:0x07f0, B:444:0x0800, B:446:0x080a, B:351:0x06b7, B:357:0x06cd, B:325:0x0624, B:301:0x059f, B:275:0x0541, B:277:0x054b, B:255:0x04cf, B:178:0x03ad, B:180:0x03b7, B:157:0x0321, B:159:0x0349, B:139:0x02c0, B:22:0x006e, B:693:0x0c25), top: B:899:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021a A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void H4(com.kiberportal.lite.PortalVpnService r107, boolean r108, boolean r109, java.util.concurrent.atomic.AtomicBoolean r110, int r111, defpackage.qj0 r112, boolean r113, defpackage.ry r114, defpackage.ck0 r115, java.util.concurrent.atomic.AtomicBoolean r116, java.util.concurrent.atomic.AtomicBoolean r117, java.lang.String r118, int r119, java.util.concurrent.atomic.AtomicBoolean r120, defpackage.ek0 r121, long r122, long r124, java.util.concurrent.atomic.AtomicBoolean r126, java.util.concurrent.atomic.AtomicBoolean r127, defpackage.hp0 r128, boolean r129, defpackage.tf r130, java.lang.String r131, java.lang.String r132, boolean r133, java.util.concurrent.atomic.AtomicBoolean r134, java.util.concurrent.atomic.AtomicLong r135, java.util.concurrent.atomic.AtomicBoolean r136, java.util.concurrent.atomic.AtomicBoolean r137, long r138, java.util.concurrent.atomic.AtomicBoolean r140, java.util.concurrent.atomic.AtomicBoolean r141, defpackage.hp0 r142, defpackage.hp0 r143, java.util.concurrent.atomic.AtomicBoolean r144, long r145, java.util.concurrent.atomic.AtomicReference r147, java.util.concurrent.atomic.AtomicBoolean r148, java.util.concurrent.atomic.AtomicBoolean r149) {
        /*
            Method dump skipped, instructions count: 4692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.H4(com.kiberportal.lite.PortalVpnService, boolean, boolean, java.util.concurrent.atomic.AtomicBoolean, int, qj0, boolean, ry, ck0, java.util.concurrent.atomic.AtomicBoolean, java.util.concurrent.atomic.AtomicBoolean, java.lang.String, int, java.util.concurrent.atomic.AtomicBoolean, ek0, long, long, java.util.concurrent.atomic.AtomicBoolean, java.util.concurrent.atomic.AtomicBoolean, hp0, boolean, tf, java.lang.String, java.lang.String, boolean, java.util.concurrent.atomic.AtomicBoolean, java.util.concurrent.atomic.AtomicLong, java.util.concurrent.atomic.AtomicBoolean, java.util.concurrent.atomic.AtomicBoolean, long, java.util.concurrent.atomic.AtomicBoolean, java.util.concurrent.atomic.AtomicBoolean, hp0, hp0, java.util.concurrent.atomic.AtomicBoolean, long, java.util.concurrent.atomic.AtomicReference, java.util.concurrent.atomic.AtomicBoolean, java.util.concurrent.atomic.AtomicBoolean):void");
    }

    public static /* synthetic */ List I(PortalVpnService portalVpnService, String str, Integer num, String str2, String str3, tf tfVar, boolean z, boolean z2, int i) {
        return portalVpnService.G(str, num, str2, str3, tfVar, false, z, (160 & 128) != 0 ? true : z2);
    }

    public static boolean I2(String str) {
        String string;
        if (str != null && (string = pw0.L0(str).toString()) != null) {
            String upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (xw0.j0(upperCase, "OPERA", false)) {
                return true;
            }
        }
        return false;
    }

    public static final Network I4(PortalVpnService portalVpnService, ConnectivityManager connectivityManager) {
        portalVpnService.getClass();
        Network network = null;
        Object next = null;
        if (connectivityManager != null) {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            allNetworks.getClass();
            ArrayList arrayList = new ArrayList();
            for (Network network2 : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network2);
                if (networkCapabilities != null && networkCapabilities.hasTransport(4) && portalVpnService.T2(connectivityManager, network2)) {
                    arrayList.add(network2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Network network3 = (Network) next;
                    network3.getClass();
                    int iJ3 = j3(network3);
                    do {
                        Object next2 = it.next();
                        Network network4 = (Network) next2;
                        network4.getClass();
                        int iJ32 = j3(network4);
                        if (iJ3 < iJ32) {
                            next = next2;
                            iJ3 = iJ32;
                        }
                    } while (it.hasNext());
                }
            }
            network = (Network) next;
        }
        return network == null ? portalVpnService.L1(connectivityManager) : network;
    }

    public static /* synthetic */ void I5(PortalVpnService portalVpnService, long j, boolean z, int i) throws JSONException, InterruptedException, IOException {
        if ((i & 1) != 0) {
            j = 2500;
        }
        portalVpnService.H5(j, z, (i & 4) != 0 ? true ^ a40.a(Looper.myLooper(), Looper.getMainLooper()) : true);
    }

    public static final String J(qj0 qj0Var) {
        String lowerCase = pw0.L0(qj0Var.a).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static boolean J2(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return pw0.l0(lowerCase, "server replied with 502", false) || pw0.l0(lowerCase, "502 [reason: bad gateway]", false) || pw0.l0(lowerCase, "upstream proxy server: 500 internal server error", false);
    }

    public static boolean K2(String str) {
        String lowerCase = pw0.L0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equals("masque-v4") || lowerCase.equals("masque-v6");
    }

    public static final String K4(m81 m81Var, String str) {
        String str2;
        Pattern patternCompile = Pattern.compile("(?im)^" + str + "\\s*=\\s*(.+)$");
        patternCompile.getClass();
        String str3 = m81Var.g;
        str3.getClass();
        Matcher matcher = patternCompile.matcher(str3);
        matcher.getClass();
        ra0 ra0VarA = z30.a(matcher, 0, str3);
        if (ra0VarA == null || (str2 = (String) ig.u0(ra0VarA.a(), 1)) == null) {
            return null;
        }
        return pw0.L0(str2).toString();
    }

    public static /* synthetic */ void K5(PortalVpnService portalVpnService, long j, int i) throws InterruptedException {
        if ((i & 1) != 0) {
            j = 4000;
        }
        portalVpnService.J5(j, (i & 2) != 0 ? true ^ a40.a(Looper.myLooper(), Looper.getMainLooper()) : true);
    }

    public static boolean L2(String str) {
        String lowerCase = pw0.y0(pw0.x0(str, "["), "]").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List listC0 = jg.c0("162.159.192.", "162.159.193.", "162.159.195.", "162.159.204.", "188.114.96.", "188.114.97.", "188.114.98.", "188.114.99.", "2606:4700:d0:", "2606:4700:d1:");
        if (!listC0.isEmpty()) {
            Iterator it = listC0.iterator();
            while (it.hasNext()) {
                if (xw0.j0(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void M(LinkedHashMap linkedHashMap, String str, Integer num, String str2) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String strY0 = pw0.y0(pw0.x0(string, "["), "]");
        if (pw0.s0(strY0)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strY0);
        sb.append(':');
        sb.append(num != null ? num.intValue() : 0);
        String string2 = sb.toString();
        if (linkedHashMap.containsKey(string2)) {
            return;
        }
        linkedHashMap.put(string2, new tj0(num, strY0, str2));
    }

    public static Method M1(VpnService.Builder builder) {
        Class<?> cls;
        try {
            cls = Class.forName("android.net.IpPrefix");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return builder.getClass().getMethod("excludeRoute", cls);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static /* synthetic */ void M4(PortalVpnService portalVpnService, xj0 xj0Var, tf tfVar, String str, String str2, String str3, String str4, String str5, List list, int i, boolean z) throws Throwable {
        portalVpnService.L4(xj0Var, tfVar, str, str2, str3, str4, str5, list, null, i, true, z, false);
    }

    public static Long M5(tf tfVar) throws IOException {
        Object rq0Var;
        String strH0 = tfVar.H0();
        if (strH0 == null) {
            strH0 = "";
        }
        if (!pw0.s0(strH0)) {
            try {
                rq0Var = Long.valueOf(new JSONObject(strH0).optLong("issued_at", 0L));
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (rq0Var instanceof rq0) {
                rq0Var = 0L;
            }
            long jLongValue = ((Number) rq0Var).longValue();
            if (jLongValue > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - (jLongValue * 1000);
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                if (jCurrentTimeMillis >= 0) {
                    return lValueOf;
                }
                return null;
            }
        }
        return null;
    }

    public static final void N(ArrayList arrayList, int i, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qj0 qj0Var = (qj0) it.next();
            if (arrayList.size() >= i) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            String strO = O(qj0Var);
            String str = qj0Var.d;
            sb.append(strO);
            sb.append(':');
            sb.append(qj0Var.b);
            String string = sb.toString();
            boolean z = xw0.d0(str, "last-success-exact") || xw0.d0(str, "verified-config") || xw0.d0(str, "bundled-seed");
            if (!linkedHashSet.contains(string) && (z || !linkedHashSet2.contains(O(qj0Var)))) {
                arrayList.add(qj0Var);
                linkedHashSet.add(string);
                linkedHashSet2.add(O(qj0Var));
            }
        }
    }

    public static List N5(ak0 ak0Var, ak0 ak0Var2) {
        int i = ak0Var.c;
        BigInteger bigInteger = ak0Var.a;
        if (i != ak0Var2.c) {
            return sn0.z(ak0Var);
        }
        BigInteger bigIntegerD4 = D4(ak0Var);
        if (bigInteger.compareTo(D4(ak0Var2)) > 0 || ak0Var2.a.compareTo(bigIntegerD4) > 0) {
            return sn0.z(ak0Var);
        }
        int i2 = ak0Var.b;
        if (i2 >= ak0Var2.b) {
            return au.d;
        }
        int i3 = i2 + 1;
        BigInteger bigIntegerShiftLeft = BigInteger.ONE.shiftLeft(i - i3);
        ak0 ak0Var3 = new ak0(bigInteger, i3, i);
        bigIntegerShiftLeft.getClass();
        BigInteger bigIntegerAdd = bigInteger.add(bigIntegerShiftLeft);
        bigIntegerAdd.getClass();
        return ig.C0(N5(ak0Var3, ak0Var2), N5(new ak0(bigIntegerAdd, i3, i), ak0Var2));
    }

    public static final String O(qj0 qj0Var) {
        String lowerCase = gg0.e(qj0Var.a, "[", "]").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static Network O1(ConnectivityManager connectivityManager, String str) {
        if (connectivityManager == null || pw0.s0(str)) {
            return null;
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        for (Network network : allNetworks) {
            if (a40.a(network.toString(), str)) {
                return network;
            }
        }
        return null;
    }

    public static boolean O2(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return pw0.l0(lowerCase, "network is unreachable", false) || pw0.l0(lowerCase, "no route to host", false) || pw0.l0(lowerCase, "host is unreachable", false) || pw0.l0(lowerCase, "network is down", false) || pw0.l0(lowerCase, "connection refused", false);
    }

    public static void O4(mm0 mm0Var, String str) throws Throwable {
        String strG;
        SecureRandom secureRandom = hm0.a;
        String str2 = mm0Var.f;
        int i = mm0Var.e;
        int iH = hm0.h(str, str2, mm0Var.d, i, (3040 & 32) != 0 ? "" : null, (3040 & 64) != 0 ? 0 : 0, (3040 & 128) != 0 ? 0 : 0, (3040 & 256) != 0 ? 0 : 0, (3040 & 512) != 0 ? null : null, "Proton probe tunnelled", null);
        z80 z80Var = z80.a;
        String str3 = mm0Var.d;
        if (iH > 0) {
            StringBuilder sb = new StringBuilder("Proton probe tunnelled: ");
            sb.append(str3);
            sb.append(':');
            sb.append(i);
            sb.append(" ответил за ");
            strG = gg0.g(sb, iH, " мс через туннель — узел живой и ключ зарегистрирован, напрямую до него не пускает сеть.");
        } else {
            strG = "Proton probe tunnelled: " + str3 + ':' + i + " молчит и через туннель.";
        }
        z80.c(strG);
    }

    public static boolean P2(int i) {
        return qs0.V(500, 1701, 4500, 443, 4443, 8443, 8095).contains(Integer.valueOf(i));
    }

    public static boolean Q2(ConnectivityManager connectivityManager, Network network) {
        NetworkCapabilities networkCapabilities;
        return (connectivityManager == null || network == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || networkCapabilities.hasTransport(4) || !networkCapabilities.hasCapability(12)) ? false : true;
    }

    public static ArrayList R(String str, String str2) {
        String strN3 = n3(str);
        String str3 = (strN3 == null || pw0.s0(strN3)) ? "off" : "handshake";
        List listC0 = jg.c0(500, 1701, 4500, 443, 988, 2408);
        ArrayList arrayListD0 = jg.d0(new ck0("warp-awg-exact", null, str3, jg.c0(988, 500, 1701, 4500, 2408, 443), true, null, null, null, false, false, false, false, 16322), new ck0("warp-awg-v2", null, str3, listC0, true, null, null, null, false, false, false, false, 16322), new ck0("warp-awg", null, str3, jg.c0(988, 500, 1701, 4500, 2408, 443), true, null, null, null, false, false, false, false, 16322), new ck0("warp-awg-lite", null, str3, jg.c0(1701, 500, 988, 4500, 2408, 443), true, null, null, null, false, false, false, false, 16322), new ck0("warp-v1", null, str3, listC0, true, null, null, null, false, false, false, false, 16322), new ck0("warp-v2", null, str3, listC0, true, null, null, null, false, false, false, false, 16322), new ck0("warp-v3", null, str3, listC0, true, null, null, null, false, false, false, false, 16322));
        if (strN3 != null && !pw0.s0(strN3)) {
            arrayListD0.add(new ck0("reserved-only", null, "all", listC0, true, null, null, null, false, false, false, false, 16322));
        }
        String strM3 = m3(str2, strN3);
        int size = arrayListD0.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayListD0.get(i2);
            i2++;
            if (xw0.d0(((ck0) obj).a, strM3)) {
                break;
            }
            i++;
        }
        if (i > 0) {
            arrayListD0.add(0, (ck0) arrayListD0.remove(i));
        }
        return arrayListD0;
    }

    public static String R0(int i, String str, String str2, String str3) {
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, string, locale);
        String lowerCase = pw0.L0(str2).toString().toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = pw0.y0(pw0.x0(pw0.L0(str3).toString(), "["), "]").toLowerCase(locale);
        lowerCase2.getClass();
        if (i < 0) {
            i = 0;
        }
        return ig.x0(jg.c0(strJ, lowerCase, lowerCase2, String.valueOf(i)), "|", null, 62);
    }

    public static boolean R2(ConnectivityManager connectivityManager, Network network) {
        NetworkCapabilities networkCapabilities;
        return (connectivityManager == null || network == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || !networkCapabilities.hasTransport(4) || !networkCapabilities.hasCapability(16)) ? false : true;
    }

    public static boolean R3(InputStream inputStream, byte[] bArr) throws IOException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = inputStream.read(bArr, i, bArr.length - i);
            if (i2 < 0) {
                return false;
            }
            i += i2;
        }
        return true;
    }

    public static boolean R5(Network network, String str, int i, int i2) throws IOException {
        try {
            Socket socketCreateSocket = network.getSocketFactory().createSocket();
            try {
                socketCreateSocket.connect(new InetSocketAddress(str, i), i2);
                boolean zIsConnected = socketCreateSocket.isConnected();
                socketCreateSocket.close();
                return zIsConnected;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static String S(ConnectivityManager connectivityManager, Network network) {
        NetworkCapabilities networkCapabilities;
        if (connectivityManager == null || network == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || networkCapabilities.hasTransport(4)) {
            return null;
        }
        return T(networkCapabilities);
    }

    public static String S0(String str) {
        String string = pw0.L0(pw0.H0(pw0.E0(str, "0x", ""), '>')).toString();
        if (string.length() == 0) {
            return "значение не разобрано";
        }
        return (string.length() / 2) + " Б, начало " + pw0.J0(string, 16);
    }

    public static String S1(String str, int i) {
        if (!pw0.m0(str, ':') || xw0.j0(str, "[", false)) {
            return str + ':' + i;
        }
        return "[" + str + "]:" + i;
    }

    public static boolean S2(String str) {
        String string;
        if (str != null && (string = pw0.L0(str).toString()) != null) {
            String upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (xw0.j0(upperCase, "VLESS", false)) {
                return true;
            }
        }
        return false;
    }

    public static final void S3(ArrayList arrayList, PortalVpnService portalVpnService, String str, String str2) {
        if (pw0.s0(str)) {
            return;
        }
        uv uvVar = new uv(hs0.E(new vv(new fq(new p8(5, str), new xh0(17), 1), true, new xh0(18)), new te(8, portalVpnService, str2)));
        while (uvVar.hasNext()) {
            arrayList.add((tj0) uvVar.next());
        }
    }

    public static String T(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(4)) {
            return null;
        }
        w60 w60VarG = sn0.g();
        if (networkCapabilities.hasTransport(1)) {
            w60VarG.add("wifi");
        }
        if (networkCapabilities.hasTransport(0)) {
            w60VarG.add("cell");
        }
        if (networkCapabilities.hasTransport(3)) {
            w60VarG.add("eth");
        }
        String strX0 = ig.x0(sn0.d(w60VarG), "+", null, 62);
        return pw0.s0(strX0) ? "other" : strX0;
    }

    public static String T0(ConnectivityManager connectivityManager, Network network) {
        if (connectivityManager == null || network == null) {
            return null;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null) {
            return network.toString();
        }
        w60 w60VarG = sn0.g();
        if (networkCapabilities.hasTransport(0)) {
            w60VarG.add("CELLULAR");
        }
        if (networkCapabilities.hasTransport(1)) {
            w60VarG.add("WIFI");
        }
        if (networkCapabilities.hasTransport(3)) {
            w60VarG.add("ETHERNET");
        }
        if (networkCapabilities.hasTransport(4)) {
            w60VarG.add("VPN");
        }
        w60 w60VarD = sn0.d(w60VarG);
        return network + " [" + (w60VarD.isEmpty() ? "unknown" : ig.x0(w60VarD, "+", null, 62)) + ']';
    }

    public static String T1(long j) {
        if (j >= 1048576) {
            return String.format(Locale.ROOT, "%.1f МБ/с", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
        }
        if (j >= 1024) {
            return (j / 1024) + " КБ/с";
        }
        return j + " Б/с";
    }

    public static String T3(Network network, PortalVpnService portalVpnService, String str) throws IOException {
        HttpURLConnection httpURLConnection;
        try {
            if (network != null) {
                URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
                uRLConnectionOpenConnection.getClass();
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } else {
                URLConnection uRLConnectionOpenConnection2 = new URL(str).openConnection();
                uRLConnectionOpenConnection2.getClass();
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection2;
            }
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(4000);
            httpURLConnection.setReadTimeout(4000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("User-Agent", "KiberportalAndroid/1.12");
            httpURLConnection.setRequestProperty("Accept", "text/plain,*/*");
            InputStream inputStream = httpURLConnection.getInputStream();
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, rd.a), 8192);
            try {
                String strI = nf0.I(bufferedReader);
                bufferedReader.close();
                httpURLConnection.disconnect();
                return strI;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean T4(PortalVpnService portalVpnService, tf tfVar, int i, String str, String str2) throws IOException {
        String str3;
        String strC = np0.c(str);
        if ((!strC.equals("eu") && !strC.equals("us")) || portalVpnService.K1 || portalVpnService.v || portalVpnService.q.get() || !tfVar.Z() || !portalVpnService.z2(i)) {
            return false;
        }
        ug0 ug0Var = (ug0) ig.t0(portalVpnService.W1(strC));
        String strConcat = (ug0Var == null || (str3 = (String) ug0Var.e) == null) ? "OPERA" : "OPERA-".concat(str3);
        z80 z80Var = z80.a;
        z80.c(str2.concat(". Вместо STOPPED оставляем состояние подключения и планируем новый Opera-цикл."));
        tfVar.w4(new pq0(strC));
        portalVpnService.F = 0;
        portalVpnService.G = 0;
        tfVar.H2(16600L);
        portalVpnService.f5(strConcat);
        portalVpnService.A("CONNECTING");
        B5("PortalScheduleConnectRetry", new th0(portalVpnService, i, strC, 1));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String U(android.net.ConnectivityManager r12, android.net.Network r13) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.U(android.net.ConnectivityManager, android.net.Network):java.lang.String");
    }

    public static String U0(String str) {
        if (str.length() == 0) {
            return "<пусто>";
        }
        w60 w60VarG = sn0.g();
        if (!str.equals(pw0.L0(str).toString())) {
            w60VarG.add("пробелы");
        }
        if (pw0.m0(str, '/')) {
            w60VarG.add("cidr");
        }
        if (pw0.m0(str, '[') || pw0.m0(str, ']')) {
            w60VarG.add("скобки");
        }
        if (pw0.m0(str, '%')) {
            w60VarG.add("scope");
        }
        w60 w60VarD = sn0.d(w60VarG);
        String strConcat = w60VarD.isEmpty() ? "" : " ".concat(ig.x0(w60VarD, "+", null, 62));
        StringBuilder sbK = gg0.k("\"", str, "\" len=");
        sbK.append(str.length());
        sbK.append(strConcat);
        return sbK.toString();
    }

    public static ek0 U3() {
        try {
            String vPNStats = Kiberportal.getVPNStats();
            if (vPNStats == null) {
                vPNStats = "";
            }
            s60 s60Var = new s60(vPNStats);
            long jLongValue = 0;
            long jLongValue2 = 0;
            long jLongValue3 = 0;
            while (s60Var.hasNext()) {
                String str = (String) s60Var.next();
                if (xw0.j0(str, "last_handshake_time_sec=", false)) {
                    Long lB0 = ww0.b0(pw0.D0(str, '=', str));
                    jLongValue = lB0 != null ? lB0.longValue() : 0L;
                } else if (xw0.j0(str, "rx_bytes=", false)) {
                    Long lB02 = ww0.b0(pw0.D0(str, '=', str));
                    jLongValue2 = lB02 != null ? lB02.longValue() : 0L;
                } else if (xw0.j0(str, "tx_bytes=", false)) {
                    Long lB03 = ww0.b0(pw0.D0(str, '=', str));
                    jLongValue3 = lB03 != null ? lB03.longValue() : 0L;
                }
            }
            return new ek0(jLongValue, jLongValue2, jLongValue3);
        } catch (Exception unused) {
            return new ek0(0L, 0L, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void V(boolean r23, com.kiberportal.lite.PortalVpnService r24, defpackage.m81 r25, java.util.LinkedHashSet r26, defpackage.qj0 r27) {
        /*
            r0 = r26
            r1 = r27
            ck0 r2 = r1.c
            r13 = 0
            r14 = 12287(0x2fff, float:1.7218E-41)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            ck0 r3 = defpackage.ck0.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r7 = 0
            r8 = 123(0x7b, float:1.72E-43)
            r2 = 0
            qj0 r9 = defpackage.qj0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r23 == 0) goto L32
            r1 = r25
            java.lang.String r1 = r1.g
            r24.getClass()
            boolean r1 = g2(r1)
            if (r1 == 0) goto L32
            r1 = 1
        L2f:
            r20 = r1
            goto L34
        L32:
            r1 = 0
            goto L2f
        L34:
            if (r23 == 0) goto La1
            ck0 r10 = r9.c
            r21 = 1
            r22 = 127(0x7f, float:1.78E-43)
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            java.lang.String r16 = "plain-wireguard"
            java.lang.String r17 = "off"
            r18 = 1
            r19 = 1
            ck0 r11 = defpackage.ck0.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r15 = 0
            r16 = 123(0x7b, float:1.72E-43)
            r10 = 0
            qj0 r1 = defpackage.qj0.a(r9, r10, r11, r12, r13, r14, r15, r16)
            ck0 r2 = r1.c
            int r3 = r1.b
            r0.add(r1)
            z80 r0 = defpackage.z80.a
            java.lang.String r0 = r1.a
            r1 = 47
            r4 = 58
            if (r20 == 0) goto L82
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "USER WARP exact imported AWG "
            r5.<init>(r6)
            r5.append(r0)
            r5.append(r4)
            r5.append(r3)
            r5.append(r1)
            java.lang.String r0 = r2.a
            java.lang.String r1 = ": профиль применяется как есть — ключи, адреса, DNS, MTU и параметры обфускации взяты из импорта, подварианты Киберпортал не добавляются."
            java.lang.String r0 = defpackage.gg0.i(r5, r0, r1)
            goto L9d
        L82:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "USER WARP imported AWG "
            r5.<init>(r6)
            r5.append(r0)
            r5.append(r4)
            r5.append(r3)
            r5.append(r1)
            java.lang.String r0 = r2.a
            java.lang.String r1 = ": в профиле нет PrivateKey, поэтому ключи берутся из регистрации Киберпортал; endpoint, DNS, MTU и обфускация — из импорта."
            java.lang.String r0 = defpackage.gg0.i(r5, r0, r1)
        L9d:
            defpackage.z80.c(r0)
            return
        La1:
            r0.add(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.V(boolean, com.kiberportal.lite.PortalVpnService, m81, java.util.LinkedHashSet, qj0):void");
    }

    public static void V2(PortalVpnService portalVpnService, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - portalVpnService.E0 < 15000) {
            return;
        }
        portalVpnService.E0 = jElapsedRealtime;
        z80 z80Var = z80.a;
        z80.c(str);
    }

    public static boolean V4(AlarmManager alarmManager, long j, PendingIntent pendingIntent, String str) {
        try {
            alarmManager.setAndAllowWhileIdle(2, j, pendingIntent);
            return true;
        } catch (SecurityException e) {
            z80 z80Var = z80.a;
            StringBuilder sbK = gg0.k("Не удалось запланировать ", str, " через AlarmManager: нет права на alarm (");
            sbK.append(e.getMessage());
            sbK.append("). Продолжаем без падения сервиса.");
            z80.c(sbK.toString());
            return false;
        } catch (Exception e3) {
            z80 z80Var2 = z80.a;
            gg0.m(e3, gg0.k("Не удалось запланировать ", str, " через AlarmManager: "));
            return false;
        }
    }

    public static final ck0 W(boolean z, ck0 ck0Var) {
        return !z ? ck0Var : ck0.a(ck0Var, null, null, "off", null, false, "plain-wireguard", "off", true, true, false, true, 4215);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037c  */
    /* JADX WARN: Type inference failed for: r14v0, types: [bu] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List X(com.kiberportal.lite.PortalVpnService r37, java.util.List r38, defpackage.tf r39, int r40, java.lang.String r41, int r42) {
        /*
            Method dump skipped, instructions count: 1632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.X(com.kiberportal.lite.PortalVpnService, java.util.List, tf, int, java.lang.String, int):java.util.List");
    }

    public static void X0(tf tfVar) throws IOException {
        String str;
        String string;
        String string2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strG0 = tfVar.g0();
        if (strG0 != null && (string2 = pw0.L0(strG0).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                linkedHashSet.add(string2);
            }
        }
        g71 g71VarY0 = tfVar.Y0();
        if (g71VarY0 != null && (str = g71VarY0.i) != null && (string = pw0.L0(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                linkedHashSet.add(string);
            }
        }
        tfVar.t4(null);
        if (linkedHashSet.isEmpty()) {
            try {
                Kiberportal.forgetMasqueEnrollResult("");
            } catch (Throwable unused) {
            }
        } else {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                try {
                    Kiberportal.forgetMasqueEnrollResult((String) it.next());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public static /* synthetic */ boolean X5(int i, PortalVpnService portalVpnService, String str) {
        return portalVpnService.W5(i, str, 1600L, true);
    }

    public static List Y1(ConnectivityManager connectivityManager, Network network) throws SecurityException {
        NetworkCapabilities networkCapabilities;
        Method method;
        if (connectivityManager != null && network != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
            try {
                Method[] methods = networkCapabilities.getClass().getMethods();
                methods.getClass();
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method = null;
                        break;
                    }
                    method = methods[i];
                    if (a40.a(method.getName(), "getUnderlyingNetworks") && method.getParameterTypes().length == 0) {
                        break;
                    }
                    i++;
                }
                return Z1(method != null ? method.invoke(networkCapabilities, null) : null);
            } catch (Exception unused) {
            }
        }
        return au.d;
    }

    public static void Y3(tf tfVar, qj0 qj0Var, ns0 ns0Var) {
        int i;
        long j;
        long j2;
        String str;
        String strB;
        int i2 = ns0Var.d;
        int i3 = ns0Var.a;
        StringBuilder sb = new StringBuilder();
        ck0 ck0Var = qj0Var.c;
        sb.append(ck0Var.a);
        sb.append('@');
        sb.append(qj0Var.a);
        sb.append(':');
        sb.append(qj0Var.b);
        String string = sb.toString();
        long j3 = ns0Var.b;
        boolean z = j3 >= 12000 && i3 >= 5 && i2 * 2 <= i3;
        long j4 = ns0Var.c;
        if (!z) {
            z80 z80Var = z80.a;
            StringBuilder sbK = gg0.k("Удержание ", string, " не замерено: ");
            if (j3 < 12000) {
                strB = "окно " + j3 + " мс короче 12000 мс";
            } else {
                strB = i3 < 5 ? gg0.b(i3, "проб ", " меньше 5") : i2 * 2 > i3 ? c40.j(i2, i3, "VPN-сеть не нашлась в ", " итерациях из ") : "";
            }
            sbK.append(strB);
            sbK.append(". Проб ");
            sbK.append(i3);
            sbK.append(", окно ");
            sbK.append(j3);
            sbK.append(" мс.");
            z80.c(sbK.toString());
            return;
        }
        boolean zZ3 = Z3(tfVar, qj0Var, ns0Var, string);
        if (zZ3 || !xw0.d0(ck0Var.b, "masque")) {
            i = i3;
            j = j3;
            j2 = j4;
            str = "Удержание ";
        } else {
            j = j3;
            j2 = j4;
            i = i3;
            str = "Удержание ";
            tf.Z3(tfVar, ck0Var.b, ck0Var.a, qj0Var.a, qj0Var.b, true, qj0Var.d, b0(qj0Var), null, 384);
            zZ3 = Z3(tfVar, qj0Var, ns0Var, string);
        }
        if (!zZ3) {
            z80 z80Var2 = z80.a;
            gg0.o(str, string, " не записано: узла нет в списке проверенных конфигураций.");
            return;
        }
        z80 z80Var3 = z80.a;
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(string);
        sb2.append(": тишина ");
        sb2.append(j2);
        sb2.append(" мс за окно ");
        sb2.append(j);
        sb2.append(" мс, проб ");
        sb2.append(i);
        sb2.append(". ");
        sb2.append(j2 <= 3000 ? "Обратный поток не пропадал." : j2 <= 7000 ? "Обратный поток проседал." : "Обратный поток пропадал надолго — узел уходит вниз очереди.");
        z80.c(sb2.toString());
    }

    public static boolean Y4(PortalVpnService portalVpnService, tf tfVar, int i, String str) throws IOException {
        portalVpnService.getClass();
        pq0 pq0VarZ0 = tfVar.Z0();
        if (portalVpnService.K1 || portalVpnService.v || portalVpnService.q.get() || !tfVar.Z() || pq0VarZ0 == null || !a40.a(pq0VarZ0.a, "warp") || !portalVpnService.z2(i)) {
            return false;
        }
        z80 z80Var = z80.a;
        z80.c(str.concat(". Вместо раннего STOPPED планируем новый WARP-цикл."));
        portalVpnService.F = 0;
        portalVpnService.G = 0;
        tfVar.H2(12200L);
        portalVpnService.A("CONNECTING");
        B5("PortalScheduleWarpRetry", new yi0(portalVpnService, i, 3));
        return true;
    }

    public static int Y5(String str) {
        if (xw0.j0(str, "warp-awg", true)) {
            return 0;
        }
        if (xw0.j0(str, "warp-v", true)) {
            return 1;
        }
        return str.equalsIgnoreCase("reserved-only") ? 2 : 8;
    }

    public static final void Z(PortalVpnService portalVpnService, LinkedHashSet linkedHashSet, String str) {
        portalVpnService.getClass();
        String strO3 = o3(str);
        if (pw0.s0(strO3)) {
            return;
        }
        linkedHashSet.add(strO3);
    }

    public static final int Z0(ArrayList arrayList, cz czVar) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((Boolean) czVar.h(arrayList.get(i))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final List Z1(Object obj) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof Collection)) {
                return au.d;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 instanceof Network) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (Object[]) obj) {
            if (obj3 instanceof Network) {
                arrayList2.add(obj3);
            }
        }
        return arrayList2;
    }

    public static final boolean Z3(tf tfVar, qj0 qj0Var, ns0 ns0Var, String str) {
        Object rq0Var;
        try {
            rq0Var = Boolean.valueOf(tf.V3(tfVar, qj0Var.a, qj0Var.b, ns0Var));
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            gg0.q(thA, gg0.k("Не удалось записать удержание узла ", str, ": "));
        }
        Boolean bool = Boolean.FALSE;
        if (rq0Var instanceof rq0) {
            rq0Var = bool;
        }
        return ((Boolean) rq0Var).booleanValue();
    }

    public static final qj0 Z4(LinkedHashMap linkedHashMap, boolean z, List list, PortalVpnService portalVpnService, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        return (qj0) ig.B0(arrayList, z11.g(new n(9, linkedHashMap), new di0(z, list, 0), new xh0(portalVpnService, 25)));
    }

    public static List Z5() {
        return jg.c0(500, 854, 859, 864, 878, 880, 890, 891, 894, 903, 908, 928, 934, 939, 942, 943, 945, 946, 955, 968, 987, 988, 1002, 1010, 1014, 1018, 1070, 1074, 1180, 1387, 1701, 1843, 2371, 2408, 2506, 3138, 3736, 4500, 5000, 5060, 6081, 7153, 7559, 8888);
    }

    public static final boolean a(String str, Map map, m81 m81Var) {
        if (str == null) {
            return false;
        }
        return a40.a(map.get(pw0.M0(pw0.L0(m81Var.d).toString(), '[', ']') + ':' + m81Var.e), str);
    }

    public static List a0(PortalVpnService portalVpnService, ArrayList arrayList, tf tfVar, boolean z) {
        portalVpnService.getClass();
        if (arrayList.isEmpty()) {
            return au.d;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String string = tfVar.b.getString("warp_traffic_mask_last_success_host", "");
        Z(portalVpnService, linkedHashSet, string != null ? string : "");
        Z(portalVpnService, linkedHashSet, tfVar.r1("russia"));
        Iterator it = tfVar.U0(z30.H(portalVpnService), 32).iterator();
        while (it.hasNext()) {
            Z(portalVpnService, linkedHashSet, (String) it.next());
        }
        Iterator it2 = tfVar.U0(z30.D(portalVpnService), 32).iterator();
        while (it2.hasNext()) {
            Z(portalVpnService, linkedHashSet, (String) it2.next());
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qj0 qj0Var = (qj0) obj;
            if (!a40.a(qj0Var.c.b, "masque") || z) {
                boolean z2 = true;
                for (String str : hs0.H(hs0.G(new vv(new p8(1 == true ? 1 : 0, linkedHashSet), true, new te(o3(qj0Var.g), 7)), 10))) {
                    if (linkedHashSet2.add(v(qj0Var) + '|' + str)) {
                        String strP3 = p3(qj0Var.d);
                        if (!pw0.l0(strP3, "sni-retry", z2)) {
                            strP3 = strP3.concat("-sni-retry");
                        }
                        arrayList2.add(qj0.a(qj0Var, 0, null, strP3, null, null, str, 55));
                        z2 = z2;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            z80 z80Var = z80.a;
            StringBuilder sb = new StringBuilder("Адаптация WARP SNI-кандидаты: профилей=");
            sb.append(arrayList.size());
            sb.append(", попыток=");
            sb.append(arrayList2.size());
            sb.append(", домены=");
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                String str2 = ((qj0) obj2).g;
                if (str2 != null) {
                    arrayList3.add(str2);
                }
            }
            sb.append(ig.x0(ig.H0(ig.M0(ig.O0(arrayList3)), 12), ",", null, 62));
            z80.c(sb.toString());
        }
        return arrayList2;
    }

    public static String a1(pq pqVar) {
        Object rq0Var;
        oq oqVar = pqVar.b;
        String str = pqVar.c;
        int iOrdinal = oqVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                try {
                    rq0Var = new URI(str).getHost();
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                String str2 = (String) (rq0Var instanceof rq0 ? null : rq0Var);
                return str2 == null ? "" : str2;
            }
            if (iOrdinal == 2) {
                return pw0.M0(pw0.H0(pw0.x0(str, "tls://"), ':'), '[', ']');
            }
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    return "";
                }
                s7.s();
                return null;
            }
        }
        return str;
    }

    public static void a2(PortalVpnService portalVpnService, Network network, NetworkCapabilities networkCapabilities, int i) {
        ConnectivityManager connectivityManager;
        boolean zA;
        boolean z;
        boolean zA2;
        boolean zA3;
        boolean z2;
        boolean z3;
        String strS;
        String strS2;
        NetworkCapabilities networkCapabilities2 = (i & 2) != 0 ? null : networkCapabilities;
        boolean z4 = (i & 4) == 0;
        if (!Y1 || portalVpnService.K1 || portalVpnService.v || portalVpnService.q.get() || portalVpnService.z || portalVpnService.F1.get()) {
            return;
        }
        if (a40.a(f2, "CONNECTED") || a40.a(f2, "CONNECTING")) {
            tf tfVar = new tf(portalVpnService);
            if (a40.a(f2, "CONNECTED") && tfVar.g2()) {
                portalVpnService.P5("underlying-change");
            }
            if ((!a40.a(f2, "CONNECTED") || tfVar.Z()) && (connectivityManager = (ConnectivityManager) portalVpnService.getSystemService(ConnectivityManager.class)) != null) {
                if (networkCapabilities2 == null) {
                    networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
                }
                if (networkCapabilities2 == null || !networkCapabilities2.hasTransport(4)) {
                    Network networkD5 = d5(connectivityManager);
                    String string = networkD5 != null ? networkD5.toString() : null;
                    String strU = U(connectivityManager, networkD5);
                    String str = portalVpnService.S;
                    String str2 = portalVpnService.T;
                    Network networkO1 = str != null ? O1(connectivityManager, str) : null;
                    boolean z5 = networkO1 != null && Q2(connectivityManager, networkO1);
                    if (networkO1 != null) {
                        NetworkCapabilities networkCapabilities3 = connectivityManager.getNetworkCapabilities(networkO1);
                        zA = a40.a(networkCapabilities3 != null ? Boolean.valueOf(networkCapabilities3.hasTransport(1)) : null, Boolean.TRUE);
                    } else {
                        zA = false;
                    }
                    if (networkD5 != null) {
                        NetworkCapabilities networkCapabilities4 = connectivityManager.getNetworkCapabilities(networkD5);
                        z = zA;
                        zA2 = a40.a(networkCapabilities4 != null ? Boolean.valueOf(networkCapabilities4.hasTransport(1)) : null, Boolean.TRUE);
                    } else {
                        z = zA;
                        zA2 = false;
                    }
                    if (networkD5 != null) {
                        NetworkCapabilities networkCapabilities5 = connectivityManager.getNetworkCapabilities(networkD5);
                        zA3 = a40.a(networkCapabilities5 != null ? Boolean.valueOf(networkCapabilities5.hasTransport(0)) : null, Boolean.TRUE);
                    } else {
                        zA3 = false;
                    }
                    boolean z6 = (str == null || pw0.s0(str) || string == null || pw0.s0(string) || string.equals(str) || ((!z || !zA3 || zA2 || z5) && (!portalVpnService.U || zA2))) ? false : true;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z7 = z6;
                    if (a40.a(f2, "CONNECTED")) {
                        z2 = z4;
                        z3 = zA3;
                        if (jElapsedRealtime <= portalVpnService.P0 && !z7) {
                            String string2 = network.toString();
                            if (string != null && !pw0.s0(string)) {
                                portalVpnService.S = string;
                                portalVpnService.T = strU;
                            }
                            z80 z80Var = z80.a;
                            StringBuilder sbK = gg0.k("Сразу после пробуждения игнорируем transient событие подложной сети (", string2, " -> ");
                            if (string == null) {
                                string = "<none>";
                            }
                            sbK.append(string);
                            sbK.append("), пока Wi‑Fi/VPN стабилизируются.");
                            z80.c(sbK.toString());
                            portalVpnService.S4("wake-followup");
                            return;
                        }
                    } else {
                        z2 = z4;
                        z3 = zA3;
                    }
                    if (str == null && string != null && !pw0.s0(string)) {
                        portalVpnService.S = string;
                        portalVpnService.T = strU;
                        portalVpnService.U = false;
                        return;
                    }
                    boolean z8 = zA2;
                    if (a40.a(str, string)) {
                        if (string == null || pw0.s0(string) || !portalVpnService.U) {
                            return;
                        }
                        portalVpnService.S = string;
                        portalVpnService.T = strU;
                        portalVpnService.U = false;
                        if (a40.a(f2, "CONNECTING")) {
                            z80 z80Var2 = z80.a;
                            z80.c("Подложная сеть вернулась на том же system handle (" + string + ") после полной потери. Возобновляем connect-cycle.");
                            portalVpnService.S4("underlying-change-connecting");
                            return;
                        }
                        z80 z80Var3 = z80.a;
                        z80.c("Подложная сеть вернулась на том же system handle (" + string + ") после полной потери. Сразу запускаем background recovery VPN.");
                        portalVpnService.S5(tfVar);
                        return;
                    }
                    if (str != null && !pw0.s0(str) && string != null && !pw0.s0(string) && !string.equals(str) && str2 != null && !pw0.s0(str2) && str2.equals(strU)) {
                        portalVpnService.S = string;
                        portalVpnService.T = strU;
                        portalVpnService.U = false;
                        if (a40.a(f2, "CONNECTING") && (portalVpnService.U || !z5)) {
                            z80 z80Var4 = z80.a;
                            z80.c("Подложная сеть вернулась на том же интерфейсе/SSID (" + str + " -> " + string + ") после полной потери. Возобновляем connect-cycle.");
                            portalVpnService.S4("underlying-change-connecting");
                            return;
                        }
                        if (!a40.a(f2, "CONNECTED") || (!portalVpnService.U && z5)) {
                            z80 z80Var5 = z80.a;
                            z80.c("Подложная сеть сменила только системный handle (" + str + " -> " + string + "), но это тот же интерфейс/SSID. Игнорируем без реконнекта.");
                            return;
                        }
                        z80 z80Var6 = z80.a;
                        z80.c("Подложная сеть вернулась на том же интерфейсе/SSID (" + str + " -> " + string + ") после полной потери. Сразу переносим VPN на вернувшийся underlay.");
                        portalVpnService.S5(tfVar);
                        return;
                    }
                    if (a40.a(f2, "CONNECTING") && str != null && !pw0.s0(str) && z5) {
                        String string3 = network.toString();
                        if (string == null || pw0.s0(string) || !string.equals(str) || (!z2 && string3 != null && !string3.equals(str))) {
                            z80 z80Var7 = z80.a;
                            StringBuilder sb = new StringBuilder("Во время подключения появилась альтернативная подложная сеть (");
                            sb.append(string3);
                            sb.append(" -> ");
                            sb.append(string);
                            sb.append("), но текущая сеть ");
                            c40.q(sb, str, " ещё доступна. Продолжаем текущий цикл без перезапуска.");
                            return;
                        }
                    }
                    if (a40.a(f2, "CONNECTING") && z5 && z && z3 && !z8) {
                        z80 z80Var8 = z80.a;
                        z80.c("Во время подключения система увидела transient cellular подложку (" + str + " -> " + string + "), но рабочий Wi-Fi ещё доступен. Игнорируем смену и продолжаем текущий цикл.");
                        return;
                    }
                    if (string != null && (!a40.a(f2, "CONNECTING") || str == null || pw0.s0(str) || !z5 || string.equals(str))) {
                        portalVpnService.S = string;
                        portalVpnService.T = strU;
                        portalVpnService.U = false;
                    }
                    if (a40.a(f2, "CONNECTING")) {
                        if (string == null || pw0.s0(string)) {
                            portalVpnService.U = true;
                        }
                        if ((str == null || pw0.s0(str)) && string != null && !pw0.s0(string)) {
                            strS2 = gg0.s("Во время подключения определилась подложная сеть (", string, "). Фиксируем её для текущего цикла.");
                        } else if (str != null && !pw0.s0(str) && ((string == null || pw0.s0(string)) && z2)) {
                            strS2 = gg0.s("Во время подключения исчезла подложная сеть (", str, "). Ждём восстановления сети.");
                        } else if (str == null || pw0.s0(str) || !(string == null || pw0.s0(string))) {
                            strS2 = "Во время подключения сменился сетевой интерфейс (" + str + " -> " + string + "). Перезапустим попытки с начала на новой сети.";
                        } else {
                            strS2 = "Во время подключения подложная сеть временно недоступна. Ждём восстановления сети.";
                        }
                        z80 z80Var9 = z80.a;
                        z80.c(strS2);
                        portalVpnService.S4("underlying-change-connecting");
                        return;
                    }
                    if (string == null || pw0.s0(string)) {
                        portalVpnService.U = true;
                    }
                    if ((str == null || pw0.s0(str)) && string != null && !pw0.s0(string)) {
                        strS = gg0.s("Появилась подложная сеть (", string, "). Проверяем, пережил ли VPN смену сети.");
                    } else if (str != null && !pw0.s0(str) && ((string == null || pw0.s0(string)) && z2)) {
                        strS = gg0.s("Подложная сеть исчезла (", str, "). Даём VPN время восстановиться.");
                    } else if (str == null || pw0.s0(str) || !(string == null || pw0.s0(string))) {
                        strS = "Сменился сетевой интерфейс (" + str + " -> " + string + "). Проверяем, сохранился ли рабочий VPN.";
                    } else {
                        strS = "Подложная сеть временно недоступна. Даём VPN время восстановиться.";
                    }
                    z80 z80Var10 = z80.a;
                    z80.c(strS);
                    String str3 = (string == null || pw0.s0(string) || z2) ? "underlying-loss" : "underlying-change";
                    portalVpnService.j4(str3.equals("underlying-loss") ? 16000L : 12000L, str3, str3, str3.equals("underlying-loss") ? 700L : 1000L, str3.equals("underlying-loss") ? "Подложная сеть изменилась неблагоприятно. Запускаем ускоренную проверку и ранний реконнект VPN." : "Подложная сеть сменилась. Запускаем ускоренную проверку рабочего VPN.");
                }
            }
        }
    }

    public static List a4(PortalVpnService portalVpnService, ArrayList arrayList) {
        portalVpnService.getClass();
        if (arrayList.size() <= 720) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        List<qj0> listG0 = ig.G0(arrayList, z11.g(new qh0(portalVpnService, 2), new qh0(portalVpnService, 3), new qh0(portalVpnService, 4), new oc0(10), new oc0(11)));
        for (qj0 qj0Var : listG0) {
            String str = qj0Var.a;
            String str2 = qj0Var.d;
            String strE = gg0.e(str, "[", "]");
            Locale locale = Locale.ROOT;
            String lowerCase = strE.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = qj0Var.c.a.toLowerCase(locale);
            lowerCase2.getClass();
            String str3 = lowerCase + ':' + qj0Var.b;
            if (!xw0.d0(str2, "verified-config") && !xw0.d0(str2, "last-success-exact") && !xw0.d0(str2, "last-success")) {
                Integer num = (Integer) linkedHashMap.get(lowerCase);
                if ((num != null ? num.intValue() : 0) >= 16) {
                    continue;
                } else {
                    Integer num2 = (Integer) linkedHashMap2.get(lowerCase2);
                    if ((num2 != null ? num2.intValue() : 0) >= 10) {
                        continue;
                    } else {
                        Integer num3 = (Integer) linkedHashMap3.get(str3);
                        if ((num3 != null ? num3.intValue() : 0) >= 4) {
                            continue;
                        }
                    }
                }
            }
            arrayList2.add(qj0Var);
            Integer num4 = (Integer) linkedHashMap.get(lowerCase);
            linkedHashMap.put(lowerCase, Integer.valueOf((num4 != null ? num4.intValue() : 0) + 1));
            Integer num5 = (Integer) linkedHashMap2.get(lowerCase2);
            linkedHashMap2.put(lowerCase2, Integer.valueOf((num5 != null ? num5.intValue() : 0) + 1));
            Integer num6 = (Integer) linkedHashMap3.get(str3);
            linkedHashMap3.put(str3, Integer.valueOf((num6 != null ? num6.intValue() : 0) + 1));
            if (arrayList2.size() >= 720) {
                break;
            }
        }
        return !arrayList2.isEmpty() ? arrayList2 : ig.H0(listG0, 720);
    }

    public static final void a5(LinkedHashMap linkedHashMap, qj0 qj0Var) {
        String lowerCase = pw0.L0(qj0Var.a).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Integer num = (Integer) linkedHashMap.get(lowerCase);
        linkedHashMap.put(lowerCase, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public static int a6(int i) {
        int iIndexOf = c6().indexOf(Integer.valueOf(i));
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        int iIndexOf2 = Z5().indexOf(Integer.valueOf(i));
        if (iIndexOf2 >= 0) {
            return iIndexOf2 + 40;
        }
        int iIndexOf3 = b3().indexOf(Integer.valueOf(i));
        return iIndexOf3 >= 0 ? iIndexOf3 + 90 : i + 200;
    }

    public static final int b(List list, qj0 qj0Var) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (xw0.d0((String) it.next(), qj0Var.c.a)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return i;
        }
        return Integer.MAX_VALUE;
    }

    public static String b0(qj0 qj0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("HOST=" + qj0Var.a);
        sb.append('\n');
        sb.append("PORT=" + qj0Var.b);
        sb.append('\n');
        ck0 ck0Var = qj0Var.c;
        String upperCase = ck0Var.b.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        sb.append("PROTOCOL=".concat(upperCase));
        sb.append('\n');
        sb.append("STRATEGY=" + ck0Var.a);
        sb.append('\n');
        sb.append("SOURCE=" + qj0Var.d);
        sb.append('\n');
        String strO3 = o3(qj0Var.g);
        if (!pw0.s0(strO3)) {
            sb.append("PREFERRED_SNI=".concat(strO3));
            sb.append('\n');
        }
        return pw0.L0(sb.toString()).toString();
    }

    public static List b3() {
        return jg.c0(500, 1701, 8443, 443, 4500, 4443, 8095);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double b6(defpackage.kk0 r9) {
        /*
            int r0 = r9.i
            r1 = 0
            if (r0 <= 0) goto Lc
            int r3 = r9.j
            double r3 = (double) r3
            double r5 = (double) r0
            double r3 = r3 / r5
            goto Ld
        Lc:
            r3 = r1
        Ld:
            java.lang.String r0 = r9.f
            int r5 = r0.hashCode()
            r6 = -1867169789(0xffffffff90b54003, float:-7.149054E-29)
            if (r5 == r6) goto L3b
            r6 = -5995756(0xffffffffffa48314, float:NaN)
            if (r5 == r6) goto L2f
            r6 = 70679543(0x4367bf7, float:2.1450919E-36)
            if (r5 == r6) goto L23
            goto L46
        L23:
            java.lang.String r5 = "handshake"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L2c
            goto L46
        L2c:
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            goto L48
        L2f:
            java.lang.String r5 = "unstable"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L38
            goto L46
        L38:
            r5 = 4622945017495814144(0x4028000000000000, double:12.0)
            goto L48
        L3b:
            java.lang.String r5 = "success"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L46
            r5 = 4629137466983448576(0x403e000000000000, double:30.0)
            goto L48
        L46:
            r5 = -4597612269591855104(0xc032000000000000, double:-18.0)
        L48:
            double r7 = r9.k
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 <= 0) goto L59
            r0 = 4625759767262920704(0x4032000000000000, double:18.0)
            double r7 = r7 / r0
            r0 = 4635329916471083008(0x4054000000000000, double:80.0)
            int r9 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r9 <= 0) goto L5e
            r7 = r0
            goto L5e
        L59:
            r7 = 4634626229029306368(0x4051800000000000, double:70.0)
        L5e:
            r0 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r3 = r3 * r0
            double r3 = r3 + r5
            double r3 = r3 - r7
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.b6(kk0):double");
    }

    public static final int c(List list, qj0 qj0Var) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((Number) it.next()).intValue() == qj0Var.b) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return i;
        }
        return Integer.MAX_VALUE;
    }

    public static String c3(String str) {
        Object rq0Var;
        if (pw0.s0(str)) {
            return "";
        }
        try {
            rq0Var = new JSONObject(str).optString("private_key");
            if (rq0Var == null) {
                rq0Var = "";
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        return (String) (rq0Var instanceof rq0 ? "" : rq0Var);
    }

    public static ek0 c4(ek0 ek0Var, ek0 ek0Var2) {
        long j = ek0Var.a;
        long j2 = ek0Var.b - ek0Var2.b;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = ek0Var.c - ek0Var2.c;
        return new ek0(j, j2, j3 >= 0 ? j3 : 0L);
    }

    public static List c5(List list, tf tfVar, boolean z) {
        Object next;
        if (z && list.size() > 10) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            String string = pw0.L0(tfVar.w0()).toString();
            if (!pw0.s0(string)) {
                linkedHashSet.add(string);
            }
            og.i0(jg.c0("warp-awg-exact", "warp-awg-v2", "warp-awg", "warp-awg-lite", "warp-awg-max", "warp-v1", "warp-v2", "warp-v3"), linkedHashSet);
            ArrayList arrayList = new ArrayList();
            for (String str : linkedHashSet) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (xw0.d0(((ck0) next).a, str)) {
                        break;
                    }
                }
                ck0 ck0Var = (ck0) next;
                if (ck0Var != null && !arrayList.contains(ck0Var)) {
                    arrayList.add(ck0Var);
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ck0 ck0Var2 = (ck0) it2.next();
                if (arrayList.size() < 10 && i3(ck0Var2).equals("awg") && !arrayList.contains(ck0Var2)) {
                    arrayList.add(ck0Var2);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    public static List c6() {
        return jg.c0(988, 942, 934, 880, 878, 894, 908, 500, 4500, 1701, 2408, 1002);
    }

    public static final int d(ConnectivityManager connectivityManager, Network network, PortalVpnService portalVpnService) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
            return Integer.MIN_VALUE;
        }
        int i = portalVpnService.T2(connectivityManager, network) ? 1000 : 0;
        if (networkCapabilities.hasCapability(16)) {
            i += 200;
        }
        if (networkCapabilities.hasCapability(12)) {
            i += 50;
        }
        return !Y1(connectivityManager, network).isEmpty() ? i + 100 : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if ((r8 != null ? r8.intValue() : 0) >= 3) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean d0(java.util.LinkedHashSet r4, java.util.LinkedHashMap r5, java.util.LinkedHashMap r6, defpackage.qj0 r7, boolean r8) {
        /*
            boolean r0 = r4.contains(r7)
            r1 = 0
            if (r0 == 0) goto L8
            goto L4b
        L8:
            java.lang.String r0 = r7.a
            java.lang.String r2 = "["
            java.lang.String r3 = "]"
            java.lang.String r0 = defpackage.gg0.e(r0, r2, r3)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r2)
            r0.getClass()
            ck0 r3 = r7.c
            java.lang.String r3 = r3.a
            java.lang.String r2 = r3.toLowerCase(r2)
            r2.getClass()
            if (r8 != 0) goto L4c
            java.lang.Object r8 = r5.get(r0)
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto L35
            int r8 = r8.intValue()
            goto L36
        L35:
            r8 = r1
        L36:
            r0 = 4
            if (r8 < r0) goto L3a
            goto L4b
        L3a:
            java.lang.Object r8 = r6.get(r2)
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto L47
            int r8 = r8.intValue()
            goto L48
        L47:
            r8 = r1
        L48:
            r0 = 3
            if (r8 < r0) goto L4c
        L4b:
            return r1
        L4c:
            r4.add(r7)
            e0(r5, r6, r7)
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.d0(java.util.LinkedHashSet, java.util.LinkedHashMap, java.util.LinkedHashMap, qj0, boolean):boolean");
    }

    public static String d3(ck0 ck0Var, String str, int i) {
        return ck0Var.a + '|' + pw0.L0(str).toString() + '|' + i;
    }

    public static Network d5(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        Object next = null;
        if (connectivityManager == null) {
            return null;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null && Q2(connectivityManager, activeNetwork) && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(1)) {
            return activeNetwork;
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        ArrayList arrayList = new ArrayList();
        for (Network network : allNetworks) {
            if (Q2(connectivityManager, network)) {
                arrayList.add(network);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Network network2 = (Network) next;
                network2.getClass();
                int iE5 = e5(connectivityManager, activeNetwork, network2);
                do {
                    Object next2 = it.next();
                    Network network3 = (Network) next2;
                    network3.getClass();
                    int iE52 = e5(connectivityManager, activeNetwork, network3);
                    if (iE5 < iE52) {
                        next = next2;
                        iE5 = iE52;
                    }
                } while (it.hasNext());
            }
        }
        return (Network) next;
    }

    public static final boolean e(PortalVpnService portalVpnService, tf tfVar, qj0 qj0Var, long j) {
        if (!a40.a(qj0Var.c.b, "masque")) {
            return false;
        }
        ck0 ck0Var = qj0Var.c;
        return tfVar.v2(ck0Var.b, ck0Var.a, qj0Var.a, qj0Var.b, null, j);
    }

    public static final void e0(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, qj0 qj0Var) {
        String strE = gg0.e(qj0Var.a, "[", "]");
        Locale locale = Locale.ROOT;
        String lowerCase = strE.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = qj0Var.c.a.toLowerCase(locale);
        lowerCase2.getClass();
        Integer num = (Integer) linkedHashMap.get(lowerCase);
        linkedHashMap.put(lowerCase, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        Integer num2 = (Integer) linkedHashMap2.get(lowerCase2);
        linkedHashMap2.put(lowerCase2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
    }

    public static int e1(String str) {
        String lowerCase = pw0.L0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1483575746:
                return !lowerCase.equals("awg-fallback") ? 10 : 4;
            case -938285885:
                return !lowerCase.equals("random") ? 10 : 8;
            case -500460895:
                return !lowerCase.equals("known-anycast") ? 10 : 5;
            case 96794:
                return !lowerCase.equals("api") ? 10 : 3;
            case 3524221:
                return !lowerCase.equals("scan") ? 10 : 7;
            case 492088144:
                return !lowerCase.equals("neighbor-anycast") ? 10 : 6;
            case 516898440:
                return !lowerCase.equals("fallback-scan") ? 10 : 7;
            case 761243362:
                return !lowerCase.equals("fallback") ? 10 : 9;
            case 853611966:
                return !lowerCase.equals("last-success-exact") ? 10 : 1;
            case 856129335:
                return !lowerCase.equals("masque-scan-tcp443") ? 10 : 8;
            case 1009549899:
                return !lowerCase.equals("api-resolved") ? 10 : 3;
            case 1184438376:
                return !lowerCase.equals("masque-scan") ? 10 : 7;
            case 1759756236:
                return !lowerCase.equals("last-success") ? 10 : 2;
            case 2042961383:
                return !lowerCase.equals("verified-config") ? 10 : 0;
            default:
                return 10;
        }
    }

    public static boolean e2(String str) {
        Pattern patternCompile = Pattern.compile("(?im)^(Jc|Jmin|Jmax|S[1-4]|H[1-4]|I[1-5])\\s*=");
        patternCompile.getClass();
        str.getClass();
        return patternCompile.matcher(str).find();
    }

    public static final int e5(ConnectivityManager connectivityManager, Network network, Network network2) {
        NetworkCapabilities networkCapabilities;
        if (!Q2(connectivityManager, network2) || (networkCapabilities = connectivityManager.getNetworkCapabilities(network2)) == null) {
            return Integer.MIN_VALUE;
        }
        boolean zHasTransport = networkCapabilities.hasTransport(1);
        boolean zHasTransport2 = networkCapabilities.hasTransport(0);
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        boolean zEquals = network2.equals(network);
        int i = zHasTransport ? 300 : 0;
        if (zHasCapability) {
            i += 140;
        }
        if (zEquals) {
            i += zHasTransport ? 80 : 20;
        }
        return (!zHasTransport2 || zHasTransport) ? i : i + 30;
    }

    public static final void f(PortalVpnService portalVpnService, String str) {
        portalVpnService.getClass();
        z80 z80Var = z80.a;
        z80.c(str);
        if (O2(str)) {
            portalVpnService.s3("Opera proxy", str);
        }
        if (J2(str)) {
            portalVpnService.r3(str);
        }
    }

    public static String f0(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        String string = pw0.L0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append('|');
        String lowerCase2 = pw0.y0(pw0.x0(pw0.L0(str2).toString(), "["), "]").toLowerCase(locale);
        lowerCase2.getClass();
        sb.append(lowerCase2);
        sb.append('|');
        sb.append(i);
        return sb.toString();
    }

    public static boolean f2(PortalVpnService portalVpnService, ek0 ek0Var, ek0 ek0Var2, long j) {
        portalVpnService.getClass();
        long j2 = ek0Var.a;
        if (j2 > 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - j2;
            if (0 <= jCurrentTimeMillis && jCurrentTimeMillis <= 180) {
                boolean z = j2 > ek0Var2.a;
                boolean z2 = j2 >= j - 1;
                if (z || z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int g(PortalVpnService portalVpnService, int i) {
        if (i == 443) {
            return 6;
        }
        if (i == 500) {
            return 5;
        }
        if (i == 1701) {
            return 3;
        }
        if (i == 4443) {
            return 2;
        }
        if (i == 4500) {
            return 4;
        }
        if (i != 8095) {
            return i != 8443 ? 7 : 1;
        }
        return 0;
    }

    public static final void g0(ArrayList arrayList, LinkedHashSet linkedHashSet, String str) {
        Object obj;
        String string;
        String strY0 = (str == null || (string = pw0.L0(str).toString()) == null) ? null : pw0.y0(pw0.x0(string, "["), "]");
        if (strY0 == null) {
            strY0 = "";
        }
        if (pw0.s0(strY0)) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (xw0.d0(((qj0) obj).a, strY0)) {
                break;
            }
        }
        qj0 qj0Var = (qj0) obj;
        String str2 = qj0Var != null ? qj0Var.a : null;
        if (str2 != null) {
            strY0 = str2;
        }
        linkedHashSet.add(strY0);
    }

    public static boolean g2(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = pw0.u0(str).iterator();
        String strJ = "";
        String str2 = null;
        String str3 = null;
        while (true) {
            s60 s60Var = (s60) it;
            if (!s60Var.hasNext()) {
                break;
            }
            String string = pw0.L0((String) s60Var.next()).toString();
            if (!pw0.s0(string)) {
                if (xw0.j0(string, "[", false) && xw0.c0(string, "]", false)) {
                    String string2 = pw0.L0(pw0.y0(pw0.x0(string, "["), "]")).toString();
                    Locale locale = Locale.US;
                    strJ = gg0.j(locale, string2, locale);
                } else if (pw0.m0(string, '=')) {
                    String strC = gg0.c(string, '=');
                    Locale locale2 = Locale.US;
                    String strJ2 = gg0.j(locale2, strC, locale2);
                    String string3 = pw0.L0(pw0.D0(string, '=', string)).toString();
                    if (strJ.equals("interface")) {
                        if (strJ2.equals("privatekey")) {
                            str2 = !pw0.s0(string3) ? string3 : null;
                        } else if (strJ2.equals("address")) {
                            og.i0(z3(string3), arrayList);
                        }
                    } else if (strJ.equals("peer") && strJ2.equals("publickey")) {
                        str3 = !pw0.s0(string3) ? string3 : null;
                    }
                }
            }
        }
        return (str2 == null || !(pw0.s0(str2) ^ true) || ig.M0(ig.O0(arrayList)).isEmpty() || str3 == null || !(pw0.s0(str3) ^ true)) ? false : true;
    }

    public static final long h(PortalVpnService portalVpnService) {
        boolean zIsInteractive = true;
        try {
            PowerManager powerManager = (PowerManager) portalVpnService.getSystemService(PowerManager.class);
            if (powerManager != null) {
                zIsInteractive = powerManager.isInteractive();
            }
        } catch (Exception unused) {
        }
        String str = f2;
        if (!a40.a(str, "CONNECTED")) {
            return a40.a(str, "CONNECTING") ? zIsInteractive ? 3200L : 3800L : zIsInteractive ? 9000L : 12000L;
        }
        if (portalVpnService.y1) {
            return 1500L;
        }
        return zIsInteractive ? 4500L : 4000L;
    }

    public static final void h0(List list, LinkedHashSet linkedHashSet, String str) {
        Object next;
        if (str == null || pw0.s0(str)) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (xw0.d0((String) next, str)) {
                    break;
                }
            }
        }
        String str2 = (String) next;
        if (str2 != null) {
            linkedHashSet.add(str2);
        }
    }

    public static void h1(List list, ArrayList arrayList, cz czVar) {
        Object next;
        Iterator it = list.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            qj0 qj0Var = (qj0) next;
            if (((Boolean) czVar.h(qj0Var)).booleanValue() && !arrayList.contains(qj0Var)) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        qj0 qj0Var2 = (qj0) obj;
                        if (qj0Var2.b != qj0Var.b || !xw0.d0(qj0Var2.a, qj0Var.a)) {
                        }
                    }
                    break loop0;
                }
                break;
            }
        }
        qj0 qj0Var3 = (qj0) next;
        if (qj0Var3 != null) {
            arrayList.add(qj0Var3);
        }
    }

    public static boolean h2() throws IOException {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress("2606:4700:4700::1111", 443), 1500);
                boolean zIsConnected = socket.isConnected();
                socket.close();
                return zIsConnected;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static List h3(PortalVpnService portalVpnService, tf tfVar) {
        portalVpnService.getClass();
        List listT = au.d;
        if (tfVar.p2() && !tfVar.e2()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            List list = portalVpnService.K;
            if (list == null || jElapsedRealtime - portalVpnService.L >= 3000) {
                vm0 vm0Var = new vm0(portalVpnService);
                sm0 sm0VarC = vm0Var.c();
                if (sm0VarC != null) {
                    listT = c.T(c.J(tfVar.X0(), vm0Var.f(vm0Var.b)), sm0VarC.a(), tfVar.X0());
                }
                portalVpnService.K = listT;
                portalVpnService.L = jElapsedRealtime;
            } else {
                listT = list;
            }
        }
        ArrayList arrayListC0 = ig.C0(ig.C0(ig.C0(listT, portalVpnService.U1(tfVar)), tfVar.G1(null)), tfVar.D1(null));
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
        return portalVpnService.d6(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(com.kiberportal.lite.PortalVpnService r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.i(com.kiberportal.lite.PortalVpnService):void");
    }

    public static final w60 i1(String... strArr) {
        u60 u60Var;
        w60 w60VarG = sn0.g();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            String string = str != null ? pw0.L0(str).toString() : null;
            if (string == null) {
                string = "";
            }
            if (!pw0.s0(string)) {
                if (w60VarG.isEmpty()) {
                    w60VarG.add(string);
                    break;
                }
                ListIterator listIterator = w60VarG.listIterator(0);
                do {
                    u60Var = (u60) listIterator;
                    if (!u60Var.hasNext()) {
                        w60VarG.add(string);
                        break;
                        break;
                    }
                } while (!xw0.d0((String) u60Var.next(), string));
            }
        }
        return sn0.d(w60VarG);
    }

    public static boolean i2(PortalVpnService portalVpnService, tf tfVar) {
        v11 v11VarV1 = tfVar.v1();
        if (v11VarV1 != null) {
            String string = pw0.L0(v11VarV1.d).toString();
            Locale locale = Locale.ROOT;
            locale.getClass();
            String upperCase = string.toUpperCase(locale);
            upperCase.getClass();
            if (xw0.j0(upperCase, "WARP", false) && (!pw0.s0(v11VarV1.a) || !pw0.s0(v11VarV1.b))) {
                long j = v11VarV1.f;
                if (j > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if ((jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L) <= 6000) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String i3(ck0 ck0Var) {
        String lowerCase = ck0Var.a.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return a40.a(ck0Var.b, "masque") ? pw0.l0(lowerCase, "consumer", false) ? "masque-consumer" : pw0.l0(lowerCase, "zt", false) ? "masque-zt" : "masque" : (xw0.j0(lowerCase, "warp-awg", false) || xw0.j0(lowerCase, "warp-v", false)) ? "awg" : lowerCase.equals("reserved-only") ? "reserved" : lowerCase.equals("plain") ? "plain" : lowerCase;
    }

    public static final void j(PortalVpnService portalVpnService) {
        tf tfVar = new tf(portalVpnService);
        String strD1 = tfVar.d1();
        if (a40.a(f2, "CONNECTED") || a40.a(f2, "CONNECTING")) {
            strD1 = f2;
        } else if (!strD1.equals("CONNECTED") && !strD1.equals("CONNECTING")) {
            strD1 = "STOPPED";
        }
        if (a40.a(strD1, "STOPPED")) {
            portalVpnService.q0();
        } else {
            portalVpnService.Q4(tfVar, strD1);
        }
    }

    public static final w60 j1(Integer... numArr) {
        w60 w60VarG = sn0.g();
        for (Integer num : numArr) {
            if (num != null && !w60VarG.contains(num)) {
                w60VarG.add(num);
            }
        }
        return sn0.d(w60VarG);
    }

    public static boolean j2(PortalVpnService portalVpnService) {
        long j = portalVpnService.D2() ? 60000L : 90000L;
        if (!portalVpnService.K0()) {
            return false;
        }
        long j2 = portalVpnService.c0;
        return j2 > 0 && SystemClock.elapsedRealtime() - j2 <= j;
    }

    public static int j3(Network network) {
        String string = network.toString();
        string.getClass();
        Integer numA0 = ww0.a0(string, 10);
        if (numA0 != null) {
            return numA0.intValue();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020f  */
    /* JADX WARN: Type inference failed for: r11v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(com.kiberportal.lite.PortalVpnService r49) {
        /*
            Method dump skipped, instructions count: 2217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.k(com.kiberportal.lite.PortalVpnService):void");
    }

    public static final void k0(LinkedHashSet linkedHashSet, PortalVpnService portalVpnService, List list) {
        Iterator it = ig.H0(ig.G0(list, z11.g(new xh0(portalVpnService, 19), new xh0(portalVpnService, 20), new xh0(portalVpnService, 21), new xh0(22), new xh0(23))), 4).iterator();
        while (it.hasNext()) {
            linkedHashSet.add((qj0) it.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1272:0x0e25, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x0581 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1174:0x0a08 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x06ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r6v73 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r6v76 */
    /* JADX WARN: Type inference failed for: r6v77, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v78, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List k1(defpackage.w60 r37, java.util.List r38, boolean r39, com.kiberportal.lite.PortalVpnService r40, java.util.ArrayList r41, defpackage.w60 r42, int r43, defpackage.tf r44, defpackage.w60 r45, java.util.ArrayList r46, boolean r47, java.util.ArrayList r48, java.util.ArrayList r49) {
        /*
            Method dump skipped, instructions count: 5290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.k1(w60, java.util.List, boolean, com.kiberportal.lite.PortalVpnService, java.util.ArrayList, w60, int, tf, w60, java.util.ArrayList, boolean, java.util.ArrayList, java.util.ArrayList):java.util.List");
    }

    public static String k3(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            return null;
        }
        return pw0.y0(pw0.x0((String) x3(string).d, "["), "]");
    }

    public static ug0 l0(String str, ArrayList arrayList, cz czVar, cz czVar2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Object objH = czVar2.h(obj);
            Object arrayList2 = linkedHashMap.get(objH);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(objH, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            Double dValueOf = null;
            Double dValueOf2 = null;
            if (!it.hasNext()) {
                break;
            }
            List list = (List) it.next();
            ArrayList arrayList4 = new ArrayList(kg.h0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList4.add(czVar.h(it2.next()));
            }
            if (ig.M0(ig.O0(arrayList4)).size() >= 2) {
                ArrayList arrayList5 = new ArrayList(kg.h0(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(Double.valueOf(b6((kk0) it3.next())));
                }
                Iterator it4 = arrayList5.iterator();
                if (it4.hasNext()) {
                    double dDoubleValue = ((Number) it4.next()).doubleValue();
                    while (it4.hasNext()) {
                        dDoubleValue = Math.max(dDoubleValue, ((Number) it4.next()).doubleValue());
                    }
                    dValueOf = Double.valueOf(dDoubleValue);
                }
                double dDoubleValue2 = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
                Double dA0 = ig.A0(arrayList5);
                dValueOf2 = Double.valueOf(dDoubleValue2 - (dA0 != null ? dA0.doubleValue() : 0.0d));
            }
            if (dValueOf2 != null) {
                arrayList3.add(dValueOf2);
            }
        }
        if (arrayList3.isEmpty()) {
            return new ug0(str.concat(": данных недостаточно"), Double.valueOf(0.0d));
        }
        double dN0 = ig.n0(arrayList3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Object objH2 = czVar.h(obj2);
            Object arrayList6 = linkedHashMap2.get(objH2);
            if (arrayList6 == null) {
                arrayList6 = new ArrayList();
                linkedHashMap2.put(objH2, arrayList6);
            }
            ((List) arrayList6).add(obj2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(na0.U(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Object key = entry.getKey();
            List list2 = (List) entry.getValue();
            ArrayList arrayList7 = new ArrayList(kg.h0(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList7.add(Double.valueOf(b6((kk0) it5.next())));
            }
            linkedHashMap3.put(key, Double.valueOf(ig.n0(arrayList7)));
        }
        int size3 = linkedHashMap3.size();
        Iterable iterableZ = au.d;
        if (size3 != 0) {
            Iterator it6 = linkedHashMap3.entrySet().iterator();
            if (it6.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it6.next();
                if (it6.hasNext()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap3.size());
                    arrayList8.add(new ug0(entry2.getKey(), entry2.getValue()));
                    do {
                        Map.Entry entry3 = (Map.Entry) it6.next();
                        arrayList8.add(new ug0(entry3.getKey(), entry3.getValue()));
                    } while (it6.hasNext());
                    iterableZ = arrayList8;
                } else {
                    iterableZ = sn0.z(new ug0(entry2.getKey(), entry2.getValue()));
                }
            }
        }
        List listG0 = ig.G0(iterableZ, new c4(21));
        ug0 ug0Var = (ug0) ig.t0(listG0);
        String str2 = ug0Var != null ? ((String) ug0Var.d) + '=' + String.format("%.1f", Arrays.copyOf(new Object[]{ug0Var.e}, 1)) : null;
        if (str2 == null) {
            str2 = "";
        }
        ug0 ug0Var2 = (ug0) (listG0.isEmpty() ? null : listG0.get(listG0.size() - 1));
        String str3 = ug0Var2 != null ? ((String) ug0Var2.d) + '=' + String.format("%.1f", Arrays.copyOf(new Object[]{ug0Var2.e}, 1)) : null;
        String str4 = str3 != null ? str3 : "";
        StringBuilder sbO = c40.o(str, ": spread=");
        sbO.append(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dN0)}, 1)));
        sbO.append(", worst=");
        sbO.append(str2);
        sbO.append(", best=");
        sbO.append(str4);
        return new ug0(sbO.toString(), Double.valueOf(dN0));
    }

    public static final void l1(ArrayList arrayList, qj0 qj0Var) {
        if (qj0Var == null || arrayList.contains(qj0Var)) {
            return;
        }
        arrayList.add(qj0Var);
    }

    public static boolean l2(PortalVpnService portalVpnService) {
        portalVpnService.getClass();
        return portalVpnService.k2(portalVpnService.L0 > SystemClock.elapsedRealtime() ? 4500L : portalVpnService.D2() ? 12000L : 7500L);
    }

    public static String l3(String str) {
        return pw0.y0(pw0.y0(pw0.L0(str).toString(), "-mask"), "-nova-mask");
    }

    public static /* synthetic */ boolean l5(PortalVpnService portalVpnService, String str) {
        return portalVpnService.k5(new tf(portalVpnService), str);
    }

    public static pq0 m0(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8) {
        if (pw0.s0(str2) || pw0.s0(str3) || pw0.s0(str4) || pw0.s0(str5) || pw0.s0(str6)) {
            return null;
        }
        return new pq0("warp", str, str2, str3, str4, str5, str6, str7, (1 > i || i >= 65536) ? null : Integer.valueOf(i), pw0.s0(str8) ? "MASQUE" : str8);
    }

    public static final List m1(int i) {
        if (i != 443) {
            if (i == 500) {
                return jg.c0("MASQUE-ZT", "MASQUE-CONSUMER");
            }
            if (i == 1701) {
                return jg.c0("MASQUE-ZT", "MASQUE-CONSUMER");
            }
            if (i != 4443) {
                if (i == 4500) {
                    return jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
                }
                if (i != 8095 && i != 8443) {
                    return jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
                }
            }
        }
        return jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
    }

    public static boolean m2(ConnectivityManager connectivityManager, Network network, PortalVpnService portalVpnService) {
        if (!portalVpnService.k2(portalVpnService.L0 > SystemClock.elapsedRealtime() ? 4500L : portalVpnService.D2() ? 12000L : 7500L)) {
            return false;
        }
        String strU = U(connectivityManager, network);
        if (strU == null) {
            strU = "";
        }
        String str = portalVpnService.C0;
        if (str == null) {
            str = "";
        }
        if (!pw0.s0(strU) && !pw0.s0(str)) {
            return strU.equals(str);
        }
        String strS = S(connectivityManager, network);
        if (strS == null) {
            strS = "";
        }
        String str2 = portalVpnService.D0;
        String str3 = str2 != null ? str2 : "";
        return (pw0.s0(strS) || pw0.s0(str3) || !strS.equals(str3)) ? false : true;
    }

    public static String m3(String str, String str2) {
        String strN3 = n3(str2);
        String string = pw0.L0(str).toString();
        if (string == null) {
            string = "";
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return pw0.s0(lowerCase) ? (strN3 == null || pw0.s0(strN3)) ? "warp-awg" : "reserved-only" : (lowerCase.equals("masque") || lowerCase.equals("warp-plus") || lowerCase.equals("quic-handshake") || xw0.j0(lowerCase, "quic-", false) || pw0.l0(lowerCase, "obfs", false) || xw0.j0(lowerCase, "warp-r", false) || pw0.l0(lowerCase, "trick", false)) ? "warp-awg" : lowerCase.equals("plain-wireguard") ? (strN3 == null || pw0.s0(strN3)) ? "warp-awg-lite" : "reserved-only" : lowerCase.equals("handshake-reserved") ? "reserved-only" : qs0.V("warp-awg-exact", "warp-awg-v2", "warp-awg", "warp-awg-lite", "warp-v1", "warp-v2", "warp-v3", "reserved-only").contains(lowerCase) ? lowerCase : (strN3 == null || pw0.s0(strN3)) ? "warp-awg" : "reserved-only";
    }

    public static pq0 n0(tf tfVar, String str) {
        g71 g71VarB2 = tfVar.B2();
        if (g71VarB2 == null) {
            return null;
        }
        String str2 = g71VarB2.a;
        String str3 = g71VarB2.c;
        String str4 = g71VarB2.d;
        String str5 = g71VarB2.e;
        String str6 = g71VarB2.f;
        String str7 = g71VarB2.g;
        int iX0 = tfVar.x0();
        return new pq0("warp", str, str2, str3, str4, str5, str6, str7, (1 > iX0 || iX0 >= 65536) ? null : Integer.valueOf(iX0), tfVar.y0());
    }

    public static final void n1(ArrayList arrayList, boolean z, boolean z2, int i, List list, String str) {
        int iNextIndex;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (xw0.d0(((qj0) obj).c.a, str)) {
                    return;
                }
            }
        }
        List listC0 = str.equalsIgnoreCase("MASQUE-ZT") ? z ? jg.c0(1701, 500, 4500, 443, 4443, 8443, 8095) : z2 ? jg.c0(1701, 4500, 443, 4443, 500, 8443, 8095) : jg.c0(4443, 443, 1701, 500, 4500, 8443, 8095) : jg.c0(500, 1701, 4500, 4443, 443, 8443, 8095);
        qj0 qj0VarO1 = o1(listC0, list, str, "last-success-exact");
        if (qj0VarO1 == null && (qj0VarO1 = o1(listC0, list, str, "last-success")) == null && (qj0VarO1 = o1(listC0, list, str, "verified-config")) == null) {
            qj0VarO1 = o1(listC0, list, str, null);
        }
        if (qj0VarO1 == null || arrayList.contains(qj0VarO1)) {
            return;
        }
        if (arrayList.size() >= i) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                qj0 qj0Var = (qj0) listIterator.previous();
                ck0 ck0Var = qj0Var.c;
                String str2 = qj0Var.d;
                if (!xw0.d0(ck0Var.a, str) && !xw0.d0(str2, "last-success-exact") && !K2(str2)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex >= 0) {
            }
        }
        arrayList.add(ym.m(1, 0, arrayList.size()), qj0VarO1);
    }

    public static boolean n2(PortalVpnService portalVpnService) {
        long j = portalVpnService.F0;
        return j > 0 && SystemClock.elapsedRealtime() - j <= 18000;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String n3(java.lang.String r9) {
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
            goto Lc4
        L19:
            java.lang.String r1 = "null"
            boolean r1 = r9.equalsIgnoreCase(r1)
            if (r1 != 0) goto Lc4
            java.lang.String r1 = "none"
            boolean r1 = r9.equalsIgnoreCase(r1)
            if (r1 != 0) goto Lc4
            java.lang.String r1 = "<none>"
            boolean r1 = r9.equalsIgnoreCase(r1)
            if (r1 == 0) goto L33
            goto Lc4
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
            if (r1 != r5) goto Lc3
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
            if (r2 == 0) goto Lc3
            goto La7
        Lb4:
            fi0 r9 = new fi0
            r0 = 28
            r9.<init>(r0)
            r0 = 30
            java.lang.String r2 = ","
            java.lang.String r9 = defpackage.ig.x0(r1, r2, r9, r0)
        Lc3:
            return r9
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.n3(java.lang.String):java.lang.String");
    }

    public static final void n5(PortalVpnService portalVpnService, String str) {
        boolean z;
        synchronized (portalVpnService.k0) {
            z = portalVpnService.n0;
            portalVpnService.l0 = null;
            portalVpnService.m0 = 0L;
            portalVpnService.n0 = false;
        }
        if (z) {
            z80 z80Var = z80.a;
            gg0.o("Сбрасываем режим restricted-mobile: ", str, ". Для обычного Wi-Fi возвращаем WARP к немаскированному первичному профилю.");
        }
    }

    public static final qj0 o1(List list, List list2, String str, String str2) {
        qj0 qj0Var;
        Iterator it = list.iterator();
        do {
            Object obj = null;
            if (!it.hasNext()) {
                for (Object obj2 : list2) {
                    qj0 qj0Var2 = (qj0) obj2;
                    if (xw0.d0(qj0Var2.c.a, str) && (str2 == null || xw0.d0(qj0Var2.d, str2))) {
                        obj = obj2;
                        break;
                    }
                }
                return (qj0) obj;
            }
            int iIntValue = ((Number) it.next()).intValue();
            for (Object obj3 : list2) {
                qj0 qj0Var3 = (qj0) obj3;
                if (xw0.d0(qj0Var3.c.a, str) && qj0Var3.b == iIntValue && (str2 == null || xw0.d0(qj0Var3.d, str2))) {
                    obj = obj3;
                    break;
                }
            }
            qj0Var = (qj0) obj;
        } while (qj0Var == null);
        return qj0Var;
    }

    public static String o3(String str) {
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

    public static final boolean p1(ArrayList arrayList, qj0 qj0Var) {
        Object obj;
        String str = qj0Var.d;
        int i = qj0Var.b;
        if (xw0.d0(str, "bundled-seed") && qs0.V(4443, 8443).contains(Integer.valueOf(i))) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
                m81 m81Var = (m81) obj;
                if (xw0.d0(m81Var.c, qj0Var.c.a) && xw0.d0(m81Var.d, qj0Var.a) && m81Var.e == i) {
                    break;
                }
            }
            m81 m81Var2 = (m81) obj;
            if (m81Var2 != null && m81Var2.l >= 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0184 A[LOOP:2: B:67:0x012f->B:85:0x0184, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean p2(android.net.Network r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.p2(android.net.Network, int, boolean):boolean");
    }

    public static String p3(String str) {
        String lowerCase;
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return (a40.a(lowerCase, "last-success-exact") || a40.a(lowerCase, "last-success") || str == null || pw0.s0(str)) ? "verified-config" : str;
    }

    public static void p4(List list, LinkedHashSet linkedHashSet, tf tfVar) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            oj0 oj0Var = (oj0) it.next();
            if (linkedHashSet.contains(oj0Var.b)) {
                i++;
                z80 z80Var = z80.a;
                StringBuilder sb = new StringBuilder("Адаптация I1: ");
                sb.append(oj0Var.c);
                sb.append(':');
                sb.append(oj0Var.d);
                sb.append(" прошёл data-plane с именем ");
                c40.q(sb, oj0Var.e, " — закрепляем.");
            } else {
                tfVar.o4(oj0Var.a, oj0Var.f);
                i2++;
            }
        }
        z80 z80Var2 = z80.a;
        z80.c("Адаптация I1: закреплено " + i + ", снято " + i2 + " из " + list.size() + ". Остаётся только то, что подтвердилось трафиком.");
    }

    public static final boolean q1(qj0 qj0Var) {
        String str = qj0Var.d;
        return xw0.d0(str, "last-success-exact") || xw0.d0(str, "last-success") || xw0.d0(str, "verified-config");
    }

    public static boolean q2(int i, int i2) throws IOException {
        try {
            Socket socketV3 = v3(i, 80, i2, "1.1.1.1");
            if (socketV3 != null) {
                try {
                    OutputStream outputStream = socketV3.getOutputStream();
                    byte[] bytes = "GET http://1.1.1.1/ HTTP/1.1\r\nHost: 1.1.1.1\r\nConnection: close\r\n\r\n".getBytes(rd.b);
                    bytes.getClass();
                    outputStream.write(bytes);
                    outputStream.flush();
                    InputStream inputStream = socketV3.getInputStream();
                    inputStream.getClass();
                    String line = new BufferedReader(new InputStreamReader(inputStream, rd.a), 8192).readLine();
                    if (line == null) {
                        line = "";
                    }
                    boolean zL0 = pw0.l0(line, "200", false);
                    socketV3.close();
                    return zL0;
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final String r1(qj0 qj0Var) {
        StringBuilder sb = new StringBuilder();
        String str = qj0Var.c.a;
        Locale locale = Locale.ROOT;
        c40.p(str, locale, sb, ':');
        String lowerCase = pw0.L0(qj0Var.a).toString().toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append(':');
        sb.append(qj0Var.b);
        return sb.toString();
    }

    public static boolean r5() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String string = pw0.L0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        String str2 = Build.BRAND;
        String lowerCase2 = pw0.L0(str2 != null ? str2 : "").toString().toLowerCase(locale);
        lowerCase2.getClass();
        return Build.VERSION.SDK_INT <= 29 || pw0.l0(lowerCase, "honor", false) || pw0.l0(lowerCase, "huawei", false) || pw0.l0(lowerCase2, "honor", false) || pw0.l0(lowerCase2, "huawei", false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:51|(2:86|53)(2:54|(2:87|56)(2:89|88))|78|57|74|58|(1:90)(5:85|63|(1:65)|66|91)|88|49) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e3, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void s(android.net.VpnService.Builder r8, android.net.ConnectivityManager r9, android.net.Network r10, defpackage.ei0 r11) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.s(android.net.VpnService$Builder, android.net.ConnectivityManager, android.net.Network, ei0):void");
    }

    public static final double s1(Set set, PortalVpnService portalVpnService, tf tfVar, String str, String str2, LinkedHashMap linkedHashMap, qj0 qj0Var) {
        double d = 0.0d;
        double d3 = (set.isEmpty() || !set.contains(y2(qj0Var.a))) ? 0.0d : 6.0d;
        ck0 ck0Var = qj0Var.c;
        double dX = portalVpnService.x(qj0Var, str, str2) + tf.m1(tfVar, ck0Var.b, ck0Var.a, qj0Var.a, qj0Var.b, "default", 96);
        Double d4 = (Double) linkedHashMap.get(r1(qj0Var));
        double dDoubleValue = d4 != null ? d4.doubleValue() : 0.0d;
        String lowerCase = qj0Var.d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 853611966) {
            if (iHashCode != 1759756236) {
                if (iHashCode == 2042961383 && lowerCase.equals("verified-config")) {
                    d = 8.0d;
                }
            } else if (lowerCase.equals("last-success")) {
                d = 5.0d;
            }
        } else if (lowerCase.equals("last-success-exact")) {
            d = 14.0d;
        }
        return (dDoubleValue * 1.35d) + dX + d + d3;
    }

    public static boolean s5(qj0 qj0Var) {
        ck0 ck0Var = qj0Var.c;
        String str = qj0Var.d;
        if (a40.a(ck0Var.b, "masque")) {
            return true;
        }
        boolean zContains = qs0.V("last-success-exact", "last-success", "verified-config", "bundled-seed", "awg-fallback", "api-resolved").contains(str);
        boolean zContains2 = qs0.V(443, 500, 1701, 4500, 988).contains(Integer.valueOf(qj0Var.b));
        String strI3 = i3(ck0Var);
        if (strI3.equals("awg") && a40.a(str, "awg-fallback")) {
            return true;
        }
        return zContains && zContains2 && strI3.equals("awg");
    }

    public static void t(VpnService.Builder builder, Network network, String str) {
        if (Build.VERSION.SDK_INT < 29) {
            z80 z80Var = z80.a;
            z80.c("Подсказку подложной сети пропускаем: Android < 10.");
            return;
        }
        boolean zD0 = xw0.d0(Build.MANUFACTURER, "Google");
        boolean z = zD0 && str.equalsIgnoreCase("WARP");
        if (zD0 && !z) {
            z80 z80Var2 = z80.a;
            z80.c("Подсказку подложной сети не задаём: совместимость с Pixel/Google, оставляем выбор системе.");
            jc1.j0(builder, null);
        } else {
            if (network == null) {
                jc1.j0(builder, null);
                return;
            }
            if (z) {
                z80 z80Var3 = z80.a;
                z80.c("Для WARP на Pixel/Google явно привязываем VPN к подложной сети: " + network);
            }
            jc1.j0(builder, new Network[]{network});
        }
    }

    public static final qj0 t1(List list, ArrayList arrayList, m81 m81Var) {
        Object next;
        Object obj;
        Object obj2;
        ck0 ck0Var;
        String str = m81Var.f;
        int i = m81Var.e;
        String str2 = m81Var.d;
        String str3 = m81Var.c;
        String string = pw0.L0(str).toString();
        if (pw0.s0(string)) {
            string = "verified-config";
        }
        String str4 = string;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            qj0 qj0Var = (qj0) next;
            if (xw0.d0(qj0Var.c.a, str3) && xw0.d0(qj0Var.a, str2) && qj0Var.b == i) {
                break;
            }
        }
        qj0 qj0Var2 = (qj0) next;
        if (qj0Var2 != null) {
            return qj0.a(qj0Var2, 0, null, str4, null, null, null, 119);
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i3);
            i3++;
            qj0 qj0Var3 = (qj0) obj;
            if (xw0.d0(qj0Var3.c.a, str3) && xw0.d0(qj0Var3.a, str2) && qj0Var3.b == i) {
                break;
            }
        }
        qj0 qj0Var4 = (qj0) obj;
        if (qj0Var4 != null) {
            return qj0.a(qj0Var4, 0, null, str4, null, null, null, 119);
        }
        int size2 = arrayList.size();
        while (true) {
            if (i2 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i2);
            i2++;
            qj0 qj0Var5 = (qj0) obj2;
            if (xw0.d0(qj0Var5.c.a, str3) && xw0.d0(qj0Var5.c.b, "masque")) {
                break;
            }
        }
        qj0 qj0Var6 = (qj0) obj2;
        if (qj0Var6 == null || (ck0Var = qj0Var6.c) == null) {
            return null;
        }
        return new qj0(m81Var.d, m81Var.e, ck0Var, str4, (String) null, (String) null, 112);
    }

    public static /* synthetic */ void u0(PortalVpnService portalVpnService, int i) {
        portalVpnService.t0(false, false, (i & 4) == 0, (i & 8) == 0, (i & 16) != 0, (i & 32) != 0);
    }

    public static final List u1(List list, boolean z, boolean z2, int i) {
        String str;
        Object next;
        ck0 ck0Var;
        Iterator it = list.iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            qj0 qj0Var = (qj0) next;
            if (qj0Var.b == i && xw0.d0(qj0Var.d, "last-success-exact")) {
                break;
            }
        }
        qj0 qj0Var2 = (qj0) next;
        if (qj0Var2 != null && (ck0Var = qj0Var2.c) != null) {
            str = ck0Var.a;
        }
        if (str == null) {
            str = "";
        }
        if (!pw0.s0(str)) {
            return str.equalsIgnoreCase("MASQUE-ZT") ? jg.c0("MASQUE-ZT", "MASQUE-CONSUMER") : jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
        }
        if (!z) {
            return z2 ? jg.c0("MASQUE-CONSUMER", "MASQUE-ZT") : i != 443 ? i != 500 ? i != 1701 ? i != 4500 ? jg.c0("MASQUE-ZT", "MASQUE-CONSUMER") : jg.c0("MASQUE-ZT", "MASQUE-CONSUMER") : jg.c0("MASQUE-ZT", "MASQUE-CONSUMER") : jg.c0("MASQUE-CONSUMER", "MASQUE-ZT") : jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
        }
        if (i != 443) {
            if (i == 500) {
                return jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
            }
            if (i == 1701) {
                return jg.c0("MASQUE-ZT", "MASQUE-CONSUMER");
            }
            if (i != 4443) {
                if (i == 4500) {
                    return jg.c0("MASQUE-CONSUMER", "MASQUE-ZT");
                }
                if (i != 8095 && i != 8443) {
                    return jg.c0("MASQUE-ZT", "MASQUE-CONSUMER");
                }
            }
        }
        return jg.c0("MASQUE-ZT", "MASQUE-CONSUMER");
    }

    public static boolean u2(int i, Network network, String str) throws IOException {
        int responseCode;
        try {
            URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("GET");
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    inputStream.read();
                    inputStream.close();
                    responseCode = httpURLConnection.getResponseCode();
                } finally {
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (Exception unused) {
        }
        return responseCode == 204 || responseCode == 200 || responseCode == 302 || responseCode == 301 || responseCode == 303 || responseCode == 307 || responseCode == 308;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    public static List u4(String str, Network network, long j) {
        au auVar = au.d;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new y3(3));
        try {
            Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new uh0(network, str));
            try {
                Object obj = futureSubmit.get(j, TimeUnit.MILLISECONDS);
                obj.getClass();
                auVar = (List) obj;
            } catch (TimeoutException unused) {
                futureSubmit.cancel(true);
                z80 z80Var = z80.a;
                z80.c("Резолв " + str + " мимо VPN не уложился в " + j + " мс. Идём дальше без него: молча ждать здесь нельзя, ожидание съедает всю попытку подключения.");
            }
        } catch (Exception unused2) {
        } catch (Throwable th) {
            executorServiceNewSingleThreadExecutor.shutdownNow();
            throw th;
        }
        executorServiceNewSingleThreadExecutor.shutdownNow();
        return auVar;
    }

    public static /* synthetic */ boolean u5(PortalVpnService portalVpnService, String str) {
        return portalVpnService.t5(new tf(portalVpnService), str);
    }

    public static String v(qj0 qj0Var) {
        StringBuilder sb = new StringBuilder();
        String string = pw0.L0(qj0Var.c.b).toString();
        Locale locale = Locale.ROOT;
        c40.p(string, locale, sb, ':');
        ck0 ck0Var = qj0Var.c;
        String lowerCase = pw0.L0(ck0Var.a).toString().toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append(':');
        String lowerCase2 = pw0.L0(qj0Var.a).toString().toLowerCase(locale);
        lowerCase2.getClass();
        sb.append(lowerCase2);
        sb.append(':');
        sb.append(qj0Var.b);
        if (ck0Var.m) {
            sb.append(":raw-id");
        }
        return sb.toString();
    }

    public static final boolean v1(boolean z, int i, boolean z2, m81 m81Var) {
        if (z) {
            return true;
        }
        String str = m81Var.f;
        int i2 = m81Var.e;
        String string = pw0.L0(str).toString();
        if (qs0.V(500, 1701, 4500).contains(Integer.valueOf(i2))) {
            return true;
        }
        if (i2 != 4443 || i < 2 || z2 || xw0.d0(string, "last-success-exact") || xw0.d0(string, "last-success")) {
            return xw0.d0(string, "last-success-exact") || xw0.d0(string, "last-success") || !xw0.d0(string, "verified-config") || m81Var.l >= 2 || i < 3;
        }
        return false;
    }

    public static ik0 v2(ConnectivityManager connectivityManager, Network network) {
        if (connectivityManager == null) {
            return new ik0(false, network, null, "connectivity manager недоступен");
        }
        if (network == null) {
            return new ik0(false, null, null, "VPN-интерфейс отсутствует");
        }
        Network networkD5 = d5(connectivityManager);
        return networkD5 == null ? new ik0(false, network, null, "подложная сеть отсутствует") : Y1(connectivityManager, network).isEmpty() ? new ik0(false, network, networkD5, "VPN потерял underlying networks") : !R2(connectivityManager, network) ? new ik0(false, network, networkD5, "VPN не валидирован") : new ik0(true, network, networkD5, "OK");
    }

    public static Socket v3(int i, int i2, int i3, String str) throws IOException {
        Socket socket;
        int i4;
        try {
            socket = new Socket();
            try {
                socket.connect(new InetSocketAddress("127.0.0.1", i), i3);
                socket.setSoTimeout(i3);
                OutputStream outputStream = socket.getOutputStream();
                InputStream inputStream = socket.getInputStream();
                outputStream.write(new byte[]{5, 1, 0});
                outputStream.flush();
                byte[] bArr = new byte[2];
                inputStream.getClass();
                if (!R3(inputStream, bArr)) {
                    socket.close();
                    return null;
                }
                if (bArr[0] == 5 && bArr[1] == 0) {
                    byte[] bytes = str.getBytes(rd.b);
                    bytes.getClass();
                    byte[] bArr2 = new byte[bytes.length + 7];
                    bArr2[0] = 5;
                    bArr2[1] = 1;
                    bArr2[2] = 0;
                    bArr2[3] = 3;
                    bArr2[4] = (byte) bytes.length;
                    o8.O(bytes, bArr2, 5, 0, 0, 12);
                    bArr2[bytes.length + 5] = (byte) (i2 >>> 8);
                    bArr2[bytes.length + 6] = (byte) (i2 & 255);
                    outputStream.write(bArr2);
                    outputStream.flush();
                    byte[] bArr3 = new byte[4];
                    if (!R3(inputStream, bArr3)) {
                        socket.close();
                        return null;
                    }
                    if (bArr3[0] == 5 && bArr3[1] == 0) {
                        int i5 = bArr3[3] & 255;
                        if (i5 == 1) {
                            i4 = 4;
                        } else if (i5 == 3) {
                            byte[] bArr4 = new byte[1];
                            if (!R3(inputStream, bArr4)) {
                                socket.close();
                                return null;
                            }
                            i4 = bArr4[0] & 255;
                        } else {
                            if (i5 != 4) {
                                socket.close();
                                return null;
                            }
                            i4 = 16;
                        }
                        if (R3(inputStream, new byte[i4 + 2])) {
                            return socket;
                        }
                        socket.close();
                        return null;
                    }
                    socket.close();
                    return null;
                }
                socket.close();
                return null;
            } catch (Exception unused) {
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (Exception unused2) {
                    }
                }
                return null;
            }
        } catch (Exception unused3) {
            socket = null;
        }
    }

    public static /* synthetic */ List v4(int i, Network network, String str) {
        if ((i & 2) != 0) {
            network = null;
        }
        return u4(str, network, 1500L);
    }

    public static String w(qj0 qj0Var) {
        String str = qj0Var.c.m ? "raw-id" : "nova-id";
        String strO3 = o3(qj0Var.g);
        if (pw0.s0(strO3)) {
            strO3 = null;
        }
        String strConcat = strO3 != null ? ",sni=".concat(strO3) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        return qj0Var.c.a + '[' + str + strConcat + "]@" + qj0Var.a + ':' + qj0Var.b;
    }

    public static boolean w3(tf tfVar) {
        return tfVar.e2() || tfVar.t2() || tfVar.p2();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008a A[EDGE_INSN: B:202:0x008a->B:17:0x008a BREAK  A[LOOP:7: B:22:0x0098->B:206:?], EDGE_INSN: B:203:0x008a->B:17:0x008a BREAK  A[LOOP:7: B:22:0x0098->B:206:?], EDGE_INSN: B:204:0x008a->B:17:0x008a BREAK  A[LOOP:7: B:22:0x0098->B:206:?], EDGE_INSN: B:205:0x008a->B:17:0x008a BREAK  A[LOOP:7: B:22:0x0098->B:206:?]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList w5(defpackage.tf r12) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.w5(tf):java.util.ArrayList");
    }

    public static List x0(m81 m81Var, tf tfVar, int i) {
        List list = m81Var.B;
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((j81) it.next()).a));
        }
        return hs0.H(hs0.G(new fq(new vv(new p8(1, ig.C0(arrayList, tfVar.V0(i + 1, m81Var.b, m81Var.c, m81Var.d, m81Var.m))), true, new se(m81Var, 1)), new gj0(5), 0), i));
    }

    public static /* synthetic */ ParcelFileDescriptor x1(PortalVpnService portalVpnService, String str, String str2, tf tfVar, dk0 dk0Var, List list, Set set, int i) {
        return portalVpnService.w1(str, str2, tfVar, (i & 8) != 0 ? null : dk0Var, (i & 16) != 0 ? au.d : list, (i & 32) != 0 ? du.d : set, (i & 64) != 0 ? null : 1179, null);
    }

    public static ug0 x3(String str) {
        int iIntValue;
        int iIntValue2;
        String string = pw0.L0(str).toString();
        Integer num = null;
        if (xw0.j0(string, "[", false) && pw0.l0(string, "]", false)) {
            int iP0 = pw0.p0(string, ']', 0, 6);
            String strSubstring = string.substring(1, iP0);
            Integer numA0 = ww0.a0(pw0.x0(string.substring(iP0 + 1), ":"), 10);
            if (numA0 != null && 1 <= (iIntValue2 = numA0.intValue()) && iIntValue2 < 65536) {
                num = numA0;
            }
            return new ug0(strSubstring, num);
        }
        int i = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (string.charAt(i2) == ':') {
                i++;
            }
        }
        if (i != 1) {
            return new ug0(string, null);
        }
        int iT0 = pw0.t0(string, ':', 0, 6);
        String strSubstring2 = string.substring(0, iT0);
        Integer numA02 = ww0.a0(string.substring(iT0 + 1), 10);
        if (numA02 != null && 1 <= (iIntValue = numA02.intValue()) && iIntValue < 65536) {
            num = numA02;
        }
        return new ug0(strSubstring2, num);
    }

    public static final List x5(tf tfVar, String str) {
        ArrayList arrayListC0 = ig.C0(tfVar.G1(str), tfVar.D1(str));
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
        return y5(tfVar, arrayList);
    }

    public static boolean y(tf tfVar, String str) {
        if (tfVar.e2()) {
            return true;
        }
        return np0.c(str).equals("auto") && tf.N1(tfVar) && !I2(tfVar.c1());
    }

    public static int y0(tf tfVar, m81 m81Var) {
        Integer num = (Integer) ig.t0(x0(m81Var, tfVar, 1));
        return num != null ? num.intValue() : m81Var.e;
    }

    public static String y2(String str) {
        List<String> listB0 = pw0.B0(gg0.e(str, "[", "]"), new char[]{'.'}, 6);
        if (listB0.size() == 4) {
            if (!listB0.isEmpty()) {
                for (String str2 : listB0) {
                    w30 w30Var = new w30(0, 255, 1);
                    Integer numZ = ww0.Z(str2);
                    if (numZ == null || !w30Var.a(numZ.intValue())) {
                    }
                }
            }
            return ig.x0(ig.H0(listB0, 3), ".", null, 62);
        }
        return null;
    }

    public static List y3(String str, JSONObject jSONObject) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return au.d;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String strK3 = k3(jSONArrayOptJSONArray.optString(i));
            if (strK3 != null && !pw0.s0(strK3)) {
                linkedHashSet.add(strK3);
            }
        }
        return ig.M0(linkedHashSet);
    }

    public static int y4(List list, int i, qj0 qj0Var, boolean z) {
        Object obj;
        int i2 = 0;
        if (list.isEmpty()) {
            return 0;
        }
        int size = (i + 1) % list.size();
        if (z && !a40.a(qj0Var.c.b, "masque") && list.size() > 1) {
            String lowerCase = gg0.e(qj0Var.a, "[", "]").toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            int i3 = qj0Var.b;
            if (z4(lowerCase, i3, (qj0) list.get(size))) {
                w30 w30VarP = ym.P(1, list.size());
                ArrayList arrayList = new ArrayList(kg.h0(w30VarP, 10));
                Iterator it = w30VarP.iterator();
                while (true) {
                    v30 v30Var = (v30) it;
                    if (!v30Var.f) {
                        break;
                    }
                    arrayList.add(Integer.valueOf((v30Var.nextInt() + i) % list.size()));
                }
                int size2 = arrayList.size();
                while (true) {
                    if (i2 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i2);
                    i2++;
                    qj0 qj0Var2 = (qj0) list.get(((Number) obj).intValue());
                    if (!a40.a(qj0Var2.c.b, "masque") && !z4(lowerCase, i3, qj0Var2)) {
                        break;
                    }
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    return num.intValue();
                }
            }
        }
        return size;
    }

    public static final List y5(tf tfVar, List list) {
        int iU = na0.U(kg.h0(list, 10));
        if (iU < 16) {
            iU = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m81 m81Var = (m81) it.next();
            tf tfVar2 = tfVar;
            linkedHashMap.put(m81Var.a, Double.valueOf(tf.m1(tfVar2, m81Var.b, m81Var.c, m81Var.d, m81Var.e, m81Var.m, 64)));
            tfVar = tfVar2;
        }
        tf tfVar3 = tfVar;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((m81) obj).n) {
                arrayList.add(obj);
            }
        }
        int i = 29;
        int i2 = 0;
        int i3 = 1;
        lk0 lk0Var = new lk0(28, new lk0(27, new wk0(i2, new vk0(new vk0(new of(new lk0(new c4(i), tfVar3, 26), i, tfVar3), i2, tfVar3), i3, tfVar3))));
        int i4 = 2;
        return ig.G0(arrayList, new lk0(i, new wk0(i4, new wk0(i3, new bg0(lk0Var, tfVar3, linkedHashMap, i4)))));
    }

    public static List z3(String str) {
        Object rq0Var;
        int iM;
        List listB0 = pw0.B0(str, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            String string = pw0.L0((String) it.next()).toString();
            vj0 vj0Var = null;
            vj0Var = null;
            vj0Var = null;
            vj0Var = null;
            if (!pw0.s0(string)) {
                String strY0 = pw0.y0(pw0.x0(pw0.L0(pw0.H0(string, '/')).toString(), "["), "]");
                if (!pw0.s0(strY0)) {
                    try {
                        rq0Var = InetAddress.getByName(strY0);
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    boolean z = rq0Var instanceof rq0;
                    Object obj = rq0Var;
                    if (z) {
                        obj = null;
                    }
                    InetAddress inetAddress = (InetAddress) obj;
                    if (inetAddress != null) {
                        boolean z2 = inetAddress instanceof Inet4Address;
                        if (z2) {
                            iM = 32;
                        } else if (inetAddress instanceof Inet6Address) {
                            iM = 128;
                        }
                        Integer numZ = ww0.Z(pw0.L0(pw0.D0(string, '/', "")).toString());
                        if (numZ != null) {
                            iM = ym.m(numZ.intValue(), 0, z2 ? 32 : 128);
                        }
                        String hostAddress = inetAddress.getHostAddress();
                        String strH0 = hostAddress != null ? pw0.H0(hostAddress, '%') : null;
                        String str2 = strH0 != null ? strH0 : "";
                        if (!pw0.s0(str2)) {
                            strY0 = str2;
                        }
                        vj0Var = new vj0(strY0, iM);
                    }
                }
            }
            if (vj0Var != null) {
                arrayList.add(vj0Var);
            }
        }
        return ig.M0(ig.O0(arrayList));
    }

    public static final boolean z4(String str, int i, qj0 qj0Var) {
        String lowerCase = gg0.e(qj0Var.a, "[", "]").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equals(str) && qj0Var.b == i;
    }

    public static String z5(String str) {
        String lowerCase;
        String strC;
        if (str == null || (strC = gg0.c(str, '|')) == null) {
            lowerCase = null;
        } else {
            lowerCase = strC.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (pw0.l0(lowerCase, "wifi", false)) {
            return "wifi";
        }
        if (pw0.l0(lowerCase, "cell", false)) {
            return "cell";
        }
        if (pw0.l0(lowerCase, "eth", false)) {
            return "eth";
        }
        if (pw0.s0(lowerCase)) {
            return null;
        }
        return "other";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(java.lang.String r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.A(java.lang.String):void");
    }

    public final void A0(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return;
        }
        try {
            parcelFileDescriptor.close();
            z80 z80Var = z80.a;
            z80.c("Текущий VPN-интерфейс закрыт.");
            if (this.d == parcelFileDescriptor) {
                this.d = null;
            }
        } catch (Exception unused) {
            if (this.d == parcelFileDescriptor) {
                this.d = null;
            }
        } catch (Throwable th) {
            if (this.d == parcelFileDescriptor) {
                this.d = null;
            }
            throw th;
        }
    }

    public final void B(int i, String str, boolean z) throws JSONException, IOException {
        tf.D4(new tf(this), z, i, str, this.F, this.G);
        Intent intent = new Intent("com.kiberportal.lite.WARP_CONFIG_DISCOVERY");
        intent.putExtra("discovery_running", z);
        intent.putExtra("discovery_found_count", i);
        intent.putExtra("discovery_message", str);
        intent.putExtra("attempt_ordinal", this.F);
        intent.putExtra("attempt_total", this.G);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x03a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List B0(defpackage.tf r33, java.util.List r34) {
        /*
            Method dump skipped, instructions count: 2035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.B0(tf, java.util.List):java.util.List");
    }

    public final boolean B2(int i, int i2, double d) {
        if (i <= 0) {
            return false;
        }
        if (i2 <= 0) {
            return true;
        }
        int i3 = i2 * 100;
        if (i < 1) {
            i = 1;
        }
        int i4 = i3 / i;
        return i4 >= 100 ? Math.abs(d) <= Double.MAX_VALUE && d > 0.0d && d >= (X1() ? 1350.0d : 1100.0d) : i4 < (X1() ? 45 : 60) || (Math.abs(d) <= Double.MAX_VALUE && d > 0.0d && d >= (X1() ? 520.0d : 420.0d));
    }

    public final dk0 B4(tf tfVar, qj0 qj0Var, String str, String str2) {
        String str3;
        if (qj0Var.c.m) {
            wj0 wj0VarW4 = w4(qj0Var, tfVar);
            List list = wj0VarW4.f;
            if (wj0VarW4.e != null && (!pw0.s0(r0)) && (str3 = wj0VarW4.g) != null && (!pw0.s0(str3)) && !list.isEmpty()) {
                return new dk0("imported-raw", list);
            }
            z80 z80Var = z80.a;
            z80.c("Imported raw identity requested for " + qj0Var.c.a + '@' + qj0Var.a + ':' + qj0Var.b + ", но в raw-конфиге не хватает PrivateKey/Address/PublicKey. Используем identity Киберпортал.");
        }
        w60 w60VarG = sn0.g();
        if (!pw0.s0(str)) {
            w60VarG.add(new vj0(str, 32));
        }
        if (!pw0.s0(str2)) {
            w60VarG.add(new vj0(str2, 128));
        }
        return new dk0("nova", sn0.d(w60VarG));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List C(List list, tf tfVar, List list2, String str) {
        String string;
        list2.size();
        int i = 2;
        int i2 = 1;
        List<m81> listG0 = ig.G0(list2, new lk0(5, new lk0(7, new of(new lk0(4, new lk0(3, new lk0(6, new of(new of(new lk0(i, new lk0(i2, new qf(this, System.currentTimeMillis(), i))), 15, tfVar), 16, tfVar)))), 17, tfVar))));
        if (str == null || (string = pw0.L0(str).toString()) == null || pw0.s0(string)) {
            string = null;
        }
        if (string != null) {
            listG0 = ig.G0(listG0, new lk0(this, string));
        }
        if (listG0.isEmpty()) {
            return au.d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qj0 qj0Var = (qj0) it.next();
            linkedHashMap.putIfAbsent(v(qj0Var), qj0Var);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            qj0 qj0Var2 = (qj0) it2.next();
            StringBuilder sb = new StringBuilder();
            ck0 ck0Var = qj0Var2.c;
            String str2 = ck0Var.b;
            Locale locale = Locale.ROOT;
            c40.p(str2, locale, sb, '|');
            String lowerCase = ck0Var.a.toLowerCase(locale);
            lowerCase.getClass();
            sb.append(lowerCase);
            linkedHashMap2.putIfAbsent(sb.toString(), ck0Var);
        }
        ArrayList arrayList = new ArrayList();
        for (m81 m81Var : listG0) {
            boolean zZ1 = tf.Z1(m81Var);
            String str3 = m81Var.A;
            int i3 = m81Var.e;
            String str4 = m81Var.d;
            String str5 = m81Var.c;
            String str6 = m81Var.g;
            boolean z = (zZ1 && e2(str6) && g2(str6)) ? i2 : 0;
            qj0 qj0Var3 = (qj0) linkedHashMap.get(f0(i3, str5, str4));
            if (qj0Var3 != null) {
                ck0 ck0VarD = D(z, m81Var, qj0Var3.c);
                if (pw0.s0(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = qj0Var3.g;
                }
                arrayList.add(qj0.a(qj0Var3, 0, ck0VarD, null, m81Var.d, m81Var.m, str3, 11));
            } else {
                StringBuilder sb2 = new StringBuilder();
                String str7 = m81Var.b;
                Locale locale2 = Locale.ROOT;
                c40.p(str7, locale2, sb2, '|');
                String lowerCase2 = str5.toLowerCase(locale2);
                lowerCase2.getClass();
                sb2.append(lowerCase2);
                ck0 ck0Var2 = (ck0) linkedHashMap2.get(sb2.toString());
                if (ck0Var2 == null) {
                    boolean z2 = tf.Z1(m81Var) && e2(str6) && g2(str6);
                    ck0Var2 = new ck0(m81Var.c, m81Var.b, z2 ? "off" : "handshake", sn0.z(Integer.valueOf(i3)), true, null, z2 ? "plain-wireguard" : null, z2 ? "off" : null, z2, z2, z2, z2, 64);
                }
                String strE = gg0.e(str4, "[", "]");
                int i4 = m81Var.e;
                ck0 ck0VarD2 = D(z, m81Var, ck0Var2);
                String str8 = m81Var.f;
                if (pw0.s0(str8)) {
                    str8 = "verified-config";
                }
                arrayList.add(new qj0(strE, i4, ck0VarD2, str8, m81Var.d, m81Var.m, !pw0.s0(str3) ? str3 : null));
                i2 = 1;
            }
        }
        return arrayList;
    }

    public final void C3(tf tfVar, String str, Integer num) throws InterruptedException, IOException {
        r0();
        if (Y1 || a40.a(f2, "CONNECTING") || a40.a(f2, "CONNECTED")) {
            z80 z80Var = z80.a;
            gg0.o("Отложенное добивание stop (", str, ") отменено: уже идёт новый цикл подключения.");
            if (num != null) {
                stopSelfResult(num.intValue());
                return;
            }
            return;
        }
        if (!tfVar.d1().equals("STOPPED") || tfVar.Z0() != null) {
            if (num != null) {
                stopSelfResult(num.intValue());
                return;
            }
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        Network networkL1 = L1(connectivityManager);
        if (networkL1 != null && T2(connectivityManager, networkL1)) {
            z80 z80Var2 = z80.a;
            z80.c("После ручного stop stale VPN Киберпортал всё ещё виден в системе. Выполняем delayed synthetic detach (" + str + "), чтобы убрать ключ и системный VPN.");
            Q1();
            try {
                Thread.sleep(220L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (L1(connectivityManager) != null) {
                z80 z80Var3 = z80.a;
                z80.c("После delayed detach (" + str + ") системный VPN Киберпортал ещё виден. Повторяем сброс один раз.");
                Q1();
            }
        }
        if (num != null) {
            stopSelfResult(num.intValue());
        } else {
            stopSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C4(boolean r13, boolean r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.C4(boolean, boolean):boolean");
    }

    public final void C5(String str, boolean z, int i, boolean z2) throws Throwable {
        String str2;
        String str3;
        String str4;
        String str5;
        tf tfVar = new tf(this);
        String strC = np0.c(str == null ? tfVar.s0() : str);
        boolean zT5 = t5(tfVar, strC);
        boolean zK5 = k5(tfVar, strC);
        try {
        } catch (Exception e) {
            e = e;
            str2 = "WARP";
            str3 = "STOPPED";
        }
        if (f1("smart-connect", i)) {
            u70 u70Var = u70.a;
            if (u70Var.e(this).m) {
                z80 z80Var = z80.a;
                String strB = u70Var.e(this).b();
                if (pw0.s0(strB)) {
                    strB = "Пульт админки: техработы, новый туннель не поднимаем.";
                }
                z80.c(strB);
                Y1 = false;
                A("STOPPED");
                stopSelf();
                return;
            }
            if (!zT5) {
                if (zK5) {
                    tfVar.w4(new pq0(strC));
                    E0(strC, i);
                    return;
                }
                z80 z80Var2 = z80.a;
                z80.c("Пульт админки: каналы WARP и CONNECT выключены.");
                Y1 = false;
                A("STOPPED");
                stopSelf();
                return;
            }
            yp0 yp0VarM4 = tfVar.m4(true);
            g71 g71VarC = yp0VarM4 != null ? yp0VarM4.a : null;
            if (g71VarC != null && yp0VarM4 != null && !yp0VarM4.c) {
                tfVar.q4(g71VarC);
                z80 z80Var3 = z80.a;
                z80.c("Smart start: восстановили WARP identity из " + yp0VarM4.b + " и сохранили её, чтобы не регистрироваться повторно.");
            }
            if (g71VarC == null) {
                A("CONNECTING");
                z80 z80Var4 = z80.a;
                z80.c("Smart start: регистрируем/восстанавливаем WARP-конфигурацию без UI.");
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                g71VarC = ga1.C(new ga1(applicationContext, new pf(1, z80Var4, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 18), new yi0(this, i, 2)), null, 3);
                if (g71VarC != null) {
                    tfVar.q4(g71VarC);
                }
            }
            g71 g71Var = g71VarC;
            try {
                if (g71Var != null) {
                    try {
                        String str6 = g71Var.a;
                        String str7 = g71Var.c;
                        String str8 = g71Var.d;
                        String str9 = g71Var.e;
                        String str10 = g71Var.f;
                        String str11 = g71Var.g;
                        int iX0 = tfVar.x0();
                        Integer numValueOf = Integer.valueOf(iX0);
                        if (1 > iX0 || iX0 >= 65536) {
                            numValueOf = null;
                        }
                        tfVar.w4(new pq0("warp", strC, str6, str7, str8, str9, str10, str11, numValueOf, tfVar.y0()));
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            str4 = "STOPPED";
                            str5 = "WARP";
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str5 = "WARP";
                        str4 = "STOPPED";
                    }
                    try {
                        str2 = "WARP";
                        try {
                            str3 = "STOPPED";
                            try {
                                G0(this, g71Var.a, g71Var.c, g71Var.d, g71Var.e, g71Var.f, g71Var.g, tfVar.x0(), tfVar.y0(), strC, null, false, z, z2, 0, i, 8192);
                                return;
                            } catch (Exception e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            str4 = "STOPPED";
                            str3 = str4;
                            z80 z80Var5 = z80.a;
                            gg0.m(e, new StringBuilder("Smart start завершился ошибкой: "));
                            Y1 = false;
                            f5(str2);
                            A(str3);
                            stopSelf();
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str5 = "WARP";
                        str4 = "STOPPED";
                        str2 = str5;
                        str3 = str4;
                        z80 z80Var52 = z80.a;
                        gg0.m(e, new StringBuilder("Smart start завершился ошибкой: "));
                        Y1 = false;
                        f5(str2);
                        A(str3);
                        stopSelf();
                    }
                } else {
                    str4 = "STOPPED";
                    if (zK5 && !z) {
                        tfVar.w4(new pq0(strC));
                        E0(strC, i);
                        return;
                    }
                    z80 z80Var6 = z80.a;
                    z80.c(w3(tfVar) ? "Smart start не смог получить рабочую конфигурацию. Выбраны собственные профили — встроенную Opera за них не подставляем." : "Smart start не смог получить рабочую конфигурацию.");
                    Y1 = false;
                    str2 = "WARP";
                    try {
                        f5(str2);
                        str3 = str4;
                        try {
                            A(str3);
                            stopSelf();
                            return;
                        } catch (Exception e8) {
                            e = e8;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        str3 = str4;
                        z80 z80Var522 = z80.a;
                        gg0.m(e, new StringBuilder("Smart start завершился ошибкой: "));
                        Y1 = false;
                        f5(str2);
                        A(str3);
                        stopSelf();
                    }
                }
            } catch (Exception e10) {
                e = e10;
            }
            z80 z80Var5222 = z80.a;
            gg0.m(e, new StringBuilder("Smart start завершился ошибкой: "));
            Y1 = false;
            f5(str2);
            A(str3);
            stopSelf();
        }
    }

    public final boolean D2() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            if (powerManager != null) {
                return powerManager.isInteractive();
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public final List D3(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (K2(((qj0) obj).d)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return au.d;
        }
        List listE3 = E3(arrayList, this, "MASQUE-ZT");
        List listE32 = E3(arrayList, this, "MASQUE-CONSUMER");
        w60 w60VarG = sn0.g();
        int iMax = Math.max(listE3.size(), listE32.size());
        for (int i = 0; i < iMax; i++) {
            qj0 qj0Var = (qj0) ig.u0(listE3, i);
            if (qj0Var != null) {
                w60VarG.add(qj0Var);
            }
            qj0 qj0Var2 = (qj0) ig.u0(listE32, i);
            if (qj0Var2 != null) {
                w60VarG.add(qj0Var2);
            }
        }
        w60 w60VarD = sn0.d(w60VarG);
        return w60VarD.isEmpty() ? sn0.z(ig.s0(arrayList)) : w60VarD;
    }

    public final boolean D5(tf tfVar, final int i) throws JSONException, IllegalAccessException, PackageManager.NameNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        ParcelFileDescriptor parcelFileDescriptorEstablish;
        VpnService.Builder builder = new VpnService.Builder(this);
        this.Y0 = -1;
        this.Z0 = 0L;
        builder.setSession("PortalVLESS");
        builder.setMtu(1420);
        builder.addAddress("10.1.11.1", 24);
        ug0 ug0VarT4 = t4(tfVar, "VLESS", null);
        List list = (List) ug0VarT4.d;
        String str = (String) ug0VarT4.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!pw0.m0((String) obj, ':')) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        Collection collectionC0 = arrayList;
        if (zIsEmpty) {
            collectionC0 = jg.c0("1.1.1.1", "1.0.0.1");
        }
        List listH0 = ig.H0(collectionC0, 2);
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            builder.addDnsServer((String) it.next());
        }
        z80 z80Var = z80.a;
        StringBuilder sbK = gg0.k("VLESS DNS через tun2proxy: ", str, " (");
        sbK.append(ig.x0(listH0, ",", null, 62));
        sbK.append(')');
        z80.c(sbK.toString());
        n(tfVar, "VLESS", au.d, "");
        o(tfVar, "VLESS");
        q(builder, tfVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        Network networkD5 = d5(connectivityManager);
        this.S = networkD5 != null ? networkD5.toString() : null;
        this.T = U(connectivityManager, networkD5);
        this.U = networkD5 == null;
        I0(builder, false, connectivityManager, networkD5, du.d, qs0.U(W0(listH0, false, connectivityManager, networkD5), b1(networkD5)));
        t(builder, networkD5, "VLESS");
        s(builder, connectivityManager, networkD5, new ei0(this, i));
        try {
            parcelFileDescriptorEstablish = builder.establish();
        } catch (Exception e) {
            z80 z80Var2 = z80.a;
            z80.c("Система отказалась поднимать TUN для VLESS: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            parcelFileDescriptorEstablish = null;
        }
        if (parcelFileDescriptorEstablish == null) {
            z80 z80Var3 = z80.a;
            z80.c("Не удалось поднять VPN-интерфейс для VLESS.");
            return false;
        }
        this.d = parcelFileDescriptorEstablish;
        this.W0 = 0L;
        this.X0 = 0;
        try {
            final int iDetachFd = parcelFileDescriptorEstablish.detachFd();
            this.x = null;
            Thread thread = new Thread(new Runnable() { // from class: yh0
                @Override // java.lang.Runnable
                public final void run() {
                    PortalVpnService portalVpnService = this.d;
                    int i2 = i;
                    int i3 = iDetachFd;
                    boolean z = PortalVpnService.Y1;
                    try {
                        int iC = ProxyVpnService.Companion.c(portalVpnService, "socks5://127.0.0.1:" + i2, i3, true, (char) 1420, 0, 3);
                        portalVpnService.x = Integer.valueOf(iC);
                        z80 z80Var4 = z80.a;
                        z80.c("[tun2proxy] VLESS завершён с кодом " + iC);
                    } catch (Throwable th) {
                        portalVpnService.x = -1;
                        z80 z80Var5 = z80.a;
                        gg0.q(th, new StringBuilder("[tun2proxy] Ошибка VLESS: "));
                    }
                }
            });
            thread.setName("PortalVlessTunThread");
            thread.start();
            this.w = thread;
            this.B = true;
            return true;
        } catch (Exception e3) {
            z80 z80Var4 = z80.a;
            z80.c("Не удалось detachFd для VLESS: " + e3.getMessage());
            z0();
            return false;
        }
    }

    public final void E0(String str, int i) throws IOException {
        try {
            if (!z2(i)) {
                W2("opera-only", i);
                return;
            }
            if (f1("opera-only", i)) {
                this.z = false;
                tf tfVar = new tf(this);
                String strC = np0.c(str == null ? tfVar.s0() : str);
                Object obj = dg0.a;
                if (!dg0.y(this)) {
                    z80 z80Var = z80.a;
                    StringBuilder sb = new StringBuilder("Opera-only запуск невозможен: для ABI ");
                    String[] strArr = Build.SUPPORTED_ABIS;
                    strArr.getClass();
                    sb.append(o8.V(strArr, null, 63));
                    sb.append(" нет native-библиотек tun2proxy/operaproxy.");
                    z80.c(sb.toString());
                    Y1 = false;
                    f5("WARP");
                    A("STOPPED");
                    stopSelf();
                    return;
                }
                List listW1 = W1(strC);
                if (listW1.isEmpty()) {
                    z80 z80Var2 = z80.a;
                    z80.c("Opera-only запуск невозможен: для текущего региона Opera отключена.");
                    Y1 = false;
                    f5("WARP");
                    A("STOPPED");
                    stopSelf();
                    return;
                }
                String str2 = "OPERA-" + ((String) ((ug0) ig.s0(listW1)).e);
                if (m(str2)) {
                    return;
                }
                f5(str2);
                A("CONNECTING");
                zj0 zj0VarN4 = N4(i, tfVar, listW1);
                zj0 zj0Var = zj0.d;
                if ((zj0VarN4 == zj0Var && U5(i, tfVar, strC)) || this.K1 || !z2(i)) {
                    return;
                }
                if (zj0VarN4 == zj0Var) {
                    StringBuilder sb2 = new StringBuilder("Opera ");
                    Locale locale = Locale.US;
                    locale.getClass();
                    String upperCase = strC.toUpperCase(locale);
                    upperCase.getClass();
                    sb2.append(upperCase);
                    sb2.append(" пока не подключилась");
                    if (T4(this, tfVar, i, strC, sb2.toString())) {
                        return;
                    }
                }
                Y1 = false;
                f5(str2);
                A("STOPPED");
                stopSelf();
            }
        } catch (Exception e) {
            z80 z80Var3 = z80.a;
            z80.c("Критическая ошибка Opera-only запуска: " + e.getMessage());
            z0();
            tf tfVar2 = new tf(this);
            if (str == null) {
                str = tfVar2.s0();
            }
            if (T4(this, tfVar2, i, np0.c(str), "Критическая ошибка Opera-only запуска: " + e.getMessage())) {
                return;
            }
            Y1 = false;
            f5("WARP");
            A("STOPPED");
            stopSelf();
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public final void E5(boolean r64, boolean r65) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 4204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.E5(boolean, boolean):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void F0(java.lang.String r77, java.lang.String r78, java.lang.String r79, java.lang.String r80, java.lang.String r81, java.lang.String r82, int r83, java.lang.String r84, java.lang.String r85, java.lang.Boolean r86, boolean r87, boolean r88, boolean r89, int r90, int r91) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 5049
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.F0(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.Boolean, boolean, boolean, boolean, int, int):void");
    }

    public final uj0 F1(tf tfVar, String str) {
        v11 v11VarV1 = tfVar.v1();
        String string = v11VarV1 != null ? pw0.L0(v11VarV1.e).toString() : null;
        if (string == null) {
            string = "";
        }
        String string2 = pw0.L0(this.H).toString();
        if (pw0.s0(string2)) {
            string2 = pw0.L0(tfVar.f1()).toString();
        }
        boolean z = pw0.s0(string) || string.equalsIgnoreCase(string2);
        if (v11VarV1 != null && z && ((!pw0.s0(v11VarV1.a) || !pw0.s0(v11VarV1.b) || !pw0.s0(v11VarV1.c)) && xw0.d0(pw0.L0(v11VarV1.d).toString(), pw0.L0(str).toString()))) {
            z80 z80Var = z80.a;
            z80.c("Трасса не дошла: показываем прошлый снимок туннеля, это не свежее измерение.");
            return new uj0(v11VarV1.a, v11VarV1.b, v11VarV1.c, tfVar.u0().b, false);
        }
        if (!z) {
            z80 z80Var2 = z80.a;
            z80.c("Трасса не дошла, а снимок снят на другом транспорте (" + string + " вместо " + string2 + ") — прошлое наблюдение не подставляем.");
            return null;
        }
        ef efVarU0 = tfVar.u0();
        String string3 = pw0.L0(efVarU0.c).toString();
        String string4 = pw0.L0(efVarU0.a).toString();
        if (pw0.s0(string3) && pw0.s0(string4)) {
            return null;
        }
        z80 z80Var3 = z80.a;
        z80.c("Трасса не дошла: показываем прошлое наблюдение, это не свежее измерение.");
        String str2 = (!pw0.m0(string3, '.') || pw0.m0(string3, ':')) ? null : string3;
        String str3 = str2 == null ? "" : str2;
        String str4 = pw0.m0(string3, ':') ? string3 : null;
        return new uj0(str3, str4 == null ? "" : str4, string4, efVarU0.b, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F3(defpackage.tf r15) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.F3(tf):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:302:0x0a36
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Removed duplicated region for block: B:165:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0bae  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0e73 A[PHI: r6 r7
      0x0e73: PHI (r6v44 java.lang.String) = (r6v43 java.lang.String), (r6v46 java.lang.String) binds: [B:498:0x0e70, B:495:0x0e65] A[DONT_GENERATE, DONT_INLINE]
      0x0e73: PHI (r7v29 java.lang.String) = (r7v28 java.lang.String), (r7v30 java.lang.String) binds: [B:498:0x0e70, B:495:0x0e65] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0e80 A[PHI: r6 r7
      0x0e80: PHI (r6v41 java.lang.String) = (r6v28 java.lang.String), (r6v43 java.lang.String), (r6v46 java.lang.String), (r6v47 java.lang.String) binds: [B:502:0x0e7e, B:498:0x0e70, B:495:0x0e65, B:493:0x0e58] A[DONT_GENERATE, DONT_INLINE]
      0x0e80: PHI (r7v27 java.lang.String) = (r7v20 java.lang.String), (r7v28 java.lang.String), (r7v30 java.lang.String), (r7v31 java.lang.String) binds: [B:502:0x0e7e, B:498:0x0e70, B:495:0x0e65, B:493:0x0e58] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0e9a  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0eb4  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0ee0 A[PHI: r59
      0x0ee0: PHI (r59v2 java.util.LinkedHashSet) = (r59v1 java.util.LinkedHashSet), (r59v1 java.util.LinkedHashSet), (r59v3 java.util.LinkedHashSet) binds: [B:520:0x0eba, B:522:0x0ec0, B:721:0x0ee0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0ee6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0efd  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0f35  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x101c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x102c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:677:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0f08 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F4(android.os.ParcelFileDescriptor r100, defpackage.cz r101, java.util.List r102, final defpackage.tf r103, final java.lang.String r104, final java.lang.String r105, final java.lang.String r106, final java.lang.String r107, final java.lang.String r108, java.lang.String r109, int r110, int r111, java.util.List r112, java.lang.String r113, final boolean r114, final boolean r115, final long r116, final boolean r118, final int r119, final defpackage.ry r120, defpackage.hz r121, defpackage.iz r122, final boolean r123, defpackage.cz r124, boolean r125, final long r126, java.util.List r128) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 4516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.F4(android.os.ParcelFileDescriptor, cz, java.util.List, tf, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.util.List, java.lang.String, boolean, boolean, long, boolean, int, ry, hz, iz, boolean, cz, boolean, long, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0483 A[LOOP:3: B:141:0x047d->B:143:0x0483, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04e2 A[LOOP:5: B:158:0x04dc->B:160:0x04e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04f8 A[LOOP:6: B:162:0x04f2->B:164:0x04f8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x030b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0734 A[EDGE_INSN: B:304:0x0734->B:259:0x0734 BREAK  A[LOOP:12: B:223:0x067f->B:306:0x067f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x067f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:335:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e7 A[LOOP:2: B:98:0x02e5->B:99:0x02e7, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List G(java.lang.String r37, java.lang.Integer r38, java.lang.String r39, java.lang.String r40, defpackage.tf r41, boolean r42, boolean r43, boolean r44) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.G(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, tf, boolean, boolean, boolean):java.util.List");
    }

    public final boolean G1(tf tfVar, String str) throws JSONException, InterruptedException, IOException {
        String strC = np0.c(tf.P0(tfVar));
        if (!strC.equals("eu") && !strC.equals("us")) {
            return false;
        }
        z80 z80Var = z80.a;
        StringBuilder sbO = c40.o(str, " Возвращаемся к прямому Opera ");
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = strC.toUpperCase(locale);
        upperCase.getClass();
        sbO.append(upperCase);
        sbO.append(" и пробуем следующий endpoint/API без WARP.");
        z80.c(sbO.toString());
        tfVar.s();
        this.J1 = -1;
        int iZ = z();
        if (z2(iZ) && !this.K1 && !this.q.get()) {
            Y1 = true;
            E0(strC, iZ);
        }
        return true;
    }

    public final void G5(tf tfVar, String str) throws IOException {
        z80 z80Var = z80.a;
        z80.c(str.concat(" Останавливаем bootstrap без autoreconnect-loop."));
        tfVar.s();
        this.J1 = -1;
        Y1 = false;
        this.F = 0;
        this.G = 0;
        f5("WARP");
        A("STOPPED");
        stopSelf();
    }

    public final void H5(long j, final boolean z, boolean z2) throws JSONException, InterruptedException, IOException {
        Thread thread;
        z0();
        final boolean z3 = this.B;
        final Thread thread2 = this.w;
        final boolean z4 = this.D;
        this.D = false;
        if (z4) {
            j = Math.max(j, 4200L);
        }
        final long j2 = j;
        if (!z2) {
            this.w = null;
            this.B = false;
            B5("PortalStopConnectFallback", new ry() { // from class: oi0
                /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
                @Override // defpackage.ry
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object b() throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
                    /*
                        r12 = this;
                        boolean r0 = r1
                        java.lang.Thread r1 = r2
                        boolean r2 = r3
                        com.kiberportal.lite.PortalVpnService r5 = r4
                        long r3 = r5
                        boolean r12 = r7
                        boolean r6 = com.kiberportal.lite.PortalVpnService.Y1
                        if (r0 != 0) goto L21
                        r6 = 1
                        if (r1 == 0) goto L1a
                        boolean r7 = r1.isAlive()
                        if (r7 != r6) goto L1a
                        goto L22
                    L1a:
                        if (r2 == 0) goto L21
                        java.lang.Integer r7 = r5.x
                        if (r7 != 0) goto L21
                        goto L22
                    L21:
                        r6 = 0
                    L22:
                        if (r0 == 0) goto L2b
                        z80 r0 = defpackage.z80.a
                        java.lang.String r0 = "Переход с Opera на WARP: ждём естественное завершение tun2proxy без force-stop, чтобы избежать native crash."
                        defpackage.z80.c(r0)
                    L2b:
                        java.lang.String r0 = "асинхронная остановка"
                        if (r6 == 0) goto L33
                        r5.R1(r0, r1, r2)
                        goto L36
                    L33:
                        r5.X2(r0, r1, r2)
                    L36:
                        if (r1 == 0) goto L4f
                        boolean r0 = r1.isAlive()
                        if (r0 == 0) goto L4f
                        java.lang.Thread r0 = java.lang.Thread.currentThread()
                        if (r1 == r0) goto L4f
                        r1.join(r3)     // Catch: java.lang.InterruptedException -> L48
                        goto L4f
                    L48:
                        java.lang.Thread r0 = java.lang.Thread.currentThread()
                        r0.interrupt()
                    L4f:
                        if (r12 == 0) goto L6f
                        java.lang.Object r12 = defpackage.dg0.a
                        pf r3 = new pf
                        r10 = 0
                        r11 = 20
                        r4 = 1
                        java.lang.Class<com.kiberportal.lite.PortalVpnService> r6 = com.kiberportal.lite.PortalVpnService.class
                        java.lang.String r7 = "logOperaProxyManagerMessage"
                        java.lang.String r8 = "logOperaProxyManagerMessage(Ljava/lang/String;)V"
                        r9 = 0
                        r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                        defpackage.dg0.M(r3)
                        tf r12 = new tf
                        r12.<init>(r5)
                        r0 = 0
                        r12.c5(r0, r0)
                    L6f:
                        r21 r12 = defpackage.r21.a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.oi0.b():java.lang.Object");
                }
            });
            return;
        }
        if (thread2 != null && thread2.isAlive() && thread2 != Thread.currentThread()) {
            try {
                thread2.join(j2);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        boolean z5 = !z4 && ((thread2 != null && thread2.isAlive()) || (z3 && this.x == null));
        if (z4) {
            z80 z80Var = z80.a;
            z80.c("Переход с Opera на WARP: ждём естественное завершение tun2proxy без force-stop, чтобы избежать native crash.");
        }
        if (z5) {
            R1("синхронная остановка", thread2, z3);
        } else {
            X2("синхронная остановка", thread2, z3);
        }
        if (thread2 != null && thread2.isAlive() && thread2 != Thread.currentThread()) {
            try {
                thread2.join(1500L);
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.w == thread2 || (thread = this.w) == null || !thread.isAlive()) {
            this.w = null;
            this.B = false;
            this.x = null;
        } else {
            z80 z80Var2 = z80.a;
            StringBuilder sb = new StringBuilder("Хвост stopOperaFallback застал уже новый поток tun2proxy (");
            Thread thread3 = this.w;
            c40.q(sb, thread3 != null ? thread3.getName() : null, "): учёт не трогаем.");
        }
        if (z) {
            Object obj = dg0.a;
            dg0.M(new pf(1, this, PortalVpnService.class, "logOperaProxyManagerMessage", "logOperaProxyManagerMessage(Ljava/lang/String;)V", 0, 0, 21));
            new tf(this).c5(null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(android.net.VpnService.Builder r17, boolean r18, android.net.ConnectivityManager r19, android.net.Network r20, java.util.Set r21, java.util.LinkedHashSet r22) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.net.UnknownHostException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.I0(android.net.VpnService$Builder, boolean, android.net.ConnectivityManager, android.net.Network, java.util.Set, java.util.LinkedHashSet):void");
    }

    public final uj0 I1(Network network) throws IOException {
        uj0 uj0Var;
        wu wuVarC;
        Iterator it = xu.a.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                uj0Var = null;
                break;
            }
            int i2 = i + 1;
            String str = (String) it.next();
            String strT3 = T3(network, this, str);
            if (strT3 == null || (wuVarC = xu.c(str, strT3)) == null) {
                uj0Var = null;
            } else {
                String str2 = wuVarC.a;
                boolean zA = xu.a(str2);
                uj0Var = new uj0(zA ? str2 : "", zA ? "" : str2, wuVarC.c, "", true);
            }
            if (uj0Var == null) {
                i = i2;
            } else if (i > 0) {
                z80 z80Var = z80.a;
                gg0.o("Exit observation: основной источник адреса молчит, ответ взят у запасного (", str, ").");
            }
        }
        String str3 = uj0Var != null ? uj0Var.a : null;
        String str4 = str3 == null ? "" : str3;
        String str5 = uj0Var != null ? uj0Var.b : null;
        String str6 = str5 == null ? "" : str5;
        if (pw0.s0(str4) && pw0.s0(str6)) {
            String str7 = uj0Var != null ? uj0Var.c : null;
            if (str7 == null) {
                str7 = "";
            }
            if (pw0.s0(str7)) {
                return null;
            }
        }
        String str8 = uj0Var != null ? uj0Var.c : null;
        return new uj0(str4, str6, str8 == null ? "" : str8, "", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x08f5  */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r35v0, types: [com.kiberportal.lite.PortalVpnService] */
    /* JADX WARN: Type inference failed for: r7v0, types: [au, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List I3(defpackage.tf r36, java.util.List r37) {
        /*
            Method dump skipped, instructions count: 2485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.I3(tf, java.util.List):java.util.List");
    }

    public final Notification J0(String str) {
        if (pw0.s0(str)) {
            tf tfVar = new tf(this);
            if (tfVar.b.getBoolean("notification_details_enabled", true) && a40.a(f2, "CONNECTED")) {
                ArrayList arrayList = new ArrayList();
                String string = pw0.L0(this.H).toString();
                if (pw0.s0(string)) {
                    string = pw0.L0(tfVar.f1()).toString();
                }
                if (pw0.s0(string)) {
                    string = pw0.L0(g2).toString();
                }
                if (!pw0.s0(string)) {
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String upperCase = string.toUpperCase(locale);
                    upperCase.getClass();
                    arrayList.add(upperCase);
                }
                v11 v11VarV1 = tfVar.v1();
                String string2 = v11VarV1 != null ? pw0.L0(v11VarV1.c).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (!pw0.s0(string2)) {
                    Locale locale2 = Locale.ROOT;
                    locale2.getClass();
                    String upperCase2 = string2.toUpperCase(locale2);
                    upperCase2.getClass();
                    arrayList.add(upperCase2);
                }
                if (!pw0.s0(this.p1)) {
                    arrayList.add(this.p1);
                }
                str = ig.x0(arrayList, "  ·  ", null, 62);
            } else {
                str = "";
            }
        }
        AtomicBoolean atomicBoolean = q7.a;
        String str2 = this.e;
        str2.getClass();
        PendingIntent pendingIntentB = q7.b(this, 5005);
        zd0 zd0Var = new zd0(this, str2);
        zd0Var.q.icon = R.drawable.ic_qs_portal;
        zd0Var.c(8, true);
        zd0Var.c(2, true);
        zd0Var.r = true;
        zd0Var.k = "service";
        zd0Var.c(16, false);
        zd0Var.g = pendingIntentB;
        if (pw0.s0("")) {
            zd0Var.e = zd0.b("Киберпортал");
            zd0Var.f = zd0.b(str);
            Notification notificationA = zd0Var.a();
            notificationA.getClass();
            return notificationA;
        }
        Intent intent = new Intent(this, (Class<?>) UpdateActionReceiver.class);
        intent.setAction("com.kiberportal.lite.action.INSTALL_UPDATE");
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 5004, intent, 201326592);
        broadcast.getClass();
        RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.notification_update_ready);
        remoteViews.setTextViewText(R.id.tv_update_title, "Киберпортал  готова");
        remoteViews.setTextViewText(R.id.tv_update_subtitle, "Нажми, чтобы установить обновление");
        remoteViews.setOnClickPendingIntent(R.id.notification_root, broadcast);
        zd0Var.e = zd0.b("Киберпортал");
        zd0Var.f = zd0.b("Обновление  готово к установке");
        zd0Var.d(new g81(29, (byte) 0));
        zd0Var.m = remoteViews;
        zd0Var.n = remoteViews;
        Notification notificationA2 = zd0Var.a();
        notificationA2.getClass();
        return notificationA2;
    }

    public final uj0 J1() throws IOException {
        String strI;
        wu wuVarD;
        Proxy.Type type = Proxy.Type.HTTP;
        Object obj = dg0.a;
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://whatismyip.help/txt").openConnection(new Proxy(type, dg0.s(this)));
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(4000);
            httpURLConnection.setReadTimeout(4000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("User-Agent", "KiberportalAndroid/1.12");
            httpURLConnection.setRequestProperty("Accept", "text/plain,*/*");
            InputStream inputStream = httpURLConnection.getInputStream();
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, rd.a), 8192);
            try {
                strI = nf0.I(bufferedReader);
                bufferedReader.close();
                httpURLConnection.disconnect();
            } finally {
            }
        } catch (Exception unused) {
            strI = null;
        }
        if (strI == null || (wuVarD = xu.d(strI)) == null) {
            return null;
        }
        String str = wuVarD.a;
        boolean zA = xu.a(str);
        return new uj0(zA ? str : "", zA ? "" : str, wuVarD.c, "", true);
    }

    public final List J3() {
        Object rq0Var;
        try {
            rq0Var = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) rq0Var;
        Network networkD5 = d5(connectivityManager);
        String strU = U(connectivityManager, networkD5);
        if (strU == null) {
            String string = networkD5 != null ? networkD5.toString() : null;
            strU = string == null ? "no-underlying" : string;
        }
        List list = dl0.a;
        return dl0.a(strU, new zi0(this, networkD5, 0), new pf(1, z80.a, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[PHI: r7
      0x0046: PHI (r7v34 java.lang.String) = (r7v2 java.lang.String), (r7v4 java.lang.String) binds: [B:22:0x0044, B:27:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0309 A[EDGE_INSN: B:248:0x0309->B:142:0x0309 BREAK  A[LOOP:1: B:121:0x0250->B:141:0x02da], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053 A[PHI: r9
      0x0053: PHI (r9v36 java.lang.String) = (r9v2 java.lang.String), (r9v4 java.lang.String) binds: [B:29:0x0051, B:34:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J4(android.net.Network r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.J4(android.net.Network):void");
    }

    public final void J5(final long j, boolean z) throws InterruptedException {
        if (this.E || this.y != null) {
            final Thread thread = this.y;
            if (!z) {
                this.y = null;
                this.E = false;
                B5("PortalStopCoreEngine", new ry() { // from class: zh0
                    @Override // defpackage.ry
                    public final Object b() throws InterruptedException {
                        long j2 = j;
                        boolean z2 = PortalVpnService.Y1;
                        try {
                            Kiberportal.setDnsInterceptPolicy(false, "", "", "");
                        } catch (Exception unused) {
                        }
                        try {
                            Kiberportal.stopVPN();
                        } catch (Exception unused2) {
                        }
                        Thread thread2 = thread;
                        if (thread2 != null && thread2.isAlive() && thread2 != Thread.currentThread()) {
                            try {
                                thread2.join(j2);
                            } catch (InterruptedException unused3) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        return r21.a;
                    }
                });
                return;
            }
            try {
                Kiberportal.setDnsInterceptPolicy(false, "", "", "");
            } catch (Exception unused) {
            }
            try {
                Kiberportal.stopVPN();
            } catch (Exception unused2) {
            }
            if (thread != null && thread.isAlive() && thread != Thread.currentThread()) {
                try {
                    thread.join(j);
                } catch (InterruptedException unused3) {
                    Thread.currentThread().interrupt();
                }
            }
            this.y = null;
            this.E = false;
        }
    }

    public final ArrayList K(List list, int i) {
        BigInteger bigInteger = BigInteger.ZERO;
        bigInteger.getClass();
        List listZ = sn0.z(new ak0(bigInteger, 0, i));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ak0 ak0VarB3 = B3((String) it.next(), i);
            if (ak0VarB3 != null) {
                arrayList.add(ak0VarB3);
            }
        }
        int i2 = 18;
        for (ak0 ak0Var : ig.G0(arrayList, new c4(i2))) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listZ.iterator();
            while (it2.hasNext()) {
                og.i0(N5((ak0) it2.next(), ak0Var), arrayList2);
            }
            listZ = arrayList2;
        }
        List<ak0> listG0 = ig.G0(listZ, z11.g(new oc0(i2), new oc0(19, this)));
        ArrayList arrayList3 = new ArrayList(kg.h0(listG0, 10));
        for (ak0 ak0Var2 : listG0) {
            arrayList3.add(new ug0(E4(ak0Var2), Integer.valueOf(ak0Var2.b)));
        }
        return arrayList3;
    }

    public final boolean K0() {
        nj0 nj0Var = this.a0;
        return nj0Var != null && nj0Var.h != null && nj0Var.i && nj0Var.a.equalsIgnoreCase("wireguard");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.uj0 K1() throws java.io.IOException {
        /*
            r12 = this;
            int r12 = r12.Y
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r1 = 0
            r2 = 1
            if (r2 > r12) goto Lf
            r3 = 65536(0x10000, float:9.1835E-41)
            if (r12 >= r3) goto Lf
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r0 == 0) goto Lb4
            int r12 = r0.intValue()
            r0 = 443(0x1bb, float:6.21E-43)
            r3 = 6000(0x1770, float:8.408E-42)
            java.lang.String r4 = "whatismyip.help"
            java.net.Socket r12 = v3(r12, r0, r3, r4)
            java.lang.String r5 = ""
            if (r12 != 0) goto L26
        L24:
            r0 = r1
            goto L8b
        L26:
            javax.net.SocketFactory r6 = javax.net.ssl.SSLSocketFactory.getDefault()     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
            r6.getClass()     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
            javax.net.ssl.SSLSocketFactory r6 = (javax.net.ssl.SSLSocketFactory) r6     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
            java.net.Socket r2 = r6.createSocket(r12, r4, r0, r2)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
            r2.setSoTimeout(r3)     // Catch: java.lang.Throwable -> L7b
            java.io.OutputStream r0 = r2.getOutputStream()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "GET /txt HTTP/1.1\r\nHost: whatismyip.help\r\nUser-Agent: Киберпортал\r\nConnection: close\r\n\r\n"
            java.nio.charset.Charset r4 = defpackage.rd.b     // Catch: java.lang.Throwable -> L7b
            byte[] r3 = r3.getBytes(r4)     // Catch: java.lang.Throwable -> L7b
            r3.getClass()     // Catch: java.lang.Throwable -> L7b
            r0.write(r3)     // Catch: java.lang.Throwable -> L7b
            r0.flush()     // Catch: java.lang.Throwable -> L7b
            java.io.InputStream r0 = r2.getInputStream()     // Catch: java.lang.Throwable -> L7b
            r0.getClass()     // Catch: java.lang.Throwable -> L7b
            java.nio.charset.Charset r3 = defpackage.rd.a     // Catch: java.lang.Throwable -> L7b
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7b
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L7b
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7b
            r3 = 8192(0x2000, float:1.148E-41)
            r0.<init>(r4, r3)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = defpackage.nf0.I(r0)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "\r\n\r\n"
            java.lang.String r0 = defpackage.pw0.E0(r0, r3, r5)     // Catch: java.lang.Throwable -> L7b
            boolean r3 = defpackage.pw0.s0(r0)     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L71
            goto L72
        L71:
            r0 = r1
        L72:
            r2.close()     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
            r12.close()     // Catch: java.lang.Exception -> L8b
            goto L8b
        L79:
            r0 = move-exception
            goto L83
        L7b:
            r0 = move-exception
            r3 = r0
            throw r3     // Catch: java.lang.Throwable -> L7e
        L7e:
            r0 = move-exception
            defpackage.nf0.h(r2, r3)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
            throw r0     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L87
        L83:
            r12.close()     // Catch: java.lang.Exception -> L86
        L86:
            throw r0
        L87:
            r12.close()     // Catch: java.lang.Exception -> L24
            goto L24
        L8b:
            if (r0 != 0) goto L8e
            goto Lb4
        L8e:
            wu r12 = defpackage.xu.d(r0)
            if (r12 != 0) goto L95
            goto Lb4
        L95:
            java.lang.String r0 = r12.a
            boolean r0 = defpackage.xu.a(r0)
            uj0 r6 = new uj0
            if (r0 == 0) goto La3
            java.lang.String r1 = r12.a
            r7 = r1
            goto La4
        La3:
            r7 = r5
        La4:
            if (r0 == 0) goto La8
        La6:
            r8 = r5
            goto Lab
        La8:
            java.lang.String r5 = r12.a
            goto La6
        Lab:
            java.lang.String r9 = r12.c
            java.lang.String r10 = ""
            r11 = 1
            r6.<init>(r7, r8, r9, r10, r11)
            return r6
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.K1():uj0");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List K3(defpackage.fk0 r5) {
        /*
            r4 = this;
            java.util.List r0 = r5.a
            if (r0 == 0) goto Lb
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            goto L2d
        Lb:
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "https://dns.dns-ai.ru/dns-query"
            r3 = 0
            boolean r2 = defpackage.xw0.j0(r1, r2, r3)
            if (r2 != 0) goto L31
            java.lang.String r2 = "tls://dns.dns-ai.ru"
            boolean r1 = defpackage.xw0.j0(r1, r2, r3)
            if (r1 == 0) goto Lf
            goto L31
        L2d:
            boolean r5 = r5.c
            if (r5 == 0) goto L34
        L31:
            au r4 = defpackage.au.d
            return r4
        L34:
            java.util.List r5 = defpackage.dl0.a
            java.util.List r4 = r4.J3()
            r4.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L46:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r4.next()
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = defpackage.pw0.s0(r1)
            if (r2 != 0) goto L46
            r2 = 124(0x7c, float:1.74E-43)
            boolean r2 = defpackage.pw0.m0(r1, r2)
            if (r2 != 0) goto L46
            r2 = 44
            boolean r1 = defpackage.pw0.m0(r1, r2)
            if (r1 != 0) goto L46
            r5.add(r0)
            goto L46
        L6d:
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L76
            java.lang.String r4 = ""
            goto L85
        L76:
            r4 = 0
            r0 = 62
            java.lang.String r1 = "|"
            java.lang.String r4 = defpackage.ig.x0(r5, r1, r4, r0)
            java.lang.String r5 = "https://dns.dns-ai.ru/dns-query|"
            java.lang.String r4 = r5.concat(r4)
        L85:
            java.util.List r4 = defpackage.sn0.z(r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L92:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r4.next()
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = defpackage.pw0.s0(r1)
            if (r1 != 0) goto L92
            r5.add(r0)
            goto L92
        La9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.K3(fk0):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03f1 A[LOOP:7: B:181:0x03eb->B:183:0x03f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList L(defpackage.xj0 r36, defpackage.tf r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.L(xj0, tf, boolean):java.util.ArrayList");
    }

    public final boolean L0(tf tfVar) {
        String string;
        if (this.f1 == null && tfVar.O1(System.currentTimeMillis())) {
            return false;
        }
        if (this.f1 == null && (!this.e1 || !tf.N1(tfVar))) {
            return false;
        }
        String strM0 = M0(tfVar);
        Object obj = null;
        String strY0 = (strM0 == null || (string = pw0.L0(strM0).toString()) == null) ? null : pw0.y0(pw0.x0(string, "["), "]");
        if (strY0 == null) {
            strY0 = "";
        }
        String string2 = pw0.L0(N0(tfVar)).toString();
        Integer numO0 = O0(tfVar);
        if (!pw0.s0(strY0) && !pw0.s0(string2) && numO0 != null && new w30(1, 65535, 1).a(numO0.intValue())) {
            AtomicBoolean atomicBoolean = tf.B;
            Iterator it = tfVar.D1(null).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                m81 m81Var = (m81) next;
                if (xw0.d0(m81Var.c, string2) && pw0.y0(pw0.x0(pw0.L0(m81Var.d).toString(), "["), "]").equalsIgnoreCase(strY0) && m81Var.e == numO0.intValue()) {
                    obj = next;
                    break;
                }
            }
            m81 m81Var2 = (m81) obj;
            if (m81Var2 != null && tfVar.K1(m81Var2, System.currentTimeMillis()) < 2) {
                return false;
            }
        }
        return true;
    }

    public final Network L1(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        if (connectivityManager == null) {
            return null;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(4) && T2(connectivityManager, activeNetwork)) {
            return activeNetwork;
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        ArrayList arrayList = new ArrayList();
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities2 != null && networkCapabilities2.hasTransport(4)) {
                arrayList.add(network);
            }
        }
        Network network2 = (Network) ig.z0(arrayList, new lk0(new of(connectivityManager, 28, this), this, 21));
        if (network2 == null || !T2(connectivityManager, network2)) {
            return null;
        }
        return network2;
    }

    public final void L3(jj0 jj0Var, pg pgVar) throws JSONException, bm0 {
        Object rq0Var;
        vm0 vm0Var = new vm0(this);
        sm0 sm0VarC = vm0Var.c();
        List listF = vm0Var.f(vm0Var.c);
        if (sm0VarC != null && !listF.isEmpty()) {
            try {
                rq0Var = d5((ConnectivityManager) getSystemService(ConnectivityManager.class));
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (rq0Var instanceof rq0) {
                rq0Var = null;
            }
            pgVar.b();
            B5("PortalGateProbe", new sf0(sm0VarC, listF, vm0Var, this, (Network) rq0Var, jj0Var, 1));
            return;
        }
        z80 z80Var = z80.a;
        z80.c("Proton probe: мерить нечего — нет личности или списка кандидатов.");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", "failed");
        jSONObject.put("total", 0);
        jSONObject.put("done", 0);
        jSONObject.put("alive", 0);
        String string = jSONObject.toString();
        string.getClass();
        vm0.i(vm0Var.d, string);
        jj0Var.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int L4(defpackage.xj0 r33, defpackage.tf r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.util.List r40, java.lang.String r41, int r42, boolean r43, boolean r44, boolean r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.L4(xj0, tf, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, int, boolean, boolean, boolean):int");
    }

    public final void L5() throws JSONException, InterruptedException, IOException {
        I5(this, 2500L, false, 4);
        try {
            XrayBridge xrayBridge = XrayBridge.a;
            XrayBridge.g();
        } catch (Throwable th) {
            z80 z80Var = z80.a;
            gg0.q(th, new StringBuilder("Не удалось остановить ядро Xray: "));
        }
    }

    public final String M0(tf tfVar) {
        bk0 bk0Var = this.f1;
        if (bk0Var != null) {
            return bk0Var.a;
        }
        String strV0 = tfVar.v0();
        if (this.e1) {
            return strV0;
        }
        return null;
    }

    public final boolean M2(int i, long j, String str) {
        if (!pw0.s0(str) && 1 <= i && i < 65536) {
            String strA5 = A5(str, i);
            ConcurrentHashMap concurrentHashMap = this.D1;
            Long l = (Long) concurrentHashMap.get(strA5);
            if (l != null) {
                if (l.longValue() > j) {
                    return true;
                }
                concurrentHashMap.remove(strA5, l);
                return false;
            }
        }
        return false;
    }

    public final String M3() {
        Object rq0Var;
        Object next;
        if (!wa.m(this.H, "AWG Proton")) {
            return "";
        }
        String strM0 = pw0.M0(pw0.L0(this.t0).toString(), '[', ']');
        int i = this.u0;
        if (strM0.length() == 0 || 1 > i || i >= 65536) {
            return "";
        }
        try {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            vm0 vm0Var = new vm0(applicationContext);
            Iterator it = vm0Var.f(vm0Var.b).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                mm0 mm0Var = (mm0) next;
                if (a40.a(pw0.M0(pw0.L0(mm0Var.d).toString(), '[', ']'), strM0) && mm0Var.e == i) {
                    break;
                }
            }
            rq0Var = (mm0) next;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        mm0 mm0Var2 = (mm0) rq0Var;
        if (mm0Var2 == null) {
            return "";
        }
        Object obj = vm0.f;
        String str = mm0Var2.b;
        Locale locale = Locale.US;
        String strN = c40.n(locale, str, locale);
        if (strN.length() != 2) {
            strN = null;
        }
        if (strN == null) {
            strN = "??";
        }
        String str2 = strN.equals("??") ? null : strN;
        return str2 == null ? "" : str2;
    }

    public final String N0(tf tfVar) {
        bk0 bk0Var = this.f1;
        if (bk0Var != null) {
            return bk0Var.d;
        }
        String strW0 = tfVar.w0();
        if (!this.e1) {
            strW0 = null;
        }
        return strW0 == null ? "" : strW0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.m81 N1(defpackage.qj0 r12, defpackage.tf r13) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.N1(qj0, tf):m81");
    }

    public final boolean N2(int i, long j, String str, String str2, String str3) {
        if (1 <= i && i < 65536) {
            String strR0 = R0(i, str, str2, str3);
            ConcurrentHashMap concurrentHashMap = this.i1;
            Long l = (Long) concurrentHashMap.get(strR0);
            if (l != null) {
                if (l.longValue() > j) {
                    return true;
                }
                concurrentHashMap.remove(strR0, l);
                return false;
            }
        }
        return false;
    }

    public final void N3(tf tfVar, String str, boolean z) throws JSONException, IOException {
        boolean z2;
        long j;
        Integer numA0;
        Long lB0;
        Long lB02;
        Integer numA02;
        Integer numA03;
        Long lB03;
        Integer numA04;
        boolean zA2 = tfVar.a2();
        if (zA2 || z || this.O0 != null) {
            try {
                String domainBypassStats = Kiberportal.getDomainBypassStats();
                domainBypassStats.getClass();
                Map mapW = na0.W(hs0.E(new p8(5, domainBypassStats), new fi0(21)));
                boolean z3 = (I2(str) || S2(str)) ? false : true;
                String str2 = domainBypassStats + '|' + zA2 + '|' + z3 + '|' + this.N0 + '|' + str;
                if (z || !str2.equals(this.O0)) {
                    this.O0 = str2;
                    String str3 = (String) mapW.get("learned");
                    int iIntValue = (str3 == null || (numA04 = ww0.a0(str3, 10)) == null) ? 0 : numA04.intValue();
                    String str4 = (String) mapW.get("relayed");
                    long jLongValue = (str4 == null || (lB03 = ww0.b0(str4)) == null) ? 0L : lB03.longValue();
                    String str5 = (String) mapW.get("installed");
                    int iIntValue2 = (str5 == null || (numA03 = ww0.a0(str5, 10)) == null) ? 0 : numA03.intValue();
                    String str6 = (String) mapW.get("listeners");
                    int iIntValue3 = (str6 == null || (numA02 = ww0.a0(str6, 10)) == null) ? 0 : numA02.intValue();
                    String str7 = (String) mapW.get("dropped");
                    long jLongValue2 = (str7 == null || (lB02 = ww0.b0(str7)) == null) ? 0L : lB02.longValue();
                    String str8 = (String) mapW.get("quicSkipped");
                    if (str8 == null || (lB0 = ww0.b0(str8)) == null) {
                        z2 = zA2;
                        j = 0;
                    } else {
                        long jLongValue3 = lB0.longValue();
                        z2 = zA2;
                        j = jLongValue3;
                    }
                    boolean z4 = this.N0;
                    boolean z5 = z2;
                    String str9 = (String) mapW.get("relayState");
                    int iIntValue4 = (str9 == null || (numA0 = ww0.a0(str9, 10)) == null) ? 0 : numA0.intValue();
                    str.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("relay_state", iIntValue4);
                    jSONObject.put("learned", iIntValue);
                    jSONObject.put("relayed", jLongValue);
                    jSONObject.put("installed", iIntValue2);
                    jSONObject.put("listeners", iIntValue3);
                    jSONObject.put("dropped", jLongValue2);
                    jSONObject.put("quic_skipped", j);
                    jSONObject.put("enabled", z5);
                    jSONObject.put("transport_supported", z3);
                    jSONObject.put("dns_intercept", z4);
                    jSONObject.put("backend", str);
                    jSONObject.put("updated_at", System.currentTimeMillis());
                    AtomicFile atomicFile = tfVar.m;
                    String string = jSONObject.toString();
                    string.getClass();
                    tf.K5(atomicFile, string);
                }
            } catch (Throwable th) {
                z80 z80Var = z80.a;
                gg0.q(th, new StringBuilder("Счётчики обхода по доменам не прочитались: "));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:215:0x0521, code lost:
    
        r32 = r10;
        r27 = r11;
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0450  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.zj0 N4(int r37, defpackage.tf r38, java.util.List r39) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.InterruptedException, android.content.pm.PackageManager.NameNotFoundException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.N4(int, tf, java.util.List):zj0");
    }

    public final Integer O0(tf tfVar) {
        bk0 bk0Var = this.f1;
        Integer numValueOf = bk0Var != null ? Integer.valueOf(bk0Var.b) : null;
        if (numValueOf != null && new w30(1, 65535, 1).a(numValueOf.intValue())) {
            return numValueOf;
        }
        int iX0 = tfVar.x0();
        Integer numValueOf2 = Integer.valueOf(iX0);
        if (!this.e1 || 1 > iX0 || iX0 >= 65536) {
            return null;
        }
        return numValueOf2;
    }

    public final void O3(int i, int i2, tf tfVar, String str) {
        String string = pw0.L0(this.I).toString();
        if (string.length() <= 0 || xw0.j0(string, "Выпуск профилей", false)) {
            P3(tfVar, "Выпуск профилей " + i + '/' + i2 + ": " + str, false);
            z80 z80Var = z80.a;
            z80.c("Выпуск профилей: шаг " + i + '/' + i2 + " — " + str + '.');
        }
    }

    public final String O5(ArrayList arrayList) {
        int i;
        String str;
        if (arrayList.isEmpty()) {
            z80 z80Var = z80.a;
            z80.c("WARP quality diagnostics: ни одной завершённой попытки не собрано.");
            return "Диагностика завершена: данных нет";
        }
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (a40.a(((kk0) obj).f, "success") && (i = i + 1) < 0) {
                    jg.f0();
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            int i4 = ((kk0) obj2).i;
            Double dValueOf = i4 > 0 ? Double.valueOf(r7.j / i4) : null;
            if (dValueOf != null) {
                arrayList2.add(dValueOf);
            }
        }
        double dN0 = ig.n0(arrayList2);
        Double dValueOf2 = Double.valueOf(dN0);
        if (Double.isNaN(dN0)) {
            dValueOf2 = null;
        }
        double dDoubleValue = dValueOf2 != null ? dValueOf2.doubleValue() : 0.0d;
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            double d = ((kk0) obj3).k;
            Double dValueOf3 = Double.valueOf(d);
            if (Math.abs(d) > Double.MAX_VALUE || d <= 0.0d) {
                dValueOf3 = null;
            }
            if (dValueOf3 != null) {
                arrayList3.add(dValueOf3);
            }
        }
        double dN02 = ig.n0(arrayList3);
        Double dValueOf4 = Double.valueOf(dN02);
        if (Double.isNaN(dN02)) {
            dValueOf4 = null;
        }
        double dDoubleValue2 = dValueOf4 != null ? dValueOf4.doubleValue() : 0.0d;
        ug0 ug0VarL0 = l0("PORT", arrayList, new oc0(21), new oc0(22));
        String str2 = (String) ug0VarL0.d;
        double dDoubleValue3 = ((Number) ug0VarL0.e).doubleValue();
        ug0 ug0VarL02 = l0("MODE", arrayList, new oc0(23), new oc0(24));
        String str3 = (String) ug0VarL02.d;
        double dDoubleValue4 = ((Number) ug0VarL02.e).doubleValue();
        ug0 ug0VarL03 = l0("ENDPOINT/SNI", arrayList, new oc0(25, this), new oc0(26));
        String str4 = (String) ug0VarL03.d;
        double dDoubleValue5 = ((Number) ug0VarL03.e).doubleValue();
        z80 z80Var2 = z80.a;
        StringBuilder sb = new StringBuilder("WARP quality diagnostics totals: attempts=");
        sb.append(arrayList.size());
        sb.append(", success=");
        sb.append(i);
        sb.append(", coverage=");
        sb.append(String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue * 100.0d)}, 1)));
        sb.append("%, avgPing=");
        int i6 = (int) dDoubleValue2;
        Object objValueOf = i6 > 0 ? Integer.valueOf(i6) : null;
        if (objValueOf == null) {
            objValueOf = "-";
        }
        sb.append(objValueOf);
        sb.append("ms.");
        z80.c(sb.toString());
        z80.c("WARP quality diagnostics factor: " + str2);
        z80.c("WARP quality diagnostics factor: " + str3);
        z80.c("WARP quality diagnostics factor: " + str4);
        List listG0 = ig.G0(jg.c0(new ug0("порт", Double.valueOf(dDoubleValue3)), new ug0("стратегия", Double.valueOf(dDoubleValue4)), new ug0("endpoint/SNI", Double.valueOf(dDoubleValue5))), new xk0(0));
        ug0 ug0Var = (ug0) ig.s0(listG0);
        ug0 ug0Var2 = (ug0) ig.u0(listG0, 1);
        Object obj4 = ug0Var.e;
        Object obj5 = ug0Var.d;
        if (((Number) obj4).doubleValue() <= 0.0d) {
            str = "данных для изоляции причины недостаточно";
        } else if (ug0Var2 == null || ((Number) ug0Var.e).doubleValue() >= ((Number) ug0Var2.e).doubleValue() + 8.0d) {
            str = "сильнее всего качество зависит от фактора: " + ((String) obj5);
        } else {
            str = "влияют сразу несколько факторов, сильнее всего " + ((String) obj5) + " и " + ((String) ug0Var2.d);
        }
        return "Диагностика завершена: ".concat(str);
    }

    public final List P(Integer num, int i, String str, tf tfVar) {
        int iIntValue;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = L0(tfVar) && !P0(tfVar).equalsIgnoreCase("MASQUE");
        Integer numO0 = O0(tfVar);
        Integer num2 = (numO0 == null || 1 > (iIntValue = numO0.intValue()) || iIntValue >= 65536 || !z) ? null : numO0;
        if (num2 != null) {
            linkedHashSet.add(num2);
        }
        ArrayList arrayListW5 = w5(tfVar);
        ArrayList arrayList = new ArrayList();
        int size = arrayListW5.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListW5.get(i2);
            i2++;
            if (!xw0.d0(((m81) obj).b, "masque")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kg.h0(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList2.add(Integer.valueOf(((m81) obj2).e));
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            int iIntValue2 = ((Number) obj3).intValue();
            if (1 <= iIntValue2 && iIntValue2 < 65536) {
                arrayList3.add(obj3);
            }
        }
        int size4 = arrayList3.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList3.get(i5);
            i5++;
            linkedHashSet.add(Integer.valueOf(((Number) obj4).intValue()));
        }
        List listD1 = tfVar.D1(null);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : listD1) {
            if (!xw0.d0(((m81) obj5).b, "masque")) {
                arrayList4.add(obj5);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList4.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList4.get(i6);
            i6++;
            og.i0(tfVar.I5((m81) obj6), arrayList5);
        }
        List listO5 = tfVar.o5(arrayList5, null);
        ArrayList arrayList6 = new ArrayList(kg.h0(listO5, 10));
        Iterator it = listO5.iterator();
        while (it.hasNext()) {
            arrayList6.add(Integer.valueOf(((j81) it.next()).a));
        }
        List listH0 = ig.H0(ig.M0(ig.O0(arrayList6)), 14);
        Iterator it2 = listH0.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((Number) it2.next()).intValue()));
        }
        if (num != null && new w30(1, 65535, 1).a(num.intValue())) {
            linkedHashSet.add(num);
        }
        if (1 <= i && i < 65536 && !str.equalsIgnoreCase("MASQUE")) {
            linkedHashSet.add(Integer.valueOf(i));
        }
        linkedHashSet.add(988);
        Iterator it3 = c6().iterator();
        while (it3.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((Number) it3.next()).intValue()));
        }
        return ig.G0(linkedHashSet, new nk0(num2, listH0, num, this, i));
    }

    public final String P0(tf tfVar) {
        bk0 bk0Var = this.f1;
        if (bk0Var != null) {
            return bk0Var.c;
        }
        String strY0 = tfVar.y0();
        if (!this.e1) {
            strY0 = null;
        }
        return strY0 == null ? "" : strY0;
    }

    public final void P1() {
        try {
            stopForeground(1);
        } catch (Exception unused) {
        }
    }

    public final void P3(tf tfVar, String str, boolean z) {
        String string = pw0.L0(str).toString();
        this.J = z && string.length() > 0;
        if (a40.a(this.I, string)) {
            return;
        }
        this.I = string;
        tfVar.S4(string);
        if (pw0.s0(f2)) {
            return;
        }
        tf.y4(tfVar, f2, g2, this.F, this.G, this.H, string, 64);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x02fd, code lost:
    
        L5();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04c8, code lost:
    
        r31.W = r6;
        r31.X = r6;
        r31.Y = -1;
        r32.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04da, code lost:
    
        if (r32.G(defpackage.ig.M0(r12)) == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04dc, code lost:
    
        r0 = (java.lang.String) defpackage.ig.t0(r32.y1());
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04e6, code lost:
    
        if (r0 == null) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04e8, code lost:
    
        r32.f5(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x04f1, code lost:
    
        if (defpackage.a40.a(com.kiberportal.lite.PortalVpnService.f2, "CONNECTED") == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04f7, code lost:
    
        if (l2(r31) != false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04fc, code lost:
    
        if (r16 != 0) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x04fe, code lost:
    
        r0 = defpackage.z80.a;
        defpackage.z80.c("Ни один профиль VLESS не ответил. Других протоколов в этом режиме нет.");
        P3(r32, "Ни один профиль VLESS не ответил.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x050d, code lost:
    
        r0 = defpackage.z80.a;
        defpackage.z80.c("VLESS: круг пройден целиком, ни один профиль не удержал трафик. Других протоколов в этом режиме нет.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0515, code lost:
    
        r31.W = false;
        r31.X = false;
        r31.Y = -1;
        r32.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0527, code lost:
    
        if (r32.G(defpackage.ig.M0(r12)) == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0529, code lost:
    
        r0 = (java.lang.String) defpackage.ig.t0(r32.y1());
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0533, code lost:
    
        if (r0 == null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0535, code lost:
    
        r32.f5(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x053e, code lost:
    
        if (defpackage.a40.a(com.kiberportal.lite.PortalVpnService.f2, "CONNECTED") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0544, code lost:
    
        if (l2(r31) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x018e, code lost:
    
        r0 = defpackage.z80.a;
        defpackage.z80.c("VLESS: за 75 с живого узла не нашлось (пройдено " + r15 + " из " + r5.size() + "). Уходим в запасную цепочку.");
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x035e A[Catch: all -> 0x028d, TryCatch #4 {all -> 0x028d, blocks: (B:61:0x0176, B:63:0x017a, B:74:0x01ba, B:76:0x0244, B:78:0x0268, B:80:0x026e, B:83:0x0291, B:84:0x0299, B:86:0x029d, B:88:0x02a3, B:90:0x02a7, B:171:0x0473, B:173:0x0477, B:176:0x047f, B:178:0x0488, B:93:0x02b8, B:96:0x02c1, B:111:0x0303, B:129:0x0350, B:130:0x0358, B:132:0x035e, B:137:0x0371, B:142:0x037b, B:144:0x0381, B:158:0x041b, B:160:0x0426, B:161:0x0433, B:165:0x043d, B:167:0x0451, B:135:0x036d, B:116:0x031a, B:117:0x0327, B:119:0x032d, B:121:0x033b, B:124:0x0344, B:125:0x0348, B:169:0x0462, B:77:0x0252, B:202:0x04fe, B:204:0x050d), top: B:236:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x037b A[Catch: all -> 0x028d, TryCatch #4 {all -> 0x028d, blocks: (B:61:0x0176, B:63:0x017a, B:74:0x01ba, B:76:0x0244, B:78:0x0268, B:80:0x026e, B:83:0x0291, B:84:0x0299, B:86:0x029d, B:88:0x02a3, B:90:0x02a7, B:171:0x0473, B:173:0x0477, B:176:0x047f, B:178:0x0488, B:93:0x02b8, B:96:0x02c1, B:111:0x0303, B:129:0x0350, B:130:0x0358, B:132:0x035e, B:137:0x0371, B:142:0x037b, B:144:0x0381, B:158:0x041b, B:160:0x0426, B:161:0x0433, B:165:0x043d, B:167:0x0451, B:135:0x036d, B:116:0x031a, B:117:0x0327, B:119:0x032d, B:121:0x033b, B:124:0x0344, B:125:0x0348, B:169:0x0462, B:77:0x0252, B:202:0x04fe, B:204:0x050d), top: B:236:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041b A[Catch: all -> 0x028d, TRY_ENTER, TryCatch #4 {all -> 0x028d, blocks: (B:61:0x0176, B:63:0x017a, B:74:0x01ba, B:76:0x0244, B:78:0x0268, B:80:0x026e, B:83:0x0291, B:84:0x0299, B:86:0x029d, B:88:0x02a3, B:90:0x02a7, B:171:0x0473, B:173:0x0477, B:176:0x047f, B:178:0x0488, B:93:0x02b8, B:96:0x02c1, B:111:0x0303, B:129:0x0350, B:130:0x0358, B:132:0x035e, B:137:0x0371, B:142:0x037b, B:144:0x0381, B:158:0x041b, B:160:0x0426, B:161:0x0433, B:165:0x043d, B:167:0x0451, B:135:0x036d, B:116:0x031a, B:117:0x0327, B:119:0x032d, B:121:0x033b, B:124:0x0344, B:125:0x0348, B:169:0x0462, B:77:0x0252, B:202:0x04fe, B:204:0x050d), top: B:236:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean P4(defpackage.tf r32, int r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.P4(tf, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0124 A[EDGE_INSN: B:46:0x011d->B:49:0x0124 BREAK  A[LOOP:4: B:42:0x0109->B:144:?]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P5(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.P5(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Q(defpackage.z71 r7, java.lang.Boolean r8) {
        /*
            r6 = this;
            int r0 = r6.G
            r1 = 0
            if (r7 == 0) goto L8
            int r2 = r7.e
            goto L9
        L8:
            r2 = r1
        L9:
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r6.F
            if (r7 == 0) goto L14
            int r3 = r7.d
            goto L15
        L14:
            r3 = r1
        L15:
            int r2 = java.lang.Math.max(r2, r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r4 = 0
            if (r0 <= 0) goto L21
            goto L22
        L21:
            r3 = r4
        L22:
            if (r3 == 0) goto L29
            int r3 = r3.intValue()
            goto L2c
        L29:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L2c:
            if (r2 <= r3) goto L2f
            r2 = r3
        L2f:
            r6.F = r2
            r6.G = r0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r6 = r6.intValue()
            int r0 = r0.intValue()
            if (r7 == 0) goto L48
            java.lang.String r7 = r7.c
            goto L49
        L48:
            r7 = r4
        L49:
            if (r7 != 0) goto L4d
            java.lang.String r7 = ""
        L4d:
            java.lang.CharSequence r7 = defpackage.pw0.L0(r7)
            java.lang.String r7 = r7.toString()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r2 = defpackage.a40.a(r8, r2)
            java.lang.String r3 = "Адаптация остановлена"
            if (r2 == 0) goto L60
            goto L84
        L60:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = defpackage.a40.a(r8, r2)
            java.lang.String r5 = "Проверка остановлена"
            if (r2 == 0) goto L6c
        L6a:
            r3 = r5
            goto L84
        L6c:
            if (r8 != 0) goto Lc0
            java.util.Locale r8 = java.util.Locale.getDefault()
            r8.getClass()
            java.lang.String r8 = r7.toLowerCase(r8)
            r8.getClass()
            java.lang.String r2 = "адаптац"
            boolean r8 = defpackage.pw0.l0(r8, r2, r1)
            if (r8 == 0) goto L6a
        L84:
            if (r0 <= 0) goto La5
            if (r6 <= 0) goto La5
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            java.lang.String r8 = " на "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " из "
            r7.append(r6)
            r7.append(r0)
            java.lang.String r6 = r7.toString()
            return r6
        La5:
            if (r0 <= 0) goto Lbc
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r7 = " на 0 из "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            return r6
        Lbc:
            defpackage.pw0.s0(r7)
            return r3
        Lc0:
            defpackage.s7.s()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.Q(z71, java.lang.Boolean):java.lang.String");
    }

    public final long Q0() {
        if (n2(this)) {
            return 0L;
        }
        if (n4() && I2(g2)) {
            return 8000L;
        }
        if (n4()) {
            return 6000L;
        }
        return I2(g2) ? D2() ? 18000L : 12000L : D2() ? 12000L : 9000L;
    }

    public final void Q1() throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorEstablish = new VpnService.Builder(this).setSession("PortalWARP").setMtu(1280).addAddress("169.254.254.1", 32).addRoute("169.254.254.1", 32).establish();
            if (parcelFileDescriptorEstablish != null) {
                parcelFileDescriptorEstablish.close();
            }
            z80 z80Var = z80.a;
            z80.c("Системный VPN-стек принудительно сброшен.");
        } catch (Exception e) {
            z80 z80Var2 = z80.a;
            gg0.m(e, new StringBuilder("Принудительный сброс VPN-стека не удался: "));
        }
    }

    public final void Q3(int i, tf tfVar, List list) throws JSONException, IOException {
        String strQ1;
        if (!tfVar.p1() || list.isEmpty()) {
            this.Z = null;
            tfVar.c5(null, null);
            tfVar.h5(null);
            return;
        }
        if (tfVar.s1().equals("custom")) {
            strQ1 = tfVar.q1();
        } else {
            int size = list.size();
            if (size < 1) {
                size = 1;
            }
            int i2 = i % size;
            strQ1 = (String) ig.u0(list, i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31)));
            if (strQ1 == null) {
                strQ1 = "";
            }
        }
        String str = this.Z;
        this.Z = !pw0.s0(strQ1) ? strQ1 : null;
        tfVar.c5(!pw0.s0(strQ1) ? strQ1 : null, tfVar.s1().equals("custom") ? "custom" : "russia");
        tfVar.h5(pw0.s0(strQ1) ? null : strQ1);
        if (pw0.s0(strQ1) || strQ1.equalsIgnoreCase(str)) {
            return;
        }
        z80 z80Var = z80.a;
        z80.c("WARP маскировка: текущий fake host = ".concat(strQ1));
    }

    public final void Q4(tf tfVar, String str) {
        AlarmManager alarmManager;
        if ((a40.a(str, "CONNECTING") || a40.a(str, "CONNECTED")) && tfVar.Z() && tfVar.Z0() != null && (alarmManager = (AlarmManager) getSystemService(AlarmManager.class)) != null) {
            Context applicationContext = getApplicationContext();
            Intent intent = new Intent(getApplicationContext(), (Class<?>) PortalVpnService.class);
            intent.setAction("BACKGROUND_HEARTBEAT");
            PendingIntent service = PendingIntent.getService(applicationContext, 4515, intent, 201326592);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zD2 = D2();
            long j = 45000;
            if (a40.a(str, "CONNECTING")) {
                if (!zD2) {
                    j = 30000;
                }
            } else if (!a40.a(str, "CONNECTED") || zD2) {
                j = 120000;
            }
            alarmManager.setAndAllowWhileIdle(2, jElapsedRealtime + j, service);
        }
    }

    public final void Q5() {
        this.o1.removeCallbacks(this.t1);
        this.p1 = "";
        this.q1 = -1L;
        this.r1 = -1L;
        this.s1 = 0L;
        if (a40.a(f2, "CONNECTED") && new tf(this).b.getBoolean("notification_details_enabled", true)) {
            this.o1.postDelayed(this.t1, this.g);
        }
    }

    public final void R1(String str, Thread thread, boolean z) {
        this.C = SystemClock.elapsedRealtime();
        z80 z80Var = z80.a;
        StringBuilder sbK = gg0.k("force-stop tun2proxy (", str, "): поток жив=");
        sbK.append(thread != null ? Boolean.valueOf(thread.isAlive()) : null);
        sbK.append(", wasActive=");
        sbK.append(z);
        sbK.append(", код выхода=");
        sbK.append(this.x);
        sbK.append(". После вызова процесс :vpn обречён — новую сессию в нём поднимать нельзя.");
        z80.c(sbK.toString());
        try {
            dn0 dn0Var = ProxyVpnService.Companion;
            fi0 fi0Var = new fi0(22);
            dn0Var.getClass();
            dn0.a(fi0Var);
        } catch (Throwable th) {
            z80 z80Var2 = z80.a;
            gg0.q(th, new StringBuilder("[tun2proxy] force-stop не удался: "));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R4(final java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.R4(java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S4(java.lang.String r5) {
        /*
            r4 = this;
            r4.c1 = r5
            android.os.Handler r0 = r4.b1
            ai0 r4 = r4.d1
            r0.removeCallbacks(r4)
            int r1 = r5.hashCode()
            r2 = 450(0x1c2, double:2.223E-321)
            switch(r1) {
                case -2074565600: goto L64;
                case -2016629739: goto L58;
                case -1765444987: goto L4f;
                case -1588979013: goto L43;
                case -859982957: goto L37;
                case 330730077: goto L2b;
                case 545151501: goto L1f;
                case 2146207517: goto L13;
                default: goto L12;
            }
        L12:
            goto L6c
        L13:
            java.lang.String r1 = "background-heartbeat"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L1c
            goto L6c
        L1c:
            r2 = 350(0x15e, double:1.73E-321)
            goto L6e
        L1f:
            java.lang.String r1 = "watchdog"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L28
            goto L6c
        L28:
            r2 = 800(0x320, double:3.953E-321)
            goto L6e
        L2b:
            java.lang.String r1 = "health-followup"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L34
            goto L6c
        L34:
            r2 = 650(0x28a, double:3.21E-321)
            goto L6e
        L37:
            java.lang.String r1 = "underlying-loss"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L40
            goto L6c
        L40:
            r2 = 250(0xfa, double:1.235E-321)
            goto L6e
        L43:
            java.lang.String r1 = "device-wake"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L4c
            goto L6c
        L4c:
            r2 = 900(0x384, double:4.447E-321)
            goto L6e
        L4f:
            java.lang.String r1 = "underlying-change-connecting"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6e
            goto L6c
        L58:
            java.lang.String r1 = "wake-followup"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L61
            goto L6c
        L61:
            r2 = 1000(0x3e8, double:4.94E-321)
            goto L6e
        L64:
            java.lang.String r1 = "underlying-change"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6e
        L6c:
            r2 = 1800(0x708, double:8.893E-321)
        L6e:
            r0.postDelayed(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.S4(java.lang.String):void");
    }

    public final void S5(tf tfVar) {
        if (this.R) {
            return;
        }
        this.R = true;
        tfVar.H2(9000L);
        l(12000L);
        B5("PortalNetworkReconnect", new wz(this, 4, tfVar));
    }

    public final boolean T2(ConnectivityManager connectivityManager, Network network) {
        NetworkCapabilities networkCapabilities;
        if (connectivityManager == null || network == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || !networkCapabilities.hasTransport(4)) {
            return false;
        }
        int iOrdinal = s0(networkCapabilities).ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return o2();
            }
            s7.s();
        }
        return false;
    }

    public final boolean T5(tf tfVar, String str, String str2, boolean z) throws JSONException, IOException {
        Object obj = dg0.a;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        int iOrdinal = dg0.m(applicationContext, new pf(1, this, PortalVpnService.class, "logOperaProxyManagerMessage", "logOperaProxyManagerMessage(Ljava/lang/String;)V", 0, 0, 23), z ? "регистрации Opera через WARP-bootstrap" : "фоновой проверки Opera через активный WARP", str, null, z ? 11000L : 9000L, Integer.valueOf(z ? 4 : 3), null, false, 0, null, new wh0(this, 5), 3872).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            List listL0 = tfVar.L0(str);
            z80 z80Var = z80.a;
            StringBuilder sbK = gg0.k("Opera ", str2, " registration/discovery через текущий WARP успешны. Кэш endpoints: ");
            sbK.append(listL0.size());
            sbK.append('.');
            z80.c(sbK.toString());
            dg0.M(new pf(1, this, PortalVpnService.class, "logOperaProxyManagerMessage", "logOperaProxyManagerMessage(Ljava/lang/String;)V", 0, 0, 22));
            tfVar.c5(null, null);
            return true;
        }
        if (iOrdinal != 2) {
            s7.s();
            return false;
        }
        Integer numR = dg0.r();
        if ((numR != null && numR.intValue() == 801) || ((numR != null && numR.intValue() == 500) || (numR != null && numR.intValue() == 502))) {
            z80 z80Var2 = z80.a;
            z80.c("Opera " + str2 + " даже через текущий WARP вернула code=" + numR + ". Пытаемся хотя бы добыть pinned endpoints через list-proxies.");
        } else {
            z80 z80Var3 = z80.a;
            gg0.o("Opera ", str2, " ensureReady через текущий WARP не дал рабочего proxy.");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List U1(defpackage.tf r44) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.U1(tf):java.util.List");
    }

    public final boolean U2(tf tfVar, qj0 qj0Var, long j) {
        ck0 ck0Var = qj0Var.c;
        if (a40.a(ck0Var.b, "masque")) {
            return false;
        }
        return N2(qj0Var.b, j, ck0Var.b, ck0Var.a, qj0Var.a) || tfVar.v2(ck0Var.b, ck0Var.a, qj0Var.a, qj0Var.b, qj0Var.g, j) || tfVar.v2(ck0Var.b, ck0Var.a, qj0Var.a, qj0Var.b, null, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        if (defpackage.rm0.g(r3) == false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U4(java.lang.String r11) {
        /*
            r10 = this;
            u70 r0 = defpackage.u70.a
            t70 r0 = r0.e(r10)
            boolean r1 = r0.e
            if (r1 == 0) goto La1
            boolean r0 = r0.n
            if (r0 != 0) goto L10
            goto La1
        L10:
            r0 = 1
            java.util.concurrent.atomic.AtomicBoolean r1 = r10.r
            r2 = 0
            boolean r0 = r1.compareAndSet(r2, r0)
            if (r0 != 0) goto L1c
            goto La1
        L1c:
            vm0 r0 = new vm0
            android.content.Context r3 = r10.getApplicationContext()
            r3.getClass()
            r0.<init>(r3)
            android.util.AtomicFile r3 = r0.a
            java.lang.String r3 = r0.d(r3)
            r4 = 0
            if (r3 == 0) goto L59
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L42
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L42
            java.lang.String r3 = "bg_failed_at"
            long r6 = r6.optLong(r3, r4)     // Catch: java.lang.Throwable -> L42
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L42
            goto L49
        L42:
            r3 = move-exception
            rq0 r6 = new rq0
            r6.<init>(r3)
            r3 = r6
        L49:
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            boolean r7 = r3 instanceof defpackage.rq0
            if (r7 == 0) goto L52
            r3 = r6
        L52:
            java.lang.Number r3 = (java.lang.Number) r3
            long r6 = r3.longValue()
            goto L5a
        L59:
            r6 = r4
        L5a:
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 > 0) goto L60
            r6 = r4
            goto L69
        L60:
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r6
            r6 = 900000(0xdbba0, double:4.44659E-318)
            long r6 = r6 - r8
        L69:
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 > 0) goto L9e
            java.util.concurrent.atomic.AtomicBoolean r3 = defpackage.rm0.a
            java.util.concurrent.atomic.AtomicBoolean r3 = defpackage.rm0.a
            boolean r3 = r3.get()
            if (r3 != 0) goto L9e
            android.content.Context r3 = r10.getApplicationContext()
            r3.getClass()
            boolean r3 = defpackage.rm0.f(r3)
            if (r3 == 0) goto L92
            android.content.Context r3 = r10.getApplicationContext()
            r3.getClass()
            boolean r3 = defpackage.rm0.g(r3)
            if (r3 != 0) goto L92
            goto L9e
        L92:
            d80 r1 = new d80
            r2 = 5
            r1.<init>(r10, r11, r0, r2)
            java.lang.String r10 = "PortalGateBackfill"
            B5(r10, r1)
            return
        L9e:
            r1.set(r2)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.U4(java.lang.String):void");
    }

    public final boolean U5(int i, tf tfVar, String str) throws JSONException, InterruptedException, IOException {
        Thread thread;
        String strC = np0.c(str);
        boolean z = false;
        if ((strC.equals("eu") || strC.equals("us")) && z2(i) && !this.K1) {
            if (np0.a(tfVar.s0())) {
                z80 z80Var = z80.a;
                StringBuilder sb = new StringBuilder("Opera ");
                Locale locale = Locale.US;
                locale.getClass();
                String upperCase = strC.toUpperCase(locale);
                upperCase.getClass();
                sb.append(upperCase);
                sb.append(" не поднялась, но регион выбран явно: временный WARP-bootstrap не запускаем. Подмена протокола допустима только в «Авто».");
                z80.c(sb.toString());
                if (!a40.a(f2, "CONNECTED")) {
                    String upperCase2 = strC.toUpperCase(locale);
                    upperCase2.getClass();
                    P3(tfVar, upperCase2.concat(" не подключается: узлы Opera не отвечают. Выбранный регион на WARP не меняем — переключитесь на «Авто», если это допустимо."), false);
                    return false;
                }
            } else {
                Object obj = dg0.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = tfVar.b.getLong("opera_bootstrap_warp_started_at", 0L);
                if (j > 0 && jCurrentTimeMillis - j < 75000) {
                    z80 z80Var2 = z80.a;
                    z80.c("WARP-bootstrap для Opera недавно уже запускался. Повтор не делаем, чтобы не уйти в цикл.");
                    return false;
                }
                tfVar.Q();
                g71 g71VarB2 = tfVar.B2();
                if (g71VarB2 == null) {
                    z80 z80Var3 = z80.a;
                    z80.c("WARP-bootstrap для Opera невозможен: нет сохранённой WARP-конфигурации.");
                    return false;
                }
                z80 z80Var4 = z80.a;
                StringBuilder sb2 = new StringBuilder("Opera ");
                Locale locale2 = Locale.US;
                locale2.getClass();
                String upperCase3 = strC.toUpperCase(locale2);
                upperCase3.getClass();
                sb2.append(upperCase3);
                sb2.append(" вернула code=");
                sb2.append(dg0.r());
                sb2.append(". Коротко поднимаем WARP только для discovery Opera endpoints; после discovery переключимся обратно на Opera напрямую.");
                z80.c(sb2.toString());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                tfVar.b.edit().putString("opera_bootstrap_warp_pending_region", np0.c(strC)).putLong("opera_bootstrap_warp_pending_until", 120000 + jCurrentTimeMillis2).putLong("opera_bootstrap_warp_started_at", jCurrentTimeMillis2).commit();
                tfVar.t();
                z = true;
                if (!this.B && (((thread = this.w) == null || !thread.isAlive()) && !I2(g2))) {
                    int iZ = z();
                    this.J1 = iZ;
                    B5("PortalConnectWarpBootstrap", new wi0(this, g71VarB2, tfVar, iZ));
                    Y1 = true;
                    return true;
                }
                this.D = true;
                tfVar.H2(16000L);
                String str2 = g71VarB2.a;
                String str3 = g71VarB2.c;
                String str4 = g71VarB2.d;
                String str5 = g71VarB2.e;
                String str6 = g71VarB2.f;
                String str7 = g71VarB2.g;
                int iX0 = tfVar.x0();
                Integer numValueOf = Integer.valueOf(iX0);
                if (1 > iX0 || iX0 >= 65536) {
                    numValueOf = null;
                }
                pq0 pq0Var = new pq0("warp", "ru", str2, str3, str4, str5, str6, str7, numValueOf, tfVar.y0());
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                SharedPreferences.Editor editorEdit = tfVar.b.edit();
                editorEdit.putString("pending_warp_bootstrap_restart_json", tf.P(pq0Var));
                editorEdit.putLong("pending_warp_bootstrap_restart_until", jCurrentTimeMillis3 + 30000);
                editorEdit.commit();
                z80.c("Подготовили WARP-bootstrap к запуску после полного teardown текущего Opera-сеанса.");
                u0(this, 26);
            }
        }
        return z;
    }

    public final String V0(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        String str;
        Network[] allNetworks;
        String string;
        if (connectivityManager == null) {
            return "ConnectivityManager недоступен";
        }
        try {
            activeNetwork = connectivityManager.getActiveNetwork();
        } catch (Throwable unused) {
            activeNetwork = null;
        }
        NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
        int i = 4;
        if (activeNetwork == null) {
            str = "нет";
        } else if (networkCapabilities == null) {
            str = j3(activeNetwork) + "/без caps";
        } else {
            str = j3(activeNetwork) + "/vpn=" + networkCapabilities.hasTransport(4);
        }
        try {
            allNetworks = connectivityManager.getAllNetworks();
            allNetworks.getClass();
        } catch (Throwable unused2) {
            allNetworks = new Network[0];
        }
        ArrayList arrayList = new ArrayList();
        int length = allNetworks.length;
        int i2 = 0;
        while (i2 < length) {
            Network network = allNetworks[i2];
            NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities2 != null && networkCapabilities2.hasTransport(i)) {
                String string2 = networkCapabilities2.toString();
                string2.getClass();
                String strE1 = E1(networkCapabilities2);
                StringBuilder sb = new StringBuilder("id=");
                network.getClass();
                sb.append(j3(network));
                sb.append(" ownerUid=");
                Object objD1 = D1(networkCapabilities2);
                if (objD1 == null) {
                    objD1 = "нет";
                }
                sb.append(objD1);
                sb.append(" uidЕстьВСтроке=");
                sb.append(pw0.l0(string2, "OwnerUid", false) || pw0.l0(string2, "EstablishingAppUid", false));
                sb.append(" метка=");
                sb.append(pw0.s0(strE1) ? "пусто" : pw0.J0(strE1, 48));
                sb.append(" владелец=");
                sb.append(s0(networkCapabilities2));
                sb.append(" неЧужая=");
                sb.append(T2(connectivityManager, network));
                string = sb.toString();
            } else {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
            i2++;
            i = 4;
        }
        StringBuilder sb2 = new StringBuilder("наш uid=");
        sb2.append(getApplicationInfo().uid);
        sb2.append(", active=");
        sb2.append(str);
        sb2.append(", сетей=");
        sb2.append(allNetworks.length);
        sb2.append(", VPN-сетей=");
        sb2.append(arrayList.size());
        sb2.append(" [");
        sb2.append(ig.x0(arrayList, " | ", null, 62));
        sb2.append("], findCurrentVpnNetwork=");
        Network networkL1 = L1(connectivityManager);
        sb2.append(networkL1 != null ? Integer.valueOf(j3(networkL1)) : "null");
        sb2.append(", локальныеПризнаки=");
        sb2.append(o2());
        return sb2.toString();
    }

    public final pj0 V1(qj0 qj0Var, boolean z, boolean z2, boolean z3) {
        boolean z4;
        long jMax;
        long j;
        long jMax2;
        long jMin;
        long j2;
        int i;
        ck0 ck0Var = qj0Var.c;
        int i2 = qj0Var.b;
        String str = qj0Var.d;
        if (a40.a(ck0Var.b, "masque")) {
            boolean zA = a40.a(str, "last-success-exact");
            boolean zA2 = a40.a(str, "last-success");
            boolean zA3 = a40.a(str, "verified-config");
            if (P2(i2) && (zA3 || zA || zA2)) {
                z = true;
            }
            long jMin2 = zA ? 12000L : zA2 ? 10000L : 8000L;
            long j3 = zA ? 15000L : zA2 ? 12500L : 10500L;
            long j4 = zA ? 7000L : zA2 ? 5500L : 4000L;
            int iMin = (zA || zA2) ? 3 : 2;
            long j5 = zA ? 1200L : 1000L;
            long j6 = 5800;
            if (z3) {
                long j7 = zA ? 4800L : zA2 ? 4300L : zA3 ? 3800L : 3300L;
                if (zA) {
                    j3 = 5800;
                } else if (zA2) {
                    j3 = 5200;
                } else {
                    j3 = zA3 ? 4700L : 4300L;
                }
                long j8 = zA ? 3000L : zA2 ? 2800L : zA3 ? 2500L : 2200L;
                iMin = (zA || zA2) ? 2 : 1;
                jMin = j8;
                jMin2 = j7;
                jMax2 = (zA3 || zA || zA2) ? 650L : 750L;
            } else {
                jMax2 = j5;
                jMin = j4;
            }
            long jMin3 = j3;
            if (z3 && z) {
                if (zA) {
                    j6 = 6800;
                } else if (zA2) {
                    j6 = 6300;
                }
                jMin2 = Math.max(jMin2, j6);
                jMin3 = Math.max(jMin3, zA ? 8200L : zA2 ? 7700L : 7100L);
                jMin = Math.max(jMin, zA ? 5200L : zA2 ? 4900L : 4600L);
                iMin = Math.max(iMin, 3);
                j2 = 900;
                jMax2 = Math.max(jMax2, 900L);
            } else {
                j2 = 900;
            }
            if (z2) {
                jMin2 = Math.min(jMin2, 2800L);
                jMin3 = Math.min(jMin3, 5000L);
                jMin = Math.min(jMin, 2400L);
                iMin = Math.min(iMin, 1);
                jMax2 = Math.min(jMax2, 650L);
            }
            long j9 = jMin3;
            long j10 = jMin;
            long j11 = jMin2;
            if (X1()) {
                int iMin2 = (zA || zA2 || zA3) ? Math.min(iMin, 2) : 1;
                jMax2 = Math.max(jMax2, (z3 || z2) ? j2 : 1250L);
                i = iMin2;
            } else {
                i = iMin;
            }
            return new pj0(j11, j9, j10, i, jMax2);
        }
        String lowerCase = ck0Var.a.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        z = xw0.j0(lowerCase, "warp-awg", false) || xw0.j0(lowerCase, "warp-v", false) || lowerCase.equals("reserved-only");
        boolean zA22 = A2(i2);
        boolean zF2 = F2(i2);
        long jMin4 = z ? 6500L : 4500L;
        long jMin5 = z ? 8500L : 6500L;
        long jMin6 = z ? 5000L : 3500L;
        int iMin3 = z ? 3 : 2;
        if (z && zA22) {
            jMin4 += 1500;
            jMin5 += 2000;
            jMin6 += 1200;
            iMin3 = Math.max(iMin3, 3);
        }
        if (G2() && z && zA22) {
            jMin4 += 1000;
            jMin5 += 1500;
            jMin6 += 800;
            iMin3 = Math.max(iMin3, 4);
            z4 = z;
            jMax = Math.max(1000L, 1100L);
        } else {
            z4 = z;
            jMax = 1000;
        }
        if (zF2) {
            jMin4 = Math.min(jMin4, 3500L);
            jMin5 = Math.min(jMin5, 5000L);
            j = 2800;
            jMin6 = Math.min(jMin6, 2800L);
            iMin3 = Math.min(iMin3, 2);
            jMax = 900;
        } else {
            j = 2800;
        }
        if (z3 && zF2) {
            jMin4 = Math.min(jMin4, 1900L);
            jMin5 = Math.min(jMin5, j);
            jMin6 = Math.min(jMin6, 1500L);
            jMax = Math.min(jMax, 600L);
            iMin3 = 1;
        }
        long j12 = 700;
        if (z2) {
            jMin4 = Math.min(jMin4, 2300L);
            jMin5 = Math.min(jMin5, 3400L);
            jMin6 = Math.min(jMin6, 1800L);
            jMax = Math.min(jMax, 700L);
            iMin3 = 1;
        }
        if (X1()) {
            iMin3 = (z && z4 && zA22) ? Math.min(iMin3, 3) : Math.min(iMin3, 2);
            jMax = Math.max(jMax, (z3 || z2) ? 900L : 1250L);
        }
        long j13 = z2 ? 2000L : (z3 && zF2) ? 1700L : 3000L;
        long j14 = z2 ? 3000L : (z3 && zF2) ? 2500L : 4500L;
        long j15 = z2 ? 1600L : (z3 && zF2) ? 1400L : 2500L;
        long j16 = jMin4 < j13 ? j13 : jMin4;
        long j17 = jMin5 < j14 ? j14 : jMin5;
        long j18 = jMin6 < j15 ? j15 : jMin6;
        int i3 = iMin3 < 1 ? 1 : iMin3;
        if (z3 && zF2) {
            j12 = 550;
        }
        return new pj0(j16, j17, j18, i3, jMax < j12 ? j12 : jMax);
    }

    public final boolean V3(Intent intent) throws JSONException, InterruptedException, IOException {
        final tf tfVar = new tf(this);
        z80 z80Var = z80.a;
        z80.c("REAPPLY current session: extras region=" + intent.getStringExtra("exit_region") + ", importedSource=" + intent.getBooleanExtra("imported_config_source_enabled", tfVar.f2()) + ", importedProtocol=" + intent.getStringExtra("imported_protocol_preference") + ", splitMode=" + intent.getIntExtra("reapply_split_mode", -1) + ", maskEnabled=" + intent.getBooleanExtra("reapply_traffic_mask_enabled", tfVar.p1()) + ", maskMode=" + intent.getStringExtra("reapply_traffic_mask_mode") + ", maskHost=" + intent.getStringExtra("reapply_traffic_mask_host"));
        p(intent, tfVar);
        z80.c("REAPPLY обновил настройки :vpn процесса из свежих extras UI: region=" + tfVar.s0() + ", importedSource=" + tfVar.f2() + ", importedActive=" + tfVar.e2() + ", importedProtocol=" + tfVar.t0() + ", splitMode=" + tfVar.l1() + ", maskEnabled=" + tfVar.p1() + ", maskMode=" + tfVar.s1() + ", maskHost=" + tfVar.q1() + ", sniMode=" + tfVar.i1() + ", sniList=" + tfVar.g1().size());
        String strC = np0.c(tfVar.s0());
        z80.c("REAPPLY resolved region preference in VPN service: ".concat(strC));
        final int iZ = z();
        final int i = 0;
        this.K1 = false;
        this.v = false;
        this.z = false;
        this.B = false;
        this.E = false;
        this.w = null;
        this.y = null;
        int intExtra = intent.getIntExtra("attempt_ordinal", 0);
        if (intExtra < 0) {
            intExtra = 0;
        }
        int intExtra2 = intent.getIntExtra("attempt_total", 0);
        if (intExtra2 < 0) {
            intExtra2 = 0;
        }
        Integer numValueOf = Integer.valueOf(intExtra2);
        if (intExtra2 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE;
        if (intExtra <= iIntValue) {
            iIntValue = intExtra;
        }
        this.F = iIntValue;
        this.G = intExtra2;
        String stringExtra = intent.getStringExtra("manual_warp_profile_mode");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String string = pw0.L0(stringExtra).toString();
        String stringExtra2 = intent.getStringExtra("manual_warp_profile_host");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String string2 = pw0.L0(stringExtra2).toString();
        String strF0 = f0(intent.getIntExtra("manual_warp_profile_port", -1), string, string2);
        if (intExtra <= 0 || intExtra2 <= 0 || string.length() <= 0 || string2.length() <= 0) {
            strF0 = null;
        }
        this.N = strF0;
        if (this.N != null) {
            this.P = intExtra;
            this.Q = intExtra2;
        } else {
            this.P = 0;
            this.Q = 0;
        }
        this.Z = null;
        String stringExtra3 = intent.getStringExtra("manual_transport_step");
        String string3 = pw0.L0(stringExtra3 != null ? stringExtra3 : "").toString();
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, string3, locale);
        final int i2 = 1;
        if (strJ.equals("opera-eu") || strJ.equals("opera-us")) {
            String str = strJ.equals("opera-us") ? "us" : "eu";
            StringBuilder sb = new StringBuilder("Ручной шаг перебора: поднимаем Opera ");
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            sb.append(upperCase);
            sb.append(". Выбранный режим (");
            sb.append(strC);
            sb.append(") не трогаем.");
            z80.c(sb.toString());
            f5("OPERA");
            A("CONNECTING");
            B5("PortalManualConnectStep", new th0(this, str, iZ, 2));
            Y1 = true;
            return true;
        }
        if (strJ.equals("vless")) {
            z80.c("Ручной шаг перебора: следующая фаза — импортированные VLESS.");
            f5("VLESS");
            this.H = "VLESS";
            A("CONNECTING");
            B5("PortalManualVlessStep", new ry(this) { // from class: kj0
                public final /* synthetic */ PortalVpnService e;

                {
                    this.e = this;
                }

                @Override // defpackage.ry
                public final Object b() throws IOException {
                    switch (i) {
                        case 0:
                            PortalVpnService portalVpnService = this.e;
                            int i3 = iZ;
                            tf tfVar2 = tfVar;
                            r21 r21Var = r21.a;
                            boolean z = PortalVpnService.Y1;
                            if (portalVpnService.W5(i3, "manual-vless-step", 1600L, true) && portalVpnService.z2(i3) && portalVpnService.f1("manual-vless-step", i3)) {
                                portalVpnService.w2();
                                if (!portalVpnService.P4(tfVar2, i3) && !portalVpnService.K1 && portalVpnService.z2(i3)) {
                                    z80 z80Var2 = z80.a;
                                    z80.c("Ручной шаг VLESS не дал трафика.");
                                    portalVpnService.A("STOPPED");
                                }
                            }
                            return r21Var;
                        default:
                            PortalVpnService portalVpnService2 = this.e;
                            int i4 = iZ;
                            tf tfVar3 = tfVar;
                            r21 r21Var2 = r21.a;
                            boolean z2 = PortalVpnService.Y1;
                            if (portalVpnService2.W5(i4, "vless-reapply", 1600L, true) && portalVpnService2.z2(i4) && portalVpnService2.f1("vless-reapply", i4)) {
                                portalVpnService2.w2();
                                if (!portalVpnService2.P4(tfVar3, i4) && !portalVpnService2.K1 && portalVpnService2.z2(i4)) {
                                    z80 z80Var3 = z80.a;
                                    z80.c("VLESS не поднялся, а WARP не зарегистрирован — продолжать нечем.");
                                    portalVpnService2.A("STOPPED");
                                }
                            }
                            return r21Var2;
                    }
                }
            });
            Y1 = true;
            return true;
        }
        if (strJ.equals("masque")) {
            this.O = iZ;
            z80.c("Ручной шаг перебора: следующая фаза — MASQUE.");
        }
        if (tfVar.m5()) {
            f5("VLESS");
            this.H = "VLESS";
            A("CONNECTING");
            g71 g71VarB2 = tfVar.B2();
            if (g71VarB2 != null) {
                B5("PortalReapplyVless", new lj0(this, g71VarB2, tfVar, strC, iZ, 0));
            } else {
                B5("PortalReapplyVlessOnly", new ry(this) { // from class: kj0
                    public final /* synthetic */ PortalVpnService e;

                    {
                        this.e = this;
                    }

                    @Override // defpackage.ry
                    public final Object b() throws IOException {
                        switch (i2) {
                            case 0:
                                PortalVpnService portalVpnService = this.e;
                                int i3 = iZ;
                                tf tfVar2 = tfVar;
                                r21 r21Var = r21.a;
                                boolean z = PortalVpnService.Y1;
                                if (portalVpnService.W5(i3, "manual-vless-step", 1600L, true) && portalVpnService.z2(i3) && portalVpnService.f1("manual-vless-step", i3)) {
                                    portalVpnService.w2();
                                    if (!portalVpnService.P4(tfVar2, i3) && !portalVpnService.K1 && portalVpnService.z2(i3)) {
                                        z80 z80Var2 = z80.a;
                                        z80.c("Ручной шаг VLESS не дал трафика.");
                                        portalVpnService.A("STOPPED");
                                    }
                                }
                                return r21Var;
                            default:
                                PortalVpnService portalVpnService2 = this.e;
                                int i4 = iZ;
                                tf tfVar3 = tfVar;
                                r21 r21Var2 = r21.a;
                                boolean z2 = PortalVpnService.Y1;
                                if (portalVpnService2.W5(i4, "vless-reapply", 1600L, true) && portalVpnService2.z2(i4) && portalVpnService2.f1("vless-reapply", i4)) {
                                    portalVpnService2.w2();
                                    if (!portalVpnService2.P4(tfVar3, i4) && !portalVpnService2.K1 && portalVpnService2.z2(i4)) {
                                        z80 z80Var3 = z80.a;
                                        z80.c("VLESS не поднялся, а WARP не зарегистрирован — продолжать нечем.");
                                        portalVpnService2.A("STOPPED");
                                    }
                                }
                                return r21Var2;
                        }
                    }
                });
            }
            Y1 = true;
            return true;
        }
        f5("WARP");
        A("CONNECTING");
        if (!t5(tfVar, strC)) {
            if (!k5(tfVar, strC)) {
                return false;
            }
            tfVar.w4(new pq0(strC));
            B5("PortalReapplyConnect", new th0(this, strC, iZ, 3));
            Y1 = true;
            return true;
        }
        g71 g71VarB22 = tfVar.B2();
        if (g71VarB22 == null) {
            z80.c("REAPPLY: WARP-конфигурация не зарегистрирована, поднимать сессию нечем. Запустите подключение с главного экрана.");
            return false;
        }
        String str2 = g71VarB22.a;
        String str3 = g71VarB22.c;
        String str4 = g71VarB22.d;
        String str5 = g71VarB22.e;
        String str6 = g71VarB22.f;
        String str7 = g71VarB22.g;
        int iX0 = tfVar.x0();
        tfVar.w4(new pq0("warp", strC, str2, str3, str4, str5, str6, str7, (1 > iX0 || iX0 >= 65536) ? null : Integer.valueOf(iX0), tfVar.y0()));
        B5("PortalReapplyWarp", new lj0(this, g71VarB22, tfVar, strC, iZ, 1));
        Y1 = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0336 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.fk0 V5() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.V5():fk0");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set W0(java.util.List r10, boolean r11, android.net.ConnectivityManager r12, android.net.Network r13) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.W0(java.util.List, boolean, android.net.ConnectivityManager, android.net.Network):java.util.Set");
    }

    public final List W1(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3248) {
            if (iHashCode != 3651) {
                if (iHashCode == 3742 && str.equals("us")) {
                    return sn0.z(new ug0("AM", "US"));
                }
            } else if (str.equals("ru")) {
                return au.d;
            }
        } else if (str.equals("eu")) {
            return sn0.z(new ug0("EU", "EU"));
        }
        return u70.a.e(this).f.equalsIgnoreCase("AM") ? jg.c0(new ug0("AM", "US"), new ug0("EU", "EU")) : jg.c0(new ug0("EU", "EU"), new ug0("AM", "US"));
    }

    public final void W2(String str, int i) {
        z80 z80Var = z80.a;
        StringBuilder sbK = gg0.k("Цикл подключения (", str, ") прерван до старта: поколение=");
        sbK.append(this.o0.get());
        sbK.append(" ожидалось=");
        sbK.append(i);
        sbK.append(" cleanupInProgress=");
        sbK.append(this.q.get());
        sbK.append(" explicitStopRequested=");
        sbK.append(this.v);
        sbK.append(" isUserStopped=");
        sbK.append(this.K1);
        z80.c(sbK.toString());
    }

    public final void W3(String str) {
        Object rq0Var;
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        String strN = c40.n(locale, string, locale);
        if (pw0.s0(strN)) {
            return;
        }
        List list = this.M0;
        if (list.isEmpty()) {
            return;
        }
        try {
            rq0Var = V5();
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Object fk0Var = new fk0();
        if (rq0Var instanceof rq0) {
            rq0Var = fk0Var;
        }
        fk0 fk0Var2 = (fk0) rq0Var;
        List listM0 = ig.M0(ig.O0(ig.C0(fk0Var2.a, K3(fk0Var2))));
        if (listM0.equals(list)) {
            return;
        }
        z80 z80Var = z80.a;
        z80.c("Страна выхода определена как " + strN + " — обновляем порядок резолверов перехвата, без переподключения.");
        r("exit-country-".concat(strN), listM0);
    }

    public final void W4(long j) {
        Handler handler = this.k1;
        ai0 ai0Var = this.l1;
        handler.removeCallbacks(ai0Var);
        long j2 = j;
        handler.postDelayed(ai0Var, ym.n(j2, 150L, 1200L));
        AlarmManager alarmManager = (AlarmManager) getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return;
        }
        Context applicationContext = getApplicationContext();
        Intent intent = new Intent(getApplicationContext(), (Class<?>) PortalVpnService.class);
        intent.setAction("CONFIRM_STOP_CLEANUP");
        PendingIntent service = PendingIntent.getService(applicationContext, 4516, intent, 201326592);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j2 < 150) {
            j2 = 150;
        }
        service.getClass();
        V4(alarmManager, jElapsedRealtime + j2 + 1200, service, "stop-cleanup-confirmation");
    }

    public final boolean W5(int i, String str, long j, boolean z) throws InterruptedException {
        if (this.q.get()) {
            z80 z80Var = z80.a;
            z80.c("Новый явный запуск пришёл во время cleanup предыдущего stop. Ждём завершения cleanup: ".concat(str));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (j < 200) {
                j = 200;
            }
            long j2 = jElapsedRealtime + j;
            while (this.q.get() && SystemClock.elapsedRealtime() < j2) {
                if (this.o0.get() != i) {
                    break;
                }
                try {
                    Thread.sleep(40L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            if (z && this.q.get() && !this.v && this.o0.get() == i) {
                z80 z80Var2 = z80.a;
                z80.c("Cleanup предыдущего stop не отпустил guard вовремя. Снимаем cleanup-guard и продолжаем новый connect-сеанс: ".concat(str));
                this.q.set(false);
            }
            if (this.q.get() || this.o0.get() != i || this.v) {
                break;
            }
            return true;
        }
        if (this.o0.get() == i && !this.v) {
            return true;
        }
        return false;
    }

    public final boolean X1() {
        return ((Boolean) this.L1.getValue()).booleanValue();
    }

    public final void X2(String str, Thread thread, boolean z) {
        z80 z80Var = z80.a;
        StringBuilder sbK = gg0.k("force-stop tun2proxy пропущен (", str, "): поток жив=");
        sbK.append(thread != null ? Boolean.valueOf(thread.isAlive()) : null);
        sbK.append(", wasActive=");
        sbK.append(z);
        sbK.append(", код выхода=");
        sbK.append(this.x);
        sbK.append('.');
        z80.c(sbK.toString());
    }

    public final void X3(boolean z) {
        synchronized (this.x0) {
            try {
                if (this.x0.size() >= 8 && !((Boolean) this.x0.removeFirst()).booleanValue()) {
                    int i = this.y0 - 1;
                    if (i < 0) {
                        i = 0;
                    }
                    this.y0 = i;
                }
                this.x0.addLast(Boolean.valueOf(z));
                if (z) {
                    this.z0 = 0;
                } else {
                    this.y0++;
                    this.z0++;
                }
                ym.m(this.y0, 0, this.x0.size());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void X4(boolean z) {
        if (I2(g2)) {
            return;
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        tf tfVar = new tf(applicationContext);
        String string = pw0.L0(tfVar.s0()).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        boolean z2 = lowerCase.equals("masque") || tfVar.b.getBoolean("masque_identity_wanted", false);
        AtomicBoolean atomicBoolean = i81.a;
        final Context applicationContext2 = getApplicationContext();
        applicationContext2.getClass();
        final pf pfVar = new pf(1, z80.a, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 17);
        final wh0 wh0Var = new wh0(this, 7);
        final boolean z3 = z && z2;
        final cf0 cf0Var = new cf0(0, this, PortalVpnService.class, "returnToMasqueAfterRegistrationBootstrap", "returnToMasqueAfterRegistrationBootstrap()V", 0, 0, 2);
        final tf tfVar2 = new tf(applicationContext2);
        if (tf.j5(tfVar2, z3) && i81.a.compareAndSet(false, true)) {
            Thread thread = new Thread(new Runnable() { // from class: h81
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    boolean z4;
                    boolean z5;
                    String str;
                    String str2;
                    g71 g71Var;
                    boolean z6;
                    Object rq0Var;
                    Object rq0Var2;
                    wh0 wh0Var2 = wh0Var;
                    tf tfVar3 = tfVar2;
                    boolean z7 = z3;
                    pf pfVar2 = pfVar;
                    Context context = applicationContext2;
                    cf0 cf0Var2 = cf0Var;
                    AtomicBoolean atomicBoolean2 = i81.a;
                    try {
                        try {
                            Thread.sleep(25000L);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            z4 = false;
                        } catch (Exception e) {
                            tf.J2(new tf(context));
                            pfVar2.h("Фоновая регистрация через туннель прервалась: " + e.getMessage());
                            z4 = false;
                        }
                        if (!((Boolean) wh0Var2.b()).booleanValue()) {
                            atomicBoolean2.set(false);
                            return;
                        }
                        if (!tf.j5(tfVar3, z7)) {
                            atomicBoolean2.set(false);
                            return;
                        }
                        pfVar2.h("Готового MASQUE-профиля нет, а туннель уже поднят. Тихо готовим его через туннель: внутри него блокировка api.cloudflareclient.com по SNI не действует. Текущее подключение не трогаем.");
                        g71 g71VarY0 = tfVar3.Y0();
                        if (g71VarY0 == null) {
                            try {
                                g71 g71VarG = ga1.G(new ga1(context, pfVar2, new pg(7, wh0Var2)));
                                if (g71VarG != null && (str = g71VarG.h) != null && !pw0.s0(str) && (str2 = g71VarG.i) != null && !pw0.s0(str2)) {
                                    tf.v4(tfVar3, g71VarG);
                                    pfVar2.h("Фоновая регистрация через туннель прошла. Личность отложена про запас.");
                                    g71Var = g71VarG;
                                    z6 = true;
                                }
                                tf.J2(tfVar3);
                                pfVar2.h("Фоновая регистрация через туннель не дала личность. Повторим не раньше чем через пятнадцать минут.");
                                atomicBoolean2.set(false);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                z5 = false;
                                atomicBoolean2.set(z5);
                                throw th;
                            }
                        }
                        g71Var = g71VarY0;
                        z6 = false;
                        String strB1 = tfVar3.B1();
                        String strOptString = tfVar3.M3().optString("account_type");
                        strOptString.getClass();
                        String string2 = pw0.L0(strOptString).toString();
                        boolean z8 = (z6 || pw0.s0(string2) || string2.equalsIgnoreCase("free")) ? false : true;
                        Object obj = "";
                        if (!pw0.s0(strB1) && !z8) {
                            try {
                                String str3 = g71Var.h;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str4 = g71Var.i;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                rq0Var2 = Kiberportal.setWarpLicense(str3, str4, strB1);
                            } catch (Throwable th2) {
                                rq0Var2 = new rq0(th2);
                            }
                            if (!(rq0Var2 instanceof rq0)) {
                                String str5 = (String) rq0Var2;
                                str5.getClass();
                                tfVar3.g5(str5);
                                pfVar2.h("Лицензия WARP+ привязана к устройству. Аккаунт: " + str5 + '.');
                            }
                            Throwable thA = sq0.a(rq0Var2);
                            if (thA != null) {
                                pfVar2.h("Привязать лицензию WARP+ не удалось: " + thA.getMessage());
                            }
                        }
                        if (((Boolean) wh0Var2.b()).booleanValue()) {
                            z4 = false;
                            if (tf.j5(tfVar3, z7)) {
                                try {
                                    Kiberportal.setPlainCloudflareApiPreferred(true);
                                    try {
                                        String strH0 = tfVar3.H0();
                                        if (strH0 == null) {
                                            strH0 = "";
                                        }
                                        String str6 = g71Var.h;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        String str7 = g71Var.i;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        rq0Var = Kiberportal.ensureMasqueConfig(strH0, str6, str7, "Киберпортал Android");
                                        if (rq0Var == null) {
                                            rq0Var = "";
                                        }
                                        Kiberportal.setPlainCloudflareApiPreferred(false);
                                    } catch (Throwable th3) {
                                        Kiberportal.setPlainCloudflareApiPreferred(false);
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    rq0Var = new rq0(th4);
                                }
                                Throwable thA2 = sq0.a(rq0Var);
                                if (thA2 == null) {
                                    obj = rq0Var;
                                } else {
                                    pfVar2.h("Регистрация MASQUE через туннель не удалась: " + thA2.getMessage());
                                }
                                String str8 = (String) obj;
                                if (pw0.s0(str8)) {
                                    tf.J2(tfVar3);
                                    pfVar2.h("MASQUE-профиль через туннель получить не удалось. Личность сохранена, следующую попытку сделаем не раньше чем через шесть часов.");
                                    z4 = false;
                                } else {
                                    tfVar3.t4(str8);
                                    cf0Var2.b();
                                    pfVar2.h("MASQUE-профиль подготовлен через туннель и сохранён. При следующем подключении выбранный MASQUE стартует без регистрации.");
                                    z4 = false;
                                }
                            } else {
                                pfVar2.h("MASQUE-профиль появился, пока шла фоновая регистрация. Второй выпуск ключа отменяем: он отобрал бы уже сохранённый.");
                            }
                        } else {
                            z4 = false;
                        }
                        atomicBoolean2.set(z4);
                    } catch (Throwable th5) {
                        th = th5;
                        z5 = false;
                    }
                }
            }, "PortalWarpIdentityBackfill");
            thread.setDaemon(true);
            thread.setPriority(1);
            thread.start();
        }
    }

    public final List Y(ArrayList arrayList, tf tfVar, boolean z) {
        boolean z2;
        if (arrayList.isEmpty()) {
            return au.d;
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qj0 qj0Var = (qj0) obj;
            ck0 ck0Var = qj0Var.c;
            if (!a40.a(ck0Var.b, "masque") || z) {
                String str = ck0Var.b;
                String str2 = ck0Var.a;
                String str3 = qj0Var.a;
                String str4 = qj0Var.f;
                if (str4 == null) {
                    str4 = "default";
                }
                List listV0 = tfVar.V0(16, str, str2, str3, str4);
                List listM0 = a40.a(ck0Var.b, "masque") ? ig.M0(ig.O0(ig.C0(listV0, b3()))) : ig.M0(ig.O0(ig.C0(listV0, Z5())));
                ArrayList arrayList3 = new ArrayList();
                Iterator it = listM0.iterator();
                while (true) {
                    z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int iIntValue = ((Number) next).intValue();
                    if (1 <= iIntValue && iIntValue < 65536 && iIntValue != qj0Var.b) {
                        arrayList3.add(next);
                    }
                }
                Iterator it2 = ig.G0(arrayList3, new c4(this, 19)).iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    if (linkedHashSet.add(v(qj0Var) + "|port=" + iIntValue2 + "|sni=" + o3(qj0Var.g))) {
                        String strP3 = p3(qj0Var.d);
                        if (!pw0.l0(strP3, "port-retry", z2)) {
                            strP3 = strP3.concat("-port-retry");
                        }
                        String str5 = strP3;
                        ck0 ck0Var2 = qj0Var.c;
                        List listZ = sn0.z(Integer.valueOf(iIntValue2));
                        List list = ck0Var.e;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : list) {
                            if (((Number) obj2).intValue() != iIntValue2) {
                                arrayList4.add(obj2);
                            }
                        }
                        arrayList2.add(qj0.a(qj0Var, iIntValue2, ck0.a(ck0Var2, null, null, null, ig.M0(ig.O0(ig.C0(listZ, arrayList4))), true, null, null, false, false, false, false, 16335), str5, null, null, null, 113));
                        z2 = true;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            z80 z80Var = z80.a;
            StringBuilder sb = new StringBuilder("Адаптация WARP port-кандидаты: профилей=");
            sb.append(arrayList.size());
            sb.append(", попыток=");
            sb.append(arrayList2.size());
            sb.append(", порты=");
            ArrayList arrayList5 = new ArrayList(kg.h0(arrayList2, 10));
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                arrayList5.add(Integer.valueOf(((qj0) obj3).b));
            }
            sb.append(ig.x0(ig.H0(ig.M0(ig.O0(arrayList5)), 24), ",", null, 62));
            z80.c(sb.toString());
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3 A[PHI: r14
      0x00d3: PHI (r14v26 java.lang.Integer) = 
      (r14v5 java.lang.Integer)
      (r14v7 java.lang.Integer)
      (r14v9 java.lang.Integer)
      (r14v11 java.lang.Integer)
      (r14v13 java.lang.Integer)
      (r14v16 java.lang.Integer)
     binds: [B:33:0x00d1, B:39:0x00ea, B:45:0x00fe, B:51:0x0112, B:57:0x0126, B:63:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List Y0(java.util.List r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.Y0(java.util.List, java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b5 A[EDGE_INSN: B:79:0x01b5->B:80:0x01b8 BREAK  A[LOOP:0: B:58:0x0151->B:84:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y2(defpackage.tf r17, java.lang.String r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Double r21) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.Y2(tf, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Double):void");
    }

    public final void Z2(tf tfVar, boolean z) throws JSONException, IOException {
        if (pw0.s0(f2)) {
            return;
        }
        tfVar.x4(f2, g2, this.F, this.G, this.H, this.I, Boolean.valueOf(z));
    }

    public final void a3() {
        this.B0 = SystemClock.elapsedRealtime();
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        Network networkD5 = d5(connectivityManager);
        this.C0 = U(connectivityManager, networkD5);
        this.D0 = S(connectivityManager, networkD5);
        this.F0 = 0L;
        this.G0 = null;
        this.L0 = 0L;
        String string = pw0.L0(g2).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        if (xw0.j0(upperCase, "WARP", false)) {
            new tf(this).A();
        }
        d4();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set b1(android.net.Network r22) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.b1(android.net.Network):java.util.Set");
    }

    public final void b2(tf tfVar, String str) throws IOException {
        z80 z80Var = z80.a;
        z80.c(str);
        Y1 = false;
        this.F = 0;
        this.G = 0;
        tfVar.w();
        tfVar.v();
        this.W0 = 0L;
        this.X0 = 0;
        f5("WARP");
        A("STOPPED");
        stopSelf();
    }

    public final void b4() {
        try {
            if (!a40.a(f2, "CONNECTED") || !Y1 || this.v || this.q.get() || D2()) {
                PowerManager.WakeLock wakeLock = this.V0;
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                    z80.c("Снимаем screen-off wake lock для VPN.");
                    return;
                }
                return;
            }
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            if (powerManager == null) {
                return;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = this.V0;
            if (wakeLockNewWakeLock == null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(1, getPackageName() + ":connected-screen-off");
                wakeLockNewWakeLock.setReferenceCounted(false);
                this.V0 = wakeLockNewWakeLock;
            }
            if (wakeLockNewWakeLock.isHeld()) {
                return;
            }
            wakeLockNewWakeLock.acquire();
            z80 z80Var = z80.a;
            z80.c("Экран погашен при активном VPN. Удерживаем partial wake lock для стабильности туннеля.");
        } catch (Throwable unused) {
        }
    }

    public final List b5(List list, List list2, tf tfVar, int i) {
        String strN;
        if (!list.isEmpty() && !list2.isEmpty() && i > 0) {
            boolean zE2 = tfVar.e2();
            boolean z = tfVar.p2() && !zE2;
            if (zE2 || z) {
                String strI4 = tfVar.i4();
                if (!zE2 || z || strI4.equalsIgnoreCase("auto")) {
                    strI4 = null;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (hashSet.add(v((qj0) obj))) {
                        arrayList.add(obj);
                    }
                }
                List listH0 = ig.H0(arrayList, i);
                if (!listH0.isEmpty()) {
                    if (z) {
                        strN = "AWG PROTON";
                    } else if (strI4 != null) {
                        Locale locale = Locale.US;
                        strN = c40.n(locale, strI4, locale);
                    } else {
                        strN = "AUTO";
                    }
                    z80 z80Var = z80.a;
                    StringBuilder sbK = gg0.k("USER WARP: режим собственных конфигураций (", strN, "), используем ");
                    sbK.append(ig.x0(listH0, ",", new xh0(this, 28), 30));
                    z80.c(sbK.toString());
                }
                return listH0;
            }
        }
        return au.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    public final List c0(tf tfVar, List list) {
        int i;
        PortalVpnService portalVpnService;
        au auVar;
        Integer num;
        au auVarM0;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i2;
        Object obj6;
        Iterator it;
        Iterator it2;
        Object obj7;
        qj0 qj0Var;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        AtomicBoolean atomicBoolean = tf.B;
        List listD1 = tfVar.D1(null);
        ArrayList arrayList = new ArrayList();
        for (Object obj13 : listD1) {
            if (!((m81) obj13).n) {
                arrayList.add(obj13);
            }
        }
        List listG0 = ig.G0(arrayList, new lk0(16, new of(new lk0(14, new lk0(13, new lk0(15, new ok0(tfVar, 0)))), 21, tfVar)));
        boolean zIsEmpty = listG0.isEmpty();
        au auVar2 = au.d;
        if (zIsEmpty) {
            portalVpnService = this;
            num = null;
            au auVar3 = auVar2;
            auVar = auVar3;
            auVarM0 = auVar3;
        } else {
            if (listG0.isEmpty()) {
                i = 0;
            } else {
                Iterator it3 = listG0.iterator();
                i = 0;
                while (it3.hasNext()) {
                    if (((m81) it3.next()).o && (i = i + 1) < 0) {
                        jg.f0();
                        throw null;
                    }
                }
            }
            if (i < 1) {
                i = 1;
            }
            portalVpnService = this;
            List listX = X(portalVpnService, list, tfVar, i, null, 8);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                qj0 qj0Var2 = (qj0) it4.next();
                linkedHashMap.putIfAbsent(f0(qj0Var2.b, qj0Var2.c.a, qj0Var2.a), qj0Var2);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                qj0 qj0Var3 = (qj0) it5.next();
                StringBuilder sb = new StringBuilder();
                ck0 ck0Var = qj0Var3.c;
                String str = ck0Var.b;
                Locale locale = Locale.ROOT;
                c40.p(str, locale, sb, '|');
                String lowerCase = ck0Var.a.toLowerCase(locale);
                lowerCase.getClass();
                sb.append(lowerCase);
                linkedHashMap2.putIfAbsent(sb.toString(), ck0Var);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it6 = listX.iterator();
            while (it6.hasNext()) {
                linkedHashSet.add((qj0) it6.next());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it7 = listG0.iterator();
            while (it7.hasNext()) {
                m81 m81Var = (m81) it7.next();
                boolean z = m81Var.o;
                String str2 = m81Var.A;
                List list2 = listX;
                int i3 = m81Var.e;
                Iterator it8 = it7;
                String str3 = m81Var.d;
                String str4 = m81Var.c;
                if (z) {
                    listX = list2;
                    it7 = it8;
                } else {
                    qj0 qj0Var4 = (qj0) linkedHashMap.get(f0(i3, str4, str3));
                    if (qj0Var4 != null) {
                        String str5 = !pw0.s0(str2) ? str2 : null;
                        if (str5 == null) {
                            str5 = qj0Var4.g;
                        }
                        linkedHashSet.add(qj0.a(qj0Var4, 0, null, null, null, m81Var.m, str5, 31));
                        listX = list2;
                        it7 = it8;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        LinkedHashMap linkedHashMap3 = linkedHashMap;
                        String str6 = m81Var.b;
                        List list3 = listG0;
                        Locale locale2 = Locale.ROOT;
                        au auVar4 = auVar2;
                        c40.p(str6, locale2, sb2, '|');
                        String lowerCase2 = str4.toLowerCase(locale2);
                        lowerCase2.getClass();
                        sb2.append(lowerCase2);
                        ck0 ck0Var2 = (ck0) linkedHashMap2.get(sb2.toString());
                        if (ck0Var2 != null) {
                            int iY0 = y0(tfVar, m81Var);
                            String strE = gg0.e(str3, "[", "]");
                            List listZ = sn0.z(Integer.valueOf(iY0));
                            List list4 = ck0Var2.e;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj14 : list4) {
                                ck0 ck0Var3 = ck0Var2;
                                if (((Number) obj14).intValue() != iY0) {
                                    arrayList3.add(obj14);
                                }
                                ck0Var2 = ck0Var3;
                            }
                            ck0 ck0VarA = ck0.a(ck0Var2, null, null, null, ig.C0(listZ, arrayList3), false, null, null, false, false, false, false, 16367);
                            String str7 = m81Var.f;
                            linkedHashSet.add(new qj0(strE, iY0, ck0VarA, pw0.s0(str7) ? "verified-config" : str7, m81Var.m, !pw0.s0(str2) ? str2 : null, 16));
                        } else {
                            arrayList2.add(str4 + '@' + str3 + ':' + i3);
                        }
                        listX = list2;
                        it7 = it8;
                        linkedHashMap = linkedHashMap3;
                        listG0 = list3;
                        auVar2 = auVar4;
                    }
                }
            }
            List list5 = listX;
            List list6 = listG0;
            auVar = auVar2;
            if (arrayList2.isEmpty()) {
                num = null;
            } else {
                z80 z80Var = z80.a;
                num = null;
                z80.c("Не удалось подготовить часть сохранённых WARP-конфигураций к перепроверке: ".concat(ig.x0(arrayList2, ",", null, 62)));
            }
            z80 z80Var2 = z80.a;
            z80.c("Перепроверка сохранённых WARP-конфигураций: " + linkedHashSet.size() + '/' + list6.size() + ", user=" + list5.size() + ". " + ig.x0(linkedHashSet, ",", new fi0(portalVpnService, 3), 30));
            auVarM0 = ig.M0(linkedHashSet);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj15 : list) {
            qj0 qj0Var5 = (qj0) obj15;
            if (!tfVar.S1(qj0Var5.b, qj0Var5.c.a, qj0Var5.a)) {
                arrayList4.add(obj15);
            }
        }
        if (auVarM0.isEmpty() && arrayList4.isEmpty()) {
            z80 z80Var3 = z80.a;
            z80.c("Проверка WARP-конфигураций: ни сохранённых, ни новых кандидатов нет.");
            return auVar;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it9 = auVarM0.iterator();
        while (it9.hasNext()) {
            linkedHashSet2.add((qj0) it9.next());
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        int iX0 = tfVar.x0();
        Integer numValueOf = Integer.valueOf(iX0);
        if (1 > iX0 || iX0 >= 65536) {
            numValueOf = num;
        }
        if (numValueOf != null) {
            linkedHashSet3.add(Integer.valueOf(numValueOf.intValue()));
        }
        ArrayList arrayListW5 = w5(tfVar);
        ArrayList arrayList5 = new ArrayList();
        int size = arrayListW5.size();
        int i4 = 0;
        au auVar5 = auVarM0;
        while (i4 < size) {
            Object obj16 = arrayListW5.get(i4);
            i4++;
            au auVar6 = auVar5;
            if (!((m81) obj16).n) {
                arrayList5.add(obj16);
            }
            auVar5 = auVar6;
        }
        au auVar7 = auVar5;
        ArrayList arrayList6 = new ArrayList(kg.h0(arrayList5, 10));
        int size2 = arrayList5.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj17 = arrayList5.get(i5);
            i5++;
            arrayList6.add(Integer.valueOf(((m81) obj17).e));
        }
        ArrayList arrayList7 = new ArrayList();
        int size3 = arrayList6.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj18 = arrayList6.get(i6);
            i6++;
            int iIntValue = ((Number) obj18).intValue();
            ArrayList arrayList8 = arrayList6;
            if (1 <= iIntValue && iIntValue < 65536) {
                arrayList7.add(obj18);
            }
            arrayList6 = arrayList8;
        }
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj19 = arrayList7.get(i7);
            i7++;
            linkedHashSet3.add(Integer.valueOf(((Number) obj19).intValue()));
        }
        Iterator it10 = jg.c0(1701, 500, 443, 8443, 4500, 4443, 8095, 988, 2408).iterator();
        while (it10.hasNext()) {
            linkedHashSet3.add(Integer.valueOf(((Number) it10.next()).intValue()));
        }
        Iterator it11 = ig.G0(arrayList4, new c4(portalVpnService, 20)).iterator();
        while (it11.hasNext()) {
            linkedHashSet3.add(Integer.valueOf(((qj0) it11.next()).b));
        }
        List listM0 = ig.M0(linkedHashSet3);
        ArrayList arrayList9 = new ArrayList(kg.h0(arrayList4, 10));
        int size5 = arrayList4.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj20 = arrayList4.get(i8);
            i8++;
            arrayList9.add(((qj0) obj20).c.a);
        }
        List listM02 = ig.M0(ig.O0(arrayList9));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        h0(listM02, linkedHashSet4, tfVar.w0());
        ArrayList arrayListW52 = w5(tfVar);
        ArrayList arrayList10 = new ArrayList();
        int size6 = arrayListW52.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj21 = arrayListW52.get(i9);
            int i10 = i9 + 1;
            if (!((m81) obj21).n) {
                arrayList10.add(obj21);
            }
            i9 = i10;
        }
        int i11 = 12;
        Iterator it12 = ig.H0(arrayList10, 12).iterator();
        while (it12.hasNext()) {
            h0(listM02, linkedHashSet4, ((m81) it12.next()).c);
        }
        Iterator it13 = jg.c0("MASQUE-CONSUMER", "MASQUE-ZT", "warp-awg-exact", "warp-awg-v2", "warp-awg-lite", "warp-awg", "warp-awg-max", "warp-v1", "warp-v2", "warp-v3", "reserved-only").iterator();
        while (it13.hasNext()) {
            h0(listM02, linkedHashSet4, (String) it13.next());
        }
        int size7 = arrayList4.size();
        int i12 = 0;
        while (i12 < size7) {
            Object obj22 = arrayList4.get(i12);
            i12++;
            h0(listM02, linkedHashSet4, ((qj0) obj22).c.a);
        }
        List listM03 = ig.M0(linkedHashSet4);
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        g0(arrayList4, linkedHashSet5, tfVar.v0());
        ArrayList arrayListW53 = w5(tfVar);
        ArrayList arrayList11 = new ArrayList();
        int size8 = arrayListW53.size();
        int i13 = 0;
        while (i13 < size8) {
            Object obj23 = arrayListW53.get(i13);
            i13++;
            ArrayList arrayList12 = arrayListW53;
            if (!((m81) obj23).n) {
                arrayList11.add(obj23);
            }
            arrayListW53 = arrayList12;
            i11 = 12;
        }
        Iterator it14 = ig.H0(arrayList11, i11).iterator();
        while (it14.hasNext()) {
            g0(arrayList4, linkedHashSet5, ((m81) it14.next()).d);
        }
        ArrayList arrayList13 = new ArrayList();
        int size9 = arrayList4.size();
        int i14 = 0;
        while (i14 < size9) {
            int i15 = size9;
            Object obj24 = arrayList4.get(i14);
            int i16 = i14 + 1;
            String str8 = ((qj0) obj24).d;
            if (xw0.d0(str8, "verified-config") || xw0.d0(str8, "last-success-exact") || xw0.d0(str8, "last-success") || xw0.d0(str8, "masque-scan-tcp443") || xw0.d0(str8, "masque-scan") || xw0.d0(str8, "known-anycast") || xw0.d0(str8, "scan") || xw0.d0(str8, "fallback-scan")) {
                arrayList13.add(obj24);
            }
            size9 = i15;
            i14 = i16;
        }
        int size10 = arrayList13.size();
        int i17 = 0;
        while (i17 < size10) {
            Object obj25 = arrayList13.get(i17);
            i17++;
            g0(arrayList4, linkedHashSet5, ((qj0) obj25).a);
        }
        int size11 = arrayList4.size();
        int i18 = 0;
        while (i18 < size11) {
            Object obj26 = arrayList4.get(i18);
            i18++;
            g0(arrayList4, linkedHashSet5, ((qj0) obj26).a);
        }
        List listM04 = ig.M0(linkedHashSet5);
        int iMax = Math.max(G2() ? 48 : 56, linkedHashSet2.size() + 24);
        Iterator it15 = auVar7.iterator();
        while (it15.hasNext()) {
            e0(linkedHashMap4, linkedHashMap5, (qj0) it15.next());
        }
        w60 w60VarG = sn0.g();
        int size12 = arrayList4.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size12) {
                obj = null;
                break;
            }
            Object obj27 = arrayList4.get(i19);
            int i20 = i19 + 1;
            int i21 = size12;
            qj0 qj0Var6 = (qj0) obj27;
            if (xw0.d0(qj0Var6.d, "masque-scan-tcp443") && i3(qj0Var6.c).equals("masque-consumer")) {
                obj = obj27;
                break;
            }
            size12 = i21;
            i19 = i20;
        }
        w60VarG.add(obj);
        int size13 = arrayList4.size();
        int i22 = 0;
        while (true) {
            if (i22 >= size13) {
                obj2 = null;
                break;
            }
            Object obj28 = arrayList4.get(i22);
            int i23 = i22 + 1;
            int i24 = size13;
            qj0 qj0Var7 = (qj0) obj28;
            if (xw0.d0(qj0Var7.d, "masque-scan-tcp443") && i3(qj0Var7.c).equals("masque-zt")) {
                obj2 = obj28;
                break;
            }
            size13 = i24;
            i22 = i23;
        }
        w60VarG.add(obj2);
        if (G2()) {
            int size14 = arrayList4.size();
            int i25 = 0;
            while (true) {
                if (i25 >= size14) {
                    obj8 = null;
                    break;
                }
                Object obj29 = arrayList4.get(i25);
                int i26 = i25 + 1;
                int i27 = size14;
                qj0 qj0Var8 = (qj0) obj29;
                if (qj0Var8.b == 1701 && i3(qj0Var8.c).equals("masque-consumer")) {
                    obj8 = obj29;
                    break;
                }
                size14 = i27;
                i25 = i26;
            }
            w60VarG.add(obj8);
            int size15 = arrayList4.size();
            int i28 = 0;
            while (true) {
                if (i28 >= size15) {
                    obj9 = null;
                    break;
                }
                Object obj30 = arrayList4.get(i28);
                int i29 = i28 + 1;
                int i30 = size15;
                qj0 qj0Var9 = (qj0) obj30;
                if (qj0Var9.b == 500 && i3(qj0Var9.c).equals("masque-consumer")) {
                    obj9 = obj30;
                    break;
                }
                size15 = i30;
                i28 = i29;
            }
            w60VarG.add(obj9);
            int size16 = arrayList4.size();
            int i31 = 0;
            while (true) {
                if (i31 >= size16) {
                    obj10 = null;
                    break;
                }
                Object obj31 = arrayList4.get(i31);
                int i32 = i31 + 1;
                int i33 = size16;
                qj0 qj0Var10 = (qj0) obj31;
                if (qj0Var10.b == 4500 && i3(qj0Var10.c).equals("masque-zt")) {
                    obj10 = obj31;
                    break;
                }
                size16 = i33;
                i31 = i32;
            }
            w60VarG.add(obj10);
            int size17 = arrayList4.size();
            int i34 = 0;
            while (true) {
                if (i34 >= size17) {
                    obj11 = null;
                    break;
                }
                Object obj32 = arrayList4.get(i34);
                int i35 = i34 + 1;
                int i36 = size17;
                qj0 qj0Var11 = (qj0) obj32;
                if (qj0Var11.b == 8443 && i3(qj0Var11.c).equals("masque-consumer")) {
                    obj11 = obj32;
                    break;
                }
                size17 = i36;
                i34 = i35;
            }
            w60VarG.add(obj11);
            int size18 = arrayList4.size();
            int i37 = 0;
            while (true) {
                if (i37 >= size18) {
                    obj12 = null;
                    break;
                }
                Object obj33 = arrayList4.get(i37);
                int i38 = i37 + 1;
                int i39 = size18;
                qj0 qj0Var12 = (qj0) obj33;
                if (qj0Var12.b == 4443 && i3(qj0Var12.c).equals("masque-consumer")) {
                    obj12 = obj33;
                    break;
                }
                size18 = i39;
                i37 = i38;
            }
            w60VarG.add(obj12);
        } else {
            int size19 = arrayList4.size();
            int i40 = 0;
            while (true) {
                if (i40 >= size19) {
                    obj3 = null;
                    break;
                }
                Object obj34 = arrayList4.get(i40);
                int i41 = i40 + 1;
                int i42 = size19;
                qj0 qj0Var13 = (qj0) obj34;
                if (qj0Var13.b == 4443 && i3(qj0Var13.c).equals("masque-consumer")) {
                    obj3 = obj34;
                    break;
                }
                size19 = i42;
                i40 = i41;
            }
            w60VarG.add(obj3);
            int size20 = arrayList4.size();
            int i43 = 0;
            while (true) {
                if (i43 >= size20) {
                    obj4 = null;
                    break;
                }
                Object obj35 = arrayList4.get(i43);
                int i44 = i43 + 1;
                int i45 = size20;
                qj0 qj0Var14 = (qj0) obj35;
                if (qj0Var14.b == 4500 && i3(qj0Var14.c).equals("masque-zt")) {
                    obj4 = obj35;
                    break;
                }
                size20 = i45;
                i43 = i44;
            }
            w60VarG.add(obj4);
            int size21 = arrayList4.size();
            int i46 = 0;
            while (true) {
                if (i46 >= size21) {
                    obj5 = null;
                    break;
                }
                Object obj36 = arrayList4.get(i46);
                int i47 = i46 + 1;
                int i48 = size21;
                qj0 qj0Var15 = (qj0) obj36;
                if (qj0Var15.b == 8443 && i3(qj0Var15.c).equals("masque-consumer")) {
                    obj5 = obj36;
                    break;
                }
                size21 = i48;
                i46 = i47;
            }
            w60VarG.add(obj5);
        }
        ArrayList arrayListR0 = ig.r0(sn0.d(w60VarG));
        int size22 = arrayListR0.size();
        int i49 = 0;
        while (i49 < size22) {
            Object obj37 = arrayListR0.get(i49);
            i49++;
            d0(linkedHashSet2, linkedHashMap4, linkedHashMap5, (qj0) obj37, true);
            arrayListR0 = arrayListR0;
        }
        for (qj0 qj0Var16 : F(arrayList4)) {
            d0(linkedHashSet2, linkedHashMap4, linkedHashMap5, qj0Var16, xw0.d0(qj0Var16.d, "last-success-exact"));
        }
        Iterator it16 = ig.H0(listM03, 18).iterator();
        while (it16.hasNext()) {
            String str9 = (String) it16.next();
            Iterator it17 = ig.H0(listM04, 14).iterator();
            while (true) {
                if (!it17.hasNext()) {
                    it = it16;
                    break;
                }
                String str10 = (String) it17.next();
                int size23 = arrayList4.size();
                int i50 = 0;
                while (true) {
                    if (i50 >= size23) {
                        it = it16;
                        it2 = it17;
                        obj7 = null;
                        break;
                    }
                    obj7 = arrayList4.get(i50);
                    i50++;
                    it = it16;
                    qj0 qj0Var17 = (qj0) obj7;
                    it2 = it17;
                    if (xw0.d0(qj0Var17.a, str10) && xw0.d0(qj0Var17.c.a, str9) && listM0.contains(Integer.valueOf(qj0Var17.b))) {
                        break;
                    }
                    it16 = it;
                    it17 = it2;
                }
                qj0 qj0Var18 = (qj0) obj7;
                if (qj0Var18 == null) {
                    int size24 = arrayList4.size();
                    int i51 = 0;
                    while (true) {
                        if (i51 >= size24) {
                            qj0Var = 0;
                            break;
                        }
                        qj0Var = arrayList4.get(i51);
                        i51++;
                        qj0 qj0Var19 = (qj0) qj0Var;
                        int i52 = size24;
                        if (xw0.d0(qj0Var19.a, str10) && xw0.d0(qj0Var19.c.a, str9)) {
                            break;
                        }
                        size24 = i52;
                    }
                    qj0Var18 = qj0Var;
                }
                qj0 qj0Var20 = qj0Var18;
                if (qj0Var20 != null) {
                    d0(linkedHashSet2, linkedHashMap4, linkedHashMap5, qj0Var20, false);
                }
                if (linkedHashSet2.size() >= iMax) {
                    break;
                }
                it16 = it;
                it17 = it2;
            }
            if (linkedHashSet2.size() >= iMax) {
                break;
            }
            it16 = it;
        }
        if (linkedHashSet2.size() < iMax) {
            for (String str11 : ig.H0(listM04, 14)) {
                ArrayList arrayList14 = new ArrayList();
                int size25 = arrayList4.size();
                int i53 = 0;
                while (i53 < size25) {
                    Object obj38 = arrayList4.get(i53);
                    i53++;
                    if (xw0.d0(((qj0) obj38).a, str11)) {
                        arrayList14.add(obj38);
                    }
                }
                i2 = 2;
                boolean z2 = false;
                Iterator it18 = ig.G0(arrayList14, z11.g(new oc0(27, portalVpnService), new oc0(28, portalVpnService), new oc0(29, portalVpnService))).iterator();
                while (it18.hasNext()) {
                    d0(linkedHashSet2, linkedHashMap4, linkedHashMap5, (qj0) it18.next(), z2);
                    if (linkedHashSet2.size() >= iMax) {
                        break;
                    }
                    z2 = false;
                }
                if (linkedHashSet2.size() >= iMax) {
                    break;
                }
            }
            i2 = 2;
        } else {
            i2 = 2;
        }
        if (linkedHashSet2.size() < iMax) {
            List<String> listC0 = jg.c0("masque-consumer", "masque-zt", "awg", "reserved");
            Iterator it19 = ig.H0(listM0, 7).iterator();
            while (it19.hasNext()) {
                int iIntValue2 = ((Number) it19.next()).intValue();
                for (String str12 : listC0) {
                    int size26 = arrayList4.size();
                    int i54 = 0;
                    while (true) {
                        if (i54 >= size26) {
                            obj6 = null;
                            break;
                        }
                        obj6 = arrayList4.get(i54);
                        i54++;
                        qj0 qj0Var21 = (qj0) obj6;
                        if (qj0Var21.b == iIntValue2 && i3(qj0Var21.c).equals(str12)) {
                            break;
                        }
                    }
                    qj0 qj0Var22 = (qj0) obj6;
                    if (qj0Var22 != null) {
                        d0(linkedHashSet2, linkedHashMap4, linkedHashMap5, qj0Var22, false);
                    }
                    if (linkedHashSet2.size() >= iMax) {
                        break;
                    }
                }
                if (linkedHashSet2.size() >= iMax) {
                    break;
                }
            }
        }
        int i55 = 5;
        if (linkedHashSet2.size() < iMax) {
            xh0 xh0Var = new xh0(portalVpnService, 0);
            xh0 xh0Var2 = new xh0(portalVpnService, 1);
            xh0 xh0Var3 = new xh0(portalVpnService, i2);
            xh0 xh0Var4 = new xh0(3);
            xh0 xh0Var5 = new xh0(4);
            cz[] czVarArr = new cz[5];
            czVarArr[0] = xh0Var;
            czVarArr[1] = xh0Var2;
            czVarArr[i2] = xh0Var3;
            czVarArr[3] = xh0Var4;
            czVarArr[4] = xh0Var5;
            Iterator it20 = ig.G0(arrayList4, z11.g(czVarArr)).iterator();
            while (it20.hasNext()) {
                d0(linkedHashSet2, linkedHashMap4, linkedHashMap5, (qj0) it20.next(), false);
                if (linkedHashSet2.size() >= iMax) {
                    break;
                }
            }
        }
        z80 z80Var4 = z80.a;
        z80.c("Проверка WARP-конфигураций: reverify=" + auVar7.size() + ", total=" + linkedHashSet2.size() + ". " + ig.x0(linkedHashSet2, ",", new xh0(i55), 30));
        return ig.M0(linkedHashSet2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(defpackage.tf r11) {
        /*
            r10 = this;
            g71 r0 = r11.Y0()
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto L24
            java.lang.String r3 = r0.h
            if (r3 == 0) goto L24
            java.lang.CharSequence r3 = defpackage.pw0.L0(r3)
            java.lang.String r3 = r3.toString()
            if (r3 == 0) goto L24
            int r4 = r3.length()
            if (r4 <= 0) goto L1e
            goto L1f
        L1e:
            r3 = r2
        L1f:
            if (r3 != 0) goto L22
            goto L24
        L22:
            r9 = r3
            goto L34
        L24:
            java.lang.String r3 = r11.W()
            if (r3 != 0) goto L2b
            r3 = r1
        L2b:
            java.lang.CharSequence r3 = defpackage.pw0.L0(r3)
            java.lang.String r3 = r3.toString()
            goto L22
        L34:
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.i
            if (r0 == 0) goto L51
            java.lang.CharSequence r0 = defpackage.pw0.L0(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L51
            int r3 = r0.length()
            if (r3 <= 0) goto L4b
            goto L4c
        L4b:
            r0 = r2
        L4c:
            if (r0 != 0) goto L4f
            goto L51
        L4f:
            r5 = r0
            goto L62
        L51:
            java.lang.String r0 = r11.g0()
            if (r0 != 0) goto L58
            goto L59
        L58:
            r1 = r0
        L59:
            java.lang.CharSequence r0 = defpackage.pw0.L0(r1)
            java.lang.String r0 = r0.toString()
            goto L4f
        L62:
            boolean r0 = defpackage.pw0.s0(r9)
            if (r0 != 0) goto L90
            boolean r0 = defpackage.pw0.s0(r5)
            if (r0 == 0) goto L6f
            goto L90
        L6f:
            java.io.File r0 = r10.getExternalFilesDir(r2)
            if (r0 != 0) goto L79
            java.io.File r0 = r10.getFilesDir()
        L79:
            r7 = r0
            java.lang.Thread r0 = new java.lang.Thread
            k90 r4 = new k90
            r8 = r10
            r6 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r10 = "PortalMasqueDoubleEnroll"
            r0.<init>(r4, r10)
            r10 = 1
            r0.setDaemon(r10)
            r0.start()
            return
        L90:
            z80 r10 = defpackage.z80.a
            java.lang.String r10 = "ADB debug: двойной выпуск MASQUE невозможен — нет токена или device id."
            defpackage.z80.c(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.c1(tf):void");
    }

    public final void c2(tf tfVar, String str) throws JSONException, InterruptedException, IOException {
        String strC = np0.c(str);
        if (strC.equals("eu") || strC.equals("us")) {
            z80 z80Var = z80.a;
            StringBuilder sb = new StringBuilder("Opera endpoints получены через WARP-bootstrap. Мягко переключаемся на Opera ");
            Locale locale = Locale.US;
            locale.getClass();
            String upperCase = strC.toUpperCase(locale);
            upperCase.getClass();
            sb.append(upperCase);
            sb.append('.');
            z80.c(sb.toString());
            tfVar.s();
            this.J1 = -1;
            int iZ = z();
            if (!z2(iZ) || this.K1) {
                return;
            }
            E0(strC, iZ);
        }
    }

    public final void d1(tf tfVar, boolean z) throws JSONException, IOException {
        String string;
        String strH0 = tfVar.H0();
        if (strH0 == null) {
            strH0 = "";
        }
        File externalFilesDir = getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = getFilesDir();
        }
        File file = new File(externalFilesDir, "masque_config_dump.json");
        if (pw0.s0(strH0)) {
            rv.j0(file, "{}", rd.a);
            z80 z80Var = z80.a;
            z80.c("ADB debug: профиля MASQUE в службе нет — выгружен пустой объект.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strH0);
            if (!z) {
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                for (String str : hs0.H(new oi(new p8(4, itKeys)))) {
                    if (a40.a(str, "private_key") || a40.a(str, "access_token")) {
                        jSONObject.put(str, '<' + jSONObject.optString(str).length() + " символов>");
                    }
                }
            }
            string = jSONObject.toString(2);
        } catch (Exception e) {
            string = "не разобрано: " + e.getMessage();
        }
        string.getClass();
        rv.j0(file, string, rd.a);
        z80 z80Var2 = z80.a;
        z80.c(z ? "ADB debug: профиль MASQUE выгружен БЕЗ маскировки в " + file.getAbsolutePath() + ". Файл содержит приватный ключ — удалить после замера." : "ADB debug: профиль MASQUE выгружен в " + file.getAbsolutePath() + '.');
    }

    public final boolean d2(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            return false;
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasTransport(4) && !T2(connectivityManager, network)) {
                return true;
            }
        }
        return false;
    }

    public final void d4() {
        this.U0 = 0L;
        PowerManager.WakeLock wakeLock = this.T0;
        if (wakeLock == null) {
            return;
        }
        try {
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable unused) {
        }
    }

    public final List d6(ArrayList arrayList) {
        Set set = this.S1;
        if (!set.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!set.contains(((m81) obj).d)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return arrayList;
    }

    public final void e3(tf tfVar, String str) throws Throwable {
        String strN;
        String strS;
        String strN2;
        yu yuVar = yu.e;
        yu yuVar2 = yu.d;
        boolean zX1 = tfVar.X1();
        int i = this.T1.get();
        Set set = zu.a;
        set.getClass();
        if (zX1) {
            String string = pw0.L0(str).toString();
            if (string != null) {
                Locale locale = Locale.US;
                strN2 = c40.n(locale, string, locale);
            } else {
                strN2 = null;
            }
            if (strN2 == null) {
                strN2 = "";
            }
            if (strN2.length() != 0) {
                ArrayList arrayList = new ArrayList(kg.h0(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String string2 = pw0.L0((String) it.next()).toString();
                    Locale locale2 = Locale.US;
                    locale2.getClass();
                    String upperCase = string2.toUpperCase(locale2);
                    upperCase.getClass();
                    arrayList.add(upperCase);
                }
                if (ig.P0(arrayList).contains(strN2) && i < 5) {
                    yuVar2 = yuVar;
                }
            }
        }
        if (zX1) {
            z80 z80Var = z80.a;
            Set set2 = zu.a;
            String string3 = pw0.L0(str).toString();
            if (string3 != null) {
                Locale locale3 = Locale.US;
                strN = c40.n(locale3, string3, locale3);
            } else {
                strN = null;
            }
            if (strN == null) {
                strN = "";
            }
            if (strN.length() == 0) {
                strN = "неизвестен";
            }
            int iOrdinal = yuVar2.ordinal();
            if (iOrdinal == 0) {
                strS = gg0.s("Узел Cloudflare: ", strN, " — оставляем.");
            } else {
                if (iOrdinal != 1) {
                    s7.s();
                    return;
                }
                StringBuilder sbK = gg0.k("Узел Cloudflare: ", strN, " в списке нежелательных — берём следующую точку входа (");
                sbK.append(i + 1);
                sbK.append(" из 5).");
                strS = sbK.toString();
            }
            z80.c(strS);
            if (yuVar2 != yuVar) {
                return;
            }
            String strV0 = tfVar.v0();
            String string4 = strV0 != null ? pw0.L0(strV0).toString() : null;
            String str2 = string4 != null ? string4 : "";
            if (pw0.s0(str2)) {
                z80.c("Обход узла: текущая точка входа неизвестна — переключаться не с чего.");
                return;
            }
            Set set3 = this.S1;
            set3.getClass();
            set3.add(str2);
            this.T1.incrementAndGet();
            z80.c("Обход узла: вычёркиваем " + str2 + " на этот сеанс и переподключаемся.");
            int iZ = z();
            if (!z2(iZ) || this.K1) {
                return;
            }
            C5(null, false, iZ, false);
        }
    }

    public final void e4(qj0 qj0Var, String str) {
        String string = pw0.L0(g2).toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        if (xw0.j0(upperCase, "WARP", false)) {
            String str2 = qj0Var.c.b;
            if (pw0.s0(str2)) {
                str2 = "wireguard";
            }
            String str3 = str2;
            String str4 = qj0Var.c.a;
            String strE = gg0.e(qj0Var.a, "[", "]");
            int i = qj0Var.b;
            String strP3 = p3(qj0Var.d);
            String strB0 = b0(qj0Var);
            if (pw0.s0(str)) {
                str = "default";
            }
            this.a0 = new nj0(str3, str4, strE, i, strP3, strB0, str, qj0Var.e, qj0Var.c.m);
            this.b0 = false;
            if (qj0Var.e == null || !qj0Var.c.m) {
                return;
            }
            this.c0 = 0L;
            this.d0 = null;
        }
    }

    public final boolean f1(String str, int i) throws JSONException, InterruptedException, IOException {
        if (!z2(i)) {
            if (!a2.contains(str)) {
                return false;
            }
            W2(str.concat("/transport"), i);
            return false;
        }
        if (this.Y0 == i) {
            long j = this.Z0;
            if (j > 0 && SystemClock.elapsedRealtime() - j <= 20000) {
                z80 z80Var = z80.a;
                z80.c("Транспорт уже очищен для текущего connect-сеанса. Повторную зачистку пропускаем: ".concat(str));
                return true;
            }
        }
        z80 z80Var2 = z80.a;
        z80.c("Готовим чистое транспортное состояние перед новым циклом: ".concat(str));
        J5(1200L, true);
        H5(1200L, true, true);
        try {
            XrayBridge xrayBridge = XrayBridge.a;
            XrayBridge.g();
        } catch (Throwable unused) {
        }
        z0();
        this.Y0 = i;
        this.Z0 = SystemClock.elapsedRealtime();
        return z2(i);
    }

    public final int f3(int i) throws IOException {
        int iIntValue;
        Integer numZ;
        try {
            Socket socket = new Socket();
            try {
                Object obj = dg0.a;
                socket.connect(dg0.s(this), i);
                socket.setSoTimeout(i);
                OutputStream outputStream = socket.getOutputStream();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Charset charset = rd.c;
                byte[] bytes = "GET http://1.1.1.1/cdn-cgi/trace HTTP/1.1\r\nHost: 1.1.1.1\r\nConnection: keep-alive\r\n\r\n".getBytes(charset);
                bytes.getClass();
                outputStream.write(bytes);
                outputStream.flush();
                InputStream inputStream = socket.getInputStream();
                inputStream.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                String line = bufferedReader.readLine();
                if (line == null) {
                    line = "";
                }
                int i2 = 0;
                List listB0 = pw0.B0(pw0.L0(line).toString(), new char[]{' '}, 6);
                int iIntValue2 = (listB0.size() < 2 || !xw0.j0((String) listB0.get(0), "HTTP/", true) || (numZ = ww0.Z((String) listB0.get(1))) == null) ? -1 : numZ.intValue();
                if (200 > iIntValue2 || iIntValue2 >= 400) {
                    i2 = -1;
                } else {
                    loop0: while (true) {
                        iIntValue = -1;
                        while (true) {
                            String line2 = bufferedReader.readLine();
                            if (line2 == null || line2.length() == 0) {
                                break loop0;
                            }
                            if (xw0.j0(line2, "Content-Length:", true)) {
                                Integer numZ2 = ww0.Z(pw0.L0(pw0.D0(line2, ':', line2)).toString());
                                if (numZ2 != null) {
                                    iIntValue = numZ2.intValue();
                                }
                            }
                        }
                    }
                    if (iIntValue >= 0 && iIntValue < 8193) {
                        char[] cArr = new char[1024];
                        while (iIntValue > 0) {
                            int i3 = bufferedReader.read(cArr, 0, Math.min(iIntValue, 1024));
                            if (i3 <= 0) {
                                break;
                            }
                            iIntValue -= i3;
                        }
                    }
                    int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                    if (iElapsedRealtime >= 0) {
                        i2 = iElapsedRealtime;
                    }
                }
                socket.close();
                return i2;
            } finally {
            }
        } catch (Exception unused) {
            return -1;
        }
    }

    public final void f4(qj0 qj0Var, tf tfVar) {
        m81 m81VarN1;
        if (xw0.d0(qj0Var.c.b, "masque") || (m81VarN1 = N1(qj0Var, tfVar)) == null || !tf.Z1(m81VarN1)) {
            return;
        }
        m81 m81Var = Z1;
        if (a40.a(m81Var != null ? m81Var.a : null, m81VarN1.a)) {
            return;
        }
        Z1 = m81VarN1;
        z80 z80Var = z80.a;
        z80.c("Семя " + m81VarN1.d + ':' + m81VarN1.e + " поднялось в этом процессе — контроль пробы Proton будет сравнивать с ним.");
    }

    public final void f5(String str) {
        g2 = str;
        String string = pw0.L0(str).toString();
        Locale locale = Locale.ROOT;
        String strN = c40.n(locale, string, locale);
        if (!xw0.j0(strN, "WARP", false)) {
            v0();
        }
        if (xw0.j0(strN, "OPERA", false)) {
            this.H = "OPERA";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x1809  */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x180c  */
    /* JADX WARN: Removed duplicated region for block: B:1022:0x184e  */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x1855 A[LOOP:69: B:1023:0x184f->B:1025:0x1855, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:1031:0x1874  */
    /* JADX WARN: Removed duplicated region for block: B:1033:0x1878  */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x1880  */
    /* JADX WARN: Removed duplicated region for block: B:1045:0x18a0  */
    /* JADX WARN: Removed duplicated region for block: B:1046:0x18a2  */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x18a5  */
    /* JADX WARN: Removed duplicated region for block: B:1167:0x07a8 A[EDGE_INSN: B:1167:0x07a8->B:294:0x07a8 BREAK  A[LOOP:18: B:291:0x073c->B:293:0x0746], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1168:0x07ee A[EDGE_INSN: B:1168:0x07ee->B:298:0x07ee BREAK  A[LOOP:19: B:295:0x07cd->B:297:0x07d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x0a95 A[EDGE_INSN: B:1191:0x0a95->B:384:0x0a95 BREAK  A[LOOP:26: B:360:0x09ff->B:383:0x0a89], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x0a89 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1203:0x0c41 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1205:0x0c6c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1208:0x0d16 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1216:0x0ddc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1217:0x0de4 A[EDGE_INSN: B:1217:0x0de4->B:567:0x0de4 BREAK  A[LOOP:36: B:538:0x0d60->B:565:0x0dd3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x0f98 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1223:0x104b A[EDGE_INSN: B:1223:0x104b->B:658:0x104b BREAK  A[LOOP:40: B:655:0x1026->B:657:0x102f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1225:0x113e A[EDGE_INSN: B:1225:0x113e->B:695:0x113e BREAK  A[LOOP:42: B:692:0x111c->B:694:0x1125], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1231:0x119b A[EDGE_INSN: B:1231:0x119b->B:714:0x119b BREAK  A[LOOP:44: B:702:0x1166->B:713:0x1197], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1235:0x11fc A[EDGE_INSN: B:1235:0x11fc->B:721:0x11fc BREAK  A[LOOP:46: B:718:0x11de->B:720:0x11e8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:1313:0x17de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05d2 A[LOOP:14: B:243:0x05d0->B:244:0x05d2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0746 A[LOOP:18: B:291:0x073c->B:293:0x0746, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07d6 A[LOOP:19: B:295:0x07cd->B:297:0x07d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0a08  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0ba1  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0bef  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0c51  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0cb5  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0d1e  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0dd3 A[LOOP:36: B:538:0x0d60->B:565:0x0dd3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0dea  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0e2d A[LOOP:37: B:571:0x0e27->B:573:0x0e2d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0e56 A[EDGE_INSN: B:1393:0x0e56->B:576:0x0e56 BREAK  A[LOOP:85: B:578:0x0e5e->B:588:0x0e84], PHI: r3
      0x0e56: PHI (r3v211 java.util.List) = (r3v168 java.util.List), (r3v169 java.util.List) binds: [B:575:0x0e54, B:1393:0x0e56] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0e8e  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0f29  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0f9b A[LOOP:39: B:628:0x0f3b->B:641:0x0f9b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0fc6  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0fda  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0ffb  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x1017  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x1020  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x102f A[LOOP:40: B:655:0x1026->B:657:0x102f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:660:0x1051  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x1099  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x109c  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x10bb  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x10c4  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x10d0 A[LOOP:41: B:685:0x10ca->B:687:0x10d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x10e3  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x1102  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x1125 A[LOOP:42: B:692:0x111c->B:694:0x1125, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:698:0x1149  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x1170  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x11af A[LOOP:45: B:715:0x11ad->B:716:0x11af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:720:0x11e8 A[LOOP:46: B:718:0x11de->B:720:0x11e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:723:0x1212  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x13d2  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x1510  */
    /* JADX WARN: Removed duplicated region for block: B:835:0x155f  */
    /* JADX WARN: Removed duplicated region for block: B:836:0x1561  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x1582  */
    /* JADX WARN: Removed duplicated region for block: B:844:0x158f  */
    /* JADX WARN: Removed duplicated region for block: B:847:0x1598  */
    /* JADX WARN: Removed duplicated region for block: B:848:0x159a  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x15bb  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x15c7  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x15df  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x1662  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x1680  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x16dc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:983:0x17c6  */
    /* JADX WARN: Removed duplicated region for block: B:991:0x17e4  */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v47, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List g1(int r60, defpackage.tf r61, java.util.List r62) {
        /*
            Method dump skipped, instructions count: 6556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.g1(int, tf, java.util.List):java.util.List");
    }

    public final int g3(Network network, int i) {
        Integer num;
        int iIntValue = -1;
        if (network == null) {
            return -1;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        long j = i * 2;
        if (j < 1200) {
            j = 1200;
        }
        try {
            Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new x20(this, network, i));
            try {
                num = (Integer) futureSubmit.get(j, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                futureSubmit.cancel(true);
                num = -1;
            }
            num.getClass();
            iIntValue = num.intValue();
        } catch (Exception unused2) {
        } catch (Throwable th) {
            executorServiceNewSingleThreadExecutor.shutdownNow();
            throw th;
        }
        executorServiceNewSingleThreadExecutor.shutdownNow();
        return iIntValue;
    }

    public final void g4(qj0 qj0Var) {
        ck0 ck0Var = qj0Var.c;
        if (xw0.d0(ck0Var.b, "masque")) {
            String str = (String) this.m.remove(d3(ck0Var, qj0Var.a, qj0Var.b));
            if (str == null) {
                return;
            }
            new tf(this).R3("masque", str, true);
            z80 z80Var = z80.a;
            gg0.o("SNI ", str, " запомнен как рабочий для MASQUE на этой сети.");
        }
    }

    public final void g5(qj0 qj0Var) {
        String str = xw0.d0(qj0Var.c.b, "masque") ? "MASQUE" : xw0.d0(qj0Var.d, "proton") ? "AWG Proton" : new tf(this).e2() ? "AWG" : "WARP";
        if (!a40.a(this.H, str)) {
            this.H = str;
        }
        this.t0 = qj0Var.a;
        this.u0 = qj0Var.b;
        this.x1 = qj0Var.c.a;
    }

    public final void h4(int i, long j, String str, String str2, String str3) {
        if (1 > i || i >= 65536) {
            return;
        }
        String strR0 = R0(i, str, str2, str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 15000) {
            j = 15000;
        }
        this.i1.put(strR0, Long.valueOf(jCurrentTimeMillis + j));
    }

    public final void h5(boolean z) {
        if (this.g0) {
            try {
                Kiberportal.setMasqueFakeBurstEnabled(z);
            } catch (Throwable th) {
                this.g0 = false;
                z80 z80Var = z80.a;
                gg0.q(th, new StringBuilder("Optional JNI setMasqueFakeBurstEnabled недоступен. Отключаем fake-burst toggle для текущей native-библиотеки: "));
            }
        }
    }

    public final List i0(ArrayList arrayList, tf tfVar) {
        ck0 ck0Var;
        boolean z;
        m81 m81Var;
        ck0 ck0Var2;
        qj0 qj0Var;
        boolean z2;
        String str;
        char c;
        boolean zE2 = tfVar.e2();
        List listD1 = tfVar.D1(null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listD1) {
            if (!((m81) obj).n) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            boolean zD0 = true;
            c = 1;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList2.get(i);
            i++;
            m81 m81Var2 = (m81) obj2;
            if (!zE2) {
                zD0 = xw0.d0(m81Var2.f, "bundled-seed");
            } else if (!m81Var2.o || xw0.d0(m81Var2.b, "masque")) {
                zD0 = false;
            }
            if (zD0) {
                arrayList3.add(obj2);
            }
        }
        List listG0 = ig.G0(arrayList3, new lk0(20, new lk0(19, new lk0(18, new lk0(17, new ok0(tfVar, c == true ? 1 : 0))))));
        StringBuilder sb = new StringBuilder("buildWarpNetworkAdaptationAttemptSet: bundledSeedCount=");
        sb.append(listG0.size());
        sb.append(", modes=");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : listG0) {
            String str2 = ((m81) obj3).c;
            Object arrayList4 = linkedHashMap.get(str2);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(str2, arrayList4);
            }
            ((List) arrayList4).add(obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(na0.U(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), Integer.valueOf(((List) entry.getValue()).size()));
        }
        sb.append(linkedHashMap2);
        Log.w("PortalAdapt", sb.toString());
        boolean zIsEmpty = listG0.isEmpty();
        au auVar = au.d;
        if (zIsEmpty) {
            return auVar;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj4 = arrayList.get(i2);
            i2++;
            qj0 qj0Var2 = (qj0) obj4;
            linkedHashMap3.putIfAbsent(f0(qj0Var2.b, qj0Var2.c.a, qj0Var2.a), qj0Var2);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj5 = arrayList.get(i3);
            i3++;
            StringBuilder sb2 = new StringBuilder();
            ck0 ck0Var3 = ((qj0) obj5).c;
            String str3 = ck0Var3.b;
            Locale locale = Locale.ROOT;
            c40.p(str3, locale, sb2, '|');
            String lowerCase = ck0Var3.a.toLowerCase(locale);
            lowerCase.getClass();
            sb2.append(lowerCase);
            linkedHashMap4.putIfAbsent(sb2.toString(), ck0Var3);
        }
        ArrayList arrayList5 = new ArrayList();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            m81 m81Var3 = (m81) it.next();
            String str4 = m81Var3.c;
            String str5 = m81Var3.A;
            String str6 = m81Var3.f;
            String str7 = m81Var3.g;
            boolean z3 = m81Var3.o;
            String str8 = m81Var3.b;
            String str9 = m81Var3.d;
            List list = listG0;
            qj0 qj0Var3 = (qj0) linkedHashMap3.get(f0(m81Var3.e, str4, str9));
            ck0 ck0Var4 = qj0Var3 != null ? qj0Var3.c : null;
            StringBuilder sb3 = new StringBuilder();
            LinkedHashMap linkedHashMap5 = linkedHashMap3;
            Locale locale2 = Locale.ROOT;
            c40.p(str8, locale2, sb3, '|');
            String lowerCase2 = str4.toLowerCase(locale2);
            lowerCase2.getClass();
            sb3.append(lowerCase2);
            String string = sb3.toString();
            String strY0 = pw0.y0(str4, "-mask");
            AtomicInteger atomicInteger2 = atomicInteger;
            StringBuilder sb4 = new StringBuilder();
            Iterator it2 = it;
            c40.p(str8, locale2, sb4, '|');
            String lowerCase3 = strY0.toLowerCase(locale2);
            lowerCase3.getClass();
            sb4.append(lowerCase3);
            String string2 = sb4.toString();
            if (ck0Var4 == null) {
                ck0Var = (ck0) linkedHashMap4.get(string);
                if (ck0Var == null) {
                    ck0Var = (ck0) linkedHashMap4.get(string2);
                }
            } else {
                ck0Var = ck0Var4;
            }
            if (ck0Var != null) {
                String strE = gg0.e(str9, "[", "]");
                boolean zE22 = E2(m81Var3);
                boolean z4 = z3 && g2(str7);
                int i4 = m81Var3.e;
                String str10 = m81Var3.c;
                if (pw0.s0(str8)) {
                    str8 = ck0Var.b;
                }
                String str11 = zE22 ? "off" : ck0Var.d;
                String str12 = zE22 ? "plain-wireguard" : ck0Var.h;
                if (zE22) {
                    z2 = zE22;
                    str = "off";
                } else {
                    z2 = zE22;
                    str = ck0Var.j;
                }
                qj0Var = new qj0(strE, i4, ck0.a(ck0Var, str10, str8, str11, auVar, false, str12, str, false, z2 || ck0Var.l, z4, z2 || ck0Var.n, 68), p3(str6), z3 ? str9 : null, m81Var3.m, !pw0.s0(str5) ? str5 : null);
            } else {
                atomicInteger2.incrementAndGet();
                String strY02 = pw0.y0(pw0.x0(pw0.L0(str9).toString(), "["), "]");
                String string3 = pw0.L0(str4).toString();
                if (pw0.s0(string3)) {
                    string3 = "warp-awg";
                }
                String str13 = string3;
                String lowerCase4 = str13.toLowerCase(locale2);
                lowerCase4.getClass();
                int i5 = m81Var3.e;
                String string4 = pw0.L0(str8).toString();
                if (pw0.s0(string4)) {
                    z = false;
                    string4 = xw0.j0(lowerCase4, "masque", false) ? "masque" : "wireguard";
                } else {
                    z = false;
                }
                if ((string4.equalsIgnoreCase("masque") || xw0.j0(lowerCase4, "masque", z)) ? true : z) {
                    String str14 = pw0.l0(lowerCase4, "consumer", z) ? "consumer-masque.cloudflareclient.com" : "zt-masque.cloudflareclient.com";
                    m81Var = m81Var3;
                    ck0Var2 = new ck0(str13, "masque", "off", auVar, false, str14, null, null, false, false, false, false, 16256);
                } else {
                    m81Var = m81Var3;
                    boolean zE23 = E2(m81Var);
                    ck0Var2 = new ck0(str13, "wireguard", zE23 ? "off" : "handshake", auVar, false, null, zE23 ? "plain-wireguard" : null, zE23 ? "off" : null, false, zE23, (z3 && g2(str7)) ? true : z, zE23, 64);
                }
                qj0Var = new qj0(strY02, i5, ck0Var2, p3(str6), z3 ? str9 : null, m81Var.m, !pw0.s0(str5) ? str5 : null);
            }
            arrayList5.add(qj0Var);
            listG0 = list;
            linkedHashMap3 = linkedHashMap5;
            atomicInteger = atomicInteger2;
            it = it2;
        }
        List list2 = listG0;
        z80 z80Var = z80.a;
        z80.c("Адаптация WARP: подготовлено " + arrayList5.size() + '/' + list2.size() + " сохранённых профилей, fallback=" + atomicInteger.get() + ". " + ig.x0(ig.H0(arrayList5, 12), ",", new xh0(this, 15), 30));
        return arrayList5;
    }

    public final void i4(tf tfVar, g61 g61Var, String str) {
        z80 z80Var = z80.a;
        z80.c("VLESS профиль " + g61Var.b() + " отклонён (" + str + ").");
        StringBuilder sb = new StringBuilder("Профиль ");
        sb.append(this.F);
        sb.append('/');
        P3(tfVar, gg0.g(sb, this.G, " не ответил — берём следующий."), false);
    }

    public final void i5(boolean z, String str) {
        if (this.h0) {
            try {
                Kiberportal.setTelegramTransparentProxyConfig(z, str);
            } catch (Throwable th) {
                this.h0 = false;
                z80 z80Var = z80.a;
                gg0.q(th, new StringBuilder("Optional JNI setTelegramTransparentProxyConfig недоступен. Отключаем transparent Telegram relay для текущей native-библиотеки: "));
            }
        }
    }

    public final List j0(tf tfVar, List list) {
        int i;
        int i2;
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!a40.a(((qj0) obj).c.b, "masque")) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List list2 = arrayList;
        if (zIsEmpty) {
            list2 = list;
        }
        List listB0 = B0(tfVar, list2);
        boolean zIsEmpty2 = listB0.isEmpty();
        List list3 = listB0;
        if (zIsEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!a40.a(((qj0) obj2).c.b, "masque")) {
                    arrayList2.add(obj2);
                }
            }
            boolean zIsEmpty3 = arrayList2.isEmpty();
            list3 = arrayList2;
            if (zIsEmpty3) {
                list3 = list;
            }
        }
        List listH0 = ig.H0(list3, 8);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        qj0 qj0Var = (qj0) ig.t0(listH0);
        if (qj0Var != null) {
            linkedHashSet.add(qj0Var);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : listH0) {
            qj0 qj0Var2 = (qj0) obj3;
            StringBuilder sb = new StringBuilder();
            String str = qj0Var2.c.a;
            Locale locale = Locale.ROOT;
            c40.p(str, locale, sb, '|');
            String lowerCase = pw0.y0(pw0.x0(pw0.L0(qj0Var2.a).toString(), "["), "]").toLowerCase(locale);
            lowerCase.getClass();
            sb.append(lowerCase);
            String string = sb.toString();
            Object arrayList3 = linkedHashMap.get(string);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(string, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            i = 2;
            i2 = 10;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            List list4 = (List) next;
            ArrayList arrayList5 = new ArrayList(kg.h0(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(Integer.valueOf(((qj0) it2.next()).b));
            }
            if (ig.M0(ig.O0(arrayList5)).size() >= 2) {
                arrayList4.add(next);
            }
        }
        int i3 = 1;
        boolean z = false;
        List list5 = (List) ig.z0(arrayList4, z11.g(new oc0(i3), new oc0(i, this)));
        if (list5 != null) {
            k0(linkedHashSet, this, list5);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj4 : listH0) {
            qj0 qj0Var3 = (qj0) obj4;
            StringBuilder sb2 = new StringBuilder();
            int i4 = i3;
            c40.p(gg0.e(qj0Var3.a, "[", "]"), Locale.ROOT, sb2, '|');
            sb2.append(qj0Var3.b);
            String string2 = sb2.toString();
            Object arrayList6 = linkedHashMap2.get(string2);
            if (arrayList6 == null) {
                arrayList6 = new ArrayList();
                linkedHashMap2.put(string2, arrayList6);
            }
            ((List) arrayList6).add(obj4);
            i3 = i4;
        }
        int i5 = i3;
        Collection collectionValues2 = linkedHashMap2.values();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj5 : collectionValues2) {
            List list6 = (List) obj5;
            ArrayList arrayList8 = new ArrayList(kg.h0(list6, 10));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                String lowerCase2 = ((qj0) it3.next()).c.a.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                arrayList8.add(lowerCase2);
            }
            if (ig.M0(ig.O0(arrayList8)).size() >= 2) {
                arrayList7.add(obj5);
            }
        }
        oc0 oc0Var = new oc0(3);
        oc0 oc0Var2 = new oc0(4, this);
        cz[] czVarArr = new cz[2];
        czVarArr[0] = oc0Var;
        czVarArr[i5] = oc0Var2;
        List list7 = (List) ig.z0(arrayList7, z11.g(czVarArr));
        if (list7 != null) {
            k0(linkedHashSet, this, list7);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj6 : listH0) {
            qj0 qj0Var4 = (qj0) obj6;
            StringBuilder sb3 = new StringBuilder();
            c40.p(qj0Var4.c.a, Locale.ROOT, sb3, '|');
            sb3.append(qj0Var4.b);
            String string3 = sb3.toString();
            Object arrayList9 = linkedHashMap3.get(string3);
            if (arrayList9 == null) {
                arrayList9 = new ArrayList();
                linkedHashMap3.put(string3, arrayList9);
            }
            ((List) arrayList9).add(obj6);
        }
        Collection collectionValues3 = linkedHashMap3.values();
        ArrayList arrayList10 = new ArrayList();
        for (Object obj7 : collectionValues3) {
            List<qj0> list8 = (List) obj7;
            ArrayList arrayList11 = new ArrayList(kg.h0(list8, i2));
            for (qj0 qj0Var5 : list8) {
                StringBuilder sb4 = new StringBuilder();
                c40.p(gg0.e(qj0Var5.a, "[", "]"), Locale.ROOT, sb4, '|');
                sb4.append(o3(qj0Var5.g));
                arrayList11.add(sb4.toString());
                z = z;
            }
            boolean z2 = z;
            if (ig.M0(ig.O0(arrayList11)).size() >= 2) {
                arrayList10.add(obj7);
            }
            z = z2;
            i2 = 10;
        }
        oc0 oc0Var3 = new oc0(5, this);
        oc0 oc0Var4 = new oc0(6, this);
        cz[] czVarArr2 = new cz[2];
        czVarArr2[z ? 1 : 0] = oc0Var3;
        czVarArr2[i5] = oc0Var4;
        List list9 = (List) ig.z0(arrayList10, z11.g(czVarArr2));
        if (list9 != null) {
            k0(linkedHashSet, this, list9);
        }
        if (linkedHashSet.size() < 6) {
            Iterator it4 = F(listH0).iterator();
            while (it4.hasNext()) {
                linkedHashSet.add((qj0) it4.next());
            }
        }
        if (linkedHashSet.size() < 6) {
            Iterator it5 = listH0.iterator();
            while (it5.hasNext()) {
                linkedHashSet.add((qj0) it5.next());
                if (linkedHashSet.size() >= 6) {
                    break;
                }
            }
        }
        List listH02 = ig.H0(linkedHashSet, 6);
        z80 z80Var = z80.a;
        z80.c("WARP quality diagnostics shortlist: " + listH02.size() + " из top-" + listH0.size() + " ranked attempts. " + ig.x0(listH02, ",", new oc0(7), 30));
        return listH02;
    }

    public final void j4(long j, String str, String str2, long j2, String str3) {
        ConnectivityManager connectivityManager;
        Network networkL1;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!a40.a(this.S0, str) || jElapsedRealtime - this.Q0 >= j2) {
            this.S0 = str;
            this.Q0 = jElapsedRealtime;
            this.L0 = Math.max(this.L0, jElapsedRealtime + j);
            l(j + 2000);
            if (!Y1 || this.K1 || this.v || this.q.get() || this.z || this.F1.get()) {
                return;
            }
            if (a40.a(f2, "CONNECTED") || a40.a(f2, "CONNECTING")) {
                if (!a40.a(f2, "CONNECTING")) {
                    this.p0 = 0;
                    z80 z80Var = z80.a;
                    z80.c(str3);
                    S4(str2);
                    this.m1.removeCallbacks(this.n1);
                    this.m1.post(this.n1);
                    return;
                }
                if (a40.a(f2, "CONNECTING") && (connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class)) != null && (networkL1 = L1(connectivityManager)) != null && T2(connectivityManager, networkL1)) {
                    tf tfVar = new tf(this);
                    String strC1 = g2;
                    if (pw0.s0(strC1)) {
                        strC1 = tfVar.c1();
                    }
                    if (pw0.s0(strC1)) {
                        strC1 = null;
                    }
                    if (m(strC1)) {
                        z80 z80Var2 = z80.a;
                        gg0.o("Обнаружен уже поднятый рабочий VPN Киберпортал при состоянии CONNECTING (", str, "). Синхронизируем сервис с CONNECTED.");
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - tfVar.e1();
                    if (jCurrentTimeMillis < 0) {
                        jCurrentTimeMillis = 0;
                    }
                    if (jCurrentTimeMillis >= 8000) {
                        String strC12 = tfVar.c1();
                        if (pw0.s0(strC12)) {
                            strC12 = g2;
                        }
                        if (!p2(networkL1, I2(strC12) ? 1400 : 900, true)) {
                            z80 z80Var3 = z80.a;
                            z80.c("CONNECTING завис при живом системном VPN Киберпортал после события " + str + ": туннель не подтверждается уже " + jCurrentTimeMillis + " ms. Перезапускаем текущий сеанс.");
                            S5(tfVar);
                            return;
                        }
                    }
                }
                z80 z80Var4 = z80.a;
                z80.c("Ускоренную проверку VPN во время активного подключения пропускаем: connect-flow ещё не завершён.");
            }
        }
    }

    public final boolean j5(Integer num) {
        if (this.K1 || this.v || this.q.get()) {
            return true;
        }
        if (num != null) {
            return !z2(num.intValue());
        }
        return false;
    }

    public final boolean k2(long j) {
        if (n2(this)) {
            return false;
        }
        long j2 = this.B0;
        return j2 > 0 && SystemClock.elapsedRealtime() - j2 <= j;
    }

    public final void k4() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!a40.a(this.S0, "background-heartbeat") || jElapsedRealtime - this.Q0 >= 2000) {
            this.S0 = "background-heartbeat";
            this.Q0 = jElapsedRealtime;
            l(6000L);
            if (!Y1 || this.K1 || this.v || this.q.get() || this.z || this.F1.get()) {
                return;
            }
            if (a40.a(f2, "CONNECTED") || a40.a(f2, "CONNECTING")) {
                S4("background-heartbeat");
            }
        }
    }

    public final boolean k5(tf tfVar, String str) {
        if (w3(tfVar) || !u70.a.e(this).d) {
            return false;
        }
        String strB = np0.b(str);
        boolean zA = true;
        if (!strB.equals("eu") && !strB.equals("us")) {
            zA = true ^ np0.a(strB);
        }
        if (!zA) {
            return false;
        }
        Object obj = dg0.a;
        return dg0.y(this);
    }

    public final void l(long j) {
        long jN = ym.n(j, 2000L, 15000L);
        try {
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            if (powerManager == null) {
                return;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = this.T0;
            if (wakeLockNewWakeLock == null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(1, getPackageName() + ":recovery");
                wakeLockNewWakeLock.setReferenceCounted(false);
                this.T0 = wakeLockNewWakeLock;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!wakeLockNewWakeLock.isHeld() || this.U0 - jElapsedRealtime < 1000) {
                wakeLockNewWakeLock.acquire(jN);
            }
            this.U0 = Math.max(this.U0, jElapsedRealtime + jN);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l4(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.l4(java.lang.String):void");
    }

    public final boolean m(String str) throws IOException {
        Network networkL1;
        String upperCase;
        String string;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && (networkL1 = L1(connectivityManager)) != null && T2(connectivityManager, networkL1)) {
            String strC1 = new tf(this).c1();
            if (pw0.s0(strC1)) {
                strC1 = g2;
            }
            if (str == null || (string = pw0.L0(str).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            }
            if (upperCase == null) {
                upperCase = "";
            }
            String upperCase2 = pw0.L0(strC1).toString().toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            if (pw0.s0(upperCase) ? true : pw0.m0(upperCase, '-') ? upperCase2.equals(upperCase) : xw0.j0(upperCase2, upperCase, false)) {
                ik0 ik0VarV2 = v2(connectivityManager, networkL1);
                int i = I2(strC1) ? 1400 : 900;
                if (ik0VarV2.a && p2(networkL1, i, true)) {
                    a3();
                    Network network = ik0VarV2.c;
                    this.S = network != null ? network.toString() : null;
                    this.T = U(connectivityManager, ik0VarV2.c);
                    this.U = ik0VarV2.c == null;
                    this.F = 0;
                    this.G = 0;
                    Y1 = true;
                    this.z = false;
                    if (pw0.s0(strC1)) {
                        strC1 = "WARP";
                    }
                    f5(strC1);
                    z80 z80Var = z80.a;
                    z80.c("Обнаружен уже активный рабочий VPN Киберпортал. Повторный connect не требуется.");
                    A("CONNECTED");
                    return true;
                }
            }
        }
        return false;
    }

    public final void m4() {
        Object rq0Var;
        try {
            Intent intent = new Intent("com.kiberportal.lite.VPN_PROCESS_DOOMED");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            rq0Var = r21.a;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            z80.c("Не удалось позвать основной процесс на перезапуск: " + thA.getMessage() + ". Остаётся перезапуск средствами Android с его задержкой.");
        }
    }

    public final boolean m5(ConnectivityManager connectivityManager, tf tfVar) {
        boolean z = false;
        if (connectivityManager == null) {
            n5(this, "нет ConnectivityManager");
            return false;
        }
        if (!tfVar.p1()) {
            n5(this, "маскировка трафика отключена");
            return false;
        }
        if (!tfVar.s1().equals("auto")) {
            n5(this, "режим маскировки не AUTO");
            return false;
        }
        Network networkD5 = d5(connectivityManager);
        if (networkD5 == null) {
            n5(this, "подложная сеть не определена");
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(networkD5);
        if (networkCapabilities == null) {
            n5(this, "capabilities подложной сети недоступны");
            return false;
        }
        if (!networkCapabilities.hasTransport(0)) {
            n5(this, "активная подложная сеть не cellular");
            return false;
        }
        String strA = qq0.a(networkD5);
        if (strA == null) {
            n5(this, "не удалось собрать networkId для mobile сети");
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Boolean boolE0 = tfVar.e0(30000L, strA);
        Object obj = this.k0;
        if (boolE0 != null) {
            boolean zBooleanValue = boolE0.booleanValue();
            synchronized (obj) {
                this.l0 = strA;
                this.m0 = jElapsedRealtime;
                this.n0 = zBooleanValue;
            }
            if (zBooleanValue) {
                z80 z80Var = z80.a;
                z80.c("Для активной мобильной сети уже подтверждён режим белых списков. WARP сразу используем с AUTO-маскировкой только по доменам из white.sni.");
            }
            return zBooleanValue;
        }
        synchronized (obj) {
            if (strA.equals(this.l0) && jElapsedRealtime - this.m0 <= 30000) {
                return this.n0;
            }
            Iterator it = jg.c0(new ug0("1.1.1.1", 443), new ug0("1.0.0.1", 443), new ug0("8.8.8.8", 443)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ug0 ug0Var = (ug0) it.next();
                if (R5(networkD5, (String) ug0Var.d, ((Number) ug0Var.e).intValue(), 350)) {
                    z = true;
                    break;
                }
            }
            boolean z2 = !z;
            synchronized (this.k0) {
                this.l0 = strA;
                this.m0 = jElapsedRealtime;
                this.n0 = z2;
            }
            tf.i(tfVar, strA, z2);
            z80 z80Var2 = z80.a;
            z80.c(!z ? "Похоже, на мобильной сети действует ограниченный доступ/белые списки: публичные DNS IP (1.1.1.1/8.8.8.8) недоступны. Для WARP сразу включаем AUTO-маскировку и ограничиваем SNI доменами из white.sni." : "Публичные DNS IP доступны на мобильной сети. WARP AUTO-маскировку можно отложить до retry.");
            return z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(defpackage.tf r22, java.lang.String r23, java.util.List r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.n(tf, java.lang.String, java.util.List, java.lang.String):void");
    }

    public final boolean n4() {
        return this.L0 > SystemClock.elapsedRealtime();
    }

    public final void o(tf tfVar, String str) throws JSONException, IOException {
        boolean zA2 = tfVar.a2();
        Set setL = c.L(tfVar.q0());
        boolean zContains = setL.contains("cyrillic");
        String strX0 = ig.x0(qs0.T("cyrillic", setL), ",", null, 62);
        Set setK = c.K(tfVar.p0());
        String strX02 = ig.x0(setK, ",", null, 62);
        try {
            if (I2(str) || S2(str)) {
                Kiberportal.setDomainBypassPolicy(false, "", "", false);
                if (zA2) {
                    z80 z80Var = z80.a;
                    z80.c("Обход по доменам: транспорт " + str + " отдаёт TUN библиотеке tun2proxy, Go-ядро пакетов не видит — обход по зонам на нём не работает. Свои домены продолжают уходить мимо туннеля вырезом маршрута.");
                }
            } else {
                Kiberportal.setDomainBypassPolicy(zA2, strX0, strX02, zContains);
                if (zA2) {
                    z80 z80Var2 = z80.a;
                    z80.c("Обход по доменам передан ядру: зоны=[" + strX0 + "], кириллица=" + zContains + ", своих доменов=" + setK.size() + ", транспорт=" + str);
                    if (!this.N0 && (strX0.length() > 0 || zContains)) {
                        z80.c("Обход по зонам включён, но перехват DNS выключен: адреса учить неоткуда, зоны не сработают. Включите шифрованный DNS.");
                    }
                } else {
                    z80 z80Var3 = z80.a;
                    z80.c("Обход по доменам выключен — ядро сбросило выученные адреса.");
                }
            }
        } catch (Throwable th) {
            z80 z80Var4 = z80.a;
            gg0.q(th, new StringBuilder("Не удалось отдать ядру правила обхода по доменам: "));
        }
        N3(tfVar, str, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String o0(defpackage.ck0 r19, java.lang.String r20, int r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, defpackage.tf r27, java.util.List r28, defpackage.qj0 r29) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.o0(ck0, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, tf, java.util.List, qj0):java.lang.String");
    }

    public final boolean o2() {
        if (a40.a(f2, "CONNECTED") || a40.a(f2, "CONNECTING") || Y1) {
            return true;
        }
        tf tfVar = new tf(this);
        if (!tfVar.r2() && !tfVar.s2()) {
            String strD1 = tfVar.d1();
            long jCurrentTimeMillis = System.currentTimeMillis() - tfVar.e1();
            if (jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = 0;
            }
            return tfVar.Z0() != null && strD1.equals("CONNECTING") && 0 <= jCurrentTimeMillis && jCurrentTimeMillis < 12001;
        }
        return true;
    }

    public final void o4() {
        synchronized (this.x0) {
            this.x0.clear();
            this.y0 = 0;
            this.z0 = 0;
        }
    }

    public final boolean o5(ConnectivityManager connectivityManager, Network network) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.A0 <= 0 || jElapsedRealtime - this.A0 >= Q0()) {
            return false;
        }
        if (!l2(this)) {
            return true;
        }
        String strU = U(connectivityManager, network);
        if (strU == null) {
            strU = "";
        }
        String str = this.C0;
        if (str == null) {
            str = "";
        }
        if (!pw0.s0(strU) && !pw0.s0(str)) {
            return strU.equals(str);
        }
        String strS = S(connectivityManager, network);
        if (strS == null) {
            strS = "";
        }
        String str2 = this.D0;
        String str3 = str2 != null ? str2 : "";
        if (pw0.s0(strS) || pw0.s0(str3)) {
            return true;
        }
        return strS.equals(str3);
    }

    @Override // android.app.Service
    public final void onCreate() throws IOException {
        ConnectivityManager connectivityManager;
        super.onCreate();
        z80 z80Var = z80.a;
        z80.g(this);
        List list = mh0.a;
        mh0.c = getApplicationContext();
        new tf(this).d4();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            IntentFilter intentFilter = new IntentFilter("com.kiberportal.lite.STOP_VPN");
            pk0 pk0Var = this.M1;
            if (i >= 33) {
                registerReceiver(pk0Var, intentFilter, 4);
            } else {
                registerReceiver(pk0Var, intentFilter);
            }
        }
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
        intentFilter2.addAction("android.intent.action.SCREEN_ON");
        intentFilter2.addAction("android.intent.action.USER_PRESENT");
        pk0 pk0Var2 = this.P1;
        if (i >= 33) {
            registerReceiver(pk0Var2, intentFilter2, 4);
        } else {
            registerReceiver(pk0Var2, intentFilter2);
        }
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("android.net.conn.TETHER_STATE_CHANGED");
        intentFilter3.addAction("android.net.wifi.WIFI_AP_STATE_CHANGED");
        pk0 pk0Var3 = this.N1;
        try {
            if (i >= 33) {
                registerReceiver(pk0Var3, intentFilter3, 4);
            } else {
                registerReceiver(pk0Var3, intentFilter3);
            }
        } catch (Exception e) {
            z80 z80Var2 = z80.a;
            gg0.m(e, new StringBuilder("Не удалось подписаться на события раздачи: "));
        }
        if (this.a1 == null && (connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class)) != null) {
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(15).build();
            j30 j30Var = new j30(3, this);
            this.a1 = j30Var;
            try {
                connectivityManager.registerNetworkCallback(networkRequestBuild, j30Var);
            } catch (Exception unused) {
            }
        }
        this.m1.post(this.n1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.onDestroy():void");
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        z80 z80Var = z80.a;
        z80.c("Система отозвала VPN-сеанс Киберпортал. Считаем это внешним отключением и полностью останавливаем VPN.");
        u0(this, 52);
        super.onRevoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x027a, code lost:
    
        if (com.kiberportal.lite.PortalVpnService.Y1 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c9, code lost:
    
        if (defpackage.a40.a(com.kiberportal.lite.PortalVpnService.f2, "CONNECTED") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:686:0x0cb4, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0115, code lost:
    
        if (r11 == false) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:229:0x043b A[PHI: r3
      0x043b: PHI (r3v92 java.lang.Integer) = (r3v81 java.lang.Integer), (r3v83 java.lang.Integer) binds: [B:228:0x0439, B:233:0x044c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0951 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x099b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x0cb3 A[RETURN] */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r34, int r35, final int r36) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 3253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        tf tfVar = new tf(this);
        this.A = SystemClock.elapsedRealtime();
        String strD1 = tfVar.d1();
        boolean z = tfVar.Z0() != null;
        boolean z2 = a40.a(f2, "CONNECTED") || strD1.equals("CONNECTED");
        boolean z3 = a40.a(f2, "CONNECTING") || strD1.equals("CONNECTING");
        if (z2) {
            z80 z80Var = z80.a;
            z80.c("Пользователь закрыл задачу Киберпортал из недавних. Живой VPN оставляем работать без принудительного restore.");
        } else if (!this.v && z && (z3 || tfVar.Z())) {
            z80 z80Var2 = z80.a;
            z80.c("Пользователь закрыл задачу Киберпортал во время подключения. Останавливаем фоновые попытки и очищаем restart session.");
            u0(this, 48);
        }
        super.onTaskRemoved(intent);
    }

    @Override // com.example.operaproxy.ProxyVpnService
    public final void onTun2ProxyLog(String str) {
        str.getClass();
        if (pw0.s0(str)) {
            return;
        }
        z80 z80Var = z80.a;
        z80.c("[tun2proxy] ".concat(str));
        if (O2(str)) {
            s3("tun2proxy", str);
        }
        if (J2(str)) {
            r3(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(android.content.Intent r8, defpackage.tf r9) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.p(android.content.Intent, tf):void");
    }

    public final boolean p0(qj0 qj0Var, tf tfVar, boolean z) {
        String str;
        if (a40.a(qj0Var.c.b, "masque")) {
            return z;
        }
        wj0 wj0VarW4 = w4(qj0Var, tfVar);
        String str2 = wj0VarW4.e;
        return (str2 == null || !(pw0.s0(str2) ^ true) || wj0VarW4.f.isEmpty() || (str = wj0VarW4.g) == null || !(pw0.s0(str) ^ true)) ? false : true;
    }

    public final boolean p5(tf tfVar, String str) throws IOException {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        if (Q2(connectivityManager, d5(connectivityManager))) {
            return false;
        }
        tfVar.H2(12000L);
        this.Z = null;
        A("CONNECTING");
        S4("underlying-loss");
        z80 z80Var = z80.a;
        gg0.o("Подложная сеть отсутствует во время ", str, ". Приостанавливаем перебор до возврата Wi‑Fi или мобильного сигнала.");
        return true;
    }

    public final void q(VpnService.Builder builder, tf tfVar) throws PackageManager.NameNotFoundException {
        int iL1 = tfVar.l1();
        Set<String> setB = jp.b(this, tfVar);
        Set setK1 = tfVar.k1();
        ArrayList arrayList = new ArrayList(kg.h0(setK1, 10));
        Iterator it = setK1.iterator();
        while (it.hasNext()) {
            gg0.p((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            if (!pw0.s0(str) && !str.equals(getPackageName())) {
                arrayList2.add(obj);
            }
        }
        List listM0 = ig.M0(ig.O0(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM0) {
            String str2 = (String) obj2;
            if (iL1 != 1 || !setB.contains(str2)) {
                arrayList3.add(obj2);
            }
        }
        if (iL1 == 1) {
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                String str3 = (String) obj3;
                try {
                    builder.addAllowedApplication(str3);
                    i++;
                } catch (Exception e) {
                    z80 z80Var = z80.a;
                    gg0.m(e, gg0.k("Opera split tunneling: не удалось разрешить пакет ", str3, ": "));
                }
            }
            z80 z80Var2 = z80.a;
            z80.c("Opera split tunneling: только выбранные приложения (" + arrayList3.size() + "), пакет Киберпортал остаётся вне VPN, так как allow-list не включает его.");
            if (i == 0) {
                z80.c("Opera split tunneling: список allow пуст, трафик Киберпортал и остальные приложения остаются вне VPN.");
                return;
            }
            return;
        }
        if (iL1 != 2) {
            try {
                builder.addDisallowedApplication(getPackageName()).getClass();
            } catch (Exception e3) {
                z80 z80Var3 = z80.a;
                gg0.m(e3, new StringBuilder("Opera split tunneling: не удалось исключить пакет Киберпортал из VPN: "));
            }
            for (String str4 : setB) {
                try {
                    builder.addDisallowedApplication(str4).getClass();
                } catch (Exception e4) {
                    z80 z80Var4 = z80.a;
                    gg0.m(e4, gg0.k("Opera split tunneling: не удалось исключить пакет ", str4, " из VPN: "));
                }
            }
            z80 z80Var5 = z80.a;
            z80.c("Opera split tunneling: все приложения, кроме Киберпортал и прямых (" + setB.size() + "), идут через VPN.");
            return;
        }
        try {
            builder.addDisallowedApplication(getPackageName()).getClass();
        } catch (Exception e5) {
            z80 z80Var6 = z80.a;
            gg0.m(e5, new StringBuilder("Opera split tunneling: не удалось исключить пакет Киберпортал из VPN: "));
        }
        for (String str5 : ig.M0(ig.O0(ig.C0(arrayList3, setB)))) {
            try {
                builder.addDisallowedApplication(str5).getClass();
            } catch (Exception e6) {
                z80 z80Var7 = z80.a;
                gg0.m(e6, gg0.k("Opera split tunneling: не удалось исключить пакет ", str5, " из VPN: "));
            }
        }
        z80 z80Var8 = z80.a;
        z80.c("Opera split tunneling: VPN для всех, кроме выбранных приложений (" + arrayList3.size() + ") и прямых (" + setB.size() + "), пакет Киберпортал исключён из VPN.");
    }

    public final void q0() {
        AlarmManager alarmManager = (AlarmManager) getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return;
        }
        Context applicationContext = getApplicationContext();
        Intent intent = new Intent(getApplicationContext(), (Class<?>) PortalVpnService.class);
        intent.setAction("BACKGROUND_HEARTBEAT");
        PendingIntent service = PendingIntent.getService(applicationContext, 4515, intent, 603979776);
        if (service == null) {
            return;
        }
        alarmManager.cancel(service);
        service.cancel();
    }

    public final void q3(ck0 ck0Var, String str, int i) {
        if (xw0.d0(ck0Var.b, "masque")) {
            String strD3 = d3(ck0Var, str, i);
            LinkedHashMap linkedHashMap = this.l;
            Integer num = (Integer) linkedHashMap.get(strD3);
            linkedHashMap.put(strD3, Integer.valueOf(((num != null ? num.intValue() : 0) + 1) % 16));
            String str2 = (String) this.m.remove(strD3);
            if (str2 != null) {
                new tf(this).R3("masque", str2, false);
            }
        }
    }

    public final String q4(tf tfVar, String str) {
        Object rq0Var;
        t01 t01Var;
        t01 t01Var2;
        Set linkedHashSet;
        LinkedHashMap linkedHashMap = u01.a;
        Set set = du.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set set2 = u01.b;
        int i = 7;
        int i2 = 1;
        if (set2.isEmpty() || jCurrentTimeMillis - u01.c >= 60000) {
            try {
                List<ApplicationInfo> installedApplications = getPackageManager().getInstalledApplications(0);
                installedApplications.getClass();
                rq0Var = hs0.J(new vv(hs0.E(new p8(i2, installedApplications), new gj0(i)), true, new gj0(8)));
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (sq0.a(rq0Var) != null) {
                rq0Var = set;
            }
            set2 = (Set) rq0Var;
            u01.b = set2;
            u01.c = jCurrentTimeMillis;
        }
        if (!set2.isEmpty()) {
            Set setK1 = tfVar.k1();
            ArrayList arrayList = new ArrayList(kg.h0(setK1, 10));
            Iterator it = setK1.iterator();
            while (it.hasNext()) {
                String lowerCase = pw0.L0((String) it.next()).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                arrayList.add(lowerCase);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (!pw0.s0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Set setP0 = ig.P0(arrayList2);
            int iL1 = tfVar.l1();
            if (iL1 == 1) {
                linkedHashSet = new LinkedHashSet();
                for (Object obj2 : set2) {
                    if (setP0.contains((String) obj2)) {
                        linkedHashSet.add(obj2);
                    }
                }
            } else if (iL1 != 2) {
                set = set2;
            } else {
                linkedHashSet = new LinkedHashSet();
                for (Object obj3 : set2) {
                    if (!setP0.contains((String) obj3)) {
                        linkedHashSet.add(obj3);
                    }
                }
            }
            set = linkedHashSet;
        }
        if (set.isEmpty()) {
            return (String) ig.s0(t01.DEFAULT.d);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String lowerCase2 = pw0.L0((String) it2.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Iterator it3 = u01.a.entrySet().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    t01Var2 = t01.DEFAULT;
                    break;
                }
                Map.Entry entry = (Map.Entry) it3.next();
                t01Var2 = (t01) entry.getKey();
                List list = (List) entry.getValue();
                if (list == null || !list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        if (pw0.l0(lowerCase2, (CharSequence) it4.next(), false)) {
                            break;
                        }
                    }
                }
            }
            Object ip0Var = linkedHashMap2.get(t01Var2);
            if (ip0Var == null && !linkedHashMap2.containsKey(t01Var2)) {
                ip0Var = new ip0();
            }
            ip0 ip0Var2 = (ip0) ip0Var;
            ip0Var2.d++;
            linkedHashMap2.put(t01Var2, ip0Var2);
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            entry2.getClass();
            if ((entry2 instanceof f50) && !(entry2 instanceof da0)) {
                z11.Q(entry2, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry2.setValue(Integer.valueOf(((ip0) entry2.getValue()).d));
        }
        if (linkedHashMap2 instanceof f50) {
            z11.Q(linkedHashMap2, "kotlin.collections.MutableMap");
            throw null;
        }
        Map.Entry entry3 = (Map.Entry) ig.t0(ig.G0(linkedHashMap2.entrySet(), new wk0(i, new xk0(11))));
        if (entry3 == null || (t01Var = (t01) entry3.getKey()) == null) {
            t01Var = t01.DEFAULT;
        }
        List list2 = t01Var.d;
        if (list2.isEmpty()) {
            list2 = t01.DEFAULT.d;
        }
        StringBuilder sb = new StringBuilder();
        String lowerCase3 = pw0.L0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase3.getClass();
        sb.append(lowerCase3);
        sb.append('|');
        sb.append(t01Var.name());
        sb.append('|');
        sb.append(ig.x0(ig.F0(set), ",", null, 62));
        return (String) list2.get((int) ((sb.toString().hashCode() & Long.MAX_VALUE) % list2.size()));
    }

    public final boolean q5() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.W0 != 0 && jElapsedRealtime - this.W0 <= 20000) {
            this.X0++;
            return this.X0 >= 3;
        }
        this.W0 = jElapsedRealtime;
        this.X0 = 1;
        return false;
    }

    public final void r(String str, List list) {
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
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
        List listM0 = ig.M0(ig.O0(arrayList2));
        if (listM0.isEmpty()) {
            Kiberportal.setDnsInterceptPolicy(false, "", "", "");
            this.M0 = au.d;
            this.N0 = false;
            return;
        }
        Kiberportal.setDnsInterceptPolicy(true, ig.x0(listM0, ",", null, 62), "", "");
        this.M0 = listM0;
        this.N0 = true;
        z80 z80Var = z80.a;
        StringBuilder sbK = gg0.k("TUN-level DNS intercept: порядок резолверов задан без переустановки туннеля (", str, "): ");
        sbK.append(ig.x0(listM0, ", ", null, 62));
        z80.c(sbK.toString());
    }

    public final void r0() {
        this.k1.removeCallbacks(this.l1);
        AlarmManager alarmManager = (AlarmManager) getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return;
        }
        Context applicationContext = getApplicationContext();
        Intent intent = new Intent(getApplicationContext(), (Class<?>) PortalVpnService.class);
        intent.setAction("CONFIRM_STOP_CLEANUP");
        PendingIntent service = PendingIntent.getService(applicationContext, 4516, intent, 603979776);
        if (service == null) {
            return;
        }
        alarmManager.cancel(service);
        service.cancel();
    }

    public final boolean r2() {
        Object rq0Var;
        try {
            rq0Var = Boolean.valueOf(VpnService.prepare(this) == null);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Object obj = Boolean.FALSE;
        if (rq0Var instanceof rq0) {
            rq0Var = obj;
        }
        return ((Boolean) rq0Var).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r3(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.r3(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List r4(defpackage.qj0 r17, defpackage.tf r18) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.r4(qj0, tf):java.util.List");
    }

    public final jk0 s0(NetworkCapabilities networkCapabilities) {
        Integer numD1 = D1(networkCapabilities);
        jk0 jk0Var = jk0.e;
        jk0 jk0Var2 = jk0.d;
        if (numD1 != null) {
            return numD1.intValue() == getApplicationInfo().uid ? jk0Var2 : jk0Var;
        }
        String strE1 = E1(networkCapabilities);
        return pw0.s0(strE1) ? jk0.f : (pw0.l0(strE1, "PortalWARP", true) || pw0.l0(strE1, "PortalCONNECT", true)) ? jk0Var2 : jk0Var;
    }

    public final int s2(String str) {
        String string = pw0.L0(str).toString();
        if (!D2() && !k2(5500L) && (n2(this) || a40.a(string, "VPN не валидирован") || a40.a(string, "VPN потерял underlying networks") || a40.a(string, "tunnel-probe не проходит"))) {
            return 1;
        }
        if (n4() && (a40.a(string, "подложная сеть отсутствует") || a40.a(string, "VPN-интерфейс отсутствует") || a40.a(string, "VPN потерял underlying networks"))) {
            return 1;
        }
        if (n4() && I2(g2)) {
            return 2;
        }
        if (n4()) {
            return 1;
        }
        if (a40.a(string, "VPN потерял underlying networks") && I2(g2)) {
            return 3;
        }
        a40.a(string, "VPN потерял underlying networks");
        return 2;
    }

    public final void s3(String str, String str2) {
        String string = pw0.L0(str2).toString();
        if (pw0.s0(string) || !Y1 || this.K1 || this.v || this.q.get() || this.z) {
            return;
        }
        if (a40.a(f2, "CONNECTED") || a40.a(f2, "CONNECTING")) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append('|');
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            sb.append(lowerCase);
            String string2 = sb.toString();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!string2.equals(this.G0) || jElapsedRealtime - this.F0 >= 1500) {
                this.G0 = string2;
                this.F0 = jElapsedRealtime;
                this.B0 = 0L;
                this.C0 = null;
                this.D0 = null;
                StringBuilder sbO = c40.o(str, " сообщает о потере внешней сети (");
                sbO.append(pw0.J0(string, 120));
                sbO.append("). Сбрасываем старый tunnel-probe и ускоряем проверку VPN.");
                j4(8000L, "transport-loss", "underlying-loss", 1200L, sbO.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s4(defpackage.qj0 r6, defpackage.tf r7, boolean r8) {
        /*
            r5 = this;
            java.util.Map r0 = r7.d0()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            goto L20
        Lb:
            m81 r5 = r5.N1(r6, r7)
            if (r5 != 0) goto L12
            goto L20
        L12:
            int r6 = r5.e
            java.lang.String r1 = r5.d
            java.lang.String r5 = r5.a
            java.lang.Object r5 = r0.get(r5)
            bf r5 = (defpackage.bf) r5
            if (r5 != 0) goto L21
        L20:
            return
        L21:
            af r0 = r5.c
            java.lang.String r2 = r5.b
            java.lang.String r5 = r5.a
            r3 = 58
            java.lang.String r4 = "Фоновый подбор I1: "
            if (r8 == 0) goto L4b
            r7.n(r5)
            z80 r5 = defpackage.z80.a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r5.append(r1)
            r5.append(r3)
            r5.append(r6)
            java.lang.String r6 = " прошёл data-plane с именем "
            r5.append(r6)
            java.lang.String r6 = " — закрепляем."
            defpackage.c40.q(r5, r2, r6)
            return
        L4b:
            r7.o4(r5, r0)
            r7.n(r5)
            z80 r5 = defpackage.z80.a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r5.append(r1)
            r5.append(r3)
            r5.append(r6)
            java.lang.String r6 = " с именем "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r6 = " data-plane не дал — снимаем подбор, профиль возвращается к "
            r5.append(r6)
            if (r0 == 0) goto L83
            java.lang.String r6 = r0.b
            boolean r7 = defpackage.pw0.s0(r6)
            if (r7 != 0) goto L79
            goto L7a
        L79:
            r6 = 0
        L7a:
            if (r6 == 0) goto L83
            java.lang.String r7 = "имени "
            java.lang.String r6 = r7.concat(r6)
            goto L85
        L83:
            java.lang.String r6 = "I1 из прошивки"
        L85:
            r5.append(r6)
            r6 = 46
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            defpackage.z80.c(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.s4(qj0, tf, boolean):void");
    }

    public final void t0(final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, boolean z6) {
        if (z6 && a40.a(Looper.myLooper(), Looper.getMainLooper())) {
            B5("PortalCleanupStop", new ry() { // from class: mi0
                @Override // defpackage.ry
                public final Object b() {
                    boolean z7 = PortalVpnService.Y1;
                    this.d.t0(z, z2, z3, z4, z5, false);
                    return r21.a;
                }
            });
            return;
        }
        boolean z7 = true;
        if (this.q.compareAndSet(false, true)) {
            try {
                this.o0.incrementAndGet();
                this.Y0 = -1;
                this.Z0 = 0L;
                this.p0 = 0;
                o4();
                int i = this.o0.get();
                tf tfVar = new tf(this);
                if (!z3 && !z2) {
                    tfVar.v();
                }
                boolean z8 = !z3 && (this.B || this.w != null || I2(g2));
                this.v = z4 && !z2;
                this.z = false;
                this.K1 = z4 && !z2;
                Y1 = false;
                f2 = "STOPPED";
                d4();
                this.W0 = 0L;
                this.X0 = 0;
                this.F = 0;
                this.G = 0;
                this.S = null;
                this.T = null;
                this.U = false;
                this.c1 = null;
                this.b1.removeCallbacks(this.d1);
                f5("WARP");
                if (!z) {
                    tfVar.w4(null);
                }
                if (z4 && !z2) {
                    r0();
                }
                z80 z80Var = z80.a;
                z80.c(z2 ? "VPN-сеанс завершился неожиданно. Останавливаем текущий стек." : "Система остановлена.");
                K5(this, 0L, 1);
                I5(this, 0L, true, 1);
                try {
                    XrayBridge xrayBridge = XrayBridge.a;
                    XrayBridge.g();
                } catch (Throwable th) {
                    z80 z80Var2 = z80.a;
                    z80.c("Не удалось остановить ядро Xray при остановке сервиса: " + th.getMessage());
                }
                k80 k80Var = k80.a;
                z80 z80Var3 = z80.a;
                synchronized (k80Var) {
                    k80.b.set(false);
                    if (!pw0.s0("")) {
                        z80.c("Локальный DNS-proxy остановлен.");
                    }
                }
                i80.a.r(this, new pf(1, z80Var3, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 2));
                dl0.b();
                z0();
                ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
                boolean z9 = z4 && r5();
                boolean z10 = z5 && z9;
                if (!z5 || !z4 || z2 || z) {
                    z7 = false;
                }
                if (z10) {
                    z80.c("Выполняем агрессивный detach VPN для явного stop на Android 10/Honor/Huawei.");
                    Q1();
                    try {
                        Thread.sleep(180L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                try {
                    Thread.sleep(220L);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
                if (L1(connectivityManager) != null) {
                    if (z10) {
                        try {
                            Thread.sleep(180L);
                        } catch (InterruptedException unused3) {
                            Thread.currentThread().interrupt();
                        }
                        if (L1(connectivityManager) != null) {
                            z80 z80Var4 = z80.a;
                            z80.c("После первого detach VPN всё ещё висит в системе. Повторяем принудительный сброс.");
                            Q1();
                        }
                    } else if (z7) {
                        z80 z80Var5 = z80.a;
                        z80.c("После штатного stop Android всё ещё видит VPN Киберпортал. Выполняем единичный synthetic detach, чтобы снять зависший VPN-стек.");
                        Q1();
                        try {
                            Thread.sleep(180L);
                        } catch (InterruptedException unused4) {
                            Thread.currentThread().interrupt();
                        }
                        if (L1(connectivityManager) != null) {
                            z80 z80Var6 = z80.a;
                            z80.c("После fallback detach системный VPN всё ещё не снят. Оставляем delayed confirmation на добивку cleanup.");
                            W4(650L);
                        } else {
                            z80 z80Var7 = z80.a;
                            z80.c("Fallback detach успешно снял зависший VPN-стек.");
                            r0();
                        }
                    } else {
                        z80 z80Var8 = z80.a;
                        z80.c("После штатного stop Android всё ещё видит VPN Киберпортал. Synthetic detach пропускаем, чтобы не создавать временный VPN и не моргать Wi‑Fi.");
                        if (z4 && !z2 && !z) {
                            W4(650L);
                        }
                    }
                } else if (z9) {
                    z80 z80Var9 = z80.a;
                    z80.c("После агрессивного detach живой VPN-сети уже не видно.");
                    r0();
                } else {
                    z80 z80Var10 = z80.a;
                    z80.c("VPN-стек уже снят штатно. Принудительный detach не нужен.");
                    r0();
                }
                this.F = 0;
                this.G = 0;
                if (this.o0.get() != i) {
                    r0();
                    if (this.C == 0) {
                        z80 z80Var11 = z80.a;
                        z80.c("Хвост cleanup застал новый явный запуск (поколение " + this.o0.get() + "). STOPPED, снятие foreground и stopSelf пропускаем.");
                        this.q.set(false);
                        return;
                    }
                    z80 z80Var12 = z80.a;
                    z80.c("В этой остановке был force-stop tun2proxy: процесс :vpn обречён и умрёт в ближайшие секунды. Новый цикл в нём не начинаем — просим основной процесс повторить запуск в свежем :vpn.");
                    m4();
                    this.o0.incrementAndGet();
                    this.Y0 = -1;
                    this.Z0 = 0L;
                    this.p0 = 0;
                    o4();
                    this.q.set(false);
                    return;
                }
                A("STOPPED");
                if (!z3 && new tf(this).g2()) {
                    this.q.set(false);
                    try {
                        startForeground(this.f, J0("VPN выключен, работает только раздача"));
                    } catch (Throwable unused5) {
                    }
                    P5("gateway-keepalive");
                    z80 z80Var13 = z80.a;
                    z80.c("VPN остановлен, но раздача включена: службу оставляем, адрес и порт для клиентов сохраняются.");
                    this.q.set(false);
                    return;
                }
                P1();
                this.q.set(false);
                if (z8 && !this.v) {
                    z80 z80Var14 = z80.a;
                    z80.c("Opera shutdown завершён. Сервис оставляем живым, чтобы избежать native abort tun2proxy после stop.");
                    this.q.set(false);
                } else {
                    if (z3) {
                        z80 z80Var15 = z80.a;
                        z80.c("Выполняем полный stop сервиса для безопасного мягкого рестарта VPN.");
                    }
                    stopSelf();
                    this.q.set(false);
                }
            } catch (Throwable th2) {
                this.q.set(false);
                throw th2;
            }
        }
    }

    public final hk0 t2(tf tfVar, int i, int i2) throws JSONException, InterruptedException, IOException {
        PortalVpnService portalVpnService = this;
        ConnectivityManager connectivityManager = (ConnectivityManager) portalVpnService.getSystemService(ConnectivityManager.class);
        Thread thread = portalVpnService.w;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Network network = null;
        boolean z = false;
        long jElapsedRealtime2 = jElapsedRealtime;
        int i3 = 0;
        while (!portalVpnService.K1 && portalVpnService.z2(i2)) {
            if (portalVpnService.X) {
                return new hk0(gk0.g, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
            if (thread != null && !thread.isAlive()) {
                z80 z80Var = z80.a;
                z80.c("tun2proxy для VLESS завершился. Поднимаем туннель заново.");
                return new hk0(gk0.f, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
            Thread.sleep(1500L);
            Network networkL1 = portalVpnService.L1(connectivityManager);
            if (networkL1 != null) {
                network = networkL1;
            }
            boolean zR2 = R2(connectivityManager, network);
            boolean zP2 = p2(network, 1200, z);
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            boolean zQ2 = q2(i, 4000);
            if (zQ2) {
                int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime3);
                if (iElapsedRealtime < 0) {
                    iElapsedRealtime = 0;
                }
                tf.v3(iElapsedRealtime, tfVar, "VLESS");
            }
            if (zR2 || zP2 || zQ2) {
                jElapsedRealtime2 = SystemClock.elapsedRealtime();
                a3();
                portalVpnService = this;
                z = false;
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4 && SystemClock.elapsedRealtime() - jElapsedRealtime2 >= 6000) {
                    z80 z80Var2 = z80.a;
                    z80.c("VLESS потерял рабочий data-plane. Переключаемся на следующий профиль.");
                    return new hk0(gk0.e, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                portalVpnService = this;
                z = false;
            }
        }
        return new hk0(gk0.d, SystemClock.elapsedRealtime() - jElapsedRealtime);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t3() {
        /*
            r15 = this;
            boolean r0 = r15.K0()
            r1 = 0
            if (r0 != 0) goto L9
            goto L77
        L9:
            ek0 r0 = U3()
            ek0 r2 = r15.d0
            r15.d0 = r0
            long r3 = java.lang.System.currentTimeMillis()
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r5
            long r5 = r0.a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r10 = 1
            if (r9 <= 0) goto L2e
            long r3 = r3 - r5
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 > 0) goto L2e
            r5 = 181(0xb5, double:8.94E-322)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L2e
            r3 = r10
            goto L2f
        L2e:
            r3 = r1
        L2f:
            if (r2 == 0) goto L4d
            long r4 = r0.b
            long r11 = r2.b
            int r6 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r6 > 0) goto L41
            long r11 = r0.c
            long r13 = r2.c
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 <= 0) goto L4d
        L41:
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 <= 0) goto L4d
            long r4 = r0.c
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 <= 0) goto L4d
            r2 = r10
            goto L4e
        L4d:
            r2 = r1
        L4e:
            long r4 = r0.b
            r6 = 8192(0x2000, double:4.0474E-320)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L60
            long r4 = r0.c
            r6 = 4096(0x1000, double:2.0237E-320)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 < 0) goto L60
            r0 = r10
            goto L61
        L60:
            r0 = r1
        L61:
            if (r3 == 0) goto L6e
            if (r2 != 0) goto L67
            if (r0 == 0) goto L6e
        L67:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r15.c0 = r0
            return r10
        L6e:
            if (r3 == 0) goto L77
            boolean r15 = j2(r15)
            if (r15 == 0) goto L77
            return r10
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.t3():boolean");
    }

    public final ug0 t4(tf tfVar, String str, String str2) {
        tfVar.getClass();
        int i = 1;
        List list = tfVar.j4(str, str2, true).b;
        String str3 = tfVar.j4(str, str2, true).a;
        k80 k80Var = k80.a;
        z80 z80Var = z80.a;
        pf pfVar = new pf(1, z80Var, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 11);
        synchronized (k80Var) {
            k80.b.set(false);
            if (!pw0.s0("")) {
                pfVar.h("Локальный DNS-proxy остановлен.");
            }
        }
        if (str3.equals("adguard-noads-media-profile")) {
            if (!z11.x(this, list, str.concat("-media-adguard"), new pf(1, z80Var, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 12), new qh0(this, i))) {
                List list2 = tfVar.j4(str, str2, false).b;
                String str4 = tfVar.j4(str, str2, false).a;
                StringBuilder sbK = gg0.k("AdGuard DNS сейчас недоступен, откатываемся на обычный профиль: ", str4, " (");
                sbK.append(ig.x0(list2, ",", null, 62));
                sbK.append(')');
                z80.c(sbK.toString());
                return new ug0(list2, str4);
            }
        }
        return new ug0(list, str3);
    }

    public final boolean t5(tf tfVar, String str) {
        if (w3(tfVar)) {
            return true;
        }
        return (!u70.a.e(this).b || str.equals("eu") || str.equals("us")) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0169 A[PHI: r2
      0x0169: PHI (r2v17 java.lang.Integer) = (r2v3 java.lang.Integer), (r2v5 java.lang.Integer) binds: [B:69:0x0167, B:74:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List u(defpackage.tf r25, java.util.List r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.u(tf, java.util.List):java.util.List");
    }

    public final String u3(tf tfVar, Network network) throws IOException {
        String strT3;
        Object next;
        if (!tfVar.X1()) {
            return "";
        }
        Iterator it = zf.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                strT3 = null;
                break;
            }
            strT3 = T3(network, this, (String) it.next());
            if (strT3 != null) {
                break;
            }
        }
        if (strT3 == null) {
            return "";
        }
        s60 s60Var = new s60(strT3);
        while (true) {
            if (!s60Var.hasNext()) {
                next = null;
                break;
            }
            next = s60Var.next();
            if (xw0.j0((String) next, "colo=", false)) {
                break;
            }
        }
        String str = (String) next;
        String string = str != null ? pw0.L0(pw0.E0(str, "=", str)).toString() : null;
        return string == null ? "" : string;
    }

    public final void v0() {
        this.a0 = null;
        this.b0 = false;
        this.c0 = 0L;
        this.d0 = null;
    }

    public final boolean v5() throws InterruptedException {
        long j = 0;
        while (true) {
            if (j >= 30000) {
                if (!a40.a(f2, "CONNECTED") || this.K1) {
                    break;
                }
                return true;
            }
            if (!a40.a(f2, "CONNECTED") || this.K1) {
                break;
            }
            long jMin = Math.min(500L, 30000 - j);
            try {
                Thread.sleep(jMin);
                j += jMin;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }

    public final void w0(tf tfVar) {
        if (xw0.j0(pw0.L0(this.I).toString(), "Выпуск профилей", false)) {
            P3(tfVar, "", false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.ParcelFileDescriptor w1(java.lang.String r26, java.lang.String r27, defpackage.tf r28, defpackage.dk0 r29, java.util.List r30, java.util.Set r31, java.lang.Integer r32, java.util.List r33) throws org.json.JSONException, java.lang.IllegalAccessException, android.content.pm.PackageManager.NameNotFoundException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.w1(java.lang.String, java.lang.String, tf, dk0, java.util.List, java.util.Set, java.lang.Integer, java.util.List):android.os.ParcelFileDescriptor");
    }

    public final void w2() {
        Object rq0Var;
        Kiberportal.setSocketProtector(new tk0(this, 0));
        try {
            Kiberportal.setMasqueSocketProtector(new tk0(this, 1));
            rq0Var = r21.a;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            z80.c("MASQUE: свой протектор сокета недоступен в этой native-библиотеке (" + thA.getMessage() + "). Остаётся общий protect(), а он ломает CONNECT-IP.");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final wj0 w4(qj0 qj0Var, tf tfVar) {
        boolean z;
        int iIntValue;
        m81 m81VarN1 = N1(qj0Var, tfVar);
        if (m81VarN1 != null) {
            if (!m81VarN1.o && (!qj0Var.c.m || !tf.Z1(m81VarN1))) {
                m81VarN1 = null;
            }
            if (m81VarN1 != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = pw0.u0(m81VarN1.g).iterator();
                boolean z2 = false;
                String strJ = "";
                boolean z3 = false;
                Integer numZ = null;
                String strN3 = null;
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (true) {
                    s60 s60Var = (s60) it;
                    if (!s60Var.hasNext()) {
                        return new wj0(ig.M0(ig.O0(arrayList)), numZ, strN3, z3, str, ig.M0(ig.O0(arrayList2)), str2, str3, str4, str5);
                    }
                    String string = pw0.L0((String) s60Var.next()).toString();
                    if (pw0.s0(string)) {
                        z = z2;
                    } else {
                        if (xw0.j0(string, "[", z2) && xw0.c0(string, "]", z2)) {
                            String string2 = pw0.L0(pw0.y0(pw0.x0(string, "["), "]")).toString();
                            Locale locale = Locale.US;
                            strJ = gg0.j(locale, string2, locale);
                        } else if (pw0.m0(string, '=')) {
                            String strC = gg0.c(string, '=');
                            Locale locale2 = Locale.US;
                            String strJ2 = gg0.j(locale2, strC, locale2);
                            String string3 = pw0.L0(pw0.D0(string, '=', string)).toString();
                            boolean z4 = z2;
                            if (!strJ.equals("interface")) {
                                if (strJ.equals("peer")) {
                                    switch (strJ2.hashCode()) {
                                        case -1371213673:
                                            z = z4 ? 1 : 0;
                                            if (!strJ2.equals("presharedkey")) {
                                                break;
                                            } else if (!pw0.s0(string3)) {
                                                str3 = string3;
                                                break;
                                            } else {
                                                str3 = null;
                                                continue;
                                            }
                                        case 1446930262:
                                            z = z4 ? 1 : 0;
                                            if (!strJ2.equals("publickey")) {
                                                break;
                                            } else if (pw0.s0(string3)) {
                                                str2 = null;
                                                break;
                                            } else {
                                                str2 = string3;
                                                continue;
                                            }
                                        case 1961401698:
                                            z = z4 ? 1 : 0;
                                            if (!strJ2.equals("advancedsecurity")) {
                                                break;
                                            } else if (pw0.s0(string3)) {
                                                str5 = null;
                                                break;
                                            } else {
                                                str5 = string3;
                                                continue;
                                            }
                                        case 2043986865:
                                            if (strJ2.equals("persistentkeepalive")) {
                                                String string4 = pw0.L0(string3).toString();
                                                if (b2.a(string4)) {
                                                    char[] cArr = new char[1];
                                                    cArr[z4 ? 1 : 0] = '-';
                                                    List listB0 = pw0.B0(string4, cArr, 6);
                                                    z = z4 ? 1 : 0;
                                                    Integer numZ2 = ww0.Z((String) listB0.get(z ? 1 : 0));
                                                    if (numZ2 != null) {
                                                        int iIntValue2 = numZ2.intValue();
                                                        if (listB0.size() > 1) {
                                                            Integer numZ3 = ww0.Z((String) listB0.get(1));
                                                            if (numZ3 != null) {
                                                                iIntValue = numZ3.intValue();
                                                            }
                                                        } else {
                                                            iIntValue = iIntValue2;
                                                        }
                                                        if (iIntValue2 <= iIntValue && iIntValue <= 65535) {
                                                            str4 = string4;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    z = z4 ? 1 : 0;
                                                }
                                                str4 = null;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            } else {
                                switch (strJ2.hashCode()) {
                                    case -1876040196:
                                        if (strJ2.equals("privatekey")) {
                                            if (!pw0.s0(string3)) {
                                                str = string3;
                                                break;
                                            } else {
                                                str = null;
                                                break;
                                            }
                                        }
                                        break;
                                    case -1147692044:
                                        if (strJ2.equals("address")) {
                                            og.i0(z3(string3), arrayList2);
                                            break;
                                        }
                                        break;
                                    case -350385368:
                                        if (strJ2.equals("reserved")) {
                                            if (pw0.s0(string3)) {
                                                string3 = null;
                                            }
                                            strN3 = n3(string3);
                                            z3 = true;
                                            break;
                                        }
                                        break;
                                    case 99625:
                                        if (strJ2.equals("dns")) {
                                            char[] cArr2 = new char[1];
                                            cArr2[z4 ? 1 : 0] = ',';
                                            List listB02 = pw0.B0(string3, cArr2, 6);
                                            ArrayList arrayList3 = new ArrayList(kg.h0(listB02, 10));
                                            Iterator it2 = listB02.iterator();
                                            while (it2.hasNext()) {
                                                gg0.p((String) it2.next(), arrayList3);
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size = arrayList3.size();
                                            int i = z4 ? 1 : 0;
                                            while (i < size) {
                                                Object obj = arrayList3.get(i);
                                                i++;
                                                if (!pw0.s0((String) obj)) {
                                                    arrayList4.add(obj);
                                                }
                                            }
                                            og.i0(arrayList4, arrayList);
                                            break;
                                        }
                                        break;
                                    case 108462:
                                        if (strJ2.equals("mtu")) {
                                            numZ = ww0.Z(string3);
                                            break;
                                        }
                                        break;
                                }
                            }
                            z = z4 ? 1 : 0;
                        }
                        z = z2;
                    }
                    z2 = z;
                }
            }
        }
        au auVar = au.d;
        return new wj0(auVar, null, null, false, null, auVar, null, null, null, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final double x(defpackage.qj0 r36, java.lang.String r37, java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.x(qj0, java.lang.String, java.lang.String):double");
    }

    public final void x2() {
        if (this.j0 || !this.i0) {
            return;
        }
        try {
            Kiberportal.setTelegramWsSignatureSecret("");
            this.j0 = true;
            z80 z80Var = z80.a;
            z80.c(pw0.s0("") ? "Подпись WSS выключена: секрет в сборке не задан, идём по публичным доменам Cloudflare." : "Подпись WSS включена для собственных узлов nova-app.eu.");
        } catch (Throwable th) {
            this.i0 = false;
            z80 z80Var2 = z80.a;
            gg0.q(th, new StringBuilder("Optional JNI setTelegramWsSignatureSecret недоступен. Подпись WSS не включаем для текущей native-библиотеки: "));
        }
    }

    public final String x4(String str, ck0 ck0Var, String str2, int i) {
        Network networkD5;
        String str3;
        iv0 iv0Var;
        iv0 iv0Var2;
        Object rq0Var;
        Boolean bool;
        String str4;
        iv0 iv0Var3 = iv0.e;
        iv0 iv0Var4 = iv0.d;
        String string = pw0.L0(str).toString();
        Integer num = (Integer) this.l.get(d3(ck0Var, str2, i));
        int iIntValue = num != null ? num.intValue() : 0;
        tf tfVar = new tf(this);
        if (!tfVar.i1().equals("custom") && !pw0.s0(string)) {
            String string2 = pw0.L0(string).toString();
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = string2.toLowerCase(locale);
            lowerCase.getClass();
            if (!xw0.c0(lowerCase, "cloudflareclient.com", false) && iIntValue == 0) {
                this.m.put(d3(ck0Var, str2, i), string);
                return string;
            }
        }
        int iHashCode = (str2 + ':' + i + ':' + ck0Var.a).hashCode();
        Boolean boolB0 = tfVar.B0(300000L);
        if (a40.a(boolB0, Boolean.TRUE)) {
            iv0Var3 = iv0Var4;
        } else if (!a40.a(boolB0, Boolean.FALSE)) {
            if (boolB0 != null) {
                s7.s();
                return null;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
            if (connectivityManager == null || (networkD5 = d5(connectivityManager)) == null) {
                iv0Var = iv0Var3;
                iv0Var2 = iv0Var4;
                str3 = null;
                bool = null;
            } else {
                String strU = U(connectivityManager, networkD5);
                if (strU == null) {
                    strU = networkD5.toString();
                    strU.getClass();
                }
                str3 = null;
                ug0 ug0Var = this.n;
                if (ug0Var == null || !a40.a(ug0Var.d, strU)) {
                    iv0Var = iv0Var3;
                    iv0Var2 = iv0Var4;
                } else {
                    iv0Var = iv0Var3;
                    iv0Var2 = iv0Var4;
                    if (SystemClock.elapsedRealtime() - this.o < 300000) {
                        bool = (Boolean) ug0Var.e;
                    }
                }
                try {
                    rq0Var = qq0.b(connectivityManager, networkD5, false);
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (rq0Var instanceof rq0) {
                    rq0Var = null;
                }
                bool = (Boolean) rq0Var;
                this.n = new ug0(strU, bool);
                this.o = SystemClock.elapsedRealtime();
                z80 z80Var = z80.a;
                StringBuilder sb = new StringBuilder("Режим сети для SNI: ");
                if (a40.a(bool, Boolean.TRUE)) {
                    str4 = "белый список (1.1.1.1/8.8.8.8 недоступны)";
                } else if (a40.a(bool, Boolean.FALSE)) {
                    str4 = "обычный";
                } else {
                    if (bool != null) {
                        s7.s();
                        return null;
                    }
                    str4 = "неизвестно";
                }
                sb.append(str4);
                sb.append(", сеть ");
                sb.append(strU);
                sb.append('.');
                z80.c(sb.toString());
            }
            if (a40.a(bool, Boolean.TRUE)) {
                iv0Var3 = iv0Var2;
            } else if (a40.a(bool, Boolean.FALSE)) {
                iv0Var3 = iv0Var;
            } else {
                if (bool != null) {
                    s7.s();
                    return str3;
                }
                iv0Var3 = iv0.f;
            }
        }
        iv0 iv0Var5 = iv0Var3;
        fv0 fv0VarB = nf0.B(new gv0(tfVar.i1(), iv0Var5, tfVar.g1(), tfVar.j1(), iHashCode, iIntValue, tf.T0(tfVar, "masque"), 64));
        if (fv0VarB != null) {
            String string3 = pw0.L0(fv0VarB.a).toString();
            Locale locale2 = Locale.US;
            locale2.getClass();
            String lowerCase2 = string3.toLowerCase(locale2);
            lowerCase2.getClass();
            if (!xw0.c0(lowerCase2, "cloudflareclient.com", false)) {
                this.m.put(d3(ck0Var, str2, i), fv0VarB.a);
                z80 z80Var2 = z80.a;
                StringBuilder sb2 = new StringBuilder("SNI маскировка: ");
                sb2.append(fv0VarB.a);
                sb2.append(" (набор ");
                sb2.append(fv0VarB.b);
                sb2.append(", режим ");
                sb2.append(tfVar.i1());
                sb2.append(", сеть ");
                String strName = iv0Var5.name();
                locale2.getClass();
                String lowerCase3 = strName.toLowerCase(locale2);
                lowerCase3.getClass();
                sb2.append(lowerCase3);
                sb2.append(", попытка ");
                sb2.append(iIntValue + 1);
                sb2.append(')');
                z80.c(sb2.toString());
                return fv0VarB.a;
            }
        }
        List list = d2;
        int size = list.size();
        String str5 = (String) list.get(((((iHashCode % size) + size) % size) + iIntValue) % size);
        this.m.put(d3(ck0Var, str2, i), str5);
        return str5;
    }

    public final ParcelFileDescriptor y1(tf tfVar, qj0 qj0Var, String str, String str2) {
        List listM0;
        Object rq0Var;
        Object rq0Var2;
        if (this.E1.get()) {
            z80 z80Var = z80.a;
            z80.c("Не создаём TUN для " + qj0Var.c.a + '@' + qj0Var.a + ':' + qj0Var.b + ": остановка WARP-проверки уже запрошена.");
            return null;
        }
        dk0 dk0VarB4 = B4(tfVar, qj0Var, str, str2);
        String str3 = dk0VarB4.b;
        wj0 wj0VarW4 = w4(qj0Var, tfVar);
        if (str3.equals("imported-raw") || (tfVar.e2() && qj0Var.e != null)) {
            List list = wj0VarW4.a;
            ArrayList arrayList = new ArrayList(kg.h0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gg0.p((String) it.next(), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                int i2 = i + 1;
                try {
                    rq0Var = InetAddress.getByName((String) obj);
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (!(rq0Var instanceof rq0)) {
                    arrayList2.add(obj);
                }
                i = i2;
            }
            listM0 = ig.M0(ig.O0(arrayList2));
        } else {
            listM0 = au.d;
        }
        List list2 = listM0;
        dk0 dk0Var = str3.equals("imported-raw") ? dk0VarB4 : null;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            try {
                rq0Var2 = InetAddress.getByName(pw0.L0((String) obj2).toString());
            } catch (Throwable th2) {
                rq0Var2 = new rq0(th2);
            }
            if (rq0Var2 instanceof rq0) {
                rq0Var2 = null;
            }
            InetAddress inetAddress = (InetAddress) rq0Var2;
            if (inetAddress != null && !inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
                arrayList3.add(obj2);
            }
        }
        return x1(this, str, str2, tfVar, dk0Var, list2, ig.P0(arrayList3), 192);
    }

    public final int z() throws JSONException, InterruptedException, IOException {
        int iIncrementAndGet = this.o0.incrementAndGet();
        e2 = 0L;
        this.I = "";
        try {
            new tf(this).S4("");
        } catch (Throwable unused) {
        }
        this.Y0 = -1;
        this.Z0 = 0L;
        this.e1 = false;
        this.f1 = null;
        this.p0 = 0;
        o4();
        this.F0 = 0L;
        this.G0 = null;
        this.H0 = 0L;
        this.I0 = 0;
        this.R = false;
        v0();
        this.c1 = null;
        this.b1.removeCallbacks(this.d1);
        this.N = null;
        K5(this, 1200L, 2);
        I5(this, 1200L, true, 4);
        z0();
        this.Y0 = iIncrementAndGet;
        this.Z0 = SystemClock.elapsedRealtime();
        return iIncrementAndGet;
    }

    public final void z0() {
        ParcelFileDescriptor parcelFileDescriptor = this.d;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception unused) {
                this.d = null;
                return;
            } catch (Throwable th) {
                this.d = null;
                throw th;
            }
        }
        if (parcelFileDescriptor != null) {
            z80 z80Var = z80.a;
            z80.c("Текущий VPN-интерфейс закрыт.");
        }
        this.d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z1(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 1217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalVpnService.z1(java.lang.String):void");
    }

    public final boolean z2(int i) {
        return (this.o0.get() != i || this.q.get() || this.v) ? false : true;
    }
}
