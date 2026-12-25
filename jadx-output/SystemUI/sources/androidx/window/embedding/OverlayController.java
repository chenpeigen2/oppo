package androidx.window.embedding;

import android.content.Context;
import android.os.Bundle;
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
public final class OverlayController {
    public static final Companion Companion = new Companion(0);
    private final EmbeddingBackend backend;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.embedding.OverlayController$overlayInfo$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $overlayTag;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$overlayTag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = OverlayController.this.new AnonymousClass1(this.$overlayTag, continuation);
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
                OverlayController$overlayInfo$1$$ExternalSyntheticLambda0 overlayController$overlayInfo$1$$ExternalSyntheticLambda0 = new OverlayController$overlayInfo$1$$ExternalSyntheticLambda0();
                overlayController$overlayInfo$1$$ExternalSyntheticLambda0.f$0 = producerScope;
                VarHandle.storeStoreFence();
                OverlayController.this.backend.addOverlayInfoCallback(this.$overlayTag, new ProfileInstaller$$ExternalSyntheticLambda0(), overlayController$overlayInfo$1$$ExternalSyntheticLambda0);
                OverlayController overlayController = OverlayController.this;
                OverlayController$overlayInfo$1$$ExternalSyntheticLambda1 overlayController$overlayInfo$1$$ExternalSyntheticLambda1 = new OverlayController$overlayInfo$1$$ExternalSyntheticLambda1();
                overlayController$overlayInfo$1$$ExternalSyntheticLambda1.f$0 = overlayController;
                overlayController$overlayInfo$1$$ExternalSyntheticLambda1.f$1 = overlayController$overlayInfo$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, overlayController$overlayInfo$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public OverlayController(EmbeddingBackend embeddingBackend) {
        this.backend = embeddingBackend;
    }

    public static final OverlayController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    @RequiresWindowSdkExtension
    public final Flow overlayInfo(String str) {
        return FlowKt.callbackFlow(new AnonymousClass1(str, null));
    }

    @RequiresWindowSdkExtension
    public final void setOverlayAttributesCalculator(Function1 function1) {
        this.backend.setOverlayAttributesCalculator(function1);
    }

    @RequiresWindowSdkExtension
    public final Bundle setOverlayCreateParams$window(Bundle bundle, OverlayCreateParams overlayCreateParams) {
        return this.backend.setOverlayCreateParams(bundle, overlayCreateParams);
    }

    @RequiresWindowSdkExtension
    public final void updateOverlayAttributes(String str, OverlayAttributes overlayAttributes) {
        this.backend.updateOverlayAttributes(str, overlayAttributes);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final OverlayController getInstance(Context context) {
            return new OverlayController(EmbeddingBackend.Companion.getInstance(context));
        }

        private Companion() {
        }
    }
}
