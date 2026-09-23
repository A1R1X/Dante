package defpackage;

import java.io.BufferedInputStream;
import java.security.AccessController;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.SortedMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d8 {
    public static final d8 b = new d8();
    public SortedMap a;

    public static HashSet c() {
        HashSet hashSet = new HashSet(8);
        Collections.addAll(hashSet, "ar", "arj", "zip", "tar", "jar", "cpio", "dump", "7z");
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.z7 a(java.io.BufferedInputStream r15) throws java.io.IOException, defpackage.y7 {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8.a(java.io.BufferedInputStream):z7");
    }

    public final z7 b(BufferedInputStream bufferedInputStream, String str) throws y7 {
        if ("ar".equalsIgnoreCase(str)) {
            return new t7(bufferedInputStream);
        }
        if ("arj".equalsIgnoreCase(str)) {
            return new f8(bufferedInputStream, "CP437");
        }
        if ("zip".equalsIgnoreCase(str)) {
            return new yb1(bufferedInputStream);
        }
        if ("tar".equalsIgnoreCase(str)) {
            return new iy0(bufferedInputStream, 0);
        }
        if ("jar".equalsIgnoreCase(str) || "apk".equalsIgnoreCase(str)) {
            return new q40(bufferedInputStream);
        }
        if ("cpio".equalsIgnoreCase(str)) {
            return new ul(bufferedInputStream, vl.a);
        }
        if ("dump".equalsIgnoreCase(str)) {
            return new rs(bufferedInputStream);
        }
        if ("7z".equalsIgnoreCase(str)) {
            throw new mw0("The 7z doesn't support streaming.", 0);
        }
        if (this.a == null) {
            this.a = Collections.unmodifiableSortedMap((SortedMap) AccessController.doPrivileged(new a8()));
        }
        d8 d8Var = (d8) this.a.get(str.toUpperCase(Locale.ROOT));
        if (d8Var != null) {
            return d8Var.b(bufferedInputStream, str);
        }
        throw new y7(gg0.s("Archiver: ", str, " not found."), 0);
    }
}
