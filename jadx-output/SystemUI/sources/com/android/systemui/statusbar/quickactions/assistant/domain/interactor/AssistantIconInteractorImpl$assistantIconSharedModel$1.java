package com.android.systemui.statusbar.quickactions.assistant.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.R;
import com.android.systemui.statusbar.quickactions.assistant.shared.model.AssistantIconSharedModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AssistantIconInteractorImpl$assistantIconSharedModel$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ AssistantIconInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssistantIconInteractorImpl$assistantIconSharedModel$1(AssistantIconInteractorImpl assistantIconInteractorImpl, Continuation continuation) {
        super(6, continuation);
        this.this$0 = assistantIconInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        AssistantIconInteractorImpl$assistantIconSharedModel$1 assistantIconInteractorImpl$assistantIconSharedModel$1 = new AssistantIconInteractorImpl$assistantIconSharedModel$1(this.this$0, (Continuation) obj6);
        assistantIconInteractorImpl$assistantIconSharedModel$1.Z$0 = zBooleanValue;
        assistantIconInteractorImpl$assistantIconSharedModel$1.Z$1 = zBooleanValue2;
        assistantIconInteractorImpl$assistantIconSharedModel$1.Z$2 = zBooleanValue3;
        assistantIconInteractorImpl$assistantIconSharedModel$1.Z$3 = zBooleanValue4;
        assistantIconInteractorImpl$assistantIconSharedModel$1.L$0 = (ComponentName) obj5;
        return assistantIconInteractorImpl$assistantIconSharedModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        ComponentName componentName = (ComponentName) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (z && z2 && z3 && z4 && componentName != null && !Intrinsics.areEqual(componentName.getPackageName(), "")) ? new AssistantIconSharedModel(componentName, Intrinsics.areEqual(componentName.getPackageName(), this.this$0.resources.getString(R.string.config_statusBarAssistantPackage)), false) : AssistantIconInteractorImpl.defaultSharedModel;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
