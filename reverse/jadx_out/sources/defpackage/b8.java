package defpackage;

import java.util.LinkedList;
import java.util.TreeMap;
import java.util.function.Consumer;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class b8 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                d8 d8Var = (d8) obj;
                d8Var.getClass();
                d8.c().forEach(new c8((TreeMap) obj2, d8Var));
                break;
            case 1:
                ((rs) obj2).r.remove(Integer.valueOf(((ps) obj).g.c));
                break;
            default:
                ((LinkedList) obj2).addLast((eu0) obj);
                break;
        }
    }
}
