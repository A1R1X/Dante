package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class s7 {
    public static /* synthetic */ void A(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void B(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void a() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void b(long j, String str) throws IOException {
        throw new IOException(str + j);
    }

    public static /* synthetic */ void c(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void d(Object obj, Object obj2) {
        throw new ax0("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void e(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void i(String str, int i) {
        throw new IllegalArgumentException((str + i + '.').toString());
    }

    public static /* synthetic */ void j(String str, int i, Object obj, int i2) {
        throw new IllegalArgumentException((str + i + obj + i2).toString());
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, long j) throws IOException {
        throw new IOException(str + obj + obj2 + j);
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void m() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void n(long j, String str) {
        throw new IllegalArgumentException((str + j).toString());
    }

    public static /* synthetic */ void o(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalArgumentException((str + obj + '\"').toString());
    }

    public static /* synthetic */ void q(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void r(String str, int i) throws IOException {
        throw new IOException(str + i);
    }

    public static /* synthetic */ void s() {
        throw new eh();
    }

    public static /* synthetic */ void t(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void u(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void v(String str, int i) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void w(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void x(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void y(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void z(String str) {
        throw new RuntimeException(str);
    }
}
