package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg implements gz {
    public final /* synthetic */ int d;

    public /* synthetic */ wg(int i) {
        this.d = i;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        xg xgVar;
        switch (this.d) {
            case 0:
                String str = (String) obj;
                zk zkVar = (zk) obj2;
                str.getClass();
                zkVar.getClass();
                if (str.length() == 0) {
                    return zkVar.toString();
                }
                return str + ", " + zkVar;
            default:
                bl blVar = (bl) obj;
                zk zkVar2 = (zk) obj2;
                blVar.getClass();
                zkVar2.getClass();
                bl blVarP = blVar.p(zkVar2.getKey());
                yt ytVar = yt.d;
                if (blVarP == ytVar) {
                    return zkVar2;
                }
                vs vsVar = vs.d;
                fl flVar = (fl) blVarP.l(vsVar);
                if (flVar == null) {
                    xgVar = new xg(zkVar2, blVarP);
                } else {
                    bl blVarP2 = blVarP.p(vsVar);
                    if (blVarP2 == ytVar) {
                        return new xg(flVar, zkVar2);
                    }
                    xgVar = new xg(flVar, new xg(zkVar2, blVarP2));
                }
                return xgVar;
        }
    }
}
