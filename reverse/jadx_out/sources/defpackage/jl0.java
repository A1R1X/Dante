package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class jl0 {
    public static final String a = sb.i("ProcessUtils");

    public static final boolean a(Context context, ai aiVar) {
        String strD;
        Object next;
        Object objInvoke;
        context.getClass();
        aiVar.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            strD = s3.d();
        } else {
            strD = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, ba1.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                objInvoke = declaredMethod.invoke(null, null);
                objInvoke.getClass();
            } catch (Throwable th) {
                sb.g().d(a, "Unable to check ActivityThread for processName", th);
            }
            if (objInvoke instanceof String) {
                strD = (String) objInvoke;
            } else {
                int iMyPid = Process.myPid();
                Object systemService = context.getSystemService("activity");
                systemService.getClass();
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    Iterator<T> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((ActivityManager.RunningAppProcessInfo) next).pid == iMyPid) {
                            break;
                        }
                    }
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                    if (runningAppProcessInfo != null) {
                        strD = runningAppProcessInfo.processName;
                    }
                }
            }
        }
        return a40.a(strD, context.getApplicationInfo().processName);
    }
}
