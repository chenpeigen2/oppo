package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.app.ActivityOptions;
import android.content.Context;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureMarkupInteractor;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenCaptureCameraTransformationInteractor;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsStateInteractor;
import com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor;
import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsPopupType;
import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsAppSelectorViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsColorPickerViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmallScreenCaptureRecordViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    private final ActivityManagerWrapper activityManager;
    private final CoroutineContext bgContext;
    private final State captureTargetModel$delegate;
    private final RecordDetailsPopupType defaultDetailsPopupType;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    private final State isCameraBackgroundColorSupported$delegate;
    private final State isRecording$delegate;
    private final State markupEnabled$delegate;
    private final ScreenCaptureMarkupInteractor markupInteractor;
    private final RecordDetailsAppSelectorViewModel recordDetailsAppSelectorViewModel;
    private final RecordDetailsColorPickerViewModel recordDetailsColorPickerViewModel;
    private final ScreenCaptureRecordParametersViewModel recordDetailsParametersViewModel;
    private final RecordDetailsStateInteractor recordDetailsStateInteractor;
    private final RecordDetailsTargetViewModel recordDetailsTargetViewModel;
    private final ScreenCaptureCameraTransformationInteractor screenCaptureCameraTransformationInteractor;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenRecordCameraInteractor screenRecordCameraInteractor;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final State shouldShowColorPickerButton$delegate;
    private final State shouldShowDim$delegate;
    private final State shouldShowMarkupButton$delegate;
    private final State shouldShowSettingsButton$delegate;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SmallScreenCaptureRecordViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$isRecording$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = SmallScreenCaptureRecordViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = SmallScreenCaptureRecordViewModel.this;
                smallScreenCaptureRecordViewModel.setDetailsPopup(smallScreenCaptureRecordViewModel.defaultDetailsPopupType);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SmallScreenCaptureRecordViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = smallScreenCaptureRecordViewModel;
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
                    RecordDetailsAppSelectorViewModel recordDetailsAppSelectorViewModel = this.this$0.getRecordDetailsAppSelectorViewModel();
                    this.label = 1;
                    if (recordDetailsAppSelectorViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C04062 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SmallScreenCaptureRecordViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04062(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = smallScreenCaptureRecordViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04062(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04062) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScreenCaptureRecordParametersViewModel recordDetailsParametersViewModel = this.this$0.getRecordDetailsParametersViewModel();
                    this.label = 1;
                    if (recordDetailsParametersViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SmallScreenCaptureRecordViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = smallScreenCaptureRecordViewModel;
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
                    RecordDetailsTargetViewModel recordDetailsTargetViewModel = this.this$0.getRecordDetailsTargetViewModel();
                    this.label = 1;
                    if (recordDetailsTargetViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SmallScreenCaptureRecordViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = smallScreenCaptureRecordViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecordDetailsColorPickerViewModel recordDetailsColorPickerViewModel = this.this$0.getRecordDetailsColorPickerViewModel();
                    this.label = 1;
                    if (recordDetailsColorPickerViewModel.activate(this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = SmallScreenCaptureRecordViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "ScreenCaptureRecordSmallScreenViewModel#recordDetailsAppSelectorViewModel", null, null, new AnonymousClass1(SmallScreenCaptureRecordViewModel.this, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "ScreenCaptureRecordSmallScreenViewModel#recordDetailsParametersViewModel", null, null, new C04062(SmallScreenCaptureRecordViewModel.this, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "ScreenCaptureRecordSmallScreenViewModel#recordDetailsTargetViewModel", null, null, new AnonymousClass3(SmallScreenCaptureRecordViewModel.this, null), 6);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "ScreenCaptureRecordSmallScreenViewModel#recordDetailsMarkupColorPickerViewModel", null, null, new AnonymousClass4(SmallScreenCaptureRecordViewModel.this, null), 6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$1, reason: invalid class name */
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
            return SmallScreenCaptureRecordViewModel.this.onPrimaryButtonTapped(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$2, reason: invalid class name and case insensitive filesystem */
    final class C15562 extends SuspendLambda implements Function2 {
        int label;

        public C15562(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SmallScreenCaptureRecordViewModel.this.new C15562(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15562) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SmallScreenCaptureRecordViewModel.this.screenRecordingServiceInteractor.stopRecording(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$startRecording$1, reason: invalid class name and case insensitive filesystem */
    final class C15571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C15571(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmallScreenCaptureRecordViewModel.this.startRecording(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$startRecording$2, reason: invalid class name and case insensitive filesystem */
    final class C15582 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityOptions.LaunchCookie $cookie;
        final /* synthetic */ ScreenCaptureTarget $target;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15582(ScreenCaptureTarget screenCaptureTarget, ActivityOptions.LaunchCookie launchCookie, Continuation continuation) {
            super(2, continuation);
            this.$target = screenCaptureTarget;
            this.$cookie = launchCookie;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SmallScreenCaptureRecordViewModel.this.new C15582(this.$target, this.$cookie, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15582) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ActivityManagerWrapper activityManagerWrapper = SmallScreenCaptureRecordViewModel.this.activityManager;
            int taskId = ((ScreenCaptureTarget.App) this.$target).getTaskId();
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            ActivityOptions.LaunchCookie launchCookie = this.$cookie;
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            activityOptionsMakeBasic.setLaunchCookie(launchCookie);
            activityManagerWrapper.getClass();
            return Boxing.boxBoolean(ActivityManagerWrapper.startActivityFromRecents(activityOptionsMakeBasic, taskId));
        }
    }

    /* renamed from: $r8$lambda$TwTOWywHmXGs-__l9k9UTMzfg_s, reason: not valid java name */
    public static boolean m6620$r8$lambda$TwTOWywHmXGs__l9k9UTMzfg_s(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel) {
        return (smallScreenCaptureRecordViewModel.isRecording() || smallScreenCaptureRecordViewModel.recordDetailsParametersViewModel.getShouldShowFrontCamera()) ? false : true;
    }

    /* renamed from: $r8$lambda$d5r4MlYq-u6XRKXF12YYOAIkNjI, reason: not valid java name */
    public static boolean m6621$r8$lambda$d5r4MlYqu6XRKXF12YYOAIkNjI(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel) {
        return (smallScreenCaptureRecordViewModel.recordDetailsParametersViewModel.getShouldShowFrontCamera() && ((Boolean) smallScreenCaptureRecordViewModel.isCameraBackgroundColorSupported$delegate.getValue()).booleanValue()) || (smallScreenCaptureRecordViewModel.getShouldShowMarkupButton() && Intrinsics.areEqual(smallScreenCaptureRecordViewModel.getMarkupEnabled(), Boolean.TRUE));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SmallScreenCaptureRecordViewModel(CoroutineContext coroutineContext, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureCameraTransformationInteractor screenCaptureCameraTransformationInteractor, RecordDetailsAppSelectorViewModel.Factory factory, ScreenCaptureRecordParametersViewModel.Factory factory2, RecordDetailsTargetViewModel.Factory factory3, RecordDetailsColorPickerViewModel.Factory factory4, DrawableLoaderViewModel drawableLoaderViewModel, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenCaptureMarkupInteractor screenCaptureMarkupInteractor, ActivityManagerWrapper activityManagerWrapper, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, RecordDetailsTargetInteractor recordDetailsTargetInteractor, RecordDetailsStateInteractor recordDetailsStateInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor, UiEventLogger uiEventLogger, RecordDetailsPopupType recordDetailsPopupType) {
        int i = 3;
        super(i, null, false);
        this.bgContext = coroutineContext;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.screenCaptureCameraTransformationInteractor = screenCaptureCameraTransformationInteractor;
        this.drawableLoaderViewModel = drawableLoaderViewModel;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.markupInteractor = screenCaptureMarkupInteractor;
        this.activityManager = activityManagerWrapper;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.recordDetailsStateInteractor = recordDetailsStateInteractor;
        this.screenRecordCameraInteractor = screenRecordCameraInteractor;
        this.uiEventLogger = uiEventLogger;
        this.defaultDetailsPopupType = recordDetailsPopupType;
        this.recordDetailsAppSelectorViewModel = factory.create();
        this.recordDetailsParametersViewModel = factory2.create();
        this.recordDetailsTargetViewModel = factory3.create();
        this.recordDetailsColorPickerViewModel = factory4.create();
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        SmallScreenCaptureRecordViewModel$special$$inlined$map$1 smallScreenCaptureRecordViewModel$special$$inlined$map$1 = new SmallScreenCaptureRecordViewModel$special$$inlined$map$1();
        smallScreenCaptureRecordViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = status;
        VarHandle.storeStoreFence();
        this.isRecording$delegate = hydratedStateOf(FlowKt.onEach(FlowKt.distinctUntilChanged(smallScreenCaptureRecordViewModel$special$$inlined$map$1), new AnonymousClass3(null)), "SmallScreenCaptureRecordViewModel#isRecording", Boolean.valueOf(((ScreenRecordingStatus) screenRecordingServiceInteractor.getStatus().getValue()).isRecording()));
        this.markupEnabled$delegate = hydratedStateOf(FlowKt.onEach(screenCaptureMarkupInteractor.getEnabled(), new SmallScreenCaptureRecordViewModel$markupEnabled$2(this, null)), "SmallScreenCaptureRecordViewModel#markupEnabled", null);
        this.captureTargetModel$delegate = hydratedStateOf(recordDetailsTargetInteractor.getModel(), "SmallScreenCaptureRecordViewModel#captureTargetModel", null);
        this.isCameraBackgroundColorSupported$delegate = hydratedStateOf(screenRecordCameraInteractor.getCanChangeBackgroundColor(), "SmallScreenCaptureRecordViewModel#isBackgroundColorSupported");
        SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0 smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0 = new SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0(0 == true ? 1 : 0);
        smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowColorPickerButton$delegate = SnapshotStateKt.derivedStateOf(smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0);
        SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0 smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda02 = new SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0(1);
        smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowMarkupButton$delegate = SnapshotStateKt.derivedStateOf(smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda02);
        SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0 smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda03 = new SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0(2);
        smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowSettingsButton$delegate = SnapshotStateKt.derivedStateOf(smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda03);
        SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0 smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda04 = new SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0(i);
        smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowDim$delegate = SnapshotStateKt.derivedStateOf(smallScreenCaptureRecordViewModel$$ExternalSyntheticLambda04);
    }

    private final SmallScreenRecordTargetsModel getCaptureTargetModel() {
        return (SmallScreenRecordTargetsModel) this.captureTargetModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDetailsPopup(RecordDetailsPopupType recordDetailsPopupType) {
        this.recordDetailsStateInteractor.setType(recordDetailsPopupType);
    }

    public final void dismiss() {
        this.screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
    }

    public final RecordDetailsPopupType getDetailsPopup() {
        return this.recordDetailsStateInteractor.getType();
    }

    public final Boolean getMarkupEnabled() {
        return (Boolean) this.markupEnabled$delegate.getValue();
    }

    public final RecordDetailsAppSelectorViewModel getRecordDetailsAppSelectorViewModel() {
        return this.recordDetailsAppSelectorViewModel;
    }

    public final RecordDetailsColorPickerViewModel getRecordDetailsColorPickerViewModel() {
        return this.recordDetailsColorPickerViewModel;
    }

    public final ScreenCaptureRecordParametersViewModel getRecordDetailsParametersViewModel() {
        return this.recordDetailsParametersViewModel;
    }

    public final RecordDetailsTargetViewModel getRecordDetailsTargetViewModel() {
        return this.recordDetailsTargetViewModel;
    }

    public final boolean getShouldShowColorPickerButton() {
        return ((Boolean) this.shouldShowColorPickerButton$delegate.getValue()).booleanValue();
    }

    public final boolean getShouldShowDim() {
        return ((Boolean) this.shouldShowDim$delegate.getValue()).booleanValue();
    }

    public final boolean getShouldShowMarkupButton() {
        return ((Boolean) this.shouldShowMarkupButton$delegate.getValue()).booleanValue();
    }

    public final boolean getShouldShowSettingsButton() {
        return ((Boolean) this.shouldShowSettingsButton$delegate.getValue()).booleanValue();
    }

    public final boolean isRecording() {
        return ((Boolean) this.isRecording$delegate.getValue()).booleanValue();
    }

    public final boolean isTransient() {
        return this.screenCaptureCameraTransformationInteractor.isTransforming();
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

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (startRecording(r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onPrimaryButtonTapped(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$1 r0 = (com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$1 r0 = new com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6d
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5c
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor r7 = r6.screenRecordingServiceInteractor
            kotlinx.coroutines.flow.StateFlow r7 = r7.getStatus()
            java.lang.Object r7 = r7.getValue()
            com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus r7 = (com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus) r7
            boolean r7 = r7.isRecording()
            if (r7 == 0) goto L64
            kotlin.coroutines.CoroutineContext r7 = r6.bgContext
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$2 r2 = new com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel$onPrimaryButtonTapped$2
            r2.<init>(r3)
            r0.label = r5
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L5c
            goto L6c
        L5c:
            com.android.internal.logging.UiEventLogger r7 = r6.uiEventLogger
            com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent r0 = com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent.SCREEN_RECORD_RECORDING_STOPPED_TOOLBAR
            r7.log(r0)
            goto L74
        L64:
            r0.label = r4
            java.lang.Object r7 = r6.startRecording(r0)
            if (r7 != r1) goto L6d
        L6c:
            return r1
        L6d:
            com.android.internal.logging.UiEventLogger r7 = r6.uiEventLogger
            com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent r0 = com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent.SCREEN_RECORD_RECORDING_STARTED
            r7.log(r0)
        L74:
            r6.dismiss()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel.onPrimaryButtonTapped(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void resetDetailsPopup() {
        setDetailsPopup(isRecording() ? RecordDetailsPopupType.Invisible : RecordDetailsPopupType.Settings);
    }

    public final void setMarkupEnabled(boolean z) {
        this.markupInteractor.setEnabled(z);
    }

    public final void showAppSelector() {
        setDetailsPopup(RecordDetailsPopupType.AppSelector);
    }

    public final void showCameraColorSelector() {
        setDetailsPopup(RecordDetailsPopupType.ColorSelector);
    }

    public final void showSettings() {
        setDetailsPopup(RecordDetailsPopupType.Settings);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startRecording(kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel.startRecording(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public SmallScreenCaptureRecordViewModel(CoroutineContext coroutineContext, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureCameraTransformationInteractor screenCaptureCameraTransformationInteractor, RecordDetailsAppSelectorViewModel.Factory factory, ScreenCaptureRecordParametersViewModel.Factory factory2, RecordDetailsTargetViewModel.Factory factory3, RecordDetailsColorPickerViewModel.Factory factory4, DrawableLoaderViewModel drawableLoaderViewModel, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenCaptureMarkupInteractor screenCaptureMarkupInteractor, ActivityManagerWrapper activityManagerWrapper, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, RecordDetailsTargetInteractor recordDetailsTargetInteractor, RecordDetailsStateInteractor recordDetailsStateInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor, UiEventLogger uiEventLogger) {
        this(coroutineContext, screenRecordingServiceInteractor, screenCaptureCameraTransformationInteractor, factory, factory2, factory3, factory4, drawableLoaderViewModel, screenCaptureUiInteractor, screenCaptureMarkupInteractor, activityManagerWrapper, screenCaptureRecordFeaturesInteractor, recordDetailsTargetInteractor, recordDetailsStateInteractor, screenRecordCameraInteractor, uiEventLogger, RecordDetailsPopupType.Invisible);
    }
}
