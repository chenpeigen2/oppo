package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AccessibilityManager;
import androidx.compose.ui.platform.AndroidAccessibilityManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.util.ListUtilsKt;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SnackbarHostKt {
    public static final void FadeInFadeOutWithScale(SnackbarData snackbarData, Modifier modifier, Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-977568115);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(snackbarData) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-977568115, i2, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
            }
            String strM1938getString2EP1pXo = Strings_androidKt.m1938getString2EP1pXo(R.string.m3c_snackbar_pane_title, composerStartRestartGroup, 0);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new FadeInFadeOutState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            FadeInFadeOutState fadeInFadeOutState = (FadeInFadeOutState) objRememberedValue;
            if (Intrinsics.areEqual(snackbarData, fadeInFadeOutState.getCurrent())) {
                composerStartRestartGroup.startReplaceGroup(1443889109);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1441886385);
                fadeInFadeOutState.setCurrent(snackbarData);
                List<FadeInFadeOutAnimationItem> items = fadeInFadeOutState.getItems();
                ArrayList arrayList = new ArrayList(items.size());
                int size = items.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add((SnackbarData) items.get(i3).getKey());
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (!mutableList.contains(snackbarData)) {
                    mutableList.add(snackbarData);
                }
                fadeInFadeOutState.getItems().clear();
                List listFastFilterNotNull = ListUtilsKt.fastFilterNotNull(mutableList);
                List<FadeInFadeOutAnimationItem> items2 = fadeInFadeOutState.getItems();
                int size2 = listFastFilterNotNull.size();
                int i4 = 0;
                while (i4 < size2) {
                    SnackbarData snackbarData2 = (SnackbarData) listFastFilterNotNull.get(i4);
                    SnackbarHostKt$$ExternalSyntheticLambda1 snackbarHostKt$$ExternalSyntheticLambda1 = new SnackbarHostKt$$ExternalSyntheticLambda1();
                    snackbarHostKt$$ExternalSyntheticLambda1.f$0 = snackbarData2;
                    snackbarHostKt$$ExternalSyntheticLambda1.f$1 = snackbarData;
                    snackbarHostKt$$ExternalSyntheticLambda1.f$2 = fadeInFadeOutState;
                    snackbarHostKt$$ExternalSyntheticLambda1.f$3 = strM1938getString2EP1pXo;
                    VarHandle.storeStoreFence();
                    items2.add(new FadeInFadeOutAnimationItem(snackbarData2, ComposableLambdaKt.rememberComposableLambda(-1952400805, true, snackbarHostKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54)));
                    i4++;
                    strM1938getString2EP1pXo = strM1938getString2EP1pXo;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            fadeInFadeOutState.setScope(ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0));
            composerStartRestartGroup.startReplaceGroup(-1888182177);
            List<FadeInFadeOutAnimationItem> items3 = fadeInFadeOutState.getItems();
            int size3 = items3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = items3.get(i5);
                SnackbarData snackbarData3 = (SnackbarData) fadeInFadeOutAnimationItem.key;
                Function3 function3Component2 = fadeInFadeOutAnimationItem.component2();
                composerStartRestartGroup.startMovableGroup(1325010085, snackbarData3);
                SnackbarHostKt$$ExternalSyntheticLambda2 snackbarHostKt$$ExternalSyntheticLambda2 = new SnackbarHostKt$$ExternalSyntheticLambda2();
                snackbarHostKt$$ExternalSyntheticLambda2.f$0 = function3;
                snackbarHostKt$$ExternalSyntheticLambda2.f$1 = snackbarData3;
                VarHandle.storeStoreFence();
                function3Component2.invoke(ComposableLambdaKt.rememberComposableLambda(-1893791890, true, snackbarHostKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                composerStartRestartGroup.endMovableGroup();
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SnackbarHostKt$$ExternalSyntheticLambda3 snackbarHostKt$$ExternalSyntheticLambda3 = new SnackbarHostKt$$ExternalSyntheticLambda3();
            snackbarHostKt$$ExternalSyntheticLambda3.f$0 = snackbarData;
            snackbarHostKt$$ExternalSyntheticLambda3.f$1 = modifier;
            snackbarHostKt$$ExternalSyntheticLambda3.f$2 = function3;
            snackbarHostKt$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(snackbarHostKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void SnackbarHost(SnackbarHostState snackbarHostState, Modifier modifier, Function3 function3, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1077081618);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(snackbarHostState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (i5 != 0) {
                function3 = ComposableSingletons$SnackbarHostKt.INSTANCE.m1234getLambda$1548712596$material3();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1077081618, i3, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)");
            }
            SnackbarData currentSnackbarData = snackbarHostState.getCurrentSnackbarData();
            AccessibilityManager accessibilityManager = (AccessibilityManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalAccessibilityManager());
            boolean zChanged = composerStartRestartGroup.changed(currentSnackbarData) | composerStartRestartGroup.changedInstance(accessibilityManager);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SnackbarHostKt$SnackbarHost$1$1(currentSnackbarData, accessibilityManager, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(currentSnackbarData, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            FadeInFadeOutWithScale(snackbarHostState.getCurrentSnackbarData(), modifier, function3, composerStartRestartGroup, i3 & 1008);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SnackbarHostKt$$ExternalSyntheticLambda0 snackbarHostKt$$ExternalSyntheticLambda0 = new SnackbarHostKt$$ExternalSyntheticLambda0();
            snackbarHostKt$$ExternalSyntheticLambda0.f$0 = snackbarHostState;
            snackbarHostKt$$ExternalSyntheticLambda0.f$1 = modifier;
            snackbarHostKt$$ExternalSyntheticLambda0.f$2 = function3;
            snackbarHostKt$$ExternalSyntheticLambda0.f$3 = i;
            snackbarHostKt$$ExternalSyntheticLambda0.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(snackbarHostKt$$ExternalSyntheticLambda0);
        }
    }

    public static final long toMillis(SnackbarDuration snackbarDuration, boolean z, AccessibilityManager accessibilityManager) {
        long j;
        int iOrdinal = snackbarDuration.ordinal();
        if (iOrdinal == 0) {
            j = 4000;
        } else if (iOrdinal == 1) {
            j = 10000;
        } else {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
            }
            j = Long.MAX_VALUE;
        }
        return accessibilityManager == null ? j : ((AndroidAccessibilityManager) accessibilityManager).calculateRecommendedTimeoutMillis(j, z);
    }
}
