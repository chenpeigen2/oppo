package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarVisuals;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screencapture.ScreenCaptureEvent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.AppWindowInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor;
import com.android.systemui.screencapture.record.largescreen.shared.model.AppWindowModel;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PreCaptureViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(PreCaptureViewModel.class, "recordingIsNotStarted", "getRecordingIsNotStarted()Ljava/lang/Object;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, PreCaptureViewModel.class, "appWindowSelection", "getAppWindowSelection()Lcom/android/systemui/screencapture/record/largescreen/shared/model/AppWindowModel;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "isShowingUi", "isShowingUi()Z", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "captureType", "getCaptureType()Lcom/android/systemui/screencapture/record/largescreen/shared/model/ScreenCaptureType;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "captureRegion", "getCaptureRegion()Lcom/android/systemui/screencapture/record/largescreen/shared/model/ScreenCaptureRegion;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "topTask", "getTopTask()Landroid/app/ActivityManager$RunningTaskInfo;", 0), new PropertyReference1Impl(PreCaptureViewModel.class, "regionBox", "getRegionBox()Landroid/graphics/Rect;", 0)};
    private final AppWindowInteractor appWindowInteractor;
    private final ReadOnlyProperty appWindowSelection$delegate;
    private final MutableStateFlow appWindowSelectionSource;
    private final CoroutineScope backgroundScope;
    private final ReadOnlyProperty captureRegion$delegate;
    private final MutableStateFlow captureRegionSource;
    private final ReadOnlyProperty captureType$delegate;
    private final MutableStateFlow captureTypeSource;
    private final Context context;
    public final int displayId;
    private final DisplayManager displayManager;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    private final ReadOnlyProperty isShowingUi$delegate;
    private final MutableStateFlow isShowingUiFlow;
    private final LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor;
    private final ReadOnlyProperty recordingIsNotStarted$delegate;
    private final ScreenCaptureUiParameters.Record recordingParameters;
    private final ReadOnlyProperty regionBox$delegate;
    private final MutableStateFlow regionBoxSource;
    private List<? extends ActivityManager.RunningTaskInfo> runningTasks;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenCaptureUiParameters screenCaptureUiParams;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final ScreenshotInteractor screenshotInteractor;
    private final SnackbarHostState snackbarHostState;
    private final PreCaptureToolbarViewModel toolbarViewModel;
    private final ReadOnlyProperty topTask$delegate;
    private final MutableStateFlow topTaskSource;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PreCaptureViewModel create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.L$0 = (ScreenCaptureType) obj;
                anonymousClass1.L$1 = (ScreenCaptureRegion) obj2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ScreenCaptureType screenCaptureType = (ScreenCaptureType) this.L$0;
                ScreenCaptureRegion screenCaptureRegion = (ScreenCaptureRegion) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return TuplesKt.to(screenCaptureType, screenCaptureRegion);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C04022 extends SuspendLambda implements Function2 {
            int I$0;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04022(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04022 c04022 = new C04022(this.this$0, continuation);
                c04022.L$0 = obj;
                return c04022;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04022) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScreenCaptureType screenCaptureType = (ScreenCaptureType) pair.component1();
                    ScreenCaptureRegion screenCaptureRegion = (ScreenCaptureRegion) pair.component2();
                    if (screenCaptureType == ScreenCaptureType.RECORDING) {
                        int i2 = screenCaptureRegion == ScreenCaptureRegion.FULLSCREEN ? R.string.screenrecord_permission_dialog_warning_entire_screen : R.string.screenrecord_permission_dialog_warning_single_app;
                        PreCaptureViewModel preCaptureViewModel = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(screenCaptureType);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(screenCaptureRegion);
                        this.I$0 = i2;
                        this.label = 1;
                        if (PreCaptureViewModel.access$showDisclaimer(preCaptureViewModel, i2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        PreCaptureViewModel.access$hideDisclaimer(this.this$0);
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$3$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ PreCaptureViewModel this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$3$1$1, reason: invalid class name and collision with other inner class name */
                final class C04031 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ PreCaptureViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04031(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = preCaptureViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04031(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04031) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            PreCaptureViewModel preCaptureViewModel = this.this$0;
                            this.label = 1;
                            if (PreCaptureViewModel.access$initializeCaptureType(preCaptureViewModel, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$3$1$2, reason: invalid class name and collision with other inner class name */
                final class C04042 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ PreCaptureViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04042(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = preCaptureViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04042(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04042) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            PreCaptureViewModel preCaptureViewModel = this.this$0;
                            this.label = 1;
                            if (PreCaptureViewModel.access$initializeCaptureRegion(preCaptureViewModel, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = preCaptureViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    BuildersKt.launch$default(coroutineScope, null, null, new C04031(this.this$0, null), 3);
                    return BuildersKt.launch$default(coroutineScope, null, null, new C04042(this.this$0, null), 3);
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$3$2, reason: invalid class name and collision with other inner class name */
            final class C04052 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ PreCaptureViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04052(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = preCaptureViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04052(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04052) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor = this.this$0.largeScreenCaptureParametersInteractor;
                        ScreenCaptureRegion screenCaptureRegion = ScreenCaptureRegion.FULLSCREEN;
                        this.label = 1;
                        if (largeScreenCaptureParametersInteractor.setSelectedCaptureRegion(screenCaptureRegion, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PreCaptureViewModel preCaptureViewModel = this.this$0;
                if (!PreCaptureViewModel.access$isValidCaptureOptions(preCaptureViewModel, (ScreenCaptureType) preCaptureViewModel.captureTypeSource.getValue(), (ScreenCaptureRegion) this.this$0.captureRegionSource.getValue())) {
                    this.this$0.captureRegionSource.setValue(ScreenCaptureRegion.FULLSCREEN);
                    BuildersKt.launch$default(coroutineScope, null, null, new C04052(this.this$0, null), 3);
                }
                if (this.this$0.getCaptureRegion() == ScreenCaptureRegion.APP_WINDOW) {
                    PreCaptureViewModel preCaptureViewModel2 = this.this$0;
                    preCaptureViewModel2.setRunningTasks(preCaptureViewModel2.appWindowInteractor.getAppWindowTasks(this.this$0.displayId));
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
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
                    PreCaptureToolbarViewModel toolbarViewModel = this.this$0.getToolbarViewModel();
                    this.label = 1;
                    if (toolbarViewModel.activate(this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$onActivated$2$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PreCaptureViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PreCaptureViewModel preCaptureViewModel = this.this$0;
                    this.label = 1;
                    if (PreCaptureViewModel.access$initializeRegionBox(preCaptureViewModel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = PreCaptureViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchInTraced(FlowKt.mapLatest(FlowKt.combine(PreCaptureViewModel.this.captureTypeSource, PreCaptureViewModel.this.captureRegionSource, new AnonymousClass1(3, null)), new C04022(PreCaptureViewModel.this, null)), "PreCaptureViewModel#disclaimer", coroutineScope);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(PreCaptureViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(PreCaptureViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(PreCaptureViewModel.this, null), 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$updateCaptureRegion$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenCaptureRegion $selectedRegion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ScreenCaptureRegion screenCaptureRegion, Continuation continuation) {
            super(2, continuation);
            this.$selectedRegion = screenCaptureRegion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PreCaptureViewModel.this.new AnonymousClass1(this.$selectedRegion, continuation);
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
                LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor = PreCaptureViewModel.this.largeScreenCaptureParametersInteractor;
                ScreenCaptureRegion screenCaptureRegion = this.$selectedRegion;
                this.label = 1;
                if (largeScreenCaptureParametersInteractor.setSelectedCaptureRegion(screenCaptureRegion, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$updateCaptureType$1, reason: invalid class name and case insensitive filesystem */
    final class C15531 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenCaptureType $selectedType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15531(ScreenCaptureType screenCaptureType, Continuation continuation) {
            super(2, continuation);
            this.$selectedType = screenCaptureType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PreCaptureViewModel.this.new C15531(this.$selectedType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor = PreCaptureViewModel.this.largeScreenCaptureParametersInteractor;
                ScreenCaptureType screenCaptureType = this.$selectedType;
                this.label = 1;
                if (largeScreenCaptureParametersInteractor.setSelectedCaptureType(screenCaptureType, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$updateRegionBoxBounds$1, reason: invalid class name and case insensitive filesystem */
    final class C15541 extends SuspendLambda implements Function2 {
        final /* synthetic */ Rect $bounds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15541(Rect rect, Continuation continuation) {
            super(2, continuation);
            this.$bounds = rect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PreCaptureViewModel.this.new C15541(this.$bounds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15541) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor = PreCaptureViewModel.this.largeScreenCaptureParametersInteractor;
                Rect rect = this.$bounds;
                this.label = 1;
                if (largeScreenCaptureParametersInteractor.setSelectedCaptureRegionBox(rect, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public PreCaptureViewModel(int i, CoroutineScope coroutineScope, DisplayManager displayManager, ScreenshotInteractor screenshotInteractor, DrawableLoaderViewModel drawableLoaderViewModel, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor, UiEventLogger uiEventLogger, ScreenCaptureUiParameters screenCaptureUiParameters, PreCaptureToolbarViewModel.Factory factory, AppWindowInteractor appWindowInteractor, Context context) {
        super(3, null, false);
        this.displayId = i;
        this.backgroundScope = coroutineScope;
        this.displayManager = displayManager;
        this.screenshotInteractor = screenshotInteractor;
        this.drawableLoaderViewModel = drawableLoaderViewModel;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.largeScreenCaptureParametersInteractor = largeScreenCaptureParametersInteractor;
        this.uiEventLogger = uiEventLogger;
        this.screenCaptureUiParams = screenCaptureUiParameters;
        this.appWindowInteractor = appWindowInteractor;
        this.context = context;
        this.recordingParameters = (ScreenCaptureUiParameters.Record) screenCaptureUiParameters;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.isShowingUiFlow = MutableStateFlow;
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        PreCaptureViewModel$special$$inlined$map$1 preCaptureViewModel$special$$inlined$map$1 = new PreCaptureViewModel$special$$inlined$map$1();
        preCaptureViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = status;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(preCaptureViewModel$special$$inlined$map$1, Boolean.FALSE, new PreCaptureViewModel$recordingIsNotStarted$3(3, null)), (Flow) "PreCaptureViewModel#recordingIsStarted");
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.recordingIsNotStarted$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(ScreenCaptureType.SCREENSHOT);
        this.captureTypeSource = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(ScreenCaptureRegion.PARTIAL);
        this.captureRegionSource = MutableStateFlow3;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this.regionBoxSource = MutableStateFlow4;
        this.runningTasks = CollectionsKt__CollectionsKt.emptyList();
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this.topTaskSource = MutableStateFlow5;
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this.appWindowSelectionSource = MutableStateFlow6;
        this.appWindowSelection$delegate = hydratedStateOf(MutableStateFlow6).provideDelegate(this, kPropertyArr[1]);
        this.toolbarViewModel = factory.create();
        this.isShowingUi$delegate = hydratedStateOf(MutableStateFlow).provideDelegate(this, kPropertyArr[2]);
        this.captureType$delegate = hydratedStateOf(MutableStateFlow2).provideDelegate(this, kPropertyArr[3]);
        this.captureRegion$delegate = hydratedStateOf(MutableStateFlow3).provideDelegate(this, kPropertyArr[4]);
        this.topTask$delegate = hydratedStateOf(MutableStateFlow5).provideDelegate(this, kPropertyArr[5]);
        this.regionBox$delegate = hydratedStateOf(MutableStateFlow4).provideDelegate(this, kPropertyArr[6]);
        this.snackbarHostState = new SnackbarHostState();
    }

    public static final void access$hideDisclaimer(PreCaptureViewModel preCaptureViewModel) {
        SnackbarData currentSnackbarData = preCaptureViewModel.snackbarHostState.getCurrentSnackbarData();
        if (currentSnackbarData != null) {
            ((SnackbarHostState.SnackbarDataImpl) currentSnackbarData).dismiss();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r7.setSelectedCaptureRegion(r3, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$initializeCaptureRegion(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureRegion$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureRegion$1 r0 = (com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureRegion$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureRegion$1 r0 = new com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureRegion$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r7 = (kotlinx.coroutines.flow.MutableStateFlow) r7
            java.lang.Object r0 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r0 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L86
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3e:
            java.lang.Object r7 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r7 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters$Record r8 = r7.recordingParameters
            com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters$Record$LargeScreenCaptureUiParameters r8 = r8.getLargeScreenParameters()
            if (r8 == 0) goto L55
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r3 = r8.getDefaultCaptureRegion()
        L55:
            kotlinx.coroutines.flow.MutableStateFlow r8 = r7.captureRegionSource
            if (r3 == 0) goto L70
            r8.setValue(r3)
            com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor r7 = r7.largeScreenCaptureParametersInteractor
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r7 = r7.setSelectedCaptureRegion(r3, r0)
            if (r7 != r1) goto L6d
            goto L82
        L6d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L70:
            com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor r7 = r7.largeScreenCaptureParametersInteractor
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$0 = r2
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r7 = r7.getSelectedCaptureRegion(r0)
            if (r7 != r1) goto L83
        L82:
            return r1
        L83:
            r6 = r8
            r8 = r7
            r7 = r6
        L86:
            r7.setValue(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel.access$initializeCaptureRegion(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r7.setSelectedCaptureType(r3, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$initializeCaptureType(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureType$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureType$1 r0 = (com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureType$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureType$1 r0 = new com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeCaptureType$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r7 = (kotlinx.coroutines.flow.MutableStateFlow) r7
            java.lang.Object r0 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r0 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L86
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3e:
            java.lang.Object r7 = r0.L$0
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r7 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters$Record r8 = r7.recordingParameters
            com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters$Record$LargeScreenCaptureUiParameters r8 = r8.getLargeScreenParameters()
            if (r8 == 0) goto L55
            com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r3 = r8.getDefaultCaptureType()
        L55:
            kotlinx.coroutines.flow.MutableStateFlow r8 = r7.captureTypeSource
            if (r3 == 0) goto L70
            r8.setValue(r3)
            com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor r7 = r7.largeScreenCaptureParametersInteractor
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r7 = r7.setSelectedCaptureType(r3, r0)
            if (r7 != r1) goto L6d
            goto L82
        L6d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L70:
            com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor r7 = r7.largeScreenCaptureParametersInteractor
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$0 = r2
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r7 = r7.getSelectedCaptureType(r0)
            if (r7 != r1) goto L83
        L82:
            return r1
        L83:
            r6 = r8
            r8 = r7
            r7 = r6
        L86:
            r7.setValue(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel.access$initializeCaptureType(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$initializeRegionBox(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeRegionBox$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeRegionBox$1 r0 = (com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeRegionBox$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeRegionBox$1 r0 = new com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$initializeRegionBox$1
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L38
            java.lang.Object r1 = r0.L$2
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r2 = r0.L$1
            android.util.DisplayMetrics r2 = (android.util.DisplayMetrics) r2
            java.lang.Object r0 = r0.L$0
            android.view.Display r0 = (android.view.Display) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.MutableStateFlow r9 = r8.regionBoxSource
            java.lang.Object r9 = r9.getValue()
            if (r9 == 0) goto L4d
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L4d:
            android.hardware.display.DisplayManager r9 = r8.displayManager
            int r2 = r8.displayId
            android.view.Display r9 = r9.getDisplay(r2)
            if (r9 != 0) goto L5a
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L5a:
            android.util.DisplayMetrics r2 = new android.util.DisplayMetrics
            r2.<init>()
            r9.getRealMetrics(r2)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r5 = r2.widthPixels
            int r6 = r2.heightPixels
            r7 = 0
            r4.<init>(r7, r7, r5, r6)
            com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor r5 = r8.largeScreenCaptureParametersInteractor
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r9
            r0.L$2 = r4
            r0.label = r3
            java.lang.Object r9 = r5.getSelectedCaptureRegionBox(r0)
            if (r9 != r1) goto L85
            return r1
        L85:
            r1 = r4
        L86:
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            if (r9 == 0) goto L96
            boolean r0 = r1.contains(r9)
            if (r0 == 0) goto L96
            kotlinx.coroutines.flow.MutableStateFlow r8 = r8.regionBoxSource
            r8.setValue(r9)
            goto Laf
        L96:
            kotlinx.coroutines.flow.MutableStateFlow r8 = r8.regionBoxSource
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>(r1)
            int r0 = r1.width()
            int r0 = r0 / 4
            int r1 = r1.height()
            int r1 = r1 / 4
            r9.inset(r0, r1)
            r8.setValue(r9)
        Laf:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel.access$initializeRegionBox(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final boolean access$isValidCaptureOptions(PreCaptureViewModel preCaptureViewModel, ScreenCaptureType screenCaptureType, ScreenCaptureRegion screenCaptureRegion) {
        preCaptureViewModel.getClass();
        if (screenCaptureType == ScreenCaptureType.SCREENSHOT && screenCaptureRegion == ScreenCaptureRegion.APP_WINDOW) {
            return preCaptureViewModel.toolbarViewModel.getAppWindowRegionSupported();
        }
        if (screenCaptureType == ScreenCaptureType.RECORDING && screenCaptureRegion == ScreenCaptureRegion.PARTIAL) {
            return preCaptureViewModel.toolbarViewModel.getRegionRecordingSupported();
        }
        return true;
    }

    public static final Object access$showDisclaimer(PreCaptureViewModel preCaptureViewModel, int i, Continuation continuation) {
        SnackbarVisuals visuals;
        String string = preCaptureViewModel.context.getString(i);
        SnackbarData currentSnackbarData = preCaptureViewModel.snackbarHostState.getCurrentSnackbarData();
        if (Intrinsics.areEqual((currentSnackbarData == null || (visuals = currentSnackbarData.getVisuals()) == null) ? null : visuals.getMessage(), string)) {
            return Unit.INSTANCE;
        }
        SnackbarData currentSnackbarData2 = preCaptureViewModel.snackbarHostState.getCurrentSnackbarData();
        if (currentSnackbarData2 != null) {
            ((SnackbarHostState.SnackbarDataImpl) currentSnackbarData2).dismiss();
        }
        Object objShowSnackbar = preCaptureViewModel.snackbarHostState.showSnackbar(string, null, false, SnackbarDuration.Short, continuation);
        return objShowSnackbar == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowSnackbar : Unit.INSTANCE;
    }

    public final void beginCapture() {
        int iOrdinal = ((ScreenCaptureType) this.captureTypeSource.getValue()).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            int iOrdinal2 = ((ScreenCaptureRegion) this.captureRegionSource.getValue()).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                    ActivityManager.RunningTaskInfo topTask = getTopTask();
                    if (topTask != null) {
                        startAppWindowRecording(topTask.taskId);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.captureTypeSource.getValue() != ScreenCaptureType.RECORDING) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            if (this.captureRegionSource.getValue() != ScreenCaptureRegion.FULLSCREEN) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            this.uiEventLogger.log(ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_TOOK_FULLSCREEN_RECORDING);
            this.isShowingUiFlow.setValue(Boolean.FALSE);
            closeUi();
            BuildersKt.launch$default(this.backgroundScope, null, null, new PreCaptureViewModel$beginRecording$1(this, null, null), 3);
            return;
        }
        int iOrdinal3 = ((ScreenCaptureRegion) this.captureRegionSource.getValue()).ordinal();
        if (iOrdinal3 == 0) {
            this.isShowingUiFlow.setValue(Boolean.FALSE);
            BuildersKt.launch$default(this.backgroundScope, null, null, new PreCaptureViewModel$beginFullscreenScreenshot$1(this, null), 3);
            closeUi();
            return;
        }
        if (iOrdinal3 == 1) {
            Object value = this.regionBoxSource.getValue();
            if (value == null) {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                return;
            }
            this.isShowingUiFlow.setValue(Boolean.FALSE);
            BuildersKt.launch$default(this.backgroundScope, null, null, new PreCaptureViewModel$beginPartialScreenshot$1(this, (Rect) value, null), 3);
            closeUi();
            return;
        }
        if (iOrdinal3 != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        ActivityManager.RunningTaskInfo topTask2 = getTopTask();
        if (topTask2 != null) {
            int i = topTask2.taskId;
            this.isShowingUiFlow.setValue(Boolean.FALSE);
            BuildersKt.launch$default(this.backgroundScope, null, null, new PreCaptureViewModel$beginAppWindowScreenshot$1(this, i, null), 3);
            closeUi();
        }
    }

    public final AppWindowModel calculateVisibleArea(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int iIndexOf = this.runningTasks.indexOf(runningTaskInfo);
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        ArrayList arrayList = new ArrayList();
        if (iIndexOf > 0) {
            for (int i = 0; i < iIndexOf; i++) {
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.runningTasks.get(i);
                if (runningTaskInfo2.isVisible) {
                    Rect bounds2 = runningTaskInfo2.configuration.windowConfiguration.getBounds();
                    if (Rect.intersects(bounds, bounds2)) {
                        arrayList.add(bounds2);
                    }
                }
            }
        }
        return new AppWindowModel(bounds, arrayList);
    }

    public final void captureTaskAtPosition(Point point) {
        Object next;
        Iterator<T> it = this.appWindowInteractor.getAppWindowTasks(this.displayId).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ActivityManager.RunningTaskInfo) next).configuration.windowConfiguration.getBounds().contains(point.x, point.y)) {
                    break;
                }
            }
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
        if (runningTaskInfo == null) {
            return;
        }
        int iOrdinal = ((ScreenCaptureType) this.captureTypeSource.getValue()).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                startAppWindowRecording(runningTaskInfo.taskId);
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        int i = runningTaskInfo.taskId;
        this.isShowingUiFlow.setValue(Boolean.FALSE);
        BuildersKt.launch$default(this.backgroundScope, null, null, new PreCaptureViewModel$beginAppWindowScreenshot$1(this, i, null), 3);
        closeUi();
    }

    public final void closeUi() {
        this.screenCaptureUiInteractor.hide(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType.RECORD);
    }

    public final void focusTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.topTaskSource.setValue(runningTaskInfo);
        this.appWindowSelectionSource.setValue(calculateVisibleArea(runningTaskInfo));
    }

    public final AppWindowModel getAppWindowSelection() {
        return (AppWindowModel) this.appWindowSelection$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ScreenCaptureRegion getCaptureRegion() {
        return (ScreenCaptureRegion) this.captureRegion$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final ScreenCaptureType getCaptureType() {
        return (ScreenCaptureType) this.captureType$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final Object getRecordingIsNotStarted() {
        return this.recordingIsNotStarted$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Rect getRegionBox() {
        return (Rect) this.regionBox$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final List<ActivityManager.RunningTaskInfo> getRunningTasks() {
        return this.runningTasks;
    }

    public final SnackbarHostState getSnackbarHostState() {
        return this.snackbarHostState;
    }

    public final PreCaptureToolbarViewModel getToolbarViewModel() {
        return this.toolbarViewModel;
    }

    public final ActivityManager.RunningTaskInfo getTopTask() {
        return (ActivityManager.RunningTaskInfo) this.topTask$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final boolean isShowingUi() {
        return ((Boolean) this.isShowingUi$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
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

    public final void setRunningTasks(List<? extends ActivityManager.RunningTaskInfo> list) {
        this.runningTasks = list;
    }

    public final void startAppWindowRecording(int i) {
        if (this.captureTypeSource.getValue() != ScreenCaptureType.RECORDING) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return;
        }
        if (this.captureRegionSource.getValue() != ScreenCaptureRegion.APP_WINDOW) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return;
        }
        this.uiEventLogger.log(ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_TOOK_APP_WINDOW_RECORDING);
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = new MediaProjectionCaptureTarget(new ActivityOptions.LaunchCookie("media_projection_launch_token"), i);
        this.isShowingUiFlow.setValue(Boolean.FALSE);
        closeUi();
        BuildersKt.launch$default(this.backgroundScope, null, null, new PreCaptureViewModel$beginRecording$1(this, mediaProjectionCaptureTarget, null), 3);
    }

    public final void unfocusTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (Intrinsics.areEqual(this.topTaskSource.getValue(), runningTaskInfo)) {
            this.topTaskSource.setValue(null);
            this.appWindowSelectionSource.setValue(null);
        }
    }

    public final void updateCaptureRegion(ScreenCaptureRegion screenCaptureRegion) {
        if (screenCaptureRegion != ScreenCaptureRegion.PARTIAL) {
            this.toolbarViewModel.updateOpacityForRegionBox(false, null);
        }
        if (screenCaptureRegion == ScreenCaptureRegion.APP_WINDOW) {
            this.runningTasks = this.appWindowInteractor.getAppWindowTasks(this.displayId);
        }
        this.captureRegionSource.setValue(screenCaptureRegion);
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(screenCaptureRegion, null), 3);
        this.uiEventLogger.log(ScreenCaptureEvent.Companion.fromRegionAndType(screenCaptureRegion, (ScreenCaptureType) this.captureTypeSource.getValue()));
    }

    public final void updateCaptureType(ScreenCaptureType screenCaptureType) {
        if (screenCaptureType == ScreenCaptureType.RECORDING && getCaptureRegion() == ScreenCaptureRegion.PARTIAL) {
            updateCaptureRegion(ScreenCaptureRegion.FULLSCREEN);
        }
        this.captureTypeSource.setValue(screenCaptureType);
        BuildersKt.launch$default(this.backgroundScope, null, null, new C15531(screenCaptureType, null), 3);
        this.uiEventLogger.log(ScreenCaptureEvent.Companion.fromRegionAndType((ScreenCaptureRegion) this.captureRegionSource.getValue(), screenCaptureType));
    }

    public final void updateRegionBoxBounds(Rect rect) {
        this.regionBoxSource.setValue(rect);
        BuildersKt.launch$default(this.backgroundScope, null, null, new C15541(rect, null), 3);
    }

    public final void updateTaskSelectionFromHover(Point point) {
        Object next;
        Iterator<T> it = this.runningTasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ActivityManager.RunningTaskInfo) next).configuration.windowConfiguration.getBounds().contains(point.x, point.y)) {
                    break;
                }
            }
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
        this.topTaskSource.setValue(runningTaskInfo);
        MutableStateFlow mutableStateFlow = this.appWindowSelectionSource;
        if (runningTaskInfo != null) {
            mutableStateFlow.setValue(calculateVisibleArea(runningTaskInfo));
        } else {
            mutableStateFlow.setValue(null);
        }
    }
}
