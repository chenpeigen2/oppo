package com.android.systemui.screencapture.sharescreen.ui.viewmodel;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.projection.MediaProjectionConfig;
import android.os.UserHandle;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DisplaysViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor;
import com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureShareScreenViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScreenCaptureShareScreenViewModel";
    private final AccessibilityManager accessibilityManager;
    private final AppContentsViewModel appContentsViewModel;
    private final Context context;
    private final MutableState currentTargetsModel$delegate;
    private final DisplaysViewModel displaysViewModel;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    private final MutableState isUiVisible$delegate;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    private final PackageManager packageManager;
    private final RecentTasksViewModel recentTasksViewModel;
    private final Lazy requestingAppName$delegate;
    private final ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor;
    private final ShareScreenUiInteractor shareScreenUiInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureShareScreenViewModel create(int i, int i2, int i3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScreenCaptureShareScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureShareScreenViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AppContentsViewModel appContentsViewModel = this.this$0.appContentsViewModel;
                    this.label = 1;
                    if (appContentsViewModel.activate(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C04072 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScreenCaptureShareScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04072(ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureShareScreenViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04072(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04072) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTasksViewModel recentTasksViewModel = this.this$0.recentTasksViewModel;
                    this.label = 1;
                    if (recentTasksViewModel.activate(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScreenCaptureShareScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureShareScreenViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DisplaysViewModel displaysViewModel = this.this$0.displaysViewModel;
                    this.label = 1;
                    if (displaysViewModel.activate(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ScreenCaptureShareScreenViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "AppContentsViewModel", null, null, new AnonymousClass1(ScreenCaptureShareScreenViewModel.this, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "RecentTasksViewModel", null, null, new C04072(ScreenCaptureShareScreenViewModel.this, null), 6);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "DisplaysViewModel", null, null, new AnonymousClass3(ScreenCaptureShareScreenViewModel.this, null), 6);
        }
    }

    /* renamed from: $r8$lambda$mxVt_xPvwUI71zeHF-6QwVhgRUo, reason: not valid java name */
    public static String m6623$r8$lambda$mxVt_xPvwUI71zeHF6QwVhgRUo(ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel) {
        try {
            return screenCaptureShareScreenViewModel.packageManager.getApplicationLabel(screenCaptureShareScreenViewModel.packageManager.getApplicationInfoAsUser(screenCaptureShareScreenViewModel.shareScreenUiInteractor.getPackageName(), 0, UserHandle.getUserId(screenCaptureShareScreenViewModel.shareScreenUiInteractor.getUid()))).toString();
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "Could not find app name for package " + screenCaptureShareScreenViewModel.shareScreenUiInteractor.getPackageName(), e);
            return screenCaptureShareScreenViewModel.shareScreenUiInteractor.getPackageName();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ScreenCaptureShareScreenViewModel(android.content.pm.PackageManager r4, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel r5, com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor r6, com.android.systemui.mediaprojection.MediaProjectionMetricsLogger r7, int r8, int r9, int r10, com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel.Factory r11, com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel r12, com.android.systemui.screencapture.common.ui.viewmodel.DisplaysViewModel r13, android.view.accessibility.AccessibilityManager r14, android.content.Context r15, com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor r16) {
        /*
            r3 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            r3.packageManager = r4
            r3.drawableLoaderViewModel = r5
            r3.shareScreenUiInteractor = r6
            r3.mediaProjectionMetricsLogger = r7
            r3.recentTasksViewModel = r12
            r3.displaysViewModel = r13
            r3.accessibilityManager = r14
            r3.context = r15
            r7 = r16
            r3.shareScreenPrivacyIndicatorInteractor = r7
            java.lang.String r7 = r6.getPackageName()
            com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel r7 = r11.create(r7, r8, r9, r10)
            r3.appContentsViewModel = r7
            android.media.projection.MediaProjectionConfig r6 = r6.getConfig()
            if (r6 == 0) goto L2f
            int r6 = r6.getInitiallySelectedSource()
            goto L30
        L2f:
            r6 = -1
        L30:
            r8 = 16
            if (r6 != r8) goto L3b
            boolean r8 = r3.isAppContentSharingEnabled()
            if (r8 == 0) goto L3b
            goto L66
        L3b:
            r8 = 8
            if (r6 != r8) goto L47
            boolean r8 = r3.isAppSharingEnabled()
            if (r8 == 0) goto L47
        L45:
            r7 = r12
            goto L66
        L47:
            if (r6 != r0) goto L51
            boolean r6 = r3.isEntireScreenSharingEnabled()
            if (r6 == 0) goto L51
        L4f:
            r7 = r13
            goto L66
        L51:
            boolean r6 = r3.isAppContentSharingEnabled()
            if (r6 == 0) goto L58
            goto L66
        L58:
            boolean r6 = r3.isAppSharingEnabled()
            if (r6 == 0) goto L5f
            goto L45
        L5f:
            boolean r4 = r3.isEntireScreenSharingEnabled()
            if (r4 == 0) goto L66
            goto L4f
        L66:
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7)
            r3.currentTargetsModel$delegate = r4
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4)
            r3.isUiVisible$delegate = r4
            com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel$$ExternalSyntheticLambda0 r4 = new com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.Lazy r4 = kotlin.LazyKt__LazyJVMKt.lazy(r4)
            r3.requestingAppName$delegate = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel.<init>(android.content.pm.PackageManager, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel, com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor, com.android.systemui.mediaprojection.MediaProjectionMetricsLogger, int, int, int, com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel$Factory, com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.DisplaysViewModel, android.view.accessibility.AccessibilityManager, android.content.Context, com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor):void");
    }

    private final void setCurrentTargetsModel(TargetsViewModel targetsViewModel) {
        this.currentTargetsModel$delegate.setValue(targetsViewModel);
    }

    private final void setUiVisible(boolean z) {
        this.isUiVisible$delegate.setValue(Boolean.valueOf(z));
    }

    public final TargetsViewModel getCurrentTargetsModel() {
        return (TargetsViewModel) this.currentTargetsModel$delegate.getValue();
    }

    public final String getRequestingAppName() {
        return (String) this.requestingAppName$delegate.getValue();
    }

    public final boolean isAppContentSharingEnabled() {
        MediaProjectionConfig config = this.shareScreenUiInteractor.getConfig();
        if (config != null) {
            return config.isSourceEnabled(16);
        }
        return true;
    }

    public final boolean isAppSharingEnabled() {
        MediaProjectionConfig config = this.shareScreenUiInteractor.getConfig();
        if (config != null) {
            return config.isSourceEnabled(8);
        }
        return true;
    }

    public final boolean isAudioRequested() {
        MediaProjectionConfig config = this.shareScreenUiInteractor.getConfig();
        if (config != null) {
            return config.isAudioRequested();
        }
        return false;
    }

    public final boolean isEntireScreenSharingEnabled() {
        MediaProjectionConfig config = this.shareScreenUiInteractor.getConfig();
        if (config != null) {
            return config.isSourceEnabled(2);
        }
        return true;
    }

    public final boolean isUiVisible() {
        return ((Boolean) this.isUiVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.drawableLoaderViewModel.loadDrawable(context, i, continuation);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onCloseClicked() {
        this.shareScreenUiInteractor.onClose();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onShareClicked() {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel.onShareClicked():void");
    }

    public final void setTargetViewModel(ScreenCaptureTarget screenCaptureTarget) {
        TargetsViewModel targetsViewModel;
        if (screenCaptureTarget instanceof ScreenCaptureTarget.App) {
            this.mediaProjectionMetricsLogger.notifyAppSelectorDisplayed(this.shareScreenUiInteractor.getUid());
            targetsViewModel = this.recentTasksViewModel;
        } else if (screenCaptureTarget instanceof ScreenCaptureTarget.AppContent) {
            targetsViewModel = this.appContentsViewModel;
        } else {
            if (!(screenCaptureTarget instanceof ScreenCaptureTarget.Fullscreen)) {
                Gson$$ExternalSyntheticBUOutline0.m(screenCaptureTarget, "Unsupported ScreenCaptureTarget type: ");
                return;
            }
            targetsViewModel = this.displaysViewModel;
        }
        setCurrentTargetsModel(targetsViewModel);
        getCurrentTargetsModel().setCaptureAudio(false);
    }
}
