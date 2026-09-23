package defpackage;

import android.app.UiModeManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.kiberportal.lite.MainActivity;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class nf0 implements n51 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final int[] e = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    public static final int[] f = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    public static final int[] g = {12052516, 1174424, 4087752, 38672185, 20040971, 21899680, 55468344, 20105554, 66708015, 9981791};
    public static final int[] h = {66430571, 45040722, 4842939, 15895846, 18981244, 46308410, 4697481, 8903007, 53646190, 12474675};
    public static final int[] i = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    public static final int[] j = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    public static final int[] k = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    public static final Object l = new Object();
    public static pa1[] m = null;
    public static pa1[] n = null;
    public static int[] o = null;
    public static final pt p;
    public static final pt q;
    public static final pt r;

    static {
        int i2 = 3;
        p = new pt("NULL", i2);
        q = new pt("UNINITIALIZED", i2);
        r = new pt("NO_THREAD_ELEMENTS", i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.fv0 B(defpackage.gv0 r20) {
        /*
            Method dump skipped, instructions count: 1034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf0.B(gv0):fv0");
    }

    public static bl C(zk zkVar, bl blVar) {
        blVar.getClass();
        return blVar == yt.d ? zkVar : (bl) blVar.h(zkVar, new wg(1));
    }

    public static void D(vx0 vx0Var, vx0 vx0Var2, vx0 vx0Var3, bl0 bl0Var) {
        int[] iArr = (int[]) vx0Var3.e;
        int[] iArr2 = (int[]) vx0Var3.f;
        int[] iArr3 = (int[]) bl0Var.d;
        int[] iArr4 = (int[]) bl0Var.e;
        jc1.b((int[]) vx0Var.f, (int[]) vx0Var.e, iArr2, iArr);
        jc1.b((int[]) vx0Var2.f, (int[]) vx0Var2.e, iArr4, iArr3);
        jc1.R(iArr, iArr3, iArr);
        jc1.R(iArr2, iArr4, iArr2);
        jc1.R((int[]) vx0Var.h, (int[]) vx0Var2.h, iArr3);
        jc1.R(iArr3, j, iArr3);
        int[] iArr5 = (int[]) vx0Var.g;
        jc1.a(iArr5, iArr5, iArr4);
        jc1.R(iArr4, (int[]) vx0Var2.g, iArr4);
        jc1.b(iArr2, iArr, iArr2, iArr);
        jc1.b(iArr4, iArr3, iArr4, iArr3);
        jc1.R(iArr, iArr2, (int[]) vx0Var3.h);
        jc1.R(iArr3, iArr4, (int[]) vx0Var3.g);
        jc1.R(iArr, iArr3, iArr);
        jc1.R(iArr2, iArr4, iArr2);
    }

    public static void E(yh yhVar, vx0 vx0Var) {
        jc1.l(0, 0, (int[]) yhVar.b, (int[]) vx0Var.e);
        jc1.l(0, 0, (int[]) yhVar.c, (int[]) vx0Var.f);
        jc1.l(0, 0, (int[]) yhVar.d, (int[]) vx0Var.g);
        jc1.R((int[]) yhVar.e, (int[]) yhVar.f, (int[]) vx0Var.h);
    }

    public static void F(yh yhVar) {
        int[] iArr = (int[]) yhVar.b;
        int[] iArr2 = (int[]) yhVar.c;
        int[] iArr3 = (int[]) yhVar.d;
        int[] iArr4 = (int[]) yhVar.e;
        int[] iArr5 = (int[]) yhVar.f;
        jc1.a(iArr, iArr2, iArr4);
        jc1.k0(iArr, iArr);
        jc1.k0(iArr2, iArr2);
        jc1.k0(iArr3, iArr3);
        jc1.a(iArr3, iArr3, iArr3);
        jc1.b(iArr, iArr2, iArr5, iArr2);
        jc1.k0(iArr4, iArr4);
        jc1.l0(iArr5, iArr4, iArr4);
        jc1.a(iArr3, iArr2, iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        int i11 = i4 + (i3 >> 26);
        int i12 = i6 + (i5 >> 26);
        int i13 = i9 + (i8 >> 26);
        int i14 = iArr[9] + (i10 >> 26);
        int i15 = (i5 & 67108863) + (i11 >> 25);
        int i16 = i7 + (i12 >> 25);
        int i17 = (i10 & 67108863) + (i13 >> 25);
        int i18 = ((i14 >> 25) * 38) + i2;
        int i19 = (i3 & 67108863) + (i18 >> 26);
        int i20 = (i8 & 67108863) + (i16 >> 26);
        iArr[0] = i18 & 67108863;
        iArr[1] = i19 & 67108863;
        iArr[2] = (i11 & 33554431) + (i19 >> 26);
        iArr[3] = i15 & 67108863;
        iArr[4] = (i12 & 33554431) + (i15 >> 26);
        iArr[5] = i16 & 67108863;
        iArr[6] = i20 & 67108863;
        iArr[7] = (i13 & 33554431) + (i20 >> 26);
        iArr[8] = i17 & 67108863;
        iArr[9] = (i14 & 33554431) + (i17 >> 26);
        jc1.R(iArr, iArr2, iArr3);
        jc1.R(iArr, iArr4, iArr);
        jc1.R(iArr2, iArr5, iArr2);
    }

    public static List G(List list, List list2) {
        if (list2.isEmpty() || list.isEmpty()) {
            return au.d;
        }
        HashSet hashSetK0 = ig.K0(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (hashSetK0.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void H(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b2 = (byte) (bArr2[31] & 127);
        bArr2[31] = b2;
        bArr2[31] = (byte) (b2 | 64);
    }

    public static final String I(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i2 = reader.read(cArr);
        while (i2 >= 0) {
            stringWriter.write(cArr, 0, i2);
            i2 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static final void J(bl blVar, Object obj) {
        if (obj == r) {
            return;
        }
        if (!(obj instanceof mz0)) {
            blVar.h(null, cl.j).getClass();
            s7.m();
            return;
        }
        xk[] xkVarArr = ((mz0) obj).b;
        int length = xkVarArr.length - 1;
        if (length < 0) {
            return;
        }
        xk xkVar = xkVarArr[length];
        throw null;
    }

    public static List K(List list, int i2) {
        if (list.size() > 1) {
            int size = (list.size() + (i2 % list.size())) % list.size();
            if (size != 0) {
                return ig.C0(list.subList(size, list.size()), list.subList(0, size));
            }
        }
        return list;
    }

    public static void L(byte[] bArr, yh yhVar) {
        char c2;
        int i2;
        int i3;
        int i4;
        synchronized (l) {
            try {
                int i5 = 8;
                int i6 = 4;
                int i7 = 1;
                int i8 = 0;
                if (o != null) {
                    i3 = 8;
                    i2 = 1;
                    c2 = ' ';
                } else {
                    vx0[] vx0VarArr = new vx0[96];
                    bl0 bl0Var = new bl0();
                    bl0Var.d = new int[10];
                    bl0Var.e = new int[10];
                    int[] iArr = new int[10];
                    int[] iArr2 = new int[10];
                    int[] iArr3 = e;
                    jc1.l(0, 0, iArr3, iArr);
                    c2 = ' ';
                    int[] iArr4 = f;
                    jc1.l(0, 0, iArr4, iArr2);
                    vx0 vx0Var = new vx0(4);
                    vx0VarArr[0] = vx0Var;
                    jc1.l(0, 0, iArr, (int[]) vx0Var.e);
                    jc1.l(0, 0, iArr2, (int[]) vx0Var.f);
                    jc1.V((int[]) vx0Var.g);
                    jc1.R(iArr, iArr2, (int[]) vx0Var.h);
                    vx0 vx0Var2 = new vx0(4);
                    vx0 vx0Var3 = vx0VarArr[0];
                    D(vx0Var3, vx0Var3, vx0Var2, bl0Var);
                    for (int i9 = 1; i9 < 16; i9++) {
                        vx0 vx0Var4 = vx0VarArr[i9 - 1];
                        vx0 vx0Var5 = new vx0(4);
                        vx0VarArr[i9] = vx0Var5;
                        D(vx0Var4, vx0Var2, vx0Var5, bl0Var);
                    }
                    int[] iArr5 = new int[10];
                    int[] iArr6 = new int[10];
                    jc1.l(0, 0, g, iArr5);
                    jc1.l(0, 0, h, iArr6);
                    vx0 vx0Var6 = new vx0(4);
                    vx0VarArr[16] = vx0Var6;
                    jc1.l(0, 0, iArr5, (int[]) vx0Var6.e);
                    jc1.l(0, 0, iArr6, (int[]) vx0Var6.f);
                    jc1.V((int[]) vx0Var6.g);
                    jc1.R(iArr5, iArr6, (int[]) vx0Var6.h);
                    vx0 vx0Var7 = new vx0(4);
                    vx0 vx0Var8 = vx0VarArr[16];
                    D(vx0Var8, vx0Var8, vx0Var7, bl0Var);
                    int i10 = 1;
                    for (int i11 = 16; i10 < i11; i11 = 16) {
                        int i12 = i11 + i10;
                        vx0 vx0Var9 = vx0VarArr[i10 + 15];
                        vx0 vx0Var10 = new vx0(4);
                        vx0VarArr[i12] = vx0Var10;
                        D(vx0Var9, vx0Var7, vx0Var10, bl0Var);
                        i10++;
                    }
                    yh yhVar2 = new yh(1);
                    jc1.l(0, 0, iArr3, (int[]) yhVar2.b);
                    jc1.l(0, 0, iArr4, (int[]) yhVar2.c);
                    jc1.V((int[]) yhVar2.d);
                    jc1.l(0, 0, (int[]) yhVar2.b, (int[]) yhVar2.e);
                    jc1.l(0, 0, (int[]) yhVar2.c, (int[]) yhVar2.f);
                    vx0[] vx0VarArr2 = new vx0[4];
                    for (int i13 = 0; i13 < 4; i13++) {
                        vx0VarArr2[i13] = new vx0(4);
                    }
                    vx0 vx0Var11 = new vx0(4);
                    int i14 = 0;
                    int i15 = 32;
                    while (i14 < i5) {
                        int i16 = i15 + 1;
                        vx0 vx0Var12 = new vx0(i6);
                        vx0VarArr[i15] = vx0Var12;
                        int i17 = i8;
                        while (i17 < i6) {
                            if (i17 == 0) {
                                E(yhVar2, vx0Var12);
                            } else {
                                E(yhVar2, vx0Var11);
                                D(vx0Var12, vx0Var11, vx0Var12, bl0Var);
                            }
                            F(yhVar2);
                            int i18 = i7;
                            E(yhVar2, vx0VarArr2[i17]);
                            if (i14 + i17 != 10) {
                                for (int i19 = i18; i19 < i5; i19++) {
                                    F(yhVar2);
                                }
                            }
                            i17++;
                            i7 = i18;
                        }
                        int i20 = i7;
                        int[] iArr7 = (int[]) vx0Var12.e;
                        for (int i21 = i8; i21 < 10; i21++) {
                            iArr7[i21] = -iArr7[i21];
                        }
                        int[] iArr8 = (int[]) vx0Var12.h;
                        for (int i22 = i8; i22 < 10; i22++) {
                            iArr8[i22] = -iArr8[i22];
                        }
                        int i23 = i8;
                        i15 = i16;
                        while (i23 < 3) {
                            int i24 = i20 << i23;
                            int i25 = i8;
                            while (i25 < i24) {
                                vx0 vx0Var13 = new vx0(i6);
                                vx0VarArr[i15] = vx0Var13;
                                D(vx0VarArr[i15 - i24], vx0VarArr2[i23], vx0Var13, bl0Var);
                                i25++;
                                i15++;
                                i6 = 4;
                            }
                            i23++;
                            i6 = 4;
                            i8 = 0;
                        }
                        i14++;
                        i7 = i20;
                        i5 = 8;
                        i6 = 4;
                        i8 = 0;
                    }
                    i2 = i7;
                    u(vx0VarArr);
                    int i26 = 16;
                    m = new pa1[16];
                    int i27 = 0;
                    while (i27 < i26) {
                        vx0 vx0Var14 = vx0VarArr[i27];
                        pa1[] pa1VarArr = m;
                        pa1 pa1Var = new pa1();
                        pa1VarArr[i27] = pa1Var;
                        int[] iArr9 = (int[]) vx0Var14.e;
                        jc1.R(iArr9, (int[]) vx0Var14.g, iArr9);
                        int[] iArr10 = (int[]) vx0Var14.f;
                        jc1.R(iArr10, (int[]) vx0Var14.g, iArr10);
                        jc1.b((int[]) vx0Var14.f, (int[]) vx0Var14.e, (int[]) pa1Var.c, (int[]) pa1Var.b);
                        jc1.R((int[]) vx0Var14.e, (int[]) vx0Var14.f, (int[]) pa1Var.d);
                        int[] iArr11 = (int[]) pa1Var.d;
                        jc1.R(iArr11, k, iArr11);
                        jc1.S((int[]) pa1Var.b);
                        jc1.S((int[]) pa1Var.c);
                        jc1.S((int[]) pa1Var.d);
                        i27++;
                        i26 = 16;
                    }
                    n = new pa1[i26];
                    int i28 = 0;
                    while (i28 < i26) {
                        vx0 vx0Var15 = vx0VarArr[i26 + i28];
                        pa1[] pa1VarArr2 = n;
                        pa1 pa1Var2 = new pa1();
                        pa1VarArr2[i28] = pa1Var2;
                        int[] iArr12 = (int[]) vx0Var15.e;
                        jc1.R(iArr12, (int[]) vx0Var15.g, iArr12);
                        int[] iArr13 = (int[]) vx0Var15.f;
                        jc1.R(iArr13, (int[]) vx0Var15.g, iArr13);
                        jc1.b((int[]) vx0Var15.f, (int[]) vx0Var15.e, (int[]) pa1Var2.c, (int[]) pa1Var2.b);
                        jc1.R((int[]) vx0Var15.e, (int[]) vx0Var15.f, (int[]) pa1Var2.d);
                        int[] iArr14 = (int[]) pa1Var2.d;
                        jc1.R(iArr14, k, iArr14);
                        jc1.S((int[]) pa1Var2.b);
                        jc1.S((int[]) pa1Var2.c);
                        jc1.S((int[]) pa1Var2.d);
                        i28++;
                        i26 = 16;
                    }
                    o = new int[1920];
                    int[] iArr15 = new int[10];
                    int[] iArr16 = new int[10];
                    int[] iArr17 = new int[10];
                    int i29 = 0;
                    for (int i30 = 32; i30 < 96; i30++) {
                        vx0 vx0Var16 = vx0VarArr[i30];
                        int[] iArr18 = (int[]) vx0Var16.e;
                        jc1.R(iArr18, (int[]) vx0Var16.g, iArr18);
                        int[] iArr19 = (int[]) vx0Var16.f;
                        jc1.R(iArr19, (int[]) vx0Var16.g, iArr19);
                        jc1.b((int[]) vx0Var16.f, (int[]) vx0Var16.e, iArr16, iArr15);
                        jc1.R((int[]) vx0Var16.e, (int[]) vx0Var16.f, iArr17);
                        jc1.R(iArr17, k, iArr17);
                        jc1.S(iArr15);
                        jc1.S(iArr16);
                        jc1.S(iArr17);
                        jc1.l(0, i29, iArr15, o);
                        jc1.l(0, i29 + 10, iArr16, o);
                        jc1.l(0, i29 + 20, iArr17, o);
                        i29 += 30;
                    }
                    i3 = 8;
                }
            } finally {
            }
        }
        int[] iArr20 = new int[i3];
        int i31 = 0;
        while (i31 < i3) {
            int i32 = i31 * 4;
            iArr20[i31] = (bArr[i32] & 255) | ((bArr[i32 + 1] & 255) << i3) | ((bArr[i32 + 2] & 255) << 16) | (bArr[i32 + 3] << 24);
            i31++;
            i3 = 8;
        }
        int i33 = ~iArr20[0];
        int[] iArr21 = z30.f;
        long j2 = (-(i33 & 1)) & 4294967295L;
        long j3 = 0;
        for (int i34 = 0; i34 < 8; i34++) {
            long j4 = (iArr20[i34] & 4294967295L) + (iArr21[i34] & j2) + j3;
            iArr20[i34] = (int) j4;
            j3 = j4 >>> c2;
        }
        int i35 = i2;
        int i36 = 8;
        while (true) {
            i36--;
            if (i36 < 0) {
                break;
            }
            int i37 = iArr20[i36];
            iArr20[i36] = (i35 << 31) | (i37 >>> 1);
            i35 = i37;
        }
        int i38 = 0;
        while (true) {
            i4 = 7;
            if (i38 >= 8) {
                break;
            }
            iArr20[i38] = jc1.d(jc1.d(jc1.d(jc1.d(iArr20[i38], 11141290, 7), 52428, 14), 15728880, 4), 65280, 8);
            i38++;
        }
        int[] iArr22 = new int[10];
        int[] iArr23 = new int[10];
        int[] iArr24 = new int[10];
        int[] iArr25 = new int[10];
        int[] iArr26 = (int[]) yhVar.b;
        for (int i39 = 0; i39 < 10; i39++) {
            iArr26[i39] = 0;
        }
        jc1.V((int[]) yhVar.c);
        jc1.V((int[]) yhVar.d);
        int[] iArr27 = (int[]) yhVar.e;
        for (int i40 = 0; i40 < 10; i40++) {
            iArr27[i40] = 0;
        }
        jc1.V((int[]) yhVar.f);
        int i41 = 28;
        int i42 = 0;
        while (true) {
            int i43 = i42;
            int i44 = 0;
            while (i44 < 8) {
                int i45 = iArr20[i44] >>> i41;
                int i46 = (i45 >>> 3) & 1;
                int i47 = (i45 ^ (-i46)) & i4;
                int i48 = i44 * 240;
                for (int i49 = 0; i49 < 8; i49++) {
                    int i50 = ((i49 ^ i47) - 1) >> 31;
                    jc1.f(i50, i48, o, iArr22);
                    jc1.f(i50, i48 + 10, o, iArr23);
                    jc1.f(i50, i48 + 20, o, iArr24);
                    i48 += 30;
                }
                int i51 = i43 ^ i46;
                jc1.g((int[]) yhVar.b, i51);
                jc1.g((int[]) yhVar.e, i51);
                int[] iArr28 = (int[]) yhVar.b;
                int[] iArr29 = (int[]) yhVar.c;
                int[] iArr30 = (int[]) yhVar.e;
                int[] iArr31 = (int[]) yhVar.f;
                jc1.b(iArr29, iArr28, iArr29, iArr28);
                jc1.R(iArr28, iArr22, iArr28);
                jc1.R(iArr29, iArr23, iArr29);
                jc1.R(iArr30, iArr31, iArr25);
                jc1.R(iArr25, iArr24, iArr25);
                jc1.b(iArr29, iArr28, iArr31, iArr30);
                int[] iArr32 = (int[]) yhVar.d;
                jc1.b(iArr32, iArr25, iArr29, iArr28);
                jc1.R(iArr28, iArr29, iArr32);
                jc1.R(iArr28, iArr30, (int[]) yhVar.b);
                jc1.R(iArr29, iArr31, iArr29);
                i44++;
                i43 = i46;
                i4 = 7;
            }
            i41 -= 4;
            if (i41 < 0) {
                jc1.g((int[]) yhVar.b, i43);
                jc1.g((int[]) yhVar.e, i43);
                return;
            } else {
                F(yhVar);
                i42 = i43;
                i4 = 7;
            }
        }
    }

    public static final Object O(bl blVar) {
        Object objH = blVar.h(0, cl.i);
        objH.getClass();
        return objH;
    }

    public static void P(int i2, int[] iArr, int[] iArr2, int[] iArr3, int i3, int[] iArr4) {
        int i4 = i2;
        int i5 = iArr3[0];
        int i6 = iArr3[1];
        int i7 = iArr3[2];
        int i8 = iArr3[3];
        int i9 = i4 - 1;
        int i10 = iArr[i9] >> 31;
        int i11 = iArr2[i9] >> 31;
        int i12 = (i5 & i10) + (i6 & i11);
        int i13 = (i10 & i7) + (i11 & i8);
        int i14 = iArr4[0];
        long j2 = i5;
        long j3 = iArr[0];
        long j4 = i6;
        long j5 = iArr2[0];
        long j6 = (j4 * j5) + (j2 * j3);
        long j7 = i7;
        long j8 = i8;
        long j9 = (j8 * j5) + (j3 * j7);
        int i15 = i12 - (((((int) j6) * i3) + i12) & 1073741823);
        long j10 = i14;
        long j11 = i15;
        long j12 = (j10 * j11) + j6;
        long j13 = i13 - (((((int) j9) * i3) + i13) & 1073741823);
        long j14 = (j10 * j13) + j9;
        long j15 = j12 >> 30;
        int i16 = 1;
        long j16 = j14 >> 30;
        while (i16 < i4) {
            int i17 = iArr4[i16];
            long j17 = j13;
            long j18 = j7;
            long j19 = iArr[i16];
            long j20 = iArr2[i16];
            long j21 = j4 * j20;
            long j22 = i17;
            long j23 = (j22 * j11) + j21 + (j2 * j19) + j15;
            long j24 = (j22 * j17) + (j20 * j8) + (j18 * j19) + j16;
            int i18 = i16 - 1;
            iArr[i18] = ((int) j23) & 1073741823;
            j15 = j23 >> 30;
            iArr2[i18] = ((int) j24) & 1073741823;
            j16 = j24 >> 30;
            i16++;
            i4 = i2;
            j13 = j17;
            j7 = j18;
        }
        iArr[i9] = (int) j15;
        iArr2[i9] = (int) j16;
    }

    public static void Q(int i2, int[] iArr, int[] iArr2, int[] iArr3) {
        int i3 = iArr3[0];
        boolean z = true;
        int i4 = iArr3[1];
        int i5 = iArr3[2];
        int i6 = iArr3[3];
        long j2 = i3;
        long j3 = iArr[0];
        long j4 = i4;
        long j5 = iArr2[0];
        long j6 = (j4 * j5) + (j2 * j3);
        long j7 = i5;
        long j8 = i6;
        long j9 = (j5 * j8) + (j3 * j7);
        char c2 = 30;
        long j10 = j6 >> 30;
        long j11 = j9 >> 30;
        int i7 = 1;
        while (true) {
            boolean z2 = z;
            if (i7 >= i2) {
                int i8 = i2 - 1;
                iArr[i8] = (int) j10;
                iArr2[i8] = (int) j11;
                return;
            }
            char c3 = c2;
            long j12 = j7;
            long j13 = iArr[i7];
            long j14 = j2 * j13;
            long j15 = iArr2[i7];
            long j16 = (j4 * j15) + j14 + j10;
            long j17 = (j15 * j8) + (j12 * j13) + j11;
            int i9 = i7 - 1;
            iArr[i9] = ((int) j16) & 1073741823;
            j10 = j16 >> c3;
            iArr2[i9] = ((int) j17) & 1073741823;
            j11 = j17 >> c3;
            i7++;
            c2 = c3;
            z = z2;
            j7 = j12;
        }
    }

    public static final Object R(bl blVar, Object obj) {
        if (obj == null) {
            obj = O(blVar);
        }
        if (obj == 0) {
            return r;
        }
        if (obj instanceof Integer) {
            return blVar.h(new mz0(((Number) obj).intValue(), blVar), cl.k);
        }
        s7.m();
        return null;
    }

    public static float S() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static int d(int i2, int[] iArr, int[] iArr2) {
        int i3 = i2 - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = iArr[i5] + iArr2[i5] + i4;
            iArr[i5] = 1073741823 & i6;
            i4 = i6 >> 30;
        }
        int i7 = iArr[i3] + iArr2[i3] + i4;
        iArr[i3] = i7;
        return i7 >> 30;
    }

    public static u8 e() throws InterruptedException {
        u8 u8Var = u8.l;
        u8Var.getClass();
        u8 u8Var2 = u8Var.f;
        if (u8Var2 == null) {
            long jNanoTime = System.nanoTime();
            u8.i.await(u8.j, TimeUnit.MILLISECONDS);
            u8 u8Var3 = u8.l;
            u8Var3.getClass();
            if (u8Var3.f != null || System.nanoTime() - jNanoTime < u8.k) {
                return null;
            }
            return u8.l;
        }
        long jNanoTime2 = u8Var2.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            u8.i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        u8 u8Var4 = u8.l;
        u8Var4.getClass();
        u8Var4.f = u8Var2.f;
        u8Var2.f = null;
        return u8Var2;
    }

    public static void f(long j2, hb hbVar, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            s7.h("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((rb) arrayList4.get(i9)).b() < i8) {
                s7.h("Failed requirement.");
                return;
            }
        }
        rb rbVar = (rb) arrayList.get(i3);
        rb rbVar2 = (rb) arrayList4.get(i4 - 1);
        if (i8 == rbVar.b()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            rb rbVar3 = (rb) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            rbVar = rbVar3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (rbVar.e(i8) == rbVar2.e(i8)) {
            int iMin = Math.min(rbVar.b(), rbVar2.b());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && rbVar.e(i12) == rbVar2.e(i12); i12++) {
                i11++;
            }
            long j4 = (hbVar.e / 4) + j2 + 2 + i11 + 1;
            hbVar.G(-i11);
            hbVar.G(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                hbVar.G(rbVar.e(i8) & 255);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((rb) arrayList4.get(i5)).b()) {
                    hbVar.G(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    s7.q("Check failed.");
                    return;
                }
            }
            hb hbVar2 = new hb();
            hbVar.G(((int) ((hbVar2.e / 4) + j4)) * (-1));
            f(j4, hbVar2, i13, arrayList4, i5, i4, arrayList5);
            hbVar.D(hbVar2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((rb) arrayList4.get(i15 - 1)).e(i8) != ((rb) arrayList4.get(i15)).e(i8)) {
                i14++;
            }
        }
        long j5 = (hbVar.e / 4) + j2 + 2 + (i14 * 2);
        hbVar.G(i14);
        hbVar.G(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int iE = ((rb) arrayList4.get(i16)).e(i8);
            if (i16 == i5 || iE != ((rb) arrayList4.get(i16 - 1)).e(i8)) {
                hbVar.G(iE & 255);
            }
        }
        hb hbVar3 = new hb();
        int i17 = i5;
        while (i17 < i4) {
            byte bE = ((rb) arrayList4.get(i17)).e(i8);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i4) {
                    i19 = i4;
                    break;
                } else if (bE != ((rb) arrayList4.get(i19)).e(i8)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i8 + 1 == ((rb) arrayList4.get(i17)).b()) {
                hbVar.G(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
            } else {
                hbVar.G(((int) ((hbVar3.e / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
                f(j3, hbVar3, i8 + 1, arrayList, i17, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i17 = i7;
            arrayList5 = arrayList3;
        }
        hbVar.D(hbVar3);
    }

    public static final void h(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                wa.b(th, th2);
            }
        }
    }

    public static void i(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        long j2 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            while (i3 < Math.min(32, i2)) {
                j2 |= iArr[i4] << i3;
                i3 += 30;
                i4++;
            }
            iArr2[i5] = (int) j2;
            j2 >>>= 32;
            i3 -= 32;
            i2 -= 32;
            i5++;
        }
    }

    public static final Object j(long j2, mx0 mx0Var) {
        if (j2 > 0) {
            mc mcVar = new mc(1, wa.k(mx0Var));
            mcVar.r();
            if (j2 < Long.MAX_VALUE) {
                zk zkVarL = mcVar.h.l(vs.d);
                ao aoVar = zkVarL instanceof ao ? (ao) zkVarL : null;
                if (aoVar == null) {
                    aoVar = dn.a;
                }
                aoVar.e(j2, mcVar);
            }
            Object objQ = mcVar.q();
            if (objQ == kl.d) {
                return objQ;
            }
        }
        return r21.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r1.i(r10, r0) == r5) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0050, B:28:0x0065, B:30:0x006d, B:20:0x0045, B:23:0x004c), top: B:47:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007f -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(defpackage.aw r7, defpackage.jd r8, boolean r9, defpackage.pk r10) {
        /*
            boolean r0 = r10 instanceof defpackage.cw
            if (r0 == 0) goto L13
            r0 = r10
            cw r0 = (defpackage.cw) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            cw r0 = new cw
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.k
            int r1 = r0.l
            r2 = 0
            r3 = 2
            r4 = 1
            kl r5 = defpackage.kl.d
            if (r1 == 0) goto L49
            if (r1 == r4) goto L3d
            if (r1 != r3) goto L37
            boolean r9 = r0.j
            ib r7 = r0.i
            jd r8 = r0.h
            aw r1 = r0.g
            defpackage.z11.R(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L50
        L35:
            r7 = move-exception
            goto L8a
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.s7.q(r7)
            return r2
        L3d:
            boolean r9 = r0.j
            ib r7 = r0.i
            jd r8 = r0.h
            aw r1 = r0.g
            defpackage.z11.R(r10)     // Catch: java.lang.Throwable -> L35
            goto L65
        L49:
            defpackage.z11.R(r10)
            ib r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L50:
            r0.g = r7     // Catch: java.lang.Throwable -> L35
            r0.h = r8     // Catch: java.lang.Throwable -> L35
            r0.i = r10     // Catch: java.lang.Throwable -> L35
            r0.j = r9     // Catch: java.lang.Throwable -> L35
            r0.l = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L61
            goto L81
        L61:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L65:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L82
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.g = r1     // Catch: java.lang.Throwable -> L35
            r0.h = r8     // Catch: java.lang.Throwable -> L35
            r0.i = r7     // Catch: java.lang.Throwable -> L35
            r0.j = r9     // Catch: java.lang.Throwable -> L35
            r0.l = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.i(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L81:
            return r5
        L82:
            if (r9 == 0) goto L87
            r8.i(r2)
        L87:
            r21 r7 = defpackage.r21.a
            return r7
        L8a:
            throw r7     // Catch: java.lang.Throwable -> L8b
        L8b:
            r10 = move-exception
            if (r9 == 0) goto La4
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L95
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L95:
            if (r2 != 0) goto La1
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r2.<init>(r9)
            r2.initCause(r7)
        La1:
            r8.i(r2)
        La4:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf0.k(aw, jd, boolean, pk):java.lang.Object");
    }

    public static void l(int i2, int[] iArr, int[] iArr2) {
        int i3 = 0;
        long j2 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i3 < Math.min(30, i2)) {
                j2 |= (iArr[i4] & 4294967295L) << i3;
                i3 += 32;
                i4++;
            }
            iArr2[i5] = ((int) j2) & 1073741823;
            j2 >>>= 30;
            i3 -= 30;
            i2 -= 30;
            i5++;
        }
    }

    public static int m(int i2, int i3, int[] iArr) {
        int i4 = i3 ^ iArr[0];
        for (int i5 = 1; i5 < i2; i5++) {
            i4 |= iArr[i5];
        }
        return (((i4 >>> 1) | (i4 & 1)) - 1) >> 31;
    }

    public static final void n(BufferedReader bufferedReader, cz czVar) throws IOException {
        try {
            Iterator it = new oi(new p8(3, bufferedReader)).iterator();
            while (it.hasNext()) {
                czVar.h(it.next());
            }
            bufferedReader.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                h(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static Set o() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class p(ie ieVar) {
        ieVar.getClass();
        Class clsA = ieVar.a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static final mc q(ok okVar) {
        mc mcVar;
        mc mcVar2;
        if (!(okVar instanceof tp)) {
            return new mc(1, okVar);
        }
        tp tpVar = (tp) okVar;
        pt ptVar = z30.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tp.k;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(tpVar);
            mcVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(tpVar, ptVar);
                mcVar2 = null;
                break;
            }
            if (obj instanceof mc) {
                while (!atomicReferenceFieldUpdater.compareAndSet(tpVar, obj, ptVar)) {
                    if (atomicReferenceFieldUpdater.get(tpVar) != obj) {
                        break;
                    }
                }
                mcVar2 = (mc) obj;
                break loop0;
            }
            if (obj != ptVar && !(obj instanceof Throwable)) {
                s7.t(obj, "Inconsistent state ");
                return null;
            }
        }
        if (mcVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = mc.j;
            Object obj2 = atomicReferenceFieldUpdater2.get(mcVar2);
            if (!(obj2 instanceof ah) || ((ah) obj2).d == null) {
                mc.i.set(mcVar2, 536870911);
                atomicReferenceFieldUpdater2.set(mcVar2, d2.d);
                mcVar = mcVar2;
            } else {
                mcVar2.o();
            }
            if (mcVar != null) {
                return mcVar;
            }
        }
        return new mc(2, okVar);
    }

    public static final int r(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                if (i5 < 0) {
                    i5 += i4;
                }
                int i6 = i2 % i4;
                if (i6 < 0) {
                    i6 += i4;
                }
                int i7 = (i5 - i6) % i4;
                if (i7 < 0) {
                    i7 += i4;
                }
                return i3 - i7;
            }
        } else {
            if (i4 >= 0) {
                s7.h("Step is zero.");
                return 0;
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i3 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i11 + i3;
            }
        }
        return i3;
    }

    public static void s(MainActivity mainActivity, View... viewArr) {
        UiModeManager uiModeManager = (UiModeManager) kk.b(mainActivity, UiModeManager.class);
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return;
        }
        for (View view : viewArr) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(false);
            if (Build.VERSION.SDK_INT >= 26) {
                view.setDefaultFocusHighlightEnabled(false);
            }
            view.setOnFocusChangeListener(new w11());
        }
    }

    public static int t(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return rg.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void u(defpackage.vx0[] r31) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf0.u(vx0[]):void");
    }

    public static int v(int i2, int i3, int i4) throws IOException {
        if ((i3 & 8) != 0) {
            i2--;
        }
        if (i4 <= i2) {
            return i2 - i4;
        }
        s7.x(c40.j(i4, i2, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    public static float w(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static int x(int[] iArr, int i2) {
        int i3 = i2 - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i4 - iArr[i5];
            iArr[i5] = 1073741823 & i6;
            i4 = i6 >> 30;
        }
        int i7 = i4 - iArr[i3];
        iArr[i3] = i7;
        return i7 >> 30;
    }

    public static String y(String str) {
        if (str == null) {
            str = "";
        }
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        String strM0 = pw0.M0(pw0.H0(pw0.H0(pw0.H0(pw0.H0(pw0.x0(pw0.x0(lowerCase, "https://"), "http://"), '/'), '?'), '#'), ':'), '.');
        if (strM0.length() != 0 && strM0.length() <= 253 && pw0.m0(strM0, '.') && !pw0.l0(strM0, "..", false) && !xw0.j0(strM0, "-", false) && !xw0.c0(strM0, "-", false)) {
            Pattern patternCompile = Pattern.compile("^[a-z0-9.-]+$");
            patternCompile.getClass();
            if (patternCompile.matcher(strM0).matches()) {
                Pattern patternCompile2 = Pattern.compile("^[0-9.]+$");
                patternCompile2.getClass();
                if (!patternCompile2.matcher(strM0).matches()) {
                    return strM0;
                }
            }
        }
        return "";
    }

    public abstract void A(Typeface typeface);

    public abstract void N(boolean z);

    public void g(int i2) {
        new Handler(Looper.getMainLooper()).post(new gq0(i2, 0, this));
    }

    public abstract void z(int i2);

    @Override // defpackage.n51
    public void b() {
    }

    @Override // defpackage.n51
    public void c() {
    }

    public void M(boolean z) {
    }
}
