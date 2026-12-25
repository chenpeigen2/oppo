package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda2 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        int i = this.$r8$classId;
        int i2 = 1;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = (InfiniteGridSnapshotViewModel) obj4;
                RowScope rowScope = (RowScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(rowScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-152196453, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous> (EditTile.kt:265)");
                    }
                    boolean canUndo = infiniteGridSnapshotViewModel.getCanUndo();
                    EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
                    ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
                    EditTileKt$$ExternalSyntheticLambda2 editTileKt$$ExternalSyntheticLambda2 = new EditTileKt$$ExternalSyntheticLambda2(i2);
                    editTileKt$$ExternalSyntheticLambda2.f$0 = infiniteGridSnapshotViewModel;
                    VarHandle.storeStoreFence();
                    AnimatedVisibilityKt.AnimatedVisibility(rowScope, canUndo, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1095978179, true, editTileKt$$ExternalSyntheticLambda2, composer, 54), composer, (iIntValue & 14) | 1600512, 18);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel2 = (InfiniteGridSnapshotViewModel) obj4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1095978179, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous>.<anonymous> (EditTile.kt:266)");
                }
                boolean canUndo2 = infiniteGridSnapshotViewModel2.getCanUndo();
                boolean zChangedInstance = composer2.changedInstance(infiniteGridSnapshotViewModel2);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    EditTileKt$DefaultEditTileGrid$undoAction$1$1$1$1 editTileKt$DefaultEditTileGrid$undoAction$1$1$1$1 = new EditTileKt$DefaultEditTileGrid$undoAction$1$1$1$1(0, infiniteGridSnapshotViewModel2, InfiniteGridSnapshotViewModel.class, "undo", "undo()V", 0);
                    composer2.updateRememberedValue(editTileKt$DefaultEditTileGrid$undoAction$1$1$1$1);
                    objRememberedValue = editTileKt$DefaultEditTileGrid$undoAction$1$1$1$1;
                }
                IconButtonKt.IconButton((Function0) ((KFunction) objRememberedValue), (Modifier) null, canUndo2, IconButtonDefaults.INSTANCE.m1358iconButtonColorsro_MJ88(((AndroidColorScheme) composer2.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU(), MaterialTheme.INSTANCE.getColorScheme(composer2, 0).m1172getOnSurface0d7_KjU(), 0L, 0L, composer2, 0, 12), (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EditTileKt.INSTANCE.m6452xa193ef85(), composer2, 1572864, 50);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                Icon.Loaded loaded = (Icon.Loaded) obj4;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1232115651, iIntValue3, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.AppIconText.<anonymous>.<anonymous> (EditTile.kt:1246)");
                    }
                    ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(loaded.getDrawable(), composer3, 0), (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 440, 120);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
