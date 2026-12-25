package com.android.systemui.animation.back;

import android.util.DisplayMetrics;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.util.DimensionKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BottomsheetBackAnimationSpecKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.back.BottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1, reason: invalid class name */
    public final class AnonymousClass1 implements BackAnimationSpec {
        public /* synthetic */ Function0 $displayMetricsProvider;
        public /* synthetic */ Interpolator $scaleEasing;

        @Override // com.android.systemui.animation.back.BackAnimationSpec
        public final void getBackTransformation(BackEvent backEvent, float f, BackTransformation backTransformation) {
            backTransformation.setScale(1.0f - ((1.0f - (1.0f - (DimensionKt.dpToPx((Number) 48, (DisplayMetrics) this.$displayMetricsProvider.invoke()) / r4.widthPixels))) * this.$scaleEasing.getInterpolation(backEvent.getProgress())));
            backTransformation.setScalePivotPosition(ScalePivotPosition.BOTTOM_CENTER);
        }
    }

    public static final BackAnimationSpec createBottomsheetAnimationSpec(BackAnimationSpec.Companion companion, Function0 function0, Interpolator interpolator) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$displayMetricsProvider = function0;
        anonymousClass1.$scaleEasing = interpolator;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
