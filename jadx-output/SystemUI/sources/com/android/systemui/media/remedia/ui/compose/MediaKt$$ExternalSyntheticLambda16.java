package com.android.systemui.media.remedia.ui.compose;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$0;
    public /* synthetic */ ContentScope f$1;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$0;
                ContentScope contentScope = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1370732438, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous> (Media.kt:803)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f));
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, Dp.m4514constructorimpl(8.0f), 0.0f, Dp.m4514constructorimpl(8.0f), 5, null);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, centerVertically, composer, 54);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM468paddingqDBjuR0$default);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor = companion2.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    boolean zAreEqual = Intrinsics.areEqual(mediaViewModel$cards$2$1$1.getActionButtonLayout(), MediaCardActionButtonLayout.WithPlayPause.INSTANCE);
                    MediaKt.Navigation(contentScope, mediaViewModel$cards$2$1$1.getNavigation(), true, zAreEqual, zAreEqual, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composer, 384);
                    composer.startReplaceGroup(655551196);
                    List<MediaSecondaryActionViewModel> additionalActions = mediaViewModel$cards$2$1$1.getAdditionalActions();
                    int size = additionalActions.size();
                    while (i < size) {
                        Composer composer2 = composer;
                        MediaKt.m6114SecondaryActionV9fs2A(contentScope, additionalActions.get(i), null, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "action"), Media.Elements.INSTANCE.additionalActionButton(i), 0L, composer2, 0, 18);
                        composer = composer2;
                        i++;
                    }
                    if (ChangeSize$$ExternalSyntheticOutline0.m(composer)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$12 = this.f$0;
                ContentScope contentScope2 = this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(66459421, iIntValue2, -1, "com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous> (Media.kt:844)");
                    }
                    MediaKt.Navigation(contentScope2, mediaViewModel$cards$2$1$12.getNavigation(), false, false, Intrinsics.areEqual(mediaViewModel$cards$2$1$12.getActionButtonLayout(), MediaCardActionButtonLayout.WithPlayPause.INSTANCE), PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.m4514constructorimpl(8.0f), 0.0f, 11, null), composer3, 200064);
                    if (mediaViewModel$cards$2$1$12.getActionButtonLayout() instanceof MediaCardActionButtonLayout.SecondaryActionsOnly) {
                        composer3.startReplaceGroup(-86625421);
                        List<Integer> indicesForCompressed = ((MediaCardActionButtonLayout.SecondaryActionsOnly) mediaViewModel$cards$2$1$12.getActionButtonLayout()).getIndicesForCompressed();
                        int size2 = indicesForCompressed.size();
                        while (i < size2) {
                            int iIntValue3 = indicesForCompressed.get(i).intValue();
                            Composer composer4 = composer3;
                            MediaKt.m6114SecondaryActionV9fs2A(contentScope2, mediaViewModel$cards$2$1$12.getAdditionalActions().get(iIntValue3), PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.m4514constructorimpl(8.0f), 0.0f, 11, null), ListPopupWindow$$ExternalSyntheticOutline0.m(iIntValue3, "action"), Media.Elements.INSTANCE.additionalActionButton(iIntValue3), 0L, composer4, 384, 16);
                            composer3 = composer4;
                            i++;
                        }
                    } else {
                        composer3.startReplaceGroup(-123826971);
                    }
                    composer3.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
