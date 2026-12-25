package com.android.systemui.privacy.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.android.systemui.privacy.PrivacyType;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PrivacyChipsKt {
    public static final void LocationPrivacyChip(Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-242834454);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242834454, i3, -1, "com.android.systemui.privacy.ui.compose.LocationPrivacyChip (PrivacyChips.kt:45)");
            }
            PrivacyChips$Dimensions privacyChips$Dimensions = PrivacyChips$Dimensions.INSTANCE;
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(modifier, privacyChips$Dimensions.m6394getChipHeightD9Ej5fM());
            PrivacyChips$Colors privacyChips$Colors = PrivacyChips$Colors.INSTANCE;
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(modifierM504size3ABfNKs, privacyChips$Colors.m6389getLocationBackground0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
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
            IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(PrivacyType.TYPE_LOCATION.getIconId(), composerStartRestartGroup, 6), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, privacyChips$Dimensions.m6395getIconSizeD9Ej5fM()), privacyChips$Colors.m6390getLocationIcon0d7_KjU(), composerStartRestartGroup, 3512, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PrivacyChipsKt$$ExternalSyntheticLambda0 privacyChipsKt$$ExternalSyntheticLambda0 = new PrivacyChipsKt$$ExternalSyntheticLambda0();
            privacyChipsKt$$ExternalSyntheticLambda0.f$0 = modifier;
            privacyChipsKt$$ExternalSyntheticLambda0.f$1 = i;
            privacyChipsKt$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(privacyChipsKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void NonLocationPrivacyChip(Set<? extends PrivacyType> set, Modifier modifier, Composer composer, int i, int i2) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        PrivacyChipsKt$$ExternalSyntheticLambda1 privacyChipsKt$$ExternalSyntheticLambda1;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2142011099);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(set) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2142011099, i3, -1, "com.android.systemui.privacy.ui.compose.NonLocationPrivacyChip (PrivacyChips.kt:66)");
            }
            boolean zChanged = composerStartRestartGroup.changed(set);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : set) {
                    if (((PrivacyType) obj) != PrivacyType.TYPE_LOCATION) {
                        arrayList.add(obj);
                    }
                }
                objRememberedValue = CollectionsKt___CollectionsKt.sorted(arrayList);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            List<PrivacyType> list = (List) objRememberedValue;
            if (list.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    privacyChipsKt$$ExternalSyntheticLambda1 = new PrivacyChipsKt$$ExternalSyntheticLambda1(0);
                    privacyChipsKt$$ExternalSyntheticLambda1.f$0 = set;
                    privacyChipsKt$$ExternalSyntheticLambda1.f$1 = modifier;
                    privacyChipsKt$$ExternalSyntheticLambda1.f$2 = i;
                    privacyChipsKt$$ExternalSyntheticLambda1.f$3 = i2;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(privacyChipsKt$$ExternalSyntheticLambda1);
                }
                return;
            }
            PrivacyChips$Dimensions privacyChips$Dimensions = PrivacyChips$Dimensions.INSTANCE;
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(BackgroundKt.m138backgroundbw27NRU(SizeKt.m491height3ABfNKs(modifier, privacyChips$Dimensions.m6394getChipHeightD9Ej5fM()), PrivacyChips$Colors.INSTANCE.m6391getOtherTypesBackground0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), list.size() == 1 ? privacyChips$Dimensions.m6397getSingleElementHorizontalPaddingD9Ej5fM() : privacyChips$Dimensions.m6396getMultiElementHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(privacyChips$Dimensions.m6393getBetweenIconSpacingD9Ej5fM()), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM466paddingVpY3zN4$default);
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
            composerStartRestartGroup.startReplaceGroup(1635497795);
            for (PrivacyType privacyType : list) {
                composerStartRestartGroup.startMovableGroup(-1128971553, Integer.valueOf(privacyType.getNameId()));
                IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(privacyType.getIconId(), composerStartRestartGroup, 0), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, PrivacyChips$Dimensions.INSTANCE.m6395getIconSizeD9Ej5fM()), PrivacyChips$Colors.INSTANCE.m6392getOtherTypesIcon0d7_KjU(), composerStartRestartGroup, 3512, 0);
                composerStartRestartGroup.endMovableGroup();
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            privacyChipsKt$$ExternalSyntheticLambda1 = new PrivacyChipsKt$$ExternalSyntheticLambda1(1);
            privacyChipsKt$$ExternalSyntheticLambda1.f$0 = set;
            privacyChipsKt$$ExternalSyntheticLambda1.f$1 = modifier;
            privacyChipsKt$$ExternalSyntheticLambda1.f$2 = i;
            privacyChipsKt$$ExternalSyntheticLambda1.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(privacyChipsKt$$ExternalSyntheticLambda1);
        }
    }
}
