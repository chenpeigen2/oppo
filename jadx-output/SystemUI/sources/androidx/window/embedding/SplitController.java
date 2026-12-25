package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import androidx.window.RequiresWindowSdkExtension;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SplitController {
    public static final Companion Companion = new Companion(0);
    private final EmbeddingBackend embeddingBackend;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.embedding.SplitController$splitInfoList$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, Continuation continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SplitController.this.new AnonymousClass1(this.$activity, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.L$0;
                SplitController$splitInfoList$1$$ExternalSyntheticLambda0 splitController$splitInfoList$1$$ExternalSyntheticLambda0 = new SplitController$splitInfoList$1$$ExternalSyntheticLambda0();
                splitController$splitInfoList$1$$ExternalSyntheticLambda0.f$0 = producerScope;
                VarHandle.storeStoreFence();
                SplitController.this.embeddingBackend.addSplitListenerForActivity(this.$activity, new ProfileInstaller$$ExternalSyntheticLambda0(), splitController$splitInfoList$1$$ExternalSyntheticLambda0);
                SplitController splitController = SplitController.this;
                SplitController$splitInfoList$1$$ExternalSyntheticLambda1 splitController$splitInfoList$1$$ExternalSyntheticLambda1 = new SplitController$splitInfoList$1$$ExternalSyntheticLambda1();
                splitController$splitInfoList$1$$ExternalSyntheticLambda1.f$0 = splitController;
                splitController$splitInfoList$1$$ExternalSyntheticLambda1.f$1 = splitController$splitInfoList$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, splitController$splitInfoList$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public SplitController(EmbeddingBackend embeddingBackend) {
        this.embeddingBackend = embeddingBackend;
    }

    public static final SplitController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final SplitSupportStatus getSplitSupportStatus() {
        return this.embeddingBackend.getSplitSupportStatus();
    }

    @RequiresWindowSdkExtension
    public final boolean pinTopActivityStack(int i, SplitPinRule splitPinRule) {
        return this.embeddingBackend.pinTopActivityStack(i, splitPinRule);
    }

    @RequiresWindowSdkExtension
    public final void setSplitAttributesCalculator(Function1 function1) {
        this.embeddingBackend.setSplitAttributesCalculator(function1);
    }

    public final Flow splitInfoList(Activity activity) {
        return FlowKt.callbackFlow(new AnonymousClass1(activity, null));
    }

    @RequiresWindowSdkExtension
    public final void updateSplitAttributes(SplitInfo splitInfo, SplitAttributes splitAttributes) {
        this.embeddingBackend.updateSplitAttributes(splitInfo, splitAttributes);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SplitSupportStatus {
        public final int rawValue;
        public static final Companion Companion = new Companion(0);
        public static final SplitSupportStatus SPLIT_AVAILABLE = new SplitSupportStatus(0);
        public static final SplitSupportStatus SPLIT_UNAVAILABLE = new SplitSupportStatus(1);
        public static final SplitSupportStatus SPLIT_ERROR_PROPERTY_NOT_DECLARED = new SplitSupportStatus(2);

        public SplitSupportStatus(int i) {
            this.rawValue = i;
        }

        public String toString() {
            int i = this.rawValue;
            return i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "SplitSupportStatus: ERROR_SPLIT_PROPERTY_NOT_DECLARED" : "SplitSupportStatus: UNAVAILABLE" : "SplitSupportStatus: AVAILABLE";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final SplitController getInstance(Context context) {
            return new SplitController(EmbeddingBackend.Companion.getInstance(context));
        }

        private Companion() {
        }
    }
}
