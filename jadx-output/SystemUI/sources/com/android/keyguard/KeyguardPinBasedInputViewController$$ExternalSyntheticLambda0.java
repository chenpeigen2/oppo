package com.android.keyguard;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.classifier.FalsingCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    public /* synthetic */ KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        switch (i) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    keyguardPinBasedInputViewController.mFalsingCollector.avoidGesture();
                    break;
                }
                break;
            default:
                if (motionEvent.getActionMasked() == 0) {
                    FalsingCollector falsingCollector = keyguardPinBasedInputViewController.mFalsingCollector;
                    if (falsingCollector != null) {
                        falsingCollector.avoidGesture();
                    }
                    keyguardPinBasedInputViewController.mBouncerHapticPlayer.playDeleteKeyPressFeedback();
                    break;
                }
                break;
        }
        return false;
    }
}
