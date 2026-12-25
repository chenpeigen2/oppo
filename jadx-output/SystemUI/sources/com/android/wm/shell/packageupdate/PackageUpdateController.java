package com.android.wm.shell.packageupdate;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.FileUriExposedException;
import android.os.IBinder;
import android.os.UserHandle;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PackageUpdateController implements ShellTaskOrganizer.PackageUpdateListener {
    private final Optional<DesktopModeWindowDecorViewModel> desktopModeWindowDecorViewModel;
    private final CoroutineScope mainImmediateScope;
    private final PackageManager packageManager;
    private final PackageUpdateTransitionHandler packageUpdateTransitionHandler;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final Transitions transitions;
    private final UserProfileContexts userProfileContexts;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.packageupdate.PackageUpdateController$getName$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C18901(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PackageUpdateController.this.getName(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.packageupdate.PackageUpdateController$onPackageUpdateRequested$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<ActivityManager.RunningTaskInfo> $updatingTasks;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ PackageUpdateController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<? extends ActivityManager.RunningTaskInfo> list, PackageUpdateController packageUpdateController, Continuation continuation) {
            super(2, continuation);
            this.$updatingTasks = list;
            this.this$0 = packageUpdateController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$updatingTasks, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00fe  */
        /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Iterable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00d7 -> B:21:0x00de). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.packageupdate.PackageUpdateController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public PackageUpdateController(Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ShellInit shellInit, UserProfileContexts userProfileContexts, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Optional<DesktopModeWindowDecorViewModel> optional, PackageUpdateTransitionHandler packageUpdateTransitionHandler, PackageManager packageManager, @ShellMainThreadImmediate CoroutineScope coroutineScope) {
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.userProfileContexts = userProfileContexts;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.desktopModeWindowDecorViewModel = optional;
        this.packageUpdateTransitionHandler = packageUpdateTransitionHandler;
        this.packageManager = packageManager;
        this.mainImmediateScope = coroutineScope;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.packageupdate.PackageUpdateController.1
            @Override // java.lang.Runnable
            public final void run() {
                PackageUpdateController.this.onInit();
            }
        }, this);
    }

    private final void launchBaseIntent(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i = runningTaskInfo.userId;
        UserHandle userHandleOf = UserHandle.of(i);
        Context context = this.userProfileContexts.get(i);
        Intent intent = runningTaskInfo.baseIntent;
        Intent intent2 = new Intent();
        intent2.setComponent(intent.getComponent());
        intent2.setAction(intent.getAction());
        intent2.addFlags(32768);
        PackageUpdateControllerExt.tryAddOplusMultiAppSkipChooserFlag(intent2);
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            Iterator<T> it = categories.iterator();
            while (it.hasNext()) {
                intent2.addCategory((String) it.next());
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        Uri data = intent.getData();
        String type = intent.getType();
        if (data != null && type != null) {
            intent2.setDataAndType(data, type);
        } else if (data != null) {
            intent2.setData(data);
        } else if (type != null) {
            intent2.setType(type);
        }
        try {
            Uri data2 = intent2.getData();
            if (data2 != null) {
                data2.checkFileUriExposed("PackageUpdateController.launchBaseIntent");
            }
            if (this.packageManager.resolveActivityAsUser(intent2, 0, runningTaskInfo.userId) == null) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: Intent %s did not resolve, removing the task %d instead. ", new Object[]{intent2, Integer.valueOf(runningTaskInfo.taskId)});
                windowContainerTransaction.removeTask(runningTaskInfo.token);
                return;
            }
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            activityOptionsMakeBasic.setLaunchTaskId(runningTaskInfo.taskId);
            activityOptionsMakeBasic.setAvoidMoveToFront();
            windowContainerTransaction.sendPendingIntent(PendingIntent.getActivityAsUser(context, 0, intent2, 67108864, null, userHandleOf), new Intent(), activityOptionsMakeBasic.toBundle());
        } catch (FileUriExposedException unused) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: task %d contains exposed file Uri, removing the task instead.", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
            windowContainerTransaction.removeTask(runningTaskInfo.token);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchPlaceholderInTask(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, Bitmap bitmap, CharSequence charSequence) {
        int i = runningTaskInfo.userId;
        UserHandle userHandleOf = UserHandle.of(i);
        Context orCreate = this.userProfileContexts.getOrCreate(i);
        Intent intentCreateIntent = PackageUpdateActivity.Companion.createIntent(orCreate, i, runningTaskInfo.taskId, bitmap, charSequence);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsMakeBasic.setLaunchTaskId(runningTaskInfo.taskId);
        activityOptionsMakeBasic.setAvoidMoveToFront();
        windowContainerTransaction.sendPendingIntent(PendingIntent.getActivityAsUser(orCreate, 0, intentCreateIntent, 201326592, null, userHandleOf), intentCreateIntent, activityOptionsMakeBasic.toBundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onPackageUpdateFinished$lambda$1(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return String.valueOf(runningTaskInfo.taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onPackageUpdateRequested$lambda$0(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return String.valueOf(runningTaskInfo.taskId);
    }

    public final Object getIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        if (!this.desktopModeWindowDecorViewModel.isPresent() || !this.desktopModeWindowDecorViewModel.get().hasWindowDecoration(runningTaskInfo.taskId)) {
            return null;
        }
        Object veilIcon = this.taskResourceLoader.getVeilIcon(runningTaskInfo, continuation);
        return veilIcon == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? veilIcon : (Bitmap) veilIcon;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getName(android.app.ActivityManager.RunningTaskInfo r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.wm.shell.packageupdate.PackageUpdateController.C18901
            if (r0 == 0) goto L13
            r0 = r7
            com.android.wm.shell.packageupdate.PackageUpdateController$getName$1 r0 = (com.android.wm.shell.packageupdate.PackageUpdateController.C18901) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.packageupdate.PackageUpdateController$getName$1 r0 = new com.android.wm.shell.packageupdate.PackageUpdateController$getName$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r5 = r0.L$1
            com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel r5 = (com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel) r5
            java.lang.Object r5 = r0.L$0
            android.app.ActivityManager$RunningTaskInfo r5 = (android.app.ActivityManager.RunningTaskInfo) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6a
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Optional<com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel> r7 = r5.desktopModeWindowDecorViewModel
            boolean r7 = r7.isPresent()
            if (r7 == 0) goto L73
            java.util.Optional<com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel> r7 = r5.desktopModeWindowDecorViewModel
            java.lang.Object r7 = r7.get()
            com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel r7 = (com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel) r7
            int r2 = r6.taskId
            boolean r2 = r7.hasWindowDecoration(r2)
            if (r2 == 0) goto L73
            com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader r5 = r5.taskResourceLoader
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r2
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r7 = r5.getNameAndHeaderIcon(r6, r0)
            if (r7 != r1) goto L6a
            return r1
        L6a:
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r5 = r7.getFirst()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            return r5
        L73:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.packageupdate.PackageUpdateController.getName(android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onInit() {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: onInit", new Object[0]);
        this.shellTaskOrganizer.addPackageUpdateListener(this);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.PackageUpdateListener
    public void onPackageUpdateFinished(List<? extends ActivityManager.RunningTaskInfo> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List<? extends ActivityManager.RunningTaskInfo> list2 = list;
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: onPackageUpdateFinished for task: [%s]", new Object[]{CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, new PackageUpdateController$$ExternalSyntheticLambda0(0), 31)});
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        for (ActivityManager.RunningTaskInfo runningTaskInfo : list2) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: task %d, launching the base intent and removing placeholder. ", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
            launchBaseIntent(windowContainerTransaction, runningTaskInfo);
        }
        IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransaction, this.packageUpdateTransitionHandler);
        PackageUpdateTransitionHandler packageUpdateTransitionHandler = this.packageUpdateTransitionHandler;
        iBinderStartTransition.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it.next()).taskId));
        }
        packageUpdateTransitionHandler.registerExpectedTaskIds(iBinderStartTransition, linkedHashSet);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.PackageUpdateListener
    public void onPackageUpdateRequested(List<? extends ActivityManager.RunningTaskInfo> list) {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: onPackageUpdateRequested for task: [%s]", new Object[]{CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, new PackageUpdateController$$ExternalSyntheticLambda0(1), 31)});
        BuildersKt.launch$default(this.mainImmediateScope, null, null, new AnonymousClass2(list, this, null), 3);
    }

    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: Setting handlePackageUpdate for task: %d", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
        if (runningTaskInfo.getActivityType() == 2) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setHandlePackageUpdateForRootContainer(runningTaskInfo.token, true);
        this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PACKAGE_UPDATE, "PackageUpdateController: Removing handlePackageUpdate for task: %d", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
        if (runningTaskInfo.getActivityType() == 2) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setHandlePackageUpdateForRootContainer(runningTaskInfo.token, false);
        this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
    }
}
