package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.window.StatusBarWindowStateListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarHideIconsForBouncerManager$statusBarWindowStateListener$1 implements StatusBarWindowStateListener {
    public /* synthetic */ StatusBarHideIconsForBouncerManager this$0;

    @Override // com.android.systemui.statusbar.window.StatusBarWindowStateListener
    public final void onStatusBarWindowStateChanged(int i) {
        this.this$0.setStatusBarStateAndTriggerUpdate(i);
    }
}
