package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.deviceentry.shared.model.BiometricMessage;
import com.android.systemui.temporarydisplay.ViewPriority;
import com.android.systemui.temporarydisplay.chipbar.ChipbarInfo;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class KeyguardChipbarViewBinder$handleBiometricMessagesOverOccludingApps$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardChipbarViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardChipbarViewBinder$handleBiometricMessagesOverOccludingApps$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ KeyguardChipbarViewBinder this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            BiometricMessage biometricMessage = (BiometricMessage) obj;
            KeyguardChipbarViewBinder keyguardChipbarViewBinder = this.this$0;
            if ((biometricMessage != null ? biometricMessage.getMessage() : null) != null) {
                keyguardChipbarViewBinder.chipbarCoordinator.displayView(new ChipbarInfo(new TintedIcon(new Icon.Resource(R.drawable.ic_lock, null), Integer.valueOf(ChipbarInfo.Companion.getDEFAULT_ICON_TINT())), new Text.Loaded(biometricMessage.getMessage()), null, null, false, "KeyguardChipbar", "KEYGUARD_CHIPBAR", 3500, "occluding_app_device_entry_unlock_msg", ViewPriority.CRITICAL, null));
            } else {
                keyguardChipbarViewBinder.chipbarCoordinator.removeView("occluding_app_device_entry_unlock_msg", "occludingAppMsgNull");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardChipbarViewBinder$handleBiometricMessagesOverOccludingApps$1(KeyguardChipbarViewBinder keyguardChipbarViewBinder, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardChipbarViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardChipbarViewBinder$handleBiometricMessagesOverOccludingApps$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardChipbarViewBinder$handleBiometricMessagesOverOccludingApps$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow message = this.this$0.occludingAppDeviceEntryInteractor.getMessage();
            KeyguardChipbarViewBinder keyguardChipbarViewBinder = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = keyguardChipbarViewBinder;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (message.collect(anonymousClass1, this) == coroutine_suspended) {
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
