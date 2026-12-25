package com.android.systemui.keyguard.shared;

import android.app.ActivityManager;
import android.content.ComponentName;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TaskInfoExtKt {
    public static final String format(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String strFlattenToShortString;
        if (runningTaskInfo == null) {
            return "null";
        }
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName == null || (strFlattenToShortString = componentName.flattenToShortString()) == null) {
            strFlattenToShortString = PersonalityData.NONE_LIVE_CLOCK;
        }
        return ConstraintSet$$ExternalSyntheticOutline0.m(runningTaskInfo.configuration.windowConfiguration.getActivityType(), "{topActivity=", strFlattenToShortString, ", activityType=", "}");
    }
}
