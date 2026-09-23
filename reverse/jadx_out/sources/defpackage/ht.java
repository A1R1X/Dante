package defpackage;

import android.text.Editable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ht extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile ht b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new pv0(cls, charSequence) : super.newEditable(charSequence);
    }
}
