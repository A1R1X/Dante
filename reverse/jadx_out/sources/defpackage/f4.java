package defpackage;

import android.content.Context;
import android.widget.TextView;
import android.widget.Toast;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.kiberportal.lite.LogsActivity;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f4 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f4(Object obj, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = obj;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((f4) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                return new f4((Context) obj2, okVar, 0);
            case 1:
                return new f4((ConstraintTrackingWorker) obj2, okVar, 1);
            case 2:
                return new f4((gw) obj2, okVar, 2);
            case 3:
                return new f4((LogsActivity) obj2, okVar, 3);
            default:
                return new f4((SettingsActivity) obj2, okVar, 4);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws Throwable {
        int i = this.h;
        int i2 = 0;
        r21 r21Var = r21.a;
        kl klVar = kl.d;
        Object obj2 = this.j;
        ok okVar = null;
        switch (i) {
            case 0:
                int i3 = this.i;
                if (i3 != 0) {
                    if (i3 == 1) {
                        z11.R(obj);
                        return r21Var;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
                g4 g4Var = g4.a;
                Context context = (Context) obj2;
                context.getClass();
                this.i = 1;
                return c.U(g4.b, new e4(context, okVar, i2), this) == klVar ? klVar : r21Var;
            case 1:
                int i4 = this.i;
                if (i4 == 0) {
                    z11.R(obj);
                    this.i = 1;
                    Object objE = ConstraintTrackingWorker.e((ConstraintTrackingWorker) obj2, this);
                    return objE == klVar ? klVar : objE;
                }
                if (i4 == 1) {
                    z11.R(obj);
                    return obj;
                }
                s7.q("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i5 = this.i;
                if (i5 != 0) {
                    if (i5 == 1) {
                        z11.R(obj);
                        return r21Var;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
                this.i = 1;
                Object objA = ((gw) obj2).a(wd0.d, this);
                if (objA != klVar) {
                    objA = r21Var;
                }
                return objA == klVar ? klVar : r21Var;
            case 3:
                LogsActivity logsActivity = (LogsActivity) obj2;
                int i6 = this.i;
                if (i6 == 0) {
                    z11.R(obj);
                    fn fnVar = xp.b;
                    e4 e4Var = new e4(logsActivity, okVar, 3);
                    this.i = 1;
                    obj = c.U(fnVar, e4Var, this);
                    if (obj == klVar) {
                        return klVar;
                    }
                } else {
                    if (i6 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                String str = (String) obj;
                logsActivity.M = str;
                TextView textView = logsActivity.F;
                if (textView != null) {
                    textView.setText(str);
                    return r21Var;
                }
                a40.H("tvPreview");
                throw null;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj2;
                int i7 = this.i;
                if (i7 == 0) {
                    z11.R(obj);
                    fn fnVar2 = xp.b;
                    qt0 qt0Var = new qt0(settingsActivity, okVar, i2);
                    this.i = 1;
                    obj = c.U(fnVar2, qt0Var, this);
                    if (obj == klVar) {
                        return klVar;
                    }
                } else {
                    if (i7 != 1) {
                        s7.q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11.R(obj);
                }
                ba0 ba0Var = (ba0) obj;
                int i8 = SettingsActivity.N0;
                settingsActivity.W(false);
                ba0Var.getClass();
                String str2 = ba0Var.c;
                if (pw0.s0(str2)) {
                    str2 = "Установлена последняя версия";
                }
                Toast.makeText(settingsActivity, str2, 0).show();
                return r21Var;
        }
    }
}
