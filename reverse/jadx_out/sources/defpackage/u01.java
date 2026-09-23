package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class u01 {
    public static final LinkedHashMap a;
    public static volatile Set b;
    public static volatile long c;

    static {
        ug0[] ug0VarArr = {new ug0(t01.MEDIA, jg.c0("youtube", "ytmusic", "googlevideo", "ytimg", "twitch", "ttvnw")), new ug0(t01.BROWSER, jg.c0("chrome", "firefox", "opera", "browser", "edge", "vivaldi", "brave", "duckduckgo", "samsung.internet")), new ug0(t01.MAPS, jg.c0("2gis", "maps", "yandexmaps", "navigator", "waze")), new ug0(t01.SHOPPING, jg.c0("ozon", "wildberries", "avito", "market", "megamarket", "aliexpress"))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(na0.U(4));
        na0.V(linkedHashMap, ug0VarArr);
        a = linkedHashMap;
        b = du.d;
    }
}
