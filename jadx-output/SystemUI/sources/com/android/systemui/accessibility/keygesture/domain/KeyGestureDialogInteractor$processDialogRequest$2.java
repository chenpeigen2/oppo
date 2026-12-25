package com.android.systemui.accessibility.keygesture.domain;

import android.content.Intent;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class KeyGestureDialogInteractor$processDialogRequest$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Intent $intent;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ KeyGestureDialogInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyGestureDialogInteractor$processDialogRequest$2(Intent intent, KeyGestureDialogInteractor keyGestureDialogInteractor, Continuation continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.this$0 = keyGestureDialogInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyGestureDialogInteractor$processDialogRequest$2(this.$intent, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyGestureDialogInteractor$processDialogRequest$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zAreEqual = Intrinsics.areEqual(this.$intent.getAction(), KeyGestureDialogInteractor.LAUNCH_DIALOG_ACTION);
            int intExtra = this.$intent.getIntExtra("KEY_GESTURE_TYPE", 0);
            String stringExtra = this.$intent.getStringExtra("TARGET_NAME");
            int intExtra2 = this.$intent.getIntExtra("META_STATE", 0);
            int intExtra3 = this.$intent.getIntExtra("KEY_CODE", 0);
            int intExtra4 = this.$intent.getIntExtra("DISPLAY_ID", -1);
            this.this$0.getClass();
            if (stringExtra == null || stringExtra.length() == 0 || intExtra == 0 || intExtra2 == 0 || intExtra3 == 0 || intExtra4 == -1) {
                return TuplesKt.to(Boxing.boxBoolean(zAreEqual), null);
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(zAreEqual);
            AccessibilityShortcutsRepository accessibilityShortcutsRepository = this.this$0.repository;
            this.L$0 = SpillingKt.nullOutSpilledVariable(stringExtra);
            this.L$1 = boolBoxBoolean;
            this.Z$0 = zAreEqual;
            this.I$0 = intExtra;
            this.I$1 = intExtra2;
            this.I$2 = intExtra3;
            this.I$3 = intExtra4;
            this.label = 1;
            obj = accessibilityShortcutsRepository.getKeyGestureConfirmInfo(intExtra, intExtra2, intExtra3, stringExtra, intExtra4, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            bool = boolBoxBoolean;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bool = (Boolean) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        return TuplesKt.to(bool, obj);
    }
}
