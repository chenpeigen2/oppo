package com.android.systemui.screencapture.common.ui.viewmodel;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureDisplay;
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
public final class DisplayViewModel extends HydratedActivatable implements TargetViewModel {
    public final long backgroundColorOpaque;
    private final Result<Bitmap> icon;
    private final Result<CharSequence> label;
    private final ScreenCaptureDisplay model;
    private final MutableState thumbnail$delegate;
    private final ScreenCaptureThumbnailInteractor thumbnailInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DisplayViewModel create(ScreenCaptureDisplay screenCaptureDisplay);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.DisplayViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.DisplayViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ DisplayViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DisplayViewModel displayViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = displayViewModel;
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
                DisplayViewModel displayViewModel;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DisplayViewModel displayViewModel2 = this.this$0;
                    ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor = displayViewModel2.thumbnailInteractor;
                    ScreenCaptureDisplay model = this.this$0.getModel();
                    this.L$0 = displayViewModel2;
                    this.label = 1;
                    Object objM6582loadThumbnailgIAlus = screenCaptureThumbnailInteractor.m6582loadThumbnailgIAlus(model, this);
                    if (objM6582loadThumbnailgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM10820unboximpl = objM6582loadThumbnailgIAlus;
                    displayViewModel = displayViewModel2;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    displayViewModel = (DisplayViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM10820unboximpl = ((Result) obj).m10820unboximpl();
                }
                displayViewModel.setThumbnail(new Result(objM10820unboximpl));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DisplayViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CoroutineTracingKt.launchTraced$default(coroutineScope, "DisplayViewModel#thumbnail", null, null, new AnonymousClass1(DisplayViewModel.this, null), 6);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DisplayViewModel(ScreenCaptureDisplay screenCaptureDisplay, ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor) {
        super(3, null, false);
        this.model = screenCaptureDisplay;
        this.thumbnailInteractor = screenCaptureThumbnailInteractor;
        this.icon = new Result<>(Result.m10817constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Displays do not support icons"))));
        this.label = new Result<>(Result.m10817constructorimpl(getModel().getLabel()));
        this.thumbnail$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.backgroundColorOpaque = Color.Companion.m3018getBlack0d7_KjU();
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
        return this.icon;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getLabel-xLWZpok */
    public Result<CharSequence> mo6589getLabelxLWZpok() {
        return this.label;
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
    public ScreenCaptureDisplay getModel() {
        return this.model;
    }
}
