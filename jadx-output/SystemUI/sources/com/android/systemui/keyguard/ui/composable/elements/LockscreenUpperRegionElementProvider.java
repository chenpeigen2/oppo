package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenUpperRegionElementProvider implements LockscreenElementProvider {
    public static final Companion Companion = new Companion();
    private final LogBuffer blueprintLog;
    private final Context context;
    private final Lazy elements$delegate;
    private final Logger logger;
    private final LockscreenUpperRegionViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class LayoutType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ LayoutType[] $VALUES;
            public static final LayoutType NARROW;
            public static final LayoutType WIDE;

            static {
                LayoutType layoutType = new LayoutType("WIDE", 0);
                WIDE = layoutType;
                LayoutType layoutType2 = new LayoutType("NARROW", 1);
                NARROW = layoutType2;
                LayoutType[] layoutTypeArr = {layoutType, layoutType2};
                $VALUES = layoutTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(layoutTypeArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static LayoutType valueOf(String str) {
                return (LayoutType) Enum.valueOf(LayoutType.class, str);
            }

            public static LayoutType[] values() {
                return (LayoutType[]) $VALUES.clone();
            }
        }

        public final LockscreenUpperRegionViewModel.Decision getLayoutDecision(ShadeMode shadeMode, Composer composer, int i) {
            LockscreenUpperRegionViewModel.Decision decision;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1847888811, i, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.Companion.getLayoutDecision (LockscreenUpperRegionElementProvider.kt:568)");
            }
            if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
                composer.startReplaceGroup(1999659350);
                composer.endReplaceGroup();
                decision = new LockscreenUpperRegionViewModel.Decision(LayoutType.NARROW, "Single Shade");
            } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                composer.startReplaceGroup(1999661875);
                composer.endReplaceGroup();
                decision = new LockscreenUpperRegionViewModel.Decision(LayoutType.WIDE, "Split Shade");
            } else {
                if (!Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 1999658434);
                }
                composer.startReplaceGroup(1860069727);
                decision = ((WindowSizeClass) composer.consume(WindowSizeClassKt.getLocalWindowSizeClass())).isAtLeastBreakpoint(600, ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP) ? new LockscreenUpperRegionViewModel.Decision(LayoutType.WIDE, "Dual Shade && SizeClass >= Medium") : new LockscreenUpperRegionViewModel.Decision(LayoutType.NARROW, "Dual Shade && SizeClass < Medium");
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return decision;
        }

        public final LayoutType getLayoutType(ShadeMode shadeMode, Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(959851937, i, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.Companion.getLayoutType (LockscreenUpperRegionElementProvider.kt:591)");
            }
            LayoutType layoutType = (LayoutType) getLayoutDecision(shadeMode, composer, i & 126).getChoice();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return layoutType;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NarrowLayout extends RegionLayout {
        public NarrowLayout(LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel) {
            super(LockscreenUpperRegionElementProvider.this, lockscreenUpperRegionViewModel);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x009b  */
        @Override // com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ContentScope> r12, androidx.compose.ui.Modifier r13, androidx.compose.runtime.Composer r14, int r15) {
            /*
                r11 = this;
                r2 = -539015152(0xffffffffdfdf4810, float:-3.2178255E19)
                r14.startReplaceGroup(r2)
                boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r3 == 0) goto L12
                r3 = -1
                java.lang.String r4 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout.Layout (LockscreenUpperRegionElementProvider.kt:206)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r2, r15, r3, r4)
            L12:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0 r2 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0
                r3 = 1
                r2.<init>(r3)
                r2.f$0 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                r4 = 6
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider r5 = com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.this
                java.lang.String r6 = "NarrowLayout: ClockSize"
                java.lang.Object r2 = r5.logDecision(r6, r2, r14, r4)
                com.android.systemui.keyguard.shared.model.ClockSize r2 = (com.android.systemui.keyguard.shared.model.ClockSize) r2
                r4 = 2131170816(0x7f071600, float:1.7956E38)
                r5 = 0
                float r4 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r4, r14, r5)
                r6 = 2131170775(0x7f0715d7, float:1.7955918E38)
                float r6 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r6, r14, r5)
                float r6 = r6 + r4
                float r4 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r6)
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope$Companion r6 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion
                int r2 = r2.ordinal()
                if (r2 == 0) goto L54
                if (r2 == r3) goto L4d
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys$UpperRegion$NarrowLayout r2 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys.UpperRegion.NarrowLayout.INSTANCE
                com.android.compose.animation.scene.SceneKey r2 = r2.getSmallClock()
                goto L5a
            L4d:
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys$UpperRegion$NarrowLayout r2 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys.UpperRegion.NarrowLayout.INSTANCE
                com.android.compose.animation.scene.SceneKey r2 = r2.getLargeClock()
                goto L5a
            L54:
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys$UpperRegion$NarrowLayout r2 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys.UpperRegion.NarrowLayout.INSTANCE
                com.android.compose.animation.scene.SceneKey r2 = r2.getSmallClock()
            L5a:
                boolean r3 = r14.changedInstance(r11)
                java.lang.Object r8 = r14.rememberedValue()
                if (r3 != 0) goto L6c
                androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r3 = r3.getEmpty()
                if (r8 != r3) goto L79
            L6c:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 r8 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1
                r8.<init>(r5)
                r8.f$0 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                r14.updateRememberedValue(r8)
            L79:
                r3 = r8
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
                r8 = 0
                r9 = 0
                r10 = 2
                androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.PaddingKt.m466paddingVpY3zN4$default(r5, r4, r8, r10, r9)
                androidx.compose.ui.Modifier r4 = r4.then(r13)
                boolean r5 = r14.changedInstance(r11)
                java.lang.Object r8 = r14.rememberedValue()
                if (r5 != 0) goto L9b
                androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r5 = r5.getEmpty()
                if (r8 != r5) goto La8
            L9b:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 r8 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1
                r8.<init>(r10)
                r8.f$0 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                r14.updateRememberedValue(r8)
            La8:
                kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                r0 = r15 & 14
                r1 = 1597440(0x186000, float:2.23849E-39)
                r0 = r0 | r1
                r9 = 0
                java.lang.String r5 = "NarrowLayout - Clocks"
                r1 = r8
                r8 = r0
                r0 = r6
                r6 = r1
                r1 = r12
                r7 = r14
                r0.NestedScenes(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto Lc5
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            Lc5:
                r14.endReplaceGroup()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout.Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class RegionLayout {
        private final LockscreenUpperRegionViewModel viewModel;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ComposeDefaultImpls {
            public static final void Layout$default(Modifier modifier, RegionLayout regionLayout, LockscreenScope<? extends ContentScope> lockscreenScope, Composer composer, int i, int i2) {
                int i3;
                Composer composerStartRestartGroup = composer.startRestartGroup(1926693650);
                int i4 = i2 & 1;
                int i5 = 2;
                if (i4 != 0) {
                    i3 = i | 6;
                } else if ((i & 6) == 0) {
                    i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
                } else {
                    i3 = i;
                }
                if ((i & 48) == 0) {
                    i3 |= composerStartRestartGroup.changedInstance(regionLayout) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i3 |= composerStartRestartGroup.changed(lockscreenScope) ? 256 : 128;
                }
                if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    if (i4 != 0) {
                        modifier = Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1926693650, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.ComposeDefaultImpls.Layout$default (LockscreenUpperRegionElementProvider.kt:-1)");
                    }
                    int i6 = i3 << 3;
                    regionLayout.Layout(lockscreenScope, modifier, composerStartRestartGroup, ((i3 >> 6) & 14) | (i6 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i6 & 896));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0 lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0 = new LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0(i5);
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0.f$2 = modifier;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0.f$0 = regionLayout;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0.f$3 = i;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0.f$4 = i2;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0);
                }
            }
        }

        public RegionLayout(LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider, LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel) {
            this.viewModel = lockscreenUpperRegionViewModel;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void AODNotifications(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ContentScope> r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            /*
                Method dump skipped, instructions count: 272
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.AODNotifications(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
        }

        public abstract void Layout(LockscreenScope<? extends ContentScope> lockscreenScope, Modifier modifier, Composer composer, int i);

        /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void MediaCarousel(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ContentScope> r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
            /*
                Method dump skipped, instructions count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.MediaCarousel(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void Notifications(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ContentScope> r19, androidx.compose.ui.Alignment r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            /*
                Method dump skipped, instructions count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.Notifications(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Alignment, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
        }

        public final void configureClockCenteringTransition(TransitionBuilder transitionBuilder) {
            transitionBuilder.setSpec(AnimationSpecKt.tween$default(this.viewModel.getShouldSkipTransition() ? 1 : 1000, 0, Easings.INSTANCE.getEmphasized(), 2));
        }

        public final void configureClockSwitchTransition(TransitionBuilder transitionBuilder, Function1 function1, Function1 function12) {
            transitionBuilder.setSpec(AnimationSpecKt.tween$default(this.viewModel.getShouldSkipTransition() ? 1 : 300, 0, Easings.INSTANCE.getEmphasized(), 2));
            MovableElementKey small = LockscreenElementKeys.Clock.INSTANCE.getSmall();
            LockscreenElementKeys.Smartspace smartspace = LockscreenElementKeys.Smartspace.INSTANCE;
            transitionBuilder.anchoredTranslate(small, smartspace.getCards());
            LockscreenElementKeys.Smartspace.DWA.SmallClock smallClock = LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE;
            transitionBuilder.anchoredTranslate(smallClock.getRow(), smartspace.getCards());
            transitionBuilder.anchoredTranslate(smallClock.getColumn(), smartspace.getCards());
            if (this.viewModel.getShouldSkipTransition()) {
                return;
            }
            LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1(1);
            lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1.f$0 = function12;
            VarHandle.storeStoreFence();
            TransitionBuilder.timestampRange$default(transitionBuilder, null, 133, null, lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1, 5);
            LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda12 = new LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1(2);
            lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda12.f$0 = function1;
            VarHandle.storeStoreFence();
            TransitionBuilder.timestampRange$default(transitionBuilder, 133, 300, null, lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda12, 4);
        }

        public final void fadeLargeClock(PropertyTransformationBuilder propertyTransformationBuilder) {
            propertyTransformationBuilder.fade(LockscreenElementKeys.Clock.INSTANCE.getLarge());
            LockscreenElementKeys.Smartspace.DWA.LargeClock largeClock = LockscreenElementKeys.Smartspace.DWA.LargeClock.INSTANCE;
            propertyTransformationBuilder.fade(largeClock.getAbove());
            propertyTransformationBuilder.fade(largeClock.getBelow());
        }

        public final void fadeSmallClock(PropertyTransformationBuilder propertyTransformationBuilder) {
            propertyTransformationBuilder.fade(LockscreenElementKeys.Clock.INSTANCE.getSmall());
            LockscreenElementKeys.Smartspace.DWA.SmallClock smallClock = LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE;
            propertyTransformationBuilder.fade(smallClock.getRow());
            propertyTransformationBuilder.fade(smallClock.getColumn());
        }

        public final LockscreenUpperRegionViewModel getViewModel() {
            return this.viewModel;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WideLayout extends RegionLayout {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TwoColumnScope {
            public final float columnPadding;
            private final RowScope rowScope;

            public TwoColumnScope(RowScopeInstance rowScopeInstance, float f) {
                this.rowScope = rowScopeInstance;
                this.columnPadding = f;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void EndColumn(boolean r25, androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function3 r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
                /*
                    Method dump skipped, instructions count: 395
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope.EndColumn(boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void StartColumn(boolean r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function3 r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
                /*
                    Method dump skipped, instructions count: 396
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.TwoColumnScope.StartColumn(boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
            }
        }

        public WideLayout(LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel) {
            super(LockscreenUpperRegionElementProvider.this, lockscreenUpperRegionViewModel);
        }

        public final void LargeClockCenter_NotifsAlign(LockscreenScope lockscreenScope, Alignment alignment, Modifier modifier, Composer composer, int i) {
            int i2;
            LockscreenScope lockscreenScope2;
            Composer composerStartRestartGroup = composer.startRestartGroup(2141313008);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(alignment) ? 32 : 16;
            }
            int i3 = i2 | 384;
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
            }
            if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2141313008, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockCenter_NotifsAlign (LockscreenUpperRegionElementProvider.kt:402)");
                }
                Modifier modifierThen = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null).then(modifier);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = i3 & 14;
                LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composerStartRestartGroup, i4 | 384);
                lockscreenScope2 = lockscreenScope;
                AODNotifications(lockscreenScope2, boxScopeInstance.align(modifier, alignment), composerStartRestartGroup, i4 | ((i3 >> 3) & 896), 0);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20();
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20.f$1 = lockscreenScope2;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20.f$2 = alignment;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20.f$3 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda20);
            }
        }

        public final void LargeClockEnd_NotifsStart_MediaStart(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1655038397);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            int i4 = 0;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1655038397, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockEnd_NotifsStart_MediaStart (LockscreenUpperRegionElementProvider.kt:419)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                VarHandle.storeStoreFence();
                TwoColumn(modifier, ComposableLambdaKt.rememberComposableLambda(-680858675, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 896) | ((i3 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }

        public final void LargeClockStart_NotifsEnd(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-221533608);
            int i3 = 4;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i4 = i2 | 48;
            if ((i & 384) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-221533608, i4, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd (LockscreenUpperRegionElementProvider.kt:445)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = this;
                VarHandle.storeStoreFence();
                TwoColumn(modifier, ComposableLambdaKt.rememberComposableLambda(401862414, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, (i4 & 896) | ((i4 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }

        public final void LargeClockStart_NotifsEnd_MediaEnd(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(1575332796);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            int i4 = 1;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1575332796, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.LargeClockStart_NotifsEnd_MediaEnd (LockscreenUpperRegionElementProvider.kt:455)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = this;
                VarHandle.storeStoreFence();
                TwoColumn(modifier, ComposableLambdaKt.rememberComposableLambda(-1275046970, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 896) | ((i3 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ec  */
        @Override // com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ContentScope> r13, androidx.compose.ui.Modifier r14, androidx.compose.runtime.Composer r15, int r16) {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
        }

        public final void SmallClockStart_NotifsEnd_MediaEnd(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-196330128);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            int i4 = 5;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-196330128, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaEnd (LockscreenUpperRegionElementProvider.kt:481)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = this;
                VarHandle.storeStoreFence();
                TwoColumn(modifier, ComposableLambdaKt.rememberComposableLambda(1248257402, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 896) | ((i3 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }

        public final void SmallClockStart_NotifsEnd_MediaStart(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(1305752951);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            int i4 = 3;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1305752951, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsEnd_MediaStart (LockscreenUpperRegionElementProvider.kt:468)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = this;
                VarHandle.storeStoreFence();
                TwoColumn(modifier, ComposableLambdaKt.rememberComposableLambda(-2015034623, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 896) | ((i3 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }

        public final void SmallClockStart_NotifsStart_MediaStart(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(211697680);
            int i3 = 2;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i4 = i2 | 48;
            if ((i & 384) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                modifier = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(211697680, i4, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.SmallClockStart_NotifsStart_MediaStart (LockscreenUpperRegionElementProvider.kt:432)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = this;
                VarHandle.storeStoreFence();
                TwoColumn(modifier, ComposableLambdaKt.rememberComposableLambda(95539994, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, (i4 & 896) | ((i4 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }

        public final void TwoColumn(Modifier modifier, Function3 function3, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-545672605);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-545672605, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.TwoColumn (LockscreenUpperRegionElementProvider.kt:538)");
                }
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.upper_region_wide_column_horizontal_padding, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1431148572);
                function3.invoke(new TwoColumnScope(rowScopeInstance, fDimensionResource), composerStartRestartGroup, Integer.valueOf(i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(6);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$1 = function3;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17);
            }
        }
    }

    public LockscreenUpperRegionElementProvider(Context context, LogBuffer logBuffer, LockscreenUpperRegionViewModel.Factory factory) {
        this.context = context;
        this.blueprintLog = logBuffer;
        this.viewModelFactory = factory;
        this.logger = new Logger(logBuffer, "LockscreenUpperRegionElementProvider");
        LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0 lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0 = new LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0(0);
        lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(lockscreenUpperRegionElementProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T logDecision(java.lang.String r4, kotlin.jvm.functions.Function2 r5, androidx.compose.runtime.Composer r6, int r7) {
        /*
            r3 = this;
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.logDecision (LockscreenUpperRegionElementProvider.kt:550)"
            r2 = 1061857841(0x3f4aaa31, float:0.7916594)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r7, r0, r1)
        Lf:
            int r0 = r7 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r5 = r5.invoke(r6, r0)
            com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel$Decision r5 = (com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel.Decision) r5
            com.android.systemui.log.core.Logger r3 = r3.logger
            r0 = r7 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 4
            if (r0 <= r2) goto L2d
            boolean r0 = r6.changed(r4)
            if (r0 != 0) goto L31
        L2d:
            r7 = r7 & 6
            if (r7 != r2) goto L33
        L31:
            r7 = 1
            goto L34
        L33:
            r7 = r1
        L34:
            java.lang.Object r0 = r6.rememberedValue()
            if (r7 != 0) goto L42
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r0 != r7) goto L4f
        L42:
            com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1 r0 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$$ExternalSyntheticLambda1
            r0.<init>(r1)
            r0.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        L4f:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            com.android.systemui.log.core.LogLevel r4 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.log.core.MessageBuffer r6 = r3.getBuffer()
            java.lang.String r7 = r3.getTag()
            r1 = 0
            com.android.systemui.log.core.LogMessage r4 = r6.obtain(r7, r4, r0, r1)
            java.lang.Object r6 = r5.getChoice()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r4.setStr1(r6)
            java.lang.String r6 = r5.getReason()
            r4.setStr2(r6)
            com.android.systemui.log.core.MessageBuffer r3 = r3.getBuffer()
            r3.commit(r4)
            java.lang.Object r3 = r5.getChoice()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L86
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L86:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.logDecision(java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):java.lang.Object");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpperRegionElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.Region.INSTANCE.getUpper();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public UpperRegionElement() {
            this.context = LockscreenUpperRegionElementProvider.this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ElementContentScope> r11, androidx.compose.runtime.Composer r12, int r13) {
            /*
                Method dump skipped, instructions count: 229
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.UpperRegionElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }
}
