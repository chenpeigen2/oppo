package com.android.systemui.screencapture.common.ui.viewmodel;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureIconInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecentTaskViewModel extends HydratedActivatable implements TargetViewModel {
    public final long backgroundColorOpaque;
    private final MutableState icon$delegate;
    private final ScreenCaptureIconInteractor iconInteractor;
    private final MutableState label$delegate;
    private final ScreenCaptureLabelInteractor labelInteractor;
    private final ScreenCaptureRecentTask model;
    private final MutableState thumbnail$delegate;
    private final ScreenCaptureThumbnailInteractor thumbnailInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecentTaskViewModel create(ScreenCaptureRecentTask screenCaptureRecentTask);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ RecentTaskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewModel;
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
                Object objM10820unboximpl;
                RecentTaskViewModel recentTaskViewModel;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskViewModel recentTaskViewModel2 = this.this$0;
                    ScreenCaptureIconInteractor screenCaptureIconInteractor = recentTaskViewModel2.iconInteractor;
                    ScreenCaptureRecentTask model = this.this$0.getModel();
                    this.L$0 = recentTaskViewModel2;
                    this.label = 1;
                    Object objM6580loadIcongIAlus = screenCaptureIconInteractor.m6580loadIcongIAlus(model, this);
                    if (objM6580loadIcongIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM10820unboximpl = objM6580loadIcongIAlus;
                    recentTaskViewModel = recentTaskViewModel2;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    recentTaskViewModel = (RecentTaskViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM10820unboximpl = ((Result) obj).m10820unboximpl();
                }
                recentTaskViewModel.setIcon(new Result(objM10820unboximpl));
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03982 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ RecentTaskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03982(RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03982(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03982) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM10820unboximpl;
                RecentTaskViewModel recentTaskViewModel;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskViewModel recentTaskViewModel2 = this.this$0;
                    ScreenCaptureLabelInteractor screenCaptureLabelInteractor = recentTaskViewModel2.labelInteractor;
                    ScreenCaptureRecentTask model = this.this$0.getModel();
                    this.L$0 = recentTaskViewModel2;
                    this.label = 1;
                    Object objM6581loadLabelgIAlus = screenCaptureLabelInteractor.m6581loadLabelgIAlus(model, this);
                    if (objM6581loadLabelgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM10820unboximpl = objM6581loadLabelgIAlus;
                    recentTaskViewModel = recentTaskViewModel2;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    recentTaskViewModel = (RecentTaskViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM10820unboximpl = ((Result) obj).m10820unboximpl();
                }
                recentTaskViewModel.setLabel(new Result(objM10820unboximpl));
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ RecentTaskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewModel;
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
                Object objM10820unboximpl;
                RecentTaskViewModel recentTaskViewModel;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskViewModel recentTaskViewModel2 = this.this$0;
                    ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor = recentTaskViewModel2.thumbnailInteractor;
                    ScreenCaptureRecentTask model = this.this$0.getModel();
                    this.L$0 = recentTaskViewModel2;
                    this.label = 1;
                    Object objM6583loadThumbnailgIAlus = screenCaptureThumbnailInteractor.m6583loadThumbnailgIAlus(model, this);
                    if (objM6583loadThumbnailgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM10820unboximpl = objM6583loadThumbnailgIAlus;
                    recentTaskViewModel = recentTaskViewModel2;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    recentTaskViewModel = (RecentTaskViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM10820unboximpl = ((Result) obj).m10820unboximpl();
                }
                recentTaskViewModel.setThumbnail(new Result(objM10820unboximpl));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = RecentTaskViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(RecentTaskViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03982(RecentTaskViewModel.this, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(RecentTaskViewModel.this, null), 7);
        }
    }

    public RecentTaskViewModel(ScreenCaptureRecentTask screenCaptureRecentTask, ScreenCaptureIconInteractor screenCaptureIconInteractor, ScreenCaptureLabelInteractor screenCaptureLabelInteractor, ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor) {
        long jM3018getBlack0d7_KjU;
        super(3, null, false);
        this.model = screenCaptureRecentTask;
        this.iconInteractor = screenCaptureIconInteractor;
        this.labelInteractor = screenCaptureLabelInteractor;
        this.thumbnailInteractor = screenCaptureThumbnailInteractor;
        this.icon$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.label$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.thumbnail$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        Integer backgroundColor = getModel().getBackgroundColor();
        if (backgroundColor != null) {
            long jColor = ColorKt.Color(backgroundColor.intValue());
            jM3018getBlack0d7_KjU = ColorKt.Color(Color.m3002getRedimpl(jColor), Color.m3001getGreenimpl(jColor), Color.m2999getBlueimpl(jColor), 1.0f, Color.m3000getColorSpaceimpl(jColor));
        } else {
            jM3018getBlack0d7_KjU = Color.Companion.m3018getBlack0d7_KjU();
        }
        this.backgroundColorOpaque = jM3018getBlack0d7_KjU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIcon(Result<Bitmap> result) {
        this.icon$delegate.setValue(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabel(Result<? extends CharSequence> result) {
        this.label$delegate.setValue(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThumbnail(Result<Bitmap> result) {
        this.thumbnail$delegate.setValue(result);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getBackgroundColorOpaque-0d7_KjU */
    public long mo6587getBackgroundColorOpaque0d7_KjU() {
        return this.backgroundColorOpaque;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getIcon-xLWZpok */
    public Result<Bitmap> mo6588getIconxLWZpok() {
        return (Result) this.icon$delegate.getValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getLabel-xLWZpok */
    public Result<CharSequence> mo6589getLabelxLWZpok() {
        return (Result) this.label$delegate.getValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getThumbnail-xLWZpok */
    public Result<Bitmap> mo6590getThumbnailxLWZpok() {
        return (Result) this.thumbnail$delegate.getValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    public ScreenCaptureRecentTask getModel() {
        return this.model;
    }
}
