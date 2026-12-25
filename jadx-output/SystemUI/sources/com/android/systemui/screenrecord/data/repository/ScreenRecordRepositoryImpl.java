package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.ScreenRecordLegacyUxControllerImpl;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordRepositoryImpl implements ScreenRecordRepository {
    private final CoroutineContext bgCoroutineContext;
    private final Flow screenRecordState;
    private final ScreenRecordUxController screenRecordUxController;

    public ScreenRecordRepositoryImpl(CoroutineContext coroutineContext, ScreenRecordUxController screenRecordUxController) {
        this.bgCoroutineContext = coroutineContext;
        this.screenRecordUxController = screenRecordUxController;
        this.screenRecordState = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ScreenRecordRepositoryImpl$screenRecordState$1(this, null)), new ScreenRecordRepositoryImpl$screenRecordState$2(this, null))), coroutineContext);
    }

    public static final ScreenRecordModel access$generateModel(ScreenRecordRepositoryImpl screenRecordRepositoryImpl) {
        return ((ScreenRecordLegacyUxControllerImpl) screenRecordRepositoryImpl.screenRecordUxController).isRecording() ? ScreenRecordModel.Recording.INSTANCE : ((ScreenRecordLegacyUxControllerImpl) screenRecordRepositoryImpl.screenRecordUxController).isStarting() ? new ScreenRecordModel.Starting(0L) : ScreenRecordModel.DoingNothing.INSTANCE;
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordRepository
    public Flow getScreenRecordState() {
        return this.screenRecordState;
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordRepository
    public final void stopRecording(int i) {
        ((ScreenRecordLegacyUxControllerImpl) this.screenRecordUxController).stopRecording(i);
    }
}
