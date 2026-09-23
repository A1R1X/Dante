package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls implements ix0 {
    public final /* synthetic */ Object d;

    public /* synthetic */ ls(Object obj) {
        this.d = obj;
    }

    @Override // defpackage.ix0
    public jx0 a(hx0 hx0Var) {
        Context context = (Context) this.d;
        String str = hx0Var.b;
        r5 r5Var = hx0Var.c;
        r5Var.getClass();
        if (str != null && str.length() != 0) {
            return new ny(context, str, r5Var, true, true);
        }
        s7.h("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    public boolean b(g81 g81Var, int i, Bundle bundle) {
        ek g81Var2;
        o5 o5Var = (o5) this.d;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((p30) g81Var.e).d();
                Parcelable parcelable = (Parcelable) ((p30) g81Var.e).b();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        p30 p30Var = (p30) g81Var.e;
        ClipData clipData = new ClipData(p30Var.a(), new ClipData.Item(p30Var.c()));
        if (i2 >= 31) {
            g81Var2 = new g81(clipData, 2);
        } else {
            fk fkVar = new fk();
            fkVar.e = clipData;
            fkVar.f = 2;
            g81Var2 = fkVar;
        }
        g81Var2.m(p30Var.e());
        g81Var2.setExtras(bundle);
        return w41.h(o5Var, g81Var2.build()) == null;
    }
}
