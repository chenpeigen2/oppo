package com.android.systemui.keyguard;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor;
import com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardJankBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder;
import com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder;
import com.android.systemui.keyguard.ui.view.KeyguardIndicationArea;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardJankViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LightRevealScrimViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.wallpapers.ui.viewmodel.WallpaperViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardViewConfigurator implements CoreStartable {
    private final LogBuffer blueprintLog;
    private final ChipbarCoordinator chipbarCoordinator;
    private final KeyguardClockInteractor clockInteractor;
    private final ConfigurationState configuration;
    private final Context context;
    private final DeviceEntryHapticsInteractor deviceEntryHapticsInteractor;
    private final Optional<Object> deviceEntryUnlockTrackerViewBinder;
    private final FalsingManager falsingManager;
    private final InteractionJankMonitor interactionJankMonitor;
    private DisposableHandle jankHandle;
    private final KeyguardBlueprintViewModel keyguardBlueprintViewModel;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardIndicationController keyguardIndicationController;
    private final KeyguardJankViewModel keyguardJankViewModel;
    private final KeyguardRootView keyguardRootView;
    private final KeyguardRootViewModel keyguardRootViewModel;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final KeyguardViewMediator keyguardViewMediator;
    private final LightRevealScrim lightRevealScrim;
    private final LightRevealScrimViewModel lightRevealScrimViewModel;
    private final CoroutineDispatcher mainDispatcher;
    private final MSDLPlayer msdlPlayer;
    private final OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor;
    private DisposableHandle rootViewHandle;
    private final ShadeInteractor shadeInteractor;
    private final KeyguardSmartspaceViewModel smartspaceViewModel;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final VibratorHelper vibratorHelper;
    private final WallpaperViewModel wallpaperViewModel;

    public KeyguardViewConfigurator(KeyguardRootView keyguardRootView, KeyguardRootViewModel keyguardRootViewModel, KeyguardJankViewModel keyguardJankViewModel, OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor, ChipbarCoordinator chipbarCoordinator, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, Context context, KeyguardIndicationController keyguardIndicationController, ShadeInteractor shadeInteractor, InteractionJankMonitor interactionJankMonitor, DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, FalsingManager falsingManager, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardClockInteractor keyguardClockInteractor, KeyguardViewMediator keyguardViewMediator, Optional<Object> optional, StatusBarKeyguardViewManager statusBarKeyguardViewManager, LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, WallpaperViewModel wallpaperViewModel, CoroutineDispatcher coroutineDispatcher, MSDLPlayer mSDLPlayer, LogBuffer logBuffer, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.keyguardRootView = keyguardRootView;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.keyguardJankViewModel = keyguardJankViewModel;
        this.occludingAppDeviceEntryInteractor = occludingAppDeviceEntryInteractor;
        this.chipbarCoordinator = chipbarCoordinator;
        this.keyguardBlueprintViewModel = keyguardBlueprintViewModel;
        this.configuration = configurationState;
        this.context = context;
        this.keyguardIndicationController = keyguardIndicationController;
        this.shadeInteractor = shadeInteractor;
        this.interactionJankMonitor = interactionJankMonitor;
        this.deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
        this.vibratorHelper = vibratorHelper;
        this.falsingManager = falsingManager;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.smartspaceViewModel = keyguardSmartspaceViewModel;
        this.clockInteractor = keyguardClockInteractor;
        this.keyguardViewMediator = keyguardViewMediator;
        this.deviceEntryUnlockTrackerViewBinder = optional;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.lightRevealScrimViewModel = lightRevealScrimViewModel;
        this.lightRevealScrim = lightRevealScrim;
        this.wallpaperViewModel = wallpaperViewModel;
        this.mainDispatcher = coroutineDispatcher;
        this.msdlPlayer = mSDLPlayer;
        this.blueprintLog = logBuffer;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
    }

    public final KeyguardRootView getKeyguardRootView() {
        return this.keyguardRootView;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        DisposableHandle disposableHandle = this.rootViewHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.rootViewHandle = KeyguardRootViewBinder.bind(this.keyguardRootView, this.keyguardRootViewModel, this.keyguardBlueprintViewModel, this.configuration, this.shadeInteractor, this.smartspaceViewModel, this.deviceEntryHapticsInteractor, this.vibratorHelper, this.falsingManager, this.statusBarKeyguardViewManager, this.mainDispatcher, this.msdlPlayer, this.blueprintLog, this.keyguardUpdateMonitor);
        DisposableHandle disposableHandle2 = this.jankHandle;
        if (disposableHandle2 != null) {
            disposableHandle2.dispose();
        }
        this.jankHandle = KeyguardJankBinder.bind(this.keyguardRootView, this.keyguardJankViewModel, this.interactionJankMonitor, this.clockInteractor, this.keyguardViewMediator, this.mainDispatcher);
        this.keyguardIndicationController.setIndicationArea(new KeyguardIndicationArea(this.context, null));
        LightRevealScrimViewBinder.bind(this.lightRevealScrim, this.lightRevealScrimViewModel, this.wallpaperViewModel);
        KeyguardBlueprintViewBinder.bind(this.keyguardRootView, this.keyguardBlueprintViewModel, this.keyguardClockViewModel, this.smartspaceViewModel, this.blueprintLog);
        if (this.deviceEntryUnlockTrackerViewBinder.isPresent()) {
            this.deviceEntryUnlockTrackerViewBinder.get().getClass();
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }
}
