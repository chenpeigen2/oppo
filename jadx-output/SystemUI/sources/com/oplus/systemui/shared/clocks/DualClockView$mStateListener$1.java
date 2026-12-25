package com.oplus.systemui.shared.clocks;

import android.widget.TextView;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualClockView$mStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ DualClockView this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        DualClockView dualClockView = this.this$0;
        if (i == 1) {
            int[] locationOnScreen = dualClockView.getLocationOnScreen();
            TextView textView = dualClockView.locatedTimeHour;
            String hexString = Integer.toHexString((textView != null ? Integer.valueOf(textView.getCurrentTextColor()) : null).intValue());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                int visibility = dualClockView.getVisibility();
                float alpha = dualClockView.getAlpha();
                int measuredWidth = dualClockView.getMeasuredWidth();
                int measuredHeight = dualClockView.getMeasuredHeight();
                int i2 = locationOnScreen[0];
                int i3 = locationOnScreen[1];
                float translationX = dualClockView.getTranslationX();
                float translationY = dualClockView.getTranslationY();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(visibility, "visibility=", " color=", hexString, " alpha=");
                ChildHelper$$ExternalSyntheticOutline0.m(alpha, measuredWidth, " width=", " height=", sbM);
                RectList$$ExternalSyntheticOutline0.m(measuredHeight, i2, " x=", " y=", sbM);
                IconProvider$$ExternalSyntheticOutline0.m(translationX, i3, " translationX=", " translationY=", sbM);
                KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, translationY, "DualClockView-->", "SystemUi--Keyguard");
            }
        }
    }
}
