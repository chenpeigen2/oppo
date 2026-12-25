package com.android.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class LegacyActivityStarterInternalImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LegacyActivityStarterInternalImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ LegacyActivityStarterInternalImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iStartActivities;
        switch (this.$r8$classId) {
            case 0:
                LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.f$0;
                iStartActivities = TaskStackBuilder.create(legacyActivityStarterInternalImpl.getCurrentShadeContext()).addNextIntent((Intent) this.f$1).startActivities(ActivityStarterUtilsKt.createActivityOptions(legacyActivityStarterInternalImpl.getCurrentShadeDisplayId(), (RemoteAnimationAdapter) obj), (UserHandle) this.f$2);
                break;
            default:
                LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl2 = this.f$0;
                ActivityTransitionAnimator.Controller controller = (ActivityTransitionAnimator.Controller) this.f$1;
                LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 = (LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0) this.f$2;
                Bundle activityOptions = ActivityStarterUtilsKt.getActivityOptions(legacyActivityStarterInternalImpl2.getCurrentShadeDisplayId(), (RemoteAnimationAdapter) obj, controller);
                if (controller != null && controller.isQsLaunchingAnimator()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("start_from_systemui_qs", true);
                    activityOptions.putBundle("androidx.activity.extra", bundle);
                }
                iStartActivities = ((Number) legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.invoke(activityOptions)).intValue();
                break;
        }
        return Integer.valueOf(iStartActivities);
    }
}
