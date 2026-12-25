package com.android.systemui.bouncer.ui;

import android.view.KeyEvent;
import android.window.OnBackAnimationCallback;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BouncerViewDelegate {
    OnBackAnimationCallback getBackCallback();

    boolean interceptMediaKey(KeyEvent keyEvent);

    void setDismissAction(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable);

    void startDisappearAnimation(Runnable runnable);

    void startRetractBouncerAnimation(Runnable runnable);
}
