package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.net.Uri;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordingImmediateVideoViewModel extends HydratedActivatable implements PostRecordingVideoViewModel {
    public final int notificationId;
    private final ScreenRecording.Saved recording;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PostRecordingImmediateVideoViewModel create(Uri uri, int i);
    }

    public PostRecordingImmediateVideoViewModel(Uri uri, int i) {
        super(3, null, false);
        this.notificationId = i;
        this.recording = new ScreenRecording.Saved(uri, null, getNotificationId());
    }

    @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingVideoViewModel
    public int getNotificationId() {
        return this.notificationId;
    }

    @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingVideoViewModel
    public ScreenRecording.Saved getRecording() {
        return this.recording;
    }
}
