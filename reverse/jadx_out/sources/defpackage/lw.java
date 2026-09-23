package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lw {
    public static final lw[] j = new lw[0];
    public ag[] a;
    public long b;
    public long c;
    public ka[] d;
    public long[] e;
    public long[] f;
    public boolean g;
    public long h;
    public int i;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List a() throws java.io.IOException {
        /*
            r9 = this;
            long[] r0 = r9.e
            if (r0 == 0) goto L5c
            ag[] r1 = r9.a
            if (r1 == 0) goto L5c
            int r0 = r0.length
            if (r0 == 0) goto L5c
            int r0 = r1.length
            if (r0 != 0) goto Lf
            goto L5c
        Lf:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            long[] r1 = r9.e
            r2 = 0
            r3 = r1[r2]
        L19:
            int r1 = (int) r3
        L1a:
            if (r1 < 0) goto L5b
            ag[] r3 = r9.a
            int r4 = r3.length
            if (r1 >= r4) goto L5b
            r3 = r3[r1]
            boolean r3 = r0.contains(r3)
            if (r3 != 0) goto L54
            ag[] r3 = r9.a
            r3 = r3[r1]
            r0.addLast(r3)
            ka[] r3 = r9.d
            r4 = -1
            if (r3 == 0) goto L48
            r3 = r2
        L36:
            ka[] r5 = r9.d
            int r6 = r5.length
            if (r3 >= r6) goto L48
            r5 = r5[r3]
            long r5 = r5.b
            long r7 = (long) r1
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L45
            goto L49
        L45:
            int r3 = r3 + 1
            goto L36
        L48:
            r3 = r4
        L49:
            if (r3 == r4) goto L52
            ka[] r1 = r9.d
            r1 = r1[r3]
            long r3 = r1.a
            goto L19
        L52:
            r1 = r4
            goto L1a
        L54:
            java.lang.String r9 = "folder uses the same coder more than once in coder chain"
            defpackage.s7.x(r9)
            r9 = 0
            return r9
        L5b:
            return r0
        L5c:
            java.util.List r9 = java.util.Collections.EMPTY_LIST
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw.a():java.util.List");
    }

    public final long b() {
        int i;
        long j2 = this.c;
        if (j2 != 0) {
            for (int i2 = ((int) j2) - 1; i2 >= 0; i2--) {
                if (this.d != null) {
                    i = 0;
                    while (true) {
                        ka[] kaVarArr = this.d;
                        if (i >= kaVarArr.length) {
                            break;
                        }
                        if (kaVarArr[i].b == i2) {
                            break;
                        }
                        i++;
                    }
                } else {
                    i = -1;
                }
                if (i < 0) {
                    return this.f[i2];
                }
            }
        }
        return 0L;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Folder with ");
        sb.append(this.a.length);
        sb.append(" coders, ");
        sb.append(this.b);
        sb.append(" input streams, ");
        sb.append(this.c);
        sb.append(" output streams, ");
        sb.append(this.d.length);
        sb.append(" bind pairs, ");
        sb.append(this.e.length);
        sb.append(" packed streams, ");
        sb.append(this.f.length);
        sb.append(" unpack sizes, ");
        if (this.g) {
            str = "with CRC " + this.h;
        } else {
            str = "without CRC";
        }
        sb.append(str);
        sb.append(" and ");
        return gg0.g(sb, this.i, " unpack streams");
    }
}
