package com.oplus.systemui.media.qsdetail;

import android.content.res.Resources;
import com.android.systemui.media.dialog.MediaSwitchingController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1 implements Runnable {
    public /* synthetic */ MediaSwitchingController $controller;
    public /* synthetic */ OplusExpMediaOutputAdapter $detailAdapter;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        this.$controller.notifyStreamVolumeChanged();
        this.$detailAdapter.refresh(true);
    }
}
