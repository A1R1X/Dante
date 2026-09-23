package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class a10 {
    public static final r00[] a;
    public static final Map b;

    static {
        r00 r00Var = new r00(r00.i, "");
        rb rbVar = r00.f;
        r00 r00Var2 = new r00(rbVar, "GET");
        r00 r00Var3 = new r00(rbVar, "POST");
        rb rbVar2 = r00.g;
        r00 r00Var4 = new r00(rbVar2, "/");
        r00 r00Var5 = new r00(rbVar2, "/index.html");
        rb rbVar3 = r00.h;
        r00 r00Var6 = new r00(rbVar3, "http");
        r00 r00Var7 = new r00(rbVar3, "https");
        rb rbVar4 = r00.e;
        r00[] r00VarArr = {r00Var, r00Var2, r00Var3, r00Var4, r00Var5, r00Var6, r00Var7, new r00(rbVar4, "200"), new r00(rbVar4, "204"), new r00(rbVar4, "206"), new r00(rbVar4, "304"), new r00(rbVar4, "400"), new r00(rbVar4, "404"), new r00(rbVar4, "500"), new r00("accept-charset", ""), new r00("accept-encoding", "gzip, deflate"), new r00("accept-language", ""), new r00("accept-ranges", ""), new r00("accept", ""), new r00("access-control-allow-origin", ""), new r00("age", ""), new r00("allow", ""), new r00("authorization", ""), new r00("cache-control", ""), new r00("content-disposition", ""), new r00("content-encoding", ""), new r00("content-language", ""), new r00("content-length", ""), new r00("content-location", ""), new r00("content-range", ""), new r00("content-type", ""), new r00("cookie", ""), new r00("date", ""), new r00("etag", ""), new r00("expect", ""), new r00("expires", ""), new r00("from", ""), new r00("host", ""), new r00("if-match", ""), new r00("if-modified-since", ""), new r00("if-none-match", ""), new r00("if-range", ""), new r00("if-unmodified-since", ""), new r00("last-modified", ""), new r00("link", ""), new r00("location", ""), new r00("max-forwards", ""), new r00("proxy-authenticate", ""), new r00("proxy-authorization", ""), new r00("range", ""), new r00("referer", ""), new r00("refresh", ""), new r00("retry-after", ""), new r00("server", ""), new r00("set-cookie", ""), new r00("strict-transport-security", ""), new r00("transfer-encoding", ""), new r00("user-agent", ""), new r00("vary", ""), new r00("via", ""), new r00("www-authenticate", "")};
        a = r00VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(r00VarArr[i].a)) {
                linkedHashMap.put(r00VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(rb rbVar) throws IOException {
        rbVar.getClass();
        int iB = rbVar.b();
        for (int i = 0; i < iB; i++) {
            byte bE = rbVar.e(i);
            if (65 <= bE && bE < 91) {
                s7.x("PROTOCOL_ERROR response malformed: mixed case name: ".concat(rbVar.i()));
                return;
            }
        }
    }
}
