package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ok0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ tf b;

    public /* synthetic */ ok0(tf tfVar, int i) {
        this.a = i;
        this.b = tfVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        tf tfVar = this.b;
        switch (i) {
        }
        return z11.h(Integer.valueOf(tfVar.K1((m81) obj2, System.currentTimeMillis())), Integer.valueOf(tfVar.K1((m81) obj, System.currentTimeMillis())));
    }
}
