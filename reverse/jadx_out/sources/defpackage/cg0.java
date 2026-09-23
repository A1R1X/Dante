package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cg0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ tf b;
    public final /* synthetic */ String c;

    public /* synthetic */ cg0(int i, tf tfVar, String str) {
        this.a = i;
        this.b = tfVar;
        this.c = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        String str = this.c;
        tf tfVar = this.b;
        switch (i) {
            case 0:
                return z11.h(tf.j2(tfVar, str, ((xf0) obj).a) ? 1 : num, tf.j2(tfVar, str, ((xf0) obj2).a) ? 1 : 0);
            default:
                return z11.h(tf.j2(tfVar, str, ((xf0) obj).a) ? 1 : num, tf.j2(tfVar, str, ((xf0) obj2).a) ? 1 : 0);
        }
    }
}
