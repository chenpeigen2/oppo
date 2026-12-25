package com.android.systemui.statusbar;

import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenShadeTransitionController$goToLockedShadeInternal$2 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ LockscreenShadeTransitionController$$ExternalSyntheticLambda5 $animationHandler;
    public /* synthetic */ LockscreenShadeTransitionController this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        this.this$0.animationHandlerOnKeyguardDismiss = this.$animationHandler;
        return false;
    }
}
