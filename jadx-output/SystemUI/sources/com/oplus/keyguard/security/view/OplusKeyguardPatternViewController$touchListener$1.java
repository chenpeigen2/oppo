package com.oplus.keyguard.security.view;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPatternViewController$touchListener$1 implements View.OnTouchListener {
    public /* synthetic */ Lazy $statusBarKeyguardViewManagerLazy;
    public /* synthetic */ OplusKeyguardPatternViewController this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        OplusKsSwitcher switcher;
        if (((StatusBarKeyguardViewManager) this.$statusBarKeyguardViewManagerLazy.get()).mPrimaryBouncerInteractor.isScrimmed() && (switcher = this.this$0.getSwitcher()) != null && switcher.isPasswordAppearing()) {
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        this.this$0.falsingCollector.avoidGesture();
        return false;
    }
}
