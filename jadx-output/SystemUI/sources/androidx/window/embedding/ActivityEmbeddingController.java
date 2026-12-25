package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.window.RequiresWindowSdkExtension;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActivityEmbeddingController {
    public static final Companion Companion = new Companion(0);
    private final EmbeddingBackend backend;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.embedding.ActivityEmbeddingController$embeddedActivityWindowInfo$1, reason: invalid class name */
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
            AnonymousClass1 anonymousClass1 = ActivityEmbeddingController.this.new AnonymousClass1(this.$activity, continuation);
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
                ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0 activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0 = new ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0();
                activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0.f$0 = producerScope;
                VarHandle.storeStoreFence();
                ActivityEmbeddingController.this.backend.addEmbeddedActivityWindowInfoCallbackForActivity(this.$activity, activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0);
                ActivityEmbeddingController activityEmbeddingController = ActivityEmbeddingController.this;
                ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1 activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1 = new ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1();
                activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1.f$0 = activityEmbeddingController;
                activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1.f$1 = activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, activityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public ActivityEmbeddingController(EmbeddingBackend embeddingBackend) {
        this.backend = embeddingBackend;
    }

    public static final ActivityEmbeddingController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    @RequiresWindowSdkExtension
    public final Flow embeddedActivityWindowInfo(Activity activity) {
        return FlowKt.callbackFlow(new AnonymousClass1(activity, null));
    }

    @RequiresWindowSdkExtension
    public final void finishActivityStacks(Set<ActivityStack> set) {
        this.backend.finishActivityStacks(set);
    }

    public final ActivityStack getActivityStack(Activity activity) {
        return this.backend.getActivityStack(activity);
    }

    public final boolean isActivityEmbedded(Activity activity) {
        return this.backend.isActivityEmbedded(activity);
    }

    @RequiresWindowSdkExtension
    public final void setEmbeddingConfiguration(EmbeddingConfiguration embeddingConfiguration) {
        this.backend.setEmbeddingConfiguration(embeddingConfiguration);
    }

    @RequiresWindowSdkExtension
    public final Bundle setLaunchingActivityStack$window(Bundle bundle, ActivityStack activityStack) {
        return this.backend.setLaunchingActivityStack(bundle, activityStack);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final ActivityEmbeddingController getInstance(Context context) {
            return new ActivityEmbeddingController(EmbeddingBackend.Companion.getInstance(context));
        }

        private Companion() {
        }
    }
}
