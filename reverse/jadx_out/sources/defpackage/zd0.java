package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zd0 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public int h;
    public g81 j;
    public String k;
    public Bundle l;
    public RemoteViews m;
    public RemoteViews n;
    public final String o;
    public final boolean p;
    public final Notification q;
    public boolean r;
    public final ArrayList s;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final boolean i = true;

    public zd0(Context context, String str) {
        Notification notification = new Notification();
        this.q = notification;
        this.a = context;
        this.o = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.h = 0;
        this.s = new ArrayList();
        this.p = true;
    }

    public static CharSequence b(String str) {
        return str.length() > 5120 ? str.subSequence(0, 5120) : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Notification a() {
        String str;
        boolean z;
        Notification notificationBuild;
        Bundle bundle;
        ArrayList arrayList;
        new ArrayList();
        Bundle bundle2 = new Bundle();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        String str2 = this.o;
        Notification.Builder builderA = i >= 26 ? fe0.a(context, str2) : new Notification.Builder(context);
        Notification notification = this.q;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        de0.b(builderA, null);
        builderA.setSubText(null).setUsesChronometer(false).setPriority(this.h);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            yd0 yd0Var = (yd0) obj;
            IconCompat iconCompat = yd0Var.a;
            IconCompat iconCompat2 = yd0Var.a;
            Notification.Action.Builder builderA2 = de0.a(iconCompat2 != null ? t20.c(iconCompat2, null) : null, null, null);
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("android.support.allowGeneratedReplies", false);
            ee0.a(builderA2, false);
            bundle3.putInt("android.support.action.semanticAction", 0);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                ge0.b(builderA2, 0);
            }
            if (i3 >= 29) {
                he0.c(builderA2, false);
            }
            if (i3 >= 31) {
                ie0.a(builderA2, false);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", false);
            be0.b(builderA2, bundle3);
            be0.a(builderA, be0.d(builderA2));
        }
        Bundle bundle4 = this.l;
        if (bundle4 != null) {
            bundle2.putAll(bundle4);
        }
        builderA.setShowWhen(this.i);
        be0.i(builderA, false);
        be0.g(builderA, null);
        be0.j(builderA, null);
        be0.h(builderA, false);
        ce0.b(builderA, this.k);
        ce0.c(builderA, 0);
        ce0.f(builderA, 0);
        ce0.d(builderA, null);
        ce0.e(builderA, notification.sound, notification.audioAttributes);
        int i4 = Build.VERSION.SDK_INT;
        ArrayList arrayList3 = this.s;
        ArrayList arrayList4 = this.c;
        if (i4 < 28) {
            if (arrayList4 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList4.size());
                Iterator it = arrayList4.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    s7.m();
                    return null;
                }
            }
            if (arrayList != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList;
                } else {
                    n8 n8Var = new n8(arrayList3.size() + arrayList.size());
                    n8Var.addAll(arrayList);
                    n8Var.addAll(arrayList3);
                    arrayList3 = new ArrayList(n8Var);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList3.get(i5);
                i5++;
                ce0.a(builderA, (String) obj2);
            }
        }
        ArrayList arrayList5 = this.d;
        if (arrayList5.size() > 0) {
            if (this.l == null) {
                this.l = new Bundle();
            }
            Bundle bundle5 = this.l.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList5.size()) {
                String string = Integer.toString(i6);
                yd0 yd0Var2 = (yd0) arrayList5.get(i6);
                Bundle bundle8 = new Bundle();
                String str3 = str2;
                IconCompat iconCompat3 = yd0Var2.a;
                IconCompat iconCompat4 = yd0Var2.a;
                bundle8.putInt("icon", iconCompat4 != null ? iconCompat4.c() : 0);
                bundle8.putCharSequence("title", null);
                bundle8.putParcelable("actionIntent", null);
                Bundle bundle9 = new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", false);
                bundle8.putBundle("extras", bundle9);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", false);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i6++;
                str2 = str3;
            }
            str = str2;
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.l == null) {
                this.l = new Bundle();
            }
            this.l.putBundle("android.car.EXTENSIONS", bundle5);
            bundle2.putBundle("android.car.EXTENSIONS", bundle6);
        } else {
            str = str2;
        }
        builderA.setExtras(this.l);
        ee0.e(builderA, null);
        RemoteViews remoteViews = this.m;
        if (remoteViews != null) {
            ee0.c(builderA, remoteViews);
        }
        RemoteViews remoteViews2 = this.n;
        if (remoteViews2 != null) {
            ee0.b(builderA, remoteViews2);
        }
        int i7 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i7 >= 26) {
            fe0.b(builderA, 0);
            fe0.e(builderA, null);
            fe0.f(builderA, null);
            fe0.g(builderA, 0L);
            fe0.d(builderA, 0);
            if (!TextUtils.isEmpty(str)) {
                builderA.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i7 >= 28) {
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                s7.m();
                return null;
            }
        }
        if (i7 >= 29) {
            he0.a(builderA, this.p);
            he0.b(builderA, null);
        }
        if (this.r) {
            builderA.setVibrate(null);
            builderA.setSound(null);
            int i8 = notification.defaults & (-4);
            notification.defaults = i8;
            builderA.setDefaults(i8);
            if (i7 >= 26) {
                if (TextUtils.isEmpty(null)) {
                    be0.g(builderA, "silent");
                }
                fe0.d(builderA, 1);
                z = 1;
            } else {
                z2 = true;
                z = z2;
            }
        } else {
            z = z2;
        }
        g81 g81Var = this.j;
        if (g81Var != null) {
            builderA.setStyle(ae0.a());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            notificationBuild = builderA.build();
        } else {
            Notification notificationBuild2 = builderA.build();
            if (z != 0) {
                if (be0.f(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && z == 2) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
                if (be0.f(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && z == 1) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
            }
            notificationBuild = notificationBuild2;
        }
        RemoteViews remoteViews3 = this.m;
        if (remoteViews3 != null) {
            notificationBuild.contentView = remoteViews3;
        }
        if (g81Var != null) {
            this.j.getClass();
        }
        if (g81Var != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle");
        }
        return notificationBuild;
    }

    public final void c(int i, boolean z) {
        Notification notification = this.q;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void d(g81 g81Var) {
        if (this.j != g81Var) {
            this.j = g81Var;
            if (((zd0) g81Var.e) != this) {
                g81Var.e = this;
                d(g81Var);
            }
        }
    }
}
