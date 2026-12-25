package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SplitShadeMediaSection extends KeyguardSection {
    private final Context context;
    private final KeyguardMediaController keyguardMediaController;

    public SplitShadeMediaSection(Context context, KeyguardMediaController keyguardMediaController) {
        this.context = context;
        this.keyguardMediaController = keyguardMediaController;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) throws Resources.NotFoundException {
        FrameLayout frameLayout = new FrameLayout(this.context, null);
        frameLayout.setId(R.id.status_view_media_container);
        int dimensionPixelSize = frameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_padding);
        int dimensionPixelSize2 = frameLayout.getContext().getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + dimensionPixelSize;
        frameLayout.setPaddingRelative(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
        constraintLayout.addView(frameLayout);
        this.keyguardMediaController.attachSplitShadeContainer(frameLayout);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.constrainWidth(R.id.status_view_media_container, 0);
        constraintSet.constrainHeight(R.id.status_view_media_container, -2);
        constraintSet.connect(R.id.status_view_media_container, 3, R.id.smart_space_barrier_bottom, 4);
        constraintSet.connect(R.id.status_view_media_container, 6, 0, 6);
        constraintSet.connect(R.id.status_view_media_container, 7, R.id.split_shade_guideline, 7);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.status_view_media_container);
    }
}
