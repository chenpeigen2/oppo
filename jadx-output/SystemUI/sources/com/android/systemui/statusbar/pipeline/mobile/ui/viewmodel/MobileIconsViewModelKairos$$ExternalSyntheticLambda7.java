package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda7 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        State networkTypeIcon;
        State map;
        MobileIconViewModelKairos mobileIconViewModelKairos = (MobileIconViewModelKairos) ((Map) obj3).get((Integer) obj2);
        return (mobileIconViewModelKairos == null || (networkTypeIcon = mobileIconViewModelKairos.getNetworkTypeIcon()) == null || (map = StateKt.map(networkTypeIcon, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(1))) == null) ? StateKt.stateOf(Boolean.FALSE) : map;
    }
}
