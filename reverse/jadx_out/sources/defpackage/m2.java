package defpackage;

import androidx.activity.result.a;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m2 extends z11 {
    public final /* synthetic */ String l;
    public final /* synthetic */ sn0 m;
    public final /* synthetic */ a n;

    public m2(a aVar, String str, sn0 sn0Var) {
        this.n = aVar;
        this.l = str;
        this.m = sn0Var;
    }

    public final void X(Object obj) {
        a aVar = this.n;
        HashMap map = aVar.b;
        String str = this.l;
        Integer num = (Integer) map.get(str);
        sn0 sn0Var = this.m;
        if (num != null) {
            aVar.d.add(str);
            try {
                aVar.b(num.intValue(), sn0Var, obj);
                return;
            } catch (Exception e) {
                aVar.d.remove(str);
                throw e;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + sn0Var + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }
}
