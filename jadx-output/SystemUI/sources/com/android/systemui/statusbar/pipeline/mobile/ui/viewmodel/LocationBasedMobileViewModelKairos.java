package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class LocationBasedMobileViewModelKairos implements MobileIconViewModelKairosCommon {
    public static final Companion Companion = new Companion();
    private final MobileIconViewModelKairosCommon commonImpl;
    private final StatusBarLocation location;
    private final VerboseMobileViewLogger verboseLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LocationBasedMobileViewModelKairos viewModelForLocation(MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon, MobileIconInteractorKairos mobileIconInteractorKairos, VerboseMobileViewLogger verboseMobileViewLogger, StatusBarLocation statusBarLocation) {
            int iOrdinal = statusBarLocation.ordinal();
            if (iOrdinal == 0) {
                return new HomeMobileIconViewModelKairos(mobileIconViewModelKairosCommon, verboseMobileViewLogger);
            }
            if (iOrdinal == 1) {
                return new KeyguardMobileIconViewModelKairos(mobileIconViewModelKairosCommon);
            }
            if (iOrdinal == 2) {
                return new QsMobileIconViewModelKairos(mobileIconViewModelKairosCommon);
            }
            if (iOrdinal == 3) {
                return new ShadeCarrierGroupMobileIconViewModelKairos(mobileIconViewModelKairosCommon, mobileIconInteractorKairos);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    public LocationBasedMobileViewModelKairos(MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon, StatusBarLocation statusBarLocation, VerboseMobileViewLogger verboseMobileViewLogger) {
        this.commonImpl = mobileIconViewModelKairosCommon;
        this.location = statusBarLocation;
        this.verboseLogger = verboseMobileViewLogger;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityContainerVisible() {
        return this.commonImpl.getActivityContainerVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityInVisible() {
        return this.commonImpl.getActivityInVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityOutVisible() {
        return this.commonImpl.getActivityOutVisible();
    }

    public final MobileIconViewModelKairosCommon getCommonImpl() {
        return this.commonImpl;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getContentDescription() {
        return this.commonImpl.getContentDescription();
    }

    public final int getDefaultColor() {
        return -1;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getIcon() {
        return this.commonImpl.getIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public MobileIconInteractorKairos getIconInteractor() {
        return this.commonImpl.getIconInteractor();
    }

    public final StatusBarLocation getLocation() {
        return this.location;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getNetworkTypeBackground() {
        return this.commonImpl.getNetworkTypeBackground();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getNetworkTypeIcon() {
        return this.commonImpl.getNetworkTypeIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getRoaming() {
        return this.commonImpl.getRoaming();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public int getSubscriptionId() {
        return this.commonImpl.getSubscriptionId();
    }

    public final VerboseMobileViewLogger getVerboseLogger() {
        return this.verboseLogger;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State isVisible() {
        return this.commonImpl.isVisible();
    }
}
