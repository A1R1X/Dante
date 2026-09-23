package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dd extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((SwitchCompat) obj).C);
            case 6:
                return Float.valueOf(s51.a.u((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                gd gdVar = (gd) obj;
                PointF pointF = (PointF) obj2;
                gdVar.getClass();
                gdVar.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                gdVar.b = iRound;
                int i = gdVar.f + 1;
                gdVar.f = i;
                if (i == gdVar.g) {
                    s51.a(gdVar.e, gdVar.a, iRound, gdVar.c, gdVar.d);
                    gdVar.f = 0;
                    gdVar.g = 0;
                    break;
                }
                break;
            case 1:
                gd gdVar2 = (gd) obj;
                PointF pointF2 = (PointF) obj2;
                gdVar2.getClass();
                gdVar2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                gdVar2.d = iRound2;
                int i2 = gdVar2.g + 1;
                gdVar2.g = i2;
                if (gdVar2.f == i2) {
                    s51.a(gdVar2.e, gdVar2.a, gdVar2.b, gdVar2.c, iRound2);
                    gdVar2.f = 0;
                    gdVar2.g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                s51.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                s51.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                s51.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 6:
                float fFloatValue = ((Float) obj2).floatValue();
                s51.a.M((View) obj, fFloatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
