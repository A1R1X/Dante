package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class er0 extends pk implements aw {
    public final aw g;
    public final bl h;
    public final int i;
    public bl j;
    public ok k;

    public er0(aw awVar, bl blVar) {
        super(bh.f, yt.d);
        this.g = awVar;
        this.h = blVar;
        this.i = ((Number) blVar.h(0, cl.h)).intValue();
    }

    @Override // defpackage.pk, defpackage.ll
    public final ll c() {
        ok okVar = this.k;
        if (okVar instanceof ll) {
            return (ll) okVar;
        }
        return null;
    }

    @Override // defpackage.pk, defpackage.ok
    public final bl e() {
        bl blVar = this.j;
        return blVar == null ? yt.d : blVar;
    }

    @Override // defpackage.aw
    public final Object i(Object obj, ok okVar) {
        try {
            Object objO = o(okVar, obj);
            return objO == kl.d ? objO : r21.a;
        } catch (Throwable th) {
            this.j = new rr(okVar.e(), th);
            throw th;
        }
    }

    @Override // defpackage.pk
    public final StackTraceElement l() {
        return null;
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        Throwable thA = sq0.a(obj);
        if (thA != null) {
            this.j = new rr(e(), thA);
        }
        ok okVar = this.k;
        if (okVar != null) {
            okVar.f(obj);
        }
        return kl.d;
    }

    public final Object o(ok okVar, Object obj) {
        bl blVarE = okVar.e();
        a40.p(blVarE);
        bl blVar = this.j;
        if (blVar != blVarE) {
            if (blVar instanceof rr) {
                throw new IllegalStateException(qw0.X("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((rr) blVar).d + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) blVarE.h(0, new hr0(this))).intValue() != this.i) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.h + ",\n\t\tbut emission happened in " + blVarE + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.j = blVarE;
        }
        this.k = okVar;
        hz hzVar = gr0.a;
        aw awVar = this.g;
        awVar.getClass();
        Object objA = hzVar.a(awVar, obj, this);
        if (!a40.a(objA, kl.d)) {
            this.k = null;
        }
        return objA;
    }
}
