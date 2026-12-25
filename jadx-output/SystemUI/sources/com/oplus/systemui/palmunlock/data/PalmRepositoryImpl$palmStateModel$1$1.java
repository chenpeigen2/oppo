package com.oplus.systemui.palmunlock.data;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.oplus.systemui.palmunlock.observer.HandUpSwitchObserver;
import com.oplus.systemui.palmunlock.observer.PalmUnlockFillLightObserver;
import com.oplus.systemui.palmunlock.observer.PalmUnlockStayOnObserver;
import com.oplus.systemui.palmunlock.observer.PalmUnlockSwitchObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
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
final class PalmRepositoryImpl$palmStateModel$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $it;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ PalmRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ Context $context;
        public /* synthetic */ PalmRepositoryImpl$palmStateModel$1$1$enrollListener$1 $enrollListener;
        public /* synthetic */ PalmRepositoryImpl$palmStateModel$1$1$handUpSwitchObserver$1 $handUpSwitchObserver;
        public /* synthetic */ PalmRepositoryImpl$palmStateModel$1$1$stayOnObserver$1 $stayOnObserver;
        public /* synthetic */ PalmRepositoryImpl$palmStateModel$1$1$unlockFillLightObserver$1 $unlockFillLightObserver;
        public /* synthetic */ PalmRepositoryImpl$palmStateModel$1$1$unlockSwitchObserver$1 $unlockSwitchObserver;
        public /* synthetic */ PalmRepositoryImpl this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            unregister(this.$context);
            unregister(this.$context);
            unregister(this.$context);
            unregister(this.$context);
            this.this$0.palmEnrollManager.removeListener(this.$enrollListener);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PalmRepositoryImpl$palmStateModel$1$1(PalmRepositoryImpl palmRepositoryImpl, Context context, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = palmRepositoryImpl;
        this.$context = context;
        this.$it = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PalmRepositoryImpl$palmStateModel$1$1 palmRepositoryImpl$palmStateModel$1$1 = new PalmRepositoryImpl$palmStateModel$1$1(this.this$0, this.$context, this.$it, continuation);
        palmRepositoryImpl$palmStateModel$1$1.L$0 = obj;
        return palmRepositoryImpl$palmStateModel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PalmRepositoryImpl$palmStateModel$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.oplus.systemui.palmunlock.data.PalmStateModel] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$handUpSwitchObserver$1, com.oplusos.systemui.common.observer.AbstractObserver, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$unlockFillLightObserver$1, com.oplusos.systemui.common.observer.AbstractObserver, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$stayOnObserver$1, com.oplusos.systemui.common.observer.AbstractObserver, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$unlockSwitchObserver$1, com.oplusos.systemui.common.observer.AbstractObserver, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            final Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ref$ObjectRefM.element = this.this$0.getInitPalmState(this.$it, this.$context);
            final Context context = this.$context;
            ?? r2 = new HandUpSwitchObserver() { // from class: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$handUpSwitchObserver$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v5, types: [T, com.oplus.systemui.palmunlock.data.PalmStateModel, java.lang.Object] */
                @Override // com.oplusos.systemui.common.observer.AbstractObserver
                public final void onChange(boolean z) {
                    boolean z2 = AbsSettingsValueProxy.getSecureIntValue(context, "oplus_customize_gesture_wake_up", 1) == 1;
                    boolean normalDebug = LogUtil.getNormalDebug();
                    Ref$ObjectRef ref$ObjectRef = ref$ObjectRefM;
                    if (normalDebug && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->".concat("PalmStateModel ... HandUpSwitchObserver onChange: enabled = " + z2 + " , origin model = " + ref$ObjectRef.element));
                    }
                    ?? Copy$default = PalmStateModel.copy$default((PalmStateModel) ref$ObjectRef.element, false, z2, false, false, false, 29);
                    ref$ObjectRef.element = Copy$default;
                    producerScope.mo11133trySendJP2dKIU(Copy$default);
                }
            };
            final Context context2 = this.$context;
            ?? r4 = new PalmUnlockFillLightObserver() { // from class: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$unlockFillLightObserver$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r9v5, types: [T, com.oplus.systemui.palmunlock.data.PalmStateModel, java.lang.Object] */
                @Override // com.oplusos.systemui.common.observer.AbstractObserver
                public final void onChange(boolean z) {
                    boolean z2 = AbsSettingsValueProxy.getSecureIntValue(context2, "oplus_customize_palm_unlock_screen_fill_light", -1) == 1;
                    boolean normalDebug = LogUtil.getNormalDebug();
                    Ref$ObjectRef ref$ObjectRef = ref$ObjectRefM;
                    if (normalDebug && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->".concat("PalmStateModel ... PalmUnlockFillLightObserver onChange: enabled = " + z2 + " , origin model = " + ref$ObjectRef.element));
                    }
                    ?? Copy$default = PalmStateModel.copy$default((PalmStateModel) ref$ObjectRef.element, false, false, false, z2, false, 23);
                    ref$ObjectRef.element = Copy$default;
                    producerScope.mo11133trySendJP2dKIU(Copy$default);
                }
            };
            final Context context3 = this.$context;
            ?? r5 = new PalmUnlockStayOnObserver() { // from class: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$stayOnObserver$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r9v5, types: [T, com.oplus.systemui.palmunlock.data.PalmStateModel, java.lang.Object] */
                @Override // com.oplusos.systemui.common.observer.AbstractObserver
                public final void onChange(boolean z) {
                    boolean z2 = AbsSettingsValueProxy.getSecureIntValue(context3, "oplus_customize_palm_unlock_remain_unlock_switch", -1) == 1;
                    boolean normalDebug = LogUtil.getNormalDebug();
                    Ref$ObjectRef ref$ObjectRef = ref$ObjectRefM;
                    if (normalDebug && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->".concat("PalmStateModel ... PalmUnlockStayOnObserver onChange: enabled = " + z2 + " , origin model = " + ref$ObjectRef.element));
                    }
                    ?? Copy$default = PalmStateModel.copy$default((PalmStateModel) ref$ObjectRef.element, false, false, z2, false, false, 27);
                    ref$ObjectRef.element = Copy$default;
                    producerScope.mo11133trySendJP2dKIU(Copy$default);
                }
            };
            final Context context4 = this.$context;
            ?? r6 = new PalmUnlockSwitchObserver() { // from class: com.oplus.systemui.palmunlock.data.PalmRepositoryImpl$palmStateModel$1$1$unlockSwitchObserver$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r9v5, types: [T, com.oplus.systemui.palmunlock.data.PalmStateModel, java.lang.Object] */
                @Override // com.oplusos.systemui.common.observer.AbstractObserver
                public final void onChange(boolean z) {
                    boolean z2 = AbsSettingsValueProxy.getSecureIntValue(context4, "oplus_customize_palm_unlock_switch", -1) == 1;
                    boolean normalDebug = LogUtil.getNormalDebug();
                    Ref$ObjectRef ref$ObjectRef = ref$ObjectRefM;
                    if (normalDebug && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->".concat("PalmStateModel ... PalmUnlockSwitchObserver onChange: enabled = " + z2 + " , origin model = " + ref$ObjectRef.element));
                    }
                    ?? Copy$default = PalmStateModel.copy$default((PalmStateModel) ref$ObjectRef.element, z2, false, false, false, false, 30);
                    ref$ObjectRef.element = Copy$default;
                    producerScope.mo11133trySendJP2dKIU(Copy$default);
                }
            };
            PalmRepositoryImpl palmRepositoryImpl = this.this$0;
            int i2 = this.$it;
            PalmRepositoryImpl$palmStateModel$1$1$enrollListener$1 palmRepositoryImpl$palmStateModel$1$1$enrollListener$1 = new PalmRepositoryImpl$palmStateModel$1$1$enrollListener$1();
            palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.$model = ref$ObjectRefM;
            palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.this$0 = palmRepositoryImpl;
            palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.$it = i2;
            palmRepositoryImpl$palmStateModel$1$1$enrollListener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            r2.registerForUserSwitch(this.$context, -1, false);
            r4.registerForUserSwitch(this.$context, -1, false);
            r5.registerForUserSwitch(this.$context, -1, false);
            r6.registerForUserSwitch(this.$context, -1, false);
            this.this$0.palmEnrollManager.addListener(palmRepositoryImpl$palmStateModel$1$1$enrollListener$1);
            Context context5 = this.$context;
            PalmRepositoryImpl palmRepositoryImpl2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$handUpSwitchObserver = r2;
            anonymousClass1.$context = context5;
            anonymousClass1.$unlockFillLightObserver = r4;
            anonymousClass1.$stayOnObserver = r5;
            anonymousClass1.$unlockSwitchObserver = r6;
            anonymousClass1.this$0 = palmRepositoryImpl2;
            anonymousClass1.$enrollListener = palmRepositoryImpl$palmStateModel$1$1$enrollListener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
            this.L$2 = SpillingKt.nullOutSpilledVariable(r2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(r4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(r5);
            this.L$5 = SpillingKt.nullOutSpilledVariable(r6);
            this.L$6 = SpillingKt.nullOutSpilledVariable(palmRepositoryImpl$palmStateModel$1$1$enrollListener$1);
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
