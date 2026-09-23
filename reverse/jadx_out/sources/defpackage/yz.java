package defpackage;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yz {
    public static final yz a = new yz();
    public static volatile List b = au.d;
    public static volatile Map c = bu.d;
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static String a(String str) {
        return xw0.h0(xw0.h0(xw0.h0(xw0.h0(str, "&", "&amp;"), "<", "&lt;"), ">", "&gt;"), "\"", "&quot;");
    }

    public static void b(Context context, Socket socket) throws IOException {
        String strC;
        String strN;
        String strX;
        vz vzVar;
        socket.setSoTimeout(10000);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream());
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        String strC2 = c(bufferedInputStream);
        String string = strC2 != null ? pw0.L0(strC2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            return;
        }
        do {
            strC = c(bufferedInputStream);
            if (strC == null) {
                break;
            }
        } while (!pw0.s0(strC));
        boolean z = true;
        List listB0 = pw0.B0(string, new char[]{' '}, 6);
        String str = (String) ig.u0(listB0, 0);
        if (str != null) {
            Locale locale = Locale.US;
            strN = c40.n(locale, str, locale);
        } else {
            strN = null;
        }
        if (strN == null) {
            strN = "";
        }
        if (!strN.equals("GET") && !strN.equals("HEAD")) {
            d(bufferedOutputStream, 405, "text/plain; charset=utf-8", "Method Not Allowed", false);
            return;
        }
        String str2 = (String) ig.u0(listB0, 1);
        String strH0 = str2 != null ? pw0.H0(str2, '?') : null;
        if (strH0 == null) {
            strH0 = "";
        }
        if (pw0.s0(strH0)) {
            strH0 = "/";
        }
        InetAddress localAddress = socket.getLocalAddress();
        String hostAddress = localAddress != null ? localAddress.getHostAddress() : null;
        String str3 = hostAddress != null ? hostAddress : "";
        tz tzVar = (tz) c.get(str3);
        boolean zEquals = strN.equals("HEAD");
        int iHashCode = strH0.hashCode();
        if (iHashCode == -1712409345 ? strH0.equals("/nova.pac") : iHashCode == -1123335741 ? strH0.equals("/proxy.pac") : iHashCode == 1377032340 && strH0.equals("/wpad.dat")) {
            new tf(context);
            d(bufferedOutputStream, 200, "application/x-ns-proxy-autoconfig", qw0.X("\n            function FindProxyForURL(url, host) {\n              if (isPlainHostName(host) || shExpMatch(host, \"*.local\")) return \"DIRECT\";\n              var literal = host.length > 0;\n              for (var i = 0; i < host.length; i++) {\n                var c = host.charAt(i);\n                if ((c < \"0\" || c > \"9\") && c != \".\") { literal = false; break; }\n              }\n              if (literal &&\n                  (isInNet(host, \"10.0.0.0\", \"255.0.0.0\") ||\n                   isInNet(host, \"172.16.0.0\", \"255.240.0.0\") ||\n                   isInNet(host, \"192.168.0.0\", \"255.255.0.0\") ||\n                   isInNet(host, \"169.254.0.0\", \"255.255.0.0\") ||\n                   isInNet(host, \"127.0.0.0\", \"255.0.0.0\"))) {\n                return \"DIRECT\";\n              }\n              return \"PROXY " + str3 + ":1370\";\n            }\n        "), zEquals);
            return;
        }
        tf tfVar = new tf(context);
        boolean z2 = tzVar != null && tzVar.c.e;
        boolean zD2 = tfVar.d2();
        if (z2 && zD2) {
            z = false;
        }
        ug0 ug0VarS = tfVar.S();
        String strS = gg0.s("http://", str3, ":1371/nova.pac");
        if (!z) {
            strX = "<p class=\"ok\">Логин и пароль не нужны: для устройств, подключённых к раздаче\nэтого телефона, авторизация отключена в настройках Киберпортал.</p>";
        } else if (z2) {
            strX = qw0.X("\n                <div class=\"row\"><span>Логин</span><b>" + a((String) ug0VarS.d) + "</b></div>\n                <div class=\"row\"><span>Пароль</span><b>" + a((String) ug0VarS.e) + "</b></div>\n            ");
        } else {
            strX = "<p class=\"warn\">Логин и пароль здесь не показаны: вы подключены через общую\nсеть Wi-Fi, а не через раздачу телефона. Возьмите их на экране\n«Раздача через Киберпортал» в самом приложении.</p>";
        }
        d(bufferedOutputStream, 200, "text/html; charset=utf-8", qw0.X("\n            <!DOCTYPE html>\n            <html lang=\"ru\">\n            <head>\n            <meta charset=\"utf-8\">\n            <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n            <title>Раздача через Киберпортал</title>\n            <style>\n              body { margin:0; padding:24px; background:#121212; color:#fff;\n                     font-family:-apple-system,Roboto,Segoe UI,sans-serif; line-height:1.5; }\n              .wrap { max-width:640px; margin:0 auto; }\n              h1 { color:#6C7CFF; font-size:24px; margin:0 0 4px; }\n              h2 { font-size:16px; margin:28px 0 8px; color:#6C7CFF; }\n              .sub { color:#AAA; font-size:13px; margin:0 0 20px; }\n              .card { background:rgba(255,255,255,.08);\n                      border-radius:12px; padding:14px 16px; margin-bottom:16px; }\n              .row { display:flex; justify-content:space-between; gap:16px;\n                     padding:6px 0; border-bottom:1px solid rgba(255,255,255,.08); }\n              .row:last-child { border-bottom:0; }\n              .row span { color:#AAA; }\n              .row b { font-family:ui-monospace,Menlo,Consolas,monospace; font-size:16px;\n                       word-break:break-all; text-align:right; }\n              ol { padding-left:20px; } li { margin:6px 0; }\n              .warn { color:#FFB347; font-size:14px; margin:0; }\n              .ok { color:#6C7CFF; font-size:14px; margin:0; }\n              .note { color:#888; font-size:12px; margin-top:24px; }\n              code { background:rgba(255,255,255,.1); padding:1px 5px; border-radius:4px; }\n              .state { border-radius:10px; padding:12px 14px; margin:0 0 18px; font-size:14px; }\n              .state.ok { background:rgba(80,200,120,.15); color:#7fe3a3; }\n              .state.warn { background:rgba(255,179,71,.15); color:#ffc073; }\n              .lead { font-size:15px; margin:0 0 16px; }\n              .excl li { margin:8px 0; }\n              .excl b { color:#ffc073; }\n            </style>\n            </head>\n            <body><div class=\"wrap\">\n              <h1>Раздача через Киберпортал</h1>\n              <p class=\"sub\">Вы подключены к этому телефону через: " + ((tzVar == null || (vzVar = tzVar.c) == null) ? "Сеть" : vzVar.d) + "</p>\n\n              " + (tfVar.d1().equals("CONNECTED") ? "<div class=\"state ok\">VPN подключён — всё, что пойдёт через этот прокси,\nвыйдет в интернет через него.</div>" : tfVar.c2() ? "<div class=\"state warn\">VPN сейчас не подключён. В настройках Киберпортал разрешён\nвыход напрямую, поэтому интернет работает, но <b>без защиты</b>.</div>" : "<div class=\"state warn\">VPN сейчас не подключён, поэтому трафик не\nвыпускается: иначе вы вышли бы в интернет со своим обычным адресом и не\nзаметили этого. Настроить прокси можно прямо сейчас — как только VPN\nподнимется, всё заработает само.</div>") + "\n\n              <p class=\"lead\">Чтобы этот компьютер или телефон выходил в интернет через\n                 VPN, пропишите у себя в настройках сети прокси-сервер\n                 <b>" + str3 + "</b>, порт <b>1370</b>. Ниже — как это сделать\n                 на разных системах.</p>\n\n              <div class=\"card\">\n                <div class=\"row\"><span>Адрес прокси</span><b>" + str3 + "</b></div>\n                <div class=\"row\"><span>Порт</span><b>1370</b></div>\n                <div class=\"row\"><span>Тип</span><b>HTTP и SOCKS5</b></div>\n                " + strX + "\n              </div>\n\n              <h2>Windows</h2>\n              <ol>\n                <li>Параметры → Сеть и Интернет → Прокси-сервер.</li>\n                <li>«Настройка прокси вручную» → Использовать прокси-сервер → Вкл.</li>\n                <li>Адрес <code>" + str3 + "</code>, порт <code>1370</code> → Сохранить.</li>\n              </ol>\n\n              <h2>macOS и iOS</h2>\n              <ol>\n                <li>Настройки Wi-Fi → текущая сеть → Прокси (HTTP).</li>\n                <li>Сервер <code>" + str3 + "</code>, порт <code>1370</code>.</li>\n                <li>Там же включите прокси для HTTPS.</li>\n              </ol>\n\n              <h2>Android и Android TV</h2>\n              <ol>\n                <li>Настройки Wi-Fi → долгое нажатие на сеть → Изменить сеть.</li>\n                <li>Дополнительно → Прокси → Вручную.</li>\n                <li>Имя узла <code>" + str3 + "</code>, порт <code>1370</code>.</li>\n              </ol>\n\n              <h2>Автоматическая настройка</h2>\n              <p>Там, где есть пункт «Автоматическая настройка прокси» или PAC, укажите\n                 адрес скрипта:</p>\n              <div class=\"card\"><div class=\"row\"><span>PAC</span><b>" + strS + "</b></div></div>\n\n              <h2>Что пойдёт мимо VPN</h2>\n              <p>Честно и без мелкого шрифта: прокси переносит только TCP-соединения.\n                 Остальное ваша система отправит в обход, со своим обычным адресом.</p>\n              <ul class=\"excl\">\n                <li><b>Онлайн-игры, звонки и видеосвязь.</b> Почти всегда UDP —\n                    прокси такой трафик не переносит.</li>\n                <li><b>QUIC и HTTP/3.</b> Тоже UDP. Браузеры при настроенном прокси\n                    обычно сами откатываются на обычный TCP, но не все и не всегда.</li>\n                <li><b>Системные DNS-запросы.</b> Имена сайтов, которые вы открываете\n                    через прокси, разрешает сам телефон — по правилам DNS, заданным в\n                    Киберпортал. А вот запросы от программ, не использующих прокси, уходят на\n                    ваш обычный DNS, и провайдер увидит, к каким доменам вы обращались.\n                    Занять на телефоне стандартный порт DNS приложение не может: этот\n                    порт системный, для него нужны права root.<br>\n                    <b>Совет:</b> если в настройках клиента есть выбор между SOCKS5 и\n                    SOCKS5h — берите <code>socks5h</code>. Тогда имя сайта уходит на\n                    телефон целиком, и его разрешает он. Обычный <code>socks5</code>\n                    сначала разрешает имя у вас и только потом идёт через прокси.</li>\n                <li><b>Программы без поддержки прокси.</b> Системная настройка прокси\n                    обязательна не для всех: торренты, часть игр и утилит её игнорируют.</li>\n                <li><b>Локальная сеть.</b> Роутер, принтер, сетевые диски остаются\n                    доступны напрямую — так и задумано.</li>\n              </ul>\n              <p class=\"note\">Если нужно, чтобы через VPN шло совершенно всё, включая UDP,\n                 на самом устройстве должен работать VPN-клиент. Раздача без root на такое\n                 не способна ни у одного приложения — это ограничение Android, а не Киберпортал.</p>\n            </div></body></html>\n        "), zEquals);
    }

    public static String c(BufferedInputStream bufferedInputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        do {
            int i = bufferedInputStream.read();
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
        } while (sb.length() <= 8192);
        return sb.toString();
    }

    public static void d(BufferedOutputStream bufferedOutputStream, int i, String str, String str2, boolean z) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = str2.getBytes(charset);
        bytes.getClass();
        String str3 = i == 200 ? "OK" : "Error";
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP/1.1 " + i + ' ' + str3 + "\r\n");
        StringBuilder sb2 = new StringBuilder("Content-Type: ");
        sb2.append(str);
        sb2.append("\r\n");
        sb.append(sb2.toString());
        sb.append("Content-Length: " + bytes.length + "\r\n");
        sb.append("Cache-Control: no-store\r\nConnection: close\r\n\r\n");
        String string = sb.toString();
        Charset charset2 = StandardCharsets.US_ASCII;
        charset2.getClass();
        byte[] bytes2 = string.getBytes(charset2);
        bytes2.getClass();
        bufferedOutputStream.write(bytes2);
        if (!z) {
            bufferedOutputStream.write(bytes);
        }
        bufferedOutputStream.flush();
    }

    public final synchronized void e(cz czVar) {
        d.set(false);
        List<xz> list = b;
        b = au.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((xz) it.next()).b.close();
            } catch (Throwable unused) {
            }
        }
        for (xz xzVar : list) {
            if (xzVar.c.isAlive() && xzVar.c != Thread.currentThread()) {
                try {
                    xzVar.c.join(400L);
                } catch (Throwable unused2) {
                }
            }
        }
        if (!list.isEmpty()) {
            czVar.h("Портал раздачи закрыт.");
        }
    }

    public final synchronized void f(Context context, List list, te teVar) {
        Object rq0Var;
        try {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            new tf(applicationContext);
            ArrayList arrayList = new ArrayList(kg.h0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((tz) it.next()).a);
            }
            List<String> listF0 = ig.F0(ig.M0(ig.O0(arrayList)));
            int iU = na0.U(kg.h0(list, 10));
            if (iU < 16) {
                iU = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iU);
            for (Object obj : list) {
                linkedHashMap.put(((tz) obj).a, obj);
            }
            c = linkedHashMap;
            List list2 = b;
            if (d.get() && !list2.isEmpty()) {
                if (!list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((xz) it2.next()).b.isClosed()) {
                            break;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(kg.h0(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((xz) it3.next()).a);
                }
                if (ig.F0(arrayList2).equals(listF0)) {
                    return;
                }
            }
            e(teVar);
            if (listF0.isEmpty()) {
                return;
            }
            d.set(true);
            ArrayList arrayList3 = new ArrayList();
            for (String str : listF0) {
                try {
                    ServerSocket serverSocket = new ServerSocket();
                    serverSocket.setReuseAddress(true);
                    serverSocket.bind(new InetSocketAddress(str, 1371));
                    rq0Var = serverSocket;
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                Throwable thA = sq0.a(rq0Var);
                if (thA == null) {
                    ServerSocket serverSocket2 = (ServerSocket) rq0Var;
                    arrayList3.add(new xz(str, serverSocket2, z11.P("PortalGateway-" + str, new wz(serverSocket2, 0, applicationContext))));
                } else {
                    teVar.h("Портал раздачи не смог занять " + str + ":1371: " + thA.getMessage());
                }
            }
            if (arrayList3.isEmpty()) {
                d.set(false);
                b = au.d;
                return;
            }
            b = arrayList3;
            teVar.h("Портал раздачи открыт на " + ig.x0(arrayList3, ", ", new j7(23), 30) + '.');
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
