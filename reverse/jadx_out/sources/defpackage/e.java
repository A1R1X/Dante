package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e extends tv {
    public final /* synthetic */ int d;

    public /* synthetic */ e(int i) {
        this.d = i;
    }

    @Override // defpackage.tv
    public final InputStream a(InputStream inputStream, h8 h8Var) {
        switch (this.d) {
            case 0:
                sb sbVar = new sb(4);
                sbVar.e = 8;
                return new bv0(inputStream, sbVar);
            case 1:
                sb sbVar2 = new sb(5);
                sbVar2.e = 4;
                return new bv0(inputStream, sbVar2);
            case 2:
                sb sbVar3 = new sb(2);
                sbVar3.e = 0;
                return new bv0(inputStream, sbVar3);
            case 3:
                sb sbVar4 = new sb(6);
                sbVar4.e = 0;
                return new bv0(inputStream, sbVar4);
            case 4:
                sb sbVar5 = new sb(7);
                sbVar5.e = 0;
                return new bv0(inputStream, sbVar5);
            default:
                mb1 mb1Var = new mb1();
                mb1Var.e = 0;
                mb1Var.d = 5;
                return new bv0(inputStream, mb1Var);
        }
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new RuntimeException();
        }
    }
}
