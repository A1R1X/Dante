package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import defpackage.ln0;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {
    public final int d;
    public final int e;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ln0.t);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
