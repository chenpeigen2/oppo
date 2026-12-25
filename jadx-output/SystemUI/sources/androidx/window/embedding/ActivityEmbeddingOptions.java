package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.window.RequiresWindowSdkExtension;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActivityEmbeddingOptions {
    @RequiresWindowSdkExtension
    public static final Bundle setLaunchingActivityStack(Bundle bundle, Context context, ActivityStack activityStack) {
        return ActivityEmbeddingController.Companion.getInstance(context).setLaunchingActivityStack$window(bundle, activityStack);
    }

    @RequiresWindowSdkExtension
    public static final Bundle setOverlayCreateParams(Bundle bundle, Activity activity, OverlayCreateParams overlayCreateParams) {
        return OverlayController.Companion.getInstance(activity).setOverlayCreateParams$window(bundle, overlayCreateParams);
    }
}
