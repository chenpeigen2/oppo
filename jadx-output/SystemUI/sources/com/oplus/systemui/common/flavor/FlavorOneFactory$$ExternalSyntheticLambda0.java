package com.oplus.systemui.common.flavor;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.common.flavor.minicapsule.MiniCapsuleManager;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FlavorOneFactory$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
            FlavorOneFeatureOption.INSTANCE.getClass();
            OplusLockIconView$$ExternalSyntheticOutline0.m("null() called , support mini capsule = ", "FlavorOneFactory-->", "SystemUi--MiniCapsule", FlavorOneFeatureOption.isSupportMiniCapsule());
        }
        return new MiniCapsuleManager();
    }
}
