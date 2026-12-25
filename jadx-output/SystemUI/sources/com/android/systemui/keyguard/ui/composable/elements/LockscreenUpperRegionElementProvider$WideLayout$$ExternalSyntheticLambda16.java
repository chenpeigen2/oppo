package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ LockscreenScope f$1;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 9;
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
                LockscreenScope lockscreenScope = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope twoColumnScope = (LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(twoColumnScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-680858675, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockEnd_NotifsStart_MediaStart.<anonymous> (LockscreenUpperRegionElementProvider.kt:421)");
                    }
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(12);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = wideLayout;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                    VarHandle.storeStoreFence();
                    int i2 = (iIntValue << 9) & 7168;
                    twoColumnScope.StartColumn(false, null, ComposableLambdaKt.rememberComposableLambda(-1195724270, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composer, 54), composer, i2 | 384, 3);
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38(4);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38.f$0 = lockscreenScope;
                    VarHandle.storeStoreFence();
                    twoColumnScope.EndColumn(true, null, ComposableLambdaKt.rememberComposableLambda(956734777, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38, composer, 54), composer, i2 | 390, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                LockscreenScope lockscreenScope2 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout2 = this.f$0;
                LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope twoColumnScope2 = (LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(twoColumnScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1275046970, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd_MediaEnd.<anonymous> (LockscreenUpperRegionElementProvider.kt:457)");
                    }
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda382 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38(0);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda382.f$0 = lockscreenScope2;
                    VarHandle.storeStoreFence();
                    int i3 = (iIntValue2 << 9) & 7168;
                    twoColumnScope2.StartColumn(true, null, ComposableLambdaKt.rememberComposableLambda(614917963, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda382, composer2, 54), composer2, i3 | 390, 2);
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda162 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda162.f$0 = wideLayout2;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda162.f$1 = lockscreenScope2;
                    VarHandle.storeStoreFence();
                    twoColumnScope2.EndColumn(false, null, ComposableLambdaKt.rememberComposableLambda(-1385074638, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda162, composer2, 54), composer2, i3 | 384, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            case 2:
                LockscreenScope lockscreenScope3 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout3 = this.f$0;
                LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope twoColumnScope3 = (LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(twoColumnScope3) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(95539994, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsStart_MediaStart.<anonymous> (LockscreenUpperRegionElementProvider.kt:434)");
                    }
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda163 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(8);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda163.f$1 = lockscreenScope3;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda163.f$0 = wideLayout3;
                    VarHandle.storeStoreFence();
                    twoColumnScope3.StartColumn(false, null, ComposableLambdaKt.rememberComposableLambda(-769057761, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda163, composer3, 54), composer3, ((iIntValue3 << 9) & 7168) | 384, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
            case 3:
                LockscreenScope lockscreenScope4 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout4 = this.f$0;
                LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope twoColumnScope4 = (LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= composer4.changed(twoColumnScope4) ? 4 : 2;
                }
                if (composer4.shouldExecute((iIntValue4 & 19) != 18, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2015034623, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaStart.<anonymous> (LockscreenUpperRegionElementProvider.kt:470)");
                    }
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda164 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(6);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda164.f$1 = lockscreenScope4;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda164.f$0 = wideLayout4;
                    VarHandle.storeStoreFence();
                    int i4 = ((iIntValue4 << 9) & 7168) | 384;
                    twoColumnScope4.StartColumn(false, null, ComposableLambdaKt.rememberComposableLambda(1765067078, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda164, composer4, 54), composer4, i4, 3);
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda165 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(7);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda165.f$0 = wideLayout4;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda165.f$1 = lockscreenScope4;
                    VarHandle.storeStoreFence();
                    twoColumnScope4.EndColumn(false, null, ComposableLambdaKt.rememberComposableLambda(-377441171, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda165, composer4, 54), composer4, i4, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                break;
            case 4:
                LockscreenScope lockscreenScope5 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout5 = this.f$0;
                LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope twoColumnScope5 = (LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope) obj;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= composer5.changed(twoColumnScope5) ? 4 : 2;
                }
                if (composer5.shouldExecute((iIntValue5 & 19) != 18, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(401862414, iIntValue5, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd.<anonymous> (LockscreenUpperRegionElementProvider.kt:447)");
                    }
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda383 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38(2);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda383.f$0 = lockscreenScope5;
                    VarHandle.storeStoreFence();
                    int i5 = (iIntValue5 << 9) & 7168;
                    twoColumnScope5.StartColumn(true, null, ComposableLambdaKt.rememberComposableLambda(1495359977, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda383, composer5, 54), composer5, i5 | 390, 2);
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda166 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(10);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda166.f$0 = wideLayout5;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda166.f$1 = lockscreenScope5;
                    VarHandle.storeStoreFence();
                    twoColumnScope5.EndColumn(false, null, ComposableLambdaKt.rememberComposableLambda(423160098, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda166, composer5, 54), composer5, i5 | 384, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                break;
            case 5:
                LockscreenScope lockscreenScope6 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout6 = this.f$0;
                LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope twoColumnScope6 = (LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope) obj;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= composer6.changed(twoColumnScope6) ? 4 : 2;
                }
                if (composer6.shouldExecute((iIntValue6 & 19) != 18, iIntValue6 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1248257402, iIntValue6, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaEnd.<anonymous> (LockscreenUpperRegionElementProvider.kt:483)");
                    }
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda384 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38(3);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda384.f$0 = lockscreenScope6;
                    VarHandle.storeStoreFence();
                    int i6 = ((iIntValue6 << 9) & 7168) | 384;
                    twoColumnScope6.StartColumn(false, null, ComposableLambdaKt.rememberComposableLambda(-1156744961, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda384, composer6, 54), composer6, i6, 3);
                    LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda167 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(11);
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda167.f$0 = wideLayout6;
                    lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda167.f$1 = lockscreenScope6;
                    VarHandle.storeStoreFence();
                    twoColumnScope6.EndColumn(false, null, ComposableLambdaKt.rememberComposableLambda(1138229734, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda167, composer6, 54), composer6, i6, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6.skipToGroupEnd();
                }
                break;
            case 6:
                LockscreenScope<? extends ContentScope> lockscreenScope7 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout7 = this.f$0;
                ColumnScope columnScope = (ColumnScope) obj;
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= composer7.changed(columnScope) ? 4 : 2;
                }
                if (composer7.shouldExecute((iIntValue7 & 19) != 18, iIntValue7 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1765067078, iIntValue7, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaStart.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:471)");
                    }
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope7, LockscreenElementKeys.Region.Clock.INSTANCE.getSmall(), composer7, 384);
                    wideLayout7.MediaCarousel(lockscreenScope7, columnScope.align(Modifier.Companion, Alignment.Companion.getStart()), composer7, 0, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7.skipToGroupEnd();
                }
                break;
            case 7:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout8 = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope8 = this.f$1;
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                if (composer8.shouldExecute((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-377441171, iIntValue8, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaStart.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:474)");
                    }
                    wideLayout8.Notifications(lockscreenScope8, Alignment.Companion.getTopEnd(), null, composer8, 48, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer8.skipToGroupEnd();
                }
                break;
            case 8:
                LockscreenScope<? extends ContentScope> lockscreenScope9 = this.f$1;
                LockscreenUpperRegionElementProvider.WideLayout wideLayout9 = this.f$0;
                ColumnScope columnScope2 = (ColumnScope) obj;
                Composer composer9 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= composer9.changed(columnScope2) ? 4 : 2;
                }
                if (composer9.shouldExecute((iIntValue9 & 19) != 18, iIntValue9 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-769057761, iIntValue9, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsStart_MediaStart.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:435)");
                    }
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope9, LockscreenElementKeys.Region.Clock.INSTANCE.getSmall(), composer9, 384);
                    Modifier.Companion companion = Modifier.Companion;
                    Alignment.Companion companion2 = Alignment.Companion;
                    wideLayout9.MediaCarousel(lockscreenScope9, columnScope2.align(companion, companion2.getStart()), composer9, 0, 0);
                    wideLayout9.Notifications(lockscreenScope9, companion2.getTopStart(), null, composer9, 48, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer9.skipToGroupEnd();
                }
                break;
            case 9:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout10 = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope10 = this.f$1;
                ColumnScope columnScope3 = (ColumnScope) obj;
                Composer composer10 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= composer10.changed(columnScope3) ? 4 : 2;
                }
                if (composer10.shouldExecute((iIntValue10 & 19) != 18, iIntValue10 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1385074638, iIntValue10, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd_MediaEnd.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:459)");
                    }
                    Modifier.Companion companion3 = Modifier.Companion;
                    Alignment.Companion companion4 = Alignment.Companion;
                    wideLayout10.MediaCarousel(lockscreenScope10, columnScope3.align(companion3, companion4.getEnd()), composer10, 0, 0);
                    wideLayout10.Notifications(lockscreenScope10, companion4.getTopEnd(), null, composer10, 48, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer10.skipToGroupEnd();
                }
                break;
            case 10:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout11 = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope11 = this.f$1;
                Composer composer11 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                if (composer11.shouldExecute((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(423160098, iIntValue11, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:448)");
                    }
                    wideLayout11.Notifications(lockscreenScope11, Alignment.Companion.getTopEnd(), null, composer11, 48, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer11.skipToGroupEnd();
                }
                break;
            case 11:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout12 = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope12 = this.f$1;
                ColumnScope columnScope4 = (ColumnScope) obj;
                Composer composer12 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= composer12.changed(columnScope4) ? 4 : 2;
                }
                if (composer12.shouldExecute((iIntValue12 & 19) != 18, iIntValue12 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1138229734, iIntValue12, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaEnd.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:485)");
                    }
                    Modifier.Companion companion5 = Modifier.Companion;
                    Alignment.Companion companion6 = Alignment.Companion;
                    wideLayout12.MediaCarousel(lockscreenScope12, columnScope4.align(companion5, companion6.getEnd()), composer12, 0, 0);
                    wideLayout12.Notifications(lockscreenScope12, companion6.getTopEnd(), null, composer12, 48, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer12.skipToGroupEnd();
                }
                break;
            default:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout13 = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope13 = this.f$1;
                ColumnScope columnScope5 = (ColumnScope) obj;
                Composer composer13 = (Composer) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= composer13.changed(columnScope5) ? 4 : 2;
                }
                if (composer13.shouldExecute((iIntValue13 & 19) != 18, iIntValue13 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1195724270, iIntValue13, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockEnd_NotifsStart_MediaStart.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:422)");
                    }
                    Modifier.Companion companion7 = Modifier.Companion;
                    Alignment.Companion companion8 = Alignment.Companion;
                    wideLayout13.MediaCarousel(lockscreenScope13, columnScope5.align(companion7, companion8.getStart()), composer13, 0, 0);
                    wideLayout13.Notifications(lockscreenScope13, companion8.getTopStart(), null, composer13, 48, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer13.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
