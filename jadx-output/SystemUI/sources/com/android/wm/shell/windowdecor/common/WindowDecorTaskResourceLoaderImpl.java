package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.LocaleList;
import android.os.UserHandle;
import android.util.Slog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.tracing.Trace;
import com.android.internal.annotations.VisibleForTesting;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ShellMainThread
/* loaded from: classes3.dex */
public final class WindowDecorTaskResourceLoaderImpl implements WindowDecorTaskResourceLoader {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AppResourceProvider";
    private final CoroutineDispatcher bgDispatcher;
    private final Set<Integer> existingTasks;
    private final BaseIconFactory headerIconFactory;
    private final IconProvider iconProvider;
    private final HashMap<Integer, LocaleList> localeListOnCache;
    private final Handler mainHandler;
    private final CoroutineDispatcher mainImmediateDispatcher;
    private final CoroutineScope mainScope;
    private final ShellCommandHandler shellCommandHandler;
    private final ShellController shellController;
    private final HashMap<Integer, AppResources> taskToResourceCache;
    private final UserProfileContexts userProfilesContexts;
    private final BaseIconFactory veilIconFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class AppResources {
        private final Bitmap appIcon;
        private final CharSequence appName;
        private final boolean shouldCacheResult;
        private final Bitmap veilIcon;

        public AppResources(CharSequence charSequence, Bitmap bitmap, Bitmap bitmap2, boolean z) {
            this.appName = charSequence;
            this.appIcon = bitmap;
            this.veilIcon = bitmap2;
            this.shouldCacheResult = z;
        }

        public static /* synthetic */ AppResources copy$default(AppResources appResources, CharSequence charSequence, Bitmap bitmap, Bitmap bitmap2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                charSequence = appResources.appName;
            }
            if ((i & 2) != 0) {
                bitmap = appResources.appIcon;
            }
            if ((i & 4) != 0) {
                bitmap2 = appResources.veilIcon;
            }
            if ((i & 8) != 0) {
                z = appResources.shouldCacheResult;
            }
            return appResources.copy(charSequence, bitmap, bitmap2, z);
        }

        public final CharSequence component1() {
            return this.appName;
        }

        public final Bitmap component2() {
            return this.appIcon;
        }

        public final Bitmap component3() {
            return this.veilIcon;
        }

        public final boolean component4() {
            return this.shouldCacheResult;
        }

