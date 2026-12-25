package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.plugins.ActivityStarter;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceUtils$startActivityUnlocked$postKeyguardAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Context $context;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ int $userId;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        Object objM10817constructorimpl;
        int i = this.$userId;
        try {
            this.$context.startActivityAsUser(this.$intent, new UserHandle(i));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return false;
        }
        KgdLogUtil.e("AffordanceUtils", "Activity not found after dismiss keyguard ", thM10818exceptionOrNullimpl);
        return false;
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return false;
    }
}
