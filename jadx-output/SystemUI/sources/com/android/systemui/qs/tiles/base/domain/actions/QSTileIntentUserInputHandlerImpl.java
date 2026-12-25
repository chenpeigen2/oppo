package com.android.systemui.qs.tiles.base.domain.actions;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileIntentUserInputHandlerImpl implements QSTileIntentUserInputHandler {
    private final ActivityStarter activityStarter;
    private final PackageManager packageManager;
    private final UserHandle userHandle;

    public QSTileIntentUserInputHandlerImpl(ActivityStarter activityStarter, PackageManager packageManager, UserHandle userHandle) {
        this.activityStarter = activityStarter;
        this.packageManager = packageManager;
        this.userHandle = userHandle;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler
    public void handle(Expandable expandable, PendingIntent pendingIntent, boolean z) {
        Object next;
        if (pendingIntent.isActivity()) {
            this.activityStarter.postStartActivityDismissingKeyguard(pendingIntent, expandable != null ? expandable.activityTransitionController(32) : null);
            return;
        }
        if (z) {
            Intent intentAddFlags = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(pendingIntent.getCreatorPackage()).addFlags(270532608);
            Iterator it = this.packageManager.queryIntentActivitiesAsUser(intentAddFlags, PackageManager.ResolveInfoFlags.of(0L), this.userHandle.getIdentifier()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((ResolveInfo) next).activityInfo.exported) {
                        break;
                    }
                }
            }
            ResolveInfo resolveInfo = (ResolveInfo) next;
            if (resolveInfo != null) {
                intentAddFlags.setPackage(null);
                intentAddFlags.setComponent(resolveInfo.activityInfo.getComponentName());
                handle(expandable, intentAddFlags, false);
            }
        }
    }

    @Override // com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler
    public void handle(Expandable expandable, Intent intent, boolean z) {
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = expandable != null ? expandable.activityTransitionController(32) : null;
        ActivityStarter activityStarter = this.activityStarter;
        if (z) {
            activityStarter.startActivity(intent, true, controllerActivityTransitionController, true);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerActivityTransitionController);
        }
    }
}
