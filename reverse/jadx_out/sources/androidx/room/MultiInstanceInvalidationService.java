package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.bd0;
import defpackage.cd0;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int d;
    public final LinkedHashMap e = new LinkedHashMap();
    public final cd0 f = new cd0(this);
    public final bd0 g = new bd0(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return this.g;
    }
}
