package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutElementProvider implements LockscreenElementProvider {
    public static final Companion Companion = new Companion();
    private final Context context;
    private final Lazy elements$delegate;
    private final FalsingManager falsingManager;
    private final KeyguardQuickAffordanceHapticViewModel.Factory hapticsViewModelFactory;
    private final KeyguardIndicationController indicationController;
    private final KeyguardQuickAffordancesLogger logger;
    private final VibratorHelper vibratorHelper;
    private final KeyguardQuickAffordancesCombinedViewModel viewModel;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$99b2g3KwSHAybm0jQIwn0hOVe5Q(ShortcutElementProvider shortcutElementProvider, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, Expandable expandable) {
        if (!shortcutElementProvider.falsingManager.isFalseTap(1)) {
            triggerQuickAffordance(keyguardQuickAffordanceViewModel, expandable);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$QJA7YkePw47bgM6Z69cXy6Fb4O4(KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, ShortcutElementProvider shortcutElementProvider) {
        keyguardQuickAffordanceHapticViewModel.updateActivatedHistory(keyguardQuickAffordanceViewModel.isActivated);
        shortcutElementProvider.logger.logUpdate(keyguardQuickAffordanceViewModel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$yGfKEh49_QA1DVBLNLjwMDdO8RY(androidx.compose.ui.graphics.painter.Painter r28, com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.State r31, androidx.compose.animation.core.Animatable r32, kotlin.jvm.functions.Function1 r33, kotlin.jvm.functions.Function1 r34, kotlin.jvm.functions.Function1 r35, com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel r36, long r37, androidx.compose.runtime.State r39, androidx.compose.runtime.State r40, com.android.systemui.animation.Expandable r41, androidx.compose.runtime.Composer r42, int r43) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.$r8$lambda$yGfKEh49_QA1DVBLNLjwMDdO8RY(androidx.compose.ui.graphics.painter.Painter, com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider, androidx.compose.ui.Modifier, androidx.compose.runtime.State, androidx.compose.animation.core.Animatable, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel, long, androidx.compose.runtime.State, androidx.compose.runtime.State, com.android.systemui.animation.Expandable, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public ShortcutElementProvider(Context context, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, KeyguardIndicationController keyguardIndicationController, FalsingManager falsingManager, VibratorHelper vibratorHelper, KeyguardQuickAffordanceHapticViewModel.Factory factory, WindowRootViewBlurInteractor windowRootViewBlurInteractor, KeyguardQuickAffordancesLogger keyguardQuickAffordancesLogger) {
        this.context = context;
        this.viewModel = keyguardQuickAffordancesCombinedViewModel;
        this.indicationController = keyguardIndicationController;
        this.falsingManager = falsingManager;
        this.vibratorHelper = vibratorHelper;
        this.hapticsViewModelFactory = factory;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.logger = keyguardQuickAffordancesLogger;
        ShortcutElementProvider$$ExternalSyntheticLambda0 shortcutElementProvider$$ExternalSyntheticLambda0 = new ShortcutElementProvider$$ExternalSyntheticLambda0();
        shortcutElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(shortcutElementProvider$$ExternalSyntheticLambda0);
    }

    public static void triggerQuickAffordance(KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, Expandable expandable) {
        if (keyguardQuickAffordanceViewModel.getConfigKey() != null) {
            keyguardQuickAffordanceViewModel.getOnClicked().invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(keyguardQuickAffordanceViewModel.getConfigKey(), expandable, keyguardQuickAffordanceViewModel.getSlotId(), keyguardQuickAffordanceViewModel.getExtendAction()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0328  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void KeyguardShortcut(kotlinx.coroutines.flow.Flow r38, kotlinx.coroutines.flow.Flow r39, kotlin.jvm.functions.Function1 r40, androidx.compose.ui.Modifier r41, androidx.compose.runtime.Composer r42, int r43) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.KeyguardShortcut(kotlinx.coroutines.flow.Flow, kotlinx.coroutines.flow.Flow, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public final void failureAnimation(boolean z, Function1 function1, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Animatable animatable, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1579835947);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(keyguardQuickAffordanceHapticViewModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(animatable) : composerStartRestartGroup.changedInstance(animatable) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1579835947, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.failureAnimation (ShortcutElementProvider.kt:254)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.keyguard_affordance_shake_amplitude, composerStartRestartGroup, 0);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 14;
            boolean zChangedInstance = (i3 == 4) | composerStartRestartGroup.changedInstance(keyguardQuickAffordanceHapticViewModel) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && composerStartRestartGroup.changedInstance(animatable))) | composerStartRestartGroup.changed(fDimensionResource) | ((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                ShortcutElementProvider$failureAnimation$1$1 shortcutElementProvider$failureAnimation$1$1 = new ShortcutElementProvider$failureAnimation$1$1(z, keyguardQuickAffordanceHapticViewModel, animatable, function1, fDimensionResource, null);
                composerStartRestartGroup.updateRememberedValue(shortcutElementProvider$failureAnimation$1$1);
                objRememberedValue = shortcutElementProvider$failureAnimation$1$1;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue, composerStartRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutElementProvider$$ExternalSyntheticLambda6 shortcutElementProvider$$ExternalSyntheticLambda6 = new ShortcutElementProvider$$ExternalSyntheticLambda6();
            shortcutElementProvider$$ExternalSyntheticLambda6.f$0 = this;
            shortcutElementProvider$$ExternalSyntheticLambda6.f$1 = z;
            shortcutElementProvider$$ExternalSyntheticLambda6.f$2 = function1;
            shortcutElementProvider$$ExternalSyntheticLambda6.f$3 = keyguardQuickAffordanceHapticViewModel;
            shortcutElementProvider$$ExternalSyntheticLambda6.f$4 = animatable;
            shortcutElementProvider$$ExternalSyntheticLambda6.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutElementProvider$$ExternalSyntheticLambda6);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewModelUpdated(com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel r8, com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r7 = this;
            r0 = -1172064406(0xffffffffba23b76a, float:-6.2452874E-4)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            r1 = r11 & 6
            r2 = 4
            if (r1 != 0) goto L17
            boolean r1 = r10.changed(r8)
            if (r1 == 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = 2
        L15:
            r1 = r1 | r11
            goto L18
        L17:
            r1 = r11
        L18:
            r3 = r11 & 48
            if (r3 != 0) goto L28
            boolean r3 = r10.changedInstance(r9)
            if (r3 == 0) goto L25
            r3 = 32
            goto L27
        L25:
            r3 = 16
        L27:
            r1 = r1 | r3
        L28:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L38
            boolean r3 = r10.changedInstance(r7)
            if (r3 == 0) goto L35
            r3 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r3 = 128(0x80, float:1.8E-43)
        L37:
            r1 = r1 | r3
        L38:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r5 = 0
            r6 = 1
            if (r3 == r4) goto L42
            r3 = r6
            goto L43
        L42:
            r3 = r5
        L43:
            r4 = r1 & 1
            boolean r3 = r10.shouldExecute(r3, r4)
            if (r3 == 0) goto L95
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L57
            r3 = -1
            java.lang.String r4 = "com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.onViewModelUpdated (ShortcutElementProvider.kt:394)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L57:
            boolean r0 = r10.changedInstance(r9)
            r1 = r1 & 14
            if (r1 != r2) goto L60
            goto L61
        L60:
            r6 = r5
        L61:
            r0 = r0 | r6
            boolean r1 = r10.changedInstance(r7)
            r0 = r0 | r1
            java.lang.Object r1 = r10.rememberedValue()
            if (r0 != 0) goto L75
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L86
        L75:
            com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$$ExternalSyntheticLambda7 r1 = new com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$$ExternalSyntheticLambda7
            r1.<init>(r5)
            r1.f$0 = r9
            r1.f$1 = r8
            r1.f$2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        L86:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.EffectsKt.SideEffect(r1, r10, r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L98
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L98
        L95:
            r10.skipToGroupEnd()
        L98:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Lb1
            com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$$ExternalSyntheticLambda8 r0 = new com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$$ExternalSyntheticLambda8
            r0.<init>()
            r0.f$0 = r7
            r0.f$1 = r8
            r0.f$2 = r9
            r0.f$3 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.onViewModelUpdated(com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel, com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel, androidx.compose.runtime.Composer, int):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShortcutElement implements LockscreenElement {
        private final Context context;
        public final boolean isStart;
        private final ElementKey key;
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public ShortcutElement(ElementKey elementKey, boolean z) {
            this.key = elementKey;
            this.isStart = z;
            this.context = ShortcutElementProvider.this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope<? extends com.android.compose.animation.scene.ElementContentScope> r9, androidx.compose.runtime.Composer r10, int r11) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
            /*
                r8 = this;
                r0 = 869762185(0x33d78489, float:1.0035826E-7)
                androidx.compose.runtime.Composer r6 = r10.startRestartGroup(r0)
                r10 = r11 & 48
                r1 = 16
                if (r10 != 0) goto L19
                boolean r10 = r6.changed(r8)
                if (r10 == 0) goto L16
                r10 = 32
                goto L17
            L16:
                r10 = r1
            L17:
                r10 = r10 | r11
                goto L1a
            L19:
                r10 = r11
            L1a:
                r2 = r10 & 17
                if (r2 == r1) goto L20
                r1 = 1
                goto L21
            L20:
                r1 = 0
            L21:
                r2 = r10 & 1
                boolean r1 = r6.shouldExecute(r1, r2)
                if (r1 == 0) goto L88
                boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r1 == 0) goto L35
                r1 = -1
                java.lang.String r2 = "com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.ShortcutElement.LockscreenElement (ShortcutElementProvider.kt:127)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
            L35:
                boolean r10 = r8.isStart
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider r1 = com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.this
                if (r10 == 0) goto L45
                com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel r10 = com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.access$getViewModel$p(r1)
                kotlinx.coroutines.flow.Flow r10 = r10.getStartButton()
            L43:
                r2 = r10
                goto L4e
            L45:
                com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel r10 = com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.access$getViewModel$p(r1)
                kotlinx.coroutines.flow.Flow r10 = r10.getEndButton()
                goto L43
            L4e:
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider r10 = com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.this
                com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel r0 = com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.access$getViewModel$p(r10)
                kotlinx.coroutines.flow.Flow r3 = r0.getTransitionAlpha()
                boolean r0 = r6.changedInstance(r10)
                java.lang.Object r4 = r6.rememberedValue()
                if (r0 != 0) goto L6a
                androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r0 = r0.getEmpty()
                if (r4 != r0) goto L77
            L6a:
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0 r4 = new com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda0
                r4.<init>()
                r4.f$0 = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                r6.updateRememberedValue(r4)
            L77:
                kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
                r5 = 0
                r7 = 0
                r1.KeyguardShortcut(r2, r3, r4, r5, r6, r7)
                boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r10 == 0) goto L8b
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto L8b
            L88:
                r6.skipToGroupEnd()
            L8b:
                androidx.compose.runtime.ScopeUpdateScope r10 = r6.endRestartGroup()
                if (r10 == 0) goto La2
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda1 r0 = new com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$ShortcutElement$$ExternalSyntheticLambda1
                r0.<init>()
                r0.f$0 = r8
                r0.f$1 = r9
                r0.f$2 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                r10.updateScope(r0)
            La2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.ShortcutElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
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
