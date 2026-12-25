package com.android.systemui.volume.dialog.domain.interactor;

import android.annotation.SuppressLint;
import com.android.systemui.accessibility.data.repository.AccessibilityRepository;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.volume.dialog.data.VolumeDialogVisibilityRepository;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import com.android.systemui.volume.dialog.utils.VolumeTracer;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogVisibilityInteractor {
    private final AccessibilityRepository accessibilityRepository;
    private final VolumeDialogController controller;
    public final long defaultTimeout;
    private final Flow dialogVisibility;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow mutableDismissDialogEvents;
    private final VolumeDialogVisibilityRepository repository;
    private final SecureSettingsRepository secureSettingsRepository;
    private final ShadeInteractor shadeInteractor;
    private final VolumeDialogStateInteractor stateInteractor;
    private final VolumeTracer tracer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogVisibilityInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        
            if (kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L38
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2b
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor r6 = com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.this
                r5.label = r3
                java.lang.Object r6 = com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.m6903access$computeTimeout5sfh64U(r6, r5)
                if (r6 != r0) goto L2b
                goto L37
            L2b:
                kotlin.time.Duration r6 = (kotlin.time.Duration) r6
                long r3 = r6.rawValue
                r5.label = r2
                java.lang.Object r5 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r3, r5)
                if (r5 != r0) goto L38
            L37:
                return r0
            L38:
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$DismissRequested r5 = new com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$DismissRequested
                r6 = 3
                r5.<init>(r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = VolumeDialogVisibilityInteractor.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VolumeDialogVisibilityModel volumeDialogVisibilityModel = (VolumeDialogVisibilityModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor = VolumeDialogVisibilityInteractor.this;
            VolumeDialogVisibilityInteractor$3$$ExternalSyntheticLambda0 volumeDialogVisibilityInteractor$3$$ExternalSyntheticLambda0 = new VolumeDialogVisibilityInteractor$3$$ExternalSyntheticLambda0();
            volumeDialogVisibilityInteractor$3$$ExternalSyntheticLambda0.f$0 = volumeDialogVisibilityModel;
            VarHandle.storeStoreFence();
            volumeDialogVisibilityInteractor.updateVisibility(volumeDialogVisibilityInteractor$3$$ExternalSyntheticLambda0);
            if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Visible) {
                VolumeDialogVisibilityInteractor.this.resetDismissTimeout();
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$t4X-eplLndefDN9c9STV9SBB-nw, reason: not valid java name */
    public static VolumeDialogVisibilityModel m6902$r8$lambda$t4XeplLndefDN9c9STV9SBBnw(Function1 function1, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, VolumeDialogVisibilityModel volumeDialogVisibilityModel) {
        VolumeDialogVisibilityModel volumeDialogVisibilityModel2 = (VolumeDialogVisibilityModel) function1.invoke(volumeDialogVisibilityModel);
        if (volumeDialogVisibilityModel.getClass() == volumeDialogVisibilityModel2.getClass()) {
            return volumeDialogVisibilityModel;
        }
        volumeDialogVisibilityInteractor.tracer.traceVisibilityStart(volumeDialogVisibilityModel2);
        return volumeDialogVisibilityModel2;
    }

    public VolumeDialogVisibilityInteractor(CoroutineScope coroutineScope, VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, VolumeDialogStateInteractor volumeDialogStateInteractor, VolumeTracer volumeTracer, VolumeDialogVisibilityRepository volumeDialogVisibilityRepository, AccessibilityRepository accessibilityRepository, VolumeDialogController volumeDialogController, SecureSettingsRepository secureSettingsRepository, ShadeInteractor shadeInteractor, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.stateInteractor = volumeDialogStateInteractor;
        this.tracer = volumeTracer;
        this.repository = volumeDialogVisibilityRepository;
        this.accessibilityRepository = accessibilityRepository;
        this.controller = volumeDialogController;
        this.secureSettingsRepository = secureSettingsRepository;
        this.shadeInteractor = shadeInteractor;
        Duration.Companion companion = Duration.Companion;
        this.defaultTimeout = DurationKt.toDuration(3, DurationUnit.SECONDS);
        expandedAudioTileDetailsFeatureInteractor.getClass();
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
        this.mutableDismissDialogEvents = mutableSharedFlowMutableSharedFlow$default;
        this.dialogVisibility = FlowKt.stateIn(FlowKt.onEach(volumeDialogVisibilityRepository.getDialogVisibility(), new VolumeDialogVisibilityInteractor$dialogVisibility$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), VolumeDialogVisibilityModel.Invisible.Companion);
        Flow flowMerge = FlowKt.merge(FlowKt.mapLatest(mutableSharedFlowMutableSharedFlow$default, new AnonymousClass1(null)), volumeDialogCallbacksInteractor.getEvent());
        VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1 volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1 = new VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1();
        volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowMerge;
        volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(volumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1, new AnonymousClass3(null)), coroutineScope);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* renamed from: access$computeTimeout-5sfh64U, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6903access$computeTimeout5sfh64U(com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1 r0 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1 r0 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$computeTimeout$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L31
            long r0 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L75
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L57
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.time.Duration$Companion r8 = kotlin.time.Duration.Companion
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r8 = r7.secureSettingsRepository
            long r5 = r7.defaultTimeout
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            int r2 = kotlin.time.Duration.m11102toIntimpl(r5, r2)
            r0.label = r4
            java.lang.String r4 = "volume_dialog_dismiss_timeout"
            java.lang.Object r8 = r8.getInt(r4, r2, r0)
            if (r8 != r1) goto L57
            goto L73
        L57:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            long r4 = kotlin.time.DurationKt.toDuration(r8, r2)
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor r8 = r7.stateInteractor
            kotlinx.coroutines.flow.Flow r8 = r8.getVolumeDialogState()
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r8, r0)
            if (r8 != r1) goto L74
        L73:
            return r1
        L74:
            r0 = r4
        L75:
            com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r8
            boolean r2 = r8.isHovering
            r3 = 4
            if (r2 == 0) goto L85
            com.android.systemui.accessibility.data.repository.AccessibilityRepository r7 = r7.accessibilityRepository
            com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl r7 = (com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl) r7
            long r7 = r7.m5435getRecommendedTimeoutUqaQ4Hc(r3, r0)
            goto L9d
        L85:
            com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel r8 = r8.isShowingSafetyWarning()
            boolean r8 = r8 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel.Visible
            com.android.systemui.accessibility.data.repository.AccessibilityRepository r7 = r7.accessibilityRepository
            if (r8 == 0) goto L97
            r8 = 6
            com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl r7 = (com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl) r7
            long r7 = r7.m5435getRecommendedTimeoutUqaQ4Hc(r8, r0)
            goto L9d
        L97:
            com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl r7 = (com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl) r7
            long r7 = r7.m5435getRecommendedTimeoutUqaQ4Hc(r3, r0)
        L9d:
            kotlin.time.Duration r7 = kotlin.time.Duration.m11079boximpl(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor.m6903access$computeTimeout5sfh64U(com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void dismissDialog(int i) {
        VolumeDialogVisibilityInteractor$$ExternalSyntheticLambda0 volumeDialogVisibilityInteractor$$ExternalSyntheticLambda0 = new VolumeDialogVisibilityInteractor$$ExternalSyntheticLambda0();
        volumeDialogVisibilityInteractor$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        updateVisibility(volumeDialogVisibilityInteractor$$ExternalSyntheticLambda0);
    }

    public final Flow getDialogVisibility() {
        return this.dialogVisibility;
    }

    public final void resetDismissTimeout() {
        this.controller.userActivity();
        this.mutableDismissDialogEvents.tryEmit(Unit.INSTANCE);
    }

    public final void updateVisibility(Function1 function1) {
        VolumeDialogVisibilityRepository volumeDialogVisibilityRepository = this.repository;
        VolumeDialogVisibilityInteractor$$ExternalSyntheticLambda1 volumeDialogVisibilityInteractor$$ExternalSyntheticLambda1 = new VolumeDialogVisibilityInteractor$$ExternalSyntheticLambda1();
        volumeDialogVisibilityInteractor$$ExternalSyntheticLambda1.f$0 = function1;
        volumeDialogVisibilityInteractor$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        volumeDialogVisibilityRepository.updateVisibility(volumeDialogVisibilityInteractor$$ExternalSyntheticLambda1);
    }
}
