package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s80 {
    public static final s80 b = new s80(new t80(r80.a(new Locale[0])));
    public final t80 a;

    public s80(t80 t80Var) {
        this.a = t80Var;
    }

    public static s80 a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = q80.a(strArrSplit[i]);
        }
        return new s80(new t80(r80.a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s80) {
            return this.a.equals(((s80) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
