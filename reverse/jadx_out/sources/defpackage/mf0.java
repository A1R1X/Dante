package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mf0 implements nl0, hq, nc, j1 {
    public static mf0 e;
    public Object d;

    public mf0(int i) {
        switch (i) {
            case 5:
                this.d = new Object();
                new Handler(Looper.getMainLooper(), new dv0(this));
                break;
            default:
                this.d = new LinkedHashSet();
                break;
        }
    }

    public static void b(jy jyVar) {
        SQLiteDatabase sQLiteDatabase = jyVar.d;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public static sa f(jy jyVar) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new by0("work_spec_id", "TEXT", true, 1, null, 1));
        map.put("prerequisite_id", new by0("prerequisite_id", "TEXT", true, 2, null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new cy0("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new cy0("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new ey0("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new ey0("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        fy0 fy0Var = new fy0("Dependency", map, hashSet, hashSet2);
        fy0 fy0VarA = fy0.a(jyVar, "Dependency");
        if (!fy0Var.equals(fy0VarA)) {
            return new sa(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + fy0Var + "\n Found:\n" + fy0VarA);
        }
        HashMap map2 = new HashMap(32);
        map2.put("id", new by0("id", "TEXT", true, 1, null, 1));
        map2.put("state", new by0("state", "INTEGER", true, 0, null, 1));
        map2.put("worker_class_name", new by0("worker_class_name", "TEXT", true, 0, null, 1));
        map2.put("input_merger_class_name", new by0("input_merger_class_name", "TEXT", true, 0, null, 1));
        map2.put("input", new by0("input", "BLOB", true, 0, null, 1));
        map2.put("output", new by0("output", "BLOB", true, 0, null, 1));
        map2.put("initial_delay", new by0("initial_delay", "INTEGER", true, 0, null, 1));
        map2.put("interval_duration", new by0("interval_duration", "INTEGER", true, 0, null, 1));
        map2.put("flex_duration", new by0("flex_duration", "INTEGER", true, 0, null, 1));
        map2.put("run_attempt_count", new by0("run_attempt_count", "INTEGER", true, 0, null, 1));
        map2.put("backoff_policy", new by0("backoff_policy", "INTEGER", true, 0, null, 1));
        map2.put("backoff_delay_duration", new by0("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        map2.put("last_enqueue_time", new by0("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        map2.put("minimum_retention_duration", new by0("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        map2.put("schedule_requested_at", new by0("schedule_requested_at", "INTEGER", true, 0, null, 1));
        map2.put("run_in_foreground", new by0("run_in_foreground", "INTEGER", true, 0, null, 1));
        map2.put("out_of_quota_policy", new by0("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        map2.put("period_count", new by0("period_count", "INTEGER", true, 0, "0", 1));
        map2.put("generation", new by0("generation", "INTEGER", true, 0, "0", 1));
        map2.put("next_schedule_time_override", new by0("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        map2.put("next_schedule_time_override_generation", new by0("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        map2.put("stop_reason", new by0("stop_reason", "INTEGER", true, 0, "-256", 1));
        map2.put("trace_tag", new by0("trace_tag", "TEXT", false, 0, null, 1));
        map2.put("required_network_type", new by0("required_network_type", "INTEGER", true, 0, null, 1));
        map2.put("required_network_request", new by0("required_network_request", "BLOB", true, 0, "x''", 1));
        map2.put("requires_charging", new by0("requires_charging", "INTEGER", true, 0, null, 1));
        map2.put("requires_device_idle", new by0("requires_device_idle", "INTEGER", true, 0, null, 1));
        map2.put("requires_battery_not_low", new by0("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        map2.put("requires_storage_not_low", new by0("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        map2.put("trigger_content_update_delay", new by0("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        map2.put("trigger_max_content_delay", new by0("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        map2.put("content_uri_triggers", new by0("content_uri_triggers", "BLOB", true, 0, null, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new ey0("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new ey0("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        fy0 fy0Var2 = new fy0("WorkSpec", map2, hashSet3, hashSet4);
        fy0 fy0VarA2 = fy0.a(jyVar, "WorkSpec");
        if (!fy0Var2.equals(fy0VarA2)) {
            return new sa(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + fy0Var2 + "\n Found:\n" + fy0VarA2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new by0("tag", "TEXT", true, 1, null, 1));
        map3.put("work_spec_id", new by0("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new cy0("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new ey0("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        fy0 fy0Var3 = new fy0("WorkTag", map3, hashSet5, hashSet6);
        fy0 fy0VarA3 = fy0.a(jyVar, "WorkTag");
        if (!fy0Var3.equals(fy0VarA3)) {
            return new sa(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + fy0Var3 + "\n Found:\n" + fy0VarA3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new by0("work_spec_id", "TEXT", true, 1, null, 1));
        map4.put("generation", new by0("generation", "INTEGER", true, 2, "0", 1));
        map4.put("system_id", new by0("system_id", "INTEGER", true, 0, null, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new cy0("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        fy0 fy0Var4 = new fy0("SystemIdInfo", map4, hashSet7, new HashSet(0));
        fy0 fy0VarA4 = fy0.a(jyVar, "SystemIdInfo");
        if (!fy0Var4.equals(fy0VarA4)) {
            return new sa(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + fy0Var4 + "\n Found:\n" + fy0VarA4);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new by0("name", "TEXT", true, 1, null, 1));
        map5.put("work_spec_id", new by0("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new cy0("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new ey0("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        fy0 fy0Var5 = new fy0("WorkName", map5, hashSet8, hashSet9);
        fy0 fy0VarA5 = fy0.a(jyVar, "WorkName");
        if (!fy0Var5.equals(fy0VarA5)) {
            return new sa(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + fy0Var5 + "\n Found:\n" + fy0VarA5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new by0("work_spec_id", "TEXT", true, 1, null, 1));
        map6.put("progress", new by0("progress", "BLOB", true, 0, null, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new cy0("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        fy0 fy0Var6 = new fy0("WorkProgress", map6, hashSet10, new HashSet(0));
        fy0 fy0VarA6 = fy0.a(jyVar, "WorkProgress");
        if (!fy0Var6.equals(fy0VarA6)) {
            return new sa(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + fy0Var6 + "\n Found:\n" + fy0VarA6);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new by0("key", "TEXT", true, 1, null, 1));
        map7.put("long_value", new by0("long_value", "INTEGER", false, 0, null, 1));
        fy0 fy0Var7 = new fy0("Preference", map7, new HashSet(0), new HashSet(0));
        fy0 fy0VarA7 = fy0.a(jyVar, "Preference");
        if (fy0Var7.equals(fy0VarA7)) {
            return new sa(true, (String) null);
        }
        return new sa(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + fy0Var7 + "\n Found:\n" + fy0VarA7);
    }

    @Override // defpackage.j1
    public boolean a(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.d;
        if (!swipeDismissBehavior.r(view)) {
            return false;
        }
        WeakHashMap weakHashMap = w41.a;
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.d;
        view.offsetLeftAndRight((!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        return true;
    }

    @Override // defpackage.hq
    public List c(String str) throws UnknownHostException {
        str.getClass();
        InetAddress[] allByName = ((Network) this.d).getAllByName(str);
        allByName.getClass();
        return o8.a0(allByName);
    }

    @Override // defpackage.nl0
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.nl0
    public void e(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.d).setResultCode(i);
    }

    @Override // defpackage.nc
    public void onCancel() {
        ((sv0) this.d).a();
    }

    public /* synthetic */ mf0(Object obj) {
        this.d = obj;
    }
}
