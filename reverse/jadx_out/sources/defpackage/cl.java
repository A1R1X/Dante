package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cl extends p50 implements gz {
    public static final cl f;
    public static final cl g;
    public static final cl h;
    public static final cl i;
    public static final cl j;
    public static final cl k;
    public final /* synthetic */ int e;

    static {
        int i2 = 2;
        f = new cl(i2, 0);
        g = new cl(i2, 1);
        h = new cl(i2, 2);
        i = new cl(i2, 3);
        j = new cl(i2, 4);
        k = new cl(i2, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                return ((bl) obj).j((zk) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 2:
                return Integer.valueOf(((Number) obj).intValue() + 1);
            case 3:
                return obj;
            case 4:
                if (obj == null) {
                    return null;
                }
                s7.m();
                return null;
            case 5:
                return (mz0) obj;
            default:
                return ((bl) obj).j((zk) obj2);
        }
    }
}
