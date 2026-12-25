package androidx.window.layout;

import android.content.Context;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class WindowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WindowInfoTrackerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1(WindowInfoTrackerImpl windowInfoTrackerImpl, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = windowInfoTrackerImpl;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1 windowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1 = new WindowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1(this.this$0, this.$context, continuation);
        windowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1.L$0 = obj;
        return windowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowInfoTrackerImpl$windowLayoutInfoInternal$engagementFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0 windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0 = new WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0(1);
            windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.engagementModeBackend.addEngagementLayoutChangeCallback(this.$context, new ProfileInstaller$$ExternalSyntheticLambda0(), windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0);
            WindowInfoTrackerImpl windowInfoTrackerImpl = this.this$0;
            WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1 windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1 = new WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1(1);
            windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1.f$0 = windowInfoTrackerImpl;
            windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1.f$1 = windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, windowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
