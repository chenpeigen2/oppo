package com.oplus.systemui.palmunlock.data;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class PalmRepositoryImpl$sysStateModel$1$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$sysStateModel$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ PalmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1 $screenStateObserver;
        public /* synthetic */ PalmRepositoryImpl$sysStateModel$1$1$unlockListener$1 $unlockListener;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).removeObserver(this.$screenStateObserver);
            MultiUserManager.Companion.getInstance().removeListener(this.$unlockListener);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PalmRepositoryImpl$sysStateModel$1$1 palmRepositoryImpl$sysStateModel$1$1 = new PalmRepositoryImpl$sysStateModel$1$1(2, continuation);
        palmRepositoryImpl$sysStateModel$1$1.L$0 = obj;
        return palmRepositoryImpl$sysStateModel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PalmRepositoryImpl$sysStateModel$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.oplus.systemui.palmunlock.data.SysStateModel] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ref$ObjectRefM.element = new SysStateModel(false, false);
            PalmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1 palmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1 = new PalmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1();
            palmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1.$model = ref$ObjectRefM;
            palmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            PalmRepositoryImpl$sysStateModel$1$1$unlockListener$1 palmRepositoryImpl$sysStateModel$1$1$unlockListener$1 = new PalmRepositoryImpl$sysStateModel$1$1$unlockListener$1();
            palmRepositoryImpl$sysStateModel$1$1$unlockListener$1.$model = ref$ObjectRefM;
            palmRepositoryImpl$sysStateModel$1$1$unlockListener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).mObservers.add(palmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1);
            MultiUserManager.Companion.getInstance().addListener(palmRepositoryImpl$sysStateModel$1$1$unlockListener$1);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$screenStateObserver = palmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1;
            anonymousClass1.$unlockListener = palmRepositoryImpl$sysStateModel$1$1$unlockListener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
            this.L$2 = SpillingKt.nullOutSpilledVariable(palmRepositoryImpl$sysStateModel$1$1$screenStateObserver$1);
            this.L$3 = SpillingKt.nullOutSpilledVariable(palmRepositoryImpl$sysStateModel$1$1$unlockListener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutine_suspended) {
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
