package com.android.wm.shell.desktopmode.education;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemProperties;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppHandleEducationController {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "AppHandleEducationController";
    private final AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository;
    private final AppHandleEducationFilter appHandleEducationFilter;
    private final CoroutineScope applicationCoroutineScope;
    private final MainCoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DesktopState desktopState;
    private final int onTertiaryFixedColor;
    private Function1 openHandleMenuCallback;
    private final int tertiaryFixedColor;
    private Function2 toDesktopModeCallback;
    private final WindowDecorCaptionRepository windowDecorCaptionRepository;
    private final DesktopWindowingEducationTooltipController windowingEducationViewController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationController$isAppHandleHintViewed$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationController.this.isAppHandleHintViewed(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationController$isEnterDesktopModeHintViewed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18741(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationController.this.isEnterDesktopModeHintViewed(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationController$isExitDesktopModeHintViewed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18751(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationController.this.isExitDesktopModeHintViewed(this);
        }
    }

    public AppHandleEducationController(Context context, AppHandleEducationFilter appHandleEducationFilter, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipController, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState) {
        this.context = context;
        this.appHandleEducationFilter = appHandleEducationFilter;
        this.appHandleEducationDatastoreRepository = appHandleEducationDatastoreRepository;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        this.windowingEducationViewController = desktopWindowingEducationTooltipController;
        this.applicationCoroutineScope = coroutineScope;
        this.backgroundDispatcher = mainCoroutineDispatcher;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.desktopState = desktopState;
        this.onTertiaryFixedColor = context.getColor(R.color.primary_text_leanback_formwizard_default_dark);
        this.tertiaryFixedColor = context.getColor(R.color.secondary_device_default_settings_light);
        desktopState.canEnterDesktopMode();
    }

    private final int getSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.context.getResources().getDimensionPixelSize(i);
    }

    private final String getString(int i) {
        return this.context.getResources().getString(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isAppHandleHintViewed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.wm.shell.desktopmode.education.AppHandleEducationController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$isAppHandleHintViewed$1 r0 = (com.android.wm.shell.desktopmode.education.AppHandleEducationController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$isAppHandleHintViewed$1 r0 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$isAppHandleHintViewed$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L42
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository r4 = r4.appHandleEducationDatastoreRepository
            kotlinx.coroutines.flow.Flow r4 = r4.getDataStoreFlow()
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r5
            boolean r4 = r5.hasAppHandleHintViewedTimestampMillis()
            if (r4 == 0) goto L53
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$Companion r4 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.Companion
            boolean r4 = r4.getFORCE_SHOW_DESKTOP_MODE_EDUCATION()
            if (r4 != 0) goto L53
            goto L54
        L53:
            r3 = 0
        L54:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationController.isAppHandleHintViewed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCaptionFocused(CaptionState captionState) {
        return captionState.isFocused();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isEnterDesktopModeHintViewed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.wm.shell.desktopmode.education.AppHandleEducationController.C18741
            if (r0 == 0) goto L13
            r0 = r5
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$isEnterDesktopModeHintViewed$1 r0 = (com.android.wm.shell.desktopmode.education.AppHandleEducationController.C18741) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$isEnterDesktopModeHintViewed$1 r0 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$isEnterDesktopModeHintViewed$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L42
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository r4 = r4.appHandleEducationDatastoreRepository
            kotlinx.coroutines.flow.Flow r4 = r4.getDataStoreFlow()
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r5
            boolean r4 = r5.hasEnterDesktopModeHintViewedTimestampMillis()
            if (r4 == 0) goto L53
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$Companion r4 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.Companion
            boolean r4 = r4.getFORCE_SHOW_DESKTOP_MODE_EDUCATION()
            if (r4 != 0) goto L53
            goto L54
        L53:
            r3 = 0
        L54:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationController.isEnterDesktopModeHintViewed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isExitDesktopModeHintViewed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.wm.shell.desktopmode.education.AppHandleEducationController.C18751
            if (r0 == 0) goto L13
            r0 = r5
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$isExitDesktopModeHintViewed$1 r0 = (com.android.wm.shell.desktopmode.education.AppHandleEducationController.C18751) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$isExitDesktopModeHintViewed$1 r0 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$isExitDesktopModeHintViewed$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L42
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository r4 = r4.appHandleEducationDatastoreRepository
            kotlinx.coroutines.flow.Flow r4 = r4.getDataStoreFlow()
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r5
            boolean r4 = r5.hasExitDesktopModeHintViewedTimestampMillis()
            if (r4 == 0) goto L53
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$Companion r4 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.Companion
            boolean r4 = r4.getFORCE_SHOW_DESKTOP_MODE_EDUCATION()
            if (r4 != 0) goto L53
            goto L54
        L53:
            r3 = 0
        L54:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationController.isExitDesktopModeHintViewed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean isRtl() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1;
    }

    private final void runIfEducationFeatureEnabled(Function0 function0) {
        this.desktopState.canEnterDesktopMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEducation(CaptionState captionState) {
        CaptionState.AppHandle appHandle = (CaptionState.AppHandle) captionState;
        Rect globalAppHandleBounds = appHandle.getGlobalAppHandleBounds();
        ActivityManager.RunningTaskInfo runningTaskInfo = appHandle.getRunningTaskInfo();
        Point point = new Point((globalAppHandleBounds.width() / 2) + globalAppHandleBounds.left, globalAppHandleBounds.bottom);
        int i = com.android.wm.shell.R.layout.desktop_windowing_education_top_arrow_tooltip;
        int i2 = this.tertiaryFixedColor;
        int i3 = this.onTertiaryFixedColor;
        DesktopWindowingEducationTooltipController.TooltipColorScheme tooltipColorScheme = new DesktopWindowingEducationTooltipController.TooltipColorScheme(i2, i3, i3);
        String string = getString(com.android.wm.shell.R.string.windowing_app_handle_education_tooltip);
        DesktopWindowingEducationTooltipController.TooltipArrowDirection tooltipArrowDirection = DesktopWindowingEducationTooltipController.TooltipArrowDirection.UP;
        AppHandleEducationController$$ExternalSyntheticLambda0 appHandleEducationController$$ExternalSyntheticLambda0 = new AppHandleEducationController$$ExternalSyntheticLambda0(2);
        appHandleEducationController$$ExternalSyntheticLambda0.f$0 = this;
        appHandleEducationController$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        AppHandleEducationController$$ExternalSyntheticLambda0 appHandleEducationController$$ExternalSyntheticLambda02 = new AppHandleEducationController$$ExternalSyntheticLambda0(3);
        appHandleEducationController$$ExternalSyntheticLambda02.f$0 = this;
        appHandleEducationController$$ExternalSyntheticLambda02.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        this.windowingEducationViewController.showEducationTooltip(new DesktopWindowingEducationTooltipController.TooltipEducationViewConfig(i, tooltipColorScheme, point, string, tooltipArrowDirection, appHandleEducationController$$ExternalSyntheticLambda0, appHandleEducationController$$ExternalSyntheticLambda02), runningTaskInfo.taskId);
        this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.APP_HANDLE_EDUCATION_TOOLTIP_SHOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showEducation$lambda$1(AppHandleEducationController appHandleEducationController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        Function1 function1 = appHandleEducationController.openHandleMenuCallback;
        if (function1 == null) {
            function1 = null;
        }
        function1.invoke(Integer.valueOf(runningTaskInfo.taskId));
        appHandleEducationController.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.APP_HANDLE_EDUCATION_TOOLTIP_CLICKED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showEducation$lambda$2(AppHandleEducationController appHandleEducationController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        appHandleEducationController.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.APP_HANDLE_EDUCATION_TOOLTIP_DISMISSED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showExitWindowingTooltip(CaptionState.AppHeader appHeader, Continuation continuation) {
        Rect globalAppChipBounds = appHeader.getGlobalAppChipBounds();
        ActivityManager.RunningTaskInfo runningTaskInfo = appHeader.getRunningTaskInfo();
        Point point = new Point(isRtl() ? globalAppChipBounds.left : globalAppChipBounds.right, (globalAppChipBounds.height() / 2) + globalAppChipBounds.top);
        int i = com.android.wm.shell.R.layout.desktop_windowing_education_horizontal_arrow_tooltip;
        int i2 = this.tertiaryFixedColor;
        int i3 = this.onTertiaryFixedColor;
        DesktopWindowingEducationTooltipController.TooltipColorScheme tooltipColorScheme = new DesktopWindowingEducationTooltipController.TooltipColorScheme(i2, i3, i3);
        String string = getString(com.android.wm.shell.R.string.windowing_desktop_mode_exit_education_tooltip);
        DesktopWindowingEducationTooltipController.TooltipArrowDirection tooltipArrowDirection = DesktopWindowingEducationTooltipController.TooltipArrowDirection.HORIZONTAL;
        AppHandleEducationController$$ExternalSyntheticLambda0 appHandleEducationController$$ExternalSyntheticLambda0 = new AppHandleEducationController$$ExternalSyntheticLambda0(0);
        appHandleEducationController$$ExternalSyntheticLambda0.f$0 = this;
        appHandleEducationController$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        AppHandleEducationController$$ExternalSyntheticLambda0 appHandleEducationController$$ExternalSyntheticLambda02 = new AppHandleEducationController$$ExternalSyntheticLambda0(1);
        appHandleEducationController$$ExternalSyntheticLambda02.f$0 = this;
        appHandleEducationController$$ExternalSyntheticLambda02.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        this.windowingEducationViewController.showEducationTooltip(new DesktopWindowingEducationTooltipController.TooltipEducationViewConfig(i, tooltipColorScheme, point, string, tooltipArrowDirection, appHandleEducationController$$ExternalSyntheticLambda0, appHandleEducationController$$ExternalSyntheticLambda02), runningTaskInfo.taskId);
        this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showExitWindowingTooltip$lambda$5(AppHandleEducationController appHandleEducationController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        Function1 function1 = appHandleEducationController.openHandleMenuCallback;
        if (function1 == null) {
            function1 = null;
        }
        function1.invoke(Integer.valueOf(runningTaskInfo.taskId));
        appHandleEducationController.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showExitWindowingTooltip$lambda$6(AppHandleEducationController appHandleEducationController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        appHandleEducationController.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.EXIT_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showWindowingImageButtonTooltip(CaptionState.AppHandle appHandle, Continuation continuation) {
        int size = getSize(com.android.wm.shell.R.dimen.desktop_mode_handle_menu_app_info_pill_height);
        ActivityManager.RunningTaskInfo runningTaskInfo = appHandle.getRunningTaskInfo();
        int size2 = getSize(com.android.wm.shell.R.dimen.desktop_mode_handle_menu_windowing_pill_height);
        int size3 = getSize(com.android.wm.shell.R.dimen.desktop_mode_handle_menu_width) + getSize(com.android.wm.shell.R.dimen.desktop_mode_handle_menu_pill_spacing_margin);
        int size4 = getSize(com.android.wm.shell.R.dimen.desktop_mode_handle_menu_margin_top) + getSize(com.android.wm.shell.R.dimen.desktop_mode_handle_menu_pill_spacing_margin);
        Rect globalAppHandleBounds = appHandle.getGlobalAppHandleBounds();
        int iWidth = (globalAppHandleBounds.width() / 2) + globalAppHandleBounds.left;
        Point point = new Point(isRtl() ? iWidth - (size3 / 2) : iWidth + (size3 / 2), (size2 / 2) + globalAppHandleBounds.top + size4 + size);
        int i = com.android.wm.shell.R.layout.desktop_windowing_education_horizontal_arrow_tooltip;
        int i2 = this.tertiaryFixedColor;
        int i3 = this.onTertiaryFixedColor;
        DesktopWindowingEducationTooltipController.TooltipColorScheme tooltipColorScheme = new DesktopWindowingEducationTooltipController.TooltipColorScheme(i2, i3, i3);
        String string = getString(com.android.wm.shell.R.string.windowing_desktop_mode_image_button_education_tooltip);
        DesktopWindowingEducationTooltipController.TooltipArrowDirection tooltipArrowDirection = DesktopWindowingEducationTooltipController.TooltipArrowDirection.HORIZONTAL;
        AppHandleEducationController$$ExternalSyntheticLambda0 appHandleEducationController$$ExternalSyntheticLambda0 = new AppHandleEducationController$$ExternalSyntheticLambda0(4);
        appHandleEducationController$$ExternalSyntheticLambda0.f$0 = this;
        appHandleEducationController$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        AppHandleEducationController$$ExternalSyntheticLambda0 appHandleEducationController$$ExternalSyntheticLambda02 = new AppHandleEducationController$$ExternalSyntheticLambda0(5);
        appHandleEducationController$$ExternalSyntheticLambda02.f$0 = this;
        appHandleEducationController$$ExternalSyntheticLambda02.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        this.windowingEducationViewController.showEducationTooltip(new DesktopWindowingEducationTooltipController.TooltipEducationViewConfig(i, tooltipColorScheme, point, string, tooltipArrowDirection, appHandleEducationController$$ExternalSyntheticLambda0, appHandleEducationController$$ExternalSyntheticLambda02), runningTaskInfo.taskId);
        this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_SHOWN);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showWindowingImageButtonTooltip$lambda$3(AppHandleEducationController appHandleEducationController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        Function2 function2 = appHandleEducationController.toDesktopModeCallback;
        if (function2 == null) {
            function2 = null;
        }
        function2.invoke(Integer.valueOf(runningTaskInfo.taskId), DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON);
        appHandleEducationController.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_CLICKED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showWindowingImageButtonTooltip$lambda$4(AppHandleEducationController appHandleEducationController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        appHandleEducationController.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.ENTER_DESKTOP_MODE_EDUCATION_TOOLTIP_DISMISSED);
        return Unit.INSTANCE;
    }

    public final void setAppHandleEducationTooltipCallbacks(Function1 function1, Function2 function2) {
        this.openHandleMenuCallback = function1;
        this.toDesktopModeCallback = function2;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getAPP_HANDLE_EDUCATION_DELAY_MILLIS() {
            return SystemProperties.getLong("persist.windowing_app_handle_education_delay", 3000L);
        }

        public final long getENTER_DESKTOP_MODE_EDUCATION_DELAY_MILLIS() {
            return SystemProperties.getLong("persist.windowing_enter_desktop_mode_education_timeout", 400L);
        }

        public final boolean getFORCE_SHOW_DESKTOP_MODE_EDUCATION() {
            return SystemProperties.getBoolean("persist.windowing_force_show_desktop_mode_education", false);
        }

        public final long getTOOLTIP_VISIBLE_DURATION_MILLIS() {
            return SystemProperties.getLong("persist.windowing_tooltip_visible_duration", 12000L);
        }

        private Companion() {
        }
    }
}
