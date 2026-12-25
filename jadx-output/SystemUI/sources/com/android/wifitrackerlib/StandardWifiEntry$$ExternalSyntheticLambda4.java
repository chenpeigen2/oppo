package com.android.wifitrackerlib;

import android.net.wifi.MloLink;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.util.Log;
import androidx.core.os.BuildCompat;
import java.util.StringJoiner;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StandardWifiEntry$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ StandardWifiEntry f$0;
    public /* synthetic */ StringBuilder f$1;
    public /* synthetic */ long f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String string;
        StandardWifiEntry standardWifiEntry = this.f$0;
        StringBuilder sb = this.f$1;
        long j = this.f$2;
        ScanResult scanResult = (ScanResult) obj;
        synchronized (standardWifiEntry) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" \n{");
                sb2.append(scanResult.BSSID);
                WifiInfo wifiInfo = standardWifiEntry.mWifiInfo;
                if (wifiInfo != null && scanResult.BSSID.equals(wifiInfo.getBSSID())) {
                    sb2.append("*");
                }
                sb2.append("=");
                sb2.append(scanResult.frequency);
                sb2.append(",");
                sb2.append(scanResult.level);
                int wifiStandard = scanResult.getWifiStandard();
                sb2.append(",");
                sb2.append(Utils.getStandardString(wifiStandard, standardWifiEntry.mContext));
                BuildCompat buildCompat = BuildCompat.INSTANCE;
                if (wifiStandard == 8) {
                    sb2.append(",mldMac=");
                    sb2.append(scanResult.getApMldMacAddress());
                    sb2.append(",linkId=");
                    sb2.append(scanResult.getApMloLinkId());
                    sb2.append(",affLinks=");
                    StringJoiner stringJoiner = new StringJoiner(",", "[", "]");
                    for (MloLink mloLink : scanResult.getAffiliatedMloLinks()) {
                        int band = mloLink.getBand();
                        int i = 1;
                        if (band != 1) {
                            i = 2;
                            if (band != 2) {
                                if (band != 8) {
                                    i = 16;
                                    if (band != 16) {
                                        Log.e("StandardWifiEntry", "Unknown MLO link band: " + mloLink.getBand());
                                        i = -1;
                                    }
                                } else {
                                    i = 8;
                                }
                            }
                        }
                        stringJoiner.add(new StringJoiner(",", "{", "}").add("apMacAddr=" + mloLink.getApMacAddress()).add("freq=" + ScanResult.convertChannelToFrequencyMhzIfSupported(mloLink.getChannel(), i)).toString());
                    }
                    sb2.append(stringJoiner.toString());
                }
                int i2 = ((int) (j - (scanResult.timestamp / 1000))) / 1000;
                sb2.append(",");
                sb2.append(i2);
                sb2.append("s");
                sb2.append("}");
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append(string);
    }
}
