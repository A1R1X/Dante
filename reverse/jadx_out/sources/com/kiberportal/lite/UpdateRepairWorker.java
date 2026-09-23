package com.kiberportal.lite;

import android.content.Context;
import android.content.Intent;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.c40;
import defpackage.gg0;
import defpackage.n70;
import defpackage.o70;
import defpackage.p70;
import defpackage.pm;
import defpackage.pw0;
import defpackage.q7;
import defpackage.q70;
import defpackage.tf;
import defpackage.u3;
import defpackage.z80;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class UpdateRepairWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateRepairWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final q70 c() {
        WorkerParameters workerParameters = this.b;
        pm pmVar = workerParameters.b;
        pm pmVar2 = workerParameters.b;
        String strB = pmVar.b("extra_version");
        if (strB == null) {
            strB = "";
        }
        String strB2 = pmVar2.b("extra_url");
        if (strB2 == null) {
            strB2 = "";
        }
        if (pw0.s0(strB) || pw0.s0(strB2)) {
            return new n70();
        }
        String strB3 = pmVar2.b("extra_sha256");
        u3 u3Var = new u3(strB, strB2, strB3 != null ? strB3 : "");
        String strB4 = pmVar2.b("extra_path");
        try {
            AtomicBoolean atomicBoolean = q7.a;
            Context context = this.a;
            context.getClass();
            if (q7.n(context, u3Var, strB4)) {
                return new p70();
            }
            return d(strB, "Загрузка обновления " + strB + " не завершилась.");
        } catch (Exception e) {
            StringBuilder sbK = gg0.k("Загрузка обновления ", strB, " прервалась: ");
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            sbK.append(message);
            sbK.append('.');
            return d(strB, sbK.toString());
        }
    }

    public final q70 d(String str, String str2) {
        WorkerParameters workerParameters = this.b;
        int i = workerParameters.c + 1;
        Context context = this.a;
        if (i >= 4) {
            context.getClass();
            new tf(context).e5(false, str, 0L, 0L, str2.concat(" Попробуй обновиться ещё раз."));
            Intent intent = new Intent("com.kiberportal.lite.action.UPDATE_STATE_CHANGED");
            intent.setPackage(context.getPackageName());
            intent.putExtra("extra_version", "");
            context.sendBroadcast(intent);
            z80 z80Var = z80.a;
            z80.c(str2.concat(" Попытки исчерпаны (4)."));
            return new n70();
        }
        context.getClass();
        new tf(context).e5(true, str, 0L, 0L, str2.concat(" Повторим, когда появится сеть."));
        Intent intent2 = new Intent("com.kiberportal.lite.action.UPDATE_STATE_CHANGED");
        intent2.setPackage(context.getPackageName());
        intent2.putExtra("extra_version", "");
        context.sendBroadcast(intent2);
        z80 z80Var2 = z80.a;
        StringBuilder sbO = c40.o(str2, " Планируем повтор (попытка ");
        sbO.append(workerParameters.c + 1);
        sbO.append(" из 4).");
        z80.c(sbO.toString());
        return new o70();
    }
}
