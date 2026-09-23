package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class ip extends oo {
    public int m;

    public ip(o81 o81Var) {
        super(o81Var);
        if (o81Var instanceof x00) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.oo
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ko koVar = (ko) obj;
            koVar.a(koVar);
        }
    }
}
