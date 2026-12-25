package com.android.wm.shell.back;

import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda10 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BackAnimationController$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Integer num = (Integer) obj;
        switch (this.$r8$classId) {
            case 0:
                return TransitionUtil.isOpenOrCloseMode(num.intValue());
            case 1:
                return TransitionUtil.isClosingMode(num.intValue());
            default:
                return TransitionUtil.isOpeningMode(num.intValue());
        }
    }
}
