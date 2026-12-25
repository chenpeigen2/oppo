package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;
import com.coui.appcompat.animation.touchanimation.param.olivelink.TouchMotionTierParams;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchMotionHandUpSpringResolver {
    public static final TouchMotionHandUpSpringResolver INSTANCE = new TouchMotionHandUpSpringResolver();

    public static final TouchMotionHandUpSpringResult resolve(Context context, int i, int i2, ITouchMotionTierParams iTouchMotionTierParams) {
        float handUpSpringBounce = iTouchMotionTierParams.getHandUpSpringBounce();
        float handUpSpringResponse = iTouchMotionTierParams.getHandUpSpringResponse();
        if (!((TouchMotionTierParams) iTouchMotionTierParams).iolHandUpAreaAttenuationEnabled) {
            return new TouchMotionHandUpSpringResult(handUpSpringResponse, handUpSpringBounce);
        }
        float f = i * i2;
        if (f <= 0.0f || i <= 0 || i2 <= 0) {
            return new TouchMotionHandUpSpringResult(handUpSpringResponse, handUpSpringBounce);
        }
        TouchMotionHandUpSpringResolver touchMotionHandUpSpringResolver = INSTANCE;
        int handUpSmallAreaRefWidthDp = iTouchMotionTierParams.getHandUpSmallAreaRefWidthDp();
        touchMotionHandUpSpringResolver.getClass();
        TouchAnimatorParamProvider.Companion companion = TouchAnimatorParamProvider.Companion;
        float fDp2pxF = companion.dp2pxF(context, handUpSmallAreaRefWidthDp);
        float f2 = fDp2pxF * fDp2pxF;
        float fDp2pxF2 = companion.dp2pxF(context, iTouchMotionTierParams.getHandUpLargeAreaRefWidthDp());
        float f3 = fDp2pxF2 * fDp2pxF2;
        if (f3 <= f2) {
            return new TouchMotionHandUpSpringResult(iTouchMotionTierParams.getHandUpLargeAreaSpringResponse(), iTouchMotionTierParams.getHandUpLargeAreaSpringBounce());
        }
        float interpolation = PressPhysicsEngine.interpolatorForBezier(iTouchMotionTierParams.getHandUpAreaBezier()).getInterpolation(RangesKt___RangesKt.coerceIn((f - f2) / (f3 - f2), 0.0f, 1.0f));
        float handUpLargeAreaSpringBounce = iTouchMotionTierParams.getHandUpLargeAreaSpringBounce();
        return new TouchMotionHandUpSpringResult(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(iTouchMotionTierParams.getHandUpLargeAreaSpringResponse(), handUpSpringResponse, interpolation, handUpSpringResponse), DrawerArrowDrawable$$ExternalSyntheticOutline0.m(handUpLargeAreaSpringBounce, handUpSpringBounce, interpolation, handUpSpringBounce));
    }
}
