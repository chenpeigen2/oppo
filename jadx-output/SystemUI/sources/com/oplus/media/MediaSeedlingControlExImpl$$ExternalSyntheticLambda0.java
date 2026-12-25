package com.oplus.media;

import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MediaSeedlingControlExImpl$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zIsFluidDevice = FeatureOption.isFluidDevice();
        MediaSeedlingControlExImpl$isSupportFluidFeature$2$1$1 mediaSeedlingControlExImpl$isSupportFluidFeature$2$1$1 = new MediaSeedlingControlExImpl$isSupportFluidFeature$2$1$1();
        mediaSeedlingControlExImpl$isSupportFluidFeature$2$1$1.$it = zIsFluidDevice;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaSeedlingDebug("MediaSeedlingControlExImpl", mediaSeedlingControlExImpl$isSupportFluidFeature$2$1$1);
        return Boolean.valueOf(zIsFluidDevice);
    }
}
