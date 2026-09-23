package defpackage;

import java.util.Locale;
import java.util.TreeMap;
import java.util.function.Consumer;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class c8 implements Consumer {
    public final /* synthetic */ TreeMap a;
    public final /* synthetic */ d8 b;

    public /* synthetic */ c8(TreeMap treeMap, d8 d8Var) {
        this.a = treeMap;
        this.b = d8Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.a.put(((String) obj).toUpperCase(Locale.ROOT), this.b);
    }
}
