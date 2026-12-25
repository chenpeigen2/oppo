package com.oplus.systemui.statusbar.phone.signal.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusModernStatusBarWifiView extends ModernStatusBarWifiView implements Dumpable, CoordAnimIcon {
    public float transXForCoord;

    public OplusModernStatusBarWifiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getTransXForCoord() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getTransXForCoord(), 0.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OplusModernStatusBarWifiView state: ");
        printWriter.println("  view: " + this);
        printWriter.println("  transXForCoord: " + getTransXForCoord());
        Object tag = getTag(R.id.status_bar_view_state_tag);
        StatusIconContainer.StatusIconState statusIconState = tag instanceof StatusIconContainer.StatusIconState ? (StatusIconContainer.StatusIconState) tag : null;
        if (statusIconState != null) {
            statusIconState.dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView, com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public float getTransXForCoord() {
        return this.transXForCoord;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public void setTransXForCoord(float f) {
        if (this.transXForCoord == f) {
            return;
        }
        this.transXForCoord = f;
        invalidate();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView, com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }
}
