package com.android.systemui.window.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.window.data.repository.WindowRootViewBlurRepository;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WindowRootViewBlurInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "WindowRootViewBlurInteractor";
    private final CoroutineScope applicationScope;
    private final StateFlow blurRadiusRequestedByShade;
    private final StateFlow blurScaleRequestedByShade;
    private final CommunalInteractor communalInteractor;
    private final StateFlow isBlurCurrentlySupported;
    public final boolean isBlurredWallpaperOnShadeSupported;
    private StateFlow isPrimaryBouncerVisible;
    private final StateFlow isTrackingShadeMotion;
    private final WindowRootViewBlurRepository repository;
    private final Resources resources;
    private Function1 shadeBlurChangedListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public WindowRootViewBlurInteractor(CoroutineScope coroutineScope, Resources resources, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalInteractor communalInteractor, WindowRootViewBlurRepository windowRootViewBlurRepository) {
        this.applicationScope = coroutineScope;
        this.resources = resources;
        this.communalInteractor = communalInteractor;
        this.repository = windowRootViewBlurRepository;
        StateFlow stateFlow = keyguardInteractor.primaryBouncerShowing;
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(Overlays.Bouncer, KeyguardState.PRIMARY_BOUNCER);
        WindowRootViewBlurInteractor$special$$inlined$map$1 windowRootViewBlurInteractor$special$$inlined$map$1 = new WindowRootViewBlurInteractor$special$$inlined$map$1();
        windowRootViewBlurInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        this.isPrimaryBouncerVisible = FlowKt.stateIn(FlowKt.combine(stateFlow, FlowKt.distinctUntilChanged(windowRootViewBlurInteractor$special$$inlined$map$1), new WindowRootViewBlurInteractor$isPrimaryBouncerVisible$2(3, null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.isBlurCurrentlySupported = windowRootViewBlurRepository.isBlurSupported();
        this.isBlurredWallpaperOnShadeSupported = resources.getBoolean(R.bool.config_supportBlurredWallpaper);
        this.blurRadiusRequestedByShade = FlowKt.asStateFlow(windowRootViewBlurRepository.getBlurRequestedByShade());
        this.blurScaleRequestedByShade = FlowKt.asStateFlow(windowRootViewBlurRepository.getScaleRequestedByShade());
        this.isTrackingShadeMotion = FlowKt.asStateFlow(windowRootViewBlurRepository.getTrackingShadeMotion());
    }

    public final void clearShadeBlurChangedListener() {
        this.shadeBlurChangedListener = null;
    }

    public final StateFlow getBlurRadiusRequestedByShade() {
        return this.blurRadiusRequestedByShade;
    }

    public final StateFlow getBlurScaleRequestedByShade() {
        return this.blurScaleRequestedByShade;
    }

    public final StateFlow isBlurCurrentlySupported() {
        return this.isBlurCurrentlySupported;
    }

    public final StateFlow isTrackingShadeMotion() {
        return this.isTrackingShadeMotion;
    }

    public final void onBlurApplied(int i) {
        Consumer<Integer> blurAppliedListener = this.repository.getBlurAppliedListener();
        if (blurAppliedListener != null) {
            blurAppliedListener.accept(Integer.valueOf(i));
        }
    }

    public final void registerBlurAppliedListener(Consumer<Integer> consumer) {
        this.repository.setBlurAppliedListener(consumer);
    }

    public final void registerShadeBlurChangedListener(Function1 function1) {
        this.shadeBlurChangedListener = function1;
    }

    public final boolean requestBlurForShade(float f, int i) {
        if (((Boolean) this.isPrimaryBouncerVisible.getValue()).booleanValue() || ((Boolean) this.communalInteractor.isCommunalBlurring().getValue()).booleanValue()) {
            return false;
        }
        this.repository.getBlurRequestedByShade().setValue(Float.valueOf(i));
        this.repository.getScaleRequestedByShade().setValue(Float.valueOf(f));
        return true;
    }

    public final void setTrackingShadeMotion(boolean z) {
        this.repository.getTrackingShadeMotion().setValue(Boolean.valueOf(z));
    }
}
