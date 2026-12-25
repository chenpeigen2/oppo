package com.android.systemui.headline.ui.compose;

import android.content.res.Configuration;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.compose.TextExtKt;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemContent;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import com.android.systemui.statusbar.chips.ui.compose.NeverDecreaseWidthElementKt;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerStateKt;
import com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingStateKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HeadlineImplKt {
    public static final float DotIndicatorOffset;
    public static final float DotIndicatorSize;
    public static final float GoneSceneSize;
    public static final float HeadlineHeight = Dp.m4514constructorimpl(36.0f);

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(8.0f);
        DotIndicatorSize = fM4514constructorimpl;
        DotIndicatorOffset = Dp.m4514constructorimpl(fM4514constructorimpl * 1.5f);
        GoneSceneSize = Dp.m4514constructorimpl(30.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DotIndicator(com.android.compose.animation.scene.ContentScope r21, com.android.systemui.headline.ui.viewmodel.HeadlineItem r22, kotlin.jvm.functions.Function1 r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.headline.ui.compose.HeadlineImplKt.DotIndicator(com.android.compose.animation.scene.ContentScope, com.android.systemui.headline.ui.viewmodel.HeadlineItem, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void GoneScene(com.android.compose.animation.scene.ContentScope r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.headline.ui.compose.HeadlineImplKt.GoneScene(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void Headline(HeadlineViewModel headlineViewModel, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1738885330);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(headlineViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1738885330, i3, -1, "com.android.systemui.headline.ui.compose.Headline (HeadlineImpl.kt:98)");
            }
            ProvidedValue[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(Color.Companion.m3029getWhite0d7_KjU())), TextKt.getLocalTextStyle().provides(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelMedium())};
            HeadlineImplKt$$ExternalSyntheticLambda0 headlineImplKt$$ExternalSyntheticLambda0 = new HeadlineImplKt$$ExternalSyntheticLambda0(i5);
            headlineImplKt$$ExternalSyntheticLambda0.f$0 = headlineViewModel;
            headlineImplKt$$ExternalSyntheticLambda0.f$1 = modifier;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(1199426578, true, headlineImplKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HeadlineImplKt$$ExternalSyntheticLambda1 headlineImplKt$$ExternalSyntheticLambda1 = new HeadlineImplKt$$ExternalSyntheticLambda1();
            headlineImplKt$$ExternalSyntheticLambda1.f$0 = headlineViewModel;
            headlineImplKt$$ExternalSyntheticLambda1.f$1 = modifier;
            headlineImplKt$$ExternalSyntheticLambda1.f$2 = i;
            headlineImplKt$$ExternalSyntheticLambda1.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(headlineImplKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HeadlineItemContents(com.android.compose.animation.scene.ContentScope r21, com.android.compose.animation.scene.ElementKey r22, java.util.List r23, kotlin.jvm.functions.Function1 r24, androidx.compose.ui.Modifier r25, boolean r26, androidx.compose.runtime.Composer r27, int r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.headline.ui.compose.HeadlineImplKt.HeadlineItemContents(com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.ElementKey, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HeadlineItemScene(com.android.compose.animation.scene.ContentScope r25, com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl r26, com.android.systemui.headline.ui.viewmodel.HeadlineItem r27, com.android.systemui.headline.ui.viewmodel.HeadlineItem r28, kotlin.jvm.functions.Function1 r29, kotlin.jvm.functions.Function1 r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.headline.ui.compose.HeadlineImplKt.HeadlineItemScene(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl, com.android.systemui.headline.ui.viewmodel.HeadlineItem, com.android.systemui.headline.ui.viewmodel.HeadlineItem, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void HeadlinePill(int i, Composer composer, Modifier modifier, Function2 function2, Function2 function22) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1231015707);
        int i2 = i | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1231015707, i2, -1, "com.android.systemui.headline.ui.compose.HeadlinePill (HeadlineImpl.kt:269)");
            }
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function2[]{function2, function22});
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = HeadlineImplKt$HeadlinePill$1$1.INSTANCE;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) objRememberedValue;
            Function2 function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listListOf);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2CombineAsVirtualLayouts, composerStartRestartGroup, 0)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HeadlineImplKt$$ExternalSyntheticLambda6 headlineImplKt$$ExternalSyntheticLambda6 = new HeadlineImplKt$$ExternalSyntheticLambda6(2);
            headlineImplKt$$ExternalSyntheticLambda6.f$0 = function2;
            headlineImplKt$$ExternalSyntheticLambda6.f$1 = function22;
            headlineImplKt$$ExternalSyntheticLambda6.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(headlineImplKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StatusBarIcon(androidx.compose.ui.Modifier r8, kotlin.jvm.functions.Function0 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = -1006117076(0xffffffffc407df2c, float:-543.48706)
            androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
            r10 = r11 | 6
            boolean r11 = r4.changedInstance(r9)
            r1 = 32
            if (r11 == 0) goto L13
            r11 = r1
            goto L15
        L13:
            r11 = 16
        L15:
            r10 = r10 | r11
            r11 = r10 & 19
            r2 = 18
            r3 = 0
            r7 = 1
            if (r11 == r2) goto L20
            r11 = r7
            goto L21
        L20:
            r11 = r3
        L21:
            r2 = r10 & 1
            boolean r11 = r4.shouldExecute(r11, r2)
            if (r11 == 0) goto L7f
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L37
            r8 = -1
            java.lang.String r11 = "com.android.systemui.headline.ui.compose.StatusBarIcon (HeadlineImpl.kt:405)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r8, r11)
        L37:
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r8 = r4.consume(r8)
            android.content.Context r8 = (android.content.Context) r8
            boolean r11 = r4.changedInstance(r8)
            r10 = r10 & 112(0x70, float:1.57E-43)
            if (r10 != r1) goto L4a
            r3 = r7
        L4a:
            r10 = r11 | r3
            java.lang.Object r11 = r4.rememberedValue()
            if (r10 != 0) goto L5a
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L6a
        L5a:
            com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda3 r11 = new com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda3
            r10 = 2
            r11.<init>(r10)
            r11.f$0 = r8
            r11.f$1 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r11)
        L6a:
            r1 = r11
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5 = 48
            r6 = 4
            r3 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L7d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7d:
            r8 = r2
            goto L82
        L7f:
            r4.skipToGroupEnd()
        L82:
            androidx.compose.runtime.ScopeUpdateScope r10 = r4.endRestartGroup()
            if (r10 == 0) goto L97
            com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda0 r11 = new com.android.systemui.headline.ui.compose.HeadlineImplKt$$ExternalSyntheticLambda0
            r11.<init>(r7)
            r11.f$1 = r8
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.headline.ui.compose.HeadlineImplKt.StatusBarIcon(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TextBasedHeadlineItem(HeadlineItemContent.TextBasedContent textBasedContent, boolean z, boolean z2, boolean z3, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Modifier.Companion companion;
        Modifier modifierM468paddingqDBjuR0$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(1840591768);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(textBasedContent) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            Modifier.Companion companion2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1840591768, i3, -1, "com.android.systemui.headline.ui.compose.TextBasedHeadlineItem (HeadlineImpl.kt:347)");
            }
            if (z && !z3) {
                modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion2, 0.0f, 0.0f, Dp.m4514constructorimpl(4.0f), 0.0f, 11, null);
                companion = companion2;
            } else if (z || z2) {
                companion = companion2;
                modifierM468paddingqDBjuR0$default = companion;
            } else {
                companion = companion2;
                modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion2, Dp.m4514constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 14, null);
            }
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            Locale locale = ((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).getLocales().get(0);
            if (textBasedContent instanceof HeadlineItemContent.TextBasedContent.TextItem) {
                composerStartRestartGroup.startReplaceGroup(-777422690);
                String strLoad = TextExtKt.load(((HeadlineItemContent.TextBasedContent.TextItem) textBasedContent).getText(), composerStartRestartGroup, 0);
                if (strLoad == null) {
                    composerStartRestartGroup.startReplaceGroup(-777389366);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-777389365);
                    TextKt.m1734TextNvy7gAk(strLoad, modifierM468paddingqDBjuR0$default, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, 0, 24960, 241660);
                    composerStartRestartGroup = composerStartRestartGroup;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                Modifier modifier3 = modifierM468paddingqDBjuR0$default;
                if (textBasedContent instanceof HeadlineItemContent.TextBasedContent.ShortTimeDelta) {
                    composerStartRestartGroup.startReplaceGroup(-777080202);
                    HeadlineItemContent.TextBasedContent.ShortTimeDelta shortTimeDelta = (HeadlineItemContent.TextBasedContent.ShortTimeDelta) textBasedContent;
                    Pair<Integer, Long> timeRemainingData = TimeRemainingStateKt.rememberTimeRemainingState(shortTimeDelta.getTime(), shortTimeDelta.getTimeSource(), composerStartRestartGroup, 0).getTimeRemainingData();
                    if (timeRemainingData == null) {
                        composerStartRestartGroup.startReplaceGroup(-776833536);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-776833535);
                        String timeRemainingData2 = TimeRemainingStateKt.formatTimeRemainingData(timeRemainingData, composerStartRestartGroup, 0);
                        TextKt.m1734TextNvy7gAk(timeRemainingData2, NeverDecreaseWidthElementKt.neverDecreaseWidth(modifier3, density, locale, timeRemainingData2.length()), 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, 0, 24960, 241660);
                        composerStartRestartGroup = composerStartRestartGroup;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (!(textBasedContent instanceof HeadlineItemContent.TextBasedContent.TimerItem)) {
                        throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -717815875);
                    }
                    composerStartRestartGroup.startReplaceGroup(-776427559);
                    HeadlineItemContent.TextBasedContent.TimerItem timerItem = (HeadlineItemContent.TextBasedContent.TimerItem) textBasedContent;
                    String currentTimeText = ChronometerStateKt.rememberChronometerState(timerItem.getTimer().getValue(), ChronometerStateKt.toFormatter(timerItem.getTimer().getFormat()), timerItem.getTimer().getTimeSource(), composerStartRestartGroup, 0, 0).getCurrentTimeText();
                    if (currentTimeText == null) {
                        composerStartRestartGroup.startReplaceGroup(-776127077);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-776127076);
                        TextKt.m1734TextNvy7gAk(currentTimeText, NeverDecreaseWidthElementKt.neverDecreaseWidth(modifier3, density, locale, currentTimeText.length()), 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, 0, 24960, 241660);
                        composerStartRestartGroup = composerStartRestartGroup;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HeadlineImplKt$$ExternalSyntheticLambda18 headlineImplKt$$ExternalSyntheticLambda18 = new HeadlineImplKt$$ExternalSyntheticLambda18();
            headlineImplKt$$ExternalSyntheticLambda18.f$0 = textBasedContent;
            headlineImplKt$$ExternalSyntheticLambda18.f$1 = z;
            headlineImplKt$$ExternalSyntheticLambda18.f$2 = z2;
            headlineImplKt$$ExternalSyntheticLambda18.f$3 = z3;
            headlineImplKt$$ExternalSyntheticLambda18.f$4 = modifier2;
            headlineImplKt$$ExternalSyntheticLambda18.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(headlineImplKt$$ExternalSyntheticLambda18);
        }
    }
}
