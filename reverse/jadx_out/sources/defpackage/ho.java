package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ho implements gs0 {
    public final CharSequence a;
    public final int b;
    public final gz c;

    public ho(CharSequence charSequence, int i, gz gzVar) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = gzVar;
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        return new go(this);
    }
}
