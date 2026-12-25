package com.android.wm.shell.compatui;

import android.widget.FrameLayout;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ReachabilityEduLayout$$ExternalSyntheticLambda1 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ReachabilityEduLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                ReachabilityEduLayout.lambda$handleLetterboxVerticalPosition$6(layoutParams, num);
                break;
            case 1:
                ReachabilityEduLayout.lambda$handleLetterboxVerticalPosition$8(layoutParams, num);
                break;
            case 2:
                ReachabilityEduLayout.lambda$handleLetterboxHorizontalPosition$2(layoutParams, num);
                break;
            default:
                ReachabilityEduLayout.lambda$handleLetterboxHorizontalPosition$4(layoutParams, num);
                break;
        }
    }
}
