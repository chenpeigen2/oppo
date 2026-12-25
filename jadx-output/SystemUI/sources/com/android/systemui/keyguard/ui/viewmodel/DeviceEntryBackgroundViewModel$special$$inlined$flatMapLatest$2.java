package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ AlternateBouncerToAodTransitionViewModel $alternateBouncerToAodTransitionViewModel$inlined;
    final /* synthetic */ AlternateBouncerToDozingTransitionViewModel $alternateBouncerToDozingTransitionViewModel$inlined;
    final /* synthetic */ AodToLockscreenTransitionViewModel $aodToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ DozingToLockscreenTransitionViewModel $dozingToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ DreamingToAodTransitionViewModel $dreamingToAodTransitionViewModel$inlined;
    final /* synthetic */ DreamingToLockscreenTransitionViewModel $dreamingToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ GlanceableHubToAodTransitionViewModel $glanceableHubToAodTransitionViewModel$inlined;
    final /* synthetic */ GlanceableHubToLockscreenTransitionViewModel $glanceableHubToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ GoneToAodTransitionViewModel $goneToAodTransitionViewModel$inlined;
    final /* synthetic */ GoneToDozingTransitionViewModel $goneToDozingTransitionViewModel$inlined;
    final /* synthetic */ GoneToLockscreenTransitionViewModel $goneToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ KeyguardTransitionInteractor $keyguardTransitionInteractor$inlined;
    final /* synthetic */ LockscreenToAodTransitionViewModel $lockscreenToAodTransitionViewModel$inlined;
    final /* synthetic */ LockscreenToDozingTransitionViewModel $lockscreenToDozingTransitionViewModel$inlined;
    final /* synthetic */ OccludedToAodTransitionViewModel $occludedToAodTransitionViewModel$inlined;
    final /* synthetic */ OccludedToDozingTransitionViewModel $occludedToDozingTransitionViewModel$inlined;
    final /* synthetic */ OccludedToLockscreenTransitionViewModel $occludedToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ OffToLockscreenTransitionViewModel $offToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ PrimaryBouncerToAodTransitionViewModel $primaryBouncerToAodTransitionViewModel$inlined;
    final /* synthetic */ PrimaryBouncerToDozingTransitionViewModel $primaryBouncerToDozingTransitionViewModel$inlined;
    final /* synthetic */ PrimaryBouncerToLockscreenTransitionViewModel $primaryBouncerToLockscreenTransitionViewModel$inlined;
    final /* synthetic */ ToAodEndStateTransitionViewModel $toAodEndStateTransitionViewModel$inlined;
    final /* synthetic */ ToDozingEndStateTransitionViewModel $toDozingEndStateTransitionViewModel$inlined;
    final /* synthetic */ ToLockscreenEndStateTransitionViewModel $toLockscreenEndStateTransitionViewModel$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryBackgroundViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2(Continuation continuation, AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel, AlternateBouncerToDozingTransitionViewModel alternateBouncerToDozingTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DreamingToAodTransitionViewModel dreamingToAodTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GoneToAodTransitionViewModel goneToAodTransitionViewModel, GoneToDozingTransitionViewModel goneToDozingTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToAodTransitionViewModel primaryBouncerToAodTransitionViewModel, PrimaryBouncerToDozingTransitionViewModel primaryBouncerToDozingTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel, ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel, DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        super(3, continuation);
        this.$alternateBouncerToAodTransitionViewModel$inlined = alternateBouncerToAodTransitionViewModel;
        this.$alternateBouncerToDozingTransitionViewModel$inlined = alternateBouncerToDozingTransitionViewModel;
        this.$aodToLockscreenTransitionViewModel$inlined = aodToLockscreenTransitionViewModel;
        this.$dozingToLockscreenTransitionViewModel$inlined = dozingToLockscreenTransitionViewModel;
        this.$dreamingToAodTransitionViewModel$inlined = dreamingToAodTransitionViewModel;
        this.$dreamingToLockscreenTransitionViewModel$inlined = dreamingToLockscreenTransitionViewModel;
        this.$goneToAodTransitionViewModel$inlined = goneToAodTransitionViewModel;
        this.$goneToDozingTransitionViewModel$inlined = goneToDozingTransitionViewModel;
        this.$goneToLockscreenTransitionViewModel$inlined = goneToLockscreenTransitionViewModel;
        this.$lockscreenToAodTransitionViewModel$inlined = lockscreenToAodTransitionViewModel;
        this.$occludedToAodTransitionViewModel$inlined = occludedToAodTransitionViewModel;
        this.$occludedToDozingTransitionViewModel$inlined = occludedToDozingTransitionViewModel;
        this.$occludedToLockscreenTransitionViewModel$inlined = occludedToLockscreenTransitionViewModel;
        this.$offToLockscreenTransitionViewModel$inlined = offToLockscreenTransitionViewModel;
        this.$primaryBouncerToAodTransitionViewModel$inlined = primaryBouncerToAodTransitionViewModel;
        this.$primaryBouncerToDozingTransitionViewModel$inlined = primaryBouncerToDozingTransitionViewModel;
        this.$primaryBouncerToLockscreenTransitionViewModel$inlined = primaryBouncerToLockscreenTransitionViewModel;
        this.$lockscreenToDozingTransitionViewModel$inlined = lockscreenToDozingTransitionViewModel;
        this.$glanceableHubToAodTransitionViewModel$inlined = glanceableHubToAodTransitionViewModel;
        this.$glanceableHubToLockscreenTransitionViewModel$inlined = glanceableHubToLockscreenTransitionViewModel;
        this.$toLockscreenEndStateTransitionViewModel$inlined = toLockscreenEndStateTransitionViewModel;
        this.$toAodEndStateTransitionViewModel$inlined = toAodEndStateTransitionViewModel;
        this.$toDozingEndStateTransitionViewModel$inlined = toDozingEndStateTransitionViewModel;
        this.this$0 = deviceEntryBackgroundViewModel;
        this.$keyguardTransitionInteractor$inlined = keyguardTransitionInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2 deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2 = new DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2((Continuation) obj3, this.$alternateBouncerToAodTransitionViewModel$inlined, this.$alternateBouncerToDozingTransitionViewModel$inlined, this.$aodToLockscreenTransitionViewModel$inlined, this.$dozingToLockscreenTransitionViewModel$inlined, this.$dreamingToAodTransitionViewModel$inlined, this.$dreamingToLockscreenTransitionViewModel$inlined, this.$goneToAodTransitionViewModel$inlined, this.$goneToDozingTransitionViewModel$inlined, this.$goneToLockscreenTransitionViewModel$inlined, this.$lockscreenToAodTransitionViewModel$inlined, this.$occludedToAodTransitionViewModel$inlined, this.$occludedToDozingTransitionViewModel$inlined, this.$occludedToLockscreenTransitionViewModel$inlined, this.$offToLockscreenTransitionViewModel$inlined, this.$primaryBouncerToAodTransitionViewModel$inlined, this.$primaryBouncerToDozingTransitionViewModel$inlined, this.$primaryBouncerToLockscreenTransitionViewModel$inlined, this.$lockscreenToDozingTransitionViewModel$inlined, this.$glanceableHubToAodTransitionViewModel$inlined, this.$glanceableHubToLockscreenTransitionViewModel$inlined, this.$toLockscreenEndStateTransitionViewModel$inlined, this.$toAodEndStateTransitionViewModel$inlined, this.$toDozingEndStateTransitionViewModel$inlined, this.this$0, this.$keyguardTransitionInteractor$inlined);
        deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowOnStart = ((Boolean) obj2).booleanValue() ? FlowKt.onStart(FlowKt.merge(SetsKt__SetsKt.setOf((Object[]) new Flow[]{this.$alternateBouncerToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$alternateBouncerToDozingTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$aodToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$dozingToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$dreamingToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$dreamingToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$goneToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$goneToDozingTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$goneToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$lockscreenToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$occludedToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$occludedToDozingTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$occludedToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$offToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$primaryBouncerToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$primaryBouncerToDozingTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$primaryBouncerToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$lockscreenToDozingTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$glanceableHubToAodTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$glanceableHubToLockscreenTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$toLockscreenEndStateTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$toAodEndStateTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha(), this.$toDozingEndStateTransitionViewModel$inlined.getDeviceEntryBackgroundViewAlpha()})), new DeviceEntryBackgroundViewModel$alpha$1$1(this.this$0, this.$keyguardTransitionInteractor$inlined, null)) : FlowKt.flowOf(Boxing.boxFloat(0.0f));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnStart, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
