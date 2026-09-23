package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ra0 {
    public final Matcher a;
    public final CharSequence b;
    public qa0 c;

    public ra0(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
    }

    public final List a() {
        if (this.c == null) {
            this.c = new qa0(this);
        }
        qa0 qa0Var = this.c;
        qa0Var.getClass();
        return qa0Var;
    }

    public final ra0 b() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return z30.a(matcher2, iEnd, charSequence);
    }
}
