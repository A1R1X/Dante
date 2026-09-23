package com.kiberportal.lite;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import defpackage.a40;
import defpackage.au;
import defpackage.f5;
import defpackage.tf;
import defpackage.ym;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class PortalTileService extends TileService {
    public static final /* synthetic */ int g = 0;
    public boolean d;
    public final long e = 8000;
    public final f5 f = new f5(2, this);

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean b(android.net.ConnectivityManager r8, com.kiberportal.lite.PortalTileService r9, android.net.Network r10) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalTileService.b(android.net.ConnectivityManager, com.kiberportal.lite.PortalTileService, android.net.Network):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(defpackage.tf r9) throws java.lang.SecurityException {
        /*
            r8 = this;
            java.lang.Class<android.net.ConnectivityManager> r0 = android.net.ConnectivityManager.class
            java.lang.Object r0 = r8.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            r1 = 0
            if (r0 != 0) goto Ld
            goto L72
        Ld:
            boolean r2 = r8.c()
            r3 = 1
            if (r2 == 0) goto L2a
            java.lang.String r2 = r9.d1()
            java.lang.String r4 = "CONNECTED"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto L28
            java.lang.String r4 = "CONNECTING"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L2a
        L28:
            r2 = r3
            goto L2b
        L2a:
            r2 = r1
        L2b:
            r9.Z0()
            android.net.Network r9 = r0.getActiveNetwork()
            if (r9 == 0) goto L3b
            boolean r9 = b(r0, r8, r9)
            if (r9 == 0) goto L3b
            goto L6b
        L3b:
            android.net.Network[] r9 = r0.getAllNetworks()
            r9.getClass()
            int r4 = r9.length
            r5 = r1
        L44:
            if (r5 >= r4) goto L72
            r6 = r9[r5]
            android.net.NetworkCapabilities r6 = r0.getNetworkCapabilities(r6)
            if (r6 == 0) goto L6f
            r7 = 4
            boolean r6 = r6.hasTransport(r7)
            if (r6 != r3) goto L6f
            if (r2 == 0) goto L58
            goto L6b
        L58:
            android.net.Network[] r9 = r0.getAllNetworks()
            r9.getClass()
            int r2 = r9.length
            r4 = r1
        L61:
            if (r4 >= r2) goto L72
            r5 = r9[r4]
            boolean r5 = b(r0, r8, r5)
            if (r5 == 0) goto L6c
        L6b:
            return r3
        L6c:
            int r4 = r4 + 1
            goto L61
        L6f:
            int r5 = r5 + 1
            goto L44
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalTileService.a(tf):boolean");
    }

    public final boolean c() throws SecurityException {
        List<ActivityManager.RunningServiceInfo> runningServices;
        ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
        if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null) {
            runningServices = au.d;
        }
        if (runningServices.isEmpty()) {
            return false;
        }
        Iterator<T> it = runningServices.iterator();
        while (it.hasNext()) {
            ComponentName componentName = ((ActivityManager.RunningServiceInfo) it.next()).service;
            if (a40.a(componentName != null ? componentName.getClassName() : null, PortalVpnService.class.getName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(tf tfVar) {
        if (!tfVar.d1().equals("STOPPED")) {
            return false;
        }
        long jE1 = tfVar.e1();
        if (jE1 <= 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jE1;
        return (jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L) <= this.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0107, code lost:
    
        if (r8 > 15000) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String e(defpackage.tf r19) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalTileService.e(tf):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.String r14) throws java.lang.SecurityException {
        /*
            r13 = this;
            android.service.quicksettings.Tile r0 = r13.getQsTile()
            if (r0 != 0) goto L7
            return
        L7:
            tf r1 = new tf
            r1.<init>(r13)
            java.lang.String r2 = r13.e(r1)
            boolean r3 = r13.d(r1)
            boolean r4 = r13.a(r1)
            boolean r5 = r13.c()
            pq0 r6 = r1.Z0()
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L26
            r6 = r8
            goto L27
        L26:
            r6 = r7
        L27:
            boolean r9 = r1.s2()
            if (r9 != 0) goto L33
            boolean r9 = r1.r2()
            if (r9 == 0) goto L34
        L33:
            r7 = r8
        L34:
            java.lang.String r9 = "CONNECTED"
            java.lang.String r10 = "CONNECTING"
            java.lang.String r11 = "STOPPED"
            if (r3 == 0) goto L3e
        L3c:
            r2 = r11
            goto L7b
        L3e:
            if (r14 == 0) goto L7b
            boolean r12 = defpackage.pw0.s0(r14)
            if (r12 == 0) goto L47
            goto L7b
        L47:
            boolean r12 = r14.equals(r11)
            if (r12 == 0) goto L50
            if (r4 == 0) goto L50
            goto L7b
        L50:
            boolean r12 = r14.equals(r10)
            if (r12 == 0) goto L59
            if (r3 == 0) goto L59
            goto L3c
        L59:
            boolean r12 = r14.equals(r9)
            if (r12 == 0) goto L62
            if (r3 == 0) goto L62
            goto L3c
        L62:
            boolean r3 = r14.equals(r9)
            if (r3 == 0) goto L6b
            if (r4 != 0) goto L6b
            goto L7b
        L6b:
            boolean r3 = r14.equals(r10)
            if (r3 == 0) goto L7a
            if (r4 != 0) goto L7a
            if (r5 != 0) goto L7a
            if (r6 == 0) goto L7b
            if (r7 != 0) goto L7a
            goto L7b
        L7a:
            r2 = r14
        L7b:
            z80 r3 = defpackage.z80.a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "QS tile refresh: override="
            r3.<init>(r6)
            if (r14 != 0) goto L88
            java.lang.String r14 = ""
        L88:
            boolean r6 = defpackage.pw0.s0(r14)
            if (r6 == 0) goto L90
            java.lang.String r14 = "<none>"
        L90:
            r3.append(r14)
            java.lang.String r14 = ", resolved="
            r3.append(r14)
            r3.append(r2)
            java.lang.String r14 = ", persisted="
            r3.append(r14)
            java.lang.String r14 = r1.d1()
            r3.append(r14)
            java.lang.String r14 = ", vpn="
            r3.append(r14)
            r3.append(r4)
            java.lang.String r14 = ", service="
            r3.append(r14)
            r3.append(r5)
            java.lang.String r14 = r3.toString()
            defpackage.z80.c(r14)
            r14 = 2131755041(0x7f100021, float:1.914095E38)
            java.lang.String r13 = r13.getString(r14)
            r0.setLabel(r13)
            boolean r13 = r2.equals(r9)
            r14 = 2
            if (r13 == 0) goto Ld1
        Lcf:
            r8 = r14
            goto Ld8
        Ld1:
            boolean r13 = r2.equals(r10)
            if (r13 == 0) goto Ld8
            goto Lcf
        Ld8:
            r0.setState(r8)
            r0.updateTile()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.PortalTileService.f(java.lang.String):void");
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        tf tfVar = new tf(this);
        if (!e(tfVar).equals("STOPPED")) {
            tfVar.w();
            tfVar.v();
            tfVar.w4(null);
            tf.y4(tfVar, "STOPPED", null, 0, 0, null, null, 126);
            Intent intent = new Intent(this, (Class<?>) PortalVpnService.class);
            intent.setAction("STOP_VPN");
            startService(intent);
            Tile qsTile = getQsTile();
            qsTile.setState(1);
            qsTile.setLabel(getString(R.string.app_name));
            qsTile.updateTile();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) PortalVpnService.class);
        intent2.setAction("CONNECT_SMART");
        intent2.putExtra("exit_region", tfVar.s0());
        intent2.putExtra("imported_config_source_enabled", tfVar.f2());
        intent2.putExtra("imported_protocol_preference", tfVar.t0());
        intent2.putExtra("reapply_split_mode", tfVar.l1());
        intent2.putStringArrayListExtra("reapply_split_apps", new ArrayList<>(tfVar.k1()));
        intent2.putStringArrayListExtra("reapply_direct_apps", new ArrayList<>(tfVar.j0()));
        intent2.putStringArrayListExtra("reapply_direct_excluded", new ArrayList<>(tfVar.k0()));
        intent2.putExtra("reapply_russian_direct_enabled", tfVar.q2());
        intent2.putExtra("reapply_traffic_mask_enabled", tfVar.p1());
        intent2.putExtra("reapply_traffic_mask_mode", tfVar.s1());
        intent2.putExtra("reapply_traffic_mask_host", tfVar.q1());
        intent2.putExtra("reapply_sni_mask_mode", tfVar.i1());
        intent2.putExtra("reapply_sni_mask_list", tfVar.h1());
        intent2.putExtra("reapply_domain_bypass_enabled", tfVar.a2());
        intent2.putExtra("reapply_domain_bypass_zones", tfVar.q0());
        intent2.putExtra("reapply_domain_bypass_custom", tfVar.p0());
        ym.K(this, intent2);
        Tile qsTile2 = getQsTile();
        qsTile2.setState(2);
        qsTile2.setLabel(getString(R.string.app_name));
        qsTile2.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() throws SecurityException {
        super.onStartListening();
        if (!this.d) {
            IntentFilter intentFilter = new IntentFilter("com.kiberportal.lite.VPN_STATE");
            int i = Build.VERSION.SDK_INT;
            f5 f5Var = this.f;
            if (i >= 33) {
                registerReceiver(f5Var, intentFilter, 4);
            } else {
                registerReceiver(f5Var, intentFilter);
            }
            this.d = true;
        }
        f(null);
    }

    @Override // android.service.quicksettings.TileService
    public final void onStopListening() {
        if (this.d) {
            try {
                unregisterReceiver(this.f);
            } catch (Exception unused) {
            }
            this.d = false;
        }
        super.onStopListening();
    }
}
