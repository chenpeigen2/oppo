package com.android.systemui.brightness.ui.compose;

import androidx.compose.ui.draw.CacheDrawScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        float f = this.f$1;
        long j2 = this.f$2;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        long jMo240toSizeXkaWNTQ = cacheDrawScope.mo240toSizeXkaWNTQ(j);
        int i = (int) (jMo240toSizeXkaWNTQ >> 32);
        float fIntBitsToFloat = (Float.intBitsToFloat(i) * 2.0f) + Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32));
        int i2 = (int) (jMo240toSizeXkaWNTQ & 4294967295L);
        float fIntBitsToFloat2 = (Float.intBitsToFloat(i2) * 2.0f) + Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() & 4294967295L));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
        float f2 = -Float.intBitsToFloat(i);
        float f3 = -Float.intBitsToFloat(i2);
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        long jFloatToRawIntBits3 = Float.floatToRawIntBits(cacheDrawScope.getDensity() * f);
        BrightnessSliderKt$$ExternalSyntheticLambda21 brightnessSliderKt$$ExternalSyntheticLambda21 = new BrightnessSliderKt$$ExternalSyntheticLambda21();
        brightnessSliderKt$$ExternalSyntheticLambda21.f$0 = j2;
        brightnessSliderKt$$ExternalSyntheticLambda21.f$1 = jFloatToRawIntBits2;
        brightnessSliderKt$$ExternalSyntheticLambda21.f$2 = jFloatToRawIntBits;
        brightnessSliderKt$$ExternalSyntheticLambda21.f$3 = (Float.floatToRawIntBits(r5) & 4294967295L) | (jFloatToRawIntBits3 << 32);
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawBehind(brightnessSliderKt$$ExternalSyntheticLambda21);
    }
}
