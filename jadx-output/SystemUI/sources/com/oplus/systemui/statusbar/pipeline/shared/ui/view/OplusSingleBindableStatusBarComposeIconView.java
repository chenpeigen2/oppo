package com.oplus.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSingleBindableStatusBarComposeIconView extends SingleBindableStatusBarComposeIconView implements Dumpable, CoordAnimIcon {
    public float transXForCoord;

    public OplusSingleBindableStatusBarComposeIconView(Context context, AttributeSet attributeSet) {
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
        printWriter.println("OplusSingleBindableStatusBarComposeIconView state: ");
        printWriter.println("  view: " + this);
        printWriter.println("  transXForCoord: " + getTransXForCoord());
        printWriter.println("  lastDispatcherTint: 0x" + Integer.toHexString(getLastDispatcherTint()));
        printWriter.println("  lastAppliedTint: 0x" + Integer.toHexString(getLastAppliedTint()));
        printWriter.println("  boundTint: 0x" + Integer.toHexString(getLastBoundIconTint()));
        printWriter.println("  composeTint: 0x" + Integer.toHexString(getLastComposeTint()));
        printWriter.println("  tintMismatch: " + (getLastBoundIconTint() != getLastComposeTint()) + " (bound!=compose indicates Dispatcher/Compose disconnect)");
        int width = getWidth();
        int height = getHeight();
        boolean zIsCollecting = this.binding != null ? getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isCollecting() : false;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("  size: ", width, height, SurfaceAnimValueHolder.PROPERTY_X, " collecting=");
        sbM.append(zIsCollecting);
        printWriter.println(sbM.toString());
        Object tag = getTag(R.id.status_bar_view_state_tag);
        StatusIconContainer.StatusIconState statusIconState = tag instanceof StatusIconContainer.StatusIconState ? (StatusIconContainer.StatusIconState) tag : null;
        if (statusIconState != null) {
            statusIconState.dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView, com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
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

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView, com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }
}
