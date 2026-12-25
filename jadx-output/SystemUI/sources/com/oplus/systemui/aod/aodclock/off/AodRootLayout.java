package com.oplus.systemui.aod.aodclock.off;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AodRootLayout extends BaseRootLayout {
    public AodRootLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!AODDisplayUtil.getInstance(((FrameLayout) this).mContext).isDreaming()) {
            setVisibility(8);
            return false;
        }
        if (!SmoothTransitionController.isWorkShopAodEnable(getContext())) {
            return true;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDoubleClickSleep().onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public AodRootLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AodRootLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
