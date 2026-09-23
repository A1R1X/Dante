package com.kiberportal.lite;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.kiberportal.lite.DiagnosticsCrashCatcher;
import defpackage.o8;
import defpackage.rd;
import defpackage.rv;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DiagnosticsCrashCatcher extends ContentProvider {
    public static final /* synthetic */ int d = 0;

    public static void a(File file, String str, Throwable th) throws IOException {
        List<StackTraceElement> listA0;
        StringBuilder sb = new StringBuilder("thread=");
        sb.append(str);
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; th != null && i < 3; i++) {
            if (i > 0) {
                sb2.append("причина: ");
            }
            sb2.append(th.getClass().getName());
            sb2.append(": ");
            String message = th.getMessage();
            if (message == null) {
                message = "-";
            }
            sb2.append(message);
            sb2.append('\n');
            StackTraceElement[] stackTrace = th.getStackTrace();
            stackTrace.getClass();
            if (6 >= stackTrace.length) {
                listA0 = o8.a0(stackTrace);
            } else {
                ArrayList arrayList = new ArrayList(6);
                int i2 = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    arrayList.add(stackTraceElement);
                    i2++;
                    if (i2 == 6) {
                        break;
                    }
                }
                listA0 = arrayList;
            }
            for (StackTraceElement stackTraceElement2 : listA0) {
                sb2.append("  at ");
                sb2.append(stackTraceElement2.getClassName());
                sb2.append('.');
                sb2.append(stackTraceElement2.getMethodName());
                sb2.append(':');
                sb2.append(stackTraceElement2.getLineNumber());
                sb2.append('\n');
            }
            th = th.getCause();
        }
        sb.append(sb2.toString());
        rv.j0(file, sb.toString(), rd.a);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        final Context applicationContext;
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(this) { // from class: zo
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    Context context2 = applicationContext;
                    int i = DiagnosticsCrashCatcher.d;
                    try {
                        File file = new File(context2.getFilesDir(), "nova_last_crash.txt");
                        String name = thread.getName();
                        name.getClass();
                        th.getClass();
                        DiagnosticsCrashCatcher.a(file, name, th);
                    } catch (Throwable unused) {
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }
}
