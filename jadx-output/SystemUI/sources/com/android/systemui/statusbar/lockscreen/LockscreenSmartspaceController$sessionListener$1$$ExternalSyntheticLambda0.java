package com.android.systemui.statusbar.lockscreen;

import android.content.Intent;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LockscreenSmartspaceController f$0;
    public /* synthetic */ Intent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.f$0;
        Intent intent = this.f$1;
        if (!lockscreenSmartspaceController.falsingManager.isFalseTap(1)) {
            lockscreenSmartspaceController.activityStarter.startActivity(intent, true, (ActivityTransitionAnimator.Controller) null, false);
        }
        return Unit.INSTANCE;
    }
}
