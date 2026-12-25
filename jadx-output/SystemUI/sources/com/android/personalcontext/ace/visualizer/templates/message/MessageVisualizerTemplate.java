package com.android.personalcontext.ace.visualizer.templates.message;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.hint.MessagesHint;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.visualizer.compat.FlexFontCompat;
import com.android.personalcontext.ace.visualizer.templates.VisualizerTemplate;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIcon;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIconKt;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$provideFlexFontCompat$1;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MessageVisualizerTemplate implements VisualizerTemplate {
    public static final Companion Companion = new Companion();
    public static final String TAG = "MessageVisualizerTemplate";
    private final FlexFontCompat flexFontCompat;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MessageVisualizerTemplate(FlexFontCompat flexFontCompat) {
        this.flexFontCompat = flexFontCompat;
    }

    public static Bitmap toBitmap(Icon icon, Context context) {
        try {
            Drawable drawableLoadDrawable = icon.loadDrawable(context);
            if (drawableLoadDrawable != null) {
                return DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, 7);
            }
            return null;
        } catch (Exception e) {
            Log.w(TAG, "[MessagesEmbedded] Failed to load icon to bitmap", e);
            return null;
        }
    }

    public final void MainTheme(Function2 function2, Composer composer, int i) {
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(375231999);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(375231999, i, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MainTheme (MessageVisualizerTemplate.kt:352)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            function22 = function2;
            MaterialThemeKt.MaterialTheme(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? DynamicTonalPaletteKt.dynamicDarkColorScheme(context) : DynamicTonalPaletteKt.dynamicLightColorScheme(context), null, new Typography(), function22, composerStartRestartGroup, 3456, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MessageVisualizerTemplate$$ExternalSyntheticLambda0 messageVisualizerTemplate$$ExternalSyntheticLambda0 = new MessageVisualizerTemplate$$ExternalSyntheticLambda0(4);
            messageVisualizerTemplate$$ExternalSyntheticLambda0.f$0 = this;
            messageVisualizerTemplate$$ExternalSyntheticLambda0.f$1 = function22;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(messageVisualizerTemplate$$ExternalSyntheticLambda0);
        }
    }

    public final void MergedChipsRow(MessageTemplateData messageTemplateData, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-483010774);
        int i2 = (composerStartRestartGroup.changedInstance(messageTemplateData) ? 4 : 2) | i | (composerStartRestartGroup.changed(this) ? 32 : 16);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-483010774, i2, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MergedChipsRow (MessageVisualizerTemplate.kt:103)");
            }
            ExifInterface$$ExternalSyntheticOutline1.m(messageTemplateData.getMessageChipList().size(), "[MessagesEmbedded] MergedChipsRow chip count: ", TAG);
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(SizeKt.wrapContentWidth$default(PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m4514constructorimpl(4.0f), 1, null), null, false, 3, null), Dp.m4514constructorimpl(48.0f), 0.0f, 2, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            float fM4514constructorimpl = Dp.m4514constructorimpl(8.0f);
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.m385spacedByD5KLDUw(fM4514constructorimpl, companion.getEnd()), companion.getBottom(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM493heightInVpY3zN4$default);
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
            CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.0f, 0.0f, 0.0f, 1.0f);
            if (messageTemplateData.getMessageChipList().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-1129245476);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1123581528);
                List<MessageChip> messageChipList = messageTemplateData.getMessageChipList();
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Object obj = objRememberedValue;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MessageVisualizerTemplate$$ExternalSyntheticLambda18 messageVisualizerTemplate$$ExternalSyntheticLambda18 = new MessageVisualizerTemplate$$ExternalSyntheticLambda18(i3);
                    messageVisualizerTemplate$$ExternalSyntheticLambda18.f$0 = cubicBezierEasing;
                    VarHandle.storeStoreFence();
                    composerStartRestartGroup.updateRememberedValue(messageVisualizerTemplate$$ExternalSyntheticLambda18);
                    obj = messageVisualizerTemplate$$ExternalSyntheticLambda18;
                }
                MessageVisualizerTemplate$$ExternalSyntheticLambda19 messageVisualizerTemplate$$ExternalSyntheticLambda19 = new MessageVisualizerTemplate$$ExternalSyntheticLambda19();
                messageVisualizerTemplate$$ExternalSyntheticLambda19.f$0 = this;
                VarHandle.storeStoreFence();
                MessageAnimatedListItemVisibilityKt.MessageAnimatedListItemVisibility(messageChipList, (Function1) obj, null, null, ComposableLambdaKt.rememberComposableLambda(1865360944, true, messageVisualizerTemplate$$ExternalSyntheticLambda19, composerStartRestartGroup, 54), composerStartRestartGroup, 24624, 12);
            }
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
            MessageVisualizerTemplate$$ExternalSyntheticLambda0 messageVisualizerTemplate$$ExternalSyntheticLambda0 = new MessageVisualizerTemplate$$ExternalSyntheticLambda0(3);
            messageVisualizerTemplate$$ExternalSyntheticLambda0.f$0 = this;
            messageVisualizerTemplate$$ExternalSyntheticLambda0.f$1 = messageTemplateData;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(messageVisualizerTemplate$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MessageClientActionChip(com.android.personalcontext.ace.visualizer.templates.message.ClientActionChip r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageClientActionChip(com.android.personalcontext.ace.visualizer.templates.message.ClientActionChip, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MessageOutlinedButton(kotlin.jvm.functions.Function0 r29, android.service.personalcontext.insight.ContextInsight r30, kotlin.jvm.functions.Function2 r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageOutlinedButton(kotlin.jvm.functions.Function0, android.service.personalcontext.insight.ContextInsight, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MessageRemoteActionChip(com.android.personalcontext.ace.visualizer.templates.message.RemoteActionChip r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r8 = this;
            r0 = -640235639(0xffffffffd9d6c789, float:-7.5568795E15)
            androidx.compose.runtime.Composer r5 = r10.startRestartGroup(r0)
            r10 = r11 & 6
            if (r10 != 0) goto L16
            boolean r10 = r5.changedInstance(r9)
            if (r10 == 0) goto L13
            r10 = 4
            goto L14
        L13:
            r10 = 2
        L14:
            r10 = r10 | r11
            goto L17
        L16:
            r10 = r11
        L17:
            r1 = r11 & 48
            if (r1 != 0) goto L30
            r1 = r11 & 64
            if (r1 != 0) goto L24
            boolean r1 = r5.changed(r8)
            goto L28
        L24:
            boolean r1 = r5.changedInstance(r8)
        L28:
            if (r1 == 0) goto L2d
            r1 = 32
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r10 = r10 | r1
        L30:
            r1 = r10 & 19
            r2 = 18
            r7 = 0
            r3 = 1
            if (r1 == r2) goto L3a
            r1 = r3
            goto L3b
        L3a:
            r1 = r7
        L3b:
            r2 = r10 & 1
            boolean r1 = r5.shouldExecute(r1, r2)
            if (r1 == 0) goto Lc8
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4f
            r1 = -1
            java.lang.String r2 = "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageRemoteActionChip (MessageVisualizerTemplate.kt:141)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
        L4f:
            java.lang.String r0 = r9.getTitle()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[MessagesEmbedded] MessageRemoteActionChip: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MessageVisualizerTemplate"
            android.util.Log.d(r1, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r0 = r5.consume(r0)
            android.content.Context r0 = (android.content.Context) r0
            boolean r1 = r5.changedInstance(r9)
            boolean r2 = r5.changedInstance(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r5.rememberedValue()
            if (r1 != 0) goto L87
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L96
        L87:
            com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda1 r2 = new com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda1
            r2.<init>(r7)
            r2.f$0 = r9
            r2.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r2)
        L96:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r1 = r3
            android.service.personalcontext.insight.ContextInsight r3 = r9.getInsight()
            com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda2 r4 = new com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda2
            r4.<init>(r7)
            r4.f$0 = r8
            r4.f$1 = r9
            r4.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 54
            r6 = 1635972507(0x6182f59b, float:3.019718E20)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r1, r4, r5, r0)
            int r10 = r10 << 6
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r6 = r10 | 384(0x180, float:5.38E-43)
            r1 = r8
            r1.MessageOutlinedButton(r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lcc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lcc
        Lc8:
            r1 = r8
            r5.skipToGroupEnd()
        Lcc:
            androidx.compose.runtime.ScopeUpdateScope r8 = r5.endRestartGroup()
            if (r8 == 0) goto Le3
            com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda3 r10 = new com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda3
            r10.<init>(r7)
            r10.f$0 = r1
            r10.f$1 = r9
            r10.f$2 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r10)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageRemoteActionChip(com.android.personalcontext.ace.visualizer.templates.message.RemoteActionChip, androidx.compose.runtime.Composer, int):void");
    }

    public final void MessageRowContent(String str, String str2, String str3, TintableIcon tintableIcon, Composer composer, int i, int i2) {
        String str4;
        int i3;
        int i4;
        Composer composer2;
        TintableIcon tintableIcon2;
        String str5;
        Modifier modifierClearAndSetSemantics;
        ComposeUiNode.Companion companion;
        int i5;
        int i6;
        String str6 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(1100629107);
        int i7 = i | (composerStartRestartGroup.changed(str6) ? 4 : 2);
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 = i7 | 48;
            str4 = str2;
        } else {
            str4 = str2;
            i3 = i7 | (composerStartRestartGroup.changed(str4) ? 32 : 16);
        }
        int i9 = i3 | (composerStartRestartGroup.changed(str3) ? 256 : 128) | (composerStartRestartGroup.changedInstance(tintableIcon) ? 2048 : 1024) | (composerStartRestartGroup.changed(this) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        int i10 = 1;
        if (composerStartRestartGroup.shouldExecute((i9 & 9363) != 9362, i9 & 1)) {
            String str7 = i8 != 0 ? null : str4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1100629107, i9, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageRowContent (MessageVisualizerTemplate.kt:263)");
            }
            Modifier.Companion companion2 = Modifier.Companion;
            if (str3 != null) {
                MessageVisualizerTemplate$$ExternalSyntheticLambda18 messageVisualizerTemplate$$ExternalSyntheticLambda18 = new MessageVisualizerTemplate$$ExternalSyntheticLambda18(i10);
                messageVisualizerTemplate$$ExternalSyntheticLambda18.f$0 = str3;
                VarHandle.storeStoreFence();
                modifierClearAndSetSemantics = SemanticsModifierKt.clearAndSetSemantics(companion2, messageVisualizerTemplate$$ExternalSyntheticLambda18);
            } else {
                modifierClearAndSetSemantics = companion2;
            }
            MessageConstants messageConstants = MessageConstants.INSTANCE;
            Modifier modifierM465paddingVpY3zN4 = PaddingKt.m465paddingVpY3zN4(modifierClearAndSetSemantics, messageConstants.m5316getButtonHorizontalPaddingD9Ej5fM(), messageConstants.m5317getButtonVerticalPaddingD9Ej5fM());
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = arrangement.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f));
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, companion3.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM465paddingVpY3zN4);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (tintableIcon == null) {
                composerStartRestartGroup.startReplaceGroup(1099764690);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                companion = companion4;
                i5 = i9;
                i6 = 0;
            } else {
                composerStartRestartGroup.startReplaceGroup(1099764691);
                Modifier modifierAlign = rowScopeInstance.align(SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(18.0f)), companion3.getCenterVertically());
                long jM1180getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU();
                int i11 = (i9 >> 9) & 14;
                composer2 = composerStartRestartGroup;
                companion = companion4;
                i5 = i9;
                i6 = 0;
                TintableIconKt.m5338IconOrImagecf5BqRc(tintableIcon, modifierAlign, jM1180getPrimary0d7_KjU, null, composer2, i11, 8);
                composer2.endReplaceGroup();
            }
            if (str7 == null || str7.length() == 0) {
                str5 = str7;
                composer2.startReplaceGroup(1100072738);
                str6 = str;
                tintableIcon2 = tintableIcon;
                i4 = i2;
                SuggestionText(str6, 2, rowScopeInstance.align(companion2, companion3.getCenterVertically()), composer2, (i5 & 14) | 48 | ((i5 >> 3) & 7168), 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1100292249);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composer2, i6);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i6));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
                Function0 constructor2 = companion.getConstructor();
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer2);
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                int i12 = i5 >> 3;
                int i13 = i6;
                SuggestionText(str6, 1, null, composer2, (i5 & 14) | 48 | (i12 & 7168), 4);
                FlexFontCompat flexFontCompat = this.flexFontCompat;
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int i14 = i12 & 14;
                Composer composer3 = composer2;
                str5 = str7;
                TextKt.m1734TextNvy7gAk(str5, null, materialTheme.getColorScheme(composer2, i13).m1173getOnSurfaceVariant0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 1, 0, null, ((PersonalContextModuleCompat$Companion$provideFlexFontCompat$1) flexFontCompat).flexFont(materialTheme.getTypography(composer2, i13).getBodyMedium(), COUINumericKeyboard.FONT_VARIATION_DEFAULT, 0.0f, 100.0f, 0, 0.0f), composer3, i14, 24960, 110586);
                composer2 = composer3;
                composer2.endNode();
                composer2.endReplaceGroup();
                str6 = str;
                tintableIcon2 = tintableIcon;
                i4 = i2;
            }
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i4 = i2;
            composer2 = composerStartRestartGroup;
            tintableIcon2 = tintableIcon;
            composer2.skipToGroupEnd();
            str5 = str4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MessageVisualizerTemplate$$ExternalSyntheticLambda12 messageVisualizerTemplate$$ExternalSyntheticLambda12 = new MessageVisualizerTemplate$$ExternalSyntheticLambda12();
            messageVisualizerTemplate$$ExternalSyntheticLambda12.f$0 = this;
            messageVisualizerTemplate$$ExternalSyntheticLambda12.f$1 = str6;
            messageVisualizerTemplate$$ExternalSyntheticLambda12.f$2 = str5;
            messageVisualizerTemplate$$ExternalSyntheticLambda12.f$3 = str3;
            messageVisualizerTemplate$$ExternalSyntheticLambda12.f$4 = tintableIcon2;
            messageVisualizerTemplate$$ExternalSyntheticLambda12.f$6 = i4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(messageVisualizerTemplate$$ExternalSyntheticLambda12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MessageSuggestionChip$frameworks__libs__systemui__ace__src__com__android__personalcontext__ace__visualizer__android_common__personalcontext_ace_visualizer(com.android.personalcontext.ace.visualizer.templates.message.SuggestionChip r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r8 = this;
            r0 = -1322617335(0xffffffffb12a7609, float:-2.480535E-9)
            androidx.compose.runtime.Composer r5 = r10.startRestartGroup(r0)
            r10 = r11 & 6
            if (r10 != 0) goto L16
            boolean r10 = r5.changedInstance(r9)
            if (r10 == 0) goto L13
            r10 = 4
            goto L14
        L13:
            r10 = 2
        L14:
            r10 = r10 | r11
            goto L17
        L16:
            r10 = r11
        L17:
            r1 = r11 & 48
            if (r1 != 0) goto L30
            r1 = r11 & 64
            if (r1 != 0) goto L24
            boolean r1 = r5.changed(r8)
            goto L28
        L24:
            boolean r1 = r5.changedInstance(r8)
        L28:
            if (r1 == 0) goto L2d
            r1 = 32
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r10 = r10 | r1
        L30:
            r1 = r10 & 19
            r2 = 18
            r7 = 1
            if (r1 == r2) goto L39
            r1 = r7
            goto L3a
        L39:
            r1 = 0
        L3a:
            r2 = r10 & 1
            boolean r1 = r5.shouldExecute(r1, r2)
            if (r1 == 0) goto Ld1
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4e
            r1 = -1
            java.lang.String r2 = "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageSuggestionChip (MessageVisualizerTemplate.kt:180)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
        L4e:
            java.lang.String r0 = r9.getTitle()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[MessagesEmbedded] MessageSuggestionChip: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MessageVisualizerTemplate"
            android.util.Log.d(r1, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r0 = r5.consume(r0)
            android.content.Context r0 = (android.content.Context) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt.getLocalInsightSurfaceClientInfo()
            java.lang.Object r1 = r5.consume(r1)
            com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo r1 = (com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo) r1
            boolean r2 = r5.changedInstance(r1)
            boolean r3 = r5.changedInstance(r9)
            r2 = r2 | r3
            java.lang.Object r3 = r5.rememberedValue()
            if (r2 != 0) goto L90
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L9f
        L90:
            com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda1 r3 = new com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda1
            r3.<init>(r7)
            r3.f$0 = r1
            r3.f$1 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r3)
        L9f:
            r2 = r3
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            android.service.personalcontext.insight.ContextInsight r3 = r9.getInsight()
            com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda2 r1 = new com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda2
            r1.<init>(r7)
            r1.f$0 = r8
            r1.f$1 = r9
            r1.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 54
            r4 = 1781824795(0x6a347d1b, float:5.454936E25)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r7, r1, r5, r0)
            int r10 = r10 << 6
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r6 = r10 | 384(0x180, float:5.38E-43)
            r1 = r8
            r1.MessageOutlinedButton(r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Ld5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ld5
        Ld1:
            r1 = r8
            r5.skipToGroupEnd()
        Ld5:
            androidx.compose.runtime.ScopeUpdateScope r8 = r5.endRestartGroup()
            if (r8 == 0) goto Lec
            com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda3 r10 = new com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate$$ExternalSyntheticLambda3
            r10.<init>(r7)
            r10.f$0 = r1
            r10.f$1 = r9
            r10.f$2 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r10)
        Lec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageSuggestionChip$frameworks__libs__systemui__ace__src__com__android__personalcontext__ace__visualizer__android_common__personalcontext_ace_visualizer(com.android.personalcontext.ace.visualizer.templates.message.SuggestionChip, androidx.compose.runtime.Composer, int):void");
    }

    public final void MessageTemplate(MessageTemplateData messageTemplateData, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1027416880);
        int i2 = i | (composerStartRestartGroup.changedInstance(messageTemplateData) ? 4 : 2) | (composerStartRestartGroup.changed(this) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1027416880, i2, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageTemplate (MessageVisualizerTemplate.kt:96)");
            }
            MessageVisualizerTemplate$$ExternalSyntheticLambda0 messageVisualizerTemplate$$ExternalSyntheticLambda0 = new MessageVisualizerTemplate$$ExternalSyntheticLambda0(1);
            messageVisualizerTemplate$$ExternalSyntheticLambda0.f$0 = this;
            messageVisualizerTemplate$$ExternalSyntheticLambda0.f$1 = messageTemplateData;
            VarHandle.storeStoreFence();
            MainTheme(ComposableLambdaKt.rememberComposableLambda(-78646123, true, messageVisualizerTemplate$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MessageVisualizerTemplate$$ExternalSyntheticLambda0 messageVisualizerTemplate$$ExternalSyntheticLambda02 = new MessageVisualizerTemplate$$ExternalSyntheticLambda0(2);
            messageVisualizerTemplate$$ExternalSyntheticLambda02.f$0 = this;
            messageVisualizerTemplate$$ExternalSyntheticLambda02.f$1 = messageTemplateData;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(messageVisualizerTemplate$$ExternalSyntheticLambda02);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SuggestionText(java.lang.String r28, int r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.SuggestionText(java.lang.String, int, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public final FlexFontCompat getFlexFontCompat() {
        return this.flexFontCompat;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.VisualizerTemplate
    public Function2 handleInsight(IPublishedContextInsight iPublishedContextInsight) {
        MessagesHint messagesHint;
        Log.d(TAG, "[MessagesEmbedded] handleInsight");
        ContextInsight insight = iPublishedContextInsight.getInsight();
        Iterator it = insight.getOriginHints().iterator();
        while (true) {
            if (!it.hasNext()) {
                messagesHint = null;
                break;
            }
            ContextHint contextHint = ((PublishedContextHint) it.next()).getContextHint();
            if (!(contextHint instanceof MessagesHint)) {
                contextHint = null;
            }
            messagesHint = (MessagesHint) contextHint;
            if (messagesHint != null) {
                break;
            }
        }
        if (messagesHint == null) {
            return null;
        }
        MessageTemplateData messageTemplateData = MessageTemplateData.Companion.toMessageTemplateData(insight);
        MessageVisualizerTemplate$$ExternalSyntheticLambda0 messageVisualizerTemplate$$ExternalSyntheticLambda0 = new MessageVisualizerTemplate$$ExternalSyntheticLambda0(0);
        messageVisualizerTemplate$$ExternalSyntheticLambda0.f$0 = this;
        messageVisualizerTemplate$$ExternalSyntheticLambda0.f$1 = messageTemplateData;
        VarHandle.storeStoreFence();
        return ComposableLambdaKt.composableLambdaInstance(-1712776300, true, messageVisualizerTemplate$$ExternalSyntheticLambda0);
    }
}
