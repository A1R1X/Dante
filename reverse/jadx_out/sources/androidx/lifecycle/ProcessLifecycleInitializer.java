package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.au;
import defpackage.b60;
import defpackage.c60;
import defpackage.ga1;
import defpackage.gl0;
import defpackage.hl0;
import defpackage.l30;
import defpackage.s7;
import defpackage.z50;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements l30 {
    @Override // defpackage.l30
    public final List a() {
        return au.d;
    }

    @Override // defpackage.l30
    public final Object b(Context context) {
        context.getClass();
        ga1 ga1VarR = ga1.r(context);
        ga1VarR.getClass();
        if (!((HashSet) ga1VarR.b).contains(ProcessLifecycleInitializer.class)) {
            s7.q("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!c60.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new b60());
        }
        hl0 hl0Var = hl0.l;
        hl0Var.getClass();
        hl0Var.h = new Handler();
        hl0Var.i.d(z50.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new gl0(hl0Var));
        return hl0Var;
    }
}
