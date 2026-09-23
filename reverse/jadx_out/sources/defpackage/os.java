package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class os {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public os(int i) {
        this.a = 1;
        if (i <= 0) {
            s7.h("maxSize <= 0");
            throw null;
        }
        this.c = i;
        this.f = new LinkedHashMap(0, 0.75f, true);
    }

    public Object a(Object obj) {
        synchronized (this) {
            try {
                Object obj2 = ((LinkedHashMap) this.f).get(obj);
                if (obj2 != null) {
                    this.d++;
                    return obj2;
                }
                this.e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.b     // Catch: java.lang.Throwable -> L18
            int r0 = r0 + 1
            r2.b = r0     // Catch: java.lang.Throwable -> L18
            java.lang.Object r0 = r2.f     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L18
            java.lang.Object r3 = r0.put(r3, r4)     // Catch: java.lang.Throwable -> L18
            if (r3 == 0) goto L1b
            int r4 = r2.b     // Catch: java.lang.Throwable -> L18
            int r4 = r4 + (-1)
            r2.b = r4     // Catch: java.lang.Throwable -> L18
            goto L1b
        L18:
            r3 = move-exception
            goto L8e
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            int r4 = r2.c
        L1e:
            monitor-enter(r2)
            int r0 = r2.b     // Catch: java.lang.Throwable -> L32
            if (r0 < 0) goto L6d
            java.lang.Object r0 = r2.f     // Catch: java.lang.Throwable -> L32
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L32
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L34
            int r0 = r2.b     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L6d
            goto L34
        L32:
            r3 = move-exception
            goto L8c
        L34:
            int r0 = r2.b     // Catch: java.lang.Throwable -> L32
            if (r0 <= r4) goto L6b
            java.lang.Object r0 = r2.f     // Catch: java.lang.Throwable -> L32
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L32
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L43
            goto L6b
        L43:
            java.lang.Object r0 = r2.f     // Catch: java.lang.Throwable -> L32
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L32
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L32
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L32
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L32
            r0.getValue()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = r2.f     // Catch: java.lang.Throwable -> L32
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L32
            r0.remove(r1)     // Catch: java.lang.Throwable -> L32
            int r0 = r2.b     // Catch: java.lang.Throwable -> L32
            int r0 = r0 + (-1)
            r2.b = r0     // Catch: java.lang.Throwable -> L32
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L32
            goto L1e
        L6b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L32
            return r3
        L6d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r4.<init>()     // Catch: java.lang.Throwable -> L32
            java.lang.Class r0 = r2.getClass()     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L32
            r4.append(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = ".sizeOf() is reporting inconsistent results!"
            r4.append(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L32
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L32
            throw r3     // Catch: java.lang.Throwable -> L32
        L8c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L32
            throw r3
        L8e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os.b(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public synchronized String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (this) {
                    try {
                        int i = this.d;
                        int i2 = this.e;
                        int i3 = i + i2;
                        int i4 = i3 != 0 ? (i * 100) / i3 : 0;
                        Locale locale = Locale.US;
                        str = "LruCache[maxSize=" + this.c + ",hits=" + i + ",misses=" + i2 + ",hitRate=" + i4 + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public os() {
        this.a = 0;
        this.f = new byte[512];
    }
}
