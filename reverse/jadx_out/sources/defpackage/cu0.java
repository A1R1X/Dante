package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cu0 implements Closeable {
    public static final byte[] m = {55, 122, -68, -81, 39, 28};
    public final String d;
    public SeekableByteChannel e;
    public final w7 f;
    public int g;
    public int h;
    public InputStream i;
    public byte[] j;
    public final ArrayList k;
    public final int l;

    public cu0(File file) throws IOException {
        SeekableByteChannel seekableByteChannelNewByteChannel = Files.newByteChannel(file.toPath(), EnumSet.of(StandardOpenOption.READ), new FileAttribute[0]);
        String absolutePath = file.getAbsolutePath();
        this.g = -1;
        this.h = -1;
        this.k = new ArrayList();
        this.e = seekableByteChannelNewByteChannel;
        this.d = absolutePath;
        this.l = Integer.MAX_VALUE;
        try {
            this.f = D(null);
            this.j = null;
        } catch (Throwable th) {
            this.e.close();
            throw th;
        }
    }

    public static BitSet A(ByteBuffer byteBuffer, int i) {
        if (p(byteBuffer) == 0) {
            return B(byteBuffer, i);
        }
        BitSet bitSet = new BitSet(i);
        for (int i2 = 0; i2 < i; i2++) {
            bitSet.set(i2, true);
        }
        return bitSet;
    }

    public static BitSet B(ByteBuffer byteBuffer, int i) throws EOFException {
        BitSet bitSet = new BitSet(i);
        int i2 = 0;
        int iP = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (i2 == 0) {
                iP = p(byteBuffer);
                i2 = 128;
            }
            bitSet.set(i3, (iP & i2) != 0);
            i2 >>>= 1;
        }
        return bitSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0169 A[EDGE_INSN: B:172:0x0169->B:73:0x0169 BREAK  A[LOOP:5: B:58:0x0147->B:72:0x0166], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166 A[LOOP:5: B:58:0x0147->B:72:0x0166, LOOP_END] */
    /* JADX WARN: Type inference failed for: r6v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void E(java.nio.ByteBuffer r33, defpackage.w7 r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu0.E(java.nio.ByteBuffer, w7):void");
    }

    public static long F(ByteBuffer byteBuffer) {
        long jP = p(byteBuffer);
        int i = 128;
        long jP2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if ((i & jP) == 0) {
                return ((jP & (i - 1)) << (i2 * 8)) | jP2;
            }
            jP2 |= p(byteBuffer) << (i2 * 8);
            i >>>= 1;
        }
        return jP2;
    }

    public static long H(ByteBuffer byteBuffer, long j) {
        if (j < 1) {
            return 0L;
        }
        int iPosition = byteBuffer.position();
        long jRemaining = byteBuffer.remaining();
        if (jRemaining < j) {
            j = jRemaining;
        }
        byteBuffer.position(iPosition + ((int) j));
        return j;
    }

    public static int e(long j, String str) throws IOException {
        if (j > 2147483647L || j < 0) {
            throw new IOException(String.format("Cannot handle % %,d", str, Long.valueOf(j)));
        }
        return (int) j;
    }

    public static void h(ByteBuffer byteBuffer, int i) throws EOFException {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining < i) {
            throw new EOFException(String.format("remaining %,d < expectRemaining %,d", Integer.valueOf(iRemaining), Integer.valueOf(i)));
        }
    }

    public static void j(LinkedHashMap linkedHashMap, int i) {
        linkedHashMap.computeIfAbsent(Integer.valueOf(i), new zt0());
    }

    public static int p(ByteBuffer byteBuffer) throws EOFException {
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        s7.a();
        return 0;
    }

    public final void C(ByteBuffer byteBuffer) throws EOFException {
        byteBuffer.rewind();
        SeekableByteChannel seekableByteChannel = this.e;
        int i = s20.a;
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = r20.a;
        int iRemaining2 = byteBuffer.remaining();
        while (byteBuffer.remaining() > 0 && -1 != seekableByteChannel.read(byteBuffer)) {
        }
        if (iRemaining2 - byteBuffer.remaining() >= iRemaining) {
            byteBuffer.flip();
        } else {
            s7.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:280:0x06b2, code lost:
    
        defpackage.s7.x("Error parsing file names");
     */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.w7 D(byte[] r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu0.D(byte[]):w7");
    }

    public final void G(ByteBuffer byteBuffer, bu0 bu0Var) throws IOException {
        long j;
        String str;
        int i;
        int iCardinality;
        BitSet bitSet;
        int i2;
        int iP = p(byteBuffer);
        if (iP == 6) {
            long jF = F(byteBuffer);
            if (jF >= 0) {
                long j2 = 32 + jF;
                if (j2 <= this.e.size() && j2 >= 0) {
                    bu0Var.a = e(F(byteBuffer), "numPackStreams");
                    int iP2 = p(byteBuffer);
                    if (iP2 == 9) {
                        long j3 = 0;
                        j = 0;
                        for (int i3 = 0; i3 < bu0Var.a; i3++) {
                            long jF2 = F(byteBuffer);
                            j3 += jF2;
                            long j4 = j2 + j3;
                            if (jF2 < 0 || j4 > this.e.size() || j4 < jF) {
                                throw new IOException("packSize (" + jF2 + ") is out of range");
                            }
                        }
                        iP2 = p(byteBuffer);
                    } else {
                        j = 0;
                    }
                    if (iP2 == 10) {
                        long jCardinality = A(byteBuffer, bu0Var.a).cardinality() * 4;
                        if (H(byteBuffer, jCardinality) < jCardinality) {
                            s7.x("invalid number of CRCs in PackInfo");
                            return;
                        }
                        iP2 = p(byteBuffer);
                    }
                    if (iP2 != 0) {
                        s7.x(gg0.b(iP2, "Badly terminated PackInfo (", ")"));
                        return;
                    }
                    iP = p(byteBuffer);
                }
            }
            throw new IOException("packPos (" + jF + ") is out of range");
        }
        j = 0;
        String str2 = "negative unpackSize";
        if (iP == 7) {
            int iP3 = p(byteBuffer);
            if (iP3 != 11) {
                s7.x(c40.k("Expected kFolder, got ", iP3));
                return;
            }
            bu0Var.f = e(F(byteBuffer), "numFolders");
            if (p(byteBuffer) != 0) {
                s7.x("External unsupported");
                return;
            }
            LinkedList linkedList = new LinkedList();
            int i4 = 0;
            while (true) {
                int i5 = bu0Var.f;
                if (i4 < i5) {
                    int iE = e(F(byteBuffer), "numCoders");
                    if (iE == 0) {
                        s7.x("Folder without coders");
                        return;
                    }
                    bu0Var.b += iE;
                    long jE = j;
                    long jE2 = jE;
                    int i6 = 0;
                    while (i6 < iE) {
                        int iP4 = p(byteBuffer);
                        int i7 = iP4 & 15;
                        h(byteBuffer, i7);
                        byteBuffer.get(new byte[i7]);
                        boolean z = (iP4 & 16) == 0;
                        boolean z2 = (iP4 & 32) != 0;
                        if ((iP4 & 128) != 0) {
                            s7.x("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
                            return;
                        }
                        if (z) {
                            jE++;
                            jE2++;
                            i2 = iE;
                        } else {
                            i2 = iE;
                            jE += e(F(byteBuffer), "numInStreams");
                            jE2 += e(F(byteBuffer), "numOutStreams");
                        }
                        if (z2) {
                            long jE3 = e(F(byteBuffer), "propertiesSize");
                            if (H(byteBuffer, jE3) < jE3) {
                                s7.x("invalid propertiesSize in folder");
                                return;
                            }
                        }
                        i6++;
                        iE = i2;
                    }
                    e(jE, "totalInStreams");
                    e(jE2, "totalOutStreams");
                    bu0Var.c += jE2;
                    bu0Var.d += jE;
                    if (jE2 == j) {
                        s7.x("Total output streams can't be 0");
                        return;
                    }
                    int iE2 = e(jE2 - 1, "numBindPairs");
                    long j5 = iE2;
                    if (jE < j5) {
                        s7.x("Total input streams can't be less than the number of bind pairs");
                        return;
                    }
                    BitSet bitSet2 = new BitSet((int) jE);
                    int i8 = 0;
                    while (i8 < iE2) {
                        int i9 = iE2;
                        int iE3 = e(F(byteBuffer), "inIndex");
                        int i10 = i4;
                        String str3 = str2;
                        if (jE <= iE3) {
                            s7.x("inIndex is bigger than number of inStreams");
                            return;
                        }
                        bitSet2.set(iE3);
                        if (jE2 <= e(F(byteBuffer), "outIndex")) {
                            s7.x("outIndex is bigger than number of outStreams");
                            return;
                        }
                        i8++;
                        str2 = str3;
                        iE2 = i9;
                        i4 = i10;
                    }
                    int i11 = i4;
                    String str4 = str2;
                    int iE4 = e(jE - j5, "numPackedStreams");
                    if (iE4 != 1) {
                        for (int i12 = 0; i12 < iE4; i12++) {
                            if (e(F(byteBuffer), "packedStreamIndex") >= jE) {
                                s7.x("packedStreamIndex is bigger than number of totalInStreams");
                                return;
                            }
                        }
                    } else if (bitSet2.nextClearBit(0) == -1) {
                        s7.x("Couldn't find stream's bind pair index");
                        return;
                    }
                    linkedList.add(Integer.valueOf((int) jE2));
                    i4 = i11 + 1;
                    str2 = str4;
                } else {
                    str = str2;
                    if (bu0Var.d - (bu0Var.c - i5) < bu0Var.a) {
                        s7.x("archive doesn't contain enough packed streams");
                        return;
                    }
                    int iP5 = p(byteBuffer);
                    if (iP5 != 12) {
                        s7.x(c40.k("Expected kCodersUnpackSize, got ", iP5));
                        return;
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Integer) it.next()).intValue();
                        for (int i13 = 0; i13 < iIntValue; i13++) {
                            if (F(byteBuffer) < j) {
                                s7.h(str);
                                return;
                            }
                        }
                    }
                    int iP6 = p(byteBuffer);
                    if (iP6 == 10) {
                        BitSet bitSetA = A(byteBuffer, bu0Var.f);
                        bu0Var.g = bitSetA;
                        long jCardinality2 = bitSetA.cardinality() * 4;
                        if (H(byteBuffer, jCardinality2) < jCardinality2) {
                            s7.x("invalid number of CRCs in UnpackInfo");
                            return;
                        }
                        iP6 = p(byteBuffer);
                    }
                    if (iP6 != 0) {
                        s7.x("Badly terminated UnpackInfo");
                        return;
                    }
                    iP = p(byteBuffer);
                }
            }
        } else {
            str = "negative unpackSize";
        }
        if (iP == 8) {
            int iP7 = p(byteBuffer);
            LinkedList linkedList2 = new LinkedList();
            if (iP7 == 13) {
                for (int i14 = 0; i14 < bu0Var.f; i14++) {
                    linkedList2.add(Integer.valueOf(e(F(byteBuffer), "numStreams")));
                }
                i = 0;
                bu0Var.e = linkedList2.stream().mapToLong(new yt0(0)).sum();
                iP7 = p(byteBuffer);
            } else {
                i = 0;
                bu0Var.e = bu0Var.f;
            }
            e(bu0Var.e, "totalUnpackStreams");
            if (iP7 == 9) {
                Iterator it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Integer) it2.next()).intValue();
                    if (iIntValue2 != 0) {
                        for (int i15 = i; i15 < iIntValue2 - 1; i15++) {
                            if (F(byteBuffer) < j) {
                                s7.x(str);
                                return;
                            }
                        }
                    }
                }
                iP7 = p(byteBuffer);
            }
            if (linkedList2.isEmpty()) {
                BitSet bitSet3 = bu0Var.g;
                iCardinality = bu0Var.f;
                if (bitSet3 != null) {
                    iCardinality -= bitSet3.cardinality();
                }
            } else {
                Iterator it3 = linkedList2.iterator();
                int i16 = i;
                while (it3.hasNext()) {
                    int iIntValue3 = ((Integer) it3.next()).intValue();
                    if (iIntValue3 == 1 && (bitSet = bu0Var.g) != null) {
                        boolean z3 = bitSet.get(i);
                        i++;
                        if (!z3) {
                        }
                    }
                    i16 += iIntValue3;
                }
                iCardinality = i16;
            }
            if (iP7 == 10) {
                e(iCardinality, "numDigests");
                long jCardinality3 = A(byteBuffer, iCardinality).cardinality() * 4;
                if (H(byteBuffer, jCardinality3) < jCardinality3) {
                    s7.x("invalid number of missing CRCs in SubStreamInfo");
                    return;
                }
                iP7 = p(byteBuffer);
            }
            if (iP7 != 0) {
                s7.x("Badly terminated SubStreamsInfo");
                return;
            }
            iP = p(byteBuffer);
        }
        if (iP == 0) {
            return;
        }
        s7.x("Badly terminated StreamsInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SeekableByteChannel seekableByteChannel = this.e;
        if (seekableByteChannel != null) {
            try {
                seekableByteChannel.close();
            } finally {
                this.e = null;
                byte[] bArr = this.j;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                this.j = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final vt0 l() throws IOException {
        vt0 vt0Var;
        du0 du0Var;
        long j;
        int i = this.g;
        w7 w7Var = this.f;
        vt0[] vt0VarArr = w7Var.g;
        vt0 vt0Var2 = null;
        if (i >= vt0VarArr.length - 1) {
            return null;
        }
        int i2 = i + 1;
        this.g = i2;
        vt0 vt0Var3 = vt0VarArr[i2];
        String str = vt0Var3.d;
        vx0 vx0Var = w7Var.h;
        if (vx0Var == null) {
            s7.x("Archive doesn't contain stream information to read entries");
            return null;
        }
        int i3 = ((int[]) vx0Var.h)[i2];
        ArrayList arrayList = this.k;
        if (i3 < 0) {
            arrayList.clear();
        } else {
            int i4 = 2;
            if (this.h != i3) {
                this.h = i3;
                arrayList.clear();
                InputStream inputStream = this.i;
                if (inputStream != null) {
                    inputStream.close();
                    this.i = null;
                }
                lw lwVar = w7Var.e[i3];
                vx0 vx0Var2 = w7Var.h;
                int i5 = ((int[]) vx0Var2.e)[i3];
                this.e.position(w7Var.a + 32 + ((long[]) vx0Var2.f)[i5]);
                au0 au0Var = new au0(this, new BufferedInputStream(new db(this.e, w7Var.b[i5])));
                LinkedList linkedList = new LinkedList();
                InputStream inputStreamA = au0Var;
                for (ag agVar : lwVar.a()) {
                    if (agVar.b != 1 || agVar.c != 1) {
                        vt0 vt0Var4 = vt0Var2;
                        s7.x("Multi input/output stream coders are not yet supported");
                        return vt0Var4;
                    }
                    byte[] bArr = agVar.a;
                    du0[] du0VarArr = (du0[]) du0.class.getEnumConstants();
                    int length = du0VarArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            vt0Var = vt0Var2;
                            du0Var = vt0Var;
                            break;
                        }
                        du0Var = du0VarArr[i6];
                        vt0Var = vt0Var2;
                        if (Arrays.equals(du0Var.d, bArr)) {
                            break;
                        }
                        i6++;
                        vt0Var2 = vt0Var;
                    }
                    if (lwVar.a != null) {
                        int i7 = 0;
                        while (true) {
                            ag[] agVarArr = lwVar.a;
                            if (i7 >= agVarArr.length) {
                                break;
                            }
                            if (agVarArr[i7] == agVar) {
                                j = lwVar.f[i7];
                                break;
                            }
                            i7++;
                        }
                    } else {
                        j = 0;
                    }
                    inputStreamA = fg.a(this.d, inputStreamA, j, agVar, this.j, this.l);
                    linkedList.addFirst(new eu0(du0Var, ((m) fg.a.get(du0Var)).b(agVar)));
                    vt0Var2 = vt0Var;
                }
                InputStream inputStreamL = inputStreamA;
                vt0Var3.getClass();
                LinkedList linkedList2 = new LinkedList();
                linkedList.forEach(new b8(i4, linkedList2));
                vt0Var3.s = Collections.unmodifiableList(linkedList2);
                if (lwVar.g) {
                    int i8 = vd.g;
                    ud udVar = new ud();
                    udVar.i = -1L;
                    udVar.h = new CRC32();
                    udVar.K(inputStreamL);
                    udVar.i = lwVar.b();
                    udVar.j = lwVar.h;
                    inputStreamL = udVar.L();
                }
                this.i = inputStreamL;
            } else if (i2 > 0) {
                List list = vt0VarArr[i].s;
                if (list != null) {
                    vt0Var3.getClass();
                    LinkedList linkedList3 = new LinkedList();
                    list.forEach(new b8(i4, linkedList3));
                    vt0Var3.s = Collections.unmodifiableList(linkedList3);
                } else {
                    vt0Var3.s = null;
                }
            }
            ab abVarH = bb.h();
            abVarH.K(this.i);
            abVarH.h = Math.max(-1L, vt0Var3.r);
            abVarH.i = false;
            FilterInputStream filterInputStreamL = abVarH.L();
            if (vt0Var3.p) {
                int i9 = vd.g;
                ud udVar2 = new ud();
                udVar2.i = -1L;
                udVar2.h = new CRC32();
                udVar2.g = new x(filterInputStreamL);
                udVar2.j = vt0Var3.q;
                filterInputStreamL = udVar2.L();
            }
            arrayList.add(filterInputStreamL);
        }
        return vt0Var3;
    }

    public final String toString() {
        return this.f.toString();
    }

    public final int z(int i, byte[] bArr) throws IOException {
        InputStream byteArrayInputStream;
        if (i == 0) {
            return 0;
        }
        if (this.f.g[this.g].r == 0) {
            byteArrayInputStream = new ByteArrayInputStream(a40.a);
        } else {
            ArrayList arrayList = this.k;
            if (arrayList.isEmpty()) {
                s7.q("No current 7z entry (call getNextEntry() first).");
                return 0;
            }
            while (arrayList.size() > 1) {
                InputStream inputStream = (InputStream) arrayList.remove(0);
                try {
                    r20.a(inputStream, Long.MAX_VALUE, new dv(17));
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            byteArrayInputStream = (InputStream) arrayList.get(0);
        }
        return byteArrayInputStream.read(bArr, 0, i);
    }
}
