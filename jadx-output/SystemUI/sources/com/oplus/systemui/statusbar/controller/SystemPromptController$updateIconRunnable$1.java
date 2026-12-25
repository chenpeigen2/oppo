package com.oplus.systemui.statusbar.controller;

import android.content.res.Resources;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemPromptController$updateIconRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemPromptController this$0;

    public /* synthetic */ SystemPromptController$updateIconRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SystemPromptController", KeyguardLogger$$ExternalSyntheticOutline0.m("timeout ", this.this$0.oplusSeedlingCardController.isSystemCapsuleShow()), null, 8);
                if (!this.this$0.oplusSeedlingCardController.isSystemCapsuleShow() || this.this$0.isInCallMode()) {
                    this.this$0.updatePromptIcon();
                    break;
                }
                break;
            default:
                SystemPromptController.access$changeInCallState(this.this$0);
                break;
        }
    }
}
