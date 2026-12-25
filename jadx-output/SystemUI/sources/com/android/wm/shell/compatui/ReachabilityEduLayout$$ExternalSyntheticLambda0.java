package com.android.wm.shell.compatui;

import android.widget.FrameLayout;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ReachabilityEduLayout$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ReachabilityEduLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj;
        switch (this.$r8$classId) {
            case 0:
                return ReachabilityEduLayout.lambda$handleLetterboxVerticalPosition$5(layoutParams);
            case 1:
                return ReachabilityEduLayout.lambda$handleLetterboxVerticalPosition$7(layoutParams);
            case 2:
                return ReachabilityEduLayout.lambda$handleLetterboxHorizontalPosition$1(layoutParams);
            default:
                return ReachabilityEduLayout.lambda$handleLetterboxHorizontalPosition$3(layoutParams);
        }
    }
}
