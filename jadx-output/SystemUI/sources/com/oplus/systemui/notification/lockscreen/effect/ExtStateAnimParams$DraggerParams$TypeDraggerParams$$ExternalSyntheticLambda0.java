package com.oplus.systemui.notification.lockscreen.effect;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ExtStateAnimParams$DraggerParams$TypeDraggerParams$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExtStateAnimParams.DraggerParams.TypeDraggerParams f$0;

    public /* synthetic */ ExtStateAnimParams$DraggerParams$TypeDraggerParams$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ExtStateAnimParams.DraggerParams.TypeDraggerParams typeDraggerParams = this.f$0;
        switch (i) {
            case 0:
                return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, ExtStateAnimParams.SERVER_NAME, Bundler$$ExternalSyntheticOutline0.m(typeDraggerParams.dragerType, " 跟手_阈值dp，到达后切三态状态"), typeDraggerParams.groupName, Integer.valueOf(typeDraggerParams.defaultValue.getDragMaxAction()), 16);
            default:
                return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, ExtStateAnimParams.SERVER_NAME, Bundler$$ExternalSyntheticOutline0.m(typeDraggerParams.dragerType, " _跟手spring曲线"), typeDraggerParams.defaultValue.getSpring().getBounce(), typeDraggerParams.defaultValue.getSpring().getResponse(), 0.0f, 0.0f, 0.0f, null, null, typeDraggerParams.groupName, 496);
        }
    }
}
