package com.kiberportal.lite;

import android.app.ActivityManager;
import android.app.UiModeManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.net.Uri;
import android.net.VpnService;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.WarpConfigsActivity;
import defpackage.a40;
import defpackage.au;
import defpackage.c;
import defpackage.c40;
import defpackage.cu0;
import defpackage.cw0;
import defpackage.d30;
import defpackage.d8;
import defpackage.e30;
import defpackage.f5;
import defpackage.fq;
import defpackage.fs;
import defpackage.g71;
import defpackage.gg0;
import defpackage.hs0;
import defpackage.ig;
import defpackage.ip0;
import defpackage.j4;
import defpackage.j81;
import defpackage.jc1;
import defpackage.jg;
import defpackage.jh0;
import defpackage.k2;
import defpackage.k71;
import defpackage.k90;
import defpackage.kg;
import defpackage.kk;
import defpackage.l2;
import defpackage.l71;
import defpackage.m2;
import defpackage.m81;
import defpackage.mk0;
import defpackage.na0;
import defpackage.nf0;
import defpackage.o71;
import defpackage.o8;
import defpackage.op;
import defpackage.p8;
import defpackage.pa1;
import defpackage.pw0;
import defpackage.qa0;
import defpackage.ra0;
import defpackage.rd;
import defpackage.rq0;
import defpackage.rv;
import defpackage.s60;
import defpackage.s7;
import defpackage.sn0;
import defpackage.t71;
import defpackage.te;
import defpackage.tf;
import defpackage.u61;
import defpackage.u71;
import defpackage.uv;
import defpackage.v71;
import defpackage.vk0;
import defpackage.vt0;
import defpackage.vv;
import defpackage.w11;
import defpackage.w60;
import defpackage.wk0;
import defpackage.ww0;
import defpackage.x7;
import defpackage.xk0;
import defpackage.xw0;
import defpackage.y71;
import defpackage.ym;
import defpackage.z7;
import defpackage.z71;
import defpackage.z8;
import go.kiberportal.gojni.R;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class WarpConfigsActivity extends j4 {
    public static volatile List c0;
    public static volatile List d0;
    public static volatile List e0;
    public static volatile int f0;
    public static volatile Double g0;
    public static volatile Double h0;
    public tf B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView G;
    public TextView H;
    public WarpDiscoveryTrailView I;
    public RecyclerView J;
    public TextView K;
    public boolean L;
    public cw0 M;
    public boolean O;
    public boolean P;
    public z71 R;
    public int S;
    public String V;
    public final m2 Y;
    public final m2 Z;
    public final m2 a0;
    public final f5 b0;
    public String N = "Готово к проверке";
    public String Q = "discovery";
    public List T = au.d;
    public String U = "";
    public final Handler W = new Handler(Looper.getMainLooper());
    public final z8 X = new z8(22, this);

    static {
        au auVar = au.d;
        c0 = auVar;
        d0 = auVar;
        e0 = auVar;
    }

    public WarpConfigsActivity() {
        final int i = 0;
        this.Y = j(new k2(this) { // from class: s71
            public final /* synthetic */ WarpConfigsActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.k2
            public final void a(Object obj) throws JSONException, IOException {
                Object rq0Var;
                switch (i) {
                    case 0:
                        WarpConfigsActivity warpConfigsActivity = this.b;
                        Uri uri = (Uri) obj;
                        List list = WarpConfigsActivity.c0;
                        if (uri != null) {
                            try {
                                InputStream inputStreamOpenInputStream = warpConfigsActivity.getContentResolver().openInputStream(uri);
                                if (inputStreamOpenInputStream != null) {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, rd.a), 8192);
                                    try {
                                        rq0Var = nf0.I(bufferedReader);
                                        bufferedReader.close();
                                    } finally {
                                    }
                                } else {
                                    rq0Var = null;
                                }
                                if (rq0Var == null) {
                                    rq0Var = "";
                                }
                            } catch (Throwable th) {
                                rq0Var = new rq0(th);
                            }
                            if (!(rq0Var instanceof rq0)) {
                                u71 u71VarA = warpConfigsActivity.A((String) rq0Var);
                                String str = u71VarA.d;
                                int i2 = u71VarA.a;
                                if (i2 > 0) {
                                    tf tfVar = warpConfigsActivity.B;
                                    if (tfVar == null) {
                                        a40.H("clientData");
                                        throw null;
                                    }
                                    tfVar.R4(true);
                                    warpConfigsActivity.e0(WarpConfigsActivity.x(warpConfigsActivity, true));
                                    warpConfigsActivity.X();
                                    Toast.makeText(warpConfigsActivity, "Импортировано: " + i2, 0).show();
                                } else if (str == null || pw0.s0(str)) {
                                    Toast.makeText(warpConfigsActivity, "Подходящих конфигураций не найдено", 0).show();
                                } else {
                                    Toast.makeText(warpConfigsActivity, str, 1).show();
                                }
                            }
                            if (sq0.a(rq0Var) != null) {
                                Toast.makeText(warpConfigsActivity, "Не удалось прочитать файл", 0).show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        WarpConfigsActivity warpConfigsActivity2 = this.b;
                        Uri uri2 = (Uri) obj;
                        List list2 = WarpConfigsActivity.c0;
                        if (uri2 != null) {
                            c.C(jc1.F(warpConfigsActivity2), xp.b, 0, new b4(warpConfigsActivity2, uri2, null, 6), 2);
                            return;
                        }
                        return;
                    default:
                        WarpConfigsActivity warpConfigsActivity3 = this.b;
                        List list3 = WarpConfigsActivity.c0;
                        if (((j2) obj).d != -1) {
                            warpConfigsActivity3.O = false;
                            tf tfVar2 = warpConfigsActivity3.B;
                            if (tfVar2 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar2, false, WarpConfigsActivity.x(warpConfigsActivity3, false), "Разрешение VPN для Киберпортал не выдано", 0, 0);
                            WarpConfigsActivity.x(warpConfigsActivity3, false);
                            warpConfigsActivity3.d0(0, 0, "Разрешение VPN для Киберпортал не выдано", false);
                            return;
                        }
                        if (a40.a(warpConfigsActivity3.Q, "adaptation")) {
                            warpConfigsActivity3.c0();
                            return;
                        }
                        warpConfigsActivity3.O = false;
                        warpConfigsActivity3.Q = "discovery";
                        tf tfVar3 = warpConfigsActivity3.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        String strS0 = tfVar3.s0();
                        if (strS0.equals("eu") || strS0.equals("us")) {
                            strS0 = "ru";
                        }
                        Intent intent = new Intent(warpConfigsActivity3, (Class<?>) PortalVpnService.class);
                        intent.setAction("START_WARP_CONFIG_DISCOVERY");
                        intent.putExtra("exit_region", strS0);
                        tf tfVar4 = warpConfigsActivity3.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.D4(tfVar4, true, WarpConfigsActivity.x(warpConfigsActivity3, false), "Подготовка WARP-конфигураций...", 0, 0);
                        warpConfigsActivity3.L = true;
                        WarpConfigsActivity.x(warpConfigsActivity3, false);
                        warpConfigsActivity3.d0(0, 0, "Проверяем новые WARP-конфигурации...", true);
                        ym.K(warpConfigsActivity3, intent);
                        return;
                }
            }
        }, new l2(i));
        final int i2 = 1;
        this.Z = j(new k2(this) { // from class: s71
            public final /* synthetic */ WarpConfigsActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.k2
            public final void a(Object obj) throws JSONException, IOException {
                Object rq0Var;
                switch (i2) {
                    case 0:
                        WarpConfigsActivity warpConfigsActivity = this.b;
                        Uri uri = (Uri) obj;
                        List list = WarpConfigsActivity.c0;
                        if (uri != null) {
                            try {
                                InputStream inputStreamOpenInputStream = warpConfigsActivity.getContentResolver().openInputStream(uri);
                                if (inputStreamOpenInputStream != null) {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, rd.a), 8192);
                                    try {
                                        rq0Var = nf0.I(bufferedReader);
                                        bufferedReader.close();
                                    } finally {
                                    }
                                } else {
                                    rq0Var = null;
                                }
                                if (rq0Var == null) {
                                    rq0Var = "";
                                }
                            } catch (Throwable th) {
                                rq0Var = new rq0(th);
                            }
                            if (!(rq0Var instanceof rq0)) {
                                u71 u71VarA = warpConfigsActivity.A((String) rq0Var);
                                String str = u71VarA.d;
                                int i22 = u71VarA.a;
                                if (i22 > 0) {
                                    tf tfVar = warpConfigsActivity.B;
                                    if (tfVar == null) {
                                        a40.H("clientData");
                                        throw null;
                                    }
                                    tfVar.R4(true);
                                    warpConfigsActivity.e0(WarpConfigsActivity.x(warpConfigsActivity, true));
                                    warpConfigsActivity.X();
                                    Toast.makeText(warpConfigsActivity, "Импортировано: " + i22, 0).show();
                                } else if (str == null || pw0.s0(str)) {
                                    Toast.makeText(warpConfigsActivity, "Подходящих конфигураций не найдено", 0).show();
                                } else {
                                    Toast.makeText(warpConfigsActivity, str, 1).show();
                                }
                            }
                            if (sq0.a(rq0Var) != null) {
                                Toast.makeText(warpConfigsActivity, "Не удалось прочитать файл", 0).show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        WarpConfigsActivity warpConfigsActivity2 = this.b;
                        Uri uri2 = (Uri) obj;
                        List list2 = WarpConfigsActivity.c0;
                        if (uri2 != null) {
                            c.C(jc1.F(warpConfigsActivity2), xp.b, 0, new b4(warpConfigsActivity2, uri2, null, 6), 2);
                            return;
                        }
                        return;
                    default:
                        WarpConfigsActivity warpConfigsActivity3 = this.b;
                        List list3 = WarpConfigsActivity.c0;
                        if (((j2) obj).d != -1) {
                            warpConfigsActivity3.O = false;
                            tf tfVar2 = warpConfigsActivity3.B;
                            if (tfVar2 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar2, false, WarpConfigsActivity.x(warpConfigsActivity3, false), "Разрешение VPN для Киберпортал не выдано", 0, 0);
                            WarpConfigsActivity.x(warpConfigsActivity3, false);
                            warpConfigsActivity3.d0(0, 0, "Разрешение VPN для Киберпортал не выдано", false);
                            return;
                        }
                        if (a40.a(warpConfigsActivity3.Q, "adaptation")) {
                            warpConfigsActivity3.c0();
                            return;
                        }
                        warpConfigsActivity3.O = false;
                        warpConfigsActivity3.Q = "discovery";
                        tf tfVar3 = warpConfigsActivity3.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        String strS0 = tfVar3.s0();
                        if (strS0.equals("eu") || strS0.equals("us")) {
                            strS0 = "ru";
                        }
                        Intent intent = new Intent(warpConfigsActivity3, (Class<?>) PortalVpnService.class);
                        intent.setAction("START_WARP_CONFIG_DISCOVERY");
                        intent.putExtra("exit_region", strS0);
                        tf tfVar4 = warpConfigsActivity3.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.D4(tfVar4, true, WarpConfigsActivity.x(warpConfigsActivity3, false), "Подготовка WARP-конфигураций...", 0, 0);
                        warpConfigsActivity3.L = true;
                        WarpConfigsActivity.x(warpConfigsActivity3, false);
                        warpConfigsActivity3.d0(0, 0, "Проверяем новые WARP-конфигурации...", true);
                        ym.K(warpConfigsActivity3, intent);
                        return;
                }
            }
        }, new l2(i));
        int i3 = 3;
        final int i4 = 2;
        this.a0 = j(new k2(this) { // from class: s71
            public final /* synthetic */ WarpConfigsActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.k2
            public final void a(Object obj) throws JSONException, IOException {
                Object rq0Var;
                switch (i4) {
                    case 0:
                        WarpConfigsActivity warpConfigsActivity = this.b;
                        Uri uri = (Uri) obj;
                        List list = WarpConfigsActivity.c0;
                        if (uri != null) {
                            try {
                                InputStream inputStreamOpenInputStream = warpConfigsActivity.getContentResolver().openInputStream(uri);
                                if (inputStreamOpenInputStream != null) {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, rd.a), 8192);
                                    try {
                                        rq0Var = nf0.I(bufferedReader);
                                        bufferedReader.close();
                                    } finally {
                                    }
                                } else {
                                    rq0Var = null;
                                }
                                if (rq0Var == null) {
                                    rq0Var = "";
                                }
                            } catch (Throwable th) {
                                rq0Var = new rq0(th);
                            }
                            if (!(rq0Var instanceof rq0)) {
                                u71 u71VarA = warpConfigsActivity.A((String) rq0Var);
                                String str = u71VarA.d;
                                int i22 = u71VarA.a;
                                if (i22 > 0) {
                                    tf tfVar = warpConfigsActivity.B;
                                    if (tfVar == null) {
                                        a40.H("clientData");
                                        throw null;
                                    }
                                    tfVar.R4(true);
                                    warpConfigsActivity.e0(WarpConfigsActivity.x(warpConfigsActivity, true));
                                    warpConfigsActivity.X();
                                    Toast.makeText(warpConfigsActivity, "Импортировано: " + i22, 0).show();
                                } else if (str == null || pw0.s0(str)) {
                                    Toast.makeText(warpConfigsActivity, "Подходящих конфигураций не найдено", 0).show();
                                } else {
                                    Toast.makeText(warpConfigsActivity, str, 1).show();
                                }
                            }
                            if (sq0.a(rq0Var) != null) {
                                Toast.makeText(warpConfigsActivity, "Не удалось прочитать файл", 0).show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        WarpConfigsActivity warpConfigsActivity2 = this.b;
                        Uri uri2 = (Uri) obj;
                        List list2 = WarpConfigsActivity.c0;
                        if (uri2 != null) {
                            c.C(jc1.F(warpConfigsActivity2), xp.b, 0, new b4(warpConfigsActivity2, uri2, null, 6), 2);
                            return;
                        }
                        return;
                    default:
                        WarpConfigsActivity warpConfigsActivity3 = this.b;
                        List list3 = WarpConfigsActivity.c0;
                        if (((j2) obj).d != -1) {
                            warpConfigsActivity3.O = false;
                            tf tfVar2 = warpConfigsActivity3.B;
                            if (tfVar2 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar2, false, WarpConfigsActivity.x(warpConfigsActivity3, false), "Разрешение VPN для Киберпортал не выдано", 0, 0);
                            WarpConfigsActivity.x(warpConfigsActivity3, false);
                            warpConfigsActivity3.d0(0, 0, "Разрешение VPN для Киберпортал не выдано", false);
                            return;
                        }
                        if (a40.a(warpConfigsActivity3.Q, "adaptation")) {
                            warpConfigsActivity3.c0();
                            return;
                        }
                        warpConfigsActivity3.O = false;
                        warpConfigsActivity3.Q = "discovery";
                        tf tfVar3 = warpConfigsActivity3.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        String strS0 = tfVar3.s0();
                        if (strS0.equals("eu") || strS0.equals("us")) {
                            strS0 = "ru";
                        }
                        Intent intent = new Intent(warpConfigsActivity3, (Class<?>) PortalVpnService.class);
                        intent.setAction("START_WARP_CONFIG_DISCOVERY");
                        intent.putExtra("exit_region", strS0);
                        tf tfVar4 = warpConfigsActivity3.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.D4(tfVar4, true, WarpConfigsActivity.x(warpConfigsActivity3, false), "Подготовка WARP-конфигураций...", 0, 0);
                        warpConfigsActivity3.L = true;
                        WarpConfigsActivity.x(warpConfigsActivity3, false);
                        warpConfigsActivity3.d0(0, 0, "Проверяем новые WARP-конфигурации...", true);
                        ym.K(warpConfigsActivity3, intent);
                        return;
                }
            }
        }, new l2(i3));
        this.b0 = new f5(i3, this);
    }

    public static final void B(WarpConfigsActivity warpConfigsActivity, ArrayList arrayList, ip0 ip0Var, v71 v71Var) {
        if (v71Var == null) {
            return;
        }
        tf tfVar = warpConfigsActivity.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        m81 m81VarE = tf.e(v71Var.d, tfVar, v71Var.e, v71Var.a, v71Var.b, v71Var.c, v71Var.f);
        if (m81VarE != null) {
            arrayList.add(m81VarE.a);
            ip0Var.d++;
        }
    }

    public static boolean D(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return pw0.l0(lowerCase, "адаптац", false) || pw0.l0(lowerCase, "data-plane", false);
    }

    public static boolean E(String str) {
        String strJ;
        if (str != null) {
            String strF0 = pw0.F0(str, '/', str);
            String strF02 = pw0.F0(strF0, '\\', strF0);
            Locale locale = Locale.US;
            strJ = gg0.j(locale, strF02, locale);
        } else {
            strJ = null;
        }
        if (strJ == null) {
            strJ = "";
        }
        return (pw0.s0(strJ) || xw0.j0(strJ, ".", false) || (!xw0.c0(strJ, ".conf", false) && !xw0.c0(strJ, ".txt", false) && !xw0.c0(strJ, ".yaml", false) && !xw0.c0(strJ, ".yml", false) && !xw0.c0(strJ, ".json", false))) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String H(int r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.H(int, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String I(String str) {
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String strM0 = pw0.M0(gg0.c(pw0.H0(pw0.H0(pw0.x0(pw0.x0(string, "https://"), "http://"), '/'), '?'), '#'), '.');
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, strM0, locale);
        if (!pw0.s0(strJ)) {
            Pattern patternCompile = Pattern.compile("^[a-z0-9.-]+$");
            patternCompile.getClass();
            if (patternCompile.matcher(strJ).matches() && pw0.m0(strJ, '.') && !pw0.l0(strJ, "..", false) && !xw0.j0(strJ, "-", false) && !xw0.c0(strJ, "-", false)) {
                return strJ;
            }
        }
        return "";
    }

    public static final String J(String str, String str2, String str3) {
        List listC0 = jg.c0(pw0.L0(str).toString(), pw0.L0(str2).toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC0) {
            if (!pw0.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strX0 = ig.x0(arrayList, ", ", null, 62);
        return pw0.L0(hs0.C(new fq(new p8(5, xw0.h0(xw0.h0(xw0.h0(str3, "$PRIMARY_DNS", str), "$SECONDARY_DNS", str2), "DNS = ,", "DNS =")), new te(strX0, 16), 1), "\n")).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:192:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05f4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [au, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List K(java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.K(java.lang.String):java.util.List");
    }

    public static LinkedHashMap L(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = pw0.u0(str).iterator();
        String str2 = "";
        while (true) {
            s60 s60Var = (s60) it;
            if (!s60Var.hasNext()) {
                return linkedHashMap;
            }
            String string = pw0.L0((String) s60Var.next()).toString();
            if (!pw0.s0(string) && !xw0.j0(string, "#", false)) {
                String string2 = pw0.L0(pw0.x0(string, "-")).toString();
                if (pw0.l0(string2, ":", false)) {
                    String strC = gg0.c(string2, ':');
                    Locale locale = Locale.US;
                    String strJ = gg0.j(locale, strC, locale);
                    String string3 = pw0.L0(pw0.D0(string2, ':', "")).toString();
                    if (pw0.s0(string3)) {
                        str2 = strJ;
                    } else {
                        String string4 = pw0.L0(pw0.G0(string3, " #", string3)).toString();
                        if (xw0.j0(string4, "[", false) && xw0.c0(string4, "]", false)) {
                            string4 = ig.x0(pw0.B0(pw0.y0(pw0.x0(string4, "["), "]"), new char[]{','}, 6), ", ", new k71(7), 30);
                        }
                        String strM0 = pw0.M0(pw0.L0(string4).toString(), '\"', '\'');
                        linkedHashMap.put(strJ, strM0);
                        if (str2.equals("amnezia-wg-option")) {
                            linkedHashMap.put("awg.".concat(strJ), strM0);
                        }
                    }
                }
            }
        }
    }

    public static String M(String str) {
        String strC = gg0.c(str, '#');
        if (xw0.j0(strC, "[", false) && pw0.l0(strC, "]", false)) {
            return strC.substring(1, pw0.p0(strC, ']', 0, 6));
        }
        int i = 0;
        for (int i2 = 0; i2 < strC.length(); i2++) {
            if (strC.charAt(i2) == ':') {
                i++;
            }
        }
        if (i == 1) {
            strC = pw0.I0(strC);
        }
        return gg0.e(strC, "[", "]");
    }

    public static int N(String str) {
        Integer numA0;
        String strC = gg0.c(str, '#');
        if (xw0.j0(strC, "[", false) && pw0.l0(strC, "]:", false)) {
            Integer numA02 = ww0.a0(pw0.E0(strC, "]:", ""), 10);
            if (numA02 != null) {
                return numA02.intValue();
            }
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < strC.length(); i2++) {
            if (strC.charAt(i2) == ':') {
                i++;
            }
        }
        if (i != 1 || (numA0 = ww0.a0(pw0.F0(strC, ':', ""), 10)) == null) {
            return -1;
        }
        return numA0.intValue();
    }

    public static String O(FilterInputStream filterInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = filterInputStream.read(bArr);
            if (i < 0) {
                String string = byteArrayOutputStream.toString(rd.a.name());
                string.getClass();
                return string;
            }
            j += i;
            if (j > 2097152) {
                s7.h("файл конфигурации в архиве слишком большой");
                return null;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static ArrayList P(File file) {
        int iZ;
        cu0 cu0Var = new cu0(file);
        try {
            ArrayList arrayList = new ArrayList();
            for (vt0 vt0VarL = cu0Var.l(); vt0VarL != null; vt0VarL = cu0Var.l()) {
                if (arrayList.size() >= 512) {
                    break;
                }
                if (!vt0VarL.f && E(vt0VarL.d)) {
                    long j = vt0VarL.r;
                    if (1 <= j && j < 2097153) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        long j2 = vt0VarL.r;
                        while (j2 > 0 && (iZ = cu0Var.z((int) Math.min(8192L, j2), bArr)) >= 0) {
                            byteArrayOutputStream.write(bArr, 0, iZ);
                            j2 -= iZ;
                        }
                        String string = byteArrayOutputStream.toString(rd.a.name());
                        string.getClass();
                        if (!pw0.s0(string)) {
                            String str = vt0VarL.d;
                            str.getClass();
                            arrayList.add(new t71(str, string));
                        }
                    }
                }
            }
            cu0Var.close();
            return arrayList;
        } finally {
        }
    }

    public static w60 Q(File file) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            z7 z7VarA = new d8().a(bufferedInputStream);
            z7VarA.getClass();
            try {
                w60 w60VarG = sn0.g();
                for (x7 x7VarJ = z7VarA.j(); x7VarJ != null && w60VarG.a() < 512; x7VarJ = z7VarA.j()) {
                    if (!x7VarJ.isDirectory() && z7VarA.e(x7VarJ) && E(x7VarJ.getName())) {
                        String strO = O(z7VarA);
                        if (!pw0.s0(strO)) {
                            String name = x7VarJ.getName();
                            name.getClass();
                            w60VarG.add(new t71(name, strO));
                        }
                    }
                }
                w60 w60VarD = sn0.d(w60VarG);
                z7VarA.close();
                bufferedInputStream.close();
                return w60VarD;
            } finally {
            }
        } finally {
        }
    }

    public static ArrayList R(File file) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
        try {
            ArrayList arrayList = new ArrayList();
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                if (arrayList.size() >= 512) {
                    break;
                }
                if (!nextEntry.isDirectory() && E(nextEntry.getName())) {
                    String strO = O(zipInputStream);
                    if (!pw0.s0(strO)) {
                        String name = nextEntry.getName();
                        name.getClass();
                        arrayList.add(new t71(name, strO));
                    }
                }
                zipInputStream.closeEntry();
            }
            zipInputStream.close();
            return arrayList;
        } finally {
        }
    }

    public static String V(m81 m81Var) {
        String str = m81Var.A;
        int i = m81Var.e;
        String string = m81Var.g;
        if (pw0.s0(string)) {
            StringBuilder sb = new StringBuilder("[Interface]\nPrivateKey = <hidden>\n");
            if (i > 0) {
                sb.append("Endpoint = " + m81Var.d + ':' + i);
                sb.append('\n');
            }
            if (!pw0.s0(str)) {
                sb.append("SNI = ".concat(str));
                sb.append('\n');
            }
            string = sb.toString();
        }
        return pw0.L0(string).toString();
    }

    public static final Double s(WarpConfigsActivity warpConfigsActivity, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m81 m81Var = (m81) it.next();
            tf tfVar = warpConfigsActivity.B;
            Double d = null;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            m81Var.getClass();
            double dK = tfVar.K(m81Var);
            Double dValueOf = Double.valueOf(dK);
            tf tfVar2 = warpConfigsActivity.B;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            if (tfVar2.M(m81Var) > 0) {
                tf tfVar3 = warpConfigsActivity.B;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (tfVar3.O(m81Var) > 0 && dK > 0.0d) {
                    d = dValueOf;
                }
            }
            if (d != null) {
                arrayList.add(d);
            }
        }
        return ig.A0(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r9.close();
        r9 = r10.getLastPathSegment();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r10 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r9 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r9 = defpackage.pw0.F0(r9, '.', "");
        r2 = java.util.Locale.US;
        r2.getClass();
        r9 = r9.toLowerCase(r2);
        r9.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if (r9 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        r10 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        r9 = r10.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r9 == 1827) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        if (r9 == 112675) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r9 == 120609) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        if (r10.equals("zip") != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        r0.getClass();
        r9 = R(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0097, code lost:
    
        if (r10.equals("rar") != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009a, code lost:
    
        r0.getClass();
        r9 = Q(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        if (r10.equals("7z") != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        r0.getClass();
        r9 = R(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        r9 = new defpackage.rq0(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00fe, code lost:
    
        r0.getClass();
        r9 = P(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /* JADX WARN: Type inference failed for: r10v12, types: [rq0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List t(com.kiberportal.lite.WarpConfigsActivity r9, android.net.Uri r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.t(com.kiberportal.lite.WarpConfigsActivity, android.net.Uri):java.util.List");
    }

    public static v71 v(String str) {
        String string = pw0.L0(str).toString();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = pw0.u0(string).iterator();
        String strJ = "";
        while (true) {
            s60 s60Var = (s60) it;
            if (!s60Var.hasNext()) {
                break;
            }
            String string2 = pw0.L0((String) s60Var.next()).toString();
            if (!pw0.s0(string2)) {
                if (xw0.j0(string2, "[", false) && xw0.c0(string2, "]", false)) {
                    String string3 = pw0.L0(pw0.y0(pw0.x0(string2, "["), "]")).toString();
                    Locale locale = Locale.US;
                    strJ = gg0.j(locale, string3, locale);
                } else if (pw0.m0(string2, '=')) {
                    String strC = gg0.c(string2, '=');
                    Locale locale2 = Locale.US;
                    String strJ2 = gg0.j(locale2, strC, locale2);
                    String string4 = pw0.L0(pw0.D0(string2, '=', "")).toString();
                    if (strJ.equals("interface")) {
                        linkedHashMap.put(strJ2, string4);
                    } else if (strJ.equals("peer")) {
                        linkedHashMap2.put(strJ2, string4);
                    }
                }
            }
        }
        String str2 = (String) linkedHashMap2.get("endpoint");
        if (str2 == null) {
            str2 = "";
        }
        String string5 = pw0.L0(str2).toString();
        String strM = M(string5);
        int iN = N(string5);
        if (pw0.s0(strM) || 1 > iN || iN >= 65536) {
            return null;
        }
        String str3 = (String) linkedHashMap.get("novafakehost");
        if (str3 == null) {
            String str4 = (String) linkedHashMap.get("preferred_sni");
            if (str4 == null) {
                String str5 = (String) linkedHashMap.get("sni");
                if (str5 == null && (str5 = (String) linkedHashMap2.get("novafakehost")) == null) {
                    str3 = (String) linkedHashMap2.get("preferred_sni");
                    if (str3 == null) {
                        str3 = (String) linkedHashMap2.get("sni");
                    }
                } else {
                    str3 = str5;
                }
            } else {
                str3 = str4;
            }
        }
        return new v71("wireguard", H(iN, "", "wireguard", string), strM, iN, string, I(str3));
    }

    public static v71 w(String str) {
        Integer numA0;
        vv vvVar = new vv(new fq(pw0.u0(str), new k71(8), 1), true, new k71(9));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uv uvVar = new uv(vvVar);
        while (true) {
            if (!uvVar.hasNext()) {
                break;
            }
            String str2 = (String) uvVar.next();
            String strC = gg0.c(str2, '=');
            Locale locale = Locale.US;
            linkedHashMap.put(c40.n(locale, strC, locale), pw0.L0(pw0.D0(str2, '=', "")).toString());
        }
        String str3 = (String) linkedHashMap.get("HOST");
        String strJ = null;
        String strY0 = str3 != null ? pw0.y0(pw0.x0(str3, "["), "]") : null;
        String str4 = strY0 == null ? "" : strY0;
        String str5 = (String) linkedHashMap.get("PORT");
        int iIntValue = (str5 == null || (numA0 = ww0.a0(str5, 10)) == null) ? -1 : numA0.intValue();
        if (pw0.s0(str4) || 1 > iIntValue || iIntValue >= 65536) {
            return null;
        }
        String str6 = (String) linkedHashMap.get("ENGINE");
        if (str6 != null) {
            if (pw0.s0(str6) && (str6 = (String) linkedHashMap.get("PROTOCOL")) == null) {
                str6 = "";
            }
            String string = pw0.L0(str6).toString();
            if (string != null) {
                Locale locale2 = Locale.US;
                strJ = gg0.j(locale2, string, locale2);
            }
        }
        String str7 = a40.a(strJ, "masque") ? "masque" : "wireguard";
        String str8 = (String) linkedHashMap.get("MODE");
        if (str8 == null) {
            str8 = "";
        }
        if (pw0.s0(str8)) {
            String str9 = (String) linkedHashMap.get("STRATEGY");
            str8 = str9 != null ? str9 : "";
        }
        String str10 = (String) linkedHashMap.get("PREFERRED_SNI");
        if (str10 == null && (str10 = (String) linkedHashMap.get("SNI")) == null && (str10 = (String) linkedHashMap.get("FAKE_HOST")) == null && (str10 = (String) linkedHashMap.get("NOVAFAKEHOST")) == null) {
            str10 = (String) linkedHashMap.get("NOVA_FAKE_HOST");
        }
        return new v71(str7, H(iIntValue, str8, str7, pw0.L0(str).toString()), str4, iIntValue, pw0.L0(str).toString(), I(str10));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0019 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int x(com.kiberportal.lite.WarpConfigsActivity r3, boolean r4) {
        /*
            java.util.List r0 = r3.T
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto La
            java.util.List r0 = com.kiberportal.lite.WarpConfigsActivity.c0
        La:
            r3.getClass()
            boolean r3 = r0.isEmpty()
            r1 = 0
            if (r3 == 0) goto L15
            return r1
        L15:
            java.util.Iterator r3 = r0.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.next()
            m81 r0 = (defpackage.m81) r0
            if (r4 == 0) goto L30
            boolean r2 = r0.n
            if (r2 != 0) goto L19
            boolean r0 = r0.o
            if (r0 == 0) goto L19
            goto L42
        L30:
            boolean r2 = r0.n
            if (r2 != 0) goto L19
            boolean r2 = r0.o
            if (r2 != 0) goto L19
            java.lang.String r0 = r0.f
            java.lang.String r2 = "bundled-seed"
            boolean r0 = defpackage.xw0.d0(r0, r2)
            if (r0 == 0) goto L19
        L42:
            int r1 = r1 + 1
            if (r1 < 0) goto L47
            goto L19
        L47:
            defpackage.jg.f0()
            r3 = 0
            throw r3
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.x(com.kiberportal.lite.WarpConfigsActivity, boolean):int");
    }

    public static JSONObject y(String str) throws IOException {
        String string = pw0.L0(pw0.x0(pw0.L0(str).toString(), "vpn://")).toString();
        if (pw0.s0(string)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(string.length() + 4);
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (cCharAt == '-') {
                cCharAt = '+';
            } else if (cCharAt == '_') {
                cCharAt = '/';
            }
            sb.append(cCharAt);
        }
        while (sb.length() % 4 != 0) {
            sb.append('=');
        }
        byte[] bArrDecode = Base64.getDecoder().decode(sb.toString());
        if (bArrDecode.length <= 5) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new InflaterInputStream(new ByteArrayInputStream(o8.P(bArrDecode, 4, bArrDecode.length))), rd.a), 8192);
        try {
            String strI = nf0.I(bufferedReader);
            bufferedReader.close();
            if (pw0.s0(strI)) {
                return null;
            }
            return new JSONObject(strI);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nf0.h(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static z71 z(z71 z71Var, int i, String str) {
        int i2;
        String str2;
        String str3 = z71Var != null ? z71Var.c : null;
        if (str3 == null) {
            str3 = "";
        }
        if (z71Var != null) {
            int i3 = z71Var.e;
            if (i3 < 0) {
                i3 = 0;
            }
            i2 = i3;
        } else {
            i2 = 0;
        }
        int i4 = z71Var != null ? z71Var.d : 0;
        Integer numValueOf = i2 > 0 ? Integer.valueOf(i2) : null;
        int iM = ym.m(i4, 0, numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
        String str4 = D(str3) ? "Адаптация остановлена" : "Проверка остановлена";
        if (str != null) {
            str2 = str;
        } else {
            if (i2 > 0 && iM > 0) {
                str = str4 + " на " + iM + " из " + i2;
            } else if (i2 > 0) {
                str = str4 + " на 0 из " + i2;
            } else {
                str2 = str4;
            }
            str2 = str;
        }
        return new z71(false, Math.max(z71Var != null ? z71Var.b : 0, i), str2, iM, i2, System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c1  */
    /* JADX WARN: Type inference failed for: r16v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v41, types: [cz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.u71 A(java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.A(java.lang.String):u71");
    }

    public final void C(String str) {
        String str2;
        Object rq0Var;
        String string = pw0.L0(str).toString();
        if (pw0.s0(string)) {
            str2 = "";
        } else {
            Pattern patternCompile = Pattern.compile("^https://github\\.com/([^/]+)/([^/]+)/(?:blob|raw)/([^/]+)/(.+)$", 66);
            patternCompile.getClass();
            Matcher matcher = patternCompile.matcher(string);
            matcher.getClass();
            ra0 ra0Var = !matcher.matches() ? null : new ra0(matcher, string);
            if (ra0Var != null) {
                string = "https://raw.githubusercontent.com/" + ((String) ((qa0) ra0Var.a()).get(1)) + '/' + ((String) ((qa0) ra0Var.a()).get(2)) + '/' + ((String) ((qa0) ra0Var.a()).get(3)) + '/' + ((String) ((qa0) ra0Var.a()).get(4));
            }
            str2 = string;
        }
        if (pw0.s0(str2)) {
            return;
        }
        try {
            rq0Var = new URL(str2).getHost();
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        String str3 = (String) (rq0Var instanceof rq0 ? null : rq0Var);
        String str4 = str3 == null ? "" : str3;
        new Thread(new k90((j4) this, str2, (Object) new pa1(this, str4), str4, 6)).start();
    }

    public final boolean F(m81 m81Var) {
        int iIntValue;
        String str;
        String string;
        String str2;
        m81Var.getClass();
        if (m81Var.n) {
            return false;
        }
        tf tfVar = this.B;
        String strM = null;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String string2 = pw0.L0(tfVar.w0()).toString();
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        g71 g71VarB2 = tfVar2.B2();
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        int iX0 = tfVar3.x0();
        Integer numValueOf = Integer.valueOf(iX0);
        if (1 > iX0 || iX0 >= 65536) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            Integer numValueOf2 = (g71VarB2 == null || (str = g71VarB2.f) == null) ? null : Integer.valueOf(N(str));
            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        }
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        String strV0 = tfVar4.v0();
        if (strV0 != null && (string = pw0.L0(strV0).toString()) != null) {
            String strY0 = pw0.y0(pw0.x0(string, "["), "]");
            if (!pw0.s0(strY0)) {
                strM = strY0;
            } else if (g71VarB2 != null && (str2 = g71VarB2.f) != null) {
                strM = M(str2);
            }
        }
        if (strM == null) {
            strM = "";
        }
        return xw0.d0(string2, m81Var.c) && iIntValue == m81Var.e && strM.equalsIgnoreCase(m81Var.d);
    }

    public final boolean G() throws SecurityException {
        ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
        if (activityManager == null) {
            return false;
        }
        List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
        runningServices.getClass();
        if (runningServices.isEmpty()) {
            return false;
        }
        Iterator<T> it = runningServices.iterator();
        while (it.hasNext()) {
            if (a40.a(((ActivityManager.RunningServiceInfo) it.next()).service.getClassName(), PortalVpnService.class.getName())) {
                return true;
            }
        }
        return false;
    }

    public final void S(boolean z) {
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        z71 z71VarA1 = tfVar.A1();
        if (z71VarA1 == null) {
            return;
        }
        String string = z71VarA1.c;
        if (z71VarA1.a && !G() && System.currentTimeMillis() - z71VarA1.f >= 3500) {
            z71 z71VarZ = z(z71VarA1, x(this, false), this.O ? null : D(string) ? "Адаптация завершена" : "Проверка завершена");
            String str = z71VarZ.c;
            tf tfVar2 = this.B;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            tf.D4(tfVar2, false, z71VarZ.b, str, z71VarZ.d, z71VarZ.e);
            d0(z71VarZ.d, z71VarZ.e, str, false);
            X();
            return;
        }
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar3.a1();
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar4.b1();
        int i = z71VarA1.d;
        int i2 = z71VarA1.e;
        if (xw0.j0(string, "Проверяем новые WARP-конфигурации", false) && i2 > 0) {
            StringBuilder sb = new StringBuilder("Проверяем конфигурацию ");
            sb.append(i >= 1 ? i : 1);
            sb.append(" из ");
            sb.append(i2);
            sb.append("...");
            string = sb.toString();
        }
        z71 z71VarA = z71.a(z71VarA1, false, string, i, i2, 0L, 35);
        if (z || !z71VarA.equals(this.R)) {
            this.R = z71VarA;
            boolean z2 = z71VarA.a;
            String str2 = z71VarA.c;
            if (pw0.s0(str2)) {
                str2 = this.N;
            }
            Math.max(z71VarA.b, x(this, false));
            d0(z71VarA.d, z71VarA.e, str2, z2);
            X();
        }
    }

    public final void T() {
        List list = c0;
        if (list.isEmpty()) {
            return;
        }
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zF2 = tfVar.f2();
        this.T = list;
        e0(f0);
        W(zF2 ? e0 : d0, zF2, zF2 ? h0 : g0);
    }

    public final String U(m81 m81Var) {
        List list = m81Var.B;
        String str = m81Var.f;
        int i = m81Var.e;
        String str2 = m81Var.g;
        String str3 = m81Var.A;
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((j81) it.next()).a));
        }
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        ArrayList arrayListC0 = ig.C0(arrayList, tfVar.V0(13, m81Var.b, m81Var.c, m81Var.d, m81Var.m));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListC0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListC0.get(i2);
            i2++;
            int iIntValue = ((Number) obj).intValue();
            if (1 <= iIntValue && iIntValue < 65536 && iIntValue != i) {
                arrayList2.add(obj);
            }
        }
        List listH0 = ig.H0(ig.M0(ig.O0(arrayList2)), 12);
        if (m81Var.n) {
            return str2;
        }
        if (m81Var.o) {
            String string = pw0.L0(str2).toString();
            boolean zL0 = pw0.l0(string, "PREFERRED_SNI", true);
            boolean zL02 = pw0.l0(string, "PREFERRED_PORTS", true);
            if ((pw0.s0(str3) || zL0) && (listH0.isEmpty() || zL02)) {
                return string;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            if (!pw0.s0(str3) && !zL0) {
                sb.append('\n');
                sb.append("PREFERRED_SNI=".concat(str3));
            }
            if (!listH0.isEmpty() && !zL02) {
                sb.append('\n');
                sb.append("PREFERRED_PORTS=".concat(ig.x0(listH0, ",", null, 62)));
            }
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HOST=" + m81Var.d);
        sb2.append('\n');
        sb2.append("PORT=" + i);
        sb2.append('\n');
        String upperCase = m81Var.b.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        sb2.append("PROTOCOL=".concat(upperCase));
        sb2.append('\n');
        sb2.append("STRATEGY=".concat(c.F(str2, m81Var.c)));
        sb2.append('\n');
        if (!pw0.s0(str)) {
            sb2.append("SOURCE=".concat(str));
            sb2.append('\n');
        }
        if (!pw0.s0(str3)) {
            sb2.append("PREFERRED_SNI=".concat(str3));
            sb2.append('\n');
        }
        if (!listH0.isEmpty()) {
            sb2.append("PREFERRED_PORTS=".concat(ig.x0(listH0, ",", null, 62)));
            sb2.append('\n');
        }
        return pw0.L0(sb2.toString()).toString();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:93:0x022c
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    public final void W(java.util.List r34, boolean r35, java.lang.Double r36) {
        /*
            Method dump skipped, instructions count: 1477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.W(java.util.List, boolean, java.lang.Double):void");
    }

    public final void X() {
        T();
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zF2 = tfVar.f2();
        cw0 cw0Var = this.M;
        if (cw0Var != null) {
            cw0Var.i(null);
        }
        this.M = c.C(jc1.F(this), null, 0, new y71(zF2, this, null), 3);
    }

    public final void Y(u71 u71Var) throws JSONException, IOException {
        String str = (String) ig.t0(u71Var.e);
        this.V = str;
        if (str != null && !pw0.s0(this.U)) {
            this.U = "";
            try {
                ((EditText) findViewById(R.id.et_config_search)).setText("");
            } catch (Throwable unused) {
            }
        }
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.R4(true);
        e0(x(this, true));
        X();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.WarpConfigsActivity.Z():void");
    }

    public final void a0(String str, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        intent.putExtra("android.intent.extra.TEXT", str);
        startActivity(Intent.createChooser(intent, "Поделиться"));
    }

    public final List b0(List list, boolean z) {
        ArrayList arrayList;
        List listG0;
        List list2;
        if (z) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                m81 m81Var = (m81) obj;
                if (!m81Var.n && m81Var.o) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                m81 m81Var2 = (m81) obj2;
                if (!m81Var2.n && !m81Var2.o && xw0.d0(m81Var2.f, "bundled-seed")) {
                    arrayList.add(obj2);
                }
            }
        }
        int i = 6;
        int i2 = 8;
        int i3 = 13;
        int i4 = 12;
        int i5 = 15;
        int i6 = 10;
        int i7 = 14;
        if (z) {
            listG0 = ig.G0(arrayList, new wk0(i7, new wk0(i3, new wk0(i4, new vk0(new vk0(new vk0(new vk0(new vk0(new vk0(new xk0(i5), i7, this), i5, this), i, this), 7, this), i2, this), i, this)))));
        } else {
            int i8 = 9;
            int i9 = 11;
            listG0 = ig.G0(arrayList, new wk0(i9, new wk0(i6, new wk0(i8, new wk0(i2, new wk0(i5, new vk0(new vk0(new vk0(new vk0(new vk0(new vk0(new vk0(new xk0(i7), i8, this), i6, this), i9, this), i4, this), i3, this), 4, this), 5, this)))))));
        }
        tf tfVar = this.B;
        ArrayList arrayListC0 = null;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String string = tfVar.b.getString(z ? "warp_manual_order_imported" : "warp_manual_order_builtin", null);
        if (string == null) {
            string = "";
        }
        if (pw0.s0(string)) {
            list2 = au.d;
        } else {
            List listB0 = pw0.B0(string, new char[]{'\n'}, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listB0) {
                if (!pw0.s0((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            list2 = arrayList2;
        }
        if (!list2.isEmpty()) {
            e30 e30VarQ0 = ig.Q0(list2);
            int iU = na0.U(kg.h0(e30VarQ0, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iU >= 16 ? iU : 16);
            Iterator it = e30VarQ0.iterator();
            while (true) {
                fs fsVar = (fs) it;
                if (!fsVar.e.hasNext()) {
                    break;
                }
                d30 d30Var = (d30) fsVar.next();
                linkedHashMap.put((String) d30Var.b, Integer.valueOf(d30Var.a));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : listG0) {
                if (linkedHashMap.containsKey(((m81) obj4).a)) {
                    arrayList3.add(obj4);
                }
            }
            List listG02 = ig.G0(arrayList3, new mk0(linkedHashMap));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : listG0) {
                if (!linkedHashMap.containsKey(((m81) obj5).a)) {
                    arrayList4.add(obj5);
                }
            }
            arrayListC0 = ig.C0(listG02, arrayList4);
        }
        return arrayListC0 == null ? listG0 : arrayListC0;
    }

    public final void c0() throws JSONException, IOException {
        this.O = false;
        this.P = true;
        this.Q = "adaptation";
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strS0 = tfVar.s0();
        if (strS0.equals("eu") || strS0.equals("us")) {
            strS0 = "ru";
        }
        Intent intent = new Intent(this, (Class<?>) PortalVpnService.class);
        intent.setAction("START_WARP_NETWORK_ADAPTATION");
        intent.putExtra("exit_region", strS0);
        int iX = x(this, false);
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        tf.D4(tfVar2, true, iX, "Адаптация WARP к текущей сети...", 0, 0);
        this.L = true;
        d0(0, 0, "Адаптация WARP к текущей сети...", true);
        ym.K(this, intent);
    }

    public final void d0(int i, int i2, String str, boolean z) {
        this.L = z;
        if (z) {
            getWindow().addFlags(128);
        } else {
            getWindow().clearFlags(128);
        }
        if (!z) {
            this.O = false;
            this.P = false;
        }
        String str2 = pw0.s0(str) ? this.N : str;
        this.N = str2;
        boolean z2 = true;
        boolean z3 = z && (this.P || D(str2));
        TextView textView = this.C;
        if (textView == null) {
            a40.H("btnCreate");
            throw null;
        }
        textView.setEnabled(!this.O);
        TextView textView2 = this.C;
        if (textView2 == null) {
            a40.H("btnCreate");
            throw null;
        }
        String str3 = "Сгенерировать новые";
        if ((!z || !z3) && z) {
            str3 = this.O ? "Останавливаем..." : "Остановить";
        }
        textView2.setText(str3);
        TextView textView3 = this.E;
        if (textView3 == null) {
            a40.H("btnAdapt");
            throw null;
        }
        if (this.O || (z && !z3)) {
            z2 = false;
        }
        textView3.setEnabled(z2);
        TextView textView4 = this.E;
        if (textView4 == null) {
            a40.H("btnAdapt");
            throw null;
        }
        textView4.setText((z3 && this.O) ? "Останавливаем..." : z3 ? "Остановить адаптацию" : "Адаптация к условиям сети");
        TextView textView5 = this.G;
        if (textView5 == null) {
            a40.H("tvStatus");
            throw null;
        }
        if (pw0.s0(str)) {
            str = z ? "Идёт проверка..." : "Готово к проверке";
        }
        textView5.setText(str);
        WarpDiscoveryTrailView warpDiscoveryTrailView = this.I;
        if (warpDiscoveryTrailView == null) {
            a40.H("trailView");
            throw null;
        }
        warpDiscoveryTrailView.setRunning(z);
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zF2 = tfVar.f2();
        int iX = x(this, zF2);
        int i3 = i2 < 0 ? 0 : i2;
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf = null;
        }
        int iM = ym.m(i, 0, numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
        if (!z || i3 <= 0 || this.S != i3) {
            this.S = i3;
        }
        TextView textView6 = this.H;
        if (textView6 == null) {
            a40.H("tvProgress");
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        if (z3) {
            sb.append("Профили: ");
            sb.append(iX);
            if (i2 > 0) {
                sb.append("    Попытка: ");
                sb.append(iM >= 0 ? iM : 0);
                sb.append("/");
                sb.append(i2);
            }
        } else {
            sb.append("Сохранено: ");
            sb.append(iX);
            if (i2 > 0) {
                sb.append("    ");
                sb.append(iM >= 0 ? iM : 0);
                sb.append("/");
                sb.append(i2);
            }
        }
        textView6.setText(sb.toString());
        TextView textView7 = this.H;
        if (zF2) {
            if (textView7 != null) {
                textView7.setTextColor(Color.parseColor("#F3C94A"));
                return;
            } else {
                a40.H("tvProgress");
                throw null;
            }
        }
        if (textView7 != null) {
            textView7.setTextColor(Color.parseColor("#6C7CFF"));
        } else {
            a40.H("tvProgress");
            throw null;
        }
    }

    public final void e0(int i) {
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zF2 = tfVar.f2();
        String str = zF2 ? "Активно: <font color='#F3C94A'>импортированные</font>" : "Активно: <font color='#6C7CFF'>встроенные</font>";
        TextView textView = this.F;
        if (textView == null) {
            a40.H("btnImportedOnly");
            throw null;
        }
        textView.setText(Html.fromHtml(str, 0));
        TextView textView2 = this.F;
        if (textView2 != null) {
            textView2.setAlpha((!zF2 || i > 0) ? 1.0f : 0.78f);
        } else {
            a40.H("btnImportedOnly");
            throw null;
        }
    }

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException, IOException {
        List<File> listAsList;
        Object rq0Var;
        super.onCreate(bundle);
        setContentView(R.layout.activity_warp_configs);
        Set set = jh0.a;
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        jh0.a(viewFindViewById);
        this.B = new tf(this);
        View viewFindViewById2 = findViewById(R.id.btn_create_new);
        viewFindViewById2.getClass();
        this.C = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.btn_paste_config);
        viewFindViewById3.getClass();
        this.D = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.btn_adapt_network);
        viewFindViewById4.getClass();
        this.E = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.btn_imported_only);
        viewFindViewById5.getClass();
        this.F = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tv_discovery_status);
        viewFindViewById6.getClass();
        this.G = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tv_discovery_progress);
        viewFindViewById7.getClass();
        this.H = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.view_discovery_trail);
        viewFindViewById8.getClass();
        this.I = (WarpDiscoveryTrailView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.rv_configs);
        viewFindViewById9.getClass();
        RecyclerView recyclerView = (RecyclerView) viewFindViewById9;
        this.J = recyclerView;
        final int i = 1;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        View viewFindViewById10 = findViewById(R.id.tv_empty);
        viewFindViewById10.getClass();
        this.K = (TextView) viewFindViewById10;
        ((EditText) findViewById(R.id.et_config_search)).addTextChangedListener(new op(this, 3));
        TextView textView = this.C;
        String str = null;
        if (textView == null) {
            a40.H("btnCreate");
            throw null;
        }
        TextView textView2 = this.D;
        if (textView2 == null) {
            a40.H("btnPaste");
            throw null;
        }
        TextView textView3 = this.E;
        if (textView3 == null) {
            a40.H("btnAdapt");
            throw null;
        }
        TextView textView4 = this.F;
        if (textView4 == null) {
            a40.H("btnImportedOnly");
            throw null;
        }
        final int i2 = 2;
        View[] viewArr = {textView, textView2, textView3, textView4};
        UiModeManager uiModeManager = (UiModeManager) kk.b(this, UiModeManager.class);
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            for (int i3 = 0; i3 < 4; i3++) {
                View view = viewArr[i3];
                view.setFocusable(true);
                view.setFocusableInTouchMode(false);
                if (Build.VERSION.SDK_INT >= 26) {
                    view.setDefaultFocusHighlightEnabled(false);
                }
                view.setOnFocusChangeListener(new w11());
            }
        }
        TextView textView5 = this.C;
        if (textView5 == null) {
            a40.H("btnCreate");
            throw null;
        }
        textView5.setOnClickListener(new o71());
        TextView textView6 = this.D;
        if (textView6 == null) {
            a40.H("btnPaste");
            throw null;
        }
        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: r71
            public final /* synthetic */ WarpConfigsActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                int i4 = 1;
                int i5 = 0;
                switch (i) {
                    case 0:
                        WarpConfigsActivity warpConfigsActivity = this.e;
                        tf tfVar = warpConfigsActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        u61 u61VarZ1 = tfVar.z1();
                        tf tfVar2 = warpConfigsActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        int iD = tfVar2.D();
                        w60 w60VarG = sn0.g();
                        w60VarG.add(new ug0("Вставить из буфера обмена", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showPasteDialog", "showPasteDialog()V", 0, 0, 3)));
                        w60VarG.add(new ug0("Вставить из файла", new h71(warpConfigsActivity, i5)));
                        w60VarG.add(new ug0("Вставить из архива (zip/rar/7z)", new h71(warpConfigsActivity, i4)));
                        w60VarG.add(new ug0("Вставить из URL-подписки", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showImportUrlDialog", "showImportUrlDialog()V", 0, 0, 4)));
                        if (u61VarZ1 != null) {
                            w60VarG.add(new ug0("Управление подпиской", new i71(warpConfigsActivity, u61VarZ1, i5)));
                        }
                        w60VarG.add(new ug0("Экспортировать текущую", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "shareCurrentConfig", "shareCurrentConfig()V", 0, 0, 5)));
                        w60VarG.add(new ug0("Экспортировать все", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "shareAllConfigs", "shareAllConfigs()V", 0, 0, 6)));
                        if (iD > 0) {
                            w60VarG.add(new ug0("Удалить все импортированные (" + iD + ')', new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showClearImportedDialog", "showClearImportedDialog()V", 0, 0, 7)));
                        }
                        w60 w60VarD = sn0.d(w60VarG);
                        ir irVar = new ir(warpConfigsActivity);
                        w2 w2Var = (w2) irVar.e;
                        w2Var.e = warpConfigsActivity.u(u61VarZ1);
                        ArrayList arrayList = new ArrayList(kg.h0(w60VarD, 10));
                        ListIterator listIterator = w60VarD.listIterator(0);
                        while (true) {
                            u60 u60Var = (u60) listIterator;
                            if (!u60Var.hasNext()) {
                                CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new String[0]);
                                j71 j71Var = new j71(w60VarD, i5);
                                w2Var.n = charSequenceArr;
                                w2Var.p = j71Var;
                                w2Var.i = "Отмена";
                                irVar.j();
                                return;
                            }
                            arrayList.add((String) ((ug0) u60Var.next()).d);
                        }
                    case 1:
                        WarpConfigsActivity warpConfigsActivity2 = this.e;
                        if (!warpConfigsActivity2.L || (!warpConfigsActivity2.P && !WarpConfigsActivity.D(warpConfigsActivity2.N))) {
                            if (warpConfigsActivity2.L) {
                                return;
                            }
                            Intent intentPrepare = VpnService.prepare(warpConfigsActivity2);
                            if (intentPrepare == null) {
                                warpConfigsActivity2.c0();
                                return;
                            }
                            warpConfigsActivity2.Q = "adaptation";
                            int iX = WarpConfigsActivity.x(warpConfigsActivity2, false);
                            tf tfVar3 = warpConfigsActivity2.B;
                            if (tfVar3 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar3, false, iX, "Разрешите Киберпортал использовать VPN для адаптации WARP", 0, 0);
                            warpConfigsActivity2.d0(0, 0, "Разрешите Киберпортал использовать VPN для адаптации WARP", false);
                            if (ym.C(warpConfigsActivity2.a0, intentPrepare)) {
                                return;
                            }
                            tf tfVar4 = warpConfigsActivity2.B;
                            if (tfVar4 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar4, false, iX, "Прошивка не показала окно согласия на VPN", 0, 0);
                            warpConfigsActivity2.d0(0, 0, "Прошивка не показала окно согласия на VPN", false);
                            Toast.makeText(warpConfigsActivity2, "Прошивка не показывает системное окно согласия на VPN. Обходной путь по ADB: appops set com.kiberportal.lite ACTIVATE_VPN allow", 1).show();
                            return;
                        }
                        warpConfigsActivity2.O = true;
                        TextView textView7 = warpConfigsActivity2.C;
                        if (textView7 == null) {
                            a40.H("btnCreate");
                            throw null;
                        }
                        textView7.setEnabled(false);
                        TextView textView8 = warpConfigsActivity2.C;
                        if (textView8 == null) {
                            a40.H("btnCreate");
                            throw null;
                        }
                        textView8.setText("Останавливаем...");
                        TextView textView9 = warpConfigsActivity2.G;
                        if (textView9 == null) {
                            a40.H("tvStatus");
                            throw null;
                        }
                        textView9.setText("Останавливаем проверку...");
                        if (warpConfigsActivity2.G()) {
                            Intent intent = new Intent(warpConfigsActivity2, (Class<?>) PortalVpnService.class);
                            intent.setAction("STOP_WARP_CONFIG_DISCOVERY");
                            warpConfigsActivity2.startService(intent);
                            return;
                        }
                        int iX2 = WarpConfigsActivity.x(warpConfigsActivity2, false);
                        tf tfVar5 = warpConfigsActivity2.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        z71 z71VarZ = WarpConfigsActivity.z(tfVar5.A1(), iX2, null);
                        String str2 = z71VarZ.c;
                        tf tfVar6 = warpConfigsActivity2.B;
                        if (tfVar6 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.D4(tfVar6, false, z71VarZ.b, str2, z71VarZ.d, z71VarZ.e);
                        warpConfigsActivity2.d0(z71VarZ.d, z71VarZ.e, str2, false);
                        return;
                    default:
                        WarpConfigsActivity warpConfigsActivity3 = this.e;
                        tf tfVar7 = warpConfigsActivity3.B;
                        if (tfVar7 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean z = !tfVar7.f2();
                        tf tfVar8 = warpConfigsActivity3.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar8.R4(z);
                        warpConfigsActivity3.e0(WarpConfigsActivity.f0);
                        if (WarpConfigsActivity.c0.isEmpty()) {
                            warpConfigsActivity3.X();
                            return;
                        } else {
                            warpConfigsActivity3.T();
                            return;
                        }
                }
            }
        });
        TextView textView7 = this.E;
        if (textView7 == null) {
            a40.H("btnAdapt");
            throw null;
        }
        textView7.setOnClickListener(new View.OnClickListener(this) { // from class: r71
            public final /* synthetic */ WarpConfigsActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                int i4 = 1;
                int i5 = 0;
                switch (i) {
                    case 0:
                        WarpConfigsActivity warpConfigsActivity = this.e;
                        tf tfVar = warpConfigsActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        u61 u61VarZ1 = tfVar.z1();
                        tf tfVar2 = warpConfigsActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        int iD = tfVar2.D();
                        w60 w60VarG = sn0.g();
                        w60VarG.add(new ug0("Вставить из буфера обмена", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showPasteDialog", "showPasteDialog()V", 0, 0, 3)));
                        w60VarG.add(new ug0("Вставить из файла", new h71(warpConfigsActivity, i5)));
                        w60VarG.add(new ug0("Вставить из архива (zip/rar/7z)", new h71(warpConfigsActivity, i4)));
                        w60VarG.add(new ug0("Вставить из URL-подписки", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showImportUrlDialog", "showImportUrlDialog()V", 0, 0, 4)));
                        if (u61VarZ1 != null) {
                            w60VarG.add(new ug0("Управление подпиской", new i71(warpConfigsActivity, u61VarZ1, i5)));
                        }
                        w60VarG.add(new ug0("Экспортировать текущую", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "shareCurrentConfig", "shareCurrentConfig()V", 0, 0, 5)));
                        w60VarG.add(new ug0("Экспортировать все", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "shareAllConfigs", "shareAllConfigs()V", 0, 0, 6)));
                        if (iD > 0) {
                            w60VarG.add(new ug0("Удалить все импортированные (" + iD + ')', new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showClearImportedDialog", "showClearImportedDialog()V", 0, 0, 7)));
                        }
                        w60 w60VarD = sn0.d(w60VarG);
                        ir irVar = new ir(warpConfigsActivity);
                        w2 w2Var = (w2) irVar.e;
                        w2Var.e = warpConfigsActivity.u(u61VarZ1);
                        ArrayList arrayList = new ArrayList(kg.h0(w60VarD, 10));
                        ListIterator listIterator = w60VarD.listIterator(0);
                        while (true) {
                            u60 u60Var = (u60) listIterator;
                            if (!u60Var.hasNext()) {
                                CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new String[0]);
                                j71 j71Var = new j71(w60VarD, i5);
                                w2Var.n = charSequenceArr;
                                w2Var.p = j71Var;
                                w2Var.i = "Отмена";
                                irVar.j();
                                return;
                            }
                            arrayList.add((String) ((ug0) u60Var.next()).d);
                        }
                    case 1:
                        WarpConfigsActivity warpConfigsActivity2 = this.e;
                        if (!warpConfigsActivity2.L || (!warpConfigsActivity2.P && !WarpConfigsActivity.D(warpConfigsActivity2.N))) {
                            if (warpConfigsActivity2.L) {
                                return;
                            }
                            Intent intentPrepare = VpnService.prepare(warpConfigsActivity2);
                            if (intentPrepare == null) {
                                warpConfigsActivity2.c0();
                                return;
                            }
                            warpConfigsActivity2.Q = "adaptation";
                            int iX = WarpConfigsActivity.x(warpConfigsActivity2, false);
                            tf tfVar3 = warpConfigsActivity2.B;
                            if (tfVar3 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar3, false, iX, "Разрешите Киберпортал использовать VPN для адаптации WARP", 0, 0);
                            warpConfigsActivity2.d0(0, 0, "Разрешите Киберпортал использовать VPN для адаптации WARP", false);
                            if (ym.C(warpConfigsActivity2.a0, intentPrepare)) {
                                return;
                            }
                            tf tfVar4 = warpConfigsActivity2.B;
                            if (tfVar4 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar4, false, iX, "Прошивка не показала окно согласия на VPN", 0, 0);
                            warpConfigsActivity2.d0(0, 0, "Прошивка не показала окно согласия на VPN", false);
                            Toast.makeText(warpConfigsActivity2, "Прошивка не показывает системное окно согласия на VPN. Обходной путь по ADB: appops set com.kiberportal.lite ACTIVATE_VPN allow", 1).show();
                            return;
                        }
                        warpConfigsActivity2.O = true;
                        TextView textView72 = warpConfigsActivity2.C;
                        if (textView72 == null) {
                            a40.H("btnCreate");
                            throw null;
                        }
                        textView72.setEnabled(false);
                        TextView textView8 = warpConfigsActivity2.C;
                        if (textView8 == null) {
                            a40.H("btnCreate");
                            throw null;
                        }
                        textView8.setText("Останавливаем...");
                        TextView textView9 = warpConfigsActivity2.G;
                        if (textView9 == null) {
                            a40.H("tvStatus");
                            throw null;
                        }
                        textView9.setText("Останавливаем проверку...");
                        if (warpConfigsActivity2.G()) {
                            Intent intent = new Intent(warpConfigsActivity2, (Class<?>) PortalVpnService.class);
                            intent.setAction("STOP_WARP_CONFIG_DISCOVERY");
                            warpConfigsActivity2.startService(intent);
                            return;
                        }
                        int iX2 = WarpConfigsActivity.x(warpConfigsActivity2, false);
                        tf tfVar5 = warpConfigsActivity2.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        z71 z71VarZ = WarpConfigsActivity.z(tfVar5.A1(), iX2, null);
                        String str2 = z71VarZ.c;
                        tf tfVar6 = warpConfigsActivity2.B;
                        if (tfVar6 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.D4(tfVar6, false, z71VarZ.b, str2, z71VarZ.d, z71VarZ.e);
                        warpConfigsActivity2.d0(z71VarZ.d, z71VarZ.e, str2, false);
                        return;
                    default:
                        WarpConfigsActivity warpConfigsActivity3 = this.e;
                        tf tfVar7 = warpConfigsActivity3.B;
                        if (tfVar7 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean z = !tfVar7.f2();
                        tf tfVar8 = warpConfigsActivity3.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar8.R4(z);
                        warpConfigsActivity3.e0(WarpConfigsActivity.f0);
                        if (WarpConfigsActivity.c0.isEmpty()) {
                            warpConfigsActivity3.X();
                            return;
                        } else {
                            warpConfigsActivity3.T();
                            return;
                        }
                }
            }
        });
        TextView textView8 = this.F;
        if (textView8 == null) {
            a40.H("btnImportedOnly");
            throw null;
        }
        textView8.setOnClickListener(new View.OnClickListener(this) { // from class: r71
            public final /* synthetic */ WarpConfigsActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                int i4 = 1;
                int i5 = 0;
                switch (i2) {
                    case 0:
                        WarpConfigsActivity warpConfigsActivity = this.e;
                        tf tfVar = warpConfigsActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        u61 u61VarZ1 = tfVar.z1();
                        tf tfVar2 = warpConfigsActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        int iD = tfVar2.D();
                        w60 w60VarG = sn0.g();
                        w60VarG.add(new ug0("Вставить из буфера обмена", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showPasteDialog", "showPasteDialog()V", 0, 0, 3)));
                        w60VarG.add(new ug0("Вставить из файла", new h71(warpConfigsActivity, i5)));
                        w60VarG.add(new ug0("Вставить из архива (zip/rar/7z)", new h71(warpConfigsActivity, i4)));
                        w60VarG.add(new ug0("Вставить из URL-подписки", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showImportUrlDialog", "showImportUrlDialog()V", 0, 0, 4)));
                        if (u61VarZ1 != null) {
                            w60VarG.add(new ug0("Управление подпиской", new i71(warpConfigsActivity, u61VarZ1, i5)));
                        }
                        w60VarG.add(new ug0("Экспортировать текущую", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "shareCurrentConfig", "shareCurrentConfig()V", 0, 0, 5)));
                        w60VarG.add(new ug0("Экспортировать все", new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "shareAllConfigs", "shareAllConfigs()V", 0, 0, 6)));
                        if (iD > 0) {
                            w60VarG.add(new ug0("Удалить все импортированные (" + iD + ')', new cf0(0, warpConfigsActivity, WarpConfigsActivity.class, "showClearImportedDialog", "showClearImportedDialog()V", 0, 0, 7)));
                        }
                        w60 w60VarD = sn0.d(w60VarG);
                        ir irVar = new ir(warpConfigsActivity);
                        w2 w2Var = (w2) irVar.e;
                        w2Var.e = warpConfigsActivity.u(u61VarZ1);
                        ArrayList arrayList = new ArrayList(kg.h0(w60VarD, 10));
                        ListIterator listIterator = w60VarD.listIterator(0);
                        while (true) {
                            u60 u60Var = (u60) listIterator;
                            if (!u60Var.hasNext()) {
                                CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new String[0]);
                                j71 j71Var = new j71(w60VarD, i5);
                                w2Var.n = charSequenceArr;
                                w2Var.p = j71Var;
                                w2Var.i = "Отмена";
                                irVar.j();
                                return;
                            }
                            arrayList.add((String) ((ug0) u60Var.next()).d);
                        }
                    case 1:
                        WarpConfigsActivity warpConfigsActivity2 = this.e;
                        if (!warpConfigsActivity2.L || (!warpConfigsActivity2.P && !WarpConfigsActivity.D(warpConfigsActivity2.N))) {
                            if (warpConfigsActivity2.L) {
                                return;
                            }
                            Intent intentPrepare = VpnService.prepare(warpConfigsActivity2);
                            if (intentPrepare == null) {
                                warpConfigsActivity2.c0();
                                return;
                            }
                            warpConfigsActivity2.Q = "adaptation";
                            int iX = WarpConfigsActivity.x(warpConfigsActivity2, false);
                            tf tfVar3 = warpConfigsActivity2.B;
                            if (tfVar3 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar3, false, iX, "Разрешите Киберпортал использовать VPN для адаптации WARP", 0, 0);
                            warpConfigsActivity2.d0(0, 0, "Разрешите Киберпортал использовать VPN для адаптации WARP", false);
                            if (ym.C(warpConfigsActivity2.a0, intentPrepare)) {
                                return;
                            }
                            tf tfVar4 = warpConfigsActivity2.B;
                            if (tfVar4 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tf.D4(tfVar4, false, iX, "Прошивка не показала окно согласия на VPN", 0, 0);
                            warpConfigsActivity2.d0(0, 0, "Прошивка не показала окно согласия на VPN", false);
                            Toast.makeText(warpConfigsActivity2, "Прошивка не показывает системное окно согласия на VPN. Обходной путь по ADB: appops set com.kiberportal.lite ACTIVATE_VPN allow", 1).show();
                            return;
                        }
                        warpConfigsActivity2.O = true;
                        TextView textView72 = warpConfigsActivity2.C;
                        if (textView72 == null) {
                            a40.H("btnCreate");
                            throw null;
                        }
                        textView72.setEnabled(false);
                        TextView textView82 = warpConfigsActivity2.C;
                        if (textView82 == null) {
                            a40.H("btnCreate");
                            throw null;
                        }
                        textView82.setText("Останавливаем...");
                        TextView textView9 = warpConfigsActivity2.G;
                        if (textView9 == null) {
                            a40.H("tvStatus");
                            throw null;
                        }
                        textView9.setText("Останавливаем проверку...");
                        if (warpConfigsActivity2.G()) {
                            Intent intent = new Intent(warpConfigsActivity2, (Class<?>) PortalVpnService.class);
                            intent.setAction("STOP_WARP_CONFIG_DISCOVERY");
                            warpConfigsActivity2.startService(intent);
                            return;
                        }
                        int iX2 = WarpConfigsActivity.x(warpConfigsActivity2, false);
                        tf tfVar5 = warpConfigsActivity2.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        z71 z71VarZ = WarpConfigsActivity.z(tfVar5.A1(), iX2, null);
                        String str2 = z71VarZ.c;
                        tf tfVar6 = warpConfigsActivity2.B;
                        if (tfVar6 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.D4(tfVar6, false, z71VarZ.b, str2, z71VarZ.d, z71VarZ.e);
                        warpConfigsActivity2.d0(z71VarZ.d, z71VarZ.e, str2, false);
                        return;
                    default:
                        WarpConfigsActivity warpConfigsActivity3 = this.e;
                        tf tfVar7 = warpConfigsActivity3.B;
                        if (tfVar7 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean z = !tfVar7.f2();
                        tf tfVar8 = warpConfigsActivity3.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar8.R4(z);
                        warpConfigsActivity3.e0(WarpConfigsActivity.f0);
                        if (WarpConfigsActivity.c0.isEmpty()) {
                            warpConfigsActivity3.X();
                            return;
                        } else {
                            warpConfigsActivity3.T();
                            return;
                        }
                }
            }
        });
        Z();
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            Object[] objArrListFiles = externalFilesDir.listFiles(new l71());
            if (objArrListFiles != null) {
                xk0 xk0Var = new xk0(16);
                if (objArrListFiles.length != 0) {
                    objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
                    if (objArrListFiles.length > 1) {
                        Arrays.sort(objArrListFiles, xk0Var);
                    }
                }
                listAsList = Arrays.asList(objArrListFiles);
                listAsList.getClass();
            } else {
                listAsList = null;
            }
            if (listAsList == null) {
                listAsList = au.d;
            }
            if (!listAsList.isEmpty()) {
                String str2 = null;
                int i4 = 0;
                for (File file : listAsList) {
                    try {
                        file.getClass();
                        rq0Var = A(rv.i0(file, rd.a));
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    Object u71Var = new u71(i, 30, str);
                    if (rq0Var instanceof rq0) {
                        rq0Var = u71Var;
                    }
                    u71 u71Var2 = (u71) rq0Var;
                    i4 += u71Var2.a;
                    if (str2 == null || pw0.s0(str2)) {
                        str2 = u71Var2.d;
                    }
                    try {
                        file.renameTo(new File(file.getParentFile(), file.getName() + ".imported." + System.currentTimeMillis()));
                    } catch (Throwable unused) {
                    }
                }
                if (i4 > 0) {
                    tf tfVar = this.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar.R4(true);
                    e0(x(this, true));
                    X();
                    Toast.makeText(this, "Импортировано локально: " + i4, 0).show();
                } else if (str2 != null && !pw0.s0(str2)) {
                    Toast.makeText(this, str2, 1).show();
                }
            }
        }
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        z71 z71VarA1 = tfVar2.A1();
        this.R = z71VarA1;
        T();
        boolean z = z71VarA1 != null && z71VarA1.a;
        String str3 = "Готово к проверке";
        if (z71VarA1 != null) {
            String str4 = z71VarA1.c;
            if (!pw0.s0(str4)) {
                str3 = str4;
            }
        }
        x(this, false);
        d0(z71VarA1 != null ? z71VarA1.d : 0, z71VarA1 != null ? z71VarA1.e : 0, str3, z);
        e0(x(this, true));
        S(true);
        X();
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStart() {
        super.onStart();
        Z();
        IntentFilter intentFilter = new IntentFilter("com.kiberportal.lite.WARP_CONFIG_DISCOVERY");
        int i = Build.VERSION.SDK_INT;
        f5 f5Var = this.b0;
        if (i >= 33) {
            registerReceiver(f5Var, intentFilter, 4);
        } else {
            registerReceiver(f5Var, intentFilter);
        }
        S(true);
        Handler handler = this.W;
        z8 z8Var = this.X;
        handler.removeCallbacks(z8Var);
        handler.post(z8Var);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStop() {
        super.onStop();
        cw0 cw0Var = this.M;
        if (cw0Var != null) {
            cw0Var.i(null);
        }
        getWindow().clearFlags(128);
        this.W.removeCallbacks(this.X);
        try {
            unregisterReceiver(this.b0);
        } catch (Exception unused) {
        }
    }

    public final LinearLayout u(u61 u61Var) {
        Object rq0Var;
        String str;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(64, 48, 64, 16);
        TextView textView = new TextView(this);
        textView.setText("Импорт конфигураций");
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        linearLayout.addView(textView);
        if (u61Var == null) {
            return linearLayout;
        }
        String str2 = u61Var.a;
        TextView textView2 = new TextView(this);
        try {
            rq0Var = new URL(str2).getHost();
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        String str3 = (String) rq0Var;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = u61Var.b;
        long j = u61Var.f;
        if (pw0.s0(str4)) {
            if (!pw0.s0(str3)) {
                str2 = str3;
            }
            str4 = str2;
        }
        if (j > 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 60000;
            if (jCurrentTimeMillis < 1) {
                str = "только что";
            } else if (jCurrentTimeMillis < 60) {
                str = jCurrentTimeMillis + " мин назад";
            } else if (jCurrentTimeMillis < 1440) {
                str = (jCurrentTimeMillis / 60) + " ч назад";
            } else {
                str = (jCurrentTimeMillis / 1440) + " дн назад";
            }
        } else {
            str = "ещё не проверялась";
        }
        int i = u61Var.e;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        String strB = numValueOf != null ? gg0.b(numValueOf.intValue(), ", раз в ", " ч") : null;
        if (strB == null) {
            strB = "";
        }
        String str5 = u61Var.h;
        if (pw0.s0(str5)) {
            str5 = null;
        }
        String strConcat = str5 != null ? ", ".concat(str5) : null;
        String str6 = strConcat != null ? strConcat : "";
        StringBuilder sbK = gg0.k("Подписка: ", str4, "\nПрофилей: ");
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        sbK.append(tfVar.y1().size());
        sbK.append("\nПроверена: ");
        sbK.append(str);
        sbK.append(str6);
        sbK.append(strB);
        textView2.setText(sbK.toString());
        textView2.setTextSize(13.0f);
        textView2.setPadding(0, 16, 0, 0);
        textView2.setTextColor(Color.parseColor("#B0B0B0"));
        linearLayout.addView(textView2);
        return linearLayout;
    }
}
