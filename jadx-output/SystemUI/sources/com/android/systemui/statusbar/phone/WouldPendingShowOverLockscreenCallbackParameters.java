package com.android.systemui.statusbar.phone;

import android.app.PendingIntent;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WouldPendingShowOverLockscreenCallbackParameters {
    private final StatusBarNotificationActivityStarter.OnKeyguardDismissedAction action;
    public final boolean animate;
    private final PendingIntent intent;
    public final boolean isActivityIntent;
    public final boolean willLaunchResolverActivity;

    public WouldPendingShowOverLockscreenCallbackParameters(StatusBarNotificationActivityStarter.OnKeyguardDismissedAction onKeyguardDismissedAction, PendingIntent pendingIntent, boolean z, boolean z2, boolean z3) {
        this.action = onKeyguardDismissedAction;
        this.intent = pendingIntent;
        this.animate = z;
        this.willLaunchResolverActivity = z2;
        this.isActivityIntent = z3;
    }

    public final StatusBarNotificationActivityStarter.OnKeyguardDismissedAction component1() {
        return this.action;
    }

    public final PendingIntent component2() {
        return this.intent;
    }

    public final WouldPendingShowOverLockscreenCallbackParameters copy(StatusBarNotificationActivityStarter.OnKeyguardDismissedAction onKeyguardDismissedAction, PendingIntent pendingIntent, boolean z, boolean z2, boolean z3) {
        return new WouldPendingShowOverLockscreenCallbackParameters(onKeyguardDismissedAction, pendingIntent, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WouldPendingShowOverLockscreenCallbackParameters)) {
            return false;
        }
        WouldPendingShowOverLockscreenCallbackParameters wouldPendingShowOverLockscreenCallbackParameters = (WouldPendingShowOverLockscreenCallbackParameters) obj;
        return Intrinsics.areEqual(this.action, wouldPendingShowOverLockscreenCallbackParameters.action) && Intrinsics.areEqual(this.intent, wouldPendingShowOverLockscreenCallbackParameters.intent) && this.animate == wouldPendingShowOverLockscreenCallbackParameters.animate && this.willLaunchResolverActivity == wouldPendingShowOverLockscreenCallbackParameters.willLaunchResolverActivity && this.isActivityIntent == wouldPendingShowOverLockscreenCallbackParameters.isActivityIntent;
    }

    public final StatusBarNotificationActivityStarter.OnKeyguardDismissedAction getAction() {
        return this.action;
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    public final PendingIntent getIntent() {
        return this.intent;
    }

    public final boolean getWillLaunchResolverActivity() {
        return this.willLaunchResolverActivity;
    }

    public final int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        PendingIntent pendingIntent = this.intent;
        return Boolean.hashCode(this.isActivityIntent) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31, this.animate), 31, this.willLaunchResolverActivity);
    }

    public String toString() {
        StatusBarNotificationActivityStarter.OnKeyguardDismissedAction onKeyguardDismissedAction = this.action;
        PendingIntent pendingIntent = this.intent;
        StringBuilder sb = new StringBuilder("WouldPendingShowOverLockscreenCallbackParameters(action=");
        sb.append(onKeyguardDismissedAction);
        sb.append(", intent=");
        sb.append(pendingIntent);
        sb.append(", animate=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", willLaunchResolverActivity=", ", isActivityIntent=", sb, this.animate, this.willLaunchResolverActivity);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isActivityIntent);
    }
}
