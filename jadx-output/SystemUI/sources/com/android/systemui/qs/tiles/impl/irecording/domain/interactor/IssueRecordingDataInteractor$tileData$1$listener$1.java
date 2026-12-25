package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import com.android.systemui.qs.tiles.impl.irecording.data.model.IssueRecordingModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingDataInteractor$tileData$1$listener$1 implements Runnable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ IssueRecordingDataInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z = this.this$0.state.isRecording;
        IssueRecordingModel issueRecordingModel = new IssueRecordingModel();
        issueRecordingModel.isRecording = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(issueRecordingModel);
    }
}
