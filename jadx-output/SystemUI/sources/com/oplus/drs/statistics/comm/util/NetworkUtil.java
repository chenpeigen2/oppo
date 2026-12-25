package com.oplus.drs.statistics.comm.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class NetworkUtil {
    public static NetworkInfo netWorkInfo;

    public static String getNetworkType(Context context) {
        if (netWorkInfo == null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    netWorkInfo = connectivityManager.getActiveNetworkInfo();
                }
            } catch (Exception unused) {
            }
        }
        NetworkInfo networkInfo = netWorkInfo;
        if (networkInfo == null) {
            return "UNKNOWN";
        }
        if (!networkInfo.isAvailable() && !networkInfo.isConnected()) {
            return "UNKNOWN";
        }
        int type = networkInfo.getType();
        int subtype = type == 1 ? -101 : type == 0 ? networkInfo.getSubtype() : 0;
        if (subtype == -101) {
            return "WIFI";
        }
        if (subtype == 20) {
            return "5G";
        }
        switch (subtype) {
        }
        return "UNKNOWN";
    }
}
