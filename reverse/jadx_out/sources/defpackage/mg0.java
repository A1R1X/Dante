package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public enum mg0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF5("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF13("CRC32"),
    /* JADX INFO: Fake field, exist only in values array */
    EF24("MD5"),
    /* JADX INFO: Fake field, exist only in values array */
    EF35("SHA1"),
    /* JADX INFO: Fake field, exist only in values array */
    EF46("RIPEND160"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("SHA256"),
    /* JADX INFO: Fake field, exist only in values array */
    EF68("SHA384"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("SHA512");

    public static final Map e;
    public final int d;

    static {
        HashMap map = new HashMap();
        for (mg0 mg0Var : values()) {
            map.put(Integer.valueOf(mg0Var.d), mg0Var);
        }
        e = Collections.unmodifiableMap(map);
    }

    mg0(String str) {
        this.d = i;
    }
}
