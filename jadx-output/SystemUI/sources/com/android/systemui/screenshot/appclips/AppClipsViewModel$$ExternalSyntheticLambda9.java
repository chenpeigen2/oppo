package com.android.systemui.screenshot.appclips;

import android.app.TaskInfo;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import com.android.systemui.log.DebugLogger;
import com.android.systemui.screenshot.AssistContentRequester;
import com.android.systemui.screenshot.AssistContentRequester$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.appclips.InternalBacklinksData;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda9 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppClipsViewModel f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        PackageManager packageManager;
        int i = this.$r8$classId;
        AppClipsViewModel appClipsViewModel = this.f$0;
        switch (i) {
            case 0:
                TaskInfo taskInfo = (TaskInfo) obj;
                appClipsViewModel.getClass();
                ActivityInfo activityInfo = taskInfo.topActivityInfo;
                int i2 = taskInfo.taskId;
                int i3 = taskInfo.userId;
                if (appClipsViewModel.mContext.getUserId() == i3) {
                    packageManager = appClipsViewModel.mContext.getPackageManager();
                } else {
                    packageManager = appClipsViewModel.mContext.createContextAsUser(UserHandle.of(i3), 0).getPackageManager();
                }
                return new InternalTaskInfo(activityInfo, i2, i3, packageManager);
            default:
                InternalTaskInfo internalTaskInfo = (InternalTaskInfo) obj;
                appClipsViewModel.getClass();
                DebugLogger debugLogger = DebugLogger.INSTANCE;
                AppClipsViewModel$$ExternalSyntheticLambda12 appClipsViewModel$$ExternalSyntheticLambda12 = new AppClipsViewModel$$ExternalSyntheticLambda12(0);
                appClipsViewModel$$ExternalSyntheticLambda12.f$0 = internalTaskInfo;
                VarHandle.storeStoreFence();
                debugLogger.logcatMessage(appClipsViewModel, appClipsViewModel$$ExternalSyntheticLambda12);
                if (internalTaskInfo.getUserId() != UserHandle.myUserId()) {
                    return Futures.immediateFuture(new InternalBacklinksData.CrossProfileError(internalTaskInfo.getTopActivityAppIcon(), internalTaskInfo.getTopActivityAppName()));
                }
                SettableFuture settableFuture = new SettableFuture();
                int taskId = internalTaskInfo.getTaskId();
                AssistContentRequester assistContentRequester = appClipsViewModel.mAssistContentRequester;
                AppClipsViewModel$$ExternalSyntheticLambda13 appClipsViewModel$$ExternalSyntheticLambda13 = new AppClipsViewModel$$ExternalSyntheticLambda13();
                appClipsViewModel$$ExternalSyntheticLambda13.f$0 = appClipsViewModel;
                appClipsViewModel$$ExternalSyntheticLambda13.f$1 = settableFuture;
                appClipsViewModel$$ExternalSyntheticLambda13.f$2 = internalTaskInfo;
                VarHandle.storeStoreFence();
                Executor executor = assistContentRequester.mSystemInteractionExecutor;
                AssistContentRequester$$ExternalSyntheticLambda0 assistContentRequester$$ExternalSyntheticLambda0 = new AssistContentRequester$$ExternalSyntheticLambda0();
                assistContentRequester$$ExternalSyntheticLambda0.f$0 = assistContentRequester;
                assistContentRequester$$ExternalSyntheticLambda0.f$1 = appClipsViewModel$$ExternalSyntheticLambda13;
                assistContentRequester$$ExternalSyntheticLambda0.f$2 = taskId;
                VarHandle.storeStoreFence();
                executor.execute(assistContentRequester$$ExternalSyntheticLambda0);
                return Futures.withTimeout(settableFuture, Executors.newSingleThreadScheduledExecutor());
        }
    }
}
