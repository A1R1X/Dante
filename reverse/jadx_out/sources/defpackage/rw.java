package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class rw {
    public static final os a = new os(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final zu0 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new up0());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new zu0();
    }

    public static qw a(String str, Context context, yh yhVar, int i) {
        os osVar = a;
        Typeface typeface = (Typeface) osVar.a(str);
        if (typeface != null) {
            return new qw(typeface);
        }
        try {
            ir irVarE = jc1.E(context, yhVar);
            xw[] xwVarArr = (xw[]) irVarE.e;
            int i2 = irVarE.d;
            int i3 = 1;
            if (i2 != 0) {
                i3 = i2 != 1 ? -3 : -2;
            } else if (xwVarArr != null && xwVarArr.length != 0) {
                int length = xwVarArr.length;
                i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    int i5 = xwVarArr[i4].e;
                    if (i5 == 0) {
                        i4++;
                    } else if (i5 >= 0) {
                        i3 = i5;
                    }
                }
            }
            if (i3 != 0) {
                return new qw(i3);
            }
            Typeface typefaceL = a21.a.l(context, xwVarArr, i);
            if (typefaceL == null) {
                return new qw(-3);
            }
            osVar.b(str, typefaceL);
            return new qw(typefaceL);
        } catch (PackageManager.NameNotFoundException unused) {
            return new qw(-1);
        }
    }
}
