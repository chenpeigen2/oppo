package com.oplus.systemui.keyguard.data.quickaffordance;

import android.util.Log;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceExtraManager;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSnapchatAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 = this.f$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusSnapchatAffordanceConfig-->close snapchatChangedFlow");
        }
        AffordanceExtraManager.removeAppChangeCallback(oplusSnapchatAffordanceConfig$lockScreenState$1$callback$1);
        return Unit.INSTANCE;
    }
}
