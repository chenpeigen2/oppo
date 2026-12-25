package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.IUserInitializationCompleteCallback;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AccessibilityQsShortcutsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1(AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = accessibilityQsShortcutsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1 accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1 = new AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1(this.this$0, continuation);
        accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1.L$0 = obj;
        return accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IUserInitializationCompleteCallback iUserInitializationCompleteCallback = new IUserInitializationCompleteCallback.Stub() { // from class: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$callback$1
                public void onUserInitializationComplete(int i2) {
                    producerScope.mo11133trySendJP2dKIU(Integer.valueOf(i2));
                }
            };
            this.this$0.manager.registerUserInitializationCompleteCallback(iUserInitializationCompleteCallback);
            AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl = this.this$0;
            AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0 accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0 = new AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0();
            accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0.f$0 = accessibilityQsShortcutsRepositoryImpl;
            accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0.f$1 = iUserInitializationCompleteCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(iUserInitializationCompleteCallback);
            this.label = 1;
            if (BuildScopeKt.awaitClose(accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
