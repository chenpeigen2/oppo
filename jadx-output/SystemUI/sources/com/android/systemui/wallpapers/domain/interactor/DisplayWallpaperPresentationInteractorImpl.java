package com.android.systemui.wallpapers.domain.interactor;

import android.util.Log;
import android.view.Display;
import com.android.keyguard.KeyguardDisplayManager;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.keyguard.OplusDisplayPresentationManagerEx;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import com.android.systemui.wallpapers.domain.presentation.ProvisioningPresentationCompatibility;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayWallpaperPresentationInteractorImpl implements DisplayWallpaperPresentationInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "WallpaperPresentation";
    private final Lazy deviceProvisioningRepository;
    private final Display display;
    private final CoroutineScope displayCoroutineScope;
    private final Lazy displayRepository;
    private final Lazy keyguardDisplayManager;
    private final Lazy keyguardInteractor;
    private final OplusDisplayPresentationManagerEx oplusDisplayPresentationMangerEx;
    private final kotlin.Lazy presentationFactoryFlow$delegate;
    private final Lazy shadeDisplaysInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getDEBUG() {
            return Log.isLoggable(DisplayWallpaperPresentationInteractorImpl.TAG, 3);
        }
    }

    /* renamed from: $r8$lambda$LqM-cTHsi3i76vCnjD8fEglFxKM, reason: not valid java name */
    public static StateFlow m6967$r8$lambda$LqMcTHsi3i76vCnjD8fEglFxKM(DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl) {
        StateFlow stateFlowIsKeyguardShowing = ((KeyguardInteractor) displayWallpaperPresentationInteractorImpl.keyguardInteractor.get()).isKeyguardShowing();
        Flow flowIsDeviceProvisioned = ((DeviceProvisioningRepository) displayWallpaperPresentationInteractorImpl.deviceProvisioningRepository.get()).isDeviceProvisioned();
        StateFlow pendingDisplayId = ((ShadeDisplaysInteractor) displayWallpaperPresentationInteractorImpl.shadeDisplaysInteractor.get()).getPendingDisplayId();
        Flow flowIsDreamingWithOverlay = ((KeyguardInteractor) displayWallpaperPresentationInteractorImpl.keyguardInteractor.get()).isDreamingWithOverlay();
        StateFlow stateFlowIsMirroringEnabled = ((DisplayRepository) displayWallpaperPresentationInteractorImpl.displayRepository.get()).isMirroringEnabled();
        StateFlow supportReverseCast = displayWallpaperPresentationInteractorImpl.oplusDisplayPresentationMangerEx.getSupportReverseCast();
        StateFlow requestEarlyKeyguardPresentation = ((KeyguardDisplayManager) displayWallpaperPresentationInteractorImpl.keyguardDisplayManager.get()).getRequestEarlyKeyguardPresentation();
        requestEarlyKeyguardPresentation.getClass();
        return FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.combine(stateFlowIsKeyguardShowing, supportReverseCast, requestEarlyKeyguardPresentation, new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1(4, null)), flowIsDeviceProvisioned, pendingDisplayId, flowIsDreamingWithOverlay, stateFlowIsMirroringEnabled, new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1(displayWallpaperPresentationInteractorImpl, null))), displayWallpaperPresentationInteractorImpl.displayCoroutineScope, SharingStarted.Companion.getEagerly(), DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE);
    }

    public DisplayWallpaperPresentationInteractorImpl(Display display, CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, OplusDisplayPresentationManagerEx oplusDisplayPresentationManagerEx) {
        this.display = display;
        this.displayCoroutineScope = coroutineScope;
        this.keyguardInteractor = lazy;
        this.deviceProvisioningRepository = lazy2;
        this.keyguardDisplayManager = lazy3;
        this.shadeDisplaysInteractor = lazy4;
        this.displayRepository = lazy5;
        this.oplusDisplayPresentationMangerEx = oplusDisplayPresentationManagerEx;
        DisplayWallpaperPresentationInteractorImpl$$ExternalSyntheticLambda0 displayWallpaperPresentationInteractorImpl$$ExternalSyntheticLambda0 = new DisplayWallpaperPresentationInteractorImpl$$ExternalSyntheticLambda0();
        displayWallpaperPresentationInteractorImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.presentationFactoryFlow$delegate = LazyKt__LazyJVMKt.lazy(displayWallpaperPresentationInteractorImpl$$ExternalSyntheticLambda0);
    }

    public static final DisplayWallpaperPresentationInteractor.WallpaperPresentationType access$determinePresentationType(DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, boolean z6) {
        displayWallpaperPresentationInteractorImpl.getClass();
        boolean z7 = (z2 && z) || z || z3;
        if (z5 && z6) {
            return DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE;
        }
        if (!z4) {
            return ProvisioningPresentationCompatibility.INSTANCE.isCompatibleForDisplay(displayWallpaperPresentationInteractorImpl.display) ? DisplayWallpaperPresentationInteractor.WallpaperPresentationType.PROVISIONING : DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE;
        }
        if (z7 && ((KeyguardDisplayManager) displayWallpaperPresentationInteractorImpl.keyguardDisplayManager.get()).isKeyguardShowable(displayWallpaperPresentationInteractorImpl.display, i)) {
            return DisplayWallpaperPresentationInteractor.WallpaperPresentationType.KEYGUARD;
        }
        return DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE;
    }

    @Override // com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor
    public StateFlow getPresentationFactoryFlow() {
        return (StateFlow) this.presentationFactoryFlow$delegate.getValue();
    }
}
