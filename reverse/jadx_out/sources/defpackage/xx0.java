package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xx0 {
    public static final String d = sb.i("SystemJobInfoConverter");
    public final ComponentName a;
    public final gq b;
    public final boolean c;

    public xx0(Context context, gq gqVar, boolean z) {
        this.b = gqVar;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.c = z;
    }
}
