package com.oplus.systemui.keyguard.anim;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetActivityStarter {
    public static final Companion Companion = new Companion();
    private static final String DISABLE_TRANSITION_ANIMATOR = "DISABLE_TRANSITION_ANIMATOR";
    private static final String KEY_REQUEST_QUICK_START = "request_quick_start";
    private static final String PKG_ALIPAY = "com.eg.android.AlipayGphone";
    private static final String TAG = "WidgetActivityStarter";
    private final ActivityStarter activityStarter;
    private final ActivityTransitionAnimator activityTransitionAnimator;
    private final Context context;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public WidgetActivityStarter(Context context, ActivityStarter activityStarter, ActivityTransitionAnimator activityTransitionAnimator, UserTracker userTracker) {
        this.context = context;
        this.activityStarter = activityStarter;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.userTracker = userTracker;
    }

    public final void onWidgetClicked(View view, Intent intent, float f, float f2, boolean z, OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl) {
        String str;
        String str2;
        if (intent != null) {
            List<ResolveInfo> listQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
            if (listQueryIntentActivities.isEmpty()) {
                KgdLogUtil.i(TAG, "intentActivities is empty");
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra(DISABLE_TRANSITION_ANIMATOR, false);
            if (booleanExtra) {
                str = "DISABLE_TRANSITION_ANIMATOR is true by intent extra";
            } else {
                if (listQueryIntentActivities.size() > 1) {
                    str2 = "intentActivities size > 1";
                } else if (listQueryIntentActivities.size() == 1 && WidgetAnimatorUtils.hasMultiAppChooser(intent, listQueryIntentActivities.get(0).activityInfo.packageName)) {
                    str2 = "hasMultiAppChooser";
                } else {
                    str = "";
                }
                str = str2;
                booleanExtra = true;
            }
            intent.putExtra("StartFromKeyguard", true);
            if (booleanExtra) {
                KgdLogUtil.i(TAG, listQueryIntentActivities.get(0).activityInfo.packageName + " disable transition animator reason: " + str);
                this.activityStarter.postStartActivityDismissingKeyguard(intent, 0);
                return;
            }
            Iterator<T> it = this.context.getPackageManager().queryIntentActivities(intent, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((ResolveInfo) it.next()).activityInfo.packageName, "com.eg.android.AlipayGphone")) {
                    intent.putExtra("request_quick_start", true);
                    KgdLogUtil.i(TAG, "intent pkg is com.eg.android.AlipayGphone, put extra request_quick_start true");
                    break;
                }
            }
            boolean zShouldAnimateLaunch = this.activityStarter.shouldAnimateLaunch(true);
            WidgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1 widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1 = new WidgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1();
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$view = view;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$animate = zShouldAnimateLaunch;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$cornerRadius = f;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$radiusWeight = f2;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$animationBlurEnable = z;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$oplusPanelKeyguardAnimControllerImpl = oplusPanelKeyguardAnimControllerImpl;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.this$0 = this;
            widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1.$intent = intent;
            VarHandle.storeStoreFence();
            this.activityStarter.dismissKeyguardThenExecute(widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1, null, false);
        }
    }
}
