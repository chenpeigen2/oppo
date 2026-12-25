package com.android.systemui.accessibility.data.repository;

import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AccessibilityShortcutsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2(AccessibilityShortcutsRepositoryImpl accessibilityShortcutsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = accessibilityShortcutsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2 accessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2 = new AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2(this.this$0, continuation);
        accessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2.L$0 = obj;
        return accessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2) create((AccessibilityTarget) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureSettingsRepository secureSettingsRepository;
        String str;
        AccessibilityTarget accessibilityTarget = (AccessibilityTarget) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SecureSettingsRepository secureSettingsRepository2 = this.this$0.secureSettingsRepository;
            String key = accessibilityTarget.getKey();
            SecureSettingsRepository secureSettingsRepository3 = this.this$0.secureSettingsRepository;
            String key2 = accessibilityTarget.getKey();
            this.L$0 = SpillingKt.nullOutSpilledVariable(accessibilityTarget);
            this.L$1 = secureSettingsRepository2;
            this.L$2 = key;
            this.label = 1;
            Object obj2 = secureSettingsRepository3.getInt(key2, 0, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = obj2;
            secureSettingsRepository = secureSettingsRepository2;
            str = key;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) this.L$2;
            secureSettingsRepository = (SecureSettingsRepository) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        return secureSettingsRepository.boolSetting(str, ((Number) obj).intValue() != 0);
    }
}
