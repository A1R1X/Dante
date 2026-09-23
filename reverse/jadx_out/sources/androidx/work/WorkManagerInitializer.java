package androidx.work;

import android.content.Context;
import defpackage.ai;
import defpackage.ba1;
import defpackage.l30;
import defpackage.sb;
import defpackage.vs;
import defpackage.z11;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements l30 {
    public static final String a = sb.i("WrkMgrInitializer");

    @Override // defpackage.l30
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.l30
    public final Object b(Context context) {
        sb.g().c(a, "Initializing WorkManager with default configuration.");
        ai aiVar = new ai(new vs());
        context.getClass();
        synchronized (ba1.m) {
            try {
                ba1 ba1Var = ba1.k;
                if (ba1Var != null && ba1.l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (ba1Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (ba1.l == null) {
                        ba1.l = z11.n(applicationContext, aiVar);
                    }
                    ba1.k = ba1.l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ba1.a(context);
    }
}
