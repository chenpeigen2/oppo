package com.oplus.deviceplugin.sdk.presenter;

import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class b extends SuspendLambda implements Function2 {
    public final /* synthetic */ l a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, Continuation continuation) {
        super(2, continuation);
        this.a = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new b(this.a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        l lVar = this.a;
        com.oplus.deviceplugin.sdk.port.b bVar = lVar.h;
        if (bVar != null) {
            bVar.a(PluginUtils.safeGetSettingsSystemIntForUser(lVar.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2));
        }
        return Unit.INSTANCE;
    }
}
