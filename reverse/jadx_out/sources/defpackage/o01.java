package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class o01 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o01(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object rq0Var;
        Object rq0Var2;
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                m01 m01Var = (m01) obj2;
                ug0 ug0Var = (ug0) obj;
                String str = (String) ug0Var.d;
                int iIntValue = ((Number) ug0Var.e).intValue();
                try {
                    Socket socket = new Socket();
                    try {
                        socket.connect(new InetSocketAddress(str, iIntValue), 6000);
                        boolean zIsConnected = socket.isConnected();
                        socket.close();
                        rq0Var = Boolean.valueOf(zIsConnected);
                    } finally {
                    }
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                Object obj3 = Boolean.FALSE;
                if (rq0Var instanceof rq0) {
                    rq0Var = obj3;
                }
                if (((Boolean) rq0Var).booleanValue()) {
                    return m01Var;
                }
                return null;
            case 1:
                m01 m01Var2 = (m01) obj2;
                te0 te0Var = (te0) obj;
                String str2 = m01Var2.e;
                try {
                    yh yhVar = new yh(4);
                    yhVar.g(str2);
                    yhVar.d("Connection", "Upgrade");
                    yhVar.d("Upgrade", "websocket");
                    yhVar.d("Sec-WebSocket-Version", "13");
                    yhVar.d("Sec-WebSocket-Key", "dGhlIHNhbXBsZSBub25jZQ==");
                    lq0 lq0VarD = new xn0(te0Var, yhVar.b()).d();
                    try {
                        z = lq0VarD.g == 101;
                        lq0VarD.close();
                        rq0Var2 = Boolean.valueOf(z);
                    } finally {
                    }
                } catch (Throwable th2) {
                    rq0Var2 = new rq0(th2);
                }
                Object obj4 = Boolean.FALSE;
                if (rq0Var2 instanceof rq0) {
                    rq0Var2 = obj4;
                }
                if (((Boolean) rq0Var2).booleanValue()) {
                    return m01Var2;
                }
                return null;
            default:
                ab1 ab1Var = (ab1) obj2;
                eb1 eb1Var = (eb1) obj;
                String str3 = eb1Var.c;
                na1 na1Var = eb1Var.i;
                if (ab1Var instanceof ya1) {
                    q70 q70Var = ((ya1) ab1Var).a;
                    int iG = na1Var.g(str3);
                    eb1Var.h.t().f(str3);
                    if (iG != 0) {
                        if (iG == 2) {
                            la1 la1Var = eb1Var.a;
                            String str4 = eb1Var.l;
                            if (q70Var instanceof p70) {
                                String str5 = fb1.a;
                                sb.g().h(str5, "Worker result SUCCESS for " + str4);
                                if (la1Var.d()) {
                                    eb1Var.c();
                                } else {
                                    na1Var.n(str3, 3);
                                    pm pmVar = ((p70) q70Var).a;
                                    pmVar.getClass();
                                    na1Var.m(str3, pmVar);
                                    eb1Var.f.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    mo moVar = eb1Var.j;
                                    ArrayList arrayListF = moVar.f(str3);
                                    int size = arrayListF.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj5 = arrayListF.get(i2);
                                        i2++;
                                        String str6 = (String) obj5;
                                        if (na1Var.g(str6) == 5) {
                                            vq0 vq0VarJ = vq0.j("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
                                            vq0VarJ.r(str6, 1);
                                            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) moVar.d;
                                            workDatabase_Impl.b();
                                            Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
                                            try {
                                                if (cursorM.moveToFirst() && cursorM.getInt(0) != 0) {
                                                    sb.g().h(fb1.a, "Setting status to enqueued for ".concat(str6));
                                                    na1Var.n(str6, 1);
                                                    na1Var.l(jCurrentTimeMillis, str6);
                                                }
                                            } finally {
                                                cursorM.close();
                                                vq0VarJ.l();
                                            }
                                        }
                                    }
                                }
                            } else if (q70Var instanceof o70) {
                                String str7 = fb1.a;
                                sb.g().h(str7, "Worker result RETRY for " + str4);
                                eb1Var.b(-256);
                                z = true;
                            } else {
                                String str8 = fb1.a;
                                sb.g().h(str8, "Worker result FAILURE for " + str4);
                                if (la1Var.d()) {
                                    eb1Var.c();
                                } else {
                                    eb1Var.d(q70Var);
                                }
                            }
                        } else if (!c40.d(iG)) {
                            eb1Var.b(-512);
                            z = true;
                        }
                    }
                } else if (ab1Var instanceof xa1) {
                    eb1Var.d(((xa1) ab1Var).a);
                } else {
                    if (!(ab1Var instanceof za1)) {
                        s7.s();
                        return null;
                    }
                    int i3 = ((za1) ab1Var).a;
                    int iG2 = na1Var.g(str3);
                    if (iG2 == 0 || c40.d(iG2)) {
                        String str9 = fb1.a;
                        sb sbVarG = sb.g();
                        StringBuilder sbK = gg0.k("Status for ", str3, " is ");
                        sbK.append(c40.w(iG2));
                        sbK.append(" ; not doing any work");
                        sbVarG.c(str9, sbK.toString());
                    } else {
                        String str10 = fb1.a;
                        sb sbVarG2 = sb.g();
                        StringBuilder sbK2 = gg0.k("Status for ", str3, " is ");
                        sbK2.append(c40.w(iG2));
                        sbK2.append("; not doing any work and rescheduling for later execution");
                        sbVarG2.c(str10, sbK2.toString());
                        na1Var.n(str3, 1);
                        na1Var.o(str3, i3);
                        na1Var.j(-1L, str3);
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
