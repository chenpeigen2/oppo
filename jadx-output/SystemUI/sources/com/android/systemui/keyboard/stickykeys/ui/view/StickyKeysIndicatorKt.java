package com.android.systemui.keyboard.stickykeys.ui.view;

import android.content.Context;
import android.view.View;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.keyboard.stickykeys.shared.model.ModifierKey;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StickyKeysIndicatorKt {
    /* renamed from: StickyKeyText-GLLOLKI, reason: not valid java name */
    public static final void m5933StickyKeyTextGLLOLKI(ModifierKey modifierKey, boolean z, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Modifier modifier2;
        long jM1179getOutlineVariant0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(1454168994);
        int i2 = i | (composerStartRestartGroup.changed(modifierKey.ordinal()) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16) | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1454168994, i2, -1, "com.android.systemui.keyboard.stickykeys.ui.view.StickyKeyText (StickyKeysIndicator.kt:81)");
            }
            String displayedText = modifierKey.getDisplayedText();
            FontWeight.Companion companion2 = FontWeight.Companion;
            FontWeight bold = z ? companion2.getBold() : companion2.getNormal();
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle bodyMedium = materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium();
            if (z) {
                composerStartRestartGroup.startReplaceGroup(2108687414);
                jM1179getOutlineVariant0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1158getInverseOnSurface0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2108766712);
                jM1179getOutlineVariant0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1179getOutlineVariant0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            }
            modifier2 = companion;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(displayedText, modifier2, jM1179getOutlineVariant0d7_KjU, null, 0L, null, bold, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodyMedium, composer2, 48, 0, 131000);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            StickyKeysIndicatorKt$$ExternalSyntheticLambda4 stickyKeysIndicatorKt$$ExternalSyntheticLambda4 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda4();
            stickyKeysIndicatorKt$$ExternalSyntheticLambda4.f$0 = modifierKey;
            stickyKeysIndicatorKt$$ExternalSyntheticLambda4.f$1 = z;
            stickyKeysIndicatorKt$$ExternalSyntheticLambda4.f$2 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(stickyKeysIndicatorKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StickyKeysIndicator(java.util.Map<com.android.systemui.keyboard.stickykeys.shared.model.ModifierKey, com.android.systemui.keyboard.stickykeys.shared.model.Locked> r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicatorKt.StickyKeysIndicator(java.util.Map, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final View createStickyKeyIndicatorView(Context context, StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel) {
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        StickyKeysIndicatorKt$$ExternalSyntheticLambda3 stickyKeysIndicatorKt$$ExternalSyntheticLambda3 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda3(0);
        stickyKeysIndicatorKt$$ExternalSyntheticLambda3.f$0 = stickyKeysIndicatorViewModel;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1769291460, true, stickyKeysIndicatorKt$$ExternalSyntheticLambda3));
        return composeView;
    }

    public static final void StickyKeysIndicator(StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-322293386);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(stickyKeysIndicatorViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-322293386, i2, -1, "com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicator (StickyKeysIndicator.kt:58)");
            }
            StickyKeysIndicator((Map) FlowExtKt.collectAsStateWithLifecycle(stickyKeysIndicatorViewModel.getIndicatorContent(), MapsKt__MapsKt.emptyMap(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14).getValue(), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            StickyKeysIndicatorKt$$ExternalSyntheticLambda0 stickyKeysIndicatorKt$$ExternalSyntheticLambda0 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda0();
            stickyKeysIndicatorKt$$ExternalSyntheticLambda0.f$0 = stickyKeysIndicatorViewModel;
            stickyKeysIndicatorKt$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(stickyKeysIndicatorKt$$ExternalSyntheticLambda0);
        }
    }
}
