package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.a;
import defpackage.et;
import defpackage.f60;
import defpackage.g81;
import defpackage.ga1;
import defpackage.gt;
import defpackage.l30;
import defpackage.nn;
import defpackage.nw;
import defpackage.rh;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements l30 {
    @Override // defpackage.l30
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.l30
    public final Object b(Context context) {
        Object objI;
        nw nwVar = new nw(new g81(context, 16));
        nwVar.a = 1;
        if (et.k == null) {
            synchronized (et.j) {
                try {
                    if (et.k == null) {
                        et.k = new et(nwVar);
                    }
                } finally {
                }
            }
        }
        ga1 ga1VarR = ga1.r(context);
        ga1VarR.getClass();
        synchronized (ga1.e) {
            try {
                objI = ((HashMap) ga1VarR.a).get(ProcessLifecycleInitializer.class);
                if (objI == null) {
                    objI = ga1VarR.i(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        final a aVarE = ((f60) objI).e();
        aVarE.a(new nn(this) { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // defpackage.nn
            public final void a() {
                (Build.VERSION.SDK_INT >= 28 ? rh.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new gt(), 500L);
                aVarE.f(this);
            }
        });
        return Boolean.TRUE;
    }
}
