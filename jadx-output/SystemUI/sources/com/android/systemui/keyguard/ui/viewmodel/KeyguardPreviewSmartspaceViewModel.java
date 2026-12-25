package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.systemui.statusbar.ui.SystemBarUtilsProxy;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewSmartspaceViewModel {
    private final KeyguardClockInteractor clockInteractor;
    private final KeyguardPreviewClockViewModel clockViewModel;
    public final float previewAlpha;
    private final Flow previewClockSize;
    private final KeyguardPreviewInteractor previewInteractor;
    private final Flow shouldHideSmartspace;
    private final Flow showSmartspace;
    private final KeyguardSmartspaceViewModel smartspaceViewModel;
    private final SystemBarUtilsProxy systemBarUtils;

    public KeyguardPreviewSmartspaceViewModel(KeyguardPreviewInteractor keyguardPreviewInteractor, KeyguardClockInteractor keyguardClockInteractor, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, SystemBarUtilsProxy systemBarUtilsProxy) {
        this.previewInteractor = keyguardPreviewInteractor;
        this.clockInteractor = keyguardClockInteractor;
        this.smartspaceViewModel = keyguardSmartspaceViewModel;
        this.clockViewModel = keyguardPreviewClockViewModel;
        this.systemBarUtils = systemBarUtilsProxy;
        Flow previewClockSize = keyguardPreviewClockViewModel.getPreviewClockSize();
        this.previewClockSize = previewClockSize;
        this.previewAlpha = keyguardPreviewInteractor.getShouldHighlightSelectedAffordance() ? 0.3f : 1.0f;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(previewClockSize, keyguardClockInteractor.getCurrentClockId(), new KeyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1(3, null)));
        this.shouldHideSmartspace = flowDistinctUntilChanged;
        this.showSmartspace = FlowKt.combine(keyguardPreviewClockViewModel.getShowClock(), flowDistinctUntilChanged, new KeyguardPreviewSmartspaceViewModel$showSmartspace$1(3, null));
    }

    public final int getDateWeatherEndPadding(Context context) {
        return KeyguardSmartspaceViewModel.Companion.getDateWeatherEndMargin(context);
    }

    public final int getDateWeatherStartPadding(Context context) {
        return KeyguardSmartspaceViewModel.Companion.getDateWeatherStartMargin(context);
    }

    public final int getLargeClockSmartspaceTopPadding(Context context, ClockPreviewConfig clockPreviewConfig) {
        return clockPreviewConfig.getSmallClockTopPadding(this.systemBarUtils.getStatusBarHeaderHeightKeyguard(context));
    }

    public final float getPreviewAlpha() {
        return this.previewAlpha;
    }

    public final Flow getPreviewClockSize() {
        return this.previewClockSize;
    }

    public final boolean getShouldDateWeatherBeBelowLargeClock() {
        return this.clockViewModel.shouldSmallDateWeatherBeBelowLargeClock();
    }

    public final boolean getShouldDateWeatherBeBelowSmallClock() {
        return this.clockViewModel.shouldSmallDateWeatherBeBelowSmallClock();
    }

    public final Flow getShouldHideSmartspace() {
        return this.shouldHideSmartspace;
    }

    public final Flow getShowSmartspace() {
        return this.showSmartspace;
    }

    public final int getSmallClockSmartspaceTopPadding(Context context, ClockPreviewConfig clockPreviewConfig) {
        return context.getResources().getDimensionPixelSize(R$dimen.small_clock_height) + clockPreviewConfig.getSmallClockTopPadding(this.systemBarUtils.getStatusBarHeaderHeightKeyguard(context));
    }
}
