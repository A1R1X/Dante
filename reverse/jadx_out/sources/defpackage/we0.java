package defpackage;

import androidx.activity.b;
import java.util.ListIterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class we0 extends p50 implements cz {
    public final /* synthetic */ int e;
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we0(b bVar, int i) {
        super(1);
        this.e = i;
        this.f = bVar;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.e;
        r21 r21Var = r21.a;
        Object obj2 = null;
        b bVar = this.f;
        switch (i) {
            case 0:
                ((g9) obj).getClass();
                i8 i8Var = bVar.b;
                ListIterator listIterator = i8Var.listIterator(i8Var.a());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object objPrevious = listIterator.previous();
                        if (((px) objPrevious).a) {
                            obj2 = objPrevious;
                        }
                    }
                }
                bVar.c = (px) obj2;
                break;
            default:
                ((g9) obj).getClass();
                i8 i8Var2 = bVar.b;
                ListIterator listIterator2 = i8Var2.listIterator(i8Var2.a());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        Object objPrevious2 = listIterator2.previous();
                        if (((px) objPrevious2).a) {
                            obj2 = objPrevious2;
                        }
                    }
                }
                break;
        }
        return r21Var;
    }
}
