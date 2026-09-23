package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class or0 implements sr0 {
    public final p4 a;
    public boolean b;
    public Bundle c;
    public final ox0 d;

    public or0(p4 p4Var, i51 i51Var) {
        p4Var.getClass();
        this.a = p4Var;
        this.d = new ox0(new jc(3, i51Var));
    }

    @Override // defpackage.sr0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((pr0) this.d.getValue()).c.entrySet().iterator();
        if (!it.hasNext()) {
            this.b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getValue().getClass();
        s7.m();
        return null;
    }
}
