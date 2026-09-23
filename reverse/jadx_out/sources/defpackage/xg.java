package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xg implements bl, Serializable {
    public final bl d;
    public final zk e;

    public xg(zk zkVar, bl blVar) {
        blVar.getClass();
        zkVar.getClass();
        this.d = blVar;
        this.e = zkVar;
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof xg) {
            xg xgVar = (xg) obj;
            int i = 2;
            xg xgVar2 = xgVar;
            int i2 = 2;
            while (true) {
                bl blVar = xgVar2.d;
                xgVar2 = blVar instanceof xg ? (xg) blVar : null;
                if (xgVar2 == null) {
                    break;
                }
                i2++;
            }
            xg xgVar3 = this;
            while (true) {
                bl blVar2 = xgVar3.d;
                xgVar3 = blVar2 instanceof xg ? (xg) blVar2 : null;
                if (xgVar3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    zk zkVar = this.e;
                    if (!a40.a(xgVar.l(zkVar.getKey()), zkVar)) {
                        zA = false;
                        break;
                    }
                    bl blVar3 = this.d;
                    if (!(blVar3 instanceof xg)) {
                        blVar3.getClass();
                        zk zkVar2 = (zk) blVar3;
                        zA = a40.a(xgVar.l(zkVar2.getKey()), zkVar2);
                        break;
                    }
                    this = (xg) blVar3;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.bl
    public final Object h(Object obj, gz gzVar) {
        return gzVar.g(this.d.h(obj, gzVar), this.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + this.d.hashCode();
    }

    @Override // defpackage.bl
    public final bl j(bl blVar) {
        blVar.getClass();
        return blVar == yt.d ? this : (bl) blVar.h(this, new wg(1));
    }

    @Override // defpackage.bl
    public final zk l(al alVar) {
        alVar.getClass();
        while (true) {
            zk zkVarL = this.e.l(alVar);
            if (zkVarL != null) {
                return zkVarL;
            }
            bl blVar = this.d;
            if (!(blVar instanceof xg)) {
                return blVar.l(alVar);
            }
            this = (xg) blVar;
        }
    }

    @Override // defpackage.bl
    public final bl p(al alVar) {
        alVar.getClass();
        zk zkVar = this.e;
        zk zkVarL = zkVar.l(alVar);
        bl blVar = this.d;
        if (zkVarL != null) {
            return blVar;
        }
        bl blVarP = blVar.p(alVar);
        return blVarP == blVar ? this : blVarP == yt.d ? zkVar : new xg(zkVar, blVarP);
    }

    public final String toString() {
        return c40.l(new StringBuilder("["), (String) h("", new wg(0)), ']');
    }
}
