package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.lifecycle.a;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class h60 extends Service implements f60 {
    public final ga1 d;

    public h60() {
        ga1 ga1Var = new ga1();
        ga1Var.a = new a(this);
        ga1Var.b = new Handler();
        this.d = ga1Var;
    }

    @Override // defpackage.f60
    public final a e() {
        return (a) this.d.a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        this.d.x(z50.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.d.x(z50.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        z50 z50Var = z50.ON_STOP;
        ga1 ga1Var = this.d;
        ga1Var.x(z50Var);
        ga1Var.x(z50.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        this.d.x(z50.ON_START);
        super.onStart(intent, i);
    }
}
