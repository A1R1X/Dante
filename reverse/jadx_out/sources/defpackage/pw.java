package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pw implements bk {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pw(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.bk
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                qw qwVar = (qw) obj;
                if (qwVar == null) {
                    qwVar = new qw(-3);
                }
                ((mo) this.b).j(qwVar);
                return;
            default:
                qw qwVar2 = (qw) obj;
                synchronized (rw.c) {
                    try {
                        zu0 zu0Var = rw.d;
                        ArrayList arrayList = (ArrayList) zu0Var.getOrDefault((String) this.b, null);
                        if (arrayList == null) {
                            return;
                        }
                        zu0Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((bk) arrayList.get(i)).accept(qwVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
