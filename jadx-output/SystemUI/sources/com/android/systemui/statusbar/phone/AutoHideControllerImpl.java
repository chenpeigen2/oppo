package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.os.Handler;
import android.view.IWindowManager;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.phone.AutoHideController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AutoHideControllerImpl implements AutoHideController {
    public final AccessibilityManager mAccessibilityManager;
    public final AutoHideControllerImpl$$ExternalSyntheticLambda0 mAutoHide;
    public boolean mAutoHideSuspended;
    public final int mDisplayId;
    public final Handler mHandler;
    public AutoHideUiElement mNavigationBar;
    public AutoHideUiElement mStatusBar;
    public final IWindowManager mWindowManagerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class Factory implements AutoHideController.Factory {
        public final Handler mHandler;
        public final IWindowManager mIWindowManager;

        public Factory(Handler handler, IWindowManager iWindowManager) {
            this.mHandler = handler;
            this.mIWindowManager = iWindowManager;
        }

        @Override // com.android.systemui.statusbar.phone.AutoHideController.Factory
        public final AutoHideController create(Context context) {
            return new AutoHideControllerImpl(context, this.mHandler, this.mIWindowManager);
        }
    }

    public AutoHideControllerImpl(Context context, Handler handler, IWindowManager iWindowManager) {
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = new AutoHideControllerImpl$$ExternalSyntheticLambda0(2);
        autoHideControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHide = autoHideControllerImpl$$ExternalSyntheticLambda0;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        this.mHandler = handler;
        this.mWindowManagerService = iWindowManager;
        this.mDisplayId = context.getDisplayId();
    }

    private int getAutoHideTimeout() {
        return this.mAccessibilityManager.getRecommendedTimeoutMillis(2250, 4);
    }

    private Runnable getCheckBarModesRunnable() {
        if (this.mStatusBar != null) {
            AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = new AutoHideControllerImpl$$ExternalSyntheticLambda0(0);
            autoHideControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            return autoHideControllerImpl$$ExternalSyntheticLambda0;
        }
        if (this.mNavigationBar == null) {
            return null;
        }
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda02 = new AutoHideControllerImpl$$ExternalSyntheticLambda0(1);
        autoHideControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return autoHideControllerImpl$$ExternalSyntheticLambda02;
    }

    private int getUserAutoHideTimeout() {
        return this.mAccessibilityManager.getRecommendedTimeoutMillis(350, 4);
    }

    @Override // com.android.systemui.statusbar.phone.AutoHideController
    public final void checkUserAutoHide(MotionEvent motionEvent) {
        boolean zShouldHideOnTouch = isAnyTransientBarShown() && motionEvent.getAction() == 4 && motionEvent.getX() == 0.0f && motionEvent.getY() == 0.0f;
        AutoHideUiElement autoHideUiElement = this.mStatusBar;
        if (autoHideUiElement != null) {
            zShouldHideOnTouch &= autoHideUiElement.shouldHideOnTouch();
        }
        AutoHideUiElement autoHideUiElement2 = this.mNavigationBar;
        if (autoHideUiElement2 != null) {
            zShouldHideOnTouch &= autoHideUiElement2.shouldHideOnTouch();
        }
        if (zShouldHideOnTouch) {
            this.mAutoHideSuspended = false;
            Handler handler = this.mHandler;
            AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = this.mAutoHide;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
            handler.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, getUserAutoHideTimeout());
        }
    }

    @Override // com.android.systemui.statusbar.phone.AutoHideController
    public final void dump(PrintWriter printWriter) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("AutoHideController:", "\tmAutoHideSuspended=", printWriter), this.mAutoHideSuspended, printWriter, "\tisAnyTransientBarShown=");
        sbM.append(isAnyTransientBarShown());
        printWriter.println(sbM.toString());
        printWriter.println("\thasPendingAutoHide=" + this.mHandler.hasCallbacks(this.mAutoHide));
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("\tgetAutoHideTimeout="), getAutoHideTimeout(), printWriter, "\tgetUserAutoHideTimeout="), getUserAutoHideTimeout(), printWriter);
    }

    public final boolean isAnyTransientBarShown() {
        AutoHideUiElement autoHideUiElement = this.mStatusBar;
        if (autoHideUiElement != null && autoHideUiElement.isVisible()) {
            return true;
        }
        AutoHideUiElement autoHideUiElement2 = this.mNavigationBar;
        return autoHideUiElement2 != null && autoHideUiElement2.isVisible();
    }

    public final void resumeSuspendedAutoHide() {
        if (this.mAutoHideSuspended) {
            this.mAutoHideSuspended = false;
            Handler handler = this.mHandler;
            AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = this.mAutoHide;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
            handler.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, getAutoHideTimeout());
            Runnable checkBarModesRunnable = getCheckBarModesRunnable();
            if (checkBarModesRunnable != null) {
                handler.postDelayed(checkBarModesRunnable, 500L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.AutoHideController
    public void setNavigationBar(AutoHideUiElement autoHideUiElement) {
        this.mNavigationBar = autoHideUiElement;
    }

    @Override // com.android.systemui.statusbar.phone.AutoHideController
    public void setStatusBar(AutoHideUiElement autoHideUiElement) {
        this.mStatusBar = autoHideUiElement;
    }

    public final void suspendAutoHide() {
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = this.mAutoHide;
        Handler handler = this.mHandler;
        handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
        Runnable checkBarModesRunnable = getCheckBarModesRunnable();
        if (checkBarModesRunnable != null) {
            handler.removeCallbacks(checkBarModesRunnable);
        }
        this.mAutoHideSuspended = isAnyTransientBarShown();
    }

    public final void touchAutoHide() {
        boolean zIsAnyTransientBarShown = isAnyTransientBarShown();
        AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = this.mAutoHide;
        Handler handler = this.mHandler;
        if (!zIsAnyTransientBarShown) {
            this.mAutoHideSuspended = false;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
        } else {
            this.mAutoHideSuspended = false;
            handler.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
            handler.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, getAutoHideTimeout());
        }
    }
}
