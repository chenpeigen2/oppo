package com.android.systemui.volume.dialog.captions.domain;

import com.android.systemui.accessibility.domain.interactor.CaptioningInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogCaptionsButtonInteractor {
    private final CaptioningInteractor captioningInteractor;
    private final CoroutineScope coroutineScope;
    private final StateFlow isEnabled;
    private final StateFlow isVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.captions.domain.VolumeDialogCaptionsButtonInteractor$onButtonClicked$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogCaptionsButtonInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CaptioningInteractor captioningInteractor = VolumeDialogCaptionsButtonInteractor.this.captioningInteractor;
                boolean z = !((Boolean) VolumeDialogCaptionsButtonInteractor.this.isEnabled().getValue()).booleanValue();
                this.label = 1;
                if (captioningInteractor.setIsSystemAudioCaptioningEnabled(z, this) == coroutine_suspended) {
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

    public VolumeDialogCaptionsButtonInteractor(CoroutineScope coroutineScope, CaptioningInteractor captioningInteractor) {
        this.coroutineScope = coroutineScope;
        this.captioningInteractor = captioningInteractor;
        Flow flowIsSystemAudioCaptioningEnabled = captioningInteractor.isSystemAudioCaptioningEnabled();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isEnabled = FlowKt.stateIn(flowIsSystemAudioCaptioningEnabled, coroutineScope, eagerly, bool);
        this.isVisible = FlowKt.stateIn(captioningInteractor.isSystemAudioCaptioningUiEnabled(), coroutineScope, companion.getEagerly(), bool);
    }

    public final StateFlow isEnabled() {
        return this.isEnabled;
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }

    public final void onButtonClicked() {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3);
    }
}
