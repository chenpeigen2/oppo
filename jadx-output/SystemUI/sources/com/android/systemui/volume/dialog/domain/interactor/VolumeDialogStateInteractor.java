package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.data.repository.VolumeDialogStateRepository;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogStateInteractor {
    private final CoroutineScope coroutineScope;
    private final VolumeDialogController volumeDialogController;
    private final Flow volumeDialogState;
    private final VolumeDialogStateRepository volumeDialogStateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumeDialogStateInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((VolumeDialogEventModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VolumeDialogEventModel volumeDialogEventModel = (VolumeDialogEventModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (volumeDialogEventModel instanceof VolumeDialogEventModel.StateChanged) {
                VolumeDialogStateRepository volumeDialogStateRepository = VolumeDialogStateInteractor.this.volumeDialogStateRepository;
                VolumeDialogStateInteractor volumeDialogStateInteractor = VolumeDialogStateInteractor.this;
                VolumeDialogStateInteractor$1$$ExternalSyntheticLambda0 volumeDialogStateInteractor$1$$ExternalSyntheticLambda0 = new VolumeDialogStateInteractor$1$$ExternalSyntheticLambda0();
                volumeDialogStateInteractor$1$$ExternalSyntheticLambda0.f$0 = volumeDialogStateInteractor;
                volumeDialogStateInteractor$1$$ExternalSyntheticLambda0.f$1 = volumeDialogEventModel;
                VarHandle.storeStoreFence();
                volumeDialogStateRepository.updateState(volumeDialogStateInteractor$1$$ExternalSyntheticLambda0);
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.AccessibilityModeChanged) {
                VolumeDialogStateRepository volumeDialogStateRepository2 = VolumeDialogStateInteractor.this.volumeDialogStateRepository;
                VolumeDialogStateInteractor$$ExternalSyntheticLambda1 volumeDialogStateInteractor$$ExternalSyntheticLambda1 = new VolumeDialogStateInteractor$$ExternalSyntheticLambda1(2);
                volumeDialogStateInteractor$$ExternalSyntheticLambda1.f$0 = volumeDialogEventModel;
                VarHandle.storeStoreFence();
                volumeDialogStateRepository2.updateState(volumeDialogStateInteractor$$ExternalSyntheticLambda1);
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.ShowSafetyWarning) {
                VolumeDialogStateInteractor.this.setSafetyWarning(new VolumeDialogSafetyWarningModel.Visible(((VolumeDialogEventModel.ShowSafetyWarning) volumeDialogEventModel).getFlags()));
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.ShowCsdWarning) {
                VolumeDialogStateInteractor volumeDialogStateInteractor2 = VolumeDialogStateInteractor.this;
                VolumeDialogEventModel.ShowCsdWarning showCsdWarning = (VolumeDialogEventModel.ShowCsdWarning) volumeDialogEventModel;
                int csdWarning = showCsdWarning.getCsdWarning();
                Duration.Companion companion = Duration.Companion;
                volumeDialogStateInteractor2.setCsdWarning(new VolumeDialogCsdWarningModel.Visible(csdWarning, DurationKt.toDuration(showCsdWarning.getDurationMs(), DurationUnit.MILLISECONDS)));
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.SubscribedToEvents) {
                VolumeDialogStateInteractor.this.volumeDialogController.getState();
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogStateInteractor(VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, VolumeDialogController volumeDialogController, VolumeDialogStateRepository volumeDialogStateRepository, CoroutineScope coroutineScope) {
        this.volumeDialogController = volumeDialogController;
        this.volumeDialogStateRepository = volumeDialogStateRepository;
        this.coroutineScope = coroutineScope;
        FlowKt.launchIn(FlowKt.onEach(volumeDialogCallbacksInteractor.getEvent(), new AnonymousClass1(null)), coroutineScope);
        this.volumeDialogState = volumeDialogStateRepository.getState();
    }

    public final Flow getVolumeDialogState() {
        return this.volumeDialogState;
    }

    public final void setCsdWarning(VolumeDialogCsdWarningModel volumeDialogCsdWarningModel) {
        VolumeDialogStateRepository volumeDialogStateRepository = this.volumeDialogStateRepository;
        VolumeDialogStateInteractor$$ExternalSyntheticLambda1 volumeDialogStateInteractor$$ExternalSyntheticLambda1 = new VolumeDialogStateInteractor$$ExternalSyntheticLambda1(1);
        volumeDialogStateInteractor$$ExternalSyntheticLambda1.f$0 = volumeDialogCsdWarningModel;
        VarHandle.storeStoreFence();
        volumeDialogStateRepository.updateState(volumeDialogStateInteractor$$ExternalSyntheticLambda1);
    }

    public final void setHovering(boolean z) {
        VolumeDialogStateRepository volumeDialogStateRepository = this.volumeDialogStateRepository;
        VolumeDialogStateInteractor$$ExternalSyntheticLambda0 volumeDialogStateInteractor$$ExternalSyntheticLambda0 = new VolumeDialogStateInteractor$$ExternalSyntheticLambda0();
        volumeDialogStateInteractor$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        volumeDialogStateRepository.updateState(volumeDialogStateInteractor$$ExternalSyntheticLambda0);
    }

    public final void setSafetyWarning(VolumeDialogSafetyWarningModel volumeDialogSafetyWarningModel) {
        VolumeDialogStateRepository volumeDialogStateRepository = this.volumeDialogStateRepository;
        VolumeDialogStateInteractor$$ExternalSyntheticLambda1 volumeDialogStateInteractor$$ExternalSyntheticLambda1 = new VolumeDialogStateInteractor$$ExternalSyntheticLambda1(0);
        volumeDialogStateInteractor$$ExternalSyntheticLambda1.f$0 = volumeDialogSafetyWarningModel;
        VarHandle.storeStoreFence();
        volumeDialogStateRepository.updateState(volumeDialogStateInteractor$$ExternalSyntheticLambda1);
    }
}
