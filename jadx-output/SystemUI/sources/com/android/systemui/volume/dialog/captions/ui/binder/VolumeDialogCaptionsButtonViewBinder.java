package com.android.systemui.volume.dialog.captions.ui.binder;

import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.volume.CaptionsToggleImageButton;
import com.android.systemui.volume.dialog.captions.ui.viewmodel.VolumeDialogCaptionsButtonViewModel;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogCaptionsButtonViewBinder implements ViewBinder {
    private static final Companion Companion = new Companion();
    private final Handler bgHandler;
    private final VolumeDialogViewModel dialogViewModel;
    private final VolumeDialogCaptionsButtonViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CaptionsToggleImageButton $captionsButton;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CaptionsToggleImageButton captionsToggleImageButton, Continuation continuation) {
            super(2, continuation);
            this.$captionsButton = captionsToggleImageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogCaptionsButtonViewBinder.this.new AnonymousClass1(this.$captionsButton, continuation);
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
                VolumeDialogViewModel volumeDialogViewModel = VolumeDialogCaptionsButtonViewBinder.this.dialogViewModel;
                View[] viewArr = {this.$captionsButton};
                this.label = 1;
                if (volumeDialogViewModel.addTouchableBounds(viewArr, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CaptionsToggleImageButton $captionsButton;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CaptionsToggleImageButton captionsToggleImageButton, Continuation continuation) {
            super(2, continuation);
            this.$captionsButton = captionsToggleImageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$captionsButton, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            this.$captionsButton.setVisibility(z ? 0 : 8);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ CaptionsToggleImageButton $captionsButton;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(CaptionsToggleImageButton captionsToggleImageButton, Continuation continuation) {
            super(2, continuation);
            this.$captionsButton = captionsToggleImageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$captionsButton, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((IndexedValue) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IndexedValue indexedValue = (IndexedValue) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int i = indexedValue.index;
            boolean zBooleanValue = ((Boolean) indexedValue.value).booleanValue();
            CaptionsToggleImageButton captionsToggleImageButton = this.$captionsButton;
            captionsToggleImageButton.setImageResource(zBooleanValue ? R.drawable.ic_volume_odi_captions : R.drawable.ic_volume_odi_captions_disabled);
            captionsToggleImageButton.setColorFilter(captionsToggleImageButton.getContext().getColor(zBooleanValue ? android.R.color.primary_text_default_material_dark : android.R.color.primary_text_holo_light));
            TransitionDrawable transitionDrawable = (TransitionDrawable) captionsToggleImageButton.getBackground();
            transitionDrawable.setCrossFadeEnabled(true);
            if (i == 0) {
                if (zBooleanValue) {
                    transitionDrawable.startTransition(0);
                }
            } else if (zBooleanValue) {
                transitionDrawable.startTransition(500);
            } else {
                transitionDrawable.reverseTransition(500);
            }
            captionsToggleImageButton.setCaptionsEnabled(zBooleanValue);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$4, reason: invalid class name */
    public final class AnonymousClass4 {
        public /* synthetic */ VolumeDialogCaptionsButtonViewBinder this$0;
    }

    public VolumeDialogCaptionsButtonViewBinder(VolumeDialogCaptionsButtonViewModel volumeDialogCaptionsButtonViewModel, VolumeDialogViewModel volumeDialogViewModel, Handler handler) {
        this.viewModel = volumeDialogCaptionsButtonViewModel;
        this.dialogViewModel = volumeDialogViewModel;
        this.bgHandler = handler;
    }

    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public void bind(CoroutineScope coroutineScope, View view) {
        CaptionsToggleImageButton captionsToggleImageButton = (CaptionsToggleImageButton) view.requireViewById(R.id.odi_captions_icon);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDCBVB#addTouchableBounds", null, null, new AnonymousClass1(captionsToggleImageButton, null), 6);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(this.viewModel.isVisible(), new AnonymousClass2(captionsToggleImageButton, null)), "VDCBVB#isVisible", coroutineScope);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(FlowKt.withIndex(this.viewModel.isEnable()), new AnonymousClass3(captionsToggleImageButton, null)), "VDCBVB#isEnabled", coroutineScope);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        Handler handler = this.bgHandler;
        captionsToggleImageButton.mConfirmedTapListener = anonymousClass4;
        if (captionsToggleImageButton.mGestureDetector == null) {
            captionsToggleImageButton.mGestureDetector = new GestureDetector(captionsToggleImageButton.getContext(), captionsToggleImageButton.mGestureListener, handler);
        }
    }
}
