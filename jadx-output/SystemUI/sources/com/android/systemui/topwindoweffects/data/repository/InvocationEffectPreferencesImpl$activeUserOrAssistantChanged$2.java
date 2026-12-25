package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.RoleManager;
import com.android.systemui.user.data.model.SelectedUserModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ RoleManager $roleManager;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ InvocationEffectPreferencesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$2(InvocationEffectPreferencesImpl invocationEffectPreferencesImpl, RoleManager roleManager, Continuation continuation) {
        super(3, continuation);
        this.this$0 = invocationEffectPreferencesImpl;
        this.$roleManager = roleManager;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$2 invocationEffectPreferencesImpl$activeUserOrAssistantChanged$2 = new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$2(this.this$0, this.$roleManager, (Continuation) obj3);
        invocationEffectPreferencesImpl$activeUserOrAssistantChanged$2.L$0 = (String) obj;
        invocationEffectPreferencesImpl$activeUserOrAssistantChanged$2.L$1 = (SelectedUserModel) obj2;
        return invocationEffectPreferencesImpl$activeUserOrAssistantChanged$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        SelectedUserModel selectedUserModel = (SelectedUserModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int identifier = selectedUserModel.getUserInfo().getUserHandle().getIdentifier();
        InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = this.this$0;
        boolean z = (invocationEffectPreferencesImpl.activeUser == identifier && Intrinsics.areEqual(invocationEffectPreferencesImpl.activeAssistant, str)) ? false : true;
        if (z) {
            InvocationEffectPreferencesImpl invocationEffectPreferencesImpl2 = this.this$0;
            invocationEffectPreferencesImpl2.activeUser = identifier;
            String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(this.$roleManager.getRoleHoldersAsUser("android.app.role.ASSISTANT", ((SelectedUserModel) invocationEffectPreferencesImpl2.userRepository.getSelectedUser().getValue()).getUserInfo().getUserHandle()));
            if (str2 == null) {
                str2 = "";
            }
            invocationEffectPreferencesImpl2.activeAssistant = str2;
        }
        return Boxing.boxBoolean(z);
    }
}
