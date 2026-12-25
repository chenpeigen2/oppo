package com.android.systemui.shade.domain.interactor;

import android.util.Log;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.shade.ShadeWindowLogger;
import com.android.systemui.shade.data.repository.ShadeAnimationRepository;
import kotlin.Unit;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ShadeAnimationInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ShadeAnimationInteractor";
    private final MutableSharedFlow _showIconsWhenLaunchingActivity;
    private final StateFlow isLaunchingActivity;
    private final StateFlow isLaunchingFromZoom;
    private final StateFlow isQsLaunchingActivity;
    private final ShadeAnimationRepository shadeAnimationRepository;
    private final ShadeWindowLogger shadeWindowLogger;
    private final SharedFlow showIconsWhenLaunchingActivity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public ShadeAnimationInteractor(ShadeAnimationRepository shadeAnimationRepository, ShadeWindowLogger shadeWindowLogger) {
        this.shadeAnimationRepository = shadeAnimationRepository;
        this.shadeWindowLogger = shadeWindowLogger;
        this.isLaunchingActivity = FlowKt.asStateFlow(shadeAnimationRepository.isLaunchingActivity());
        this.isLaunchingFromZoom = FlowKt.asStateFlow(shadeAnimationRepository.isLaunchingFromZoom());
        this.isQsLaunchingActivity = FlowKt.asStateFlow(shadeAnimationRepository.isQsLaunchingActivity());
        MutableSharedFlow MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_LATEST);
        this._showIconsWhenLaunchingActivity = MutableSharedFlow;
        this.showIconsWhenLaunchingActivity = FlowKt.asSharedFlow(MutableSharedFlow);
    }

    public final SharedFlow getShowIconsWhenLaunchingActivity() {
        return this.showIconsWhenLaunchingActivity;
    }

    public abstract StateFlow isAnyCloseAnimationRunning();

    public abstract Flow isAnyFlingAnimationRunning();

    public final StateFlow isLaunchingActivity() {
        return this.isLaunchingActivity;
    }

    public final StateFlow isLaunchingFromZoom() {
        return this.isLaunchingFromZoom;
    }

    public final StateFlow isQsLaunchingActivity() {
        return this.isQsLaunchingActivity;
    }

    public final void setIsLaunchingActivity(boolean z, String str, boolean z2) {
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d(TAG, IconProvider$$ExternalSyntheticOutline0.m("setIsLaunchingActivity(launching=", " fromZoom=", ")", z, z2));
        }
        this.shadeAnimationRepository.isLaunchingActivity().setValue(Boolean.valueOf(z));
        this.shadeAnimationRepository.isLaunchingFromZoom().setValue(Boolean.valueOf(z && z2));
        this.shadeWindowLogger.logSetLaunchingActivity(z, str);
    }

    public final void setIsQsLaunchingActivity(boolean z) {
        this.shadeAnimationRepository.isQsLaunchingActivity().setValue(Boolean.valueOf(z));
    }

    public final void setShowIconsWhenLaunchingActivity() {
        this._showIconsWhenLaunchingActivity.tryEmit(Unit.INSTANCE);
    }
}
