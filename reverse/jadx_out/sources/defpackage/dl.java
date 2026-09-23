package defpackage;

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dl extends p50 implements cz {
    public static final dl f;
    public static final dl g;
    public static final dl h;
    public final /* synthetic */ int e;

    static {
        int i = 1;
        f = new dl(i, 0);
        g = new dl(i, 1);
        h = new dl(i, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dl(int i, int i2) {
        super(i);
        this.e = i2;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        switch (this.e) {
            case 0:
                zk zkVar = (zk) obj;
                if (zkVar instanceof fl) {
                    return (fl) zkVar;
                }
                return null;
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                StringBuilder sbO = c40.o(str, " : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    value.getClass();
                }
                sbO.append(value);
                return sbO.toString();
            default:
                ri riVar = (ri) obj;
                riVar.getClass();
                return riVar.getClass().getSimpleName();
        }
    }
}
