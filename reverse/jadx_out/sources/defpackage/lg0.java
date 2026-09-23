package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public enum lg0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("DES"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("RC2pre52"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("TripleDES168"),
    /* JADX INFO: Fake field, exist only in values array */
    EF37("TripleDES192"),
    /* JADX INFO: Fake field, exist only in values array */
    EF47("AES128"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("AES192"),
    /* JADX INFO: Fake field, exist only in values array */
    EF67("AES256"),
    /* JADX INFO: Fake field, exist only in values array */
    EF77("RC2"),
    /* JADX INFO: Fake field, exist only in values array */
    EF88("RC4"),
    /* JADX INFO: Fake field, exist only in values array */
    EF100("UNKNOWN");

    public static final Map e;
    public final int d;

    static {
        HashMap map = new HashMap();
        for (lg0 lg0Var : values()) {
            map.put(Integer.valueOf(lg0Var.d), lg0Var);
        }
        e = Collections.unmodifiableMap(map);
    }

    lg0(String str) {
        this.d = i;
    }
}
