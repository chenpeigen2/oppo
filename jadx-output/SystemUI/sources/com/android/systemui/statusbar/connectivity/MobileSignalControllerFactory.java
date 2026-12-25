package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.systemui.util.kotlin.JavaAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MobileSignalControllerFactory {
    private final CallbackHandler callbackHandler;
    private final CarrierConfigTracker carrierConfigTracker;
    private final Context context;
    private final JavaAdapter javaAdapter;
    private final MobileConnectionsRepository mobileConnectionsRepo;
    private final MobileMappingsProxy mobileMappings;

    public MobileSignalControllerFactory(Context context, CallbackHandler callbackHandler, CarrierConfigTracker carrierConfigTracker, MobileMappingsProxy mobileMappingsProxy, JavaAdapter javaAdapter, MobileConnectionsRepository mobileConnectionsRepository) {
        this.context = context;
        this.callbackHandler = callbackHandler;
        this.carrierConfigTracker = carrierConfigTracker;
        this.mobileMappings = mobileMappingsProxy;
        this.javaAdapter = javaAdapter;
        this.mobileConnectionsRepo = mobileConnectionsRepository;
    }

    public final MobileSignalController createMobileSignalController(MobileMappings.Config config, boolean z, TelephonyManager telephonyManager, NetworkControllerImpl networkControllerImpl, SubscriptionInfo subscriptionInfo, MobileStatusTracker.SubscriptionDefaults subscriptionDefaults, Looper looper) {
        return new MobileSignalController(this.context, config, z, telephonyManager, this.callbackHandler, networkControllerImpl, this.mobileMappings, subscriptionInfo, subscriptionDefaults, looper, this.mobileConnectionsRepo, this.javaAdapter, new MobileStatusTrackerFactory(telephonyManager, looper, subscriptionInfo, subscriptionDefaults));
    }

    public final CallbackHandler getCallbackHandler() {
        return this.callbackHandler;
    }

    public final CarrierConfigTracker getCarrierConfigTracker() {
        return this.carrierConfigTracker;
    }

    public final Context getContext() {
        return this.context;
    }

    public final JavaAdapter getJavaAdapter() {
        return this.javaAdapter;
    }

    public final MobileConnectionsRepository getMobileConnectionsRepo() {
        return this.mobileConnectionsRepo;
    }

    public final MobileMappingsProxy getMobileMappings() {
        return this.mobileMappings;
    }
}
