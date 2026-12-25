package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ClockSize f$0;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ClockSize clockSize = this.f$0;
        LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        composer.startReplaceGroup(749830079);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(749830079, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous> (LockscreenUpperRegionElementProvider.kt:281)");
        }
        LockscreenUpperRegionViewModel.Decision decision = clockSize == ClockSize.SMALL ? new LockscreenUpperRegionViewModel.Decision(Boolean.TRUE, "clockSize == SMALL") : (wideLayout.getViewModel().isDozing() || !(wideLayout.getViewModel().isNotificationStackActive() || wideLayout.getViewModel().isMediaVisible())) ? (wideLayout.getViewModel().isDozing() && wideLayout.getViewModel().isHeadsUpNotificationActive()) ? new LockscreenUpperRegionViewModel.Decision(Boolean.TRUE, "isDozing && isHeadsUpNotificationActive") : (wideLayout.getViewModel().isDozing() && wideLayout.getViewModel().isPromotedNotificationActive()) ? new LockscreenUpperRegionViewModel.Decision(Boolean.TRUE, "isDozing && isPromotedNotificationActive") : new LockscreenUpperRegionViewModel.Decision(Boolean.FALSE, "Default Case") : new LockscreenUpperRegionViewModel.Decision(Boolean.TRUE, "!isDozing && (isNotificationStackActive || isMediaVisible)");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return decision;
    }
}
