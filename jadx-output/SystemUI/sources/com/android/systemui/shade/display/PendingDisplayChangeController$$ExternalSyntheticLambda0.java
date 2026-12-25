package com.android.systemui.shade.display;

import com.android.systemui.flags.RefactorFlagUtils;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PendingDisplayChangeController$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.window.flags.ensure_wallpaper_drawn_on_display_switch to be enabled.");
        return SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
    }
}
