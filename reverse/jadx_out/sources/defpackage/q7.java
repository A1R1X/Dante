package defpackage;

import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.widget.RemoteViews;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.UpdateActionReceiver;
import go.kiberportal.gojni.R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class q7 {
    public static final AtomicBoolean a;
    public static final AtomicBoolean b;
    public static final AtomicInteger c;

    static {
        ArrayList arrayList = lh0.a;
        a = new AtomicBoolean(false);
        b = new AtomicBoolean(false);
        c = new AtomicInteger(-1);
    }

    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Intent intent = new Intent("com.kiberportal.lite.action.UPDATE_STATE_CHANGED");
        intent.setPackage(applicationContext.getPackageName());
        intent.putExtra("extra_version", "");
        applicationContext.sendBroadcast(intent);
    }

    public static PendingIntent b(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.addFlags(872415232);
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, 201326592);
        activity.getClass();
        return activity;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set c(android.content.pm.PackageInfo r14) {
        /*
            java.lang.String r0 = ""
            if (r14 != 0) goto L7
            du r14 = defpackage.du.d
            return r14
        L7:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            r3 = 0
            if (r1 < r2) goto L24
            android.content.pm.SigningInfo r1 = defpackage.o0.d(r14)
            if (r1 == 0) goto L24
            boolean r2 = defpackage.o0.t(r1)
            if (r2 == 0) goto L1f
            android.content.pm.Signature[] r1 = defpackage.o0.v(r1)
            goto L25
        L1f:
            android.content.pm.Signature[] r1 = defpackage.o0.D(r1)
            goto L25
        L24:
            r1 = r3
        L25:
            if (r1 == 0) goto L2d
            int r2 = r1.length
            if (r2 != 0) goto L2b
            r1 = r3
        L2b:
            if (r1 != 0) goto L2f
        L2d:
            android.content.pm.Signature[] r1 = r14.signatures
        L2f:
            r14 = 0
            if (r1 != 0) goto L34
            android.content.pm.Signature[] r1 = new android.content.pm.Signature[r14]
        L34:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r4 = r1.length
            r5 = r14
        L3b:
            if (r5 >= r4) goto L9d
            r6 = r1[r5]
            java.lang.String r7 = "SHA-256"
            java.security.MessageDigest r7 = java.security.MessageDigest.getInstance(r7)     // Catch: java.lang.Throwable -> L86
            byte[] r6 = r6.toByteArray()     // Catch: java.lang.Throwable -> L86
            byte[] r6 = r7.digest(r6)     // Catch: java.lang.Throwable -> L86
            r6.getClass()     // Catch: java.lang.Throwable -> L86
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L86
            r7.<init>()     // Catch: java.lang.Throwable -> L86
            r7.append(r0)     // Catch: java.lang.Throwable -> L86
            int r8 = r6.length     // Catch: java.lang.Throwable -> L86
            r9 = r14
            r10 = r9
        L5b:
            if (r9 >= r8) goto L7e
            r11 = r6[r9]     // Catch: java.lang.Throwable -> L86
            r12 = 1
            int r10 = r10 + r12
            if (r10 <= r12) goto L66
            r7.append(r0)     // Catch: java.lang.Throwable -> L86
        L66:
            java.lang.Byte r11 = java.lang.Byte.valueOf(r11)     // Catch: java.lang.Throwable -> L86
            java.lang.String r13 = "%02x"
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch: java.lang.Throwable -> L86
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r12)     // Catch: java.lang.Throwable -> L86
            java.lang.String r11 = java.lang.String.format(r13, r11)     // Catch: java.lang.Throwable -> L86
            r7.append(r11)     // Catch: java.lang.Throwable -> L86
            int r9 = r9 + 1
            goto L5b
        L7e:
            r7.append(r0)     // Catch: java.lang.Throwable -> L86
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L86
            goto L8d
        L86:
            r6 = move-exception
            rq0 r7 = new rq0
            r7.<init>(r6)
            r6 = r7
        L8d:
            boolean r7 = r6 instanceof defpackage.rq0
            if (r7 == 0) goto L93
            r6 = r3
        L93:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L9a
            r2.add(r6)
        L9a:
            int r5 = r5 + 1
            goto L3b
        L9d:
            java.util.Set r14 = defpackage.ig.P0(r2)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7.c(android.content.pm.PackageInfo):java.util.Set");
    }

    public static void d(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            return;
        }
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        File[] fileArrListFiles = externalFilesDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                name.getClass();
                if (xw0.j0(name, "Киберпортал-", false) && rv.g0(file).equalsIgnoreCase("apk") && (pw0.s0(string) || !a40.a(file.getAbsolutePath(), string))) {
                    file.delete();
                }
            }
        }
    }

    public static void e(String str) {
        File[] fileArrListFiles;
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (parentFile == null || (fileArrListFiles = parentFile.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (!a40.a(file2.getAbsolutePath(), file.getAbsolutePath()) && rv.g0(file2).equalsIgnoreCase("apk")) {
                String name = file2.getName();
                name.getClass();
                if (xw0.j0(name, "Киберпортал-", false)) {
                    file2.delete();
                }
            }
        }
    }

    public static void f(Context context) throws IOException {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService(DownloadManager.class);
        if (downloadManager == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = downloadManager.query(new DownloadManager.Query());
        int i = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                    if (j != -1) {
                        int columnIndex = cursorQuery.getColumnIndex("title");
                        String string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : null;
                        String str = "";
                        if (string == null) {
                            string = "";
                        }
                        int columnIndex2 = cursorQuery.getColumnIndex("local_uri");
                        String string2 = columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : null;
                        if (string2 != null) {
                            str = string2;
                        }
                        if (!xw0.j0(string, "Киберпортал ", false)) {
                            if (pw0.l0(str, "/Android/data/" + context.getPackageName() + "/files/Download/Киберпортал-", false)) {
                            }
                        }
                        arrayList.add(Long.valueOf(j));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nf0.h(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            cursorQuery.close();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        z80 z80Var = z80.a;
        z80.c("Удаляем stale загрузки обновления Киберпортал: ".concat(ig.x0(arrayList, ",", null, 62)));
        int size = arrayList.size();
        long[] jArr = new long[size];
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            jArr[i] = ((Number) obj).longValue();
            i++;
        }
        downloadManager.remove(Arrays.copyOf(jArr, size));
    }

    public static int g(String str, String str2) {
        ArrayList arrayListM = m(str);
        ArrayList arrayListM2 = m(str2);
        int iMax = Math.max(arrayListM.size(), arrayListM2.size());
        int i = 0;
        while (i < iMax) {
            int iIntValue = ((Number) ((i < 0 || i >= arrayListM.size()) ? 0 : arrayListM.get(i))).intValue();
            int iIntValue2 = ((Number) ((i < 0 || i >= arrayListM2.size()) ? 0 : arrayListM2.get(i))).intValue();
            if (iIntValue != iIntValue2) {
                return iIntValue > iIntValue2 ? 1 : -1;
            }
            i++;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x02af A[Catch: all -> 0x0063, TryCatch #3 {all -> 0x0063, blocks: (B:11:0x004c, B:29:0x0084, B:32:0x00a6, B:35:0x00af, B:37:0x00bb, B:48:0x00dc, B:50:0x00e2, B:53:0x00eb, B:57:0x00fb, B:149:0x02a7, B:151:0x02af, B:152:0x02b7, B:45:0x00d3), top: B:192:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean h(android.content.Context r35, defpackage.u3 r36, java.io.File r37, long r38, long r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7.h(android.content.Context, u3, java.io.File, long, long):boolean");
    }

    public static String i(long j) {
        if (j <= 0) {
            return "0 B";
        }
        String[] strArr = {"B", "KB", "MB", "GB"};
        double d = j;
        int i = 0;
        while (d >= 1024.0d && i < 3) {
            d /= 1024.0d;
            i++;
        }
        if (i != 0) {
            return String.format(Locale.US, "%.1f %s", Arrays.copyOf(new Object[]{Double.valueOf(d), strArr[i]}, 2));
        }
        return ((long) d) + ' ' + strArr[i];
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0458 A[LOOP:0: B:167:0x0456->B:168:0x0458, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.f31 j(android.content.Context r58) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7.j(android.content.Context):f31");
    }

    public static String k(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "0.0" : str;
        } catch (Exception unused) {
            return "0.0";
        }
    }

    public static o7 l(Context context, File file) {
        PackageInfo packageArchiveInfo;
        if (file.exists() && file.length() >= 1048576) {
            int i = Build.VERSION.SDK_INT;
            PackageManager.PackageInfoFlags packageInfoFlagsOf = i >= 33 ? PackageManager.PackageInfoFlags.of(0L) : null;
            if (i >= 33) {
                PackageManager packageManager = context.getPackageManager();
                String absolutePath = file.getAbsolutePath();
                packageInfoFlagsOf.getClass();
                packageArchiveInfo = packageManager.getPackageArchiveInfo(absolutePath, packageInfoFlagsOf);
            } else {
                packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
            }
            if (packageArchiveInfo != null) {
                String str = packageArchiveInfo.packageName;
                if (str == null) {
                    str = "";
                }
                String str2 = packageArchiveInfo.versionName;
                String str3 = str2 != null ? str2 : "";
                o7 o7Var = new o7(str, str3);
                if (!pw0.s0(str) && !pw0.s0(str3)) {
                    return o7Var;
                }
            }
        }
        return null;
    }

    public static ArrayList m(String str) {
        List listB0 = pw0.B0(str, new char[]{'.', '-', '_'}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            Integer numZ = ww0.Z((String) it.next());
            if (numZ != null) {
                arrayList.add(numZ);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x020e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5 A[Catch: all -> 0x00b5, Exception -> 0x00fd, TryCatch #7 {Exception -> 0x00fd, all -> 0x00b5, blocks: (B:18:0x0077, B:25:0x00a6, B:27:0x00b0, B:37:0x00d1, B:39:0x00d5, B:43:0x00df, B:48:0x00eb, B:31:0x00bc, B:36:0x00cd), top: B:194:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean n(android.content.Context r27, defpackage.u3 r28, java.lang.String r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7.n(android.content.Context, u3, java.lang.String):boolean");
    }

    public static ug0 o(Context context, tf tfVar) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            String strK = k(context);
            int i = 0;
            c31 c31Var = new c31("^Киберпортал-(.+?)(?:-\\d+)?\\.apk$", 0);
            File[] fileArrListFiles = externalFilesDir.listFiles();
            if (fileArrListFiles != null) {
                vv vvVarE = hs0.E(new vv(fileArrListFiles.length == 0 ? cu.a : new p8(0, fileArrListFiles), true, new j7(0)), new k7(c31Var, strK, context, i));
                l7 l7Var = new l7(0);
                ArrayList arrayList = new ArrayList();
                Iterator it = vvVarE.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, l7Var);
                }
                Iterator it2 = arrayList.iterator();
                ug0 ug0Var = (ug0) (!it2.hasNext() ? null : it2.next());
                if (ug0Var != null) {
                    String absolutePath = ((File) ug0Var.d).getAbsolutePath();
                    String str = (String) ug0Var.e;
                    tfVar.M4(absolutePath);
                    tfVar.N4(str);
                    d(context, absolutePath);
                    z80 z80Var = z80.a;
                    z80.c("Восстановили скачанное обновление из файлов: version=" + str + ", path=" + absolutePath);
                    return new ug0(absolutePath, str);
                }
            }
        }
        return null;
    }

    public static void p(Context context, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            p0.k();
            NotificationChannel notificationChannelE = p0.e();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelE);
            }
        }
        if (i >= 33 ? context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 : je0.a(new oe0(context).a)) {
            new oe0(context).a(2201);
            PendingIntent pendingIntentB = b(context, 5007);
            Intent intent = new Intent(context, (Class<?>) UpdateActionReceiver.class);
            intent.setAction("com.kiberportal.lite.action.INSTALL_UPDATE");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 5003, intent, 201326592);
            broadcast.getClass();
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notification_update_ready);
            remoteViews.setTextViewText(R.id.tv_update_title, "Киберпортал " + str + " готова");
            remoteViews.setTextViewText(R.id.tv_update_subtitle, "Нажми, чтобы установить обновление");
            remoteViews.setOnClickPendingIntent(R.id.notification_root, broadcast);
            zd0 zd0Var = new zd0(context, "nova_updates");
            zd0Var.q.icon = R.drawable.ic_qs_portal;
            zd0Var.e = zd0.b("Обновление Киберпортал загружено");
            zd0Var.f = zd0.b("Версия " + str + " готова к установке.");
            zd0Var.d(new g81(29, (byte) 0));
            zd0Var.m = remoteViews;
            zd0Var.n = remoteViews;
            zd0Var.h = 0;
            zd0Var.c(16, true);
            zd0Var.g = pendingIntentB;
            Notification notificationA = zd0Var.a();
            notificationA.getClass();
            oe0 oe0Var = new oe0(context);
            Bundle bundle = notificationA.extras;
            if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                oe0Var.a.notify(null, 2202, notificationA);
                return;
            }
            ke0 ke0Var = new ke0(context.getPackageName(), 2202, notificationA);
            synchronized (oe0.e) {
                try {
                    if (oe0.f == null) {
                        oe0.f = new ne0(context.getApplicationContext());
                    }
                    oe0.f.b.obtainMessage(0, ke0Var).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            oe0Var.a.cancel(null, 2202);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.n7 q(android.content.Context r9, java.io.File r10, java.lang.String r11, java.lang.String r12) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7.q(android.content.Context, java.io.File, java.lang.String, java.lang.String):n7");
    }
}
