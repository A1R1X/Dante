package defpackage;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kiberportal.Kiberportal;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class l81 {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final Object b = new Object();

    public static void a(Context context, String str, String str2, int i) throws JSONException {
        File filesDir;
        Context applicationContext = context.getApplicationContext();
        FileOutputStream fileOutputStreamStartWrite = null;
        AtomicFile atomicFile = (applicationContext == null || (filesDir = applicationContext.getFilesDir()) == null) ? null : new AtomicFile(new File(filesDir, "warp_generated_state.json"));
        if (atomicFile == null) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("state", str).put("message", str2).put("done", i).put("total", 50).put("at", System.currentTimeMillis());
        synchronized (b) {
            try {
                fileOutputStreamStartWrite = atomicFile.startWrite();
                String string = jSONObjectPut.toString();
                string.getClass();
                byte[] bytes = string.getBytes(rd.a);
                bytes.getClass();
                fileOutputStreamStartWrite.write(bytes);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception unused) {
                if (fileOutputStreamStartWrite != null) {
                    try {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.k81 b(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l81.b(android.content.Context):k81");
    }

    public static boolean c(Context context, boolean z, cz czVar) {
        boolean z2;
        Object next;
        AtomicBoolean atomicBoolean = a;
        boolean z3 = true;
        if (!atomicBoolean.compareAndSet(false, true)) {
            z80 z80Var = z80.a;
            z80.c("WARP-генератор: прогон уже идёт — второй не заводим.");
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        g81 g81Var = new g81(applicationContext, 0);
        try {
            try {
                a(applicationContext, "running", "WARP: готовлю личность", 0);
                d81 d81Var = g81Var.C().a;
                if (z || d81Var == null) {
                    a(applicationContext, "running", "WARP: регистрирую устройство", 0);
                    g71 g71Var = (g71) czVar.h(new k71(12));
                    if (g71Var == null) {
                        z80 z80Var2 = z80.a;
                        z80.c("WARP-генератор: регистрация не прошла — своих профилей не будет, остаются встроенные семена.");
                        a(applicationContext, "failed", "WARP: регистрация не прошла", 0);
                        atomicBoolean.set(false);
                        return true;
                    }
                    String str = g71Var.a;
                    String str2 = g71Var.b;
                    String str3 = g71Var.c;
                    String str4 = g71Var.d;
                    String str5 = g71Var.e;
                    String str6 = g71Var.g;
                    if (str6 == null) {
                        str6 = "";
                    }
                    d81 d81Var2 = new d81(str, str2, str3, str4, str5, str6, System.currentTimeMillis());
                    g81Var.w(new n(16, d81Var2));
                    z80 z80Var3 = z80.a;
                    z80.c("WARP-генератор: личность зарегистрирована, адрес " + str3 + '.');
                    d81Var = d81Var2;
                } else {
                    z80 z80Var4 = z80.a;
                    z80.c("WARP-генератор: личность уже есть, регистрацию пропускаем.");
                }
                a(applicationContext, "running", "WARP: ищу точки входа", 0);
                List listD = d(d81Var);
                if (listD.isEmpty()) {
                    z80 z80Var5 = z80.a;
                    z80.c("WARP-генератор: сканер не нашёл ни одной точки входа за 45 с. Личность сохранена — следующий прогон начнёт со сканирования.");
                    a(applicationContext, "failed", "WARP: точки входа не найдены", 0);
                    atomicBoolean.set(false);
                    return true;
                }
                long jNanoTime = System.nanoTime();
                nb1 nb1Var = new nb1((int) jNanoTime, (int) (jNanoTime >> 32));
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<ug0> listH0 = ig.H0(listD, 50);
                ArrayList arrayList = new ArrayList(kg.h0(listH0, 10));
                for (ug0 ug0Var : listH0) {
                    ug0 ug0Var2 = (ug0) ug0Var.d;
                    int iIntValue = ((Number) ug0Var.e).intValue();
                    int iD = nb1Var.d(3, 9);
                    int iD2 = nb1Var.d(30, 71);
                    int i = iD2 + 20;
                    int i2 = iD2 + 81;
                    z2 = z3;
                    if (i2 > 151) {
                        i2 = 151;
                    }
                    try {
                        arrayList.add(new a81((String) ug0Var2.d, ((Number) ug0Var2.e).intValue(), iIntValue, Integer.valueOf(iD).intValue(), Integer.valueOf(iD2).intValue(), Integer.valueOf(nb1Var.d(i, i2)).intValue(), jCurrentTimeMillis, 0));
                        z3 = z2;
                    } catch (Exception e) {
                        e = e;
                        z80 z80Var6 = z80.a;
                        z80.c("WARP-генератор: прогон оборвался — " + e.getMessage());
                        a(applicationContext, "failed", "WARP: прогон оборвался", 0);
                        atomicBoolean.set(false);
                        return z2;
                    }
                }
                z2 = z3;
                g81Var.w(new sv(g81Var, arrayList));
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i3 = ((a81) next).c;
                        if (i3 <= 0) {
                            i3 = Integer.MAX_VALUE;
                        }
                        do {
                            Object next2 = it.next();
                            int i4 = ((a81) next2).c;
                            if (i4 <= 0) {
                                i4 = Integer.MAX_VALUE;
                            }
                            if (i3 > i4) {
                                next = next2;
                                i3 = i4;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                a81 a81Var = (a81) next;
                z80 z80Var7 = z80.a;
                StringBuilder sb = new StringBuilder();
                sb.append("WARP-генератор: выпущено ");
                sb.append(arrayList.size());
                sb.append(" профилей, лучший ");
                sb.append(a81Var != null ? a81Var.c : 0);
                sb.append(" мс (");
                sb.append(a81Var != null ? a81Var.a : null);
                sb.append(':');
                sb.append(a81Var != null ? Integer.valueOf(a81Var.b) : null);
                sb.append(").");
                z80.c(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("WARP: ");
                sb2.append(arrayList.size());
                sb2.append(" профилей, лучший ");
                sb2.append(a81Var != null ? a81Var.c : 0);
                sb2.append(" мс");
                a(applicationContext, "done", sb2.toString(), arrayList.size());
                atomicBoolean.set(false);
                return z2;
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            z2 = true;
        }
    }

    public static List d(d81 d81Var) {
        Object rq0Var;
        try {
            rq0Var = Kiberportal.scanWarpEndpoints(d81Var.a, d81Var.e, true, true, 45000L, 50L);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            gg0.q(thA, new StringBuilder("WARP-генератор: сканер не запустился — "));
            rq0Var = "";
        }
        String str = (String) rq0Var;
        str.getClass();
        return pw0.s0(str) ? au.d : hs0.H(hs0.E(new p8(5, str), new k71(13)));
    }
}
