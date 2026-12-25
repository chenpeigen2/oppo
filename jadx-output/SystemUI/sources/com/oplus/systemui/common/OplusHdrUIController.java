package com.oplus.systemui.common;

import android.content.Context;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$hdrEffectChangedCallback$1;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import com.oplus.view.OplusEdrUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHdrUIController {
    private static final String ANIM_PROP = "persist.sys.oplus.anim_level";
    public static final Companion Companion = new Companion();
    private static final String HDR_PROP = "ro.oplus.ui.hdr";
    private static final String TAG = "OplusHdrUIController";
    private final Lazy aPlusAnimLevel$delegate;
    private final dagger.Lazy batteryController;
    private final ArrayList<WeakReference<HdrEffectCallback>> callbacks = new ArrayList<>();
    public boolean clockLoaded;
    private final KeyguardStyleClockControllerImpl.ClockPluginLoadStateListener clockPluginLoadStateListener;
    private final Context context;
    public boolean isAod;
    public volatile boolean isClockPluginSupportHdr;
    public volatile boolean isPanelExpanded;
    public volatile boolean isPowerSaveModeCache;
    public volatile boolean isSuperPowerSaveModeCache;
    private final Lazy isSupportHdr$delegate;
    private final KeyguardPlugin keyguardPlugin;
    private final dagger.Lazy keyguardStyleClockControllerImpl;
    private final dagger.Lazy keyguardUpdateMonitor;
    private final OplusHdrUIController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    public boolean lastNotifiedState;
    private final Handler mainHandler;
    private volatile Boolean pendingHdrEnabled;
    private final BatteryController.BatteryStateChangeCallback powerSaveCallback;
    private volatile Pair<Long, Float> sTemperatureCache;
    private final dagger.Lazy sysUiStateControllerImpl;
    private final OplusHdrUIController$sysUiStateListener$1 sysUiStateListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusHdrUIController(Context context, dagger.Lazy lazy, KeyguardPlugin keyguardPlugin, Handler handler, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4) {
        this.context = context;
        this.keyguardStyleClockControllerImpl = lazy;
        this.keyguardPlugin = keyguardPlugin;
        this.mainHandler = handler;
        this.batteryController = lazy2;
        this.keyguardUpdateMonitor = lazy3;
        this.sysUiStateControllerImpl = lazy4;
        final int i = 0;
        this.aPlusAnimLevel$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.common.OplusHdrUIController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(SystemProperties.getInt("persist.sys.oplus.anim_level", -1) == 1);
                    default:
                        if (OplusEdrUtils.isUHDRSupport() && SystemProperties.getBoolean("ro.oplus.ui.hdr", true)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i2 = 1;
        this.isSupportHdr$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.common.OplusHdrUIController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(SystemProperties.getInt("persist.sys.oplus.anim_level", -1) == 1);
                    default:
                        if (OplusEdrUtils.isUHDRSupport() && SystemProperties.getBoolean("ro.oplus.ui.hdr", true)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        OplusHdrUIController$clockPluginLoadStateListener$1 oplusHdrUIController$clockPluginLoadStateListener$1 = new OplusHdrUIController$clockPluginLoadStateListener$1();
        oplusHdrUIController$clockPluginLoadStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clockPluginLoadStateListener = oplusHdrUIController$clockPluginLoadStateListener$1;
        OplusHdrUIController$sysUiStateListener$1 oplusHdrUIController$sysUiStateListener$1 = new OplusHdrUIController$sysUiStateListener$1();
        oplusHdrUIController$sysUiStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sysUiStateListener = oplusHdrUIController$sysUiStateListener$1;
        OplusHdrUIController$powerSaveCallback$1 oplusHdrUIController$powerSaveCallback$1 = new OplusHdrUIController$powerSaveCallback$1();
        oplusHdrUIController$powerSaveCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.powerSaveCallback = oplusHdrUIController$powerSaveCallback$1;
        OplusHdrUIController$keyguardUpdateMonitorCallback$1 oplusHdrUIController$keyguardUpdateMonitorCallback$1 = new OplusHdrUIController$keyguardUpdateMonitorCallback$1();
        oplusHdrUIController$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = oplusHdrUIController$keyguardUpdateMonitorCallback$1;
    }

    private final boolean getAPlusAnimLevel() {
        return ((Boolean) this.aPlusAnimLevel$delegate.getValue()).booleanValue();
    }

    private final boolean getTemperatureCachedAndRefreshAsync() {
        Pair<Long, Float> pair = this.sTemperatureCache;
        if (pair != null) {
            z = pair.getSecond().floatValue() < 43.0f;
            if (pair.getFirst().longValue() > System.currentTimeMillis() - 10000) {
                return z;
            }
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusHdrUIController$refreshTemperatureAsync$1 oplusHdrUIController$refreshTemperatureAsync$1 = new OplusHdrUIController$refreshTemperatureAsync$1();
        oplusHdrUIController$refreshTemperatureAsync$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnIOThread(oplusHdrUIController$refreshTemperatureAsync$1);
        return z;
    }

    public final boolean isHdrEffectEnabled() {
        boolean temperatureCachedAndRefreshAsync = getTemperatureCachedAndRefreshAsync();
        boolean zIsPowerSavingModeCached = isPowerSavingModeCached();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusHdrUIController-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("isHdrEffectEnabled: lowTemperature:", ", savePowerMode:", ", isAod:", temperatureCachedAndRefreshAsync, zIsPowerSavingModeCached), this.isAod);
        }
        return temperatureCachedAndRefreshAsync && getAPlusAnimLevel() && ((Boolean) this.isSupportHdr$delegate.getValue()).booleanValue() && !zIsPowerSavingModeCached && !this.isAod && this.clockLoaded && this.isClockPluginSupportHdr;
    }

    public final boolean isPowerSavingModeCached() {
        return this.isPowerSaveModeCache || this.isSuperPowerSaveModeCache;
    }

    public final void notifyHdrEffectChangedCallbacks(boolean z) {
        boolean z2 = this.isPanelExpanded;
        boolean z3 = this.lastNotifiedState;
        if (z2) {
            this.pendingHdrEnabled = z != z3 ? Boolean.valueOf(z) : null;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusHdrUIController-->".concat("skip HDR notify in panel expanded, pending=" + this.pendingHdrEnabled));
                return;
            }
            return;
        }
        if (z3 == z) {
            this.pendingHdrEnabled = null;
            return;
        }
        this.lastNotifiedState = z;
        this.pendingHdrEnabled = null;
        ArrayList<WeakReference<HdrEffectCallback>> arrayList = this.callbacks;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            WeakReference<HdrEffectCallback> weakReference = arrayList.get(i);
            i++;
            HdrEffectCallback hdrEffectCallback = weakReference.get();
            if (hdrEffectCallback != null) {
                arrayList2.add(hdrEffectCallback);
            }
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = ((KeyguardStyleClockControllerImpl$hdrEffectChangedCallback$1) ((HdrEffectCallback) obj)).this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("onHdrEffectChanged ", "KeyguardStyleClockController-->", "SystemUi--Keyguard", z);
            }
            keyguardStyleClockControllerImpl.clockPlugin.onHdrStateChanged(z);
            if (z && KeyguardStyleClockControllerImpl.access$needRefreshHdrOffscreenLayer(keyguardStyleClockControllerImpl)) {
                keyguardStyleClockControllerImpl.hdrOffscreenRefreshPending = true;
                KeyguardStyleClockControllerImpl.access$registerHdrSdrRatioListenerIfNeeded(keyguardStyleClockControllerImpl);
            } else {
                keyguardStyleClockControllerImpl.hdrOffscreenRefreshPending = false;
                keyguardStyleClockControllerImpl.unregisterHdrSdrRatioListener();
            }
        }
    }

    public final void onStart() {
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).addClockPluginLoadStateListener(this.clockPluginLoadStateListener);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusHdrUIController$refreshTemperatureAsync$1 oplusHdrUIController$refreshTemperatureAsync$1 = new OplusHdrUIController$refreshTemperatureAsync$1();
        oplusHdrUIController$refreshTemperatureAsync$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnIOThread(oplusHdrUIController$refreshTemperatureAsync$1);
        ((BatteryControllerImpl) ((BatteryController) this.batteryController.get())).addCallback(this.powerSaveCallback);
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.keyguardUpdateMonitorCallback);
        ((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).addListener(this.sysUiStateListener);
        this.isPowerSaveModeCache = ((BatteryControllerImpl) ((BatteryController) this.batteryController.get())).mPowerSave;
        this.isSuperPowerSaveModeCache = SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
        notifyHdrEffectChangedCallbacks(isHdrEffectEnabled());
    }

    public final void reapplyWindowByStateChange(boolean z, boolean z2) {
        if (getAPlusAnimLevel() && ((Boolean) this.isSupportHdr$delegate.getValue()).booleanValue() && z != z2) {
            ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class))).reapplyCurrentState();
        }
    }

    public final void registerCallback(HdrEffectCallback hdrEffectCallback) {
        int size = this.callbacks.size();
        int i = 0;
        while (true) {
            ArrayList<WeakReference<HdrEffectCallback>> arrayList = this.callbacks;
            if (i >= size) {
                arrayList.add(new WeakReference<>(hdrEffectCallback));
                return;
            } else if (arrayList.get(i).get() == hdrEffectCallback) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void setIsAod(boolean z) {
        this.isAod = z;
    }

    public final void unregisterCallback(HdrEffectCallback hdrEffectCallback) {
        int size = this.callbacks.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            HdrEffectCallback hdrEffectCallback2 = this.callbacks.get(size).get();
            if (hdrEffectCallback2 == null || hdrEffectCallback2 == hdrEffectCallback) {
                this.callbacks.remove(size);
                if (hdrEffectCallback2 == hdrEffectCallback) {
                    return;
                }
            }
        }
    }
}
