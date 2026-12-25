package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingButtonState;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ BluetoothDetailsContentViewModel.DetailsUIState $detailsUIState;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1(BluetoothDetailsContentViewModel.DetailsUIState detailsUIState, Context context, Continuation continuation) {
        super(2, continuation);
        this.$detailsUIState = detailsUIState;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1 = new BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1(this.$detailsUIState, this.$context, continuation);
        bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1.L$0 = obj;
        return bluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDetailsContentViewModel$updateDetailsUIState$2$5$1) create((AudioSharingButtonState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioSharingButtonState audioSharingButtonState = (AudioSharingButtonState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (audioSharingButtonState instanceof AudioSharingButtonState.Visible) {
            AudioSharingButtonState.Visible visible = (AudioSharingButtonState.Visible) audioSharingButtonState;
            this.$detailsUIState.getAudioSharingButton().setValue(new BluetoothDetailsContentViewModel.AudioSharingButton(0, this.$context.getString(visible.getResId()), visible.isActive));
        } else {
            if (!(audioSharingButtonState instanceof AudioSharingButtonState.Gone)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            this.$detailsUIState.getAudioSharingButton().setValue(new BluetoothDetailsContentViewModel.AudioSharingButton(8, null, false));
        }
        return Unit.INSTANCE;
    }
}
