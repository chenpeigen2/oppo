package com.android.systemui.statusbar.chips.screenrecord.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository;
import com.android.systemui.screenrecord.data.repository.ScreenRecordRepository;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordChipInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad(ScreenRecordChipViewModel.KEY);
    private final CoroutineContext backgroundContext;
    private final LogBuffer logger;
    private final MediaProjectionRepository mediaProjectionRepository;
    private final CoroutineScope scope;
    private final ScreenRecordRepository screenRecordRepository;
    private final StateFlow screenRecordState;
    private final Flow shouldAssumeIsRecording;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$stopRecording$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenRecordChipInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenRecordChipInteractor.this.screenRecordRepository.stopRecording(4);
            return Unit.INSTANCE;
        }
    }

    public ScreenRecordChipInteractor(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ScreenRecordRepository screenRecordRepository, MediaProjectionRepository mediaProjectionRepository, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.backgroundContext = coroutineContext;
        this.screenRecordRepository = screenRecordRepository;
        this.mediaProjectionRepository = mediaProjectionRepository;
        this.logger = logBuffer;
        Flow flowTransformLatest = FlowKt.transformLatest(screenRecordRepository.getScreenRecordState(), new ScreenRecordChipInteractor$shouldAssumeIsRecording$1(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowTransformLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
        this.shouldAssumeIsRecording = stateFlowStateIn;
        this.screenRecordState = FlowKt.stateIn(FlowKt.combine(screenRecordRepository.getScreenRecordState(), mediaProjectionRepository.getMediaProjectionState(), stateFlowStateIn, new ScreenRecordChipInteractor$screenRecordState$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ScreenRecordChipModel.DoingNothing.INSTANCE);
    }

    public final StateFlow getScreenRecordState() {
        return this.screenRecordState;
    }

    public final void stopRecording() {
        BuildersKt.launch$default(this.scope, this.backgroundContext, null, new AnonymousClass1(null), 2);
    }
}
