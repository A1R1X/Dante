package defpackage;

import android.content.Context;
import android.util.Base64;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yh {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public yh(Context context, vx0 vx0Var) {
        this.a = 5;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        fa faVar = new fa(applicationContext, vx0Var, 0);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        fa faVar2 = new fa(applicationContext2, vx0Var, 1);
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        String str = sd0.a;
        rd0 rd0Var = new rd0(applicationContext3, vx0Var);
        Context applicationContext4 = context.getApplicationContext();
        applicationContext4.getClass();
        fa faVar3 = new fa(applicationContext4, vx0Var, 2);
        this.b = context;
        this.c = faVar;
        this.d = faVar2;
        this.e = rd0Var;
        this.f = faVar3;
    }

    public boolean a(int i, int i2) {
        return a40.a(((m81) ((List) this.b).get(i)).a, ((m81) ((List) this.c).get(i2)).a);
    }

    public l5 b() {
        Map mapUnmodifiableMap;
        d20 d20Var = (d20) this.b;
        if (d20Var == null) {
            s7.q("url == null");
            return null;
        }
        String str = (String) this.c;
        t00 t00VarB = ((s00) this.d).b();
        r5 r5Var = (r5) this.f;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
        byte[] bArr = j31.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = bu.d;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            mapUnmodifiableMap.getClass();
        }
        return new l5(d20Var, str, t00VarB, r5Var, mapUnmodifiableMap);
    }

    public int c(int i) {
        pn0 pn0Var = ((n50) this.f).n;
        short[] sArr = (short[]) this.b;
        return pn0Var.a(sArr, 0) == 0 ? pn0Var.b(((short[][]) this.c)[i]) + 2 : pn0Var.a(sArr, 1) == 0 ? pn0Var.b(((short[][]) this.d)[i]) + 10 : pn0Var.b((short[]) this.e) + 18;
    }

    public void d(String str, String str2) {
        str2.getClass();
        s00 s00Var = (s00) this.d;
        s00Var.getClass();
        z30.i(str);
        z30.k(str2, str);
        s00Var.c(str);
        str2.getClass();
        ArrayList arrayList = s00Var.a;
        arrayList.add(str);
        arrayList.add(pw0.L0(str2).toString());
    }

    public void e(String str, r5 r5Var) {
        str.getClass();
        if (str.length() <= 0) {
            s7.h("method.isEmpty() == true");
            return;
        }
        if (r5Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                s7.c(gg0.s("method ", str, " must have a request body."));
                return;
            }
        } else if (!sn0.K(str)) {
            s7.c(gg0.s("method ", str, " must not have a request body."));
            return;
        }
        this.c = str;
        this.f = r5Var;
    }

    public void f() {
        short[][] sArr = (short[][]) this.c;
        pn0.c((short[]) this.b);
        for (short[] sArr2 : sArr) {
            pn0.c(sArr2);
        }
        for (int i = 0; i < sArr.length; i++) {
            pn0.c(((short[][]) this.d)[i]);
        }
        pn0.c((short[]) this.e);
    }

    public void g(String str) {
        str.getClass();
        if (xw0.j0(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (xw0.j0(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        c20 c20Var = new c20();
        c20Var.c(null, str);
        this.b = c20Var.a();
    }

    public String toString() {
        switch (this.a) {
            case 2:
                List list = (List) this.b;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.c) + ", mProviderPackage: " + ((String) this.d) + ", mQuery: " + ((String) this.e) + ", mCertificates:");
                for (int i = 0; i < list.size(); i++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ yh(boolean z) {
        this.a = 4;
    }

    public yh(int i) {
        this.a = i;
        switch (i) {
            case 4:
                this.e = new LinkedHashMap();
                this.c = "GET";
                this.d = new s00();
                break;
            default:
                this.b = new int[10];
                this.c = new int[10];
                this.d = new int[10];
                this.e = new int[10];
                this.f = new int[10];
                break;
        }
    }

    public yh(String str, String str2, String str3, List list) {
        this.a = 2;
        str.getClass();
        this.c = str;
        str2.getClass();
        this.d = str2;
        this.e = str3;
        list.getClass();
        this.b = list;
        this.f = str + "-" + str2 + "-" + str3;
    }

    public yh(n50 n50Var) {
        this.a = 3;
        this.f = n50Var;
        this.b = new short[2];
        Class cls = Short.TYPE;
        this.c = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.d = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.e = new short[256];
    }

    public yh(zh zhVar, List list, LinkedHashMap linkedHashMap, Double d) {
        this.a = 0;
        this.d = zhVar;
        this.c = list;
        this.e = linkedHashMap;
        this.f = d;
        this.b = zhVar.c;
    }
}
