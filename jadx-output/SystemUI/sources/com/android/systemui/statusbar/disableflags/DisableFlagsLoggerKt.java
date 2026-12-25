package com.android.systemui.statusbar.disableflags;

import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DisableFlagsLoggerKt {
    private static final List<DisableFlagsLogger.DisableFlag> defaultDisable1FlagsList = CollectionsKt__CollectionsKt.listOf((Object[]) new DisableFlagsLogger.DisableFlag[]{new DisableFlagsLogger.DisableFlag('E', 'e', OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS), new DisableFlagsLogger.DisableFlag('N', 'n', 131072), new DisableFlagsLogger.DisableFlag('A', 'a', OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION), new DisableFlagsLogger.DisableFlag('I', 'i', ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE), new DisableFlagsLogger.DisableFlag('H', 'h', 2097152), new DisableFlagsLogger.DisableFlag('B', 'b', 4194304), new DisableFlagsLogger.DisableFlag('C', 'c', 8388608), new DisableFlagsLogger.DisableFlag('R', 'r', 16777216), new DisableFlagsLogger.DisableFlag('S', 's', 33554432), new DisableFlagsLogger.DisableFlag('O', 'o', 67108864)});
    private static final List<DisableFlagsLogger.DisableFlag> defaultDisable2FlagsList = CollectionsKt__CollectionsKt.listOf((Object[]) new DisableFlagsLogger.DisableFlag[]{new DisableFlagsLogger.DisableFlag('Q', 'q', 1), new DisableFlagsLogger.DisableFlag('I', 'i', 2), new DisableFlagsLogger.DisableFlag('N', 'n', 4), new DisableFlagsLogger.DisableFlag('G', 'g', 8), new DisableFlagsLogger.DisableFlag('R', 'r', 16)});
}
