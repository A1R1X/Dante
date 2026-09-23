package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AtomicFile;
import android.util.Log;
import android.view.ContentInfo;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class g81 implements jc0, rb0, s6, wb0, ek, gk, ve0, dt, ua0 {
    public static final Object f = new Object();
    public final /* synthetic */ int d;
    public Object e;

    public g81(int i, byte b) {
        Handler handler;
        Handler handlerB;
        this.d = i;
        switch (i) {
            case 10:
                TimeUnit.MINUTES.getClass();
                this.e = new ao0(qy0.h);
                return;
            case 14:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handlerB = s3.b(mainLooper);
                } else {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException e) {
                        e = e;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        handlerB = handler;
                        this.e = handlerB;
                        return;
                    } catch (InstantiationException e2) {
                        e = e2;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        handlerB = handler;
                        this.e = handlerB;
                        return;
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        handlerB = handler;
                        this.e = handlerB;
                        return;
                    } catch (InvocationTargetException e4) {
                        Throwable cause = e4.getCause();
                        if (cause instanceof RuntimeException) {
                            throw ((RuntimeException) cause);
                        }
                        if (!(cause instanceof Error)) {
                            throw new RuntimeException(cause);
                        }
                        throw ((Error) cause);
                    }
                    handlerB = handler;
                }
                this.e = handlerB;
                return;
            case 20:
                this.e = null;
                return;
            case 29:
                return;
            default:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.e = new b1(this);
                    return;
                } else {
                    this.e = new a1(this);
                    return;
                }
        }
    }

    public static g81 t(bb bbVar, int i) throws IOException {
        if (i < 0) {
            s7.h(c40.k("totalNumberOfValues must be bigger than 0, is ", i));
            return null;
        }
        int i2 = bbVar.read() + 1;
        if (i2 == 0) {
            s7.x("Cannot read the size of the encoded tree, unexpected end of stream");
            return null;
        }
        byte[] bArrB = s20.b(bbVar, i2);
        if (bArrB.length != i2) {
            s7.a();
            return null;
        }
        int[] iArr = new int[i];
        int i3 = 0;
        int iMax = 0;
        for (byte b : bArrB) {
            int i4 = ((b & 240) >> 4) + 1;
            if (i3 + i4 > i) {
                s7.x("Number of values exceeds given total number of values");
                return null;
            }
            int i5 = (b & 15) + 1;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i3] = i5;
                i6++;
                i3++;
            }
            iMax = Math.max(iMax, i5);
        }
        int[] iArr2 = new int[i];
        for (int i7 = 0; i7 < i; i7++) {
            iArr2[i7] = i7;
        }
        int[] iArr3 = new int[i];
        int i8 = 0;
        for (int i9 = 0; i9 < i; i9++) {
            for (int i10 = 0; i10 < i; i10++) {
                if (iArr[i10] == i9) {
                    iArr3[i8] = i9;
                    iArr2[i8] = i10;
                    i8++;
                }
            }
        }
        int[] iArr4 = new int[i];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i - 1; i14 >= 0; i14--) {
            i11 += i12;
            int i15 = iArr3[i14];
            if (i15 != i13) {
                i12 = 1 << (16 - i15);
                i13 = i15;
            }
            iArr4[iArr2[i14]] = i11;
        }
        g81 g81Var = new g81(iMax);
        for (int i16 = 0; i16 < i; i16++) {
            int i17 = iArr[i16];
            if (i17 > 0) {
                g81Var.r(0, Integer.reverse(iArr4[i16] << 16), i17, i16);
            }
        }
        return g81Var;
    }

    public static JSONArray u(ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a81 a81Var = (a81) obj;
            jSONArray.put(new JSONObject().put("host", a81Var.a).put("port", a81Var.b).put("rtt_ms", a81Var.c).put("jc", a81Var.d).put("jmin", a81Var.e).put("jmax", a81Var.f).put("created_at", a81Var.g).put("failures", a81Var.h));
        }
        return jSONArray;
    }

    public static w60 z(JSONArray jSONArray) {
        w60 w60VarG = sn0.g();
        int length = jSONArray != null ? jSONArray.length() : 0;
        for (int i = 0; i < length; i++) {
            jSONArray.getClass();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("host");
                int iOptInt = jSONObjectOptJSONObject.optInt("port", -1);
                strOptString.getClass();
                if (!pw0.s0(strOptString) && 1 <= iOptInt && iOptInt < 65536) {
                    w60VarG.add(new a81(strOptString, iOptInt, jSONObjectOptJSONObject.optInt("rtt_ms", 0), jSONObjectOptJSONObject.optInt("jc", 4), jSONObjectOptJSONObject.optInt("jmin", 40), jSONObjectOptJSONObject.optInt("jmax", 70), jSONObjectOptJSONObject.optLong("created_at", 0L), jSONObjectOptJSONObject.optInt("failures", 0)));
                }
            }
        }
        return sn0.d(w60VarG);
    }

    public boolean A(int i, int i2, Bundle bundle) {
        return false;
    }

    public int B(ma maVar) throws IOException {
        int i = 0;
        while (true) {
            int iE = (int) maVar.e(1);
            if (iE == -1) {
                return -1;
            }
            int i2 = (i * 2) + 1 + iE;
            int i3 = ((int[]) this.e)[i2];
            if (i3 != -2) {
                if (i3 != -1) {
                    return i3;
                }
                throw new IOException("The child " + iE + " of node at index " + i + " is not defined");
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.f81 C() {
        /*
            r14 = this;
            java.lang.String r14 = r14.D()
            if (r14 != 0) goto Lc
            f81 r14 = new f81
            r14.<init>()
            return r14
        Lc:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L12
            r0.<init>(r14)     // Catch: java.lang.Throwable -> L12
            goto L19
        L12:
            r0 = move-exception
            r14 = r0
            rq0 r0 = new rq0
            r0.<init>(r14)
        L19:
            boolean r14 = r0 instanceof defpackage.rq0
            r1 = 0
            if (r14 == 0) goto L1f
            r0 = r1
        L1f:
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            if (r0 != 0) goto L29
            f81 r14 = new f81
            r14.<init>()
            return r14
        L29:
            java.lang.String r14 = "identity"
            org.json.JSONObject r14 = r0.optJSONObject(r14)
            r2 = 0
            if (r14 == 0) goto L82
            java.lang.String r4 = "private_key"
            java.lang.String r6 = r14.optString(r4)
            java.lang.String r4 = "peer_public_key"
            java.lang.String r10 = r14.optString(r4)
            r6.getClass()
            boolean r4 = defpackage.pw0.s0(r6)
            if (r4 != 0) goto L82
            r10.getClass()
            boolean r4 = defpackage.pw0.s0(r10)
            if (r4 == 0) goto L52
            goto L82
        L52:
            d81 r5 = new d81
            java.lang.String r4 = "public_key"
            java.lang.String r7 = r14.optString(r4)
            r7.getClass()
            java.lang.String r4 = "ipv4"
            java.lang.String r8 = r14.optString(r4)
            r8.getClass()
            java.lang.String r4 = "ipv6"
            java.lang.String r9 = r14.optString(r4)
            r9.getClass()
            java.lang.String r4 = "reserved"
            java.lang.String r11 = r14.optString(r4)
            r11.getClass()
            java.lang.String r4 = "created_at"
            long r12 = r14.optLong(r4, r2)
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            goto L83
        L82:
            r5 = r1
        L83:
            java.lang.String r14 = "profiles"
            org.json.JSONArray r14 = r0.optJSONArray(r14)
            w60 r14 = z(r14)
            java.lang.String r4 = "exit"
            org.json.JSONObject r4 = r0.optJSONObject(r4)
            if (r4 == 0) goto Lb2
            c81 r1 = new c81
            java.lang.String r6 = "country"
            java.lang.String r6 = r4.optString(r6)
            r6.getClass()
            java.lang.String r7 = "colo"
            java.lang.String r7 = r4.optString(r7)
            r7.getClass()
            java.lang.String r8 = "checked_at"
            long r2 = r4.optLong(r8, r2)
            r1.<init>(r6, r7, r2)
        Lb2:
            java.lang.String r2 = "options"
            org.json.JSONObject r0 = r0.optJSONObject(r2)
            e81 r2 = new e81
            r3 = 0
            if (r0 == 0) goto Lc4
            java.lang.String r4 = "use_generated"
            boolean r4 = r0.optBoolean(r4, r3)
            goto Lc5
        Lc4:
            r4 = r3
        Lc5:
            if (r0 == 0) goto Lcd
            java.lang.String r6 = "avoid_colo"
            boolean r3 = r0.optBoolean(r6, r3)
        Lcd:
            r2.<init>(r4, r3)
            f81 r0 = new f81
            r0.<init>(r5, r14, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g81.C():f81");
    }

    public String D() {
        Object rq0Var;
        Object rq0Var2;
        Object rq0Var3;
        Object rq0Var4;
        AtomicFile atomicFile = (AtomicFile) this.e;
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
        if (str != null && !pw0.s0(str)) {
            try {
                rq0Var4 = new JSONObject(str);
            } catch (Throwable th2) {
                rq0Var4 = new rq0(th2);
            }
            if (!(rq0Var4 instanceof rq0)) {
                return str;
            }
        }
        File file = new File(atomicFile.getBaseFile().getPath() + ".bak");
        try {
            if (!file.exists()) {
                file = null;
            }
            rq0Var2 = file != null ? rv.i0(file, rd.a) : null;
        } catch (Throwable th3) {
            rq0Var2 = new rq0(th3);
        }
        if (rq0Var2 instanceof rq0) {
            rq0Var2 = null;
        }
        String str2 = (String) rq0Var2;
        if (str2 == null) {
            return null;
        }
        try {
            rq0Var3 = new JSONObject(str2);
        } catch (Throwable th4) {
            rq0Var3 = new rq0(th4);
        }
        if (rq0Var3 instanceof rq0) {
            return null;
        }
        return str2;
    }

    @Override // defpackage.jc0
    public void a(tb0 tb0Var, boolean z) {
        if (tb0Var instanceof yw0) {
            ((yw0) tb0Var).z.k().c(false);
        }
        jc0 jc0Var = ((y1) this.e).h;
        if (jc0Var != null) {
            jc0Var.a(tb0Var, z);
        }
    }

    @Override // defpackage.gk
    public ClipData b() {
        return ((ContentInfo) this.e).getClip();
    }

    @Override // defpackage.ek
    public hk build() {
        return new hk(new g81(((ContentInfo.Builder) this.e).build()));
    }

    @Override // defpackage.dt
    public void c(a40 a40Var) {
        qh qhVar = new qh("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), qhVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ic(this, a40Var, threadPoolExecutor, 3));
    }

    @Override // defpackage.rb0
    public boolean e(tb0 tb0Var, MenuItem menuItem) {
        b2 b2Var = ((ActionMenuView) this.e).C;
        if (b2Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((a01) b2Var).d.J.b).iterator();
        while (it.hasNext()) {
            if (((qx) it.next()).a.o()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wb0
    public void f(tb0 tb0Var, MenuItem menuItem) {
        ((xc) this.e).i.removeCallbacksAndMessages(tb0Var);
    }

    @Override // defpackage.ve0
    public q91 g(View view, q91 q91Var) {
        n91 n91Var = q91Var.a;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.e;
        if (!Objects.equals(coordinatorLayout.q, q91Var)) {
            coordinatorLayout.q = q91Var;
            boolean z = q91Var.d() > 0;
            coordinatorLayout.r = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!n91Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = w41.a;
                    if (childAt.getFitsSystemWindows() && ((uk) childAt.getLayoutParams()).a != null && n91Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return q91Var;
    }

    @Override // defpackage.gk
    public int h() {
        return ((ContentInfo) this.e).getFlags();
    }

    @Override // defpackage.gk
    public ContentInfo i() {
        return (ContentInfo) this.e;
    }

    @Override // defpackage.wb0
    public void j(tb0 tb0Var, xb0 xb0Var) {
        xc xcVar = (xc) this.e;
        Handler handler = xcVar.i;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = xcVar.k;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (tb0Var == ((wc) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new vc(this, i2 < arrayList.size() ? (wc) arrayList.get(i2) : null, xb0Var, tb0Var), tb0Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.rb0
    public void k(tb0 tb0Var) {
        a01 a01Var = ((ActionMenuView) this.e).x;
        if (a01Var != null) {
            a01Var.k(tb0Var);
        }
    }

    @Override // defpackage.ek
    public void m(Uri uri) {
        ((ContentInfo.Builder) this.e).setLinkUri(uri);
    }

    @Override // defpackage.gk
    public int n() {
        return ((ContentInfo) this.e).getSource();
    }

    @Override // defpackage.jc0
    public boolean p(tb0 tb0Var) {
        y1 y1Var = (y1) this.e;
        if (tb0Var == y1Var.f) {
            return false;
        }
        ((yw0) tb0Var).A.getClass();
        jc0 jc0Var = y1Var.h;
        if (jc0Var != null) {
            return jc0Var.p(tb0Var);
        }
        return false;
    }

    @Override // defpackage.ek
    public void q(int i) {
        ((ContentInfo.Builder) this.e).setFlags(i);
    }

    public void r(int i, int i2, int i3, int i4) {
        int[] iArr = (int[]) this.e;
        if (i3 != 0) {
            iArr[i] = -2;
            r((i * 2) + 1 + (i2 & 1), i2 >>> 1, i3 - 1, i4);
        } else {
            if (iArr[i] == -1) {
                iArr[i] = i4;
                return;
            }
            StringBuilder sb = new StringBuilder("Tree value at index ");
            sb.append(i);
            sb.append(" has already been assigned (");
            s7.h(gg0.g(sb, iArr[i], ")"));
        }
    }

    public z0 s(int i) {
        return null;
    }

    @Override // defpackage.ek
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.e).setExtras(bundle);
    }

    public String toString() {
        switch (this.d) {
            case 12:
                return "ContentInfoCompat{" + ((ContentInfo) this.e) + "}";
            default:
                return super.toString();
        }
    }

    public z0 v(int i) {
        return null;
    }

    public void w(cz czVar) {
        Object rq0Var;
        JSONObject jSONObject;
        synchronized (f) {
            try {
                String strD = D();
                FileOutputStream fileOutputStreamStartWrite = null;
                if (strD != null) {
                    try {
                        rq0Var = new JSONObject(strD);
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    if (rq0Var instanceof rq0) {
                        rq0Var = null;
                    }
                    jSONObject = (JSONObject) rq0Var;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("version", 1);
                czVar.h(jSONObject);
                try {
                    fileOutputStreamStartWrite = ((AtomicFile) this.e).startWrite();
                    String string = jSONObject.toString();
                    string.getClass();
                    byte[] bytes = string.getBytes(rd.a);
                    bytes.getClass();
                    fileOutputStreamStartWrite.write(bytes);
                    ((AtomicFile) this.e).finishWrite(fileOutputStreamStartWrite);
                } catch (Exception e) {
                    if (fileOutputStreamStartWrite != null) {
                        try {
                            ((AtomicFile) this.e).failWrite(fileOutputStreamStartWrite);
                        } catch (Throwable unused) {
                        }
                    }
                    z80 z80Var = z80.a;
                    z80.c("WARP-генератор: состояние не записалось — " + e.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void x(final int i, String str, final boolean z) {
        final String strE = gg0.e(str, "[", "]");
        if (pw0.s0(strE) || 1 > i || i >= 65536) {
            return;
        }
        w(new cz(this) { // from class: b81
            @Override // defpackage.cz
            public final Object h(Object obj) throws JSONException {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                w60 w60VarZ = g81.z(jSONObject.optJSONArray("profiles"));
                ArrayList arrayList = new ArrayList(kg.h0(w60VarZ, 10));
                ListIterator listIterator = w60VarZ.listIterator(0);
                boolean z2 = false;
                while (true) {
                    u60 u60Var = (u60) listIterator;
                    if (!u60Var.hasNext()) {
                        break;
                    }
                    a81 a81Var = (a81) u60Var.next();
                    int i2 = a81Var.b;
                    String str2 = a81Var.a;
                    if (i2 == i && pw0.y0(pw0.x0(pw0.L0(str2).toString(), "["), "]").equalsIgnoreCase(strE)) {
                        z2 = true;
                        a81Var = new a81(str2, a81Var.b, a81Var.c, a81Var.d, a81Var.e, a81Var.f, a81Var.g, z ? 0 : a81Var.h + 1);
                    }
                    arrayList.add(a81Var);
                }
                if (z2) {
                    jSONObject.put("profiles", g81.u(arrayList));
                }
                return r21.a;
            }
        });
    }

    public void y() {
        ((jx) this.e).x.L();
    }

    @Override // defpackage.s6
    public void d(int i) {
    }

    @Override // defpackage.s6
    public void l(int i) {
    }

    @Override // defpackage.s6
    public void o(int i, float f2) {
    }

    public g81(int i, byte[] bArr) {
        this.d = 23;
        byte[] bArr2 = new byte[i];
        this.e = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    public g81(Context context, int i) {
        this.d = i;
        switch (i) {
            case 16:
                this.e = context.getApplicationContext();
                break;
            default:
                context.getClass();
                this.e = new AtomicFile(new File(context.getApplicationContext().getFilesDir(), "warp_generated.json"));
                break;
        }
    }

    public g81(Context context, l40 l40Var) {
        this.d = 21;
        this.e = new GestureDetector(context, l40Var, null);
    }

    public g81(TextView textView) {
        this.d = 18;
        this.e = new st(textView);
    }

    public g81(EditText editText) {
        this.d = 17;
        this.e = new fa1(editText, 4);
    }

    public /* synthetic */ g81(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    public g81(int i) {
        this.d = 7;
        if (i >= 0 && i <= 30) {
            int[] iArr = new int[(int) ((1 << (i + 1)) - 1)];
            Arrays.fill(iArr, -1);
            this.e = iArr;
            return;
        }
        s7.h(c40.k("depth must be bigger than 0 and not bigger than 30 but is ", i));
        throw null;
    }

    public g81(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.d = 22;
        if (Build.VERSION.SDK_INT >= 25) {
            this.e = new o30(uri, clipDescription, uri2);
        } else {
            this.e = new pa1(uri, clipDescription, uri2, 4);
        }
    }

    public g81(ContentInfo contentInfo) {
        this.d = 12;
        contentInfo.getClass();
        this.e = qa.o(contentInfo);
    }

    public g81(ClipData clipData, int i) {
        this.d = 11;
        this.e = qa.e(clipData, i);
    }
}
