package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConnectedDisplayChip extends FrameLayout implements BackgroundAnimatableView {
    private final FrameLayout iconContainer;

    public ConnectedDisplayChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FrameLayout.inflate(context, R.layout.connected_display_chip, this);
        this.iconContainer = (FrameLayout) requireViewById(R.id.icons_rounded_container);
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ int getChipWidth() {
        return super.getChipWidth();
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getContentView() {
        return super.getContentView();
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getView() {
        return super.getView();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.iconContainer.setBackground(getContext().getDrawable(R.drawable.statusbar_chip_bg));
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final void setBoundsForAnimation(int i, int i2, int i3, int i4) {
        this.iconContainer.setLeftTopRightBottom(i - getLeft(), i2 - getTop(), i3 - getLeft(), i4 - getTop());
    }

    public ConnectedDisplayChip(Context context) {
        this(context, null);
    }
}
