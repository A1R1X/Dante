package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class j80 {
    public static final List a = jg.c0("youtube", "twitch");
    public static final List b = jg.c0("youtube.com", "youtu.be", "youtubei.googleapis.com", "googlevideo.com", "ytimg.com", "ggpht.com", "twitch.tv", "ttvnw.net", "jtvnw.net", "twitchcdn.net", "ext-twitch.tv");

    public static boolean a(String str) {
        List list;
        String lowerCase = gg0.d(str, str).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!pw0.s0(lowerCase) && ((list = a) == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (pw0.l0(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
