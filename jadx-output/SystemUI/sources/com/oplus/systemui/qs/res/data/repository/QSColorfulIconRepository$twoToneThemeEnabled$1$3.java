package com.oplus.systemui.qs.res.data.repository;

import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OnePlusQsColorUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class QSColorfulIconRepository$twoToneThemeEnabled$1$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $user;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSColorfulIconRepository$twoToneThemeEnabled$1$3(int i, Continuation continuation) {
        super(2, continuation);
        this.$user = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSColorfulIconRepository$twoToneThemeEnabled$1$3 qSColorfulIconRepository$twoToneThemeEnabled$1$3 = new QSColorfulIconRepository$twoToneThemeEnabled$1$3(this.$user, continuation);
        qSColorfulIconRepository$twoToneThemeEnabled$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return qSColorfulIconRepository$twoToneThemeEnabled$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((QSColorfulIconRepository$twoToneThemeEnabled$1$3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OnePlusQsColorUtil.INSTANCE.setEnableTwoToneTheme(z);
        LogUtil.i$default(LogUtil.TAG_QS, "QSColorfulIconRepository", "twoToneThemeEnabled flow emit: " + z + " (user=" + this.$user + ")", null, 8);
        return Unit.INSTANCE;
    }
}
