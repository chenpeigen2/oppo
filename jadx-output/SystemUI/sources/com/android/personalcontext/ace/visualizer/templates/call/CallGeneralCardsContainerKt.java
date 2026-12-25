package com.android.personalcontext.ace.visualizer.templates.call;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.personalcontext.PersonalContextManager;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIcon;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIconKt;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallGeneralCardsContainerKt {
    private static final String TAG = "CallGeneralCardsContainer";

    public static final void CallGeneralCardContainer(CallVisualizerGeneralCard callVisualizerGeneralCard, boolean z, boolean z2, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(953567226);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(callVisualizerGeneralCard) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(953567226, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallGeneralCardContainer (CallGeneralCardsContainer.kt:114)");
            }
            TrafficShaperQueue trafficShaperQueue = (TrafficShaperQueue) composerStartRestartGroup.consume(VisualizerTemplateKt.getLocalTrafficShaperQueue());
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            InsightEventReporterCompat insightEventReporterCompat = (InsightEventReporterCompat) composerStartRestartGroup.consume(VisualizerTemplateKt.getLocalInsightEventReporter());
            IPublishedContextInsight iPublishedContextInsight = (IPublishedContextInsight) composerStartRestartGroup.consume(VisualizerTemplateKt.getLocalPublishedContextInsight());
            IRenderToken iRenderToken = (IRenderToken) composerStartRestartGroup.consume(VisualizerTemplateKt.getLocalRenderToken());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = (PersonalContextManager) context.getSystemService(PersonalContextManager.class);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            PersonalContextManager personalContextManager = (PersonalContextManager) objRememberedValue;
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(trafficShaperQueue) | composerStartRestartGroup.changedInstance(insightEventReporterCompat) | composerStartRestartGroup.changedInstance(personalContextManager) | composerStartRestartGroup.changedInstance(iPublishedContextInsight) | composerStartRestartGroup.changedInstance(callVisualizerGeneralCard) | composerStartRestartGroup.changedInstance(iRenderToken);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                CallGeneralCardsContainerKt$CallGeneralCardContainer$1$1 callGeneralCardsContainerKt$CallGeneralCardContainer$1$1 = new CallGeneralCardsContainerKt$CallGeneralCardContainer$1$1(trafficShaperQueue, insightEventReporterCompat, personalContextManager, iPublishedContextInsight, callVisualizerGeneralCard, iRenderToken, null);
                composerStartRestartGroup.updateRememberedValue(callGeneralCardsContainerKt$CallGeneralCardContainer$1$1);
                objRememberedValue2 = callGeneralCardsContainerKt$CallGeneralCardContainer$1$1;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue2, composerStartRestartGroup, 6);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState = (MutableState) objRememberedValue3;
            CardColors cardColorsM1128cardColorsro_MJ88 = CardDefaults.INSTANCE.m1128cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1195getSurfaceContainerLowest0d7_KjU(), 0L, 0L, 0L, composerStartRestartGroup, 0, 14);
            CallWidgetConstants callWidgetConstants = CallWidgetConstants.INSTANCE;
            float fM5309getRoundedCornerSizeLargeD9Ej5fM = z ? callWidgetConstants.m5309getRoundedCornerSizeLargeD9Ej5fM() : callWidgetConstants.m5308getRoundedCornerSizeExtraSmallD9Ej5fM();
            CallWidgetConstants callWidgetConstants2 = CallWidgetConstants.INSTANCE;
            float fM5309getRoundedCornerSizeLargeD9Ej5fM2 = z ? callWidgetConstants2.m5309getRoundedCornerSizeLargeD9Ej5fM() : callWidgetConstants2.m5308getRoundedCornerSizeExtraSmallD9Ej5fM();
            CallWidgetConstants callWidgetConstants3 = CallWidgetConstants.INSTANCE;
            float fM5309getRoundedCornerSizeLargeD9Ej5fM3 = z2 ? callWidgetConstants3.m5309getRoundedCornerSizeLargeD9Ej5fM() : callWidgetConstants3.m5308getRoundedCornerSizeExtraSmallD9Ej5fM();
            CallWidgetConstants callWidgetConstants4 = CallWidgetConstants.INSTANCE;
            RoundedCornerShape roundedCornerShapeM638RoundedCornerShapea9UjIt4 = RoundedCornerShapeKt.m638RoundedCornerShapea9UjIt4(fM5309getRoundedCornerSizeLargeD9Ej5fM, fM5309getRoundedCornerSizeLargeD9Ej5fM2, z2 ? callWidgetConstants4.m5309getRoundedCornerSizeLargeD9Ej5fM() : callWidgetConstants4.m5308getRoundedCornerSizeExtraSmallD9Ej5fM(), fM5309getRoundedCornerSizeLargeD9Ej5fM3);
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda1 callGeneralCardsContainerKt$$ExternalSyntheticLambda1 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda1();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda1.f$0 = mutableState;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda1.f$1 = callVisualizerGeneralCard;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            CardKt.Card(null, roundedCornerShapeM638RoundedCornerShapea9UjIt4, cardColorsM1128cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(-309669140, true, callGeneralCardsContainerKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composer2, 196608, 25);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda2 callGeneralCardsContainerKt$$ExternalSyntheticLambda2 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda2();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda2.f$0 = callVisualizerGeneralCard;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda2.f$1 = z;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda2.f$2 = z2;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callGeneralCardsContainerKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void CallGeneralCardText(boolean z, String str, Icon icon, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-876506214);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(str) ? 32 : 16) | (composerStartRestartGroup.changedInstance(icon) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-876506214, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallGeneralCardText (CallGeneralCardsContainer.kt:290)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            SummaryIcon(RowScopeInstance.INSTANCE, z, icon, composerStartRestartGroup, ((i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6 | (i2 & 896));
            Modifier modifierAnimateContentSize$default = AnimationModifierKt.animateContentSize$default(companion, null, 3);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(str, modifierAnimateContentSize$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, z ? 4 : 1, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composer2, (i2 >> 3) & 14, 384, 110584);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda13 callGeneralCardsContainerKt$$ExternalSyntheticLambda13 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda13();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda13.f$0 = z;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda13.f$1 = str;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda13.f$2 = icon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callGeneralCardsContainerKt$$ExternalSyntheticLambda13);
        }
    }

    public static final void CallGeneralCardsContainer(List<CallVisualizerGeneralCard> list, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-957298257);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-957298257, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallGeneralCardsContainer (CallGeneralCardsContainer.kt:90)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(2.0f));
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composerStartRestartGroup.startReplaceGroup(329884180);
            int i3 = 0;
            for (CallVisualizerGeneralCard callVisualizerGeneralCard : list) {
                int i4 = i3 + 1;
                boolean z = i3 == 0;
                boolean z2 = i3 == list.size() - 1;
                composerStartRestartGroup.startMovableGroup(329888448, callVisualizerGeneralCard.getListUuid());
                CallGeneralCardContainer(callVisualizerGeneralCard, z, z2, composerStartRestartGroup, 0);
                composerStartRestartGroup.endMovableGroup();
                i3 = i4;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda0 callGeneralCardsContainerKt$$ExternalSyntheticLambda0 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda0();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda0.f$0 = list;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callGeneralCardsContainerKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void ExpandIcon(boolean z, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1520341498);
        int i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1520341498, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.ExpandIcon (CallGeneralCardsContainer.kt:381)");
            }
            IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.gs_keyboard_arrow_down_vd_theme_24, composerStartRestartGroup, 0), (String) null, RotateKt.rotate(SizeKt.m504size3ABfNKs(Modifier.Companion, CallWidgetConstants.INSTANCE.m5305getIconSizeLargeD9Ej5fM()), ((Number) AnimateAsStateKt.animateFloatAsState(z ? 180.0f : 0.0f, null, 0.0f, null, null, composerStartRestartGroup, 0, 30).getValue()).floatValue()), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1173getOnSurfaceVariant0d7_KjU(), composerStartRestartGroup, 56, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda12 callGeneralCardsContainerKt$$ExternalSyntheticLambda12 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda12();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda12.f$0 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callGeneralCardsContainerKt$$ExternalSyntheticLambda12);
        }
    }

    public static final void SourceIcon(RemoteAction remoteAction, Composer composer, int i) {
        Bitmap bitmap$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1305919847);
        int i2 = (composerStartRestartGroup.changedInstance(remoteAction) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1305919847, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.SourceIcon (CallGeneralCardsContainer.kt:363)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed(remoteAction.getIcon());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Drawable drawableLoadDrawable = remoteAction.getIcon().loadDrawable(context);
                objRememberedValue = (drawableLoadDrawable == null || (bitmap$default = DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, 7)) == null) ? null : TintableIconKt.asTintableIcon(bitmap$default, false);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TintableIcon tintableIcon = (TintableIcon) objRememberedValue;
            if (tintableIcon != null) {
                composerStartRestartGroup.startReplaceGroup(-844092464);
                TintableIconKt.m5338IconOrImagecf5BqRc(tintableIcon, SizeKt.m504size3ABfNKs(Modifier.Companion, CallWidgetConstants.INSTANCE.m5305getIconSizeLargeD9Ej5fM()), 0L, null, composerStartRestartGroup, 48, 12);
            } else {
                composerStartRestartGroup.startReplaceGroup(-860231095);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda8 callGeneralCardsContainerKt$$ExternalSyntheticLambda8 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda8();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda8.f$0 = remoteAction;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callGeneralCardsContainerKt$$ExternalSyntheticLambda8);
        }
    }

    public static final void SummaryIcon(RowScope rowScope, boolean z, Icon icon, Composer composer, int i) {
        Drawable drawableLoadDrawable;
        Bitmap bitmap$default;
        float f;
        Composer composerStartRestartGroup = composer.startRestartGroup(1802947343);
        int i2 = (composerStartRestartGroup.changedInstance(icon) ? 256 : 128) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 129) != 128, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1802947343, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.SummaryIcon (CallGeneralCardsContainer.kt:311)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle bodyMedium = materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium();
            long jM4236getFontSizeXSAIIZE = bodyMedium.m4236getFontSizeXSAIIZE();
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            float fM4514constructorimpl = Dp.m4514constructorimpl(Math.max(Dp.m4514constructorimpl(Math.min(density.mo235toDpu2uoSUM(density.mo238toPxR2X_6o(jM4236getFontSizeXSAIIZE)), Dp.m4514constructorimpl(32.0f))), Dp.m4514constructorimpl(14.0f)));
            long jM4244getLineHeightXSAIIZE = bodyMedium.m4244getLineHeightXSAIIZE();
            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            float fM4585getValueimpl = (TextUnit.m4585getValueimpl(jM4244getLineHeightXSAIIZE) - TextUnit.m4585getValueimpl(density2.mo242toSpkPz2Gy4(density2.mo239toPx0680j_4(fM4514constructorimpl)))) / 2.0f;
            if (fM4585getValueimpl < 0.0f) {
                fM4585getValueimpl = 0.0f;
            }
            long sp = TextUnitKt.getSp((int) fM4585getValueimpl);
            Density density3 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            float fMo235toDpu2uoSUM = density3.mo235toDpu2uoSUM(density3.mo238toPxR2X_6o(sp));
            float f2 = ((Dp) RangesKt___RangesKt.coerceAtLeast(Dp.m4512boximpl(Dp.m4514constructorimpl(Dp.m4514constructorimpl(CallWidgetConstants.INSTANCE.m5305getIconSizeLargeD9Ej5fM() - fM4514constructorimpl) / 2.0f)), Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f)))).value;
            float f3 = ((Dp) RangesKt___RangesKt.coerceAtLeast(Dp.m4512boximpl(Dp.m4514constructorimpl(Dp.m4514constructorimpl(Dp.m4514constructorimpl(40.0f) - fM4514constructorimpl) - f2)), Dp.m4512boximpl(Dp.m4514constructorimpl(8.0f)))).value;
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed(icon);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = (icon == null || (drawableLoadDrawable = icon.loadDrawable(context)) == null || (bitmap$default = DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, 7)) == null) ? null : TintableIconKt.asTintableIcon(bitmap$default, true);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TintableIcon tintableIcon = (TintableIcon) objRememberedValue;
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(PaddingKt.m468paddingqDBjuR0$default(companion, f2, fMo235toDpu2uoSUM, 0.0f, 0.0f, 12, null), fM4514constructorimpl);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM504size3ABfNKs);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (tintableIcon == null) {
                composerStartRestartGroup.startReplaceGroup(-1400712880);
                composerStartRestartGroup.endReplaceGroup();
                f = f3;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1400712879);
                Modifier modifierM504size3ABfNKs2 = SizeKt.m504size3ABfNKs(companion, fM4514constructorimpl);
                long jM1172getOnSurface0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU();
                f = f3;
                TintableIconKt.m5338IconOrImagecf5BqRc(tintableIcon, modifierM504size3ABfNKs2, jM1172getOnSurface0d7_KjU, null, composerStartRestartGroup, 0, 8);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, f), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda14 callGeneralCardsContainerKt$$ExternalSyntheticLambda14 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda14();
            callGeneralCardsContainerKt$$ExternalSyntheticLambda14.f$0 = rowScope;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda14.f$1 = z;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda14.f$2 = icon;
            callGeneralCardsContainerKt$$ExternalSyntheticLambda14.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callGeneralCardsContainerKt$$ExternalSyntheticLambda14);
        }
    }
}
