package com.oplus.systemui.keyguard.clockstyle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneShotWallpaperLayerCapture f$0;

    public /* synthetic */ KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                oneShotWallpaperLayerCapture.stopCapture(str);
                break;
            default:
                oneShotWallpaperLayerCapture.startCapture(str);
                break;
        }
        return Unit.INSTANCE;
    }
}
