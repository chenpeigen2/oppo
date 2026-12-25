package com.android.systemui.statusbar.events.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.R;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryStatusEventComposeChip extends FrameLayout implements BackgroundAnimatableView {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final ComposeView composeInner;
    private final LinearLayout roundedContainer;

    public BatteryStatusEventComposeChip(int i, Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FrameLayout.inflate(context, R.layout.status_bar_event_chip_compose, this);
        LinearLayout linearLayout = (LinearLayout) requireViewById(R.id.rounded_container);
        this.roundedContainer = linearLayout;
        ComposeView composeView = (ComposeView) requireViewById(R.id.compose_view);
        this.composeInner = composeView;
        BatteryStatusEventComposeChip$$ExternalSyntheticLambda0 batteryStatusEventComposeChip$$ExternalSyntheticLambda0 = new BatteryStatusEventComposeChip$$ExternalSyntheticLambda0(0);
        batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1443489792, true, batteryStatusEventComposeChip$$ExternalSyntheticLambda0));
        linearLayout.setBackground(((FrameLayout) this).mContext.getDrawable(R.drawable.statusbar_battery_chip_bg));
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ int getChipWidth() {
        return super.getChipWidth();
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public View getContentView() {
        return this.composeInner;
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public /* bridge */ /* synthetic */ View getView() {
        return super.getView();
    }

    @Override // com.android.systemui.statusbar.events.BackgroundAnimatableView
    public final void setBoundsForAnimation(int i, int i2, int i3, int i4) {
        this.roundedContainer.setLeftTopRightBottom(i - getLeft(), i2 - getTop(), i3 - getLeft(), i4 - getTop());
    }

    public BatteryStatusEventComposeChip(int i, Context context) {
        this(i, context, null);
    }
}
