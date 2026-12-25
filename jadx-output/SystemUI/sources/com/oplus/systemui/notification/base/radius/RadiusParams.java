package com.oplus.systemui.notification.base.radius;

import android.content.Context;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RadiusParams {
    private static final String GROUP_NAME = "通用";
    private static final String SERVER_NAME = "个人调试";
    public static final RadiusParams INSTANCE = new RadiusParams();
    private static final Lazy CARD_MENU_CONER$delegate = LazyKt__LazyJVMKt.lazy(new RadiusParams$$ExternalSyntheticLambda0());

    public final Scalar getCARD_MENU_CONER() {
        return (Scalar) CARD_MENU_CONER$delegate.getValue();
    }

    public final void initOliveLink(Context context) {
        OliveLinkConnector.INSTANCE.start(context, SERVER_NAME);
    }
}
