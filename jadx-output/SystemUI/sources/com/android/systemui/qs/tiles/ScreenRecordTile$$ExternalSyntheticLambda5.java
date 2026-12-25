package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda5 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ ScreenRecordTile f$0;
    public /* synthetic */ ScreenRecordTile$$ExternalSyntheticLambda3 f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        ScreenRecordTile screenRecordTile = this.f$0;
        this.f$1.run();
        screenRecordTile.mMediaProjectionMetricsLogger.notifyPermissionRequestDisplayed(screenRecordTile.mUserContextProvider.getUserContext().getUserId());
        return false;
    }
}
