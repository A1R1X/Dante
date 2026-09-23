package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ow implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ yh d;
    public final /* synthetic */ int e;

    public /* synthetic */ ow(String str, Context context, yh yhVar, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = context;
        this.d = yhVar;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        int i2 = this.e;
        yh yhVar = this.d;
        Context context = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                return rw.a(str, context, yhVar, i2);
            default:
                try {
                    return rw.a(str, context, yhVar, i2);
                } catch (Throwable unused) {
                    return new qw(-3);
                }
        }
    }
}
