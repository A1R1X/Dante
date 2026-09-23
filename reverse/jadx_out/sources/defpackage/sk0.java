package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sk0 implements Comparator {
    public final /* synthetic */ of a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ PortalVpnService c;
    public final /* synthetic */ tf d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ LinkedHashMap g;

    public sk0(of ofVar, Set set, PortalVpnService portalVpnService, tf tfVar, String str, String str2, LinkedHashMap linkedHashMap) {
        this.a = ofVar;
        this.b = set;
        this.c = portalVpnService;
        this.d = tfVar;
        this.e = str;
        this.f = str2;
        this.g = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.a.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        Set set = this.b;
        PortalVpnService portalVpnService = this.c;
        tf tfVar = this.d;
        String str = this.e;
        String str2 = this.f;
        LinkedHashMap linkedHashMap = this.g;
        return z11.h(Double.valueOf(PortalVpnService.s1(set, portalVpnService, tfVar, str, str2, linkedHashMap, (qj0) obj2)), Double.valueOf(PortalVpnService.s1(set, portalVpnService, tfVar, str, str2, linkedHashMap, (qj0) obj)));
    }
}
