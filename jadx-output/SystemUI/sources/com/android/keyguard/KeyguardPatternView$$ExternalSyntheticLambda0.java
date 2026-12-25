package com.android.keyguard;

import com.android.internal.widget.LockPatternView;
import com.android.settingslib.animation.AppearAnimationUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPatternView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPatternView f$0;

    public /* synthetic */ KeyguardPatternView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 1;
        KeyguardPatternView keyguardPatternView = this.f$0;
        switch (i) {
            case 0:
                int i3 = KeyguardPatternView.$r8$clinit;
                keyguardPatternView.setAlpha(1.0f);
                AppearAnimationUtils appearAnimationUtils = keyguardPatternView.mAppearAnimationUtils;
                LockPatternView.CellState[][] cellStates = keyguardPatternView.mLockPatternView.getCellStates();
                KeyguardPatternView$$ExternalSyntheticLambda0 keyguardPatternView$$ExternalSyntheticLambda0 = new KeyguardPatternView$$ExternalSyntheticLambda0(i2);
                keyguardPatternView$$ExternalSyntheticLambda0.f$0 = keyguardPatternView;
                VarHandle.storeStoreFence();
                appearAnimationUtils.startAnimation2d(cellStates, keyguardPatternView$$ExternalSyntheticLambda0, keyguardPatternView);
                break;
            default:
                int i4 = KeyguardPatternView.$r8$clinit;
                keyguardPatternView.enableClipping(true);
                keyguardPatternView.mLockPatternView.invalidate();
                break;
        }
    }
}
