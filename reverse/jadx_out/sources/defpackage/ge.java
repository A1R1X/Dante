package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ge {
    public int a;
    public int b;
    public Object c;

    public ge(Context context, XmlResourceParser xmlResourceParser) throws Resources.NotFoundException {
        this.c = new ArrayList();
        this.b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), fn0.h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                this.b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new fj().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean a(long j) {
        int iHashCode = Long.hashCode(j);
        int i = this.b;
        while (true) {
            int i2 = iHashCode & i;
            long[] jArr = (long[]) this.c;
            long j2 = jArr[i2];
            if (j2 == 0) {
                jArr[i2] = j;
                int i3 = this.a + 1;
                this.a = i3;
                if (i3 * 2 > jArr.length) {
                    int length = jArr.length << 1;
                    this.c = new long[length];
                    this.b = length - 1;
                    this.a = 0;
                    for (long j3 : jArr) {
                        if (j3 != 0) {
                            a(j3);
                        }
                    }
                }
                return true;
            }
            if (j2 == j) {
                return false;
            }
            iHashCode = i2 + 1;
            i = this.b;
        }
    }

    public ge(int i) {
        switch (i) {
            case 3:
                this.c = new ge[256];
                this.a = 0;
                this.b = 0;
                break;
            default:
                this.c = new byte[32768];
                break;
        }
    }
}
