package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(rd.a);
        bytes.getClass();
        a = bytes;
    }

    public static final String a(long j, hb hbVar) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (hbVar.j(j2) == 13) {
                String strZ = hbVar.z(j2, rd.a);
                hbVar.skip(2L);
                return strZ;
            }
        }
        String strZ2 = hbVar.z(j, rd.a);
        hbVar.skip(1L);
        return strZ2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r18 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int b(defpackage.hb r16, defpackage.ig0 r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b.b(hb, ig0, boolean):int");
    }
}
