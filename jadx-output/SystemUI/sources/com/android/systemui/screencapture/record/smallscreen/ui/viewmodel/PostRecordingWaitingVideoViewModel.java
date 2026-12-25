package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.net.Uri;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordingWaitingVideoViewModel extends HydratedActivatable implements PostRecordingVideoViewModel {
    public final int notificationId;
    private final State recording$delegate;
    private final Uri videoUri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PostRecordingWaitingVideoViewModel create(Uri uri, int i);
    }

    public PostRecordingWaitingVideoViewModel(Uri uri, int i, ScreenRecordingServiceInteractor screenRecordingServiceInteractor) {
        super(3, null, false);
        this.videoUri = uri;
        this.notificationId = i;
        Flow screenRecordings = screenRecordingServiceInteractor.getScreenRecordings();
        PostRecordingWaitingVideoViewModel$special$$inlined$filter$1 postRecordingWaitingVideoViewModel$special$$inlined$filter$1 = new PostRecordingWaitingVideoViewModel$special$$inlined$filter$1();
        postRecordingWaitingVideoViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = screenRecordings;
        postRecordingWaitingVideoViewModel$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.recording$delegate = hydratedStateOf(postRecordingWaitingVideoViewModel$special$$inlined$filter$1, "PostRecordingWaitingVideoViewModel#recording", new ScreenRecording.Saving(uri, getNotificationId()));
    }

    @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingVideoViewModel
    public int getNotificationId() {
        return this.notificationId;
    }

    @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingVideoViewModel
    public ScreenRecording getRecording() {
        return (ScreenRecording) this.recording$delegate.getValue();
    }
}
