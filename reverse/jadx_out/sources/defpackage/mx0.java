package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class mx0 extends pk implements oz {
    public final int g;

    public mx0(int i, ok okVar) {
        super(okVar);
        this.g = i;
    }

    @Override // defpackage.oz
    public final int d() {
        return this.g;
    }

    @Override // defpackage.pk
    public final String toString() {
        if (this.d != null) {
            return super.toString();
        }
        jp0.a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
