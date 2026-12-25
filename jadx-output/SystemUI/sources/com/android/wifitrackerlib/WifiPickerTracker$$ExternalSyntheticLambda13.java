package com.android.wifitrackerlib;

import android.app.ActivityManager;
import android.net.wifi.hotspot2.PasspointConfiguration;
import android.os.UserHandle;
import android.util.ArrayMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class WifiPickerTracker$$ExternalSyntheticLambda13 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiPickerTracker f$0;

    public /* synthetic */ WifiPickerTracker$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        WifiPickerTracker wifiPickerTracker = this.f$0;
        switch (i) {
            case 0:
                StandardWifiEntry standardWifiEntry = (StandardWifiEntry) obj;
                standardWifiEntry.updateConfig((List) ((ArrayMap) wifiPickerTracker.mStandardWifiConfigCache).get(standardWifiEntry.getStandardWifiEntryKey()));
                return (standardWifiEntry.isSaved() || standardWifiEntry.getStandardWifiEntryKey().getConfigOwner().equals(UserHandle.of(ActivityManager.getCurrentUser()))) ? false : true;
            case 1:
                StandardWifiEntry standardWifiEntry2 = (StandardWifiEntry) obj;
                standardWifiEntry2.updateConfig((List) ((ArrayMap) wifiPickerTracker.mSuggestedConfigCache).get(standardWifiEntry2.getStandardWifiEntryKey()));
                return !standardWifiEntry2.isSuggestion();
            default:
                PasspointWifiEntry passpointWifiEntry = (PasspointWifiEntry) ((Map.Entry) obj).getValue();
                PasspointConfiguration passpointConfiguration = (PasspointConfiguration) ((ArrayMap) wifiPickerTracker.mPasspointConfigCache).get(passpointWifiEntry.getKey());
                synchronized (passpointWifiEntry) {
                    try {
                        passpointWifiEntry.mPasspointConfig = passpointConfiguration;
                        if (passpointConfiguration != null) {
                            passpointWifiEntry.mSubscriptionExpirationTimeInMillis = passpointConfiguration.getSubscriptionExpirationTimeMillis();
                            passpointWifiEntry.mMeteredOverride = passpointConfiguration.getMeteredOverride();
                        }
                        passpointWifiEntry.notifyOnUpdated();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return (passpointWifiEntry.isSubscription() || passpointWifiEntry.isSuggestion()) ? false : true;
        }
    }
}
