package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AppToWebRepository {
    void clearAllFirstRunPromptAckedPackages(int i);

    void clearFirstRunPromptAckedPackages(int i, String str);

    Object getAppToWebIntent(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Continuation continuation);

    Object isBrowserSessionAvailable(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation);

    boolean isCapturedLinkAvailable(int i);

    boolean isFirstRunPromptShown(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onCapturedLinkUsed(int i);

    void onFirstRunPromptAcked(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onFirstRunPromptShown(ActivityManager.RunningTaskInfo runningTaskInfo);

    void setCapturedLink(int i, Uri uri, long j);

    boolean shouldShowFirstRunPrompt(ActivityManager.RunningTaskInfo runningTaskInfo);

    boolean updateAppToWebEducationRequestTimestamp(int i, long j);
}
