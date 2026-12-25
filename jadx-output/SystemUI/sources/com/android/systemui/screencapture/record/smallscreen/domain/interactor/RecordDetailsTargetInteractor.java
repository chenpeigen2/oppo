package com.android.systemui.screencapture.record.smallscreen.domain.interactor;

import android.view.Display;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureMarkupInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraSurfaceInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordParametersInteractor;
import com.android.systemui.screencapture.record.smallscreen.data.repository.RecordDetailsTargetRepository;
import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel;
import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModel;
import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModelKt;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsTargetInteractor {
    private final ScreenRecordCameraSurfaceInteractor cameraInteractor;
    private final StateFlow canChangeTarget;
    private final CoroutineScope coroutineScope;
    private final Display display;
    private final StateFlow items;
    private final ScreenCaptureMarkupInteractor markupInteractor;
    private final StateFlow model;
    private final ScreenCaptureRecordParametersInteractor parametersInteractor;
    private final StateFlow recentTasks;
    private final RecordDetailsTargetRepository recordDetailsTargetRepository;
    private final ScreenCaptureLabelInteractor screenCaptureLabelInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = RecordDetailsTargetInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SmallScreenRecordTargetsModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SmallScreenRecordTargetsModel smallScreenRecordTargetsModel = (SmallScreenRecordTargetsModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            RecordDetailsTargetModel currentTargetModel = SmallScreenRecordTargetsModelKt.getCurrentTargetModel(smallScreenRecordTargetsModel);
            if (!currentTargetModel.getCanUseCamera()) {
                RecordDetailsTargetInteractor.this.parametersInteractor.setShouldShowFrontCamera(false);
                RecordDetailsTargetInteractor.this.cameraInteractor.stopStream();
            }
            if (!currentTargetModel.getCanUseMarkup()) {
                RecordDetailsTargetInteractor.this.markupInteractor.setEnabled(false);
            }
            return Unit.INSTANCE;
        }
    }

    public RecordDetailsTargetInteractor(Display display, CoroutineScope coroutineScope, RecordDetailsTargetRepository recordDetailsTargetRepository, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureRecentTaskInteractor screenCaptureRecentTaskInteractor, ScreenCaptureLabelInteractor screenCaptureLabelInteractor, ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor, ScreenRecordCameraSurfaceInteractor screenRecordCameraSurfaceInteractor, ScreenCaptureMarkupInteractor screenCaptureMarkupInteractor, DisplayRepository displayRepository) {
        this.display = display;
        this.coroutineScope = coroutineScope;
        this.recordDetailsTargetRepository = recordDetailsTargetRepository;
        this.screenCaptureLabelInteractor = screenCaptureLabelInteractor;
        this.parametersInteractor = screenCaptureRecordParametersInteractor;
        this.cameraInteractor = screenRecordCameraSurfaceInteractor;
        this.markupInteractor = screenCaptureMarkupInteractor;
        Flow recentTasks = screenCaptureRecentTaskInteractor.getRecentTasks();
        RecordDetailsTargetInteractor$special$$inlined$map$1 recordDetailsTargetInteractor$special$$inlined$map$1 = new RecordDetailsTargetInteractor$special$$inlined$map$1(0);
        recordDetailsTargetInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = recentTasks;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateInTraced = FlowExtKt.stateInTraced(recordDetailsTargetInteractor$special$$inlined$map$1, "RecordDetailsTargetInteractor#recentTasks", coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
        this.recentTasks = stateFlowStateInTraced;
        StateFlow displays = displayRepository.getDisplays();
        RecordDetailsTargetInteractor$special$$inlined$map$2 recordDetailsTargetInteractor$special$$inlined$map$2 = new RecordDetailsTargetInteractor$special$$inlined$map$2();
        recordDetailsTargetInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = displays;
        recordDetailsTargetInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateInTraced2 = FlowExtKt.stateInTraced(FlowKt.combine(recordDetailsTargetInteractor$special$$inlined$map$2, stateFlowStateInTraced, recordDetailsTargetRepository.getCurrentlySelectedTask(), new RecordDetailsTargetInteractor$items$2(this, null)), "RecordDetailsTargetInteractor#items", coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsJVMKt.listOf(new RecordDetailsTargetModel.EntireScreen(display, new Text.Resource(R.string.screen_record_entire_screen))));
        this.items = stateFlowStateInTraced2;
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        RecordDetailsTargetInteractor$special$$inlined$map$1 recordDetailsTargetInteractor$special$$inlined$map$12 = new RecordDetailsTargetInteractor$special$$inlined$map$1(1);
        recordDetailsTargetInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = status;
        VarHandle.storeStoreFence();
        this.canChangeTarget = FlowExtKt.stateInTraced(recordDetailsTargetInteractor$special$$inlined$map$12, "RecordDetailsTargetInteractor#canChangeTarget", coroutineScope, companion.getEagerly(), Boolean.valueOf(((ScreenRecordingStatus) screenRecordingServiceInteractor.getStatus().getValue()) instanceof ScreenRecordingStatus.Stopped));
        StateFlow stateFlowStateInTraced3 = FlowExtKt.stateInTraced(FlowKt.combine(stateFlowStateInTraced2, recordDetailsTargetRepository.getSelectedIndex(), new RecordDetailsTargetInteractor$model$1(3, null)), "RecordDetailsTargetInteractor#model", coroutineScope, companion.getEagerly(), new SmallScreenRecordTargetsModel((List) stateFlowStateInTraced2.getValue(), 0));
        this.model = stateFlowStateInTraced3;
        FlowKt.launchIn(FlowKt.onEach(stateFlowStateInTraced3, new AnonymousClass1(null)), coroutineScope);
    }

    public final StateFlow getCanChangeTarget() {
        return this.canChangeTarget;
    }

    public final StateFlow getModel() {
        return this.model;
    }

    public final StateFlow getRecentTasks() {
        return this.recentTasks;
    }

    public final void selectItem(int i) {
        this.recordDetailsTargetRepository.selectIndex(i);
    }

    public final void selectTask(ScreenCaptureRecentTask screenCaptureRecentTask) {
        this.recordDetailsTargetRepository.selectTask(screenCaptureRecentTask);
    }
}
