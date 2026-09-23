package defpackage;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.function.Supplier;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv implements Supplier {
    public final /* synthetic */ int a;

    public /* synthetic */ dv(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                q8 q8Var = new q8();
                q8Var.g = "";
                q8Var.i = new CRC32();
                return q8Var;
            case 1:
                return new rb1();
            case 2:
                return new hb1();
            case 3:
                return new ib1(ib1.f);
            case 4:
                return new ib1(ib1.g);
            case 5:
                return new ib1(ib1.h);
            case 6:
                return new jb1(jb1.g);
            case 7:
                return new ib1(ib1.i);
            case 8:
                return new zp0();
            case 9:
                return new kb1();
            case 10:
                lb1 lb1Var = new lb1();
                lb1Var.d = 1;
                BigInteger bigInteger = lb1.i;
                lb1Var.e = bigInteger;
                lb1Var.f = bigInteger;
                return lb1Var;
            case 11:
                return new r40();
            case 12:
                return new q21();
            case 13:
                return new p21();
            case 14:
                byte[] bArr = r20.c;
                Arrays.fill(bArr, (byte) 0);
                return bArr;
            case 15:
                return new byte[8192];
            case 16:
                return new char[8192];
            default:
                byte[] bArr2 = r20.a;
                return new byte[8192];
        }
    }
}
