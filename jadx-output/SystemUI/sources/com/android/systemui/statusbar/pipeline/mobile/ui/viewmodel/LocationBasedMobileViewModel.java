package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class LocationBasedMobileViewModel implements MobileIconViewModelCommon {
    public static final Companion Companion = new Companion();
    private final MobileIconViewModelCommon commonImpl;
    public int defaultColor = DarkIconDispatcher.DEFAULT_ICON_TINT;
    private final StatusBarLocation location;
    private final VerboseMobileViewLogger verboseLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LocationBasedMobileViewModel viewModelForLocation(MobileIconViewModelCommon mobileIconViewModelCommon, MobileIconInteractor mobileIconInteractor, VerboseMobileViewLogger verboseMobileViewLogger, StatusBarLocation statusBarLocation, CoroutineScope coroutineScope) {
            int iOrdinal = statusBarLocation.ordinal();
            if (iOrdinal == 0) {
                return new HomeMobileIconViewModel(mobileIconViewModelCommon, verboseMobileViewLogger);
            }
            if (iOrdinal == 1) {
                return new KeyguardMobileIconViewModel(mobileIconViewModelCommon);
            }
            if (iOrdinal == 2) {
                return new QsMobileIconViewModel(mobileIconViewModelCommon);
            }
            if (iOrdinal == 3) {
                return new ShadeCarrierGroupMobileIconViewModel(mobileIconViewModelCommon, mobileIconInteractor, coroutineScope);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    public LocationBasedMobileViewModel(MobileIconViewModelCommon mobileIconViewModelCommon, StatusBarLocation statusBarLocation, VerboseMobileViewLogger verboseMobileViewLogger) {
        this.commonImpl = mobileIconViewModelCommon;
        this.location = statusBarLocation;
        this.verboseLogger = verboseMobileViewLogger;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityContainerVisible() {
        return this.commonImpl.getActivityContainerVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityInVisible() {
        return this.commonImpl.getActivityInVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getActivityOutVisible() {
        return this.commonImpl.getActivityOutVisible();
    }

    public final MobileIconViewModelCommon getCommonImpl() {
        return this.commonImpl;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getContentDescription() {
        return this.commonImpl.getContentDescription();
    }

    public final int getDefaultColor() {
        return this.defaultColor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getIcon() {
        return this.commonImpl.getIcon();
    }

    public final StatusBarLocation getLocation() {
        return this.location;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow getNetworkTypeBackground() {
        return this.commonImpl.getNetworkTypeBackground();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getNetworkTypeIcon() {
        return this.commonImpl.getNetworkTypeIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public Flow getRoaming() {
        return this.commonImpl.getRoaming();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public int getSubscriptionId() {
        return this.commonImpl.getSubscriptionId();
    }

    public final VerboseMobileViewLogger getVerboseLogger() {
        return this.verboseLogger;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon
    public StateFlow isVisible() {
        return this.commonImpl.isVisible();
    }

    public final void setDefaultColor(int i) {
        this.defaultColor = i;
    }
}
