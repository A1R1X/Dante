package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zs extends a40 {
    public final /* synthetic */ at g;

    public zs(at atVar) {
        this.g = atVar;
    }

    @Override // defpackage.a40
    public final void A(vx0 vx0Var) {
        at atVar = this.g;
        atVar.c = vx0Var;
        vx0 vx0Var2 = atVar.c;
        et etVar = atVar.a;
        gq gqVar = etVar.g;
        en enVar = etVar.i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? jt.a() : nf0.o();
        ga1 ga1Var = new ga1();
        ga1Var.a = gqVar;
        ga1Var.b = vx0Var2;
        ga1Var.c = enVar;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                ga1Var.y(str, 0, str.length(), 1, true, new pt(str, 0));
            }
        }
        atVar.b = ga1Var;
        et etVar2 = atVar.a;
        ArrayList arrayList = new ArrayList();
        etVar2.a.writeLock().lock();
        try {
            etVar2.c = 1;
            arrayList.addAll(etVar2.b);
            etVar2.b.clear();
            etVar2.a.writeLock().unlock();
            etVar2.d.post(new fc(arrayList, etVar2.c, (Throwable) null));
        } catch (Throwable th) {
            etVar2.a.writeLock().unlock();
            throw th;
        }
    }

    @Override // defpackage.a40
    public final void x(Throwable th) {
        this.g.a.d(th);
    }
}
