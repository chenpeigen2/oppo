package com.android.wifitrackerlib;

import java.net.InetAddress;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiEntry$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WifiEntry$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(!((WifiEntry) obj).isPrimaryNetwork());
            case 1:
                return Boolean.valueOf(!((WifiEntry) obj).isSuggestion());
            case 2:
                return Integer.valueOf(-((WifiEntry) obj).getLevel());
            case 3:
                return ((InetAddress) obj).getHostAddress();
            case 4:
                return ((WifiEntry) obj).getTitle();
            case 5:
                return Boolean.valueOf(((WifiEntry) obj).getConnectedState() != 2);
            case 6:
                return Boolean.valueOf(!(((WifiEntry) obj) instanceof KnownNetworkEntry));
            case 7:
                return Boolean.valueOf(!(((WifiEntry) obj) instanceof HotspotNetworkEntry));
            case 8:
                WifiEntry wifiEntry = (WifiEntry) obj;
                return Integer.valueOf(wifiEntry instanceof HotspotNetworkEntry ? -((HotspotNetworkEntry) wifiEntry).getUpstreamConnectionStrength() : 0);
            case 9:
                return Boolean.valueOf(!((WifiEntry) obj).canConnect());
            case 10:
                return Boolean.valueOf(!((WifiEntry) obj).isSubscription());
            default:
                return Boolean.valueOf(!((WifiEntry) obj).isSaved());
        }
    }
}
