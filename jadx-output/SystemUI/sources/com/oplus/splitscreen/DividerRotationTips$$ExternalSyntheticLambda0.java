package com.oplus.splitscreen;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.OneShotPreDrawListener;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.tips.SplitTipsContainerView;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DividerRotationTips$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DividerRotationTips f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ SurfaceControl f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DividerRotationTips dividerRotationTips = this.f$0;
        Rect rect = this.f$1;
        SurfaceControl surfaceControl = this.f$2;
        int iDpToPx = DividerUtils.dpToPx(12.0f, dividerRotationTips.mContext.getResources());
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY() - iDpToPx;
        if (dividerRotationTips.mIsShowing) {
            return;
        }
        COUIToolTips cOUIToolTips = new COUIToolTips(dividerRotationTips.mContext);
        dividerRotationTips.mTips = cOUIToolTips;
        cOUIToolTips.setContent(dividerRotationTips.mContext.getString(R.string.oplus_toggle_split_screen_orientation_hint));
        COUIToolTips cOUIToolTips2 = dividerRotationTips.mTips;
        DividerRotationTips$$ExternalSyntheticLambda2 dividerRotationTips$$ExternalSyntheticLambda2 = new DividerRotationTips$$ExternalSyntheticLambda2();
        dividerRotationTips$$ExternalSyntheticLambda2.f$0 = dividerRotationTips;
        VarHandle.storeStoreFence();
        cOUIToolTips2.setOnDismissListener(dividerRotationTips$$ExternalSyntheticLambda2);
        if (dividerRotationTips.mTipsAnchorView == null) {
            dividerRotationTips.mTipsAnchorView = new SplitTipsContainerView(dividerRotationTips.mContext);
            WindowManager windowManager = (WindowManager) dividerRotationTips.mContext.getSystemService(WindowManager.class);
            SplitTipsContainerView splitTipsContainerView = dividerRotationTips.mTipsAnchorView;
            windowManager.addView(splitTipsContainerView, splitTipsContainerView.getWindowParams());
        }
        FrameLayout tipsView = dividerRotationTips.mTipsAnchorView.getTipsView();
        tipsView.setX(iCenterX);
        tipsView.setY(iCenterY);
        if (dividerRotationTips.mTipsWindowContainerLayer == null) {
            dividerRotationTips.mTipsWindowContainerLayer = new SurfaceControl.Builder(new SurfaceSession()).setContainerLayer().setName("DividerRotationTipsContainer").setCallsite("DividerRotationTips#showAtLocation").build();
        }
        DividerRotationTips$$ExternalSyntheticLambda3 dividerRotationTips$$ExternalSyntheticLambda3 = new DividerRotationTips$$ExternalSyntheticLambda3(0);
        dividerRotationTips$$ExternalSyntheticLambda3.f$0 = dividerRotationTips;
        dividerRotationTips$$ExternalSyntheticLambda3.f$1 = tipsView;
        dividerRotationTips$$ExternalSyntheticLambda3.f$2 = surfaceControl;
        dividerRotationTips$$ExternalSyntheticLambda3.f$3 = iCenterX;
        dividerRotationTips$$ExternalSyntheticLambda3.f$4 = rect;
        dividerRotationTips$$ExternalSyntheticLambda3.f$5 = iCenterY;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(tipsView, dividerRotationTips$$ExternalSyntheticLambda3);
        dividerRotationTips.mIsShowing = true;
        CloseSystemDialogObserver.getInstance().addListener(dividerRotationTips);
        DisplayConfigurationObserver.getInstance().addListener(dividerRotationTips);
    }
}
