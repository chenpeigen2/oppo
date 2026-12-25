package com.android.keyguard;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUserSwitcherPopupMenu$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ KeyguardUserSwitcherPopupMenu f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        KeyguardUserSwitcherPopupMenu keyguardUserSwitcherPopupMenu = this.f$0;
        if (motionEvent.getActionMasked() == 0) {
            return keyguardUserSwitcherPopupMenu.mFalsingManager.isFalseTap(1);
        }
        return false;
    }
}
