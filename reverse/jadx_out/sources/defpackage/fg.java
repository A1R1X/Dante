package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class fg {
    public static final bg a;

    static {
        bg bgVar = new bg();
        int i = 0;
        int i2 = 3;
        bgVar.put(du0.e, new eg(new Class[0], i2));
        bgVar.put(du0.f, new eg(new Class[]{m50.class, Number.class}, 7));
        bgVar.put(du0.g, new eg(new Class[]{m50.class, Number.class}, 6));
        bgVar.put(du0.h, new eg(new Class[]{Number.class}, i));
        int i3 = 4;
        bgVar.put(du0.i, new eg(new Class[]{Number.class}, i3));
        int i4 = 2;
        bgVar.put(du0.j, new eg(new Class[]{Number.class}, i4));
        int i5 = 1;
        bgVar.put(du0.k, new eg(new Class[]{c.class}, i5));
        int i6 = 5;
        bgVar.put(du0.l, new cg(new e(i6)));
        bgVar.put(du0.m, new cg(new e(i2)));
        bgVar.put(du0.n, new cg(new e(i4)));
        bgVar.put(du0.o, new cg(new e(i)));
        bgVar.put(du0.p, new cg(new e(i5)));
        bgVar.put(du0.q, new cg(new e(i3)));
        bgVar.put(du0.r, new eg(new Class[]{Number.class}, i6));
        a = bgVar;
    }

    public static InputStream a(String str, InputStream inputStream, long j, ag agVar, byte[] bArr, int i) throws IOException {
        du0 du0Var;
        byte[] bArr2 = agVar.a;
        du0[] du0VarArr = (du0[]) du0.class.getEnumConstants();
        int length = du0VarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                du0Var = null;
                break;
            }
            du0Var = du0VarArr[i2];
            if (Arrays.equals(du0Var.d, bArr2)) {
                break;
            }
            i2++;
        }
        m mVar = (m) a.get(du0Var);
        if (mVar != null) {
            return mVar.a(str, inputStream, j, agVar, bArr, i);
        }
        throw new IOException("Unsupported compression method " + Arrays.toString(bArr2) + " used in " + str);
    }
}
