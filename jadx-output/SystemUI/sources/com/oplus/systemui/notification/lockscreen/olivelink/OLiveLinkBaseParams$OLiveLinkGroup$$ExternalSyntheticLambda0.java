package com.oplus.systemui.notification.lockscreen.olivelink;

import com.oplus.systemui.notification.lockscreen.olivelink.OLiveLinkBaseParams;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OLiveLinkBaseParams$OLiveLinkGroup$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OLiveLinkBaseParams.OLiveLinkGroup f$0;
    public /* synthetic */ String f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OLiveLinkBaseParams.OLiveLinkGroup oLiveLinkGroup = this.f$0;
        return String.format("%02d.%s", Arrays.copyOf(new Object[]{Integer.valueOf(oLiveLinkGroup.groupIndex), this.f$1}, 2));
    }
}
