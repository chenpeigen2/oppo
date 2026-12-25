package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1 INSTANCE$1 = new DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1(1);
    public static final DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1 INSTANCE = new DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1(0);

    public /* synthetic */ DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(((Number) obj).floatValue());
            default:
                return Float.valueOf(1.0f - ((Number) obj).floatValue());
        }
    }
}
