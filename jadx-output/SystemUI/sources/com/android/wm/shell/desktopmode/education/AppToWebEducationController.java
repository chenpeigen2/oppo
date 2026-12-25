package com.android.wm.shell.desktopmode.education;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemProperties;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.ColorKt;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppToWebEducationController {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "AppToWebEducationController";
    private final AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository;
    private final AppToWebEducationFilter appToWebEducationFilter;
    private final CoroutineScope applicationCoroutineScope;
    private final MainCoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final DecorThemeUtil decorThemeUtil;
    private final DesktopState desktopState;
    private final WindowDecorCaptionRepository windowDecorCaptionRepository;
    private final DesktopWindowingEducationPromoController windowingEducationViewController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1, reason: invalid class name */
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
            return AppToWebEducationController.this.isFeatureUsed(this);
        }
    }

    public AppToWebEducationController(Context context, AppToWebEducationFilter appToWebEducationFilter, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationPromoController desktopWindowingEducationPromoController, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher, DesktopState desktopState) {
        this.context = context;
        this.appToWebEducationFilter = appToWebEducationFilter;
        this.appToWebEducationDatastoreRepository = appToWebEducationDatastoreRepository;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        this.windowingEducationViewController = desktopWindowingEducationPromoController;
        this.applicationCoroutineScope = coroutineScope;
        this.backgroundDispatcher = mainCoroutineDispatcher;
        this.desktopState = desktopState;
        this.decorThemeUtil = new DecorThemeUtil(context);
        if (desktopState.canEnterDesktopMode()) {
            BuildersKt.launch$default(coroutineScope, null, null, new AppToWebEducationController$1$1(this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AppToWebEducationController$1$2(this, null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DesktopWindowingEducationPromoController.EducationColorScheme educationColorScheme(CaptionState captionState) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (captionState instanceof CaptionState.AppHandle) {
            runningTaskInfo = ((CaptionState.AppHandle) captionState).getRunningTaskInfo();
        } else {
            if (!(captionState instanceof CaptionState.AppHeader)) {
                return null;
            }
            runningTaskInfo = ((CaptionState.AppHeader) captionState).getRunningTaskInfo();
        }
        ColorScheme colorScheme = this.decorThemeUtil.getColorScheme(runningTaskInfo);
        return new DesktopWindowingEducationPromoController.EducationColorScheme(ColorKt.m3041toArgb8_81llA(colorScheme.m1190getSurfaceBright0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU()));
    }

    private final String getString(int i) {
        return this.context.getResources().getString(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow isEducationViewLimitReachedFlow() {
        final Flow dataStoreFlow = this.appToWebEducationDatastoreRepository.getDataStoreFlow();
        return FlowKt.distinctUntilChanged(new Flow() { // from class: com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2, reason: invalid class name */
            public final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ AppToWebEducationController this$0;

                /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2$1, reason: invalid class name */
                public final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, AppToWebEducationController appToWebEducationController) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = appToWebEducationController;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2$1 r0 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2$1 r0 = new com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L38
                        if (r2 != r3) goto L31
                        java.lang.Object r4 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                        java.lang.Object r4 = r0.L$1
                        com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2$1 r4 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L72
                    L31:
                        java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                        okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                        r4 = 0
                        return r4
                    L38:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                        r2 = r5
                        com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r2 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r2
                        com.android.wm.shell.desktopmode.education.AppToWebEducationController r4 = r4.this$0
                        com.android.wm.shell.desktopmode.education.AppToWebEducationFilter r4 = com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$getAppToWebEducationFilter$p(r4)
                        boolean r4 = r4.isEducationViewLimitReached(r2)
                        java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                        r0.L$2 = r5
                        java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                        r0.L$3 = r5
                        r5 = 0
                        r0.I$0 = r5
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L72
                        return r1
                    L72:
                        kotlin.Unit r4 = kotlin.Unit.INSTANCE
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = dataStoreFlow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isFeatureUsed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.wm.shell.desktopmode.education.AppToWebEducationController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1 r0 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1 r0 = new com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1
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
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository r4 = r4.appToWebEducationDatastoreRepository
            kotlinx.coroutines.flow.Flow r4 = r4.getDataStoreFlow()
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r5
            boolean r4 = r5.hasFeatureUsedTimestampMillis()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController.isFeatureUsed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final int loadDimensionPixelSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.context.getResources().getDimensionPixelSize(i);
    }

    private final void runIfEducationFeatureEnabled(Function0 function0) {
        if (this.desktopState.canEnterDesktopMode()) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showEducation(CaptionState captionState, DesktopWindowingEducationPromoController.EducationColorScheme educationColorScheme, Continuation continuation) {
        Point point;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (captionState instanceof CaptionState.AppHandle) {
            CaptionState.AppHandle appHandle = (CaptionState.AppHandle) captionState;
            Rect globalAppHandleBounds = appHandle.getGlobalAppHandleBounds();
            point = new Point(globalAppHandleBounds.centerX() - (loadDimensionPixelSize(R.dimen.desktop_windowing_education_promo_width) / 2), globalAppHandleBounds.bottom);
            runningTaskInfo = appHandle.getRunningTaskInfo();
        } else {
            if (!(captionState instanceof CaptionState.AppHeader)) {
                return Unit.INSTANCE;
            }
            CaptionState.AppHeader appHeader = (CaptionState.AppHeader) captionState;
            point = new Point(appHeader.getRunningTaskInfo().configuration.windowConfiguration.getBounds().left, appHeader.getGlobalAppChipBounds().bottom);
            runningTaskInfo = appHeader.getRunningTaskInfo();
        }
        Object objShowEducation = this.windowingEducationViewController.showEducation(new DesktopWindowingEducationPromoController.EducationViewConfig(R.layout.desktop_windowing_education_promo, educationColorScheme, point, getString(R.string.desktop_windowing_app_to_web_education_text), R.raw.app_to_web_education_image, R.dimen.desktop_windowing_education_promo_width, R.dimen.desktop_windowing_education_promo_height), runningTaskInfo, continuation);
        return objShowEducation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowEducation : Unit.INSTANCE;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getAPP_TO_WEB_EDUCATION_DELAY_MILLIS() {
            return SystemProperties.getLong("persist.windowing_app_handle_education_delay", 3000L);
        }

        private Companion() {
        }
    }
}
