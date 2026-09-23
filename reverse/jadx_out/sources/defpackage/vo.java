package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class vo {
    public static final c31 a = new c31("(?i)\\b[0-9a-f]{2}(?:[:-][0-9a-f]{2}){5}\\b", 2, (byte) 0);
    public static final c31 b = new c31("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b", 2, (byte) 0);
    public static final c31 c = new c31("(?i)\\b(?:[0-9a-f]{1,4}:){2,7}[0-9a-f]{0,4}\\b", 2, (byte) 0);
    public static final c31 d = new c31("(?i)\\b[a-z0-9._%+\\-]+@[a-z0-9.\\-]+\\.[a-z]{2,}\\b", 2, (byte) 0);
    public static final c31 e = new c31("(?<!\\w)\\+?\\d[\\d\\-\\s()]{7,}\\d(?!\\w)", 2, (byte) 0);
    public static final c31 f = new c31("(?i)\\b(token|access[_-]?token|refresh[_-]?token|license|privatekey|publickey|presharedkey|deviceid|password|passwd|secret|auth|authorization|bearer|ssid|bssid|mac|peerendpoint|endpoint|reserved|cookie|email|phone|package|pkg|username|user|user[_-]?name|account)\\b(\\s*[=:]\\s*)([^,\\n\\r; ]+)", 2, (byte) 0);
    public static final c31 g = new c31("(?im)^(\\s*(?:PrivateKey|PublicKey|PresharedKey|Address|DNS|Endpoint|Reserved|License|DeviceId)\\s*=\\s*)(.+)$", 2, (byte) 0);
    public static final c31 h = new c31("(?i)\\bBearer\\s+[A-Za-z0-9._\\-+/=]+\\b", 2, (byte) 0);
    public static final c31 i = new c31("(?i)\\b([a-z][a-z0-9+.\\-]*://)[^/\\s@]+@", 2, (byte) 0);
    public static final c31 j = new c31("(?i)\\b(SSID|BSSID)\\b(\\s*[:=]\\s*)(\\\"[^\\\"]*\\\"|'[^']*'|[^,\\n\\r]+)", 2, (byte) 0);

    public static String a(String str) {
        if (str == null || pw0.s0(str)) {
            return str == null ? "" : str;
        }
        return c.b(b.b(a.c(e.c(d.c(h.c(j.b(f.b(g.b(i.b(str, new j7(13)), new j7(14)), new j7(15)), new j7(16)), "Bearer <hidden>"), "<email>"), "<phone>"), "<mac>"), new j7(17)), new j7(18));
    }
}