        public final AppResources copy(CharSequence charSequence, Bitmap bitmap, Bitmap bitmap2, boolean z) {
            return new AppResources(charSequence, bitmap, bitmap2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppResources)) {
                return false;
            }
            AppResources appResources = (AppResources) obj;
            return Intrinsics.areEqual(this.appName, appResources.appName) && Intrinsics.areEqual(this.appIcon, appResources.appIcon) && Intrinsics.areEqual(this.veilIcon, appResources.veilIcon) && this.shouldCacheResult == appResources.shouldCacheResult;
        }

        public final Bitmap getAppIcon() {
            return this.appIcon;
        }

        public final CharSequence getAppName() {
            return this.appName;
        }

        public final boolean getShouldCacheResult() {
            return this.shouldCacheResult;
        }

        public final Bitmap getVeilIcon() {
            return this.veilIcon;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldCacheResult) + ((this.veilIcon.hashCode() + ((this.appIcon.hashCode() + (this.appName.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            CharSequence charSequence = this.appName;
            return "AppResources(appName=" + ((Object) charSequence) + ", appIcon=" + this.appIcon + ", veilIcon=" + this.veilIcon + ", shouldCacheResult=" + this.shouldCacheResult + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new AnonymousClass2(this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
            this.L$0 = windowDecorTaskResourceLoaderImpl;
            this.L$1 = runningTaskInfo;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            windowDecorTaskResourceLoaderImpl.getNameAndHeaderIcon(runningTaskInfo, new Function2() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$2$1$1
                public final void invoke(CharSequence charSequence, Bitmap bitmap) {
                    safeContinuation.resumeWith(Result.m10817constructorimpl(new Pair(charSequence, bitmap)));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((CharSequence) obj2, (Bitmap) obj3);
                    return Unit.INSTANCE;
                }
            });
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getNameAndHeaderIcon$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $callback;
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ActivityManager.RunningTaskInfo runningTaskInfo, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new AnonymousClass3(this.$taskInfo, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                this.label = 1;
                obj = windowDecorTaskResourceLoaderImpl.loadAppResources(runningTaskInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            AppResources appResources = (AppResources) obj;
            if (appResources.getShouldCacheResult()) {
                WindowDecorTaskResourceLoaderImpl.this.getTaskToResourceCache().put(Boxing.boxInt(this.$taskInfo.taskId), appResources);
            }
            WindowDecorTaskResourceLoaderImpl.this.getLocaleListOnCache().put(Boxing.boxInt(this.$taskInfo.taskId), this.$taskInfo.getConfiguration().getLocales());
            this.$callback.invoke(appResources.getAppName(), appResources.getAppIcon());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$getVeilIcon$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C19132 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19132(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new C19132(this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WindowDecorTaskResourceLoaderImpl.this.checkWindowDecorExists(this.$taskInfo);
                AppResources appResources = WindowDecorTaskResourceLoaderImpl.this.getTaskToResourceCache().get(Boxing.boxInt(this.$taskInfo.taskId));
                if (appResources != null) {
                    return appResources.getVeilIcon();
                }
                WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                this.L$0 = SpillingKt.nullOutSpilledVariable(appResources);
                this.label = 1;
                obj = windowDecorTaskResourceLoaderImpl.loadAppResources(runningTaskInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            AppResources appResources2 = (AppResources) obj;
            if (appResources2.getShouldCacheResult()) {
                WindowDecorTaskResourceLoaderImpl.this.getTaskToResourceCache().put(Boxing.boxInt(this.$taskInfo.taskId), appResources2);
            }
            WindowDecorTaskResourceLoaderImpl.this.getLocaleListOnCache().put(Boxing.boxInt(this.$taskInfo.taskId), this.$taskInfo.getConfiguration().getLocales());
            return appResources2.getVeilIcon();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl$loadAppResources$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C19142 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19142(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowDecorTaskResourceLoaderImpl.this.new C19142(this.$taskInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Trace.beginSection("AppResourceProvider#loadAppResources");
            try {
                PackageManager packageManager = WindowDecorTaskResourceLoaderImpl.this.userProfilesContexts.getOrCreate(this.$taskInfo.userId).getPackageManager();
                WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = WindowDecorTaskResourceLoaderImpl.this;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                packageManager.getClass();
                ActivityInfo activityInfo = windowDecorTaskResourceLoaderImpl.getActivityInfo(runningTaskInfo, packageManager);
                CharSequence applicationLabel = packageManager.getApplicationLabel(activityInfo.applicationInfo);
                Drawable icon = WindowDecorTaskResourceLoaderImpl.this.iconProvider.getIcon(activityInfo);
                return new AppResources(applicationLabel, BaseIconFactory.createIconBitmap$default(WindowDecorTaskResourceLoaderImpl.this.headerIconFactory, packageManager.getUserBadgedIcon(icon, WindowDecorTaskResourceLoaderImpl.this.userHandle(this.$taskInfo)), 1.0f, 0, false, 12, null), WindowDecorTaskResourceLoaderImpl.this.veilIconFactory.createScaledBitmap(icon, 0), true);
            } catch (PackageManager.NameNotFoundException unused) {
                Slog.e(WindowDecorTaskResourceLoaderImpl.TAG, "Failed to get app resources");
                Drawable defaultActivityIcon = WindowDecorTaskResourceLoaderImpl.this.userProfilesContexts.getOrCreate(this.$taskInfo.userId).getPackageManager().getDefaultActivityIcon();
                return new AppResources("", BaseIconFactory.createIconBitmap$default(WindowDecorTaskResourceLoaderImpl.this.headerIconFactory, defaultActivityIcon, 1.0f, 0, false, 12, null), WindowDecorTaskResourceLoaderImpl.this.veilIconFactory.createScaledBitmap(defaultActivityIcon, 0), false);
            } finally {
                android.os.Trace.endSection();
            }
        }
    }

    public WindowDecorTaskResourceLoaderImpl(ShellInit shellInit, ShellController shellController, @ShellMainThread Handler handler, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellBackgroundThread CoroutineDispatcher coroutineDispatcher2, ShellCommandHandler shellCommandHandler, UserProfileContexts userProfileContexts, IconProvider iconProvider, BaseIconFactory baseIconFactory, BaseIconFactory baseIconFactory2) {
        this.shellController = shellController;
        this.mainHandler = handler;
        this.mainScope = coroutineScope;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.bgDispatcher = coroutineDispatcher2;
        this.shellCommandHandler = shellCommandHandler;
        this.userProfilesContexts = userProfileContexts;
        this.iconProvider = iconProvider;
        this.headerIconFactory = baseIconFactory;
        this.veilIconFactory = baseIconFactory2;
        this.taskToResourceCache = new HashMap<>();
        this.existingTasks = new LinkedHashSet();
        this.localeListOnCache = new HashMap<>();
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl.1
            @Override // java.lang.Runnable
            public final void run() {
                WindowDecorTaskResourceLoaderImpl.this.onInit();
            }
        }, this);
    }

    private final void assertMainThread() {
        if (this.mainHandler.getLooper().isCurrentThread()) {
            return;
        }
        Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) this.mainHandler, "Method must be called on ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkWindowDecorExists(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.existingTasks.contains(Integer.valueOf(runningTaskInfo.taskId))) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "Attempt to obtain resource for non-existent decoration of Task="));
    }

    private final ComponentName component(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName component = runningTaskInfo.baseIntent.getComponent();
        component.getClass();
        return component;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        printWriter.println(strM + "appResourceCache=" + this.taskToResourceCache);
        printWriter.println(strM + "existingTasks=" + this.existingTasks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivityInfo getActivityInfo(ActivityManager.RunningTaskInfo runningTaskInfo, PackageManager packageManager) {
        return packageManager.getActivityInfo(component(runningTaskInfo), 0);
    }

    @VisibleForTesting
    public static /* synthetic */ void getLocaleListOnCache$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getTaskToResourceCache$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadAppResources(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new C19142(runningTaskInfo, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                WindowDecorTaskResourceLoaderImpl.this.dump(printWriter, str);
            }
        }, this);
        this.shellController.addUserChangeListener(new UserChangeListener() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl.onInit.2
            @Override // com.android.wm.shell.sysui.UserChangeListener
            public void onUserChanged(int i, Context context) {
                WindowDecorTaskResourceLoaderImpl.this.getTaskToResourceCache().clear();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserHandle userHandle(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return UserHandle.of(runningTaskInfo.userId);
    }

    public final HashMap<Integer, LocaleList> getLocaleListOnCache() {
        return this.localeListOnCache;
    }

    @Override // com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader
    public void getNameAndHeaderIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Function2 function2) {
        assertMainThread();
        checkWindowDecorExists(runningTaskInfo);
        AppResources appResources = this.taskToResourceCache.get(Integer.valueOf(runningTaskInfo.taskId));
        LocaleList localeList = this.localeListOnCache.get(Integer.valueOf(runningTaskInfo.taskId));
        if (appResources == null || !runningTaskInfo.getConfiguration().getLocales().equals(localeList)) {
            BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass3(runningTaskInfo, function2, null), 3);
        } else {
            function2.invoke(appResources.getAppName(), appResources.getAppIcon());
        }
    }

    public final HashMap<Integer, AppResources> getTaskToResourceCache() {
        return this.taskToResourceCache;
    }

    @Override // com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader
    public Object getVeilIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        return BuildersKt.withContext(this.mainImmediateDispatcher, new C19132(runningTaskInfo, null), continuation);
    }

    @Override // com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader
    public void onWindowDecorClosed(ActivityManager.RunningTaskInfo runningTaskInfo) {
        assertMainThread();
        this.existingTasks.remove(Integer.valueOf(runningTaskInfo.taskId));
        this.taskToResourceCache.remove(Integer.valueOf(runningTaskInfo.taskId));
        this.localeListOnCache.remove(Integer.valueOf(runningTaskInfo.taskId));
    }

    @Override // com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader
    public void onWindowDecorCreated(ActivityManager.RunningTaskInfo runningTaskInfo) {
        assertMainThread();
        this.existingTasks.add(Integer.valueOf(runningTaskInfo.taskId));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public WindowDecorTaskResourceLoaderImpl(Context context, ShellInit shellInit, ShellController shellController, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, ShellCommandHandler shellCommandHandler, UserProfileContexts userProfileContexts) {
        this(shellInit, shellController, handler, coroutineScope, coroutineDispatcher, coroutineDispatcher2, shellCommandHandler, userProfileContexts, new IconProvider(context), WindowDecorTaskResourceLoaderImplKt.createIconFactory(context, R.dimen.desktop_mode_caption_icon_radius), WindowDecorTaskResourceLoaderImplKt.createIconFactory(context, R.dimen.desktop_mode_resize_veil_icon_size));
    }

    @Override // com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader
    public Object getNameAndHeaderIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        return BuildersKt.withContext(this.mainImmediateDispatcher, new AnonymousClass2(runningTaskInfo, null), continuation);
    }
}
