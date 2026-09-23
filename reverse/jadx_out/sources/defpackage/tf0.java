package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.foreground.SystemForegroundService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class tf0 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ tf0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.ry
    public final Object b() throws IOException {
        BufferedReader bufferedReader;
        List listG0;
        String strN0;
        String strOptString;
        String string;
        String strM0;
        Socket socketB = null;
        switch (this.d) {
            case 0:
                Process process = (Process) this.e;
                StringBuilder sb = (StringBuilder) this.f;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.g;
                ip0 ip0Var = (ip0) this.h;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                } catch (Exception unused) {
                }
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            return r21.a;
                        }
                        if (!pw0.s0(line)) {
                            synchronized (sb) {
                                sb.append(line);
                                sb.append('\n');
                            }
                            Object obj = dg0.a;
                            Integer numP = dg0.p(line);
                            if (numP != null) {
                                int iIntValue = numP.intValue();
                                ip0Var.d = iIntValue;
                                dg0.m = iIntValue;
                            }
                            String strD = dg0.D(line);
                            if (strD != null) {
                                linkedHashSet.add(strD);
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            nf0.h(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
            case 1:
                String str = (String) this.e;
                xn0 xn0Var = (xn0) this.f;
                String str2 = (String) this.g;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.h;
                try {
                    lq0 lq0VarD = xn0Var.d();
                    try {
                        if (lq0VarD.h()) {
                            oq0 oq0Var = lq0VarD.j;
                            String strL = oq0Var != null ? oq0Var.l() : null;
                            if (strL == null) {
                                strL = "";
                            }
                            if (pw0.s0(strL)) {
                                z80 z80Var = z80.a;
                                z80.c("Proton DoH: " + str + " вернул пустое тело");
                            } else {
                                JSONObject jSONObject = new JSONObject(strL);
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Answer");
                                if (jSONArrayOptJSONArray != null) {
                                    w30 w30VarP = ym.P(0, jSONArrayOptJSONArray.length());
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = w30VarP.iterator();
                                    while (((v30) it).f) {
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(((v30) it).nextInt());
                                        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("data")) == null || (string = pw0.L0(strOptString).toString()) == null || (strM0 = pw0.M0(string, '\"')) == null || (strN0 = pw0.N0(strM0, '.')) == null || pw0.s0(strN0)) {
                                            strN0 = null;
                                        }
                                        if (strN0 != null) {
                                            arrayList.add(strN0);
                                        }
                                    }
                                    listG0 = ig.G0(arrayList, new xk0(4));
                                    if (listG0.isEmpty()) {
                                    }
                                    lq0VarD.close();
                                    return listG0;
                                }
                                z80 z80Var2 = z80.a;
                                z80.c("Proton DoH: " + str + " не дал секции Answer для " + str2 + " (Status=" + jSONObject.optInt("Status", -1) + ')');
                            }
                        } else {
                            z80 z80Var3 = z80.a;
                            z80.c("Proton DoH: " + str + " ответил HTTP " + lq0VarD.g);
                        }
                        listG0 = null;
                        lq0VarD.close();
                        return listG0;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            nf0.h(lq0VarD, th3);
                            throw th4;
                        }
                    }
                } catch (Exception e) {
                    if (atomicBoolean.get()) {
                        return null;
                    }
                    z80 z80Var4 = z80.a;
                    gg0.m(e, gg0.k("Proton DoH: ", str, " не ответил — "));
                    return null;
                }
            case 2:
                wz0 wz0Var = (wz0) this.e;
                ServerSocket serverSocket = (ServerSocket) this.f;
                vz0 vz0Var = (vz0) this.g;
                cz czVar = (cz) this.h;
                while (!serverSocket.isClosed()) {
                    try {
                        z11.P(gg0.i(new StringBuilder("nova-"), wz0Var.a, "-conn"), new tf0(wz0Var, serverSocket.accept(), vz0Var, czVar, 3));
                    } catch (Exception unused2) {
                    }
                }
                return r21.a;
            case 3:
                wz0 wz0Var2 = (wz0) this.e;
                Socket socket = (Socket) this.f;
                vz0 vz0Var2 = (vz0) this.g;
                cz czVar2 = (cz) this.h;
                socket.getClass();
                try {
                    socket.setTcpNoDelay(true);
                    socket.setSoTimeout(45000);
                    socketB = wz0.b(vz0Var2);
                    InputStream inputStream = socket.getInputStream();
                    inputStream.getClass();
                    OutputStream outputStream = socketB.getOutputStream();
                    outputStream.getClass();
                    wz0Var2.c(inputStream, outputStream, socket, socketB);
                    InputStream inputStream2 = socketB.getInputStream();
                    inputStream2.getClass();
                    OutputStream outputStream2 = socket.getOutputStream();
                    outputStream2.getClass();
                    wz0Var2.c(inputStream2, outputStream2, socketB, socket);
                } catch (Exception e2) {
                    czVar2.h("Мост " + wz0Var2.a + ": соединение не установлено (" + e2.getClass().getSimpleName() + ": " + e2.getMessage() + ").");
                    try {
                        socket.close();
                    } catch (Throwable unused3) {
                    }
                    if (socketB != null) {
                        try {
                            socketB.close();
                        } catch (Throwable unused4) {
                        }
                    }
                }
                return r21.a;
            default:
                z91 z91Var = (z91) this.e;
                UUID uuid = (UUID) this.f;
                zw zwVar = (zw) this.g;
                Context context = (Context) this.h;
                String string2 = uuid.toString();
                la1 la1VarH = z91Var.c.h(string2);
                if (la1VarH == null || c40.d(la1VarH.b)) {
                    s7.q("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                } else {
                    kl0 kl0Var = z91Var.b;
                    synchronized (kl0Var.k) {
                        try {
                            sb.g().h(kl0.l, "Moving WorkSpec (" + string2 + ") to the foreground");
                            eb1 eb1Var = (eb1) kl0Var.g.remove(string2);
                            if (eb1Var != null) {
                                if (kl0Var.a == null) {
                                    PowerManager.WakeLock wakeLockA = x61.a(kl0Var.b, "ProcessorForegroundLck");
                                    kl0Var.a = wakeLockA;
                                    wakeLockA.acquire();
                                }
                                kl0Var.f.put(string2, eb1Var);
                                ym.K(kl0Var.b, rx0.a(kl0Var.b, jc1.B(eb1Var.a), zwVar));
                            }
                        } finally {
                        }
                    }
                    aa1 aa1VarB = jc1.B(la1VarH);
                    String str3 = rx0.m;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_NOTIFY");
                    intent.putExtra("KEY_NOTIFICATION_ID", zwVar.a);
                    intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", zwVar.b);
                    intent.putExtra("KEY_NOTIFICATION", zwVar.c);
                    intent.putExtra("KEY_WORKSPEC_ID", aa1VarB.a);
                    intent.putExtra("KEY_GENERATION", aa1VarB.b);
                    context.startService(intent);
                }
                return null;
        }
    }
}
