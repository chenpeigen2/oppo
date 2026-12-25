package com.android.systemui.flags;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RestartDozeListener$listener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ RestartDozeListener this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        RestartDozeListener.access$storeSleepState(this.this$0, z);
    }
}
