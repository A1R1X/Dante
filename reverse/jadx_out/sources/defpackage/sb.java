package defpackage;

import android.util.Log;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sb implements t21, av0 {
    public static final sb g;
    public static final sb h;
    public static final sb i;
    public static volatile sb l;
    public final /* synthetic */ int d;
    public int e;
    public static final int[] f = {0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
    public static final int[] j = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 6, 6, 0, 0, 7, 7, 4, 4, 0, 0, 4, 4, 0, 0};
    public static final Object k = new Object();

    static {
        int i2 = 1;
        g = new sb(0, i2);
        h = new sb(i2, i2);
        i = new sb(2, i2);
    }

    public /* synthetic */ sb(int i2, int i3) {
        this.d = i3;
        this.e = i2;
    }

    public static sb g() {
        sb sbVar;
        synchronized (k) {
            try {
                if (l == null) {
                    int i2 = 3;
                    l = new sb(i2, i2);
                }
                sbVar = l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sbVar;
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // defpackage.t21
    public dc1 a(int i2, int i3, int i4, byte[] bArr) throws ZipException {
        int i5 = this.e;
        if (i5 != 0) {
            if (i5 == 1) {
                return null;
            }
            if (i5 != 2) {
                throw new ZipException(c40.k("Unknown UnparseableExtraField key: ", i5));
            }
            u21 u21Var = new u21();
            u21Var.e(bArr, i2, i3);
            return u21Var;
        }
        StringBuilder sb = new StringBuilder("Bad extra field starting at ");
        sb.append(i2);
        sb.append(".  Block length of ");
        sb.append(i4);
        sb.append(" bytes exceeds remaining data of ");
        sb.append(i3 - 4);
        sb.append(" bytes.");
        throw new ZipException(sb.toString());
    }

    @Override // defpackage.av0
    public int b(byte[] bArr, int i2, int i3) {
        char c;
        char c2;
        int i4;
        int i5;
        char c3 = 16;
        char c4 = '\t';
        int i6 = 3;
        int i7 = 1;
        switch (this.d) {
            case 2:
                int i8 = (i2 + i3) - 16;
                int i9 = i2;
                while (i9 <= i8) {
                    int i10 = j[bArr[i9] & 31];
                    int i11 = 5;
                    int i12 = 0;
                    while (i12 < i6) {
                        if (((i10 >>> i12) & i7) == 0) {
                            c = c3;
                            c2 = c4;
                            i4 = i7;
                        } else {
                            int i13 = i11 >>> 3;
                            int i14 = i11 & 7;
                            c = c3;
                            c2 = c4;
                            long j2 = 0;
                            int i15 = 0;
                            while (i15 < 6) {
                                j2 |= (bArr[(i9 + i13) + i15] & 255) << (i15 * 8);
                                i15++;
                                i7 = i7;
                            }
                            i4 = i7;
                            long j3 = j2 >>> i14;
                            if (((j3 >>> 37) & 15) == 5 && ((j3 >>> c2) & 7) == 0) {
                                i5 = i11;
                                long j4 = (((((((int) (j3 >>> 36)) & 1) << 20) | ((int) ((j3 >>> 13) & 1048575))) << 4) - ((this.e + i9) - i2)) >>> 4;
                                long j5 = ((((j3 & (-77309403137L)) | ((j4 & 1048575) << 13)) | ((j4 & 1048576) << c)) << i14) | (j2 & ((i4 << i14) - 1));
                                for (int i16 = 0; i16 < 6; i16++) {
                                    bArr[i9 + i13 + i16] = (byte) (j5 >>> (i16 * 8));
                                }
                            }
                            i12++;
                            i11 = i5 + 41;
                            c3 = c;
                            c4 = c2;
                            i7 = i4;
                            i6 = 3;
                        }
                        i5 = i11;
                        i12++;
                        i11 = i5 + 41;
                        c3 = c;
                        c4 = c2;
                        i7 = i4;
                        i6 = 3;
                    }
                    i9 += 16;
                    i6 = 3;
                }
                int i17 = i9 - i2;
                this.e += i17;
                return i17;
            case 3:
            default:
                int i18 = (i2 + i3) - 4;
                int i19 = i2;
                while (i19 <= i18) {
                    byte b = bArr[i19];
                    if ((b == 64 && (bArr[i19 + 1] & 192) == 0) || (b == 127 && (bArr[i19 + 1] & 192) == 192)) {
                        wa.w(bArr, i19, ((((wa.j(i19, bArr) + (-(((this.e + i19) - i2) >>> 2))) << 9) >> 9) & 1073741823) | 1073741824);
                    }
                    i19 += 4;
                }
                int i20 = i19 - i2;
                this.e += i20;
                return i20;
            case 4:
                int i21 = (i2 + i3) - 4;
                int i22 = i2;
                while (i22 <= i21) {
                    if ((bArr[i22 + 3] & 255) == 235) {
                        int i23 = i22 + 2;
                        int i24 = i22 + 1;
                        int i25 = (((((bArr[i23] & 255) << 16) | ((bArr[i24] & 255) << 8)) | (bArr[i22] & 255)) << 2) - ((this.e + i22) - i2);
                        bArr[i23] = (byte) (i25 >>> 18);
                        bArr[i24] = (byte) (i25 >>> 10);
                        bArr[i22] = (byte) (i25 >>> 2);
                    }
                    i22 += 4;
                }
                int i26 = i22 - i2;
                this.e += i26;
                return i26;
            case 5:
                int i27 = (i2 + i3) - 4;
                int i28 = i2;
                while (i28 <= i27) {
                    int i29 = i28 + 1;
                    int i30 = bArr[i29];
                    if ((i30 & 248) == 240) {
                        int i31 = i28 + 3;
                        int i32 = bArr[i31];
                        if ((i32 & 248) == 248) {
                            int i33 = ((i30 & 7) << 19) | ((bArr[i28] & 255) << 11) | ((i32 & 7) << 8);
                            int i34 = i28 + 2;
                            int i35 = ((i33 | (bArr[i34] & 255)) << 1) - ((this.e + i28) - i2);
                            bArr[i29] = (byte) (240 | ((i35 >>> 20) & 7));
                            bArr[i28] = (byte) (i35 >>> 12);
                            bArr[i31] = (byte) (((i35 >>> 9) & 7) | 248);
                            bArr[i34] = (byte) (i35 >>> 1);
                            i28 = i34;
                        }
                    }
                    i28 += 2;
                }
                int i36 = i28 - i2;
                this.e += i36;
                return i36;
            case 6:
                int i37 = (i2 + i3) - 4;
                int i38 = i2;
                while (i38 <= i37) {
                    if ((bArr[i38] & 252) == 72 && (bArr[i38 + 3] & 3) == 1) {
                        wa.w(bArr, i38, ((wa.j(i38, bArr) + (-((this.e + i38) - i2))) & 67108860) | 1207959553);
                    }
                    i38 += 4;
                }
                int i39 = i38 - i2;
                this.e += i39;
                return i39;
        }
    }

    public void c(String str, String str2) {
        if (this.e <= 3) {
            Log.d(str, str2);
        }
    }

    public void d(String str, String str2, Throwable th) {
        if (this.e <= 3) {
            Log.d(str, str2, th);
        }
    }

    public void e(String str, String str2) {
        if (this.e <= 6) {
            Log.e(str, str2);
        }
    }

    public void f(String str, String str2, Throwable th) {
        if (this.e <= 6) {
            Log.e(str, str2, th);
        }
    }

    public void h(String str, String str2) {
        if (this.e <= 4) {
            Log.i(str, str2);
        }
    }

    public void j(int i2) {
        int i3 = this.e;
        int i4 = i2 ^ (i3 >> 24);
        int i5 = i3 << 8;
        if (i4 < 0) {
            i4 += 256;
        }
        this.e = f[i4] ^ i5;
    }

    public void k(String str, String str2) {
        if (this.e <= 5) {
            Log.w(str, str2);
        }
    }
}
