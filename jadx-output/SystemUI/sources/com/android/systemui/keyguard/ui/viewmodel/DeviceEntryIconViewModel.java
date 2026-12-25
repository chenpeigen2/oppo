package com.android.systemui.keyguard.ui.viewmodel;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntrySourceInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.BurnInInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryIconViewModel {
    public static final Companion Companion = new Companion();
    private final Flow accessibilityDelegateHint;
    private final Flow alphaMultiplierFromShadeExpansion;
    private final Flow animatedBurnInOffsets;
    private final Flow burnInOffsets;
    private final Flow deviceDidNotEnterFromDeviceEntryIcon;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceEntrySourceInteractor deviceEntrySourceInteractor;
    private final DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor;
    private final Flow deviceEntryViewAlpha;
    private final Flow dozeAmount;
    private final Flow iconType;
    private final Flow isInteractive;
    private final Flow isLongPressEnabled;
    private final StateFlow isUdfpsSupported;
    private final Flow isUnlocked;
    private final Flow isVisible;
    private final KeyguardInteractor keyguardInteractor;
    private final Lazy keyguardViewController;
    private final Flow nonAnimatedBurnInOffsets;
    private final Flow qsProgress;
    private final Lazy sceneInteractor;
    private final CoroutineScope scope;
    private final Flow shadeExpansion;
    private final Flow showDeviceEntryIcon;
    private final Flow showingAlternateBouncer;
    private final Flow transitionAlpha;
    private final Flow transitioningToDozing;
    private final StateFlow udfpsLocation;
    private final StateFlow useBackgroundProtection;
    private final IntEvaluator intEvaluator = new IntEvaluator();
    private final FloatEvaluator floatEvaluator = new FloatEvaluator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceEntryIconViewModel(Set<DeviceEntryIconTransition> set, BurnInInteractor burnInInteractor, ShadeInteractor shadeInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, Lazy lazy, DeviceEntryInteractor deviceEntryInteractor, DeviceEntrySourceInteractor deviceEntrySourceInteractor, AccessibilityInteractor accessibilityInteractor, CoroutineScope coroutineScope, Lazy lazy2) {
        this.deviceEntryUdfpsInteractor = deviceEntryUdfpsInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardViewController = lazy;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.deviceEntrySourceInteractor = deviceEntrySourceInteractor;
        this.scope = coroutineScope;
        this.sceneInteractor = lazy2;
        this.isUdfpsSupported = deviceEntryUdfpsInteractor.isUdfpsSupported();
        this.udfpsLocation = FlowKt.stateIn(deviceEntryUdfpsInteractor.getUdfpsLocation(), coroutineScope, SharingStarted.Companion.getEagerly(), null);
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        int i = 0;
        DeviceEntryIconViewModel$special$$inlined$map$1 deviceEntryIconViewModel$special$$inlined$map$1 = new DeviceEntryIconViewModel$special$$inlined$map$1(i);
        deviceEntryIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        this.showingAlternateBouncer = deviceEntryIconViewModel$special$$inlined$map$1;
        int i2 = 2;
        this.qsProgress = FlowKt.onStart(shadeInteractor.getQsExpansion(), new DeviceEntryIconViewModel$qsProgress$1(2, null));
        this.shadeExpansion = FlowKt.onStart(shadeInteractor.getShadeExpansion(), new DeviceEntryIconViewModel$shadeExpansion$1(2, null));
        Set<DeviceEntryIconTransition> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((DeviceEntryIconTransition) it.next()).getDeviceEntryParentViewAlpha());
        }
        Flow flowMerge = FlowKt.merge(arrayList);
        CoroutineScope coroutineScope2 = this.scope;
        SharingStarted.Companion companion = SharingStarted.Companion;
        Flow flowOnStart = FlowKt.onStart(FlowKt.shareIn(flowMerge, coroutineScope2, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0), new DeviceEntryIconViewModel$transitionAlpha$2(this, keyguardTransitionInteractor, null));
        this.transitionAlpha = flowOnStart;
        Flow flowOnStart2 = FlowKt.onStart(FlowKt.combine(this.showingAlternateBouncer, this.shadeExpansion, this.qsProgress, new DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1(4, null)), new DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$2(2, null));
        this.alphaMultiplierFromShadeExpansion = flowOnStart2;
        Flow flowCombine = FlowKt.combine(burnInInteractor.getDeviceEntryIconXOffset(), burnInInteractor.getDeviceEntryIconYOffset(), burnInInteractor.getUdfpsProgress(), new DeviceEntryIconViewModel$nonAnimatedBurnInOffsets$1(4, null));
        this.nonAnimatedBurnInOffsets = flowCombine;
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.AOD);
        this.dozeAmount = flowTransitionValue;
        this.animatedBurnInOffsets = FlowKt.combine(flowCombine, flowTransitionValue, new DeviceEntryIconViewModel$animatedBurnInOffsets$1(this, null));
        this.showDeviceEntryIcon = FlowKt.transformLatest(this.deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1(keyguardTransitionInteractor, null));
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.combine(flowOnStart, flowOnStart2, new DeviceEntryIconViewModel$deviceEntryViewAlpha$2(3, null)), this.scope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Float.valueOf(0.0f));
        this.deviceEntryViewAlpha = stateFlowStateIn;
        this.useBackgroundProtection = this.isUdfpsSupported;
        this.burnInOffsets = FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$2(null, keyguardTransitionInteractor, this, shadeInteractor)));
        Flow flowTransformLatest = FlowKt.transformLatest(this.keyguardInteractor.getHasTrust(), new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$3(3, null));
        this.isUnlocked = flowTransformLatest;
        Flow flowCombine2 = FlowKt.combine(this.deviceEntryUdfpsInteractor.isListeningForUdfps(), flowTransformLatest, new DeviceEntryIconViewModel$iconType$1(3, null));
        this.iconType = flowCombine2;
        int i3 = 1;
        DeviceEntryIconViewModel$special$$inlined$map$1 deviceEntryIconViewModel$special$$inlined$map$12 = new DeviceEntryIconViewModel$special$$inlined$map$1(i3);
        deviceEntryIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isVisible = FlowKt.distinctUntilChanged(deviceEntryIconViewModel$special$$inlined$map$12);
        Flow flowCombine3 = FlowKt.combine(flowCombine2, this.isUdfpsSupported, new DeviceEntryIconViewModel$isInteractive$1(3, null));
        this.isInteractive = flowCombine3;
        this.accessibilityDelegateHint = FlowKt.transformLatest(accessibilityInteractor.isEnabled(), new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$4(this, null));
        this.isLongPressEnabled = flowCombine3;
        StateFlow startedKeyguardTransitionStep2 = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        DeviceEntryIconViewModel$special$$inlined$map$1 deviceEntryIconViewModel$special$$inlined$map$13 = new DeviceEntryIconViewModel$special$$inlined$map$1(i2);
        deviceEntryIconViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = startedKeyguardTransitionStep2;
        VarHandle.storeStoreFence();
        this.transitioningToDozing = deviceEntryIconViewModel$special$$inlined$map$13;
        MutableSharedFlow attemptEnterDeviceFromDeviceEntryIcon = this.deviceEntrySourceInteractor.getAttemptEnterDeviceFromDeviceEntryIcon();
        DeviceEntryIconViewModel$special$$inlined$map$6 deviceEntryIconViewModel$special$$inlined$map$6 = new DeviceEntryIconViewModel$special$$inlined$map$6();
        deviceEntryIconViewModel$special$$inlined$map$6.$this_unsafeTransform$inlined = attemptEnterDeviceFromDeviceEntryIcon;
        deviceEntryIconViewModel$special$$inlined$map$6.this$0 = this;
        VarHandle.storeStoreFence();
        DeviceEntryIconViewModel$special$$inlined$map$7 deviceEntryIconViewModel$special$$inlined$map$7 = new DeviceEntryIconViewModel$special$$inlined$map$7(i3);
        deviceEntryIconViewModel$special$$inlined$map$7.$this_unsafeTransform$inlined = deviceEntryIconViewModel$special$$inlined$map$6;
        VarHandle.storeStoreFence();
        DeviceEntryIconViewModel$special$$inlined$map$7 deviceEntryIconViewModel$special$$inlined$map$72 = new DeviceEntryIconViewModel$special$$inlined$map$7(i);
        deviceEntryIconViewModel$special$$inlined$map$72.$this_unsafeTransform$inlined = deviceEntryIconViewModel$special$$inlined$map$7;
        VarHandle.storeStoreFence();
        this.deviceDidNotEnterFromDeviceEntryIcon = deviceEntryIconViewModel$special$$inlined$map$72;
    }

    public final Flow getAccessibilityDelegateHint() {
        return this.accessibilityDelegateHint;
    }

    public final Flow getBurnInOffsets() {
        return this.burnInOffsets;
    }

    public final Flow getDeviceDidNotEnterFromDeviceEntryIcon() {
        return this.deviceDidNotEnterFromDeviceEntryIcon;
    }

    public final Flow getDeviceEntryViewAlpha() {
        return this.deviceEntryViewAlpha;
    }

    public final Flow getIconType() {
        return this.iconType;
    }

    public final float getScaleFactor() {
        return this.deviceEntryUdfpsInteractor.getScaleFactor();
    }

    public final Flow getTransitioningToDozing() {
        return this.transitioningToDozing;
    }

    public final StateFlow getUdfpsLocation() {
        return this.udfpsLocation;
    }

    public final StateFlow getUseBackgroundProtection() {
        return this.useBackgroundProtection;
    }

    public final Flow isLongPressEnabled() {
        return this.isLongPressEnabled;
    }

    public final StateFlow isUdfpsSupported() {
        return this.isUdfpsSupported;
    }

    public final Flow isVisible() {
        return this.isVisible;
    }

    public final Object onUserInteraction(Continuation continuation) {
        ((StatusBarKeyguardViewManager) ((KeyguardViewController) this.keyguardViewController.get())).showPrimaryBouncer("DeviceEntryIconViewModel#onUserInteraction", true);
        Object objAttemptEnterDeviceFromDeviceEntryIcon = this.deviceEntrySourceInteractor.attemptEnterDeviceFromDeviceEntryIcon(continuation);
        return objAttemptEnterDeviceFromDeviceEntryIcon == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAttemptEnterDeviceFromDeviceEntryIcon : Unit.INSTANCE;
    }
}
