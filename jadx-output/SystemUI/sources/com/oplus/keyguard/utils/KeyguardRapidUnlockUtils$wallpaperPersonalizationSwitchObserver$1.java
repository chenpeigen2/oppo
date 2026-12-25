package com.oplus.keyguard.utils;

import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1 implements OplusAppSwitchManager.OnAppSwitchObserver {
    public /* synthetic */ KeyguardRapidUnlockUtils this$0;

    public final void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        String str;
        if (oplusAppEnterInfo == null || (str = oplusAppEnterInfo.targetName) == null) {
            return;
        }
        if (Intrinsics.areEqual(str, "com.oplus.wallpapers.themes.edit.ThemeEditActivity") || Intrinsics.areEqual(str, "com.oplus.wallpapers.personal.PersonalActivity")) {
            this.this$0.wallpaperPersonalizationTopActivity = str;
        }
    }

    public final void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
        String str = oplusAppExitInfo != null ? oplusAppExitInfo.targetName : null;
        if (Intrinsics.areEqual(str, "com.oplus.wallpapers.themes.edit.ThemeEditActivity") || Intrinsics.areEqual(str, "com.oplus.wallpapers.personal.PersonalActivity")) {
            this.this$0.wallpaperPersonalizationTopActivity = null;
        }
    }

    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
    }

    public final void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
    }
}
