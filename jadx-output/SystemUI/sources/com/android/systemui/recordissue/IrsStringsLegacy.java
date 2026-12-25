package com.android.systemui.recordissue;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.screenrecord.RecordingServiceStrings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IrsStringsLegacy extends RecordingServiceStrings {
    private final Resources res;

    public IrsStringsLegacy(Resources resources) {
        super(resources);
        this.res = resources;
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getBackgroundProcessingLabel() {
        return this.res.getString(R.string.issuerecord_background_processing_label);
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getNotificationChannelDescription() {
        return this.res.getString(R.string.issuerecord_channel_description);
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getOngoingRecording() {
        return this.res.getString(R.string.issuerecord_ongoing_screen_only);
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getSaveError() {
        return this.res.getString(R.string.issuerecord_save_error);
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public int getSaveErrorResId() {
        return R.string.issuerecord_save_error;
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getSaveTitle() {
        return this.res.getString(R.string.issuerecord_save_title);
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getStartError() {
        return this.res.getString(R.string.issuerecord_start_error);
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public int getStartErrorResId() {
        return R.string.issuerecord_start_error;
    }

    @Override // com.android.systemui.screenrecord.RecordingServiceStrings
    public String getTitle() {
        return this.res.getString(R.string.issuerecord_title);
    }
}
