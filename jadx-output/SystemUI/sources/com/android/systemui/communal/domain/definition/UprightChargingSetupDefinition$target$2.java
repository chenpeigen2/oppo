package com.android.systemui.communal.domain.definition;

import android.content.ComponentName;
import com.android.systemui.R;
import com.android.systemui.communal.domain.definition.SetupTarget;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UprightChargingSetupDefinition$target$2 implements Function0 {
    public /* synthetic */ UprightChargingSetupDefinition this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(this.this$0.resources.getString(R.string.config_communalUprightChargingSetupActivityComponent));
        ComponentName componentNameM5581constructorimpl = componentNameUnflattenFromString != null ? SetupTarget.Activity.m5581constructorimpl(componentNameUnflattenFromString) : null;
        if (componentNameM5581constructorimpl != null) {
            return new SetupTarget.Activity(componentNameM5581constructorimpl);
        }
        return null;
    }
}
