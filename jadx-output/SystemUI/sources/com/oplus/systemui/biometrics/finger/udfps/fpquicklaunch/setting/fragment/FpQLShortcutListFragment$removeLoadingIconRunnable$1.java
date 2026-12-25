package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment;

import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLShortcutListFragment$removeLoadingIconRunnable$1 implements Runnable {
    public /* synthetic */ FpQLShortcutListFragment this$0;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.this$0.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->removeLoadingIconRunnable", "SystemUi--Keyguard");
        }
        this.this$0.hideLoadingLayout();
    }
}
