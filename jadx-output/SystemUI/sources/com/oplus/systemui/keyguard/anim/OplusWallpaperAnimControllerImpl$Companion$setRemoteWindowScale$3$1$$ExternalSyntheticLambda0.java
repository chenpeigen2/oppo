package com.oplus.systemui.keyguard.anim;

import android.graphics.Matrix;
import android.graphics.Point;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Point f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ long f$7;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        int i2 = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Point point = this.f$4;
        float f3 = this.f$5;
        boolean z = this.f$6;
        long j = this.f$7;
        Matrix matrix = OplusWallpaperAnimControllerImpl.matrix;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("setRemoteWindowScale w=", i, i2, " h=", " hS=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, " vS=", f2, " offset=");
        sbM.append(point);
        sbM.append(" scale=");
        sbM.append(f3);
        sbM.append(" shadeVisible=");
        sbM.append(z);
        sbM.append(" vsyncId=");
        sbM.append(j);
        sbM.append(" matrix=");
        sbM.append(matrix);
        return sbM.toString();
    }
}
