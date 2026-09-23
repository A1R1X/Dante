package defpackage;

import androidx.activity.b;
import java.util.ListIterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xe0 extends p50 implements ry {
    public final /* synthetic */ int e;
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xe0(b bVar, int i) {
        super(0);
        this.e = i;
        this.f = bVar;
    }

    @Override // defpackage.ry
    public final Object b() {
        Object objPrevious;
        int i = this.e;
        r21 r21Var = r21.a;
        b bVar = this.f;
        switch (i) {
            case 0:
                bVar.b();
                break;
            case 1:
                i8 i8Var = bVar.b;
                ListIterator listIterator = i8Var.listIterator(i8Var.a());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((px) objPrevious).a) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                bVar.c = null;
                break;
            default:
                bVar.b();
                break;
        }
        return r21Var;
    }
}
