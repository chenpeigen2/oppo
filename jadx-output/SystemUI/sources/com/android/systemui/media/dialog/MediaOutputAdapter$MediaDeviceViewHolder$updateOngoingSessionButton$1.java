package com.android.systemui.media.dialog;

import android.view.View;
import com.android.settingslib.media.MediaDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1 implements View.OnClickListener {
    public /* synthetic */ MediaDevice $device;
    public /* synthetic */ MediaOutputAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.getMController().tryToLaunchInAppRoutingIntent(this.$device.getId(), view);
    }
}
