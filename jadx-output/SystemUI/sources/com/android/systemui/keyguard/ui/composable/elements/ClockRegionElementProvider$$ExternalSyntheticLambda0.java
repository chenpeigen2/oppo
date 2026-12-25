package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider.LargeClockRegionElement;
import com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider.SmallClockRegionElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClockRegionElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ClockRegionElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ClockRegionElementProvider clockRegionElementProvider = this.f$0;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new LockscreenElement[]{clockRegionElementProvider.new SmallClockRegionElement(), clockRegionElementProvider.new LargeClockRegionElement()});
    }
}
