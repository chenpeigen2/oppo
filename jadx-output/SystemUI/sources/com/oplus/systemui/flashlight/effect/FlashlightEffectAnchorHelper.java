package com.oplus.systemui.flashlight.effect;

import android.content.res.Resources;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.flashlight.feature.FlashlightThreeFlashFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightEffectAnchorHelper {
    public static final FlashlightEffectAnchorHelper INSTANCE = new FlashlightEffectAnchorHelper();

    public final float computeCoeOriginXInEffectView(View view, View view2) {
        if (view == null || view.getWidth() <= 0) {
            return view2.getWidth() / 2.0f;
        }
        return ((view.getWidth() / 2.0f) + view.getLeft()) - view2.getLeft();
    }

    public final Float computeCoeOriginYInEffectView(View view, View view2) {
        if (view == null || view.getHeight() <= 0 || view2.getHeight() <= 0) {
            return null;
        }
        return Float.valueOf(view.getTop() - view2.getTop());
    }

    public final float computeLiteEmissionPivotY(View view) {
        return view.getHeight() - view.getResources().getDimensionPixelSize(R.dimen.qs_flashlight_lite_effect_bottom_blank);
    }

    public final float computeUFlashPosY(View view, View view2) throws Resources.NotFoundException {
        Float fComputeCoeOriginYInEffectView = computeCoeOriginYInEffectView(view, view2);
        if (fComputeCoeOriginYInEffectView != null) {
            return (view2.getHeight() / 2.0f) - fComputeCoeOriginYInEffectView.floatValue();
        }
        return ((-view2.getHeight()) / 2.0f) + view2.getResources().getDimension(R.dimen.qs_flashlight_detail_container_margin_bottom) + view2.getResources().getDimension(R.dimen.qs_flashlight_icon_size);
    }

    public final View resolveIconAnchor(View view) {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (FlashlightThreeFlashFeature.enabled) {
            return view.findViewById(R.id.flashlight_icon_shell);
        }
        return null;
    }
}
