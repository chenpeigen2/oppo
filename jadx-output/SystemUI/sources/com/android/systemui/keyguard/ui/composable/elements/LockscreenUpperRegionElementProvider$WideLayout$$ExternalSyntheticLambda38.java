package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda38(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                LockscreenScope<?> lockscreenScope = (LockscreenScope) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(614917963, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd_MediaEnd.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:457)");
                    }
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 1:
                LockscreenScope lockscreenScope2 = (LockscreenScope) obj4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1807202796, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.Notifications.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:126)");
                }
                lockscreenScope2.LockscreenElement(LockscreenElementKeys.Notifications.INSTANCE.getStack(), lockscreenScope2.burnInAware(Modifier.Companion, false), composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            case 2:
                LockscreenScope<?> lockscreenScope3 = (LockscreenScope) obj4;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1495359977, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:447)");
                    }
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope3, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer3, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 3:
                LockscreenScope<?> lockscreenScope4 = (LockscreenScope) obj4;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1156744961, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaEnd.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:483)");
                    }
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope4, LockscreenElementKeys.Region.Clock.INSTANCE.getSmall(), composer4, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 4:
                LockscreenScope<?> lockscreenScope5 = (LockscreenScope) obj4;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if (composer5.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(956734777, iIntValue5, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockEnd_NotifsStart_MediaStart.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:425)");
                    }
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope5, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer5, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout = (LockscreenUpperRegionElementProvider.NarrowLayout) obj4;
                LockscreenScope<? extends ContentScope> lockscreenScope6 = (LockscreenScope) obj;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= composer6.changed(lockscreenScope6) ? 4 : 2;
                }
                if (composer6.shouldExecute((iIntValue6 & 19) != 18, iIntValue6 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-560087812, iIntValue6, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout.Layout.<anonymous>.<anonymous>.<anonymous> (LockscreenUpperRegionElementProvider.kt:253)");
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
                    Alignment.Companion companion2 = Alignment.Companion;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer6, 0);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer6, companion);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
                    Function0 constructor = companion3.getConstructor();
                    if (composer6.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer6.startReusableNode();
                    if (composer6.getInserting()) {
                        composer6.createNode(constructor);
                    } else {
                        composer6.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer6);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = iIntValue6 & 14;
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope6, LockscreenElementKeys.Region.Clock.INSTANCE.getSmall(), composer6, i2 | 384);
                    narrowLayout.MediaCarousel(lockscreenScope6, columnScopeInstance.align(companion, companion2.getStart()), composer6, i2, 0);
                    narrowLayout.Notifications(lockscreenScope6, companion2.getTopStart(), null, composer6, i2 | 48, 2);
                    composer6.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
