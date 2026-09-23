package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class lh0 {
    public static final ArrayList a = ig.C0(a("/api/kiberportal/opera"), a("/opera_endpoints.json"));
    public static final List b = a("/api/kiberportal/catalog");
    public static final List c = a("/api/warp?health=1");
    public static final List d = a("/api/masque?health=1");
    public static final List e = a("/api/gate");

    static {
        a("/apk_version.json");
    }

    public static List a(String str) {
        if (!xw0.j0(str, "/", false)) {
            str = "/".concat(str);
        }
        return jg.c0("http://2.27.21.192:3100".concat(str), "https://warp-gen.cyb-portal.org".concat(str));
    }
}
