package com.android.systemui.customization.clocks.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.MovableElementContentScope;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.customization.clocks.utils.ContextUtils;
import com.android.systemui.plugins.keyguard.ui.clocks.AodClockBurnInModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DefaultClockFaceLayout implements ClockFaceLayout {
    public static final Companion Companion = new Companion();
    private final Lazy elements$delegate;
    private final View view;
    private final List<View> views;
    private Function1 smallClockModifier = new DefaultClockFaceLayout$$ExternalSyntheticLambda0(0);
    private Function1 largeClockModifier = new DefaultClockFaceLayout$$ExternalSyntheticLambda0(1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void ClockView(android.view.View r8, androidx.compose.ui.Modifier r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            /*
                r7 = this;
                r0 = 629964123(0x258c7d5b, float:2.4371073E-16)
                androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
                r10 = r11 & 6
                r1 = 2
                if (r10 != 0) goto L17
                boolean r10 = r4.changedInstance(r8)
                if (r10 == 0) goto L14
                r10 = 4
                goto L15
            L14:
                r10 = r1
            L15:
                r10 = r10 | r11
                goto L18
            L17:
                r10 = r11
            L18:
                r2 = r12 & 2
                if (r2 == 0) goto L1f
                r10 = r10 | 48
                goto L2f
            L1f:
                r3 = r11 & 48
                if (r3 != 0) goto L2f
                boolean r3 = r4.changed(r9)
                if (r3 == 0) goto L2c
                r3 = 32
                goto L2e
            L2c:
                r3 = 16
            L2e:
                r10 = r10 | r3
            L2f:
                r3 = r10 & 19
                r5 = 18
                if (r3 == r5) goto L37
                r3 = 1
                goto L38
            L37:
                r3 = 0
            L38:
                r5 = r10 & 1
                boolean r3 = r4.shouldExecute(r3, r5)
                if (r3 == 0) goto L9a
                if (r2 == 0) goto L44
                androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            L44:
                r2 = r9
                boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r9 == 0) goto L51
                r9 = -1
                java.lang.String r3 = "com.android.systemui.customization.clocks.view.DefaultClockFaceLayout.Companion.ClockView (DefaultClockFaceLayout.kt:113)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r9, r3)
            L51:
                java.lang.Object r9 = r4.rememberedValue()
                androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r3 = r0.getEmpty()
                if (r9 != r3) goto L65
                com.android.systemui.customization.clocks.view.DefaultClockFaceLayout$$ExternalSyntheticLambda0 r9 = new com.android.systemui.customization.clocks.view.DefaultClockFaceLayout$$ExternalSyntheticLambda0
                r9.<init>(r1)
                r4.updateRememberedValue(r9)
            L65:
                r1 = r9
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                boolean r9 = r4.changedInstance(r8)
                java.lang.Object r3 = r4.rememberedValue()
                if (r9 != 0) goto L78
                java.lang.Object r9 = r0.getEmpty()
                if (r3 != r9) goto L85
            L78:
                com.android.systemui.customization.clocks.view.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda1 r3 = new com.android.systemui.customization.clocks.view.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda1
                r3.<init>()
                r3.f$0 = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                r4.updateRememberedValue(r3)
            L85:
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                r9 = r10 & 112(0x70, float:1.57E-43)
                r5 = r9 | 6
                r6 = 0
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6)
                boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r9 == 0) goto L98
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            L98:
                r9 = r2
                goto L9d
            L9a:
                r4.skipToGroupEnd()
            L9d:
                androidx.compose.runtime.ScopeUpdateScope r10 = r4.endRestartGroup()
                if (r10 == 0) goto Lb8
                com.android.systemui.customization.clocks.view.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda2 r0 = new com.android.systemui.customization.clocks.view.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda2
                r0.<init>()
                r0.f$0 = r7
                r0.f$1 = r8
                r0.f$2 = r9
                r0.f$3 = r11
                r0.f$4 = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                r10.updateScope(r0)
            Lb8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.customization.clocks.view.DefaultClockFaceLayout.Companion.ClockView(android.view.View, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    public static List $r8$lambda$rrZJ0mC6wuyDpF7WhjkjxbeTc80(DefaultClockFaceLayout defaultClockFaceLayout) {
        return defaultClockFaceLayout.view.getId() == ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_LARGE() ? CollectionsKt__CollectionsJVMKt.listOf(defaultClockFaceLayout.new LargeClockElement()) : CollectionsKt__CollectionsJVMKt.listOf(defaultClockFaceLayout.new SmallClockElement());
    }

    public DefaultClockFaceLayout(View view) {
        this.view = view;
        this.views = CollectionsKt__CollectionsJVMKt.listOf(view);
        DefaultClockFaceLayout$$ExternalSyntheticLambda2 defaultClockFaceLayout$$ExternalSyntheticLambda2 = new DefaultClockFaceLayout$$ExternalSyntheticLambda2();
        defaultClockFaceLayout$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(defaultClockFaceLayout$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public void applyAodBurnIn(AodClockBurnInModel aodClockBurnInModel) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public ConstraintSet applyConstraints(ConstraintSet constraintSet) {
        if (getViews().size() == 1) {
            return constraintSet;
        }
        Path$$ExternalSyntheticBUOutline0.m("Should have only one container view when using DefaultClockFaceLayout");
        return null;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public ConstraintSet applyExternalDisplayPresentationConstraints(ConstraintSet constraintSet) {
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 3, 0, 3);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, 0, 4);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6, 0, 6);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7, 0, 7);
        return constraintSet;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public ConstraintSet applyPreviewConstraints(ClockPreviewConfig clockPreviewConfig, ConstraintSet constraintSet) throws Resources.NotFoundException {
        Resources resources = this.view.getContext().getResources();
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainMaxHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 0);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 3, 0, 3, resources.getDimensionPixelSize(R$dimen.enhanced_smartspace_height) + resources.getDimensionPixelSize(R$dimen.keyguard_smartspace_top_offset) + (ContextUtils.INSTANCE.getSafeStatusBarHeight(this.view.getContext()) / 2));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6, 0, 6);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7, 0, 7);
        Float udfpsTop = clockPreviewConfig.getUdfpsTop();
        if (udfpsTop != null) {
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, 0, 4, (int) (resources.getDisplayMetrics().heightPixels - udfpsTop.floatValue()));
        } else {
            Integer lockViewId = clockPreviewConfig.getLockViewId();
            if (lockViewId != null) {
                constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, lockViewId.intValue(), 3);
            } else {
                constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, 0, 4, (((int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36.0f)) * 2) + resources.getDimensionPixelSize(R$dimen.lock_icon_margin_bottom));
            }
        }
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), resources.getDimensionPixelSize(R$dimen.small_clock_height));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 6, 0, 6, clockPreviewConfig.getStatusViewMarginHorizontal() + resources.getDimensionPixelSize(R$dimen.clock_padding_start));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 3, 0, 3, ClockPreviewConfig.getSmallClockTopPadding$default(clockPreviewConfig, 0, 1, null));
        return constraintSet;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<MovableLockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    public final Function1 getLargeClockModifier() {
        return this.largeClockModifier;
    }

    public final Function1 getSmallClockModifier() {
        return this.smallClockModifier;
    }

    public final View getView() {
        return this.view;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public List<View> getViews() {
        return this.views;
    }

    public final void setLargeClockModifier(Function1 function1) {
        this.largeClockModifier = function1;
    }

    public final void setSmallClockModifier(Function1 function1) {
        this.smallClockModifier = function1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LargeClockElement implements MovableLockscreenElement {
        private final Context context;
        private final MovableElementKey key = LockscreenElementKeys.Clock.INSTANCE.getLarge();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.DYNAMIC;

        public LargeClockElement() {
            this.context = DefaultClockFaceLayout.this.getView().getContext();
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        public void LockscreenElement(LockscreenScope<? extends MovableElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(815390245);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = 0;
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(815390245, i2, -1, "com.android.systemui.customization.clocks.view.DefaultClockFaceLayout.LargeClockElement.LockscreenElement (DefaultClockFaceLayout.kt:100)");
                }
                Companion companion = DefaultClockFaceLayout.Companion;
                DefaultClockFaceLayout defaultClockFaceLayout = DefaultClockFaceLayout.this;
                companion.ClockView(defaultClockFaceLayout.getView(), lockscreenScope.nonAuthUI(lockscreenScope.burnInAware(SizeKt.wrapContentSize$default(Modifier.Companion, null, false, 3, null).then((Modifier) defaultClockFaceLayout.getLargeClockModifier().invoke(lockscreenScope.getContentScope())), true)), composerStartRestartGroup, 384, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 = new DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0(i3);
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$0 = this;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0);
            }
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
        public MovableElementKey getKey() {
            return this.key;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SmallClockElement implements MovableLockscreenElement {
        private final Context context;
        private final MovableElementKey key = LockscreenElementKeys.Clock.INSTANCE.getSmall();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.DYNAMIC;

        public SmallClockElement() {
            this.context = DefaultClockFaceLayout.this.getView().getContext();
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        public void LockscreenElement(LockscreenScope<? extends MovableElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-785591079);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = 1;
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-785591079, i2, -1, "com.android.systemui.customization.clocks.view.DefaultClockFaceLayout.SmallClockElement.LockscreenElement (DefaultClockFaceLayout.kt:70)");
                }
                DefaultClockFaceLayout defaultClockFaceLayout = DefaultClockFaceLayout.this;
                if (defaultClockFaceLayout.getView() instanceof TextView) {
                    ((TextView) defaultClockFaceLayout.getView()).setSingleLine();
                    ((TextView) defaultClockFaceLayout.getView()).setTextDirection(3);
                }
                DefaultClockFaceLayout.Companion.ClockView(defaultClockFaceLayout.getView(), lockscreenScope.nonAuthUI(lockscreenScope.burnInAware(SizeKt.fillMaxHeight$default(SizeKt.wrapContentWidth$default(Modifier.Companion, null, false, 3, null), 0.0f, 1, null).then((Modifier) defaultClockFaceLayout.getSmallClockModifier().invoke(lockscreenScope.getContentScope())), true)), composerStartRestartGroup, 384, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 = new DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0(i3);
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$0 = this;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0);
            }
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
        public MovableElementKey getKey() {
            return this.key;
        }
    }
}
