package com.android.systemui.brightness.ui.compose;

import com.android.systemui.util.policy.PolicyRestriction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessSliderKt$BrightnessSlider$4$1 implements Function0 {
    public /* synthetic */ Function1 $onRestrictedClick;
    public /* synthetic */ PolicyRestriction.Restricted $restriction;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$onRestrictedClick.invoke(this.$restriction);
        return Unit.INSTANCE;
    }
}
