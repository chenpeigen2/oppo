package com.android.systemui.screenshot.appclips;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternalTaskInfo {
    private final PackageManager packageManager;
    public final int taskId;
    private final Lazy topActivityAppIcon$delegate;
    private final Lazy topActivityAppName$delegate;
    private final ActivityInfo topActivityInfo;
    private final String topActivityNameForDebugLogging;
    private final String topActivityPackageName;
    public final int userId;

    public InternalTaskInfo(ActivityInfo activityInfo, int i, int i2, PackageManager packageManager) {
        this.topActivityInfo = activityInfo;
        this.taskId = i;
        this.userId = i2;
        this.packageManager = packageManager;
        this.topActivityNameForDebugLogging = activityInfo.name;
        this.topActivityPackageName = activityInfo.packageName;
        InternalTaskInfo$$ExternalSyntheticLambda0 internalTaskInfo$$ExternalSyntheticLambda0 = new InternalTaskInfo$$ExternalSyntheticLambda0(0);
        internalTaskInfo$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.topActivityAppName$delegate = LazyKt__LazyJVMKt.lazy(internalTaskInfo$$ExternalSyntheticLambda0);
        InternalTaskInfo$$ExternalSyntheticLambda0 internalTaskInfo$$ExternalSyntheticLambda02 = new InternalTaskInfo$$ExternalSyntheticLambda0(1);
        internalTaskInfo$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.topActivityAppIcon$delegate = LazyKt__LazyJVMKt.lazy(internalTaskInfo$$ExternalSyntheticLambda02);
    }

    public final PackageManager component4() {
        return this.packageManager;
    }

    public final InternalTaskInfo copy(ActivityInfo activityInfo, int i, int i2, PackageManager packageManager) {
        return new InternalTaskInfo(activityInfo, i, i2, packageManager);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalTaskInfo)) {
            return false;
        }
        InternalTaskInfo internalTaskInfo = (InternalTaskInfo) obj;
        return Intrinsics.areEqual(this.topActivityInfo, internalTaskInfo.topActivityInfo) && this.taskId == internalTaskInfo.taskId && this.userId == internalTaskInfo.userId && Intrinsics.areEqual(this.packageManager, internalTaskInfo.packageManager);
    }

    public final PackageManager getPackageManager() {
        return this.packageManager;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final Drawable getTopActivityAppIcon() {
        return (Drawable) this.topActivityAppIcon$delegate.getValue();
    }

    public final String getTopActivityAppName() {
        return (String) this.topActivityAppName$delegate.getValue();
    }

    public final String getTopActivityNameForDebugLogging() {
        return this.topActivityNameForDebugLogging;
    }

    public final String getTopActivityPackageName() {
        return this.topActivityPackageName;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return this.packageManager.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.userId, MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, this.topActivityInfo.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "InternalTaskInfo(topActivityInfo=" + this.topActivityInfo + ", taskId=" + this.taskId + ", userId=" + this.userId + ", packageManager=" + this.packageManager + ")";
    }
}
