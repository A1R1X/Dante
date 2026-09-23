package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pm {
    public static final pm b;
    public final HashMap a;

    static {
        pm pmVar = new pm(new LinkedHashMap());
        z30.b0(pmVar);
        b = pmVar;
    }

    public pm(pm pmVar) {
        pmVar.getClass();
        this.a = new HashMap(pmVar.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.pm a(byte[] r6) throws java.io.IOException {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            r6.getClass()
            int r1 = r6.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto La9
            int r1 = r6.length
            if (r1 != 0) goto L10
            pm r6 = defpackage.pm.b
            return r6
        L10:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r2.<init>(r6)     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r6 = 2
            byte[] r6 = new byte[r6]     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r2.read(r6)     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r3 = 0
            r4 = r6[r3]     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r5 = -84
            if (r4 != r5) goto L2f
            r4 = 1
            r6 = r6[r4]     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r5 = -19
            if (r6 != r5) goto L2f
            goto L30
        L2f:
            r4 = r3
        L30:
            r2.reset()     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            if (r4 == 0) goto L61
            java.io.ObjectInputStream r6 = new java.io.ObjectInputStream     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r6.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            int r2 = r6.readInt()     // Catch: java.lang.Throwable -> L51
        L3e:
            if (r3 >= r2) goto L53
            java.lang.String r4 = r6.readUTF()     // Catch: java.lang.Throwable -> L51
            r4.getClass()     // Catch: java.lang.Throwable -> L51
            java.lang.Object r5 = r6.readObject()     // Catch: java.lang.Throwable -> L51
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L51
            int r3 = r3 + 1
            goto L3e
        L51:
            r2 = move-exception
            goto L5b
        L53:
            r6.close()     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            goto La3
        L57:
            r6 = move-exception
            goto L90
        L59:
            r6 = move-exception
            goto L9a
        L5b:
            throw r2     // Catch: java.lang.Throwable -> L5c
        L5c:
            r3 = move-exception
            defpackage.nf0.h(r6, r2)     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            throw r3     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
        L61:
            java.io.DataInputStream r6 = new java.io.DataInputStream     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            r6.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            defpackage.z30.r(r6)     // Catch: java.lang.Throwable -> L84
            int r2 = r6.readInt()     // Catch: java.lang.Throwable -> L84
        L6d:
            if (r3 >= r2) goto L86
            byte r4 = r6.readByte()     // Catch: java.lang.Throwable -> L84
            java.io.Serializable r4 = defpackage.z30.s(r6, r4)     // Catch: java.lang.Throwable -> L84
            java.lang.String r5 = r6.readUTF()     // Catch: java.lang.Throwable -> L84
            r5.getClass()     // Catch: java.lang.Throwable -> L84
            r1.put(r5, r4)     // Catch: java.lang.Throwable -> L84
            int r3 = r3 + 1
            goto L6d
        L84:
            r2 = move-exception
            goto L8a
        L86:
            r6.close()     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            goto La3
        L8a:
            throw r2     // Catch: java.lang.Throwable -> L8b
        L8b:
            r3 = move-exception
            defpackage.nf0.h(r6, r2)     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
            throw r3     // Catch: java.lang.ClassNotFoundException -> L57 java.io.IOException -> L59
        L90:
            java.lang.String r2 = defpackage.rm.a
            sb r3 = defpackage.sb.g()
            r3.f(r2, r0, r6)
            goto La3
        L9a:
            java.lang.String r2 = defpackage.rm.a
            sb r3 = defpackage.sb.g()
            r3.f(r2, r0, r6)
        La3:
            pm r6 = new pm
            r6.<init>(r1)
            return r6
        La9:
            java.lang.String r6 = "Data cannot occupy more than 10240 bytes when serialized"
            defpackage.s7.q(r6)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.a(byte[]):pm");
    }

    public final String b(String str) {
        Object obj = this.a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean c(String str) {
        Object obj = this.a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L5
            goto L66
        L5:
            r1 = 0
            if (r8 == 0) goto L67
            java.lang.Class<pm> r2 = defpackage.pm.class
            java.lang.Class r3 = r8.getClass()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L15
            goto L67
        L15:
            pm r8 = (defpackage.pm) r8
            java.util.HashMap r8 = r8.a
            java.util.HashMap r7 = r7.a
            java.util.Set r2 = r7.keySet()
            java.util.Set r3 = r8.keySet()
            boolean r3 = defpackage.a40.a(r2, r3)
            if (r3 != 0) goto L2a
            goto L67
        L2a:
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r7.get(r3)
            java.lang.Object r3 = r8.get(r3)
            if (r4 == 0) goto L5e
            if (r3 != 0) goto L47
            goto L5e
        L47:
            boolean r5 = r4 instanceof java.lang.Object[]
            if (r5 == 0) goto L59
            r5 = r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            boolean r6 = r3 instanceof java.lang.Object[]
            if (r6 == 0) goto L59
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            boolean r3 = defpackage.o8.L(r5, r3)
            goto L63
        L59:
            boolean r3 = r4.equals(r3)
            goto L63
        L5e:
            if (r4 != r3) goto L62
            r3 = r0
            goto L63
        L62:
            r3 = r1
        L63:
            if (r3 != 0) goto L2e
            goto L67
        L66:
            return r0
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return gg0.i(new StringBuilder("Data {"), ig.x0(this.a.entrySet(), null, dl.g, 31), "}");
    }

    public pm(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.a = new HashMap(linkedHashMap);
    }
}
