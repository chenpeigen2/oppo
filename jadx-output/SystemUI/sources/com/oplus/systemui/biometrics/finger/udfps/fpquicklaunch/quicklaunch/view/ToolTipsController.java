package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ToolTipsController {
    public static final Companion Companion = new Companion();
    private static volatile ToolTipsController instance;
    private final ToolTipsController$callback$1 callback;
    private QuickLaunchToolTips tipsView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ToolTipsController getInstance() {
            if (ToolTipsController.instance == null) {
                synchronized (ToolTipsController.class) {
                    if (ToolTipsController.instance == null) {
                        ToolTipsController.instance = new ToolTipsController();
                    }
                }
            }
            ToolTipsController toolTipsController = ToolTipsController.instance;
            toolTipsController.getClass();
            return toolTipsController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.ToolTipsController$showTips$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends QuickLaunchToolTips {
        @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchToolTips
        public final ViewGroup.LayoutParams obtainLayoutParams() {
            QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(100, quickLaunchData.getTipsTextMarginBottom(), 81);
            layoutParams.bottomMargin = quickLaunchData.getIconSize() + quickLaunchData.getIconMarginBottom();
            return layoutParams;
        }
    }

    public ToolTipsController() {
        ToolTipsController$callback$1 toolTipsController$callback$1 = new ToolTipsController$callback$1();
        toolTipsController$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = toolTipsController$callback$1;
    }

    public static final ToolTipsController getInstance() {
        return Companion.getInstance();
    }

    public final synchronized void dismissTips() {
        QuickLaunchToolTips quickLaunchToolTips = this.tipsView;
        if (quickLaunchToolTips != null) {
            quickLaunchToolTips.cancel();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().removeKeyguardTipsCallback(this.callback);
        }
    }

    public final synchronized void showTips(ViewGroup viewGroup, String str) {
        if (viewGroup == null) {
            return;
        }
        dismissTips();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(viewGroup);
        this.tipsView = anonymousClass1;
        anonymousClass1.show(str);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().registerKeyguardTipsCallback(this.callback);
    }

    public final void updateVisible(boolean z) {
        QuickLaunchToolTips quickLaunchToolTips = this.tipsView;
        if (quickLaunchToolTips != null) {
            quickLaunchToolTips.updateVisible(z);
        }
    }
}
