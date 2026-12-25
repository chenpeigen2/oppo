package com.android.systemui.statusbar.connectivity;

import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import com.android.settingslib.mobile.MobileStatusTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileStatusTrackerFactory {
    private final MobileStatusTracker.SubscriptionDefaults defaults;
    private final SubscriptionInfo info;
    private final TelephonyManager phone;
    private final Looper receiverLooper;

    public MobileStatusTrackerFactory(TelephonyManager telephonyManager, Looper looper, SubscriptionInfo subscriptionInfo, MobileStatusTracker.SubscriptionDefaults subscriptionDefaults) {
        this.phone = telephonyManager;
        this.receiverLooper = looper;
        this.info = subscriptionInfo;
        this.defaults = subscriptionDefaults;
    }

    public final MobileStatusTracker createTracker(MobileStatusTracker.Callback callback) {
        return new MobileStatusTracker(this.phone, this.receiverLooper, this.info, this.defaults, callback);
    }

    public final MobileStatusTracker.SubscriptionDefaults getDefaults() {
        return this.defaults;
    }

    public final SubscriptionInfo getInfo() {
        return this.info;
    }

    public final TelephonyManager getPhone() {
        return this.phone;
    }

    public final Looper getReceiverLooper() {
        return this.receiverLooper;
    }
}
