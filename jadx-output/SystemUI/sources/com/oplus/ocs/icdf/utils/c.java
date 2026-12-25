package com.oplus.ocs.icdf.utils;

import android.content.Context;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class c {
    private static c c;
    private Object a;
    private volatile int b = 0;

    private c(Context context) {
        this.a = null;
        com.oplus.ocs.icdf.utils.logging.a.a("ICDF.WifiManager", "init WifiManager");
        try {
            this.a = Class.forName("android.net.wifi.OplusWifiManager").getConstructor(Context.class).newInstance(context);
        } catch (Exception e) {
            com.oplus.ocs.icdf.utils.logging.a.b("ICDF.WifiManager", e.toString());
        }
    }

    private synchronized void b(boolean z) {
        Log.println(3, "ICDF.WifiManager", "setP2pPowerSaveInner " + z);
        Object obj = this.a;
        try {
            obj.getClass().getMethod("setP2pPowerSave", Boolean.TYPE).invoke(obj, Boolean.valueOf(z));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void a(boolean z) {
        if (this.a == null) {
            Log.println(3, "ICDF.WifiManager", "OplusWifiManager is null ");
            return;
        }
        Log.println(3, "ICDF.WifiManager", "setP2pPowerSave " + z + ", P2pRefCount = " + this.b);
        int i = this.b;
        if (z) {
            this.b = i - 1;
            if (this.b == 0) {
                b(true);
            }
        } else {
            if (i == 0) {
                b(false);
            }
            this.b++;
        }
    }

    public static synchronized c a(Context context) {
        try {
            if (c == null) {
                c = new c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }
}
