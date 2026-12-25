package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.content.Context;
import android.widget.Toast;
import com.android.systemui.R;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class RecordDetailsSettingsKt$RecordDetailsSettings$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ ScreenCaptureRecordParametersViewModel $parametersViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsSettingsKt$RecordDetailsSettings$1$1(ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel, Context context, Continuation continuation) {
        super(2, continuation);
        this.$parametersViewModel = screenCaptureRecordParametersViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RecordDetailsSettingsKt$RecordDetailsSettings$1$1(this.$parametersViewModel, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RecordDetailsSettingsKt$RecordDetailsSettings$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$parametersViewModel.getShouldShowHint()) {
                Toast.makeText(this.$context, R.string.screen_record_selfie_hint, 0).show();
                ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel = this.$parametersViewModel;
                this.label = 1;
                if (screenCaptureRecordParametersViewModel.onCameraHintShown(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
