package defpackage;

import java.io.File;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class l7 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ l7(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str;
        switch (this.a) {
            case 0:
                ug0 ug0Var = (ug0) obj;
                ug0 ug0Var2 = (ug0) obj2;
                AtomicBoolean atomicBoolean = q7.a;
                int iG = q7.g((String) ug0Var2.e, (String) ug0Var.e);
                if (iG != 0) {
                    return iG;
                }
                long jLastModified = ((File) ug0Var2.d).lastModified();
                long jLastModified2 = ((File) ug0Var.d).lastModified();
                if (jLastModified < jLastModified2) {
                    return -1;
                }
                return jLastModified == jLastModified2 ? 0 : 1;
            case 1:
                ps psVar = (ps) obj2;
                String str2 = ((ps) obj).h;
                if (str2 == null || (str = psVar.h) == null) {
                    return Integer.MAX_VALUE;
                }
                return str2.compareTo(str);
            default:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
        }
    }
}
