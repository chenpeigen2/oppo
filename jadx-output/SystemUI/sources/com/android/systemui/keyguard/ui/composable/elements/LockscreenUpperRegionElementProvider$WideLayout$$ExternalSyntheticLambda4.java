package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ LockscreenUpperRegionElementProvider f$1;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Alignment topCenter;
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
                LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider = this.f$1;
                LockscreenScope lockscreenScope = (LockscreenScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1065819341, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous>.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:359)");
                    }
                    ShadeMode shadeMode = wideLayout.getViewModel().getShadeMode();
                    if (Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                        topCenter = wideLayout.getViewModel().getUseDesktopStatusBar() ? Alignment.Companion.getTopEnd() : Alignment.Companion.getTopStart();
                    } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                        topCenter = Alignment.Companion.getTopEnd();
                    } else {
                        Logger.wtf$default(lockscreenUpperRegionElementProvider.logger, "WideLayout state is invalid", null, 2, null);
                        topCenter = Alignment.Companion.getTopCenter();
                    }
                    wideLayout.LargeClockCenter_NotifsAlign(lockscreenScope, topCenter, null, composer, iIntValue & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout2 = this.f$0;
                LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider2 = this.f$1;
                LockscreenScope lockscreenScope2 = (LockscreenScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(lockscreenScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1282026684, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous>.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:375)");
                    }
                    ShadeMode shadeMode2 = wideLayout2.getViewModel().getShadeMode();
                    if (Intrinsics.areEqual(shadeMode2, ShadeMode.Dual.INSTANCE)) {
                        composer2.startReplaceGroup(-2007648585);
                        if (wideLayout2.getViewModel().getUseDesktopStatusBar()) {
                            composer2.startReplaceGroup(627975720);
                            wideLayout2.LargeClockStart_NotifsEnd_MediaEnd(lockscreenScope2, null, composer2, iIntValue2 & 14);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(627977962);
                            wideLayout2.LargeClockEnd_NotifsStart_MediaStart(lockscreenScope2, null, composer2, iIntValue2 & 14);
                            composer2.endReplaceGroup();
                        }
                        composer2.endReplaceGroup();
                    } else if (Intrinsics.areEqual(shadeMode2, ShadeMode.Split.INSTANCE)) {
                        composer2.startReplaceGroup(627984127);
                        wideLayout2.LargeClockStart_NotifsEnd(lockscreenScope2, null, composer2, iIntValue2 & 14);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(627986278);
                        composer2.endReplaceGroup();
                        Logger.wtf$default(lockscreenUpperRegionElementProvider2.logger, "WideLayout state is invalid", null, 2, null);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout3 = this.f$0;
                LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider3 = this.f$1;
                LockscreenScope lockscreenScope3 = (LockscreenScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(lockscreenScope3) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1793038843, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout.<anonymous>.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:386)");
                    }
                    ShadeMode shadeMode3 = wideLayout3.getViewModel().getShadeMode();
                    if (Intrinsics.areEqual(shadeMode3, ShadeMode.Dual.INSTANCE)) {
                        composer3.startReplaceGroup(88187028);
                        if (wideLayout3.getViewModel().getUseDesktopStatusBar()) {
                            composer3.startReplaceGroup(-828437335);
                            wideLayout3.SmallClockStart_NotifsEnd_MediaEnd(lockscreenScope3, null, composer3, iIntValue3 & 14);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-828435091);
                            wideLayout3.SmallClockStart_NotifsStart_MediaStart(lockscreenScope3, null, composer3, iIntValue3 & 14);
                            composer3.endReplaceGroup();
                        }
                        composer3.endReplaceGroup();
                    } else if (Intrinsics.areEqual(shadeMode3, ShadeMode.Split.INSTANCE)) {
                        composer3.startReplaceGroup(-828431573);
                        wideLayout3.SmallClockStart_NotifsEnd_MediaStart(lockscreenScope3, null, composer3, iIntValue3 & 14);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-828429081);
                        composer3.endReplaceGroup();
                        Logger.wtf$default(lockscreenUpperRegionElementProvider3.logger, "WideLayout state is invalid", null, 2, null);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
