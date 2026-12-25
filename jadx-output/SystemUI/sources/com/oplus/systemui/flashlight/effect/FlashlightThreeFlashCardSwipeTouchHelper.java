package com.oplus.systemui.flashlight.effect;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.flashlight.feature.FlashlightThreeFlashFeature;
import com.oplus.systemui.qs.detail.flashlight.FlashlightCardInteractionListener;
import com.oplus.systemui.qs.detail.flashlight.FlashlightCardSwipeTouchHelper;
import com.oplus.systemui.qs.detail.flashlight.FlashlightSwipeGeometryHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightThreeFlashCardSwipeTouchHelper extends FlashlightCardSwipeTouchHelper {
    private final Rect colorTemperatureHitRect;
    private View colorTemperatureLayout;

    public FlashlightThreeFlashCardSwipeTouchHelper(FlashlightCardInteractionListener flashlightCardInteractionListener) {
        super(flashlightCardInteractionListener);
        this.colorTemperatureHitRect = new Rect();
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightCardSwipeTouchHelper
    public void onAttached(View view) {
        this.colorTemperatureLayout = view.findViewById(R.id.oplus_color_temperture_layout);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightCardSwipeTouchHelper
    public final void onDetached() {
        this.colorTemperatureLayout = null;
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightCardSwipeTouchHelper
    public float resolveHorizontalFullDistancePx(View view) {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        return !FlashlightThreeFlashFeature.enabled ? super.resolveHorizontalFullDistancePx(view) : FlashlightSwipeGeometryHelper.Companion.computeHorizontalFullSwipeDistancePx(view.getContext(), view.getContext().getResources().getDisplayMetrics().density);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightCardSwipeTouchHelper
    public boolean shouldDeferTouchToChildControls(MotionEvent motionEvent) {
        View view;
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (!FlashlightThreeFlashFeature.enabled || motionEvent.getActionMasked() != 0 || (view = this.colorTemperatureLayout) == null || view.getVisibility() != 0) {
            return false;
        }
        view.getHitRect(this.colorTemperatureHitRect);
        return this.colorTemperatureHitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }
}
