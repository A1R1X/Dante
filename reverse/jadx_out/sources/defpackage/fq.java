package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fq implements gs0 {
    public final /* synthetic */ int a;
    public final gs0 b;
    public final Object c;

    public /* synthetic */ fq(gs0 gs0Var, Object obj, int i) {
        this.a = i;
        this.b = gs0Var;
        this.c = obj;
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.c;
        gs0 gs0Var = this.b;
        switch (i) {
            case 0:
                return new eq(gs0Var.iterator(), (cz) obj);
            case 1:
                return new w01(this);
            default:
                ArrayList arrayList = new ArrayList();
                Iterator it = gs0Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                Comparator comparator = (Comparator) obj;
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, comparator);
                }
                return arrayList.iterator();
        }
    }
}
