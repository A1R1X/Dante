package defpackage;

import android.content.SharedPreferences;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class gg0 implements cc {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static String b(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String c(String str, char c) {
        return pw0.L0(pw0.H0(str, c)).toString();
    }

    public static String d(String str, String str2) {
        str.getClass();
        return pw0.L0(str2).toString();
    }

    public static String e(String str, String str2, String str3) {
        return pw0.y0(pw0.x0(pw0.L0(str).toString(), str2), str3);
    }

    public static String f(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String g(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String h(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static String i(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String j(Locale locale, String str, Locale locale2) {
        locale.getClass();
        String lowerCase = str.toLowerCase(locale2);
        lowerCase.getClass();
        return lowerCase;
    }

    public static StringBuilder k(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void l(SharedPreferences sharedPreferences, String str, boolean z) {
        sharedPreferences.edit().putBoolean(str, z).commit();
    }

    public static void m(Exception exc, StringBuilder sb) {
        sb.append(exc.getMessage());
        z80.c(sb.toString());
    }

    public static /* synthetic */ void n(Object obj) {
        if (obj == null) {
            return;
        }
        s7.m();
    }

    public static void o(String str, String str2, String str3) {
        z80.c(str + str2 + str3);
    }

    public static void p(String str, ArrayList arrayList) {
        arrayList.add(pw0.L0(str).toString());
    }

    public static void q(Throwable th, StringBuilder sb) {
        sb.append(th.getMessage());
        z80.c(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(FileLock fileLock) throws Exception {
        boolean zIsTerminated;
        if (fileLock instanceof AutoCloseable) {
            fileLock.close();
            return;
        }
        if (!(fileLock instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) fileLock;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static String s(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int u(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] v(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }
}
