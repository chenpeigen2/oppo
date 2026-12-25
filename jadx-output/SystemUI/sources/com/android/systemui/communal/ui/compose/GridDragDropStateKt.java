package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class GridDragDropStateKt {
    /* JADX WARN: Removed duplicated region for block: B:116:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DraggableItem(androidx.compose.foundation.lazy.grid.LazyGridItemScope r23, com.android.systemui.communal.ui.compose.GridDragDropState r24, java.lang.Object r25, boolean r26, boolean r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function3 r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.GridDragDropStateKt.DraggableItem(androidx.compose.foundation.lazy.grid.LazyGridItemScope, com.android.systemui.communal.ui.compose.GridDragDropState, java.lang.Object, boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: dragContainer-A5_d8yw, reason: not valid java name */
    public static final Modifier m5650dragContainerA5_d8yw(Modifier modifier, GridDragDropState gridDragDropState, LayoutDirection layoutDirection, int i, long j, BaseCommunalViewModel baseCommunalViewModel) {
        Modifier.Companion companion = Modifier.Companion;
        Offset offsetM2828boximpl = Offset.m2828boximpl(j);
        GridDragDropStateKt$dragContainer$1 gridDragDropStateKt$dragContainer$1 = new GridDragDropStateKt$dragContainer$1();
        gridDragDropStateKt$dragContainer$1.$dragDropState = gridDragDropState;
        gridDragDropStateKt$dragContainer$1.$screenWidth = i;
        gridDragDropStateKt$dragContainer$1.$layoutDirection = layoutDirection;
        gridDragDropStateKt$dragContainer$1.$contentOffset = j;
        gridDragDropStateKt$dragContainer$1.$viewModel = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        return modifier.then(SuspendingPointerInputFilterKt.pointerInput(companion, gridDragDropState, offsetM2828boximpl, gridDragDropStateKt$dragContainer$1));
    }

    public static final GridDragDropState rememberGridDragDropState(LazyGridState lazyGridState, ContentListState contentListState, Function1 function1, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(590879362, i, -1, "com.android.systemui.communal.ui.compose.rememberGridDragDropState (GridDragDropState.kt:66)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        float fMo239toPx0680j_4 = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo239toPx0680j_4(Dp.m4514constructorimpl(60.0f));
        boolean z = true;
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer.changed(lazyGridState)) || (i & 6) == 4) | composer.changed(contentListState);
        if ((((i & 896) ^ 384) <= 256 || !composer.changed(function1)) && (i & 384) != 256) {
            z = false;
        }
        boolean z2 = zChanged | z;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z2 || objRememberedValue2 == companion.getEmpty()) {
            Object gridDragDropState = new GridDragDropState(lazyGridState, contentListState, coroutineScope, fMo239toPx0680j_4, function1);
            composer.updateRememberedValue(gridDragDropState);
            objRememberedValue2 = gridDragDropState;
        }
        GridDragDropState gridDragDropState2 = (GridDragDropState) objRememberedValue2;
        boolean zChangedInstance = composer.changedInstance(gridDragDropState2) | composer.changedInstance(coroutineScope);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = new GridDragDropStateKt$rememberGridDragDropState$1$1(gridDragDropState2, coroutineScope, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        EffectsKt.LaunchedEffect(gridDragDropState2, (Function2) objRememberedValue3, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return gridDragDropState2;
    }
}
