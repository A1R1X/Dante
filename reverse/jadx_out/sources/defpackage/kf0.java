package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kf0 {
    public boolean a;
    public UUID b;
    public la1 c;
    public final LinkedHashSet d;
    public final /* synthetic */ int e;

    public kf0(int i, Class cls) {
        this.e = i;
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = this.b.toString();
        string.getClass();
        this.c = new la1(string, 0, cls.getName(), (String) null, (pm) null, (pm) null, 0L, 0L, 0L, (vj) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, (String) null, 16777210);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(na0.U(1));
        o8.Y(strArr, linkedHashSet);
        this.d = linkedHashSet;
    }

    public final ja1 a() {
        ja1 lf0Var;
        int i = this.e;
        LinkedHashSet linkedHashSet = this.d;
        switch (i) {
            case 0:
                if (!this.a || !this.c.j.d) {
                    lf0Var = new lf0(this.b, this.c, linkedHashSet);
                    break;
                } else {
                    s7.h("Cannot set backoff criteria on an idle mode job");
                    lf0Var = null;
                    break;
                }
                break;
            default:
                if (this.a && this.c.j.d) {
                    s7.h("Cannot set backoff criteria on an idle mode job");
                } else {
                    la1 la1Var = this.c;
                    if (!la1Var.q) {
                        lf0Var = new zg0(this.b, la1Var, linkedHashSet);
                        break;
                    } else {
                        s7.h("PeriodicWorkRequests cannot be expedited");
                    }
                }
                lf0Var = null;
                break;
        }
        vj vjVar = this.c.j;
        boolean z = !vjVar.i.isEmpty() || vjVar.e || vjVar.c || vjVar.d;
        la1 la1Var2 = this.c;
        if (la1Var2.q) {
            if (z) {
                s7.h("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (la1Var2.g > 0) {
                s7.h("Expedited jobs cannot be delayed");
                return null;
            }
        }
        if (la1Var2.x == null) {
            List listC0 = pw0.C0(la1Var2.c, new String[]{"."});
            String strJ0 = listC0.size() == 1 ? (String) listC0.get(0) : (String) ig.y0(listC0);
            if (strJ0.length() > 127) {
                strJ0 = pw0.J0(strJ0, 127);
            }
            la1Var2.x = strJ0;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        string.getClass();
        la1 la1Var3 = this.c;
        la1Var3.getClass();
        ja1 ja1Var = lf0Var;
        this.c = new la1(string, la1Var3.b, la1Var3.c, la1Var3.d, new pm(la1Var3.e), new pm(la1Var3.f), la1Var3.g, la1Var3.h, la1Var3.i, new vj(la1Var3.j), la1Var3.k, la1Var3.l, la1Var3.m, la1Var3.n, la1Var3.o, la1Var3.p, la1Var3.q, la1Var3.r, la1Var3.s, la1Var3.u, la1Var3.v, la1Var3.w, la1Var3.x, 524288);
        return ja1Var;
    }
}
