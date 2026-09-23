package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qa0 extends u {
    public final /* synthetic */ ra0 d;

    public qa0(ra0 ra0Var) {
        this.d = ra0Var;
    }

    @Override // defpackage.u
    public final int a() {
        return this.d.a.groupCount() + 1;
    }

    @Override // defpackage.u, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        String strGroup = this.d.a.group(i);
        return strGroup == null ? "" : strGroup;
    }

    @Override // defpackage.u, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // defpackage.u, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
