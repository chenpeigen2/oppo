package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.util.Log;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.systemui.common.OplusAppSwitchDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNavigationHandle$appSwitchObserver$1 implements OplusAppSwitchDispatcher.AppSwitchObserver {
    public final /* synthetic */ OplusNavigationHandle this$0;

    public OplusNavigationHandle$appSwitchObserver$1(OplusNavigationHandle oplusNavigationHandle) {
        this.this$0 = oplusNavigationHandle;
    }

    @Override // com.oplus.systemui.common.OplusAppSwitchDispatcher.AppSwitchObserver
    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        int i = oplusAppEnterInfo.windowMode;
        if (i == 1 || (i == 6 && Intrinsics.areEqual(this.this$0.mLastAppPkgName, oplusAppEnterInfo.targetName))) {
            if (this.this$0.isShown()) {
                OplusNavigationHandle oplusNavigationHandle = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                    Log.d("SystemUi--NavBar", "OplusNavigationHandle-->".concat("onAppEnter intensity = " + oplusNavigationHandle.mLastIntensity + " targetName = " + oplusAppEnterInfo.targetName + " mLastAppPkgName = " + oplusNavigationHandle.mLastAppPkgName + " paintColor = " + oplusNavigationHandle.colorIntToHex(oplusNavigationHandle.mPaint.getColor())));
                }
            }
            this.this$0.mLastAppPkgName = oplusAppEnterInfo.targetName;
            this.this$0.postBrightColorTask();
        }
    }

    @Override // com.oplus.systemui.common.OplusAppSwitchDispatcher.AppSwitchObserver
    public /* bridge */ /* synthetic */ void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
        super.onAppExit(oplusAppExitInfo);
    }
}
