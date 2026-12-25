package com.android.keyguard;

import android.app.Presentation;
import android.view.Display;
import android.view.View;
import com.android.systemui.keyguard.dagger.KeyguardConnectedDisplaysModule;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardDisplayManagerEx {
    public Presentation createPresentation(Display display, KeyguardDisplayManager keyguardDisplayManager) {
        return ((KeyguardConnectedDisplaysModule.AnonymousClass1) keyguardDisplayManager.mConnectedDisplayKeyguardPresentationFactory).$connectedDisplayConstraintLayoutKeyguardPresentationFactory.create(display);
    }

    public void doOnCreate(Presentation presentation) {
    }

    public int getLayoutId() {
        return 0;
    }

    public void handleDisplayChange(int i) {
    }

    public void handleMoveTextRunnable(View view) {
    }

    public int handleMoveTextRunnableX(View view, int i, int i2) {
        return i2 + ((int) (Math.random() * (i - view.getWidth())));
    }

    public int handleMoveTextRunnableY(View view, int i, int i2) {
        return i2 + ((int) (Math.random() * (i - view.getHeight())));
    }

    public boolean isAodEnable() {
        return false;
    }

    public boolean isKeyguardShowable(Display display) {
        return true;
    }

    public void onAttachedToWindow() {
    }

    public void onDetachedFromWindow() {
    }

    public void stopWakeup() {
    }
}
