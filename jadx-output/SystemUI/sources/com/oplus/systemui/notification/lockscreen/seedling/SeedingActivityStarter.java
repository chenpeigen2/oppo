package com.oplus.systemui.notification.lockscreen.seedling;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.launch.CapsuleActivityStarter;
import com.oplus.systemui.util.NotificationUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedingActivityStarter {
    private final CapsuleActivityStarter capsuleActivityStarter;
    private final ILockScreenExtStateController lockScreenExtStateController;

    public SeedingActivityStarter(CapsuleActivityStarter capsuleActivityStarter, ILockScreenExtStateController iLockScreenExtStateController) {
        this.capsuleActivityStarter = capsuleActivityStarter;
        this.lockScreenExtStateController = iLockScreenExtStateController;
    }

    public final void sendPendingIntent(Context context, PendingIntent pendingIntent, String str, boolean z, Function0 function0) {
        ExpandableView expandableViewFindSeedingCurrentView = str != null ? this.lockScreenExtStateController.findSeedingCurrentView(str) : null;
        if (expandableViewFindSeedingCurrentView != null) {
            this.capsuleActivityStarter.startViewIntent(pendingIntent, null, expandableViewFindSeedingCurrentView, z, true);
        } else {
            NotificationUtil.sendPendingIntent(context == null ? 0 : context.getDisplayId(), pendingIntent, false);
            function0.invoke();
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void startActivityAsUser(Context context, Intent intent, UserHandle userHandle, String str, boolean z, Function0 function0) {
        ExpandableView expandableViewFindSeedingCurrentView = str != null ? this.lockScreenExtStateController.findSeedingCurrentView(str) : null;
        if (expandableViewFindSeedingCurrentView != null) {
            this.capsuleActivityStarter.startViewIntent(PendingIntent.getActivityAsUser(context, 2, intent, 201326592, null, userHandle), null, expandableViewFindSeedingCurrentView, z, true);
            return;
        }
        context.startActivityAsUser(intent, userHandle);
        if (function0 != null) {
            function0.invoke();
        }
    }
}
