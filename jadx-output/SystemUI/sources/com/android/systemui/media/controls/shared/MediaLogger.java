package com.android.systemui.media.controls.shared;

import com.android.internal.logging.InstanceId;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaLogger {
    void logCreateFailed(String str, String str2);

    void logDuplicateMediaNotification(String str);

    void logLoadingMediaDataCanceled(String str);

    void logMedia3UnsupportedCommand(String str);

    void logMediaLoaded(InstanceId instanceId, boolean z, String str);

    void logMediaNotificationEnteredPipeline(String str, CharSequence charSequence);

    void logMediaNotificationExitedPipeline(String str, CharSequence charSequence);

    void logMediaRemoved(InstanceId instanceId, String str);

    void logReleaseFailed(String str, String str2);
}
