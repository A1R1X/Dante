package defpackage;

import java.security.PrivilegedAction;
import java.util.ServiceLoader;
import java.util.TreeMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class a8 implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        TreeMap treeMap = new TreeMap();
        d8.c().forEach(new c8(treeMap, d8.b));
        ServiceLoader.load(d8.class, ClassLoader.getSystemClassLoader()).forEach(new b8(0, treeMap));
        return treeMap;
    }
}
