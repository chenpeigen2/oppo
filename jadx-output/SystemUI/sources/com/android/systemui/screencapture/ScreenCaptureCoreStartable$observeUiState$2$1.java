package com.android.systemui.screencapture;

import android.view.Display;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureCoreStartable$observeUiState$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenCaptureComponent $component;
    final /* synthetic */ ScreenCaptureType $type;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureCoreStartable$observeUiState$2$1(ScreenCaptureCoreStartable screenCaptureCoreStartable, ScreenCaptureType screenCaptureType, ScreenCaptureComponent screenCaptureComponent, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureCoreStartable;
        this.$type = screenCaptureType;
        this.$component = screenCaptureComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureCoreStartable$observeUiState$2$1 screenCaptureCoreStartable$observeUiState$2$1 = new ScreenCaptureCoreStartable$observeUiState$2$1(this.this$0, this.$type, this.$component, continuation);
        screenCaptureCoreStartable$observeUiState$2$1.L$0 = obj;
        return screenCaptureCoreStartable$observeUiState$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureCoreStartable$observeUiState$2$1) create((Display) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Display display = (Display) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenCaptureCoreStartable screenCaptureCoreStartable = this.this$0;
            ScreenCaptureType screenCaptureType = this.$type;
            ScreenCaptureComponent screenCaptureComponent = this.$component;
            this.L$0 = SpillingKt.nullOutSpilledVariable(display);
            this.label = 1;
            screenCaptureCoreStartable.getClass();
            SystemUIDialog systemUIDialogCreate = screenCaptureComponent.screenCaptureUiDialogFactory().create(display, screenCaptureType);
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            ScreenCaptureCoreStartable$showUi$2$1 screenCaptureCoreStartable$showUi$2$1 = new ScreenCaptureCoreStartable$showUi$2$1();
            screenCaptureCoreStartable$showUi$2$1.$invocation = cancellableContinuationImpl;
            VarHandle.storeStoreFence();
            systemUIDialogCreate.setOnDismissListener(screenCaptureCoreStartable$showUi$2$1);
            systemUIDialogCreate.show();
            ScreenCaptureCoreStartable$showUi$2$2 screenCaptureCoreStartable$showUi$2$2 = new ScreenCaptureCoreStartable$showUi$2$2();
            screenCaptureCoreStartable$showUi$2$2.$dialog = systemUIDialogCreate;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.invokeOnCancellation(screenCaptureCoreStartable$showUi$2$2);
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                result = Unit.INSTANCE;
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.screenCaptureUiInteractor.hide(this.$type);
        return Unit.INSTANCE;
    }
}
