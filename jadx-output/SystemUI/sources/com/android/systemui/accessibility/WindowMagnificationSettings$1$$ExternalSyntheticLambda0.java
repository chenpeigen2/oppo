package com.android.systemui.accessibility;

import com.android.systemui.accessibility.WindowMagnificationSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationSettings$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WindowMagnificationSettings.AnonymousClass1 anonymousClass1 = (WindowMagnificationSettings.AnonymousClass1) this.f$0;
        switch (i) {
            case 0:
                anonymousClass1.this$0.updateUIControlsIfNeeded();
                break;
            case 1:
                WindowMagnificationSettings windowMagnificationSettings = anonymousClass1.this$0;
                windowMagnificationSettings.mMagnifyTypingSwitch.setChecked(windowMagnificationSettings.isMagnifyTypingEnabled());
                windowMagnificationSettings.mSettingView.requestLayout();
                break;
            default:
                WindowMagnificationSettings windowMagnificationSettings2 = anonymousClass1.this$0;
                windowMagnificationSettings2.mMagnifyKeyboardSwitch.setChecked(windowMagnificationSettings2.isMagnifyKeyboardEnabled());
                windowMagnificationSettings2.mSettingView.requestLayout();
                break;
        }
    }
}
