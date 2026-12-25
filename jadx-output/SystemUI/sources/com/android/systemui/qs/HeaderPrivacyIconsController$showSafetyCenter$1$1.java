package com.android.systemui.qs;

import android.content.Intent;
import com.android.systemui.animation.ActivityTransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeaderPrivacyIconsController$showSafetyCenter$1$1 implements Runnable {
    public /* synthetic */ Intent $startSafetyCenter;
    public /* synthetic */ HeaderPrivacyIconsController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.activityStarter.startActivity(this.$startSafetyCenter, true, ActivityTransitionAnimator.Controller.Companion.fromView$default(ActivityTransitionAnimator.Controller.Companion, this.this$0.privacyChip, null, null, null, null, 62));
    }
}
