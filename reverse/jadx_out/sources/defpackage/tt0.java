package defpackage;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tt0 extends mx0 implements gz {
    public final /* synthetic */ int h = 1;
    public /* synthetic */ boolean i;
    public final /* synthetic */ Context j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(SettingsActivity settingsActivity, boolean z, ok okVar) {
        super(2, okVar);
        this.j = settingsActivity;
        this.i = z;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        switch (i) {
            case 0:
                ((tt0) k((ok) obj2, (jl) obj)).m(r21Var);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((tt0) k((ok) obj2, bool)).m(r21Var);
                break;
        }
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Context context = this.j;
        switch (i) {
            case 0:
                return new tt0((SettingsActivity) context, this.i, okVar);
            default:
                tt0 tt0Var = new tt0(context, okVar);
                tt0Var.i = ((Boolean) obj).booleanValue();
                return tt0Var;
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i = this.h;
        r21 r21Var = r21.a;
        Context context = this.j;
        switch (i) {
            case 0:
                boolean z = this.i;
                z11.R(obj);
                tf tfVar = ((SettingsActivity) context).B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                Context context2 = tfVar.a;
                context2.getClass();
                g81 g81Var = new g81(context2, 0);
                g81Var.w(new n(15, new e81(g81Var.C().d.a, z)));
                z80 z80Var = z80.a;
                z80.c(z ? gg0.i(new StringBuilder("Узел Cloudflare: обход нежелательных узлов ("), ig.x0(zu.a, ", ", null, 62), ") включён.") : "Узел Cloudflare: обход нежелательных узлов выключен.");
                return r21Var;
            default:
                z11.R(obj);
                og0.a(context, RescheduleReceiver.class, this.i);
                return r21Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(Context context, ok okVar) {
        super(2, okVar);
        this.j = context;
    }
}
