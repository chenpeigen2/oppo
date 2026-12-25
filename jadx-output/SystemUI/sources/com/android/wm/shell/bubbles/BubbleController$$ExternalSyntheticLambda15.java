package com.android.wm.shell.bubbles;

import android.content.pm.UserInfo;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda15 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((SplitScreenController) obj).isStatusBarImmersive());
            default:
                return BubbleController.lambda$loadOverflowBubblesFromDisk$12((UserInfo) obj);
        }
    }
}
