package com.oplus.systemui.ext;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplusos.systemui.common.util.ReflectionUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BaseAodClockLayoutExt {
    public static final Companion Companion = new Companion();
    private final BaseAodClockLayoutExt$mFpVisibilityListener$1 mFpVisibilityListener = new BaseAodClockLayoutExt$mFpVisibilityListener$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public FrameLayout.LayoutParams getAODClockLayoutParams(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 1);
        layoutParams.topMargin = (int) CommonUtils.dpToPixels(context, 16.0f);
        return layoutParams;
    }

    public FrameLayout.LayoutParams getNormalClockLayoutParams(Context context) {
        return new FrameLayout.LayoutParams(-1, -2, 1);
    }

    public int handleNextUpdatePosition(boolean z, boolean z2, Object obj) {
        if (!z || obj == null) {
            return Integer.MAX_VALUE;
        }
        Object objMethodInvoke = ReflectionUtils.methodInvoke(obj, "nextBurninStep", new Class[]{Boolean.TYPE}, Boolean.valueOf(z2));
        if (objMethodInvoke instanceof Integer) {
            return ((Number) objMethodInvoke).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public void initForCustomView(Context context, ViewGroup viewGroup) {
    }

    public void onAttachedToWindow(Context context) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().addVisibilityListener(this.mFpVisibilityListener);
    }

    public void onDetachedFromWindow(Context context) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().removeVisibilityListener(this.mFpVisibilityListener);
    }
}
