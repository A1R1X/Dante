package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class oe0 {
    public static String c;
    public static ne0 f;
    public final NotificationManager a;
    public static final Object b = new Object();
    public static HashSet d = new HashSet();
    public static final Object e = new Object();

    public oe0(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }

    public final void a(int i) {
        this.a.cancel(null, i);
    }
}
