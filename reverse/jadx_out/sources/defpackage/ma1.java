package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ma1 implements Callable {
    public final /* synthetic */ vq0 a;
    public final /* synthetic */ na1 b;

    public ma1(na1 na1Var, vq0 vq0Var) {
        this.b = na1Var;
        this.a = vq0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean boolValueOf;
        Cursor cursorM = ((WorkDatabase_Impl) this.b.a).m(this.a);
        try {
            if (cursorM.moveToFirst()) {
                boolValueOf = Boolean.valueOf(cursorM.getInt(0) != 0);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            cursorM.close();
            return boolValueOf;
        } catch (Throwable th) {
            cursorM.close();
            throw th;
        }
    }

    public final void finalize() {
        this.a.l();
    }
}
