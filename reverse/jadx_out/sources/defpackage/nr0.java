package defpackage;

import androidx.lifecycle.SavedStateHandleAttacher;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class nr0 {
    public static final gq a = new gq(22);
    public static final gq b = new gq(23);
    public static final gq c = new gq(21);

    public static final void a(tr0 tr0Var) {
        sr0 sr0Var;
        a60 a60Var = tr0Var.e().d;
        if (a60Var != a60.e && a60Var != a60.f) {
            s7.h("Failed requirement.");
            return;
        }
        p4 p4VarA = tr0Var.a();
        p4VarA.getClass();
        Iterator it = ((mr0) p4VarA.f).iterator();
        while (true) {
            ir0 ir0Var = (ir0) it;
            if (!ir0Var.hasNext()) {
                sr0Var = null;
                break;
            }
            Map.Entry entry = (Map.Entry) ir0Var.next();
            entry.getClass();
            String str = (String) entry.getKey();
            sr0Var = (sr0) entry.getValue();
            if (a40.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                break;
            }
        }
        if (sr0Var == null) {
            or0 or0Var = new or0(tr0Var.a(), (i51) tr0Var);
            tr0Var.a().e("androidx.lifecycle.internal.SavedStateHandlesProvider", or0Var);
            tr0Var.e().a(new SavedStateHandleAttacher(or0Var));
        }
    }
}
