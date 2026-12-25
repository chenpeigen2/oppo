package com.android.systemui.keyboard.shortcut;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutHelperCoreStartable f$0;

    public /* synthetic */ ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ShortcutHelperCoreStartable shortcutHelperCoreStartable = this.f$0;
        switch (i) {
            case 0:
                shortcutHelperCoreStartable.dismissKeyguardThenPerformShortcutHelperAction(new ShortcutHelperCoreStartable$showShortcutHelper$1(shortcutHelperCoreStartable, null));
                return Unit.INSTANCE;
            case 1:
                return ShortcutHelperCoreStartable.m5896$r8$lambda$DGgMw2dry6u_jP0Hpgd8y09wjI(shortcutHelperCoreStartable);
            case 2:
                return ShortcutHelperCoreStartable.$r8$lambda$z3Mxiq8yKTAE1s_JyR6pvkVKZdc(shortcutHelperCoreStartable);
            default:
                return ShortcutHelperCoreStartable.m5897$r8$lambda$lElio82hrSSRZYWBYU0ZjAkmk(shortcutHelperCoreStartable);
        }
    }
}
