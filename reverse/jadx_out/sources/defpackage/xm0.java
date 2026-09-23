package defpackage;

import androidx.work.impl.WorkDatabase;
import com.kiberportal.lite.XrayBridge;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xm0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((ry) obj).b();
            case 1:
                XrayBridge xrayBridge = XrayBridge.a;
                return ((ry) obj).b();
            default:
                WorkDatabase workDatabase = ((y20) obj).a;
                Long lB = workDatabase.l().b("next_alarm_manager_id");
                int iLongValue = lB != null ? (int) lB.longValue() : 0;
                workDatabase.l().c(new al0("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
        }
    }
}
