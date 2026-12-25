package com.android.systemui.statusbar.data.repository;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.user.data.repository.UserSwitcherRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardStatusBarRepositoryImpl implements KeyguardStatusBarRepository {
    private final Flow isKeyguardUserSwitcherConfigEnabled;
    private final Flow isKeyguardUserSwitcherEnabled;
    private final Flow relevantConfigChanges;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.data.repository.KeyguardStatusBarRepositoryImpl$isKeyguardUserSwitcherEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public KeyguardStatusBarRepositoryImpl(Context context, ConfigurationController configurationController, UserSwitcherRepository userSwitcherRepository) {
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardStatusBarRepositoryImpl$relevantConfigChanges$1(configurationController, null));
        this.relevantConfigChanges = flowConflatedCallbackFlow;
        Flow flowIsEnabled = userSwitcherRepository.isEnabled();
        KeyguardStatusBarRepositoryImpl$special$$inlined$map$1 keyguardStatusBarRepositoryImpl$special$$inlined$map$1 = new KeyguardStatusBarRepositoryImpl$special$$inlined$map$1();
        keyguardStatusBarRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsEnabled;
        VarHandle.storeStoreFence();
        Flow flowMerge = FlowKt.merge(keyguardStatusBarRepositoryImpl$special$$inlined$map$1, flowConflatedCallbackFlow);
        KeyguardStatusBarRepositoryImpl$special$$inlined$map$2 keyguardStatusBarRepositoryImpl$special$$inlined$map$2 = new KeyguardStatusBarRepositoryImpl$special$$inlined$map$2();
        keyguardStatusBarRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowMerge;
        keyguardStatusBarRepositoryImpl$special$$inlined$map$2.$context$inlined = context;
        VarHandle.storeStoreFence();
        this.isKeyguardUserSwitcherConfigEnabled = keyguardStatusBarRepositoryImpl$special$$inlined$map$2;
        this.isKeyguardUserSwitcherEnabled = FlowKt.combine(userSwitcherRepository.isEnabled(), keyguardStatusBarRepositoryImpl$special$$inlined$map$2, new AnonymousClass1(3, null));
    }

    @Override // com.android.systemui.statusbar.data.repository.KeyguardStatusBarRepository
    public Flow isKeyguardUserSwitcherEnabled() {
        return this.isKeyguardUserSwitcherEnabled;
    }
}
