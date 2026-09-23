package defpackage;

import android.content.Context;
import android.util.AtomicFile;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vm0 {
    public static final Object f = new Object();
    public static final List g = jg.c0(51820, 443, 80, 88, 4500, 1194, 5060, 1224, 4569);
    public final AtomicFile a;
    public final AtomicFile b;
    public final AtomicFile c;
    public final AtomicFile d;
    public final AtomicFile e;

    public vm0(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        this.a = new AtomicFile(new File(applicationContext.getFilesDir(), "proton_account.json"));
        this.b = new AtomicFile(new File(applicationContext.getFilesDir(), "proton_profiles.json"));
        this.c = new AtomicFile(new File(applicationContext.getFilesDir(), "proton_candidates.json"));
        this.d = new AtomicFile(new File(applicationContext.getFilesDir(), "proton_probe.json"));
        this.e = new AtomicFile(new File(applicationContext.getFilesDir(), "proton_run.json"));
    }

    public static void a(vm0 vm0Var, String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        vm0Var.getClass();
        str.getClass();
        synchronized (f) {
            try {
                um0 um0VarG = vm0Var.g();
                if (a40.a(um0VarG != null ? um0VarG.a : null, str)) {
                    if (jCurrentTimeMillis - um0VarG.c < 10000) {
                        return;
                    }
                    AtomicFile atomicFile = vm0Var.e;
                    String string = new JSONObject().put("owner", str).put("priority", i).put("heartbeat_at", jCurrentTimeMillis).toString();
                    string.getClass();
                    i(atomicFile, string);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(AtomicFile atomicFile, String str) {
        FileOutputStream fileOutputStreamStartWrite;
        synchronized (f) {
            try {
                fileOutputStreamStartWrite = atomicFile.startWrite();
            } catch (Exception e) {
                e = e;
                fileOutputStreamStartWrite = null;
            }
            try {
                byte[] bytes = str.getBytes(rd.a);
                bytes.getClass();
                fileOutputStreamStartWrite.write(bytes);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e2) {
                e = e2;
                if (fileOutputStreamStartWrite != null) {
                    try {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                    } catch (Throwable unused) {
                    }
                }
                z80 z80Var = z80.a;
                z80.c("Proton store: не записали " + atomicFile.getBaseFile().getName() + " — " + e.getMessage());
            }
        }
    }

    public static void j(vm0 vm0Var, String str) {
        vm0Var.b(new we(1, System.currentTimeMillis(), str));
    }

    public static void k(AtomicFile atomicFile, List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mm0 mm0Var = (mm0) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("server_name", mm0Var.a);
            jSONObject.put("country", mm0Var.b);
            jSONObject.put("city", mm0Var.c);
            jSONObject.put("entry_ip", mm0Var.d);
            jSONObject.put("port", mm0Var.e);
            jSONObject.put("peer_public_key", mm0Var.f);
            jSONObject.put("ping_ms", mm0Var.g);
            jSONObject.put("ping_source", mm0Var.h);
            jSONObject.put("load", mm0Var.i);
            jSONObject.put("sni", mm0Var.j);
            jSONObject.put("jc", mm0Var.k);
            jSONObject.put("jmin", mm0Var.l);
            jSONObject.put("jmax", mm0Var.m);
            jSONObject.put("i1", mm0Var.n);
            jSONObject.put("created_at", mm0Var.o);
            jSONArray.put(jSONObject);
        }
        String string = new JSONObject().put("items", jSONArray).toString();
        string.getClass();
        i(atomicFile, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0023 A[Catch: all -> 0x0021, TryCatch #1 {all -> 0x0021, blocks: (B:4:0x0003, B:10:0x0017, B:13:0x001c, B:19:0x0028, B:23:0x0036, B:18:0x0023, B:9:0x0012, B:6:0x000b), top: B:30:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.cz r4) {
        /*
            r3 = this;
            java.lang.Object r0 = defpackage.vm0.f
            monitor-enter(r0)
            android.util.AtomicFile r1 = r3.a     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = r3.d(r1)     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L23
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L11
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L11
            goto L17
        L11:
            r1 = move-exception
            rq0 r2 = new rq0     // Catch: java.lang.Throwable -> L21
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L21
        L17:
            boolean r1 = r2 instanceof defpackage.rq0     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L1c
            r2 = 0
        L1c:
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L23
            goto L28
        L21:
            r3 = move-exception
            goto L44
        L23:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
        L28:
            java.lang.Object r4 = r4.h(r2)     // Catch: java.lang.Throwable -> L21
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L21
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L21
            if (r4 != 0) goto L36
            monitor-exit(r0)
            return
        L36:
            android.util.AtomicFile r3 = r3.a     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L21
            r4.getClass()     // Catch: java.lang.Throwable -> L21
            i(r3, r4)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)
            return
        L44:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm0.b(cz):void");
    }

    public final sm0 c() {
        Object rq0Var;
        JSONObject jSONObjectOptJSONObject;
        List arrayList;
        String strD = d(this.a);
        if (strD == null || pw0.s0(strD)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strD);
            byte[] bArrDecode = Base64.decode(jSONObject.optString("seed"), 0);
            if (bArrDecode.length == 32 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("device")) != null) {
                String strOptString = jSONObject.optString("uid");
                strOptString.getClass();
                String strOptString2 = jSONObject.optString("access_token");
                strOptString2.getClass();
                String strOptString3 = jSONObject.optString("refresh_token");
                strOptString3.getClass();
                long jOptLong = jSONObject.optLong("cert_expires_at", 0L);
                String strOptString4 = jSONObjectOptJSONObject.optString("model");
                strOptString4.getClass();
                String strOptString5 = jSONObjectOptJSONObject.optString("android_version");
                strOptString5.getClass();
                String strOptString6 = jSONObjectOptJSONObject.optString("language");
                strOptString6.getClass();
                String strOptString7 = jSONObjectOptJSONObject.optString("region_code");
                strOptString7.getClass();
                String strOptString8 = jSONObjectOptJSONObject.optString("timezone");
                strOptString8.getClass();
                int iOptInt = jSONObjectOptJSONObject.optInt("timezone_offset");
                double dOptDouble = jSONObjectOptJSONObject.optDouble("storage_bytes", 6.4E10d);
                long jOptLong2 = jSONObjectOptJSONObject.optLong("device_name_hash");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("keyboards");
                if (jSONArrayOptJSONArray != null) {
                    w30 w30VarP = ym.P(0, jSONArrayOptJSONArray.length());
                    arrayList = new ArrayList(kg.h0(w30VarP, 10));
                    Iterator it = w30VarP.iterator();
                    while (it.hasNext()) {
                        arrayList.add(jSONArrayOptJSONArray.optString(((v30) it).nextInt()));
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null) {
                    arrayList = au.d;
                }
                rq0Var = new sm0(bArrDecode, strOptString, strOptString2, strOptString3, jOptLong, new im0(strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, iOptInt, dOptDouble, jOptLong2, arrayList));
            } else {
                rq0Var = null;
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        return (sm0) (rq0Var instanceof rq0 ? null : rq0Var);
    }

    public final String d(AtomicFile atomicFile) {
        Object rq0Var;
        Object rq0Var2;
        pf pfVar = new pf(1, this, vm0.class, "isParsableJson", "isParsableJson(Ljava/lang/String;)Z", 0, 0, 25);
        try {
            File baseFile = atomicFile.getBaseFile();
            baseFile.getClass();
            rq0Var = rv.i0(baseFile, rd.a);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        String str = (String) rq0Var;
        if (str != null && !pw0.s0(str) && ((Boolean) pfVar.h(str)).booleanValue()) {
            return str;
        }
        File file = new File(atomicFile.getBaseFile().getPath() + ".bak");
        try {
            if (!file.exists()) {
                file = null;
            }
            rq0Var2 = file != null ? rv.i0(file, rd.a) : null;
        } catch (Throwable th2) {
            rq0Var2 = new rq0(th2);
        }
        if (rq0Var2 instanceof rq0) {
            rq0Var2 = null;
        }
        String str2 = (String) rq0Var2;
        if (str2 == null || pw0.s0(str2) || !((Boolean) pfVar.h(str2)).booleanValue()) {
            return null;
        }
        if (str != null && !pw0.s0(str)) {
            z80 z80Var = z80.a;
            z80.c("Proton store: " + atomicFile.getBaseFile().getName() + " прочитан обрывком (шла чужая запись) — взяли резервную копию.");
        }
        return str2;
    }

    public final tm0 e() {
        Object rq0Var;
        String strD = d(this.d);
        if (strD == null || pw0.s0(strD)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strD);
            String strOptString = jSONObject.optString("state");
            strOptString.getClass();
            rq0Var = new tm0(jSONObject.optInt("total", 0), jSONObject.optInt("done", 0), jSONObject.optInt("alive", 0), strOptString);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        return (tm0) (rq0Var instanceof rq0 ? null : rq0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Type inference failed for: r2v1, types: [rq0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List f(android.util.AtomicFile r26) {
        /*
            r25 = this;
            java.lang.String r0 = r25.d(r26)
            au r1 = defpackage.au.d
            if (r0 == 0) goto Lf5
            boolean r2 = defpackage.pw0.s0(r0)
            if (r2 == 0) goto L10
            goto Lf5
        L10:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Ld7
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "items"
            org.json.JSONArray r0 = r2.optJSONArray(r0)     // Catch: java.lang.Throwable -> Ld7
            if (r0 != 0) goto L1f
            goto Lf5
        L1f:
            w60 r2 = defpackage.sn0.g()     // Catch: java.lang.Throwable -> Ld7
            int r3 = r0.length()     // Catch: java.lang.Throwable -> Ld7
            r4 = 0
        L28:
            if (r4 >= r3) goto Le1
            org.json.JSONObject r5 = r0.optJSONObject(r4)     // Catch: java.lang.Throwable -> Ld7
            if (r5 != 0) goto L38
        L30:
            r25 = r0
            r26 = r3
            r24 = r4
            goto Ld9
        L38:
            java.lang.String r6 = "entry_ip"
            java.lang.String r11 = r5.optString(r6)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r6 = "peer_public_key"
            java.lang.String r13 = r5.optString(r6)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r6 = "port"
            r7 = -1
            int r12 = r5.optInt(r6, r7)     // Catch: java.lang.Throwable -> Ld7
            r11.getClass()     // Catch: java.lang.Throwable -> Ld7
            boolean r6 = defpackage.pw0.s0(r11)     // Catch: java.lang.Throwable -> Ld7
            if (r6 != 0) goto L30
            r13.getClass()     // Catch: java.lang.Throwable -> Ld7
            boolean r6 = defpackage.pw0.s0(r13)     // Catch: java.lang.Throwable -> Ld7
            if (r6 != 0) goto L30
            r6 = 1
            if (r6 > r12) goto L30
            r6 = 65536(0x10000, float:9.1835E-41)
            if (r12 >= r6) goto L30
            mm0 r6 = new mm0     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r8 = "server_name"
            java.lang.String r8 = r5.optString(r8)     // Catch: java.lang.Throwable -> Ld7
            r8.getClass()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r9 = "country"
            java.lang.String r9 = r5.optString(r9)     // Catch: java.lang.Throwable -> Ld7
            r9.getClass()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r10 = "city"
            java.lang.String r10 = r5.optString(r10)     // Catch: java.lang.Throwable -> Ld7
            r10.getClass()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r14 = "ping_ms"
            int r14 = r5.optInt(r14, r7)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r7 = "ping_source"
            java.lang.String r15 = r5.optString(r7)     // Catch: java.lang.Throwable -> Ld7
            r15.getClass()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r7 = "load"
            r25 = r0
            r0 = 100
            int r16 = r5.optInt(r7, r0)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "sni"
            java.lang.String r17 = r5.optString(r0)     // Catch: java.lang.Throwable -> Ld7
            r17.getClass()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "jc"
            r7 = 4
            int r18 = r5.optInt(r0, r7)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "jmin"
            r7 = 40
            int r19 = r5.optInt(r0, r7)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "jmax"
            r7 = 70
            int r20 = r5.optInt(r0, r7)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "i1"
            java.lang.String r21 = r5.optString(r0)     // Catch: java.lang.Throwable -> Ld7
            r21.getClass()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r0 = "created_at"
            r26 = r3
            r24 = r4
            r3 = 0
            long r22 = r5.optLong(r0, r3)     // Catch: java.lang.Throwable -> Ld7
            r7 = r6
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> Ld7
            r2.add(r7)     // Catch: java.lang.Throwable -> Ld7
            goto Ld9
        Ld7:
            r0 = move-exception
            goto Le6
        Ld9:
            int r4 = r24 + 1
            r0 = r25
            r3 = r26
            goto L28
        Le1:
            w60 r0 = defpackage.sn0.d(r2)     // Catch: java.lang.Throwable -> Ld7
            goto Lec
        Le6:
            rq0 r2 = new rq0
            r2.<init>(r0)
            r0 = r2
        Lec:
            boolean r2 = r0 instanceof defpackage.rq0
            if (r2 == 0) goto Lf2
            goto Lf3
        Lf2:
            r1 = r0
        Lf3:
            java.util.List r1 = (java.util.List) r1
        Lf5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm0.f(android.util.AtomicFile):java.util.List");
    }

    public final um0 g() {
        Object rq0Var;
        String strD = d(this.e);
        if (strD == null || pw0.s0(strD)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strD);
            String strOptString = jSONObject.optString("owner");
            strOptString.getClass();
            rq0Var = pw0.s0(strOptString) ? null : new um0(jSONObject.optInt("priority", 0), jSONObject.optLong("heartbeat_at", 0L), strOptString);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        return (um0) (rq0Var instanceof rq0 ? null : rq0Var);
    }

    public final void h(String str) {
        synchronized (f) {
            try {
                um0 um0VarG = g();
                if (a40.a(um0VarG != null ? um0VarG.a : null, str)) {
                    try {
                        this.e.delete();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
