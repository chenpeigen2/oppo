package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.SwipeUpAnywhereGestureHandler;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.gesture.TapGestureDetector;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerDependencies {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AlternateBouncer";
    private final TouchHandlingViewLogger logger;
    private final AlternateBouncerMessageAreaViewModel messageAreaViewModel;
    private final PowerInteractor powerInteractor;
    private final SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler;
    private final TapGestureDetector tapGestureDetector;
    private final LogBuffer touchLogBuffer;
    private final Lazy udfpsAccessibilityOverlayViewModel;
    private final AlternateBouncerUdfpsIconViewModel udfpsIconViewModel;
    private final AlternateBouncerViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AlternateBouncerDependencies(AlternateBouncerViewModel alternateBouncerViewModel, SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler, TapGestureDetector tapGestureDetector, AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, Lazy lazy, AlternateBouncerMessageAreaViewModel alternateBouncerMessageAreaViewModel, PowerInteractor powerInteractor, LogBuffer logBuffer) {
        this.viewModel = alternateBouncerViewModel;
        this.swipeUpAnywhereGestureHandler = swipeUpAnywhereGestureHandler;
        this.tapGestureDetector = tapGestureDetector;
        this.udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
        this.udfpsAccessibilityOverlayViewModel = lazy;
        this.messageAreaViewModel = alternateBouncerMessageAreaViewModel;
        this.powerInteractor = powerInteractor;
        this.touchLogBuffer = logBuffer;
        this.logger = new TouchHandlingViewLogger(logBuffer, TAG);
    }

    public final TouchHandlingViewLogger getLogger() {
        return this.logger;
    }

    public final AlternateBouncerMessageAreaViewModel getMessageAreaViewModel() {
        return this.messageAreaViewModel;
    }

    public final PowerInteractor getPowerInteractor() {
        return this.powerInteractor;
    }

    public final SwipeUpAnywhereGestureHandler getSwipeUpAnywhereGestureHandler() {
        return this.swipeUpAnywhereGestureHandler;
    }

    public final TapGestureDetector getTapGestureDetector() {
        return this.tapGestureDetector;
    }

    public final Lazy getUdfpsAccessibilityOverlayViewModel() {
        return this.udfpsAccessibilityOverlayViewModel;
    }

    public final AlternateBouncerUdfpsIconViewModel getUdfpsIconViewModel() {
        return this.udfpsIconViewModel;
    }

    public final AlternateBouncerViewModel getViewModel() {
        return this.viewModel;
    }
}
