package com.android.systemui.screenrecord;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordingService$$ExternalSyntheticLambda0 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ RecordingService f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ UserHandle f$2;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        RecordingService recordingService = this.f$0;
        Intent intent = this.f$1;
        UserHandle userHandle = this.f$2;
        int i = RecordingService.$r8$clinit;
        recordingService.startActivity(Intent.createChooser(intent, recordingService.strings().getShareLabel()).setFlags(268435456));
        recordingService.mNotificationManager.cancelAsUser(null, recordingService.mNotificationId, userHandle);
        return false;
    }
}
