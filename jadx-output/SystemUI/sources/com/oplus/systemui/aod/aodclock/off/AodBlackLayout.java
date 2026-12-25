package com.oplus.systemui.aod.aodclock.off;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AodBlackLayout extends FrameLayout {
    public AodBlackLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        onInvalidated();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        onInvalidated();
        super.onDescendantInvalidated(view, view2);
    }

    public final void onInvalidated() {
        if (AodData.getInstance(((FrameLayout) this).mContext).mIsShowingCurvedDisplay) {
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, false);
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isOplusAlertSlider() && AodData.getInstance(((FrameLayout) this).mContext).mAodThreekeyIsInShow) {
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, false);
        } else {
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 1, false);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!AODDisplayUtil.getInstance(((FrameLayout) this).mContext).isPanoramicProcessType()) {
            return false;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && !AODDisplayUtil.getInstance(((FrameLayout) this).mContext).isDreaming()) {
            setVisibility(8);
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDoubleClickSleep().onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "AodBlackLayout setVisibility ", LogUtil.TAG_AOD, "AodBlackLayout");
    }

    public AodBlackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AodBlackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
