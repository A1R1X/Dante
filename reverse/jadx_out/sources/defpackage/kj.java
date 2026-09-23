package defpackage;

import android.content.Context;
import android.widget.TextView;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.SettingsActivity;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kj extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(ConstraintTrackingWorker constraintTrackingWorker, r70 r70Var, s00 s00Var, la1 la1Var, ok okVar) {
        super(2, okVar);
        this.h = 1;
        this.l = constraintTrackingWorker;
        this.m = r70Var;
        this.j = s00Var;
        this.k = la1Var;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        switch (i) {
            case 0:
                return ((kj) k((ok) obj2, (jl) obj)).m(r21Var);
            case 1:
                return ((kj) k((ok) obj2, (jl) obj)).m(r21Var);
            case 2:
                return ((kj) k((ok) obj2, (aw) obj)).m(r21Var);
            case 3:
                return ((kj) k((ok) obj2, (jl) obj)).m(r21Var);
            case 4:
                return ((kj) k((ok) obj2, (jl) obj)).m(r21Var);
            default:
                return ((kj) k((ok) obj2, (jl) obj)).m(r21Var);
        }
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (i) {
            case 0:
                return new kj((s00) this.j, (la1) obj4, (AtomicInteger) obj3, (i70) obj2, okVar, 0);
            case 1:
                return new kj((ConstraintTrackingWorker) obj3, (r70) obj2, (s00) this.j, (la1) obj4, okVar);
            case 2:
                kj kjVar = new kj((WorkDatabase_Impl) obj4, (String[]) obj3, (ma1) obj2, okVar, 2);
                kjVar.j = obj;
                return kjVar;
            case 3:
                return new kj((Context) this.j, (vq) obj4, (String) obj3, (DnsSettingsActivity) obj2, okVar, 3);
            case 4:
                kj kjVar2 = new kj((SettingsActivity) obj4, (TextView) obj3, (TextView) obj2, okVar, 4);
                kjVar2.j = obj;
                return kjVar2;
            default:
                return new kj((r70) this.j, (la1) obj4, (z91) obj3, (Context) obj2, okVar, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028a  */
    @Override // defpackage.pk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj(Object obj, Object obj2, Object obj3, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj(Object obj, Object obj2, Object obj3, Object obj4, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }
}
