package com.android.systemui.screenshot.appclips;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.systemui.log.DebugLogger;
import com.android.systemui.screenshot.AssistContentRequester;
import com.android.systemui.screenshot.ImageExporter;
import com.google.common.util.concurrent.FutureCallback;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.reflect.KClass;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppClipsViewModel extends ViewModel {
    public AppClipsCrossProcessHelper mAppClipsCrossProcessHelper;
    public AssistContentRequester mAssistContentRequester;
    public IActivityTaskManager mAtmService;
    public MutableLiveData mBacklinksLiveData;
    public Executor mBgExecutor;
    public Context mContext;
    public MutableLiveData mErrorLiveData;
    public ImageExporter mImageExporter;
    public Executor mMainExecutor;
    public MutableLiveData mResultLiveData;
    public MutableLiveData mScreenshotLiveData;
    public MutableLiveData mSelectedBacklinksLiveData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.appclips.AppClipsViewModel$1, reason: invalid class name */
    public final class AnonymousClass1 implements FutureCallback {
        public /* synthetic */ AppClipsViewModel this$0;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
            Log.e("AppClipsViewModel", "Error querying for Backlinks data", th);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            List list = (List) obj;
            AppClipsViewModel appClipsViewModel = this.this$0;
            if (list == null || list.isEmpty()) {
                return;
            }
            appClipsViewModel.mBacklinksLiveData.setValue(list);
            appClipsViewModel.mSelectedBacklinksLiveData.setValue((InternalBacklinksData) list.get(0));
        }
    }

    public static Intent getMainLauncherIntentForTask(PackageManager packageManager, String str) {
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(str);
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveInfoResolveActivity != null) {
            intent.setComponent(resolveInfoResolveActivity.getComponentInfo().getComponentName());
        }
        return intent;
    }

    public LiveData getBacklinksLiveData() {
        return this.mBacklinksLiveData;
    }

    public LiveData getErrorLiveData() {
        return this.mErrorLiveData;
    }

    public final BacklinkDisplayInfo getInfoThatResolvesIntent(Intent intent, InternalTaskInfo internalTaskInfo) {
        PackageManager packageManager = internalTaskInfo.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        if (listQueryIntentActivities.isEmpty()) {
            DebugLogger.INSTANCE.logcatMessage(this, new AppClipsViewModel$$ExternalSyntheticLambda0(6));
            return null;
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        if (activityInfo == null) {
            DebugLogger.INSTANCE.logcatMessage(this, new AppClipsViewModel$$ExternalSyntheticLambda0(7));
            return null;
        }
        if (getMainLauncherIntentForTask(packageManager, activityInfo.packageName).resolveActivity(packageManager) != null) {
            return new BacklinkDisplayInfo(InternalBacklinksDataKt.getAppIcon(activityInfo, packageManager), InternalBacklinksDataKt.getAppName(activityInfo, packageManager));
        }
        DebugLogger.INSTANCE.logcatMessage(this, new AppClipsViewModel$$ExternalSyntheticLambda0(8));
        return null;
    }

    public LiveData getResultLiveData() {
        return this.mResultLiveData;
    }

    public LiveData getScreenshot() {
        return this.mScreenshotLiveData;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements ViewModelProvider.Factory {
        public final AppClipsCrossProcessHelper mAppClipsCrossProcessHelper;
        public final AssistContentRequester mAssistContentRequester;
        public final IActivityTaskManager mAtmService;
        public final Executor mBgExecutor;
        public final Context mContext;
        public final ImageExporter mImageExporter;
        public final Executor mMainExecutor;

        public Factory(AppClipsCrossProcessHelper appClipsCrossProcessHelper, ImageExporter imageExporter, IActivityTaskManager iActivityTaskManager, AssistContentRequester assistContentRequester, Context context, Executor executor, Executor executor2) {
            this.mAppClipsCrossProcessHelper = appClipsCrossProcessHelper;
            this.mImageExporter = imageExporter;
            this.mAtmService = iActivityTaskManager;
            this.mAssistContentRequester = assistContentRequester;
            this.mContext = context;
            this.mMainExecutor = executor;
            this.mBgExecutor = executor2;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls) {
            if (cls != AppClipsViewModel.class) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
            IActivityTaskManager iActivityTaskManager = this.mAtmService;
            Context context = this.mContext;
            Executor executor = this.mMainExecutor;
            Executor executor2 = this.mBgExecutor;
            AppClipsViewModel appClipsViewModel = new AppClipsViewModel();
            appClipsViewModel.mAppClipsCrossProcessHelper = this.mAppClipsCrossProcessHelper;
            appClipsViewModel.mImageExporter = this.mImageExporter;
            appClipsViewModel.mAtmService = iActivityTaskManager;
            appClipsViewModel.mAssistContentRequester = this.mAssistContentRequester;
            appClipsViewModel.mContext = context;
            appClipsViewModel.mMainExecutor = executor;
            appClipsViewModel.mBgExecutor = executor2;
            appClipsViewModel.mScreenshotLiveData = new MutableLiveData();
            appClipsViewModel.mResultLiveData = new MutableLiveData();
            appClipsViewModel.mErrorLiveData = new MutableLiveData();
            appClipsViewModel.mBacklinksLiveData = new MutableLiveData();
            appClipsViewModel.mSelectedBacklinksLiveData = new MutableLiveData();
            VarHandle.storeStoreFence();
            return appClipsViewModel;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return super.create(cls, creationExtras);
        }
    }
}
