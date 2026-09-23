package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public enum t01 {
    MEDIA(jg.c0("www.youtube.com", "i.ytimg.com", "www.googlevideo.com", "static.twitchcdn.net", "www.twitch.tv"), 5),
    BROWSER(jg.c0("www.google.com", "www.cloudflare.com", "github.com", "www.microsoft.com", "www.wikipedia.org"), 4),
    MAPS(jg.c0("m.2gis.ru", "yandex.ru", "maps.googleapis.com", "api-maps.yandex.ru"), 3),
    SHOPPING(jg.c0("www.ozon.ru", "bank.wildberries.ru", "www.avito.ru", "market.yandex.ru"), 2),
    DEFAULT(jg.c0("www.google.com", "www.cloudflare.com", "www.microsoft.com", "www.yandex.ru"), 1);

    public final List d;
    public final int e;

    t01(List list, int i) {
        this.d = list;
        this.e = i;
    }
}
