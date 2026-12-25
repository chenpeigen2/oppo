package com.android.systemui.volume.dialog.sliders.domain.interactor;

import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderInteractor {
    private final CoroutineContext backgroundContext;
    private final CoroutineScope coroutineScope;
    private final Flow isDisabledByZenMode;
    private final Flow slider;
    private final VolumeDialogSliderType sliderType;
    private final VolumeDialogController volumeDialogController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$setStreamVolume$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userLevel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userLevel = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSliderInteractor.this.new AnonymousClass2(this.$userLevel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogController volumeDialogController = VolumeDialogSliderInteractor.this.volumeDialogController;
            VolumeDialogSliderInteractor volumeDialogSliderInteractor = VolumeDialogSliderInteractor.this;
            volumeDialogController.setStreamVolume(volumeDialogSliderInteractor.sliderType.getAudioStream(), this.$userLevel, true);
            volumeDialogController.setActiveStream(volumeDialogSliderInteractor.sliderType.getAudioStream(), true);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VolumeDialogSliderInteractor(com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r1, kotlin.coroutines.CoroutineContext r2, kotlinx.coroutines.CoroutineScope r3, com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor r4, com.android.systemui.plugins.VolumeDialogController r5, com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor r6) {
        /*
            r0 = this;
            r0.<init>()
            r0.sliderType = r1
            r0.backgroundContext = r2
            r0.coroutineScope = r3
            r0.volumeDialogController = r5
            boolean r2 = r1 instanceof com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType.Stream
            if (r2 == 0) goto L35
            r2 = r1
            com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$Stream r2 = (com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType.Stream) r2
            int r2 = r2.getAudioStream()
            com.android.settingslib.volume.shared.model.AudioStream.m5395constructorimpl(r2)
            boolean r2 = r6.m6862canBeBlockedByZenModetLTdkI8(r2)
            if (r2 == 0) goto L35
            int r1 = r1.getAudioStream()
            com.android.settingslib.volume.shared.model.AudioStream.m5395constructorimpl(r1)
            kotlinx.coroutines.flow.Flow r1 = r6.m6861activeModesBlockingStreamtLTdkI8(r1)
            com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$map$1 r2 = new com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$map$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L3b
        L35:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.flowOf(r1)
        L3b:
            r0.isDisabledByZenMode = r2
            kotlinx.coroutines.flow.Flow r1 = r4.getVolumeDialogState()
            com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1 r2 = new com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r1
            r2.this$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.flow.SharingStarted$Companion r1 = kotlinx.coroutines.flow.SharingStarted.Companion
            kotlinx.coroutines.flow.SharingStarted r1 = r1.getEagerly()
            r4 = 0
            kotlinx.coroutines.flow.StateFlow r1 = kotlinx.coroutines.flow.FlowKt.stateIn(r2, r3, r1, r4)
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r1)
            r0.slider = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor.<init>(com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineScope, com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor, com.android.systemui.plugins.VolumeDialogController, com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor):void");
    }

    public final Flow getSlider() {
        return this.slider;
    }

    public final Flow isDisabledByZenMode() {
        return this.isDisabledByZenMode;
    }

    public final Object setStreamVolume(int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
