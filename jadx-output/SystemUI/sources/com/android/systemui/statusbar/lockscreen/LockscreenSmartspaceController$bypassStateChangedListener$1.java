package com.android.systemui.statusbar.lockscreen;

import com.android.systemui.statusbar.phone.KeyguardBypassController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController$bypassStateChangedListener$1 implements KeyguardBypassController.OnBypassStateChangedListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        this.this$0.updateBypassEnabled();
    }
}
