package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenTaskWindowDecorController.TouchEventListener.AnonymousClass3 f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ FullscreenTaskWindowDecorController$TouchEventListener$3$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onSingleSplitBtnClick$4(this.f$1);
                break;
            case 1:
                this.f$0.lambda$onSplitScreenBtnClick$0(this.f$1);
                break;
            case 2:
                this.f$0.lambda$onNewWindowBtnClick$3(this.f$1);
                break;
            case 3:
                this.f$0.lambda$onFreeformBtnClick$1(this.f$1);
                break;
            default:
                this.f$0.lambda$onCloseBtnClick$2(this.f$1);
                break;
        }
    }
}
