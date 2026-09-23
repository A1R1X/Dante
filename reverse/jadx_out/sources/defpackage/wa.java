package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.VlessSubscriptionWorker;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class wa {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final c4 g = new c4(11);
    public static final pt h = new pt("CONDITION_FALSE", 3);
    public static final int[] i = {619, 720, 127, 481, 931, 816, 813, 233, 566, 247, 985, 724, 205, 454, 863, 491, 741, 242, 949, 214, 733, 859, 335, 708, 621, 574, 73, 654, 730, 472, 419, 436, 278, 496, 867, 210, 399, 680, 480, 51, 878, 465, 811, 169, 869, 675, 611, 697, 867, 561, 862, 687, 507, 283, 482, 129, 807, 591, 733, 623, 150, 238, 59, 379, 684, 877, 625, 169, 643, 105, 170, 607, 520, 932, 727, 476, 693, 425, 174, 647, 73, 122, 335, 530, 442, 853, 695, 249, 445, 515, 909, 545, 703, 919, 874, 474, 882, 500, 594, 612, 641, 801, 220, 162, 819, 984, 589, 513, 495, 799, 161, 604, 958, 533, 221, 400, 386, 867, 600, 782, 382, 596, 414, 171, 516, 375, 682, 485, 911, 276, 98, 553, 163, 354, 666, 933, 424, 341, 533, 870, 227, 730, 475, 186, 263, 647, 537, 686, 600, 224, 469, 68, 770, 919, 190, 373, 294, 822, 808, 206, 184, 943, 795, 384, 383, 461, 404, 758, 839, 887, 715, 67, 618, 276, 204, 918, 873, 777, 604, 560, 951, 160, 578, 722, 79, 804, 96, 409, 713, 940, 652, 934, 970, 447, 318, 353, 859, 672, 112, 785, 645, 863, 803, 350, 139, 93, 354, 99, 820, 908, 609, 772, 154, 274, 580, 184, 79, 626, 630, 742, 653, 282, 762, 623, 680, 81, 927, 626, 789, 125, 411, 521, 938, 300, 821, 78, 343, 175, 128, 250, 170, 774, 972, 275, 999, 639, 495, 78, 352, 126, 857, 956, 358, 619, 580, 124, 737, 594, 701, 612, 669, 112, 134, 694, 363, 992, 809, 743, 168, 974, 944, 375, 748, 52, 600, 747, 642, 182, 862, 81, 344, 805, 988, 739, 511, 655, 814, 334, 249, 515, 897, 955, 664, 981, 649, 113, 974, 459, 893, 228, 433, 837, 553, 268, 926, 240, 102, 654, 459, 51, 686, 754, 806, 760, 493, 403, 415, 394, 687, 700, 946, 670, 656, 610, 738, 392, 760, 799, 887, 653, 978, 321, 576, 617, 626, 502, 894, 679, 243, 440, 680, 879, 194, 572, 640, 724, 926, 56, 204, 700, 707, 151, 457, 449, 797, 195, 791, 558, 945, 679, 297, 59, 87, 824, 713, 663, 412, 693, 342, 606, 134, 108, 571, 364, 631, 212, 174, 643, 304, 329, 343, 97, 430, 751, 497, 314, 983, 374, 822, 928, 140, 206, 73, 263, 980, 736, 876, 478, 430, 305, 170, 514, 364, 692, 829, 82, 855, 953, 676, 246, 369, 970, 294, 750, 807, 827, 150, 790, 288, 923, 804, 378, 215, 828, 592, 281, 565, 555, 710, 82, 896, 831, 547, 261, 524, 462, 293, 465, 502, 56, 661, 821, 976, 991, 658, 869, 905, 758, 745, 193, 768, 550, 608, 933, 378, 286, 215, 979, 792, 961, 61, 688, 793, 644, 986, 403, 106, 366, 905, 644, 372, 567, 466, 434, 645, 210, 389, 550, 919, 135, 780, 773, 635, 389, 707, 100, 626, 958, 165, 504, 920, 176, 193, 713, 857, 265, 203, 50, 668, 108, 645, 990, 626, 197, 510, 357, 358, 850, 858, 364, 936, 638};

    public static final Object A(bl blVar, Object obj, Object obj2, gz gzVar, ok okVar) {
        Object objR = nf0.R(blVar, obj2);
        try {
            uv0 uv0Var = new uv0(okVar, blVar);
            z11.c(2, gzVar);
            Object objG = gzVar.g(obj, uv0Var);
            nf0.J(blVar, objR);
            if (objG == kl.d) {
                okVar.getClass();
            }
            return objG;
        } catch (Throwable th) {
            nf0.J(blVar, objR);
            throw th;
        }
    }

    public static final ExecutorService a(boolean z) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new bi(z));
        executorServiceNewFixedThreadPool.getClass();
        return executorServiceNewFixedThreadPool;
    }

    public static void b(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = n40.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = dh0.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final String c(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final void d(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static a40 e(int i2) {
        return i2 != 0 ? i2 != 1 ? new wq0() : new dm() : new wq0();
    }

    public static n81 f(sj sjVar, int i2, ArrayList arrayList, n81 n81Var) {
        int i3;
        int i4 = i2 == 0 ? sjVar.n0 : sjVar.o0;
        if (i4 != -1 && (n81Var == null || i4 != n81Var.b)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                n81 n81Var2 = (n81) arrayList.get(i5);
                if (n81Var2.b == i4) {
                    if (n81Var != null) {
                        n81Var.c(i2, n81Var2);
                        arrayList.remove(n81Var);
                    }
                    n81Var = n81Var2;
                } else {
                    i5++;
                }
            }
        } else if (i4 != -1) {
            return n81Var;
        }
        if (n81Var == null) {
            if (sjVar instanceof v00) {
                v00 v00Var = (v00) sjVar;
                int i6 = 0;
                while (true) {
                    if (i6 >= v00Var.r0) {
                        i3 = -1;
                        break;
                    }
                    sj sjVar2 = v00Var.q0[i6];
                    if ((i2 == 0 && (i3 = sjVar2.n0) != -1) || (i2 == 1 && (i3 = sjVar2.o0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        n81 n81Var3 = (n81) arrayList.get(i7);
                        if (n81Var3.b == i3) {
                            n81Var = n81Var3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (n81Var == null) {
                n81Var = new n81();
                n81Var.a = new ArrayList();
                n81Var.d = null;
                n81Var.e = -1;
                int i8 = n81.f;
                n81.f = i8 + 1;
                n81Var.b = i8;
                n81Var.c = i2;
            }
            arrayList.add(n81Var);
        }
        ArrayList arrayList2 = n81Var.a;
        if (arrayList2.contains(sjVar)) {
            return n81Var;
        }
        arrayList2.add(sjVar);
        if (sjVar instanceof h00) {
            h00 h00Var = (h00) sjVar;
            h00Var.t0.c(h00Var.u0 == 0 ? 1 : 0, n81Var, arrayList);
        }
        int i9 = n81Var.b;
        if (i2 == 0) {
            sjVar.n0 = i9;
            sjVar.I.c(i2, n81Var, arrayList);
            sjVar.K.c(i2, n81Var, arrayList);
        } else {
            sjVar.o0 = i9;
            sjVar.J.c(i2, n81Var, arrayList);
            sjVar.M.c(i2, n81Var, arrayList);
            sjVar.L.c(i2, n81Var, arrayList);
        }
        sjVar.P.c(i2, n81Var, arrayList);
        return n81Var;
    }

    public static ColorStateList g(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !q0.s(drawable)) {
            return null;
        }
        return q0.e(drawable).getColorStateList();
    }

    public static final int h(Cursor cursor, String str) {
        String strV;
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    columnNames.getClass();
                    String strConcat = ".".concat(str);
                    String str2 = "." + str + '`';
                    int length = columnNames.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < length) {
                        String str3 = columnNames[i3];
                        int i4 = i2 + 1;
                        if (str3.length() >= str.length() + 2 && (xw0.c0(str3, strConcat, false) || (str3.charAt(0) == '`' && xw0.c0(str3, str2, false)))) {
                            columnIndex = i2;
                            break;
                        }
                        i3++;
                        i2 = i4;
                    }
                    columnIndex = -1;
                } else {
                    columnIndex = -1;
                }
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            columnNames2.getClass();
            strV = o8.V(columnNames2, null, 63);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            strV = "unknown";
        }
        s7.l("column '", str, "' does not exist. Available columns: ", strV);
        return 0;
    }

    public static Drawable i(Context context, int i2) {
        return bq0.b().c(context, i2);
    }

    public static int j(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static ok k(ok okVar) {
        okVar.getClass();
        pk pkVar = okVar instanceof pk ? (pk) okVar : null;
        if (pkVar == null || (okVar = pkVar.f) != null) {
            return okVar;
        }
        fl flVar = (fl) pkVar.e().l(vs.d);
        ok tpVar = flVar != null ? new tp(flVar, pkVar) : pkVar;
        pkVar.f = tpVar;
        return tpVar;
    }

    public static final boolean l(AssertionError assertionError) {
        Logger logger = ue0.a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? pw0.l0(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(String str, String str2) {
        return xw0.d0(str != null ? pw0.L0(str).toString() : null, pw0.L0(str2).toString());
    }

    public static boolean n(String str) {
        str.getClass();
        Set set = PortalVpnService.c2;
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        return set.contains(lowerCase);
    }

    public static ec o(final bl blVar, final gz gzVar) {
        blVar.getClass();
        final int i2 = 1;
        return z30.w(new cc() { // from class: j70
            @Override // defpackage.cc
            public final Object a(bc bcVar) {
                vs vsVar = vs.h;
                bl blVar2 = blVar;
                e2 e2Var = new e2(11, (d50) blVar2.l(vsVar));
                xp0 xp0Var = bcVar.c;
                if (xp0Var != null) {
                    xp0Var.a(e2Var, kp.d);
                }
                return c.C(c.c(blVar2), null, i2, new b4(gzVar, bcVar, null, 3), 1);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.m01 p(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa.p(java.lang.String):m01");
    }

    public static final List q(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        w60 w60VarG = sn0.g();
        while (cursor.moveToNext()) {
            int i2 = cursor.getInt(columnIndex);
            int i3 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            string.getClass();
            String string2 = cursor.getString(columnIndex4);
            string2.getClass();
            w60VarG.add(new dy0(i2, i3, string, string2));
        }
        return ig.F0(sn0.d(w60VarG));
    }

    public static final ey0 r(jy jyVar, String str, boolean z) throws IOException {
        Cursor cursorC = jyVar.C(new pt(gg0.s("PRAGMA index_xinfo(`", str, "`)"), 2));
        try {
            int columnIndex = cursorC.getColumnIndex("seqno");
            int columnIndex2 = cursorC.getColumnIndex("cid");
            int columnIndex3 = cursorC.getColumnIndex("name");
            int columnIndex4 = cursorC.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorC.moveToNext()) {
                    if (cursorC.getInt(columnIndex2) >= 0) {
                        int i2 = cursorC.getInt(columnIndex);
                        String string = cursorC.getString(columnIndex3);
                        String str2 = cursorC.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i2);
                        string.getClass();
                        treeMap.put(numValueOf, string);
                        treeMap2.put(Integer.valueOf(i2), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                collectionValues.getClass();
                List listM0 = ig.M0(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                collectionValues2.getClass();
                ey0 ey0Var = new ey0(str, z, listM0, ig.M0(collectionValues2));
                cursorC.close();
                return ey0Var;
            }
            cursorC.close();
            return null;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0520 A[PHI: r10
      0x0520: PHI (r10v7 java.lang.Integer) = (r10v2 java.lang.Integer), (r10v4 java.lang.Integer) binds: [B:257:0x051e, B:264:0x0532] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0530  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.c s(android.content.Context r34, java.lang.String r35, boolean r36, defpackage.k70 r37) {
        /*
            Method dump skipped, instructions count: 1500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa.s(android.content.Context, java.lang.String, boolean, k70):c");
    }

    public static void t(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[8];
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = i2 * 4;
            iArr[i2] = ((bArr[i3 + 2] & 255) << 16) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | (bArr[i3 + 3] << 24);
        }
        iArr[0] = iArr[0] & (-8);
        int i4 = iArr[7] & Integer.MAX_VALUE;
        iArr[7] = i4;
        iArr[7] = i4 | 1073741824;
        int[] iArr2 = new int[10];
        jc1.s(0, 0, bArr2, iArr2);
        jc1.s(16, 5, bArr2, iArr2);
        iArr2[9] = iArr2[9] & 16777215;
        int[] iArr3 = new int[10];
        jc1.l(0, 0, iArr2, iArr3);
        int[] iArr4 = new int[10];
        iArr4[0] = 1;
        int[] iArr5 = new int[10];
        iArr5[0] = 1;
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int i5 = 254;
        int i6 = 1;
        while (true) {
            jc1.b(iArr5, iArr6, iArr7, iArr5);
            jc1.b(iArr3, iArr4, iArr6, iArr3);
            jc1.R(iArr7, iArr3, iArr7);
            jc1.R(iArr5, iArr6, iArr5);
            jc1.k0(iArr6, iArr6);
            jc1.k0(iArr3, iArr3);
            jc1.l0(iArr6, iArr3, iArr8);
            jc1.Q(iArr8, iArr4);
            jc1.a(iArr4, iArr3, iArr4);
            jc1.R(iArr4, iArr8, iArr4);
            jc1.R(iArr3, iArr6, iArr3);
            jc1.b(iArr7, iArr5, iArr5, iArr6);
            jc1.k0(iArr5, iArr5);
            jc1.k0(iArr6, iArr6);
            jc1.R(iArr6, iArr2, iArr6);
            i5--;
            int i7 = (iArr[i5 >>> 5] >>> (i5 & 31)) & 1;
            int i8 = i6 ^ i7;
            jc1.r(i8, iArr3, iArr5);
            jc1.r(i8, iArr4, iArr6);
            if (i5 < 3) {
                break;
            } else {
                i6 = i7;
            }
        }
        for (int i9 = 0; i9 < 3; i9++) {
            int[] iArr9 = new int[10];
            int[] iArr10 = new int[10];
            jc1.b(iArr3, iArr4, iArr9, iArr10);
            jc1.k0(iArr9, iArr9);
            jc1.k0(iArr10, iArr10);
            jc1.R(iArr9, iArr10, iArr3);
            jc1.l0(iArr9, iArr10, iArr9);
            jc1.Q(iArr9, iArr4);
            jc1.a(iArr4, iArr10, iArr4);
            jc1.R(iArr4, iArr9, iArr4);
        }
        jc1.J(iArr4, iArr4);
        jc1.R(iArr3, iArr4, iArr3);
        jc1.S(iArr3);
        jc1.v(0, 0, bArr3, iArr3);
        jc1.v(5, 16, bArr3, iArr3);
    }

    public static void u(byte[] bArr, byte[] bArr2) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        byte[] bArr3 = new byte[32];
        nf0.H(bArr, bArr3);
        yh yhVar = new yh(1);
        nf0.L(bArr3, yhVar);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        jc1.k0((int[]) yhVar.b, iArr4);
        jc1.k0((int[]) yhVar.c, iArr5);
        jc1.k0((int[]) yhVar.d, iArr6);
        jc1.R(iArr4, iArr5, iArr3);
        jc1.l0(iArr4, iArr5, iArr4);
        jc1.R(iArr4, iArr6, iArr4);
        jc1.k0(iArr6, iArr6);
        jc1.R(iArr3, nf0.i, iArr3);
        jc1.a(iArr3, iArr6, iArr3);
        jc1.a(iArr3, iArr4, iArr3);
        jc1.S(iArr3);
        jc1.S(iArr5);
        jc1.S(iArr6);
        if (((~jc1.M(iArr6)) & jc1.M(iArr3) & (~jc1.M(iArr5))) == 0) {
            throw new IllegalStateException();
        }
        jc1.l(0, 0, (int[]) yhVar.c, iArr);
        jc1.l(0, 0, (int[]) yhVar.d, iArr2);
        jc1.b(iArr2, iArr, iArr, iArr2);
        jc1.J(iArr2, iArr2);
        jc1.R(iArr, iArr2, iArr);
        jc1.S(iArr);
        jc1.v(0, 0, bArr2, iArr);
        jc1.v(5, 16, bArr2, iArr);
    }

    public static final int v(ConnectivityManager connectivityManager, Network network) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null || networkCapabilities.hasTransport(4) || !networkCapabilities.hasCapability(12)) {
            return Integer.MIN_VALUE;
        }
        int i2 = networkCapabilities.hasCapability(16) ? 1000 : 0;
        if (networkCapabilities.hasTransport(1)) {
            i2 += 100;
        }
        if (networkCapabilities.hasTransport(3)) {
            i2 += 90;
        }
        return networkCapabilities.hasTransport(0) ? i2 + 80 : i2;
    }

    public static void w(byte[] bArr, int i2, int i3) {
        bArr[i2] = (byte) (i3 >>> 24);
        bArr[i2 + 1] = (byte) (i3 >>> 16);
        bArr[i2 + 2] = (byte) (i3 >>> 8);
        bArr[i2 + 3] = (byte) i3;
    }

    public static void x(View view, mb0 mb0Var) {
        ys ysVar = mb0Var.d.b;
        if (ysVar == null || !ysVar.a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = w41.a;
            fI += l41.i((View) parent);
        }
        lb0 lb0Var = mb0Var.d;
        if (lb0Var.l != fI) {
            lb0Var.l = fI;
            mb0Var.m();
        }
    }

    public static void y(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ba1 ba1VarA = ba1.a(applicationContext);
        vx0 vx0Var = ba1VarA.d;
        ai aiVar = ba1VarA.b;
        u61 u61VarZ1 = new tf(applicationContext).z1();
        if (u61VarZ1 == null) {
            vs vsVar = aiVar.m;
            String strConcat = "CancelWorkByName_".concat("nova_vless_subscription_refresh");
            js0 js0Var = (js0) vx0Var.e;
            js0Var.getClass();
            a40.v(vsVar, strConcat, js0Var, new jc(0, ba1VarA));
            return;
        }
        int i2 = u61VarZ1.e;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        long jN = numValueOf != null ? ym.n(numValueOf.intValue(), 1L, 168L) : 12L;
        TimeUnit timeUnit = TimeUnit.HOURS;
        timeUnit.getClass();
        kf0 kf0Var = new kf0(1, VlessSubscriptionWorker.class);
        la1 la1Var = kf0Var.c;
        long millis = timeUnit.toMillis(jN);
        la1Var.getClass();
        String str = la1.y;
        if (millis < 900000) {
            sb.g().k(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j = millis < 900000 ? 900000L : millis;
        long j2 = millis < 900000 ? 900000L : millis;
        if (j < 900000) {
            sb.g().k(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        la1Var.h = j >= 900000 ? j : 900000L;
        if (j2 < 300000) {
            sb.g().k(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j2 > la1Var.h) {
            sb.g().k(str, "Flex duration greater than interval duration; Changed to " + j);
        }
        la1Var.i = ym.n(j2, 300000L, la1Var.h);
        kf0Var.c.j = new vj(new od0(null), 2, false, false, false, false, -1L, -1L, ig.P0(new LinkedHashSet()));
        zg0 zg0Var = (zg0) kf0Var.a();
        vs vsVar2 = aiVar.m;
        String strConcat2 = "enqueueUniquePeriodic_".concat("nova_vless_subscription_refresh");
        js0 js0Var2 = (js0) vx0Var.e;
        js0Var2.getClass();
        a40.v(vsVar2, strConcat2, js0Var2, new n9(ba1VarA, 2, zg0Var));
    }

    public static boolean z(int i2, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }
}
