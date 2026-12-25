package com.oplus.systemui.keyguard.clockstyle;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardWallpaperLayerCaptureController$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        int i2 = this.f$1;
        String str = this.f$2;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("syncCapture: skip invalid crop ", i, i2, SurfaceAnimValueHolder.PROPERTY_X, ", reason=");
        sbM.append(str);
        return sbM.toString();
    }
}
