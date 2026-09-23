package defpackage;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Stack;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rs extends z7 {
    public static final /* synthetic */ int u = 0;
    public ps g;
    public boolean h;
    public boolean i;
    public long j;
    public long k;
    public int l;
    public final byte[] m;
    public byte[] n;
    public int o;
    public final gy0 p;
    public final HashMap q;
    public final HashMap r;
    public final PriorityQueue s;
    public final td0 t;

    public rs(BufferedInputStream bufferedInputStream) throws y7, b40 {
        super(bufferedInputStream, null);
        this.m = new byte[1024];
        HashMap map = new HashMap();
        this.q = map;
        this.r = new HashMap();
        gy0 gy0Var = new gy0(bufferedInputStream);
        this.p = gy0Var;
        this.i = false;
        td0 td0VarA = cc1.a(null);
        this.t = td0VarA;
        try {
            byte[] bArrJ = gy0Var.j();
            if (!ym.Q(bArrJ)) {
                throw new b40("this is not a recognized format.");
            }
            ss ssVar = new ss(bArrJ, td0VarA);
            gy0Var.l(ssVar.e, (ssVar.d & 128) == 128);
            this.n = new byte[4096];
            A();
            z();
            map.put(2, new sp(2, 2, "."));
            this.s = new PriorityQueue(10, new l7(1));
        } catch (IOException e) {
            throw new y7(e.getMessage(), e);
        }
    }

    public final void A() throws EOFException, b40 {
        gy0 gy0Var = this.p;
        byte[] bArrJ = gy0Var.j();
        if (!ym.Q(bArrJ)) {
            throw new b40();
        }
        ps psVarA = ps.a(bArrJ);
        this.g = psVarA;
        if (6 != psVarA.g.b) {
            throw new b40();
        }
        if (gy0Var.skip(r1.d * 1024) != -1) {
            this.l = this.g.g.d;
        } else {
            s7.a();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.p.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01df, code lost:
    
        throw new defpackage.b40();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e0, code lost:
    
        defpackage.s7.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e3, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e4, code lost:
    
        r17 = r2;
        r13 = r4;
        r23.k = 0;
        r23.j = r13.f;
        r23.l = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f1, code lost:
    
        r23.o = r23.m.length;
        r4 = p(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01fa, code lost:
    
        if (r4 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01fc, code lost:
    
        r3 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ff, code lost:
    
        r3 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0209, code lost:
    
        throw new defpackage.b40();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        r3 = 0;
        r23.l = 0;
        r13 = r12.i;
        r4 = r12.j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (defpackage.ym.Q(r4) == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        r23.g = defpackage.ps.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        r4 = r23.g;
        r13 = r4.g.b;
        r14 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (4 != r13) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r12.skip((r6.d - r6.e) * 1024) == (-1)) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        r4 = r12.j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (defpackage.ym.Q(r4) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        r23.g = defpackage.ps.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        throw new defpackage.b40();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        defpackage.s7.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
    
        if (5 != r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0095, code lost:
    
        r23.i = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        r15 = 1024;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
    
        if (r4.e != 6) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
    
        r6 = r4.f;
        r17 = r2;
        r13 = r4;
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a7, code lost:
    
        r2 = r13.g;
        r18 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ab, code lost:
    
        if (r8 != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
    
        if (r14 != r2.b) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        r23.k = r9;
        r23.j = r9;
        r23.l = r23.g.g.d;
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c1, code lost:
    
        if (r8 != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c3, code lost:
    
        r12.j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c6, code lost:
    
        r8 = r5.containsKey(java.lang.Integer.valueOf(r2.c));
        r15 = 2;
        r9 = r23.r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:
    
        if (r8 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d7, code lost:
    
        if (2 != r2.b) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        r9.put(java.lang.Integer.valueOf(r2.c), r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e2, code lost:
    
        r8 = r2.d * 1024;
        r13 = r23.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ea, code lost:
    
        if (r13.length >= r8) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ec, code lost:
    
        r10 = defpackage.s20.b(r12, r8);
        r23.n = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        if (r10.length != r8) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f6, code lost:
    
        defpackage.s7.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f9, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fe, code lost:
    
        if (r12.read(r13, r3, r8) != r8) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0100, code lost:
    
        r10 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0103, code lost:
    
        if (r10 >= (r8 - 8)) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0105, code lost:
    
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010d, code lost:
    
        if (r10 >= (r6 - 8)) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x010f, code lost:
    
        r3 = (int) defpackage.a40.r(r23.n, r10, r14);
        r22 = r12;
        r4 = (int) defpackage.a40.r(r23.n, r10 + 4, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0121, code lost:
    
        if (r4 == 0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0123, code lost:
    
        r11 = r23.n;
        r12 = r11[r10 + 6];
        r11 = defpackage.ym.o(r23.t, r11, r10 + 8, r11[r10 + 7]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013b, code lost:
    
        if (".".equals(r11) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0143, code lost:
    
        if ("..".equals(r11) == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0146, code lost:
    
        r5.put(java.lang.Integer.valueOf(r3), new defpackage.sp(r3, r2.c, r11));
        r3 = r9.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0160, code lost:
    
        if (r3.hasNext() == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0162, code lost:
    
        r11 = (java.util.Map.Entry) r3.next();
        r12 = (defpackage.ps) r11.getValue();
        r14 = p(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0172, code lost:
    
        if (r14 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0174, code lost:
    
        r12.b(r14);
        r11 = ((defpackage.sp) r5.get(r11.getKey())).c;
        r1.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0187, code lost:
    
        r1.forEach(new defpackage.b8(1, r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0190, code lost:
    
        r10 = r10 + r4;
        r4 = r13;
        r12 = r22;
        r14 = 4;
        r15 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a1, code lost:
    
        throw new defpackage.qs("reclen cannot be 0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a2, code lost:
    
        r2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a4, code lost:
    
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01aa, code lost:
    
        if (r2.g != r2.f) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ad, code lost:
    
        r2.e(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b3, code lost:
    
        r4 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b8, code lost:
    
        r4 = new byte[1024];
        java.lang.System.arraycopy(r2.d, r2.g, r4, 0, 1024);
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c6, code lost:
    
        if (defpackage.ym.Q(r4) != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c8, code lost:
    
        r3 = defpackage.ps.a(r4);
        r6 = r6 - r18;
        r12 = r2;
        r4 = r13;
        r15 = r18;
        r8 = false;
        r9 = 0;
        r14 = 4;
        r13 = r3;
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.x7 j() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs.j():x7");
    }

    public final String p(ps psVar) throws qs {
        Stack stack = new Stack();
        BitSet bitSet = new BitSet();
        int i = psVar.g.c;
        while (true) {
            Integer numValueOf = Integer.valueOf(i);
            HashMap map = this.q;
            if (!map.containsKey(numValueOf)) {
                stack.clear();
                break;
            }
            if (bitSet.get(i)) {
                throw new qs(c40.k("Duplicate node ", i));
            }
            sp spVar = (sp) map.get(Integer.valueOf(i));
            bitSet.set(i);
            stack.push(spVar.c);
            int i2 = spVar.a;
            int i3 = spVar.b;
            if (i2 == i3) {
                break;
            }
            i = i3;
        }
        if (stack.isEmpty()) {
            this.r.put(Integer.valueOf(psVar.g.c), psVar);
            return null;
        }
        StringBuilder sb = new StringBuilder((String) stack.pop());
        while (!stack.isEmpty()) {
            sb.append('/');
            sb.append((String) stack.pop());
        }
        return sb.toString();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws EOFException, b40 {
        if (i2 == 0) {
            return 0;
        }
        if (this.i || this.h) {
            return -1;
        }
        long j = this.k;
        long j2 = this.j;
        if (j >= j2) {
            return -1;
        }
        if (this.g == null) {
            s7.q("No current dump entry");
            return 0;
        }
        if (i2 + j > j2) {
            i2 = (int) (j2 - j);
        }
        int i3 = 0;
        while (i2 > 0) {
            byte[] bArr2 = this.m;
            int iMin = Math.min(i2, bArr2.length - this.o);
            int i4 = this.o;
            if (i4 + iMin <= bArr2.length) {
                System.arraycopy(bArr2, i4, bArr, i, iMin);
                i3 += iMin;
                this.o += iMin;
                i2 -= iMin;
                i += iMin;
            }
            if (i2 > 0) {
                int i5 = this.l;
                gy0 gy0Var = this.p;
                if (i5 >= 512) {
                    byte[] bArrJ = gy0Var.j();
                    if (!ym.Q(bArrJ)) {
                        throw new b40();
                    }
                    this.g = ps.a(bArrJ);
                    this.l = 0;
                }
                ps psVar = this.g;
                int i6 = this.l;
                this.l = i6 + 1;
                if ((((byte[]) psVar.g.f)[i6] & 1) == 0) {
                    Arrays.fill(bArr2, (byte) 0);
                } else if (gy0Var.read(bArr2, 0, bArr2.length) != bArr2.length) {
                    s7.a();
                    return 0;
                }
                this.o = 0;
            }
        }
        this.k += i3;
        return i3;
    }

    public final void z() throws EOFException, b40 {
        gy0 gy0Var = this.p;
        byte[] bArrJ = gy0Var.j();
        if (!ym.Q(bArrJ)) {
            throw new b40();
        }
        ps psVarA = ps.a(bArrJ);
        this.g = psVarA;
        if (3 != psVarA.g.b) {
            throw new b40();
        }
        if (gy0Var.skip(r1.d * 1024) != -1) {
            this.l = this.g.g.d;
        } else {
            s7.a();
        }
    }
}
