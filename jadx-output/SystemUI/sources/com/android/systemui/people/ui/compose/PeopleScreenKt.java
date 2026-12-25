package com.android.systemui.people.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.people.ui.viewmodel.PeopleTileViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PeopleScreenKt {
    public static final float PeopleSpacePadding = Dp.m4514constructorimpl(24.0f);

    public static final void ConversationList(int i, List list, Function1 function1, Modifier modifier, Composer composer, int i2) {
        int i3;
        Modifier modifier2;
        PeopleTileViewModel peopleTileViewModel;
        float f;
        Composer composerStartRestartGroup = composer.startRestartGroup(2007697085);
        int i4 = (i2 & 6) == 0 ? (composerStartRestartGroup.changed(i) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        int i6 = 1;
        if (composerStartRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2007697085, i5, -1, "com.android.systemui.people.ui.compose.ConversationList (PeopleScreen.kt:148)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.people_space_widget_radius, composerStartRestartGroup, 0);
            float fM4514constructorimpl = Dp.m4514constructorimpl(4.0f);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(2.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i5 & 14);
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, Dp.m4514constructorimpl(16.0f), 0.0f, 0.0f, Dp.m4514constructorimpl(8.0f), 6, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            int i7 = 0;
            TextKt.m1734TextNvy7gAk(strStringResource, modifierM468paddingqDBjuR0$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getLabelLarge(), composerStartRestartGroup, 48, 0, 131064);
            composerStartRestartGroup.startReplaceGroup(-1717009332);
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                PeopleTileViewModel peopleTileViewModel2 = (PeopleTileViewModel) obj;
                composerStartRestartGroup.startMovableGroup(-450163434, peopleTileViewModel2.getKey().toString());
                int i9 = i5;
                float f2 = i7 == 0 ? fDimensionResource : fM4514constructorimpl;
                if (i7 == CollectionsKt__CollectionsKt.getLastIndex(list)) {
                    peopleTileViewModel = peopleTileViewModel2;
                    f = fDimensionResource;
                } else {
                    peopleTileViewModel = peopleTileViewModel2;
                    f = fM4514constructorimpl;
                }
                m6167Tilevz2T9sI(peopleTileViewModel, function1, f2, f, null, composerStartRestartGroup, (i9 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
                composerStartRestartGroup.endMovableGroup();
                i7 = i8;
                i6 = i6;
                i5 = i9;
            }
            i3 = i6;
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            i3 = 1;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleScreenKt$$ExternalSyntheticLambda1 peopleScreenKt$$ExternalSyntheticLambda1 = new PeopleScreenKt$$ExternalSyntheticLambda1(i3);
            peopleScreenKt$$ExternalSyntheticLambda1.f$3 = i;
            peopleScreenKt$$ExternalSyntheticLambda1.f$0 = list;
            peopleScreenKt$$ExternalSyntheticLambda1.f$1 = function1;
            peopleScreenKt$$ExternalSyntheticLambda1.f$2 = modifier2;
            peopleScreenKt$$ExternalSyntheticLambda1.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PeopleScreen(com.android.systemui.people.ui.viewmodel.PeopleViewModel r19, kotlin.jvm.functions.Function1 r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.ui.compose.PeopleScreenKt.PeopleScreen(com.android.systemui.people.ui.viewmodel.PeopleViewModel, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void PeopleScreenWithConversations(List list, List list2, Function1 function1, Modifier modifier, Composer composer, int i) {
        List list3;
        Modifier modifier2;
        int i2;
        Function1 function12 = function1;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1843046450);
        int i3 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changedInstance(list2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function12) ? 256 : 128) | 3072;
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1843046450, i3, -1, "com.android.systemui.people.ui.compose.PeopleScreenWithConversations (PeopleScreen.kt:96)");
            }
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(WindowInsetsPadding_androidKt.safeDrawingPadding(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null)), "top_level_with_conversations");
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSysuiResTag);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            float f = PeopleSpacePadding;
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(modifierFillMaxWidth$default, f);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
            Function0 constructor2 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            String strStringResource = StringResources_androidKt.stringResource(R.string.select_conversation_title, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle headlineSmall = materialTheme.getTypography(composerStartRestartGroup, 0).getHeadlineSmall();
            TextAlign.Companion companion4 = TextAlign.Companion;
            TextKt.m1734TextNvy7gAk(strStringResource, null, 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(companion4.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, headlineSmall, composerStartRestartGroup, 0, 0, 130046);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(24.0f)), composerStartRestartGroup, 6);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.select_conversation_text, composerStartRestartGroup, 0), PaddingKt.m466paddingVpY3zN4$default(companion, Dp.m4514constructorimpl(24.0f), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(companion4.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyLarge(), composerStartRestartGroup, 48, 0, 130044);
            composerStartRestartGroup.endNode();
            Modifier modifierM467paddingqDBjuR0 = PaddingKt.m467paddingqDBjuR0(ScrollKt.verticalScroll$default(SysuiTestTagKt.sysuiResTag(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), "scroll_view"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, 14), Dp.m4514constructorimpl(8.0f), Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(8.0f), f);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM467paddingqDBjuR0);
            Function0 constructor3 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, measurePolicyColumnMeasurePolicy3, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            boolean zIsEmpty = list.isEmpty();
            if (zIsEmpty) {
                list3 = list;
                modifier2 = companion;
                composerStartRestartGroup = composerStartRestartGroup;
                i2 = i3;
                composerStartRestartGroup.startReplaceGroup(-279595119);
            } else {
                composerStartRestartGroup.startReplaceGroup(-274567198);
                modifier2 = companion;
                composerStartRestartGroup = composerStartRestartGroup;
                i2 = i3;
                ConversationList(R.string.priority_conversations, list, function12, null, composerStartRestartGroup, ((i3 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 896));
                list3 = list;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (list2.isEmpty()) {
                function12 = function1;
                composerStartRestartGroup.startReplaceGroup(-279595119);
            } else {
                composerStartRestartGroup.startReplaceGroup(-274409904);
                if (zIsEmpty) {
                    composerStartRestartGroup.startReplaceGroup(-279595119);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-274367093);
                    SpacerKt.Spacer(SizeKt.m491height3ABfNKs(modifier2, Dp.m4514constructorimpl(35.0f)), composerStartRestartGroup, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function12 = function1;
                ConversationList(R.string.recent_conversations, list2, function12, null, composerStartRestartGroup, i2 & 1008);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            list3 = list;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleScreenKt$$ExternalSyntheticLambda2 peopleScreenKt$$ExternalSyntheticLambda2 = new PeopleScreenKt$$ExternalSyntheticLambda2();
            peopleScreenKt$$ExternalSyntheticLambda2.f$0 = list3;
            peopleScreenKt$$ExternalSyntheticLambda2.f$1 = list2;
            peopleScreenKt$$ExternalSyntheticLambda2.f$2 = function12;
            peopleScreenKt$$ExternalSyntheticLambda2.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda2);
        }
    }

    /* renamed from: Tile-vz2T9sI, reason: not valid java name */
    public static final void m6167Tilevz2T9sI(PeopleTileViewModel peopleTileViewModel, Function1 function1, float f, float f2, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-821560604);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(peopleTileViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-821560604, i3, -1, "com.android.systemui.people.ui.compose.Tile (PeopleScreen.kt:184)");
            }
            long jM1186getSecondaryContainer0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1186getSecondaryContainer0d7_KjU();
            RoundedCornerShape roundedCornerShapeM638RoundedCornerShapea9UjIt4 = RoundedCornerShapeKt.m638RoundedCornerShapea9UjIt4(f, f, f2, f2);
            PeopleScreenKt$$ExternalSyntheticLambda4 peopleScreenKt$$ExternalSyntheticLambda4 = new PeopleScreenKt$$ExternalSyntheticLambda4();
            peopleScreenKt$$ExternalSyntheticLambda4.f$0 = function1;
            peopleScreenKt$$ExternalSyntheticLambda4.f$1 = peopleTileViewModel;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            modifier2 = companion;
            SurfaceKt.m1638SurfaceT9BRK9s(modifier2, roundedCornerShapeM638RoundedCornerShapea9UjIt4, jM1186getSecondaryContainer0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1982267689, true, peopleScreenKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 12582912, 120);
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
            PeopleScreenKt$$ExternalSyntheticLambda5 peopleScreenKt$$ExternalSyntheticLambda5 = new PeopleScreenKt$$ExternalSyntheticLambda5();
            peopleScreenKt$$ExternalSyntheticLambda5.f$0 = peopleTileViewModel;
            peopleScreenKt$$ExternalSyntheticLambda5.f$1 = function1;
            peopleScreenKt$$ExternalSyntheticLambda5.f$2 = f;
            peopleScreenKt$$ExternalSyntheticLambda5.f$3 = f2;
            peopleScreenKt$$ExternalSyntheticLambda5.f$4 = modifier2;
            peopleScreenKt$$ExternalSyntheticLambda5.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleScreenKt$$ExternalSyntheticLambda5);
        }
    }

    public static final float getPeopleSpacePadding() {
        return PeopleSpacePadding;
    }
}
