package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.app.assist.AssistContent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.net.Uri;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import android.util.SparseArray;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.apptoweb.data.AppToWebDatastoreRepository;
import com.android.wm.shell.apptoweb.data.AppToWebProto;
import com.android.wm.shell.apptoweb.data.AppToWebUserRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppToWebRepositoryImpl implements ShellTaskOrganizer.TaskVanishedListener, AppToWebRepository {
    private static final String TAG = "AppToWebRepository";
    private SparseArray<TaskAppToWebData> appToWebDataByTask;
    private final AppToWebDatastoreRepository appToWebDatastoreRepository;
    private final AppToWebShellCommandHandler appToWebShellCommandHandler;
    private final AssistContentRequester assistContentRequester;
    private final CoroutineScope bgCoroutineScope;
    private final Context context;
    private Map<Integer, Set<String>> firstRunPromptAckedPackagesByUserId;
    private final Set<Integer> firstRunPromptShownByTaskId;
    private final AppToWebGenericLinksParser genericLinksParser;
    private final LauncherApps launcherApps;
    private final AppToWebRepositoryImpl$launcherAppsCallback$1 launcherAppsCallback;
    private final CoroutineScope mainCoroutineScope;
    private final ShellTaskOrganizer shellTaskOrganizer;
    public static final Companion Companion = new Companion(null);
    private static final boolean ALWAYS_SHOW_APP_TO_WEB_FIRST_RUN_PROMPT_FOR_TESTING = SystemProperties.getBoolean("persist.wm.debug.always_show_app_to_web_first_run_prompt_for_testing", false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$getAppToWebIntent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17771 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C17771(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppToWebRepositoryImpl.this.getAppToWebIntent(null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17781 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C17781(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppToWebRepositoryImpl.this.isBrowserSessionAvailable(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$onInit$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17791 extends SuspendLambda implements Function2 {
        int label;

        public C17791(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppToWebRepositoryImpl.this.new C17791(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C17791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppToWebDatastoreRepository appToWebDatastoreRepository = AppToWebRepositoryImpl.this.appToWebDatastoreRepository;
                this.label = 1;
                obj = appToWebDatastoreRepository.getAppToWebProto(this);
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
            AppToWebProto appToWebProto = (AppToWebProto) obj;
            if (appToWebProto == null) {
                return Unit.INSTANCE;
            }
            Map<Integer, AppToWebUserRepository> appToWebRepoByUserMap = appToWebProto.getAppToWebRepoByUserMap();
            AppToWebRepositoryImpl appToWebRepositoryImpl = AppToWebRepositoryImpl.this;
            for (Map.Entry<Integer, AppToWebUserRepository> entry : appToWebRepoByUserMap.entrySet()) {
                appToWebRepositoryImpl.firstRunPromptAckedPackagesByUserId.put(entry.getKey(), CollectionsKt___CollectionsKt.toMutableSet(entry.getValue().getFirstRunPromptAckedPackagesList()));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$persistFirstRunPromptAckedPackages$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17801 extends SuspendLambda implements Function2 {
        int label;

        public C17801(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppToWebRepositoryImpl.this.new C17801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C17801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AppToWebDatastoreRepository appToWebDatastoreRepository = AppToWebRepositoryImpl.this.appToWebDatastoreRepository;
                    Map<Integer, Set<String>> map = AppToWebRepositoryImpl.this.firstRunPromptAckedPackagesByUserId;
                    this.label = 1;
                    Object objUpdateFirstRunPromptAckedPackages = appToWebDatastoreRepository.updateFirstRunPromptAckedPackages(map, this);
                    this = objUpdateFirstRunPromptAckedPackages;
                    if (objUpdateFirstRunPromptAckedPackages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception e) {
                AppToWebRepositoryImpl.this.logE("An exception occurred while updating the app-to-web repository \n%s", e.getStackTrace());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$launcherAppsCallback$1] */
    public AppToWebRepositoryImpl(Context context, AssistContentRequester assistContentRequester, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebDatastoreRepository appToWebDatastoreRepository, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, ShellTaskOrganizer shellTaskOrganizer, LauncherApps launcherApps, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler) {
        this.context = context;
        this.assistContentRequester = assistContentRequester;
        this.genericLinksParser = appToWebGenericLinksParser;
        this.appToWebDatastoreRepository = appToWebDatastoreRepository;
        this.mainCoroutineScope = coroutineScope;
        this.bgCoroutineScope = coroutineScope2;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.launcherApps = launcherApps;
        AppToWebShellCommandHandler appToWebShellCommandHandler = new AppToWebShellCommandHandler(this, shellController);
        this.appToWebShellCommandHandler = appToWebShellCommandHandler;
        this.appToWebDataByTask = new SparseArray<>();
        this.firstRunPromptShownByTaskId = new LinkedHashSet();
        this.firstRunPromptAckedPackagesByUserId = new LinkedHashMap();
        this.launcherAppsCallback = new LauncherApps.Callback() { // from class: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$launcherAppsCallback$1
            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageAdded(String str, UserHandle userHandle) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageChanged(String str, UserHandle userHandle) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageRemoved(String str, UserHandle userHandle) {
                Set set = (Set) this.this$0.firstRunPromptAckedPackagesByUserId.get(Integer.valueOf(userHandle.getIdentifier()));
                if (Intrinsics.areEqual(set != null ? Boolean.valueOf(set.remove(str)) : null, Boolean.TRUE)) {
                    this.this$0.persistFirstRunPromptAckedPackages();
                }
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
                if (z) {
                    return;
                }
                int identifier = userHandle.getIdentifier();
                AppToWebRepositoryImpl appToWebRepositoryImpl = this.this$0;
                boolean z2 = false;
                for (String str : strArr) {
                    Set set = (Set) appToWebRepositoryImpl.firstRunPromptAckedPackagesByUserId.get(Integer.valueOf(identifier));
                    if (set != null && set.remove(str)) {
                        z2 = true;
                    }
                }
                if (z2) {
                    this.this$0.persistFirstRunPromptAckedPackages();
                }
            }
        };
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.1
            @Override // java.lang.Runnable
            public final void run() {
                AppToWebRepositoryImpl.this.onInit();
            }
        }, this);
        shellCommandHandler.addCommandCallback("apptoweb", appToWebShellCommandHandler, this);
    }

    private final Intent getAppIntent(ActivityManager.RunningTaskInfo runningTaskInfo, Uri uri) {
        if (uri == null) {
            return null;
        }
        return AppToWebUtils.getAppIntent(uri, this.context.getPackageManager(), runningTaskInfo.userId);
    }

    private final Intent getBrowserIntent(ActivityManager.RunningTaskInfo runningTaskInfo, Uri uri, Uri uri2) {
        TaskAppToWebData orCreateTaskData = getOrCreateTaskData(runningTaskInfo.taskId);
        if (uri == null) {
            if (isCapturedLinkAvailable(runningTaskInfo.taskId)) {
                CapturedLink capturedLink = orCreateTaskData.getCapturedLink();
                uri = capturedLink != null ? capturedLink.getUri() : null;
            } else {
                uri = uri2;
            }
            if (uri == null) {
                return null;
            }
        }
        return AppToWebUtils.getBrowserIntent(uri, this.context.getPackageManager(), runningTaskInfo.userId);
    }

    private final Uri getGenericLink(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String genericLink;
        logD("Updating generic link for task %d", Integer.valueOf(runningTaskInfo.taskId));
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null || (genericLink = this.genericLinksParser.getGenericLink(componentName.getPackageName())) == null) {
            return null;
        }
        return Uri.parse(genericLink);
    }

    private final TaskAppToWebData getOrCreateTaskData(int i) {
        TaskAppToWebData taskAppToWebData = this.appToWebDataByTask.get(i);
        if (taskAppToWebData != null) {
            return taskAppToWebData;
        }
        TaskAppToWebData taskAppToWebData2 = new TaskAppToWebData(null, 0L, 3, null);
        this.appToWebDataByTask.set(i, taskAppToWebData2);
        return taskAppToWebData2;
    }

    private final boolean isFirstRunPromptSupportedOnDevice() {
        return this.context.getResources().getBoolean(R.bool.config_appToWebActivePrompting) || ALWAYS_SHOW_APP_TO_WEB_FIRST_RUN_PROMPT_FOR_TESTING;
    }

    private final boolean isPackageInFirstRunPromptExemptList(String str) {
        return ArraysKt___ArraysKt.contains(this.context.getResources().getStringArray(R.array.config_appToWebFirstRunPromptExemptPackages), str);
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellTaskOrganizer.addTaskVanishedListener(this);
        if (isFirstRunPromptSupportedOnDevice()) {
            this.launcherApps.registerCallback(this.launcherAppsCallback);
            BuildersKt.launch$default(this.mainCoroutineScope, null, null, new C17791(null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistFirstRunPromptAckedPackages() {
        BuildersKt.launch$default(this.bgCoroutineScope, null, null, new C17801(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object requestAssistContent(AssistContentRequester assistContentRequester, int i, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        assistContentRequester.requestAssistContent(i, new AssistContentRequester.Callback() { // from class: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$requestAssistContent$2$1
            @Override // com.android.wm.shell.apptoweb.AssistContentRequester.Callback
            public final void onAssistContentAvailable(AssistContent assistContent) {
                safeContinuation.resumeWith(Result.m10817constructorimpl(assistContent));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public void clearAllFirstRunPromptAckedPackages(int i) {
        Set<String> set = this.firstRunPromptAckedPackagesByUserId.get(Integer.valueOf(i));
        if (set != null) {
            set.clear();
        }
        persistFirstRunPromptAckedPackages();
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public void clearFirstRunPromptAckedPackages(int i, String str) {
        Set<String> set = this.firstRunPromptAckedPackagesByUserId.get(Integer.valueOf(i));
        if (set != null) {
            set.remove(str);
        }
        persistFirstRunPromptAckedPackages();
    }

    public final void dump(PrintWriter printWriter, String str) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, " ", str);
        indentingPrintWriter.increaseIndent();
        SparseArray<TaskAppToWebData> sparseArray = this.appToWebDataByTask;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            TaskAppToWebData taskAppToWebDataValueAt = sparseArray.valueAt(i);
            indentingPrintWriter.println("AppToWebRepository for task#" + iKeyAt);
            indentingPrintWriter.increaseIndent();
            indentingPrintWriter.println("CapturedLink=" + taskAppToWebDataValueAt.getCapturedLink());
            indentingPrintWriter.println("EducationRequestTimestamp=" + taskAppToWebDataValueAt.getEducationRequestTimestamp());
            indentingPrintWriter.decreaseIndent();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAppToWebIntent(android.app.ActivityManager.RunningTaskInfo r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.C17771
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$getAppToWebIntent$1 r0 = (com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.C17771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$getAppToWebIntent$1 r0 = new com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$getAppToWebIntent$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L30
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$0
            android.app.ActivityManager$RunningTaskInfo r6 = (android.app.ActivityManager.RunningTaskInfo) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r6.taskId
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r2 = "Updating browser links for task %d"
            r5.logD(r2, r8)
            com.android.wm.shell.apptoweb.AssistContentRequester r8 = r5.assistContentRequester
            int r2 = r6.taskId
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r8 = r5.requestAssistContent(r8, r2, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            android.app.assist.AssistContent r8 = (android.app.assist.AssistContent) r8
            if (r8 == 0) goto L61
            android.net.Uri r3 = com.android.wm.shell.apptoweb.AppToWebUtils.getSessionWebUri(r8)
        L61:
            if (r7 == 0) goto L68
            android.content.Intent r5 = r5.getAppIntent(r6, r3)
            return r5
        L68:
            android.net.Uri r7 = r5.getGenericLink(r6)
            android.content.Intent r5 = r5.getBrowserIntent(r6, r3, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.getAppToWebIntent(android.app.ActivityManager$RunningTaskInfo, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isBrowserSessionAvailable(android.app.ActivityManager.RunningTaskInfo r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.C17781
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1 r0 = (com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.C17781) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1 r0 = new com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 != r5) goto L2f
            java.lang.Object r6 = r0.L$0
            android.app.ActivityManager$RunningTaskInfo r6 = (android.app.ActivityManager.RunningTaskInfo) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.taskId
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r2 = "Checking for valid browser session for task %d"
            r6.logD(r2, r8)
            android.content.Context r8 = r6.context
            android.content.pm.PackageManager r8 = r8.getPackageManager()
            int r2 = r7.userId
            java.lang.String r8 = r8.getDefaultBrowserPackageNameAsUser(r2)
            if (r8 != 0) goto L5a
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r6
        L5a:
            int r8 = r7.taskId
            boolean r8 = r6.isCapturedLinkAvailable(r8)
            if (r8 != 0) goto L8c
            android.net.Uri r8 = r6.getGenericLink(r7)
            if (r8 == 0) goto L69
            goto L8c
        L69:
            com.android.wm.shell.apptoweb.AssistContentRequester r8 = r6.assistContentRequester
            int r2 = r7.taskId
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.requestAssistContent(r8, r2, r0)
            if (r8 != r1) goto L7c
            return r1
        L7c:
            android.app.assist.AssistContent r8 = (android.app.assist.AssistContent) r8
            if (r8 == 0) goto L84
            android.net.Uri r3 = com.android.wm.shell.apptoweb.AppToWebUtils.getSessionWebUri(r8)
        L84:
            if (r3 == 0) goto L87
            r4 = r5
        L87:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r6
        L8c:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.isBrowserSessionAvailable(android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public boolean isCapturedLinkAvailable(int i) {
        if (getOrCreateTaskData(i).getCapturedLink() == null) {
            return false;
        }
        return !r0.getUsed();
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public boolean isFirstRunPromptShown(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.firstRunPromptShownByTaskId.contains(Integer.valueOf(runningTaskInfo.taskId));
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public void onCapturedLinkUsed(int i) {
        CapturedLink capturedLink = getOrCreateTaskData(i).getCapturedLink();
        if (capturedLink != null) {
            capturedLink.setUsed();
        }
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public void onFirstRunPromptAcked(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String packageName;
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            return;
        }
        this.firstRunPromptAckedPackagesByUserId.putIfAbsent(Integer.valueOf(runningTaskInfo.userId), new LinkedHashSet());
        Set<String> set = this.firstRunPromptAckedPackagesByUserId.get(Integer.valueOf(runningTaskInfo.userId));
        if (set == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(runningTaskInfo.userId, "firstRunPromptAckedPackagesByUserId must be non-null for userId "));
        } else {
            set.add(packageName);
            persistFirstRunPromptAckedPackages();
        }
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public void onFirstRunPromptShown(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.firstRunPromptShownByTaskId.add(Integer.valueOf(runningTaskInfo.taskId));
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("Task %d is vanishing. Removing task data from repository", Integer.valueOf(runningTaskInfo.taskId));
        this.appToWebDataByTask.remove(runningTaskInfo.taskId);
        this.firstRunPromptShownByTaskId.remove(Integer.valueOf(runningTaskInfo.taskId));
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public void setCapturedLink(int i, Uri uri, long j) {
        TaskAppToWebData orCreateTaskData = getOrCreateTaskData(i);
        CapturedLink capturedLink = orCreateTaskData.getCapturedLink();
        if (capturedLink == null || capturedLink.getTimeStamp() != j) {
            orCreateTaskData.setCapturedLink(new CapturedLink(uri, j));
        }
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public boolean shouldShowFirstRunPrompt(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String packageName;
        String packageName2;
        if (!isFirstRunPromptSupportedOnDevice() || runningTaskInfo.capturedLink == null) {
            return false;
        }
        if (isFirstRunPromptShown(runningTaskInfo)) {
            logD("Prompt already shown for task %d", Integer.valueOf(runningTaskInfo.taskId));
            return false;
        }
        Intent intent = runningTaskInfo.baseIntent;
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getFlags()) : null;
        if (numValueOf != null && (numValueOf.intValue() & 1024) != 0) {
            logD("Intent sender prefers non-browser for task %d", Integer.valueOf(runningTaskInfo.taskId));
            return false;
        }
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName != null && (packageName = componentName.getPackageName()) != null) {
            if (AppToWebUtils.isBrowserApp(this.context, packageName, runningTaskInfo.userId)) {
                logD("Browser app %s is not the target for task %d (top)", packageName, Integer.valueOf(runningTaskInfo.taskId));
                return false;
            }
            ComponentName componentName2 = runningTaskInfo.baseActivity;
            if (componentName2 != null && (packageName2 = componentName2.getPackageName()) != null) {
                if (AppToWebUtils.isBrowserApp(this.context, packageName2, runningTaskInfo.userId)) {
                    logD("Browser app %s is not the target for task %d (base)", packageName2, Integer.valueOf(runningTaskInfo.taskId));
                    return false;
                }
                if (ALWAYS_SHOW_APP_TO_WEB_FIRST_RUN_PROMPT_FOR_TESTING) {
                    logD("Debug option enabled. Always showing prompt for task %d", Integer.valueOf(runningTaskInfo.taskId));
                    return true;
                }
                Set<String> set = this.firstRunPromptAckedPackagesByUserId.get(Integer.valueOf(runningTaskInfo.userId));
                if (set != null ? set.contains(packageName) : false) {
                    logD("Prompt already acknowledged for task %d", Integer.valueOf(runningTaskInfo.taskId));
                    return false;
                }
                if (isPackageInFirstRunPromptExemptList(packageName)) {
                    logD("Package %s is in the exempt list for task %d", packageName, Integer.valueOf(runningTaskInfo.taskId));
                    return false;
                }
                logD("Showing prompt for task %s, topPackageName=%s", runningTaskInfo, packageName);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public boolean updateAppToWebEducationRequestTimestamp(int i, long j) {
        TaskAppToWebData orCreateTaskData = getOrCreateTaskData(i);
        if (j == 0 || j == orCreateTaskData.getEducationRequestTimestamp()) {
            return false;
        }
        logD("Updating education request timestamp with timestamp %d for task %d", Long.valueOf(j), Integer.valueOf(i));
        orCreateTaskData.setEducationRequestTimestamp(j);
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class CapturedLink {
        private final long timeStamp;
        private final Uri uri;
        private boolean used;

        public CapturedLink(Uri uri, long j) {
            this.uri = uri;
            this.timeStamp = j;
        }

        public static /* synthetic */ CapturedLink copy$default(CapturedLink capturedLink, Uri uri, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = capturedLink.uri;
            }
            if ((i & 2) != 0) {
                j = capturedLink.timeStamp;
            }
            return capturedLink.copy(uri, j);
        }

        public final Uri component1() {
            return this.uri;
        }

        public final long component2() {
            return this.timeStamp;
        }

        public final CapturedLink copy(Uri uri, long j) {
            return new CapturedLink(uri, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CapturedLink)) {
                return false;
            }
            CapturedLink capturedLink = (CapturedLink) obj;
            return Intrinsics.areEqual(this.uri, capturedLink.uri) && this.timeStamp == capturedLink.timeStamp;
        }

        public final long getTimeStamp() {
            return this.timeStamp;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final boolean getUsed() {
            return this.used;
        }

        public int hashCode() {
            return Long.hashCode(this.timeStamp) + (this.uri.hashCode() * 31);
        }

        public final void setUsed() {
            this.used = true;
        }

        public String toString() {
            return "CapturedLink(uri=" + this.uri + ", timeStamp=" + this.timeStamp + ")";
        }

        public final void setUsed(boolean z) {
            this.used = z;
        }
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class TaskAppToWebData {
        private CapturedLink capturedLink;
        private long educationRequestTimestamp;

        public /* synthetic */ TaskAppToWebData(CapturedLink capturedLink, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : capturedLink, (i & 2) != 0 ? 0L : j);
        }

        public static /* synthetic */ TaskAppToWebData copy$default(TaskAppToWebData taskAppToWebData, CapturedLink capturedLink, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                capturedLink = taskAppToWebData.capturedLink;
            }
            if ((i & 2) != 0) {
                j = taskAppToWebData.educationRequestTimestamp;
            }
            return taskAppToWebData.copy(capturedLink, j);
        }

        public final CapturedLink component1() {
            return this.capturedLink;
        }

        public final long component2() {
            return this.educationRequestTimestamp;
        }

        public final TaskAppToWebData copy(CapturedLink capturedLink, long j) {
            return new TaskAppToWebData(capturedLink, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskAppToWebData)) {
                return false;
            }
            TaskAppToWebData taskAppToWebData = (TaskAppToWebData) obj;
            return Intrinsics.areEqual(this.capturedLink, taskAppToWebData.capturedLink) && this.educationRequestTimestamp == taskAppToWebData.educationRequestTimestamp;
        }

        public final CapturedLink getCapturedLink() {
            return this.capturedLink;
        }

        public final long getEducationRequestTimestamp() {
            return this.educationRequestTimestamp;
        }

        public int hashCode() {
            CapturedLink capturedLink = this.capturedLink;
            return Long.hashCode(this.educationRequestTimestamp) + ((capturedLink == null ? 0 : capturedLink.hashCode()) * 31);
        }

        public final void setCapturedLink(CapturedLink capturedLink) {
            this.capturedLink = capturedLink;
        }

        public final void setEducationRequestTimestamp(long j) {
            this.educationRequestTimestamp = j;
        }

        public String toString() {
            return "TaskAppToWebData(capturedLink=" + this.capturedLink + ", educationRequestTimestamp=" + this.educationRequestTimestamp + ")";
        }

        public TaskAppToWebData(CapturedLink capturedLink, long j) {
            this.capturedLink = capturedLink;
            this.educationRequestTimestamp = j;
        }

        public TaskAppToWebData() {
            this(null, 0L, 3, null);
        }
    }
}
