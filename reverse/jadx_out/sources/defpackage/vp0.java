package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.SQLException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vp0 extends tc0 {
    public final /* synthetic */ int c = 1;
    public final Context d;

    public vp0(Context context) {
        super(9, 10);
        this.d = context;
    }

    @Override // defpackage.tc0
    public final void a(jy jyVar) throws SQLException {
        int i = this.c;
        Context context = this.d;
        switch (i) {
            case 0:
                if (this.b >= 10) {
                    jyVar.z(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                jyVar.d.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    jyVar.e();
                    try {
                        jyVar.z(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        jyVar.z(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        jyVar.D();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i2 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i3 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    jyVar.e();
                    try {
                        jyVar.z(new Object[]{"next_job_scheduler_id", Integer.valueOf(i2)});
                        jyVar.z(new Object[]{"next_alarm_manager_id", Integer.valueOf(i3)});
                        sharedPreferences2.edit().clear().apply();
                        jyVar.D();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public vp0(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }
}
