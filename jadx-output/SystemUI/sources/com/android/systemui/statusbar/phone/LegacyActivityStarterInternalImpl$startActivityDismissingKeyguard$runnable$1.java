package com.android.systemui.statusbar.phone;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1 implements Runnable {
    public /* synthetic */ ActivityTransitionAnimator.Controller $animController;
    public /* synthetic */ boolean $animate;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ ActivityStartOptions $options;
    public /* synthetic */ UserHandle $userHandle;
    public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((AssistManager) this.this$0.assistManagerLazy.get()).hideAssist();
        Intent intent = this.$intent;
        intent.setFlags((intent.getFlags() & 131072) != 0 ? 268435456 : 335544320);
        this.$intent.addFlags(this.$options.getFlags());
        int[] iArr = {-96};
        ActivityStartOptions activityStartOptions = this.$options;
        Intent intent2 = this.$intent;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        UserHandle userHandle = this.$userHandle;
        LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0();
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$0 = activityStartOptions;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$1 = intent2;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$2 = iArr;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$3 = legacyActivityStarterInternalImpl;
        legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$4 = userHandle;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.Companion.getClass();
        ActivityTransitionAnimator activityTransitionAnimator = this.this$0.activityTransitionAnimator;
        ActivityTransitionAnimator.Controller controller = this.$animController;
        boolean z = this.$animate;
        String str = this.$intent.getPackage();
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl2 = this.this$0;
        ActivityTransitionAnimator.Controller controller2 = this.$animController;
        LegacyActivityStarterInternalImpl$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0 = new LegacyActivityStarterInternalImpl$$ExternalSyntheticLambda0(1);
        legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0.f$0 = legacyActivityStarterInternalImpl2;
        legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0.f$1 = controller2;
        legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0.f$2 = legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, controller, z, str, false, legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0, 24);
        ActivityStarter.Callback callback = this.$options.getCallback();
        if (callback != null) {
            callback.onActivityStarted(iArr[0]);
        }
    }
}
