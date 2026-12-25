package com.oplus.systemui.qs.widget;

import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusFgsManagerController$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ OplusFgsManagerController this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        String str = OplusFgsManagerController.TAG;
        OplusFgsManagerController oplusFgsManagerController = this.this$0;
        LogUtil.i$default(LogUtil.TAG_QS, str, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, oplusFgsManagerController.mUserId, "onUserChanged: ", " "), null, 8);
        oplusFgsManagerController.mUserId = i;
        int numRunningPackagesLocked = oplusFgsManagerController.getNumRunningPackagesLocked();
        LogUtil.i$default(LogUtil.TAG_QS, OplusFgsManagerController.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(numRunningPackagesLocked, "onUserChanged numPackagesAfter: "), null, 8);
        if (numRunningPackagesLocked != oplusFgsManagerController.lastNumberOfVisiblePackages) {
            oplusFgsManagerController.updateNumberOfVisibleRunningPackagesLocked(numRunningPackagesLocked);
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
