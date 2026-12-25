package com.android.systemui.shared.rotation;

import com.android.systemui.shared.rotation.RotationButtonController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RotationButtonController.TaskStackListenerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        RotationButtonController.TaskStackListenerImpl taskStackListenerImpl = this.f$0;
        switch (i) {
            case 0:
                taskStackListenerImpl.this$0.setRotateSuggestionButtonState(false);
                break;
            case 1:
                taskStackListenerImpl.this$0.setRotateSuggestionButtonState(false);
                break;
            case 2:
                taskStackListenerImpl.this$0.setRotateSuggestionButtonState(false);
                break;
            default:
                taskStackListenerImpl.this$0.setRotateSuggestionButtonState(false);
                break;
        }
    }
}
