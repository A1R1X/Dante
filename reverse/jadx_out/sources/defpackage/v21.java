package defpackage;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class v21 implements al {
    public static v21 d;

    public v21() {
        List list = Collections.EMPTY_LIST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [rq0] */
    public static final String a(String str) {
        String rq0Var;
        Set set = g61.v;
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            strEncode.getClass();
            rq0Var = xw0.h0(strEncode, "+", "%20");
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (!(rq0Var instanceof rq0)) {
            str = rq0Var;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [rq0] */
    public static String b(String str) {
        String rq0Var;
        try {
            rq0Var = URLDecoder.decode(xw0.h0(str, "+", "%2B"), "UTF-8");
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (!(rq0Var instanceof rq0)) {
            str = rq0Var;
        }
        return str;
    }

    public static ArrayList c(JSONArray jSONArray) {
        g61 g61VarD;
        w30 w30VarP = ym.P(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = w30VarP.iterator();
        while (true) {
            v30 v30Var = (v30) it;
            if (!v30Var.f) {
                return arrayList;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(v30Var.nextInt());
            if (jSONObjectOptJSONObject != null) {
                Set set = g61.v;
                g61VarD = d(jSONObjectOptJSONObject);
            } else {
                g61VarD = null;
            }
            if (g61VarD != null) {
                arrayList.add(g61VarD);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0176  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4, types: [au] */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.g61 d(org.json.JSONObject r26) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v21.d(org.json.JSONObject):g61");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        return "xhttp";
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r0.equals("mkcp") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if (r0.equals("http") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r0.equals("tcp") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (r0.equals("raw") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r0.equals("kcp") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        return "kcp";
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r0.equals("ws") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        if (r0.equals("h2") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        return "http";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r0.equals("") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0070, code lost:
    
        return "tcp";
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        if (r0.equals("websocket") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        return "ws";
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r0.equals("splithttp") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (r0.equals("xhttp") == false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String f(java.lang.String r8) {
        /*
            java.lang.String r0 = defpackage.gg0.d(r8, r8)
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r0 = defpackage.gg0.j(r1, r0, r1)
            int r2 = r0.hashCode()
            java.lang.String r3 = "ws"
            java.lang.String r4 = "kcp"
            java.lang.String r5 = "tcp"
            java.lang.String r6 = "http"
            java.lang.String r7 = "xhttp"
            switch(r2) {
                case -1041340268: goto L7b;
                case -229565497: goto L71;
                case 0: goto L67;
                case 3274: goto L5d;
                case 3804: goto L56;
                case 106008: goto L4e;
                case 112680: goto L45;
                case 114657: goto L3e;
                case 3213448: goto L37;
                case 3353227: goto L2e;
                case 114035968: goto L26;
                case 404948642: goto L1d;
                default: goto L1b;
            }
        L1b:
            goto L83
        L1d:
            java.lang.String r2 = "splithttp"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2d
            goto L83
        L26:
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L2d
            goto L83
        L2d:
            return r7
        L2e:
            java.lang.String r2 = "mkcp"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L55
            goto L83
        L37:
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L66
            goto L83
        L3e:
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L70
            goto L83
        L45:
            java.lang.String r2 = "raw"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L70
            goto L83
        L4e:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L55
            goto L83
        L55:
            return r4
        L56:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L7a
            goto L83
        L5d:
            java.lang.String r2 = "h2"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L66
            goto L83
        L66:
            return r6
        L67:
            java.lang.String r2 = ""
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L70
            goto L83
        L70:
            return r5
        L71:
            java.lang.String r2 = "websocket"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L7a
            goto L83
        L7a:
            return r3
        L7b:
            java.lang.String r2 = "httpupgrade"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L93
        L83:
            java.lang.CharSequence r8 = defpackage.pw0.L0(r8)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toLowerCase(r1)
            r8.getClass()
            return r8
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v21.f(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.g61 g(java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v21.g(java.lang.String):g61");
    }

    public static final String h(Map map, String... strArr) {
        for (String str : strArr) {
            String str2 = (String) map.get(str);
            if (str2 != null && !pw0.s0(str2)) {
                return str2;
            }
        }
        return "";
    }

    public boolean e(CharSequence charSequence) {
        return false;
    }
}
