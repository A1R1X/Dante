package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class am0 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ AtomicBoolean e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ am0(AtomicBoolean atomicBoolean, ArrayList arrayList, int i) {
        this.d = i;
        this.e = atomicBoolean;
        this.f = arrayList;
    }

    @Override // defpackage.ry
    public final Object b() {
        int i = this.d;
        r21 r21Var = r21.a;
        int i2 = 0;
        ArrayList arrayList = this.f;
        AtomicBoolean atomicBoolean = this.e;
        switch (i) {
            case 0:
                atomicBoolean.set(true);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    try {
                        ((xn0) obj).c();
                    } catch (Throwable unused) {
                    }
                }
                break;
            default:
                atomicBoolean.set(true);
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    try {
                        ((xn0) ((ug0) obj2).e).c();
                    } catch (Throwable unused2) {
                    }
                }
                break;
        }
        return r21Var;
    }
}
