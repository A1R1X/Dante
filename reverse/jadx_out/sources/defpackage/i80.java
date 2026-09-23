package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i80 {
    public static final i80 a = new i80();
    public static volatile List b;
    public static volatile String c;
    public static volatile List d;
    public static volatile Set e;
    public static final AtomicBoolean f;
    public static final ConcurrentHashMap g;

    static {
        au auVar = au.d;
        b = auVar;
        c = "127.0.0.1";
        d = auVar;
        e = du.d;
        f = new AtomicBoolean(false);
        g = new ConcurrentHashMap();
    }

    public static void a(Socket socket, final PushbackInputStream pushbackInputStream, BufferedOutputStream bufferedOutputStream, final Socket socket2, te teVar, String str, int i) throws JSONException {
        BufferedOutputStream bufferedOutputStream2;
        AtomicLong atomicLong;
        String string;
        final te teVar2 = (i & 16) != 0 ? null : teVar;
        final String str2 = (i & 32) != 0 ? "proxy-bridge" : str;
        boolean z = (i & 64) == 0;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(socket2.getInputStream());
        final BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(socket2.getOutputStream());
        final AtomicLong atomicLong2 = new AtomicLong(0L);
        AtomicLong atomicLong3 = new AtomicLong(0L);
        final AtomicReference atomicReference = new AtomicReference(null);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        boolean z2 = z;
        nz0 nz0VarP = z11.P("PortalLocalProxyUpstream", new ry() { // from class: e80
            @Override // defpackage.ry
            public final Object b() {
                PushbackInputStream pushbackInputStream2 = pushbackInputStream;
                BufferedOutputStream bufferedOutputStream4 = bufferedOutputStream3;
                AtomicLong atomicLong4 = atomicLong2;
                AtomicReference atomicReference2 = atomicReference;
                AtomicBoolean atomicBoolean3 = atomicBoolean;
                cz czVar = teVar2;
                String str3 = str2;
                Socket socket3 = socket2;
                try {
                    i80 i80Var = i80.a;
                    i80.b(pushbackInputStream2, bufferedOutputStream4, atomicLong4, new f80(atomicBoolean3, czVar, str3, 1));
                } finally {
                    try {
                        bufferedOutputStream4.flush();
                        socket3.shutdownOutput();
                        return r21.a;
                    } finally {
                    }
                }
                try {
                    bufferedOutputStream4.flush();
                } catch (Throwable unused) {
                }
                try {
                    socket3.shutdownOutput();
                } catch (Throwable unused2) {
                }
                return r21.a;
            }
        });
        try {
            f80 f80Var = new f80(atomicBoolean2, teVar2, str2, 0);
            bufferedOutputStream2 = bufferedOutputStream;
            atomicLong = atomicLong3;
            try {
                b(bufferedInputStream, bufferedOutputStream2, atomicLong, f80Var);
                try {
                    bufferedOutputStream2.flush();
                } catch (Throwable unused) {
                }
                try {
                    socket.shutdownOutput();
                } catch (Throwable unused2) {
                }
                if (!z2) {
                    try {
                        bufferedOutputStream3.flush();
                    } catch (Throwable unused3) {
                    }
                }
                try {
                    nz0VarP.join(1200L);
                } catch (Throwable unused4) {
                }
            } catch (Throwable th) {
                th = th;
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(th.getClass().getSimpleName());
                    sb.append(": ");
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    sb.append(message);
                    String string2 = sb.toString();
                    try {
                        bufferedOutputStream2.flush();
                    } catch (Throwable unused5) {
                    }
                    try {
                        socket.shutdownOutput();
                    } catch (Throwable unused6) {
                    }
                    if (!z2) {
                        try {
                            bufferedOutputStream3.flush();
                        } catch (Throwable unused7) {
                        }
                    }
                    try {
                        nz0VarP.join(1200L);
                    } catch (Throwable unused8) {
                    }
                    if (teVar2 != null) {
                        StringBuilder sbO = c40.o(str2, " завершён: client->upstream=");
                        sbO.append(atomicLong2.get());
                        sbO.append(" B, upstream->client=");
                        sbO.append(atomicLong.get());
                        sbO.append(" B");
                        StringBuilder sb2 = new StringBuilder();
                        String str3 = (String) atomicReference.get();
                        if (str3 != null) {
                            if (pw0.s0(str3)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                sb2.append(", upstreamErr=".concat(str3));
                            }
                        }
                        if (pw0.s0(string2)) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            sb2.append(", downstreamErr=".concat(string2));
                        }
                        sbO.append(sb2.toString());
                        string = sbO.toString();
                        teVar2.h(string);
                    }
                    return;
                } finally {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream2 = bufferedOutputStream;
            atomicLong = atomicLong3;
        }
        if (teVar2 != null) {
            StringBuilder sbO2 = c40.o(str2, " завершён: client->upstream=");
            sbO2.append(atomicLong2.get());
            sbO2.append(" B, upstream->client=");
            sbO2.append(atomicLong.get());
            sbO2.append(" B");
            StringBuilder sb3 = new StringBuilder();
            String str4 = (String) atomicReference.get();
            if (str4 != null) {
                if (pw0.s0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    sb3.append(", upstreamErr=".concat(str4));
                }
            }
            sbO2.append(sb3.toString());
            string = sbO2.toString();
            teVar2.h(string);
        }
    }

    public static void b(FilterInputStream filterInputStream, BufferedOutputStream bufferedOutputStream, AtomicLong atomicLong, cz czVar) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = filterInputStream.read(bArr);
            if (i < 0) {
                return;
            }
            if (i != 0) {
                czVar.h(Integer.valueOf(i));
                bufferedOutputStream.write(bArr, 0, i);
                bufferedOutputStream.flush();
                atomicLong.addAndGet(i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0165, code lost:
    
        if (r0.equals(r10.e) != false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0374  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r29, java.net.Socket r30, java.io.PushbackInputStream r31, java.io.BufferedOutputStream r32, defpackage.n80 r33, java.lang.String r34, boolean r35, defpackage.te r36) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i80.c(android.content.Context, java.net.Socket, java.io.PushbackInputStream, java.io.BufferedOutputStream, n80, java.lang.String, boolean, te):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(android.content.Context r18, java.net.Socket r19, java.io.PushbackInputStream r20, java.io.BufferedOutputStream r21, defpackage.n80 r22, java.lang.String r23, boolean r24, defpackage.te r25) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i80.d(android.content.Context, java.net.Socket, java.io.PushbackInputStream, java.io.BufferedOutputStream, n80, java.lang.String, boolean, te):void");
    }

    public static boolean e(Throwable th) {
        if (th instanceof EOFException) {
            return true;
        }
        if (th instanceof SocketException) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            Locale locale = Locale.US;
            String strJ = gg0.j(locale, message, locale);
            if (pw0.l0(strJ, "broken pipe", false) || pw0.l0(strJ, "connection reset", false) || pw0.l0(strJ, "socket closed", false) || pw0.l0(strJ, "software caused connection abort", false) || pw0.l0(strJ, "connection aborted", false)) {
                return true;
            }
        }
        Throwable cause = th.getCause();
        return (cause == null || cause == th || !e(cause)) ? false : true;
    }

    public static boolean f(String str) {
        boolean z;
        Object objPutIfAbsent;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = g;
        Object arrayDeque = concurrentHashMap.get(str);
        if (arrayDeque == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayDeque = new ArrayDeque()))) != null) {
            arrayDeque = objPutIfAbsent;
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) arrayDeque;
        synchronized (arrayDeque2) {
            l(arrayDeque2, jCurrentTimeMillis);
            z = arrayDeque2.size() >= 5;
        }
        return z;
    }

    public static void g(Context context, n80 n80Var, String str, String str2, te teVar) throws JSONException {
        String str3 = n80Var != null ? n80Var.b : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = n80Var != null ? n80Var.c : null;
        if (str4 == null) {
            str4 = "";
        }
        tf tfVar = new tf(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(tfVar.E0(24));
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        String strN = c40.n(locale, string, locale);
        String string2 = pw0.L0(str3).toString();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = pw0.L0(str4).toString();
        if (string3 == null) {
            string3 = "";
        }
        arrayList.add(0, new p80(jCurrentTimeMillis, strN, string2, string3, pw0.L0(str2).toString()));
        JSONArray jSONArray = new JSONArray();
        for (p80 p80Var : ig.H0(arrayList, 24)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("observed_at", p80Var.a);
            jSONObject.put("protocol", p80Var.b);
            jSONObject.put("package_name", p80Var.c);
            jSONObject.put("app_label", p80Var.d);
            jSONObject.put("reason", p80Var.e);
            jSONArray.put(jSONObject);
        }
        SharedPreferences sharedPreferences = tfVar.b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i = sharedPreferences.getInt("local_proxy_unauthorized_count", 0);
        editorEdit.putInt("local_proxy_unauthorized_count", (i >= 0 ? i : 0) + 1).putString("local_proxy_unauthorized_attempts_json", jSONArray.toString()).commit();
        if (!pw0.s0(str4) && !pw0.s0(str3)) {
            str3 = str4 + " (" + str3 + ')';
        } else if (pw0.s0(str3)) {
            str3 = "неизвестное приложение";
        }
        teVar.h("Локальный прокси: неавторизованный доступ через " + str + " от " + str3 + ": " + str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [rq0] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.net.Socket] */
    public static Socket h(int i, Context context, String str) {
        rq0 rq0Var;
        Network network;
        Socket rq0Var2;
        try {
            ?? socket = new Socket();
            socket.setSoTimeout(20000);
            socket.setKeepAlive(true);
            socket.setTcpNoDelay(true);
            socket.connect(new InetSocketAddress(str, i), 8000);
            rq0Var = socket;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        boolean z = rq0Var instanceof rq0;
        Object obj = rq0Var;
        if (z) {
            obj = null;
        }
        Socket socket2 = (Socket) obj;
        if (socket2 != null) {
            return socket2;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null) {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            allNetworks.getClass();
            int length = allNetworks.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    network = null;
                    break;
                }
                network = allNetworks[i2];
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(4) && networkCapabilities.hasCapability(12)) {
                    break;
                }
                i2++;
            }
            if (network != null) {
                try {
                    Socket socketCreateSocket = network.getSocketFactory().createSocket();
                    socketCreateSocket.setSoTimeout(20000);
                    socketCreateSocket.setKeepAlive(true);
                    socketCreateSocket.setTcpNoDelay(true);
                    socketCreateSocket.connect(new InetSocketAddress(str, i), 8000);
                    rq0Var2 = socketCreateSocket;
                } catch (Throwable th2) {
                    rq0Var2 = new rq0(th2);
                }
                socket = rq0Var2 instanceof rq0 ? null : rq0Var2;
            }
        }
        return socket;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Socket i(int i, Context context, String str) {
        rq0 rq0Var;
        Socket socket;
        String strM;
        String strM2;
        String string = pw0.L0(new tf(context).c1()).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        if (!xw0.j0(upperCase, "OPERA", false)) {
            return h(i, context, str);
        }
        Object obj = dg0.a;
        InetSocketAddress inetSocketAddressS = dg0.s(context);
        try {
            socket = new Socket();
            socket.setSoTimeout(20000);
            socket.connect(inetSocketAddressS, 5000);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
            String str2 = "CONNECT " + str + ":" + i + " HTTP/1.1\r\nHost: " + str + ":" + i + "\r\nProxy-Connection: Keep-Alive\r\n\r\n";
            Charset charset = StandardCharsets.US_ASCII;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            bufferedOutputStream.write(bytes);
            bufferedOutputStream.flush();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream());
            strM = m(bufferedInputStream);
            if (strM == null) {
                strM = "";
            }
            do {
                strM2 = m(bufferedInputStream);
                if (strM2 == null) {
                    break;
                }
            } while (!pw0.s0(strM2));
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (!pw0.l0(strM, "200", false)) {
            socket.close();
            throw new IllegalStateException("Opera CONNECT failed: " + strM);
        }
        k(socket);
        rq0Var = socket;
        boolean z = rq0Var instanceof rq0;
        Object obj2 = rq0Var;
        if (z) {
            obj2 = null;
        }
        return (Socket) obj2;
    }

    public static ug0 j(String str, int i) {
        String string = pw0.L0(str).toString();
        if (!pw0.s0(string)) {
            if (xw0.j0(string, "[", false)) {
                String string2 = pw0.L0(pw0.H0(pw0.D0(string, '[', string), ']')).toString();
                Integer numA0 = ww0.a0(pw0.E0(string, "]:", ""), 10);
                if (numA0 != null) {
                    i = numA0.intValue();
                }
                if (pw0.s0(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                    return new ug0(string2, Integer.valueOf(i));
                }
            } else {
                int i2 = 0;
                for (int i3 = 0; i3 < string.length(); i3++) {
                    if (string.charAt(i3) == ':') {
                        i2++;
                    }
                }
                if (i2 == 1) {
                    String strC = gg0.c(string, ':');
                    Integer numA02 = ww0.a0(pw0.D0(string, ':', ""), 10);
                    if (numA02 != null) {
                        i = numA02.intValue();
                    }
                    if (pw0.s0(strC)) {
                        strC = null;
                    }
                    if (strC != null) {
                        return new ug0(strC, Integer.valueOf(i));
                    }
                } else {
                    String strY0 = pw0.y0(pw0.x0(string, "["), "]");
                    if (pw0.s0(strY0)) {
                        strY0 = null;
                    }
                    if (strY0 != null) {
                        return new ug0(strY0, Integer.valueOf(i));
                    }
                }
            }
        }
        return null;
    }

    public static void k(Socket socket) {
        try {
            socket.setSoTimeout(0);
            socket.setKeepAlive(true);
            socket.setTcpNoDelay(true);
        } catch (Throwable unused) {
        }
    }

    public static void l(ArrayDeque arrayDeque, long j) {
        Long l;
        while (!arrayDeque.isEmpty() && (l = (Long) arrayDeque.peekFirst()) != null && j - l.longValue() > 60000) {
            arrayDeque.removeFirst();
        }
    }

    public static String m(FilterInputStream filterInputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        do {
            int i = filterInputStream.read();
            if (i < 0) {
                if (sb.length() == 0) {
                    return null;
                }
                return sb.toString();
            }
            if (i == 10) {
                return pw0.N0(sb.toString(), '\r');
            }
            sb.append((char) i);
        } while (sb.length() <= 16384);
        throw new EOFException("line too long");
    }

    public static void n(PushbackInputStream pushbackInputStream, byte[] bArr) throws IOException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = pushbackInputStream.read(bArr, i, bArr.length - i);
            if (i2 <= 0) {
                throw new EOFException("unexpected EOF");
            }
            i += i2;
        }
    }

    public static void o(String str) {
        Object objPutIfAbsent;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = g;
        Object arrayDeque = concurrentHashMap.get(str);
        if (arrayDeque == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayDeque = new ArrayDeque()))) != null) {
            arrayDeque = objPutIfAbsent;
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) arrayDeque;
        synchronized (arrayDeque2) {
            l(arrayDeque2, jCurrentTimeMillis);
            arrayDeque2.addLast(Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static String p(List list) {
        Object next;
        String str;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((tz) next).c.e) {
                break;
            }
        }
        tz tzVar = (tz) next;
        if (tzVar != null && (str = tzVar.a) != null) {
            return str;
        }
        tz tzVar2 = (tz) ig.t0(list);
        return tzVar2 != null ? tzVar2.a : "127.0.0.1";
    }

    public static ArrayList q(String str, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) ((ug0) obj).d;
            if (!xw0.d0(str2, "Proxy-Authorization") && !xw0.d0(str2, "Proxy-Connection") && !xw0.d0(str2, "Connection")) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        if (arrayList3.isEmpty()) {
            arrayList3.add(new ug0("Host", str));
        } else {
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                if (xw0.d0((String) ((ug0) obj2).d, "Host")) {
                    break;
                }
            }
            arrayList3.add(new ug0("Host", str));
        }
        arrayList3.add(new ug0("Connection", "close"));
        return arrayList3;
    }

    public static void s(BufferedOutputStream bufferedOutputStream, int i, String str) throws IOException {
        String str2 = "HTTP/1.1 " + i + ' ' + str + "\r\nConnection: close\r\nContent-Length: 0\r\n\r\n";
        Charset charset = StandardCharsets.US_ASCII;
        charset.getClass();
        byte[] bytes = str2.getBytes(charset);
        bytes.getClass();
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
    }

    public static void t(BufferedOutputStream bufferedOutputStream, int i) throws IOException {
        bufferedOutputStream.write(new byte[]{5, (byte) i, 0, 1, 0, 0, 0, 0, 0, 0});
        bufferedOutputStream.flush();
    }

    public final synchronized void r(Context context, cz czVar) {
        context.getClass();
        f.set(false);
        List<g80> list = b;
        b = au.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((g80) it.next()).b.close();
            } catch (Throwable unused) {
            }
        }
        for (g80 g80Var : list) {
            if (g80Var.c.isAlive() && g80Var.c != Thread.currentThread()) {
                try {
                    g80Var.c.join(500L);
                } catch (Throwable unused2) {
                }
            }
        }
        ConcurrentHashMap concurrentHashMap = g;
        if (!concurrentHashMap.isEmpty()) {
            concurrentHashMap.clear();
        }
        if (!list.isEmpty()) {
            czVar.h("Локальный прокси остановлен.");
        }
        yz.a.e(czVar);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        tf tfVar = new tf(applicationContext);
        List list2 = d;
        c = p(list2);
        tf.s4(tfVar, false, tfVar.c1(), c, list2, 16);
    }
}
