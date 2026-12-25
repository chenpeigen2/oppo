package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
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
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FaceHelpMessageDeferralInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FaceHelpMessageDeferralInteractor this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    AcquiredFaceAuthenticationStatus acquiredFaceAuthenticationStatus = (AcquiredFaceAuthenticationStatus) obj;
                    FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor = this.this$0;
                    if (acquiredFaceAuthenticationStatus.getAcquiredInfo() == 20) {
                        faceHelpMessageDeferralInteractor.faceHelpMessageDeferral.reset();
                    }
                    faceHelpMessageDeferralInteractor.faceHelpMessageDeferral.processFrame(acquiredFaceAuthenticationStatus.getAcquiredInfo());
                    break;
                default:
                    HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = (HelpFaceAuthenticationStatus) obj;
                    String msg = helpFaceAuthenticationStatus.getMsg();
                    if (msg != null) {
                        this.this$0.faceHelpMessageDeferral.updateMessage(helpFaceAuthenticationStatus.getMsgId(), msg);
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1(FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = faceHelpMessageDeferralInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowTransformLatest = FlowKt.transformLatest(this.this$0.biometricSettingsInteractor.isFaceAuthEnrolledAndEnabled(), new FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1$invokeSuspend$$inlined$flatMapLatest$1(this.this$0, null));
            FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = faceHelpMessageDeferralInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowTransformLatest.collect(anonymousClass2, this) == coroutine_suspended) {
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
