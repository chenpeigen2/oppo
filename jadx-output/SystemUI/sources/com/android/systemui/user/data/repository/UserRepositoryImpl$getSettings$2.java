package com.android.systemui.user.data.repository;

import android.R;
import com.android.systemui.user.data.model.UserSwitcherSettingsModel;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class UserRepositoryImpl$getSettings$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$getSettings$2(UserRepositoryImpl userRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UserRepositoryImpl$getSettings$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserRepositoryImpl$getSettings$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.appContext.getResources().getBoolean(17892072)) {
            return new UserSwitcherSettingsModel(false, false, false);
        }
        return new UserSwitcherSettingsModel(this.this$0.globalSettings.getInt(UserRepositoryImpl.SETTING_SIMPLE_USER_SWITCHER, this.this$0.appContext.getResources().getBoolean(R.bool.config_lowPowerStandbySupported) ? 1 : 0) != 0, this.this$0.globalSettings.getInt("add_users_when_locked", 0) != 0, this.this$0.globalSettings.getInt(QsSettingsValueProxy.USER_SWITCHER_ENABLED, this.this$0.appContext.getResources().getBoolean(R.bool.config_windowActionBarSupported) ? 1 : 0) != 0);
    }
}
