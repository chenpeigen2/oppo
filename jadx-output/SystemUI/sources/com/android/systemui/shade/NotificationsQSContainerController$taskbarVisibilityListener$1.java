package com.android.systemui.shade;

import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationsQSContainerController$taskbarVisibilityListener$1 implements LauncherProxyService.LauncherProxyListener {
    public /* synthetic */ NotificationsQSContainerController this$0;

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void onTaskbarStatusUpdated$1(boolean z, boolean z2) {
        this.this$0.taskbarVisible = z;
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
        super.setAssistantOverridesRequested(iArr);
    }
}
