package com.android.systemui.screenrecord;

import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class RecordingServiceStrings {
    private final Resources res;

    public RecordingServiceStrings(Resources resources) {
        this.res = resources;
    }

    public String getBackgroundProcessingLabel() {
        return this.res.getString(R.string.screenrecord_background_processing_label);
    }

    public String getNotificationChannelDescription() {
        return this.res.getString(R.string.screenrecord_channel_description);
    }

    public String getOngoingRecording() {
        return this.res.getString(R.string.screenrecord_ongoing_screen_only);
    }

    public final String getOngoingRecordingWithAudio() {
        return this.res.getString(R.string.screenrecord_ongoing_screen_and_audio);
    }

    public String getSaveError() {
        return this.res.getString(R.string.screenrecord_save_error);
    }

    public int getSaveErrorResId() {
        return R.string.screenrecord_save_error;
    }

    public final String getSaveText() {
        return this.res.getString(R.string.screenrecord_save_text);
    }

    public String getSaveTitle() {
        return this.res.getString(R.string.screenrecord_save_title);
    }

    public final String getShareLabel() {
        return this.res.getString(R.string.screenrecord_share_label);
    }

    public String getStartError() {
        return this.res.getString(R.string.screenrecord_start_error);
    }

    public int getStartErrorResId() {
        return R.string.screenrecord_start_error;
    }

    public final String getStopLabel() {
        return this.res.getString(R.string.screenrecord_stop_label);
    }

    public String getTitle() {
        return this.res.getString(R.string.screenrecord_title);
    }
}
