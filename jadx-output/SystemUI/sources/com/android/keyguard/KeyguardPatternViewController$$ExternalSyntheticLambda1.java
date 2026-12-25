package com.android.keyguard;

import com.android.internal.widget.LockPatternView;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPatternViewController$$ExternalSyntheticLambda1 implements LockPatternView.ExternalHapticsPlayer {
    public /* synthetic */ BouncerHapticPlayer f$0;

    public final void performCellAddedFeedback() {
        this.f$0.playPatternDotFeedback();
    }
}
