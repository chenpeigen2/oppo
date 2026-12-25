package com.android.systemui.dreams.homecontrols.shared;

import android.content.ComponentName;
import com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsComponentInfo;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class IHomeControlsRemoteProxyExtKt$controlsSettings$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ IHomeControlsRemoteProxy $this_controlsSettings;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IHomeControlsRemoteProxyExtKt$controlsSettings$1(IHomeControlsRemoteProxy iHomeControlsRemoteProxy, Continuation continuation) {
        super(2, continuation);
        this.$this_controlsSettings = iHomeControlsRemoteProxy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        IHomeControlsRemoteProxyExtKt$controlsSettings$1 iHomeControlsRemoteProxyExtKt$controlsSettings$1 = new IHomeControlsRemoteProxyExtKt$controlsSettings$1(this.$this_controlsSettings, continuation);
        iHomeControlsRemoteProxyExtKt$controlsSettings$1.L$0 = obj;
        return iHomeControlsRemoteProxyExtKt$controlsSettings$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IHomeControlsRemoteProxyExtKt$controlsSettings$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxyExtKt$controlsSettings$1$listener$1, com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r6 = new IOnControlsSettingsChangeListener.Stub() { // from class: com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxyExtKt$controlsSettings$1$listener$1
                @Override // com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener
                public void onControlsSettingsChanged(ComponentName componentName, boolean z) {
                    producerScope.mo11133trySendJP2dKIU(new HomeControlsComponentInfo(componentName, z));
                }
            };
            this.$this_controlsSettings.registerListenerForCurrentUser(r6);
            IHomeControlsRemoteProxy iHomeControlsRemoteProxy = this.$this_controlsSettings;
            IHomeControlsRemoteProxyExtKt$controlsSettings$1$$ExternalSyntheticLambda0 iHomeControlsRemoteProxyExtKt$controlsSettings$1$$ExternalSyntheticLambda0 = new IHomeControlsRemoteProxyExtKt$controlsSettings$1$$ExternalSyntheticLambda0();
            iHomeControlsRemoteProxyExtKt$controlsSettings$1$$ExternalSyntheticLambda0.f$0 = iHomeControlsRemoteProxy;
            iHomeControlsRemoteProxyExtKt$controlsSettings$1$$ExternalSyntheticLambda0.f$1 = r6;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r6);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, iHomeControlsRemoteProxyExtKt$controlsSettings$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
