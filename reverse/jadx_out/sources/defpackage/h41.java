package defpackage;

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h41 extends ea0 {
    public final /* synthetic */ int h;

    public h41(int i, Class cls, int i2, int i3, int i4) {
        this.h = i4;
        this.d = i;
        this.g = cls;
        this.f = i2;
        this.e = i3;
    }

    @Override // defpackage.ea0
    public final Object c(View view) {
        switch (this.h) {
            case 0:
                return Boolean.valueOf(p41.d(view));
            case 1:
                return p41.b(view);
            case 2:
                return r41.b(view);
            default:
                return Boolean.valueOf(p41.c(view));
        }
    }

    @Override // defpackage.ea0
    public final void d(View view, Object obj) {
        switch (this.h) {
            case 0:
                p41.j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                p41.h(view, (CharSequence) obj);
                break;
            case 2:
                r41.e(view, (CharSequence) obj);
                break;
            default:
                p41.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.ea0
    public final boolean g(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
