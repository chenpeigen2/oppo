package com.android.systemui.plugins;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.UserHandle;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActivityStartOptions {
    public static final int $stable = 8;
    private final ActivityOptions activityOptions;
    private final ActivityTransitionAnimator.Controller animationController;
    private final ActivityStarter.Callback callback;
    private final String customMessage;
    private final boolean disallowPipWhileLaunching;
    private final boolean dismissShade;
    private final int flags;
    private final Intent intent;
    private final boolean onlyProvisioned;
    private final UserHandle userHandle;

    public /* synthetic */ ActivityStartOptions(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(intent, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? null : callback, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : controller, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? false : z3, (i2 & 256) != 0 ? null : userHandle, (i2 & 512) != 0 ? null : activityOptions);
    }

    public static /* synthetic */ ActivityStartOptions copy$default(ActivityStartOptions activityStartOptions, Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            intent = activityStartOptions.intent;
        }
        if ((i2 & 2) != 0) {
            z = activityStartOptions.dismissShade;
        }
        if ((i2 & 4) != 0) {
            z2 = activityStartOptions.onlyProvisioned;
        }
        if ((i2 & 8) != 0) {
            callback = activityStartOptions.callback;
        }
        if ((i2 & 16) != 0) {
            i = activityStartOptions.flags;
        }
        if ((i2 & 32) != 0) {
            controller = activityStartOptions.animationController;
        }
        if ((i2 & 64) != 0) {
            str = activityStartOptions.customMessage;
        }
        if ((i2 & 128) != 0) {
            z3 = activityStartOptions.disallowPipWhileLaunching;
        }
        if ((i2 & 256) != 0) {
            userHandle = activityStartOptions.userHandle;
        }
        if ((i2 & 512) != 0) {
            activityOptions = activityStartOptions.activityOptions;
        }
        UserHandle userHandle2 = userHandle;
        ActivityOptions activityOptions2 = activityOptions;
        String str2 = str;
        boolean z4 = z3;
        int i3 = i;
        ActivityTransitionAnimator.Controller controller2 = controller;
        return activityStartOptions.copy(intent, z, z2, callback, i3, controller2, str2, z4, userHandle2, activityOptions2);
    }

    public final Intent component1() {
        return this.intent;
    }

    public final ActivityOptions component10() {
        return this.activityOptions;
    }

    public final boolean component2() {
        return this.dismissShade;
    }

    public final boolean component3() {
        return this.onlyProvisioned;
    }

    public final ActivityStarter.Callback component4() {
        return this.callback;
    }

    public final int component5() {
        return this.flags;
    }

    public final ActivityTransitionAnimator.Controller component6() {
        return this.animationController;
    }

    public final String component7() {
        return this.customMessage;
    }

    public final boolean component8() {
        return this.disallowPipWhileLaunching;
    }

    public final UserHandle component9() {
        return this.userHandle;
    }

    public final ActivityStartOptions copy(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions) {
        return new ActivityStartOptions(intent, z, z2, callback, i, controller, str, z3, userHandle, activityOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityStartOptions)) {
            return false;
        }
        ActivityStartOptions activityStartOptions = (ActivityStartOptions) obj;
        return Intrinsics.areEqual(this.intent, activityStartOptions.intent) && this.dismissShade == activityStartOptions.dismissShade && this.onlyProvisioned == activityStartOptions.onlyProvisioned && Intrinsics.areEqual(this.callback, activityStartOptions.callback) && this.flags == activityStartOptions.flags && Intrinsics.areEqual(this.animationController, activityStartOptions.animationController) && Intrinsics.areEqual(this.customMessage, activityStartOptions.customMessage) && this.disallowPipWhileLaunching == activityStartOptions.disallowPipWhileLaunching && Intrinsics.areEqual(this.userHandle, activityStartOptions.userHandle) && Intrinsics.areEqual(this.activityOptions, activityStartOptions.activityOptions);
    }

    public final ActivityOptions getActivityOptions() {
        return this.activityOptions;
    }

    public final ActivityTransitionAnimator.Controller getAnimationController() {
        return this.animationController;
    }

    public final ActivityStarter.Callback getCallback() {
        return this.callback;
    }

    public final String getCustomMessage() {
        return this.customMessage;
    }

    public final boolean getDisallowPipWhileLaunching() {
        return this.disallowPipWhileLaunching;
    }

    public final boolean getDismissShade() {
        return this.dismissShade;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final boolean getOnlyProvisioned() {
        return this.onlyProvisioned;
    }

    public final UserHandle getUserHandle() {
        return this.userHandle;
    }

    public int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.intent.hashCode() * 31, 31, this.dismissShade), 31, this.onlyProvisioned);
        ActivityStarter.Callback callback = this.callback;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.flags, (iM + (callback == null ? 0 : callback.hashCode())) * 31, 31);
        ActivityTransitionAnimator.Controller controller = this.animationController;
        int iHashCode = (iM2 + (controller == null ? 0 : controller.hashCode())) * 31;
        String str = this.customMessage;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.disallowPipWhileLaunching);
        UserHandle userHandle = this.userHandle;
        int iHashCode2 = (iM3 + (userHandle == null ? 0 : userHandle.hashCode())) * 31;
        ActivityOptions activityOptions = this.activityOptions;
        return iHashCode2 + (activityOptions != null ? activityOptions.hashCode() : 0);
    }

    public String toString() {
        Intent intent = this.intent;
        boolean z = this.dismissShade;
        boolean z2 = this.onlyProvisioned;
        ActivityStarter.Callback callback = this.callback;
        int i = this.flags;
        ActivityTransitionAnimator.Controller controller = this.animationController;
        String str = this.customMessage;
        boolean z3 = this.disallowPipWhileLaunching;
        UserHandle userHandle = this.userHandle;
        ActivityOptions activityOptions = this.activityOptions;
        StringBuilder sb = new StringBuilder("ActivityStartOptions(intent=");
        sb.append(intent);
        sb.append(", dismissShade=");
        sb.append(z);
        sb.append(", onlyProvisioned=");
        sb.append(z2);
        sb.append(", callback=");
        sb.append(callback);
        sb.append(", flags=");
        sb.append(i);
        sb.append(", animationController=");
        sb.append(controller);
        sb.append(", customMessage=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str, ", disallowPipWhileLaunching=", ", userHandle=", sb, z3);
        sb.append(userHandle);
        sb.append(", activityOptions=");
        sb.append(activityOptions);
        sb.append(")");
        return sb.toString();
    }

    public ActivityStartOptions(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions) {
        this.intent = intent;
        this.dismissShade = z;
        this.onlyProvisioned = z2;
        this.callback = callback;
        this.flags = i;
        this.animationController = controller;
        this.customMessage = str;
        this.disallowPipWhileLaunching = z3;
        this.userHandle = userHandle;
        this.activityOptions = activityOptions;
    }
}
