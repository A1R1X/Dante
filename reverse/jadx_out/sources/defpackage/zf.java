package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class zf {
    public static final List a;
    public static final List b;
    public static final ArrayList c;
    public static final List d;
    public static final List e;

    static {
        List listC0 = jg.c0("1.1.1.1", "1.0.0.1");
        a = listC0;
        b = jg.c0("2606:4700:4700::1111", "2606:4700:4700::1001");
        ArrayList arrayList = new ArrayList(kg.h0(listC0, 10));
        Iterator it = listC0.iterator();
        while (it.hasNext()) {
            arrayList.add("https://" + ((String) it.next()) + "/cdn-cgi/trace");
        }
        c = arrayList;
        List list = b;
        ArrayList arrayList2 = new ArrayList(kg.h0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add("https://[" + ((String) it2.next()) + "]/cdn-cgi/trace");
        }
        d = jg.c0("https://www.cloudflare.com/cdn-cgi/trace", "https://cloudflare.com/cdn-cgi/trace", "https://one.one.one.one/cdn-cgi/trace");
        ig.C0(a, jg.c0("www.cloudflare.com", "one.one.one.one"));
        e = jg.c0("https://cp.cloudflare.com/generate_204", "http://1.1.1.1/cdn-cgi/trace", "http://1.0.0.1/cdn-cgi/trace", "https://www.cloudflare.com/cdn-cgi/trace");
    }
}
