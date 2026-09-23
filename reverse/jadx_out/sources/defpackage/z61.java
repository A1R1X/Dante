package defpackage;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class z61 implements hq {
    public static final List d = jg.c0("8.8.8.8", "8.8.4.4", "1.1.1.1", "1.0.0.1");
    public static final List e = jg.c0(InetAddress.getByName("104.16.24.84"), InetAddress.getByName("104.16.192.82"));

    public static List a(int i, String str, byte[] bArr) throws UnknownHostException {
        int iE = 12;
        if (i >= 12) {
            int iB = b(4, bArr);
            int iB2 = b(6, bArr);
            int i2 = 0;
            for (int i3 = 0; i3 < iB; i3++) {
                iE = e(bArr, iE, i) + 4;
                if (iE <= i) {
                }
            }
            ArrayList arrayList = new ArrayList();
            while (i2 < iB2) {
                int iE2 = e(bArr, iE, i);
                int i4 = iE2 + 10;
                if (i4 > i) {
                    break;
                }
                int iB3 = b(iE2, bArr);
                int iB4 = b(iE2 + 2, bArr);
                int iB5 = b(iE2 + 8, bArr);
                int i5 = i4 + iB5;
                if (i5 > i) {
                    break;
                }
                if (iB3 == 1 && iB4 == 1 && iB5 == 4) {
                    InetAddress byAddress = InetAddress.getByAddress(str, o8.P(bArr, i4, i5));
                    byAddress.getClass();
                    arrayList.add(byAddress);
                }
                i2++;
                iE = i5;
            }
            return arrayList;
        }
        return au.d;
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    public static List d(String str) throws IOException {
        List listA;
        String strN0 = pw0.N0(gg0.d(str, str), '.');
        if (xw0.c0(strN0, "cloudflareclient.com", true)) {
            Iterator it = d.iterator();
            do {
                boolean zHasNext = it.hasNext();
                listA = au.d;
                if (!zHasNext) {
                    break;
                }
                String str2 = (String) it.next();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int iNextInt = ThreadLocalRandom.current().nextInt(0, 65536);
                byteArrayOutputStream.write((iNextInt >> 8) & 255);
                byteArrayOutputStream.write(iNextInt & 255);
                byteArrayOutputStream.write(1);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(1);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                List listB0 = pw0.B0(strN0, new char[]{'.'}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB0) {
                    if (!pw0.s0((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    byte[] bytes = ((String) obj2).getBytes(rd.b);
                    bytes.getClass();
                    byteArrayOutputStream.write(bytes.length);
                    byteArrayOutputStream.write(bytes);
                }
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(1);
                byteArrayOutputStream.write(0);
                byteArrayOutputStream.write(1);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                DatagramSocket datagramSocket = new DatagramSocket();
                datagramSocket.setSoTimeout(2500);
                try {
                    datagramSocket.send(new DatagramPacket(byteArray, byteArray.length, new InetSocketAddress(str2, 53)));
                    byte[] bArr = new byte[1500];
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 1500);
                    datagramSocket.receive(datagramPacket);
                    listA = a(datagramPacket.getLength(), strN0, bArr);
                } catch (Exception unused) {
                } catch (Throwable th) {
                    datagramSocket.close();
                    throw th;
                }
                datagramSocket.close();
            } while (listA.isEmpty());
            if (!listA.isEmpty()) {
                StringBuilder sbK = gg0.k("Resolved ", strN0, " via bootstrap DNS: ");
                sbK.append(ig.x0(listA, null, new gj0(26), 31));
                Log.i("WarpBootstrapDns", sbK.toString());
                return listA;
            }
            if (strN0.equalsIgnoreCase("api.cloudflareclient.com")) {
                Log.w("WarpBootstrapDns", "Bootstrap DNS failed for " + strN0 + ", using hardcoded IPs");
                z80 z80Var = z80.a;
                z80.d(uo.g, "WarpBootstrapDns", gg0.s("Bootstrap DNS failed for ", strN0, ", using hardcoded IPs"));
                return e;
            }
        }
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return o8.a0(allByName);
        } catch (NullPointerException e2) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e2);
            throw unknownHostException;
        }
    }

    public static int e(byte[] bArr, int i, int i2) {
        while (i < i2) {
            int i3 = bArr[i];
            int i4 = i3 & 255;
            if (i4 == 0) {
                return i + 1;
            }
            if ((i3 & 192) == 192) {
                return i + 2;
            }
            i += i4 + 1;
        }
        return i2;
    }
}
