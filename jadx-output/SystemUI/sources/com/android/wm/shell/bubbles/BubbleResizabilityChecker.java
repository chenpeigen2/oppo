package com.android.wm.shell.bubbles;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleResizabilityChecker implements ResizabilityChecker {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BubbleResizeChecker";

    @Override // com.android.wm.shell.bubbles.ResizabilityChecker
    public boolean isResizableActivity(Intent intent, PackageManager packageManager, String str) {
        if (intent == null) {
            ConstraintSet$$ExternalSyntheticOutline0.m("Unable to send as bubble: ", str, " null intent", TAG);
            return false;
        }
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(packageManager, 0);
        if (activityInfoResolveActivityInfo == null) {
            Log.w(TAG, "Unable to send as bubble: " + str + " couldn't find activity info for intent: " + intent);
            return false;
        }
        if (ActivityInfo.isResizeableMode(activityInfoResolveActivityInfo.resizeMode)) {
            return true;
        }
        Log.w(TAG, "Unable to send as bubble: " + str + " activity is not resizable for intent: " + intent);
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
