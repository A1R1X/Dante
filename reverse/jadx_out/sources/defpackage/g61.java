package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g61 {
    public static final Set v = qs0.V("type", "security", "encryption", "sni", "peer", "fp", "alpn", "allowinsecure", "pbk", "sid", "spx", "path", "host", "servicename", "mode", "headertype", "flow", "seed", "quicsecurity", "key");
    public static final Set w = qs0.V("android", "qq", "360");
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;
    public final String h;
    public final boolean i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final Map u;

    static {
        Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$").getClass();
        Pattern.compile("^[0-9a-fA-F]{32}$").getClass();
    }

    public g61(String str, String str2, int i, String str3, String str4, String str5, List list, String str6, boolean z, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Map map) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        list.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        str15.getClass();
        str16.getClass();
        map.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = list;
        this.h = str6;
        this.i = z;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = str10;
        this.n = str11;
        this.o = str12;
        this.p = str13;
        this.q = str14;
        this.r = str15;
        this.s = str16;
        this.t = str17;
        this.u = map;
    }

    public static final void a(TreeMap treeMap, String str, String str2) {
        if (pw0.s0(str2) || str2.equals("null")) {
            return;
        }
        treeMap.put(str, str2);
    }

    public final String b() {
        String str = this.d;
        if (!pw0.s0(str)) {
            return str;
        }
        return this.b + ':' + this.c;
    }

    public final String c() {
        TreeMap treeMap = new TreeMap();
        na0.V(treeMap, new ug0[0]);
        a(treeMap, "security", this.e);
        a(treeMap, "type", this.m);
        a(treeMap, "sni", this.f);
        a(treeMap, "fp", this.h);
        a(treeMap, "alpn", ig.x0(this.g, ",", null, 62));
        a(treeMap, "pbk", this.j);
        a(treeMap, "sid", this.k);
        a(treeMap, "spx", this.l);
        a(treeMap, "path", this.n);
        a(treeMap, "host", this.o);
        a(treeMap, "serviceName", this.p);
        a(treeMap, "mode", this.q);
        a(treeMap, "headerType", this.r);
        a(treeMap, "flow", this.s);
        a(treeMap, "encryption", this.t);
        if (this.i) {
            a(treeMap, "allowInsecure", "1");
        }
        for (Map.Entry entry : this.u.entrySet()) {
            a(treeMap, (String) entry.getKey(), (String) entry.getValue());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('|');
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = this.b.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append('|');
        sb.append(this.c);
        for (Map.Entry entry2 : treeMap.entrySet()) {
            String str = (String) entry2.getKey();
            String str2 = (String) entry2.getValue();
            sb.append('|');
            sb.append(str);
            sb.append('=');
            sb.append(str2);
        }
        return sb.toString();
    }

    public final String d() {
        String str = this.b;
        if (pw0.m0(str, ':')) {
            str = "[" + str + ']';
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", this.m);
        linkedHashMap.put("security", this.e);
        String str2 = this.t;
        if (!pw0.s0(str2)) {
            linkedHashMap.put("encryption", str2);
        }
        String str3 = this.f;
        if (!pw0.s0(str3)) {
            linkedHashMap.put("sni", str3);
        }
        String str4 = this.h;
        if (!pw0.s0(str4)) {
            linkedHashMap.put("fp", str4);
        }
        List list = this.g;
        if (!list.isEmpty()) {
            linkedHashMap.put("alpn", ig.x0(list, ",", null, 62));
        }
        if (this.i) {
            linkedHashMap.put("allowInsecure", "1");
        }
        String str5 = this.j;
        if (!pw0.s0(str5)) {
            linkedHashMap.put("pbk", str5);
        }
        String str6 = this.k;
        if (!pw0.s0(str6)) {
            linkedHashMap.put("sid", str6);
        }
        String str7 = this.l;
        if (!pw0.s0(str7)) {
            linkedHashMap.put("spx", str7);
        }
        String str8 = this.n;
        if (!pw0.s0(str8)) {
            linkedHashMap.put("path", str8);
        }
        String str9 = this.o;
        if (!pw0.s0(str9)) {
            linkedHashMap.put("host", str9);
        }
        String str10 = this.p;
        if (!pw0.s0(str10)) {
            linkedHashMap.put("serviceName", str10);
        }
        String str11 = this.q;
        if (!pw0.s0(str11)) {
            linkedHashMap.put("mode", str11);
        }
        String str12 = this.r;
        if (!pw0.s0(str12)) {
            linkedHashMap.put("headerType", str12);
        }
        String str13 = this.s;
        if (!pw0.s0(str13)) {
            linkedHashMap.put("flow", str13);
        }
        linkedHashMap.putAll(this.u);
        Set setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        String strX0 = ig.x0(setEntrySet, "&", new gj0(16), 30);
        StringBuilder sb = new StringBuilder("vless://");
        sb.append(this.a);
        sb.append('@');
        sb.append(str);
        sb.append(':');
        sb.append(this.c);
        sb.append(pw0.s0(strX0) ? "" : "?".concat(strX0));
        String string = sb.toString();
        String str14 = this.d;
        if (pw0.s0(str14)) {
            return string;
        }
        return string + '#' + v21.a(str14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g61)) {
            return false;
        }
        g61 g61Var = (g61) obj;
        return a40.a(this.a, g61Var.a) && a40.a(this.b, g61Var.b) && this.c == g61Var.c && a40.a(this.d, g61Var.d) && this.e.equals(g61Var.e) && a40.a(this.f, g61Var.f) && a40.a(this.g, g61Var.g) && a40.a(this.h, g61Var.h) && this.i == g61Var.i && a40.a(this.j, g61Var.j) && a40.a(this.k, g61Var.k) && a40.a(this.l, g61Var.l) && this.m.equals(g61Var.m) && a40.a(this.n, g61Var.n) && a40.a(this.o, g61Var.o) && a40.a(this.p, g61Var.p) && a40.a(this.q, g61Var.q) && a40.a(this.r, g61Var.r) && a40.a(this.s, g61Var.s) && this.t.equals(g61Var.t) && a40.a(this.u, g61Var.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + c40.g(c40.g(c40.g(c40.g(c40.g(c40.g(c40.g(c40.g(c40.g(c40.g(c40.g(c40.h(c40.g(c40.i(this.g, c40.g(c40.g(c40.g(c40.e(this.c, c40.g(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f), 31), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t);
    }

    public final String toString() {
        return "VlessConfig(uuid=" + this.a + ", host=" + this.b + ", port=" + this.c + ", remark=" + this.d + ", security=" + this.e + ", sni=" + this.f + ", alpn=" + this.g + ", fingerprint=" + this.h + ", allowInsecure=" + this.i + ", realityPublicKey=" + this.j + ", realityShortId=" + this.k + ", realitySpiderX=" + this.l + ", network=" + this.m + ", path=" + this.n + ", hostHeader=" + this.o + ", serviceName=" + this.p + ", mode=" + this.q + ", headerType=" + this.r + ", flow=" + this.s + ", encryption=" + this.t + ", extraParams=" + this.u + ')';
    }
}
