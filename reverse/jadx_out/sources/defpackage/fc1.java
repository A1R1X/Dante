package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public enum fc1 {
    e("STORED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("UNSHRINKING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("EXPANDING_LEVEL_1"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("EXPANDING_LEVEL_2"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("EXPANDING_LEVEL_3"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("EXPANDING_LEVEL_4"),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("IMPLODING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("TOKENIZATION"),
    f("DEFLATED"),
    g("ENHANCED_DEFLATED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF94("PKWARE_IMPLODING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF105("BZIP2"),
    /* JADX INFO: Fake field, exist only in values array */
    EF114("LZMA"),
    /* JADX INFO: Fake field, exist only in values array */
    EF127("XZ"),
    /* JADX INFO: Fake field, exist only in values array */
    EF140("JPEG"),
    /* JADX INFO: Fake field, exist only in values array */
    EF153("WAVPACK"),
    /* JADX INFO: Fake field, exist only in values array */
    EF166("PPMD"),
    /* JADX INFO: Fake field, exist only in values array */
    EF179("AES_ENCRYPTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF191("UNKNOWN");

    public static final Map h;
    public final int d;

    static {
        HashMap map = new HashMap();
        for (fc1 fc1Var : values()) {
            map.put(Integer.valueOf(fc1Var.d), fc1Var);
        }
        h = Collections.unmodifiableMap(map);
    }

    fc1(String str) {
        this.d = i;
    }
}
