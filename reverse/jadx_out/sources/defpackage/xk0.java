package defpackage;

import android.view.View;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xk0 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ xk0(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return z11.h((Double) ((ug0) obj2).e, (Double) ((ug0) obj).e);
            case 1:
                oq oqVar = ((pq) obj).b;
                oq oqVar2 = oq.h;
                return z11.h(Integer.valueOf(oqVar == oqVar2 ? 1 : 0), Integer.valueOf(((pq) obj2).b != oqVar2 ? 0 : 1));
            case 2:
                return ((mv0) obj).e - ((mv0) obj2).e;
            case 3:
                return z11.h(Boolean.valueOf(a40.a((String) obj2, gm0.f)), Boolean.valueOf(a40.a((String) obj, gm0.f)));
            case 4:
                Character chN0 = pw0.n0((String) obj);
                Boolean boolValueOf = Boolean.valueOf(chN0 != null && Character.isDigit(chN0.charValue()));
                Character chN02 = pw0.n0((String) obj2);
                return z11.h(boolValueOf, Boolean.valueOf(chN02 != null && Character.isDigit(chN02.charValue())));
            case 5:
                return z11.h(Integer.valueOf(((cm0) obj).f), Integer.valueOf(((cm0) obj2).f));
            case 6:
                AtomicBoolean atomicBoolean = rm0.a;
                int i = ((mm0) obj).g;
                if (i <= 0) {
                    i = Integer.MAX_VALUE;
                }
                Integer numValueOf = Integer.valueOf(i);
                int i2 = ((mm0) obj2).g;
                return z11.h(numValueOf, Integer.valueOf(i2 > 0 ? i2 : Integer.MAX_VALUE));
            case 7:
                return z11.h(Integer.valueOf(((mm0) obj).i), Integer.valueOf(((mm0) obj2).i));
            case 8:
                return z11.h(Long.valueOf(((af) obj2).d), Long.valueOf(((af) obj).d));
            case 9:
                return z11.h(Boolean.valueOf(((e7) obj2).d), Boolean.valueOf(((e7) obj).d));
            case 10:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 11:
                return z11.h((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 12:
                return z11.h((Float) ((ug0) obj).e, (Float) ((ug0) obj2).e);
            case 13:
                return z11.h((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
            case 14:
                return z11.h(Long.valueOf(((m81) obj2).j), Long.valueOf(((m81) obj).j));
            case 15:
                return z11.h(Long.valueOf(((m81) obj2).j), Long.valueOf(((m81) obj).j));
            default:
                return z11.h(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
        }
    }
}
