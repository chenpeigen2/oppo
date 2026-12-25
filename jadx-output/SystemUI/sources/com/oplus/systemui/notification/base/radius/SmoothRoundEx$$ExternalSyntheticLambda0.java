package com.oplus.systemui.notification.base.radius;

import android.content.Context;
import com.android.systemui.DependencyEx;
import com.oplus.view.OplusSmoothRoundedManager;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SmoothRoundEx$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        if (OplusSmoothRoundedManager.isSmoothRadiusOn() && ScrimUtil.isMiddleOrHighAnimLevel((Context) DependencyEx.sDependency.getDependency(Context.class), false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
