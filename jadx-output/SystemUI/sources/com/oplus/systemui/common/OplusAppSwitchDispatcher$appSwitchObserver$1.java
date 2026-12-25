package com.oplus.systemui.common;

import android.util.Log;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchManager;
import com.oplus.systemui.common.OplusAppSwitchDispatcher;
import com.oplus.systemui.navigationbar.gesture.sidegesture.OplusNavigationHandle$appSwitchObserver$1;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAppSwitchDispatcher$appSwitchObserver$1 implements OplusAppSwitchManager.OnAppSwitchObserver {
    public /* synthetic */ OplusAppSwitchDispatcher this$0;

    public final void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
    }

    public final void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
    }

    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        if (oplusAppEnterInfo == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusAppSwitchDispatcher-->".concat(MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(oplusAppEnterInfo.windowMode, "OnAppSwitchObserver onAppEnter windowMode = ", " packageName = ", oplusAppEnterInfo.targetName, " ")));
        }
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            ((OplusNavigationHandle$appSwitchObserver$1) ((OplusAppSwitchDispatcher.AppSwitchObserver) it.next())).onAppEnter(oplusAppEnterInfo);
        }
    }

    public final void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
        if (oplusAppExitInfo == null) {
            return;
        }
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            ((OplusNavigationHandle$appSwitchObserver$1) ((OplusAppSwitchDispatcher.AppSwitchObserver) it.next())).onAppExit(oplusAppExitInfo);
        }
    }
}
