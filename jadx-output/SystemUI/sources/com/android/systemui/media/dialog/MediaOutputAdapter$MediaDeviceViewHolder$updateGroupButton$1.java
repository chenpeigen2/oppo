package com.android.systemui.media.dialog;

import android.view.View;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaOutputAdapter;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1 implements View.OnClickListener {
    public /* synthetic */ MediaDevice $device;
    public /* synthetic */ MediaOutputAdapterBase.GroupStatus $groupStatus;
    public /* synthetic */ MediaOutputAdapter.MediaDeviceViewHolder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.onGroupActionTriggered(!this.$groupStatus.getSelected(), this.$device);
    }
}
