package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c31 implements Serializable {
    public static final c31 f = new c31("encryption", 0, (byte) 0);
    public static final c31 g = new c31("compression method", 0, (byte) 0);
    public static final c31 h = new c31("data descriptor", 0, (byte) 0);
    public static final c31 i = new c31("splitting", 0, (byte) 0);
    public static final c31 j = new c31("unknown compressed size", 0, (byte) 0);
    public final /* synthetic */ int d;
    public Object e;

    public c31(String str, int i2, byte b) {
        this.d = i2;
        switch (i2) {
            case 2:
                Pattern patternCompile = Pattern.compile(str);
                patternCompile.getClass();
                this.e = patternCompile;
                break;
            default:
                this.e = str;
                break;
        }
    }

    public boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return ((Pattern) this.e).matcher(charSequence).matches();
    }

    public String b(String str, cz czVar) {
        str.getClass();
        Matcher matcher = ((Pattern) this.e).matcher(str);
        matcher.getClass();
        int i2 = 0;
        ra0 ra0VarA = z30.a(matcher, 0, str);
        if (ra0VarA == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            Matcher matcher2 = ra0VarA.a;
            sb.append((CharSequence) str, i2, ym.P(matcher2.start(), matcher2.end()).d);
            sb.append((CharSequence) czVar.h(ra0VarA));
            i2 = ym.P(matcher2.start(), matcher2.end()).e + 1;
            ra0VarA = ra0VarA.b();
            if (i2 >= length) {
                break;
            }
        } while (ra0VarA != null);
        if (i2 < length) {
            sb.append((CharSequence) str, i2, length);
        }
        return sb.toString();
    }

    public String c(String str, String str2) {
        str.getClass();
        String strReplaceAll = ((Pattern) this.e).matcher(str).replaceAll(str2);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return (String) this.e;
            case 1:
                return String.valueOf(this.e);
            default:
                String string = ((Pattern) this.e).toString();
                string.getClass();
                return string;
        }
    }

    public c31() {
        this.d = 1;
    }

    public /* synthetic */ c31(boolean z) {
        this.d = 1;
    }

    public c31(String str, int i2) {
        this.d = 2;
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.e = patternCompile;
    }
}
