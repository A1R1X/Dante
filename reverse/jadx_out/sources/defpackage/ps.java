package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ps implements x7 {
    public String d;
    public int e = 9;
    public long f;
    public final os g;
    public String h;
    public int i;

    public ps() {
        Set set = Collections.EMPTY_SET;
        this.g = new os();
    }

    public static ps a(byte[] bArr) {
        int i;
        int i2;
        ps psVar = new ps();
        int iR = (int) a40.r(bArr, 0, 4);
        int[] iArrV = gg0.v(6);
        int length = iArrV.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                i = iArrV[i3];
                switch (i) {
                    case 1:
                        i2 = 1;
                        break;
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 5;
                        break;
                    case 6:
                        i2 = 6;
                        break;
                    default:
                        throw null;
                }
                if (i2 != iR) {
                    i3++;
                }
            } else {
                i = 0;
            }
        }
        os osVar = psVar.g;
        osVar.b = i;
        a40.r(bArr, 12, 4);
        int iR2 = (int) a40.r(bArr, 20, 4);
        osVar.c = iR2;
        psVar.i = iR2;
        int iR3 = (int) a40.r(bArr, 32, 2);
        int i4 = (iR3 >> 12) & 15;
        int i5 = 9;
        int[] iArrV2 = gg0.v(9);
        int length2 = iArrV2.length;
        int i6 = 0;
        while (true) {
            int i7 = 8;
            if (i6 >= length2) {
                psVar.e = i5;
                HashSet hashSet = new HashSet();
                for (ns nsVar : ns.values()) {
                    int i8 = nsVar.d;
                    if ((iR3 & i8) == i8) {
                        hashSet.add(nsVar);
                    }
                }
                if (hashSet.isEmpty()) {
                    Set set = Collections.EMPTY_SET;
                } else {
                    EnumSet.copyOf((Collection) hashSet);
                }
                a40.r(bArr, 34, 2);
                psVar.f = a40.r(bArr, 40, 8);
                new Date((((int) a40.r(bArr, 48, 4)) * 1000) + (((int) a40.r(bArr, 52, 4)) / 1000)).getTime();
                new Date((((int) a40.r(bArr, 56, 4)) * 1000) + (((int) a40.r(bArr, 60, 4)) / 1000)).getTime();
                a40.r(bArr, 64, 4);
                a40.r(bArr, 68, 4);
                a40.r(bArr, 140, 4);
                a40.r(bArr, 144, 4);
                a40.r(bArr, 148, 4);
                osVar.d = (int) a40.r(bArr, 160, 4);
                osVar.e = 0;
                for (int i9 = 0; i9 < 512 && i9 < osVar.d; i9++) {
                    if (bArr[i9 + 164] == 0) {
                        osVar.e++;
                    }
                }
                System.arraycopy(bArr, 164, (byte[]) osVar.f, 0, 512);
                return psVar;
            }
            int i10 = iArrV2[i6];
            switch (i10) {
                case 1:
                    i7 = 14;
                    break;
                case 2:
                    i7 = 12;
                    break;
                case 3:
                    i7 = 10;
                    break;
                case 4:
                    break;
                case 5:
                    i7 = 6;
                    break;
                case 6:
                    i7 = 4;
                    break;
                case 7:
                    i7 = 2;
                    break;
                case 8:
                    i7 = 1;
                    break;
                case 9:
                    i7 = 15;
                    break;
                default:
                    throw null;
            }
            if (i4 == i7) {
                i5 = i10;
            }
            i6++;
        }
    }

    public final void b(String str) {
        this.h = str;
        if (str != null) {
            if (this.e == 6 && !str.endsWith("/")) {
                str = str.concat("/");
            }
            if (str.startsWith("./")) {
                str = str.substring(2);
            }
        }
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass().equals(ps.class) && this.i == ((ps) obj).i;
    }

    @Override // defpackage.x7
    public final String getName() {
        return this.d;
    }

    public final int hashCode() {
        return this.i;
    }

    @Override // defpackage.x7
    public final boolean isDirectory() {
        return this.e == 6;
    }

    public final String toString() {
        return this.d;
    }
}
