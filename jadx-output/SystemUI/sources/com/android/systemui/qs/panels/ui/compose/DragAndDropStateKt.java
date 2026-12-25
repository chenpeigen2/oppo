package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.draganddrop.AndroidDragAndDropSource_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DragAndDropStateKt {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier dragAndDropRemoveZone(androidx.compose.ui.Modifier r3, com.android.systemui.qs.panels.ui.compose.DragAndDropState r4, kotlin.jvm.functions.Function2 r5, androidx.compose.runtime.Composer r6, int r7) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.qs.panels.ui.compose.dragAndDropRemoveZone (DragAndDropState.kt:80)"
            r2 = -1773225128(0xffffffff964ebb58, float:-1.6699663E-25)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r7, r0, r1)
        Lf:
            r0 = r7 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r1 = 1
            r2 = 32
            if (r0 <= r2) goto L1e
            boolean r0 = r6.changed(r4)
            if (r0 != 0) goto L22
        L1e:
            r7 = r7 & 48
            if (r7 != r2) goto L24
        L22:
            r7 = r1
            goto L25
        L24:
            r7 = 0
        L25:
            java.lang.Object r0 = r6.rememberedValue()
            if (r7 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r0 != r7) goto L42
        L33:
            com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropRemoveZone$target$1$1 r0 = new com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropRemoveZone$target$1$1
            r0.<init>()
            r0.$dragAndDropState = r4
            r0.$onDrop = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        L42:
            com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropRemoveZone$target$1$1 r0 = (com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropRemoveZone$target$1$1) r0
            java.lang.Object r4 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L58
            com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$$ExternalSyntheticLambda0 r4 = new com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$$ExternalSyntheticLambda0
            r4.<init>(r1)
            r6.updateRememberedValue(r4)
        L58:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.draganddrop.DragAndDropTargetKt.dragAndDropTarget(r3, r4, r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L67
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt.dragAndDropRemoveZone(androidx.compose.ui.Modifier, com.android.systemui.qs.panels.ui.compose.DragAndDropState, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier dragAndDropTileList(androidx.compose.ui.Modifier r3, androidx.compose.foundation.lazy.grid.LazyGridState r4, kotlin.jvm.functions.Function0 r5, com.android.systemui.qs.panels.ui.compose.DragAndDropState r6, kotlin.jvm.functions.Function1 r7, androidx.compose.runtime.Composer r8, int r9) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.qs.panels.ui.compose.dragAndDropTileList (DragAndDropState.kt:120)"
            r2 = 168293444(0xa07f444, float:6.545955E-33)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r0, r1)
        Lf:
            r0 = r9 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 ^ 3072(0xc00, float:4.305E-42)
            r1 = 0
            r2 = 2048(0x800, float:2.87E-42)
            if (r0 <= r2) goto L1e
            boolean r0 = r8.changed(r6)
            if (r0 != 0) goto L22
        L1e:
            r9 = r9 & 3072(0xc00, float:4.305E-42)
            if (r9 != r2) goto L24
        L22:
            r9 = 1
            goto L25
        L24:
            r9 = r1
        L25:
            java.lang.Object r0 = r8.rememberedValue()
            if (r9 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L46
        L33:
            com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropTileList$target$1$1 r0 = new com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropTileList$target$1$1
            r0.<init>()
            r0.$dragAndDropState = r6
            r0.$contentOffset = r5
            r0.$gridState = r4
            r0.$onDrop = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r0)
        L46:
            com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropTileList$target$1$1 r0 = (com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$dragAndDropTileList$target$1$1) r0
            java.lang.Object r4 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L5c
            com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$$ExternalSyntheticLambda0 r4 = new com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt$$ExternalSyntheticLambda0
            r4.<init>(r1)
            r8.updateRememberedValue(r4)
        L5c:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.draganddrop.DragAndDropTargetKt.dragAndDropTarget(r3, r4, r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.DragAndDropStateKt.dragAndDropTileList(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.compose.DragAndDropState, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    public static final Modifier dragAndDropTileSource(Modifier modifier, SizedTile sizedTile, DragAndDropState dragAndDropState, DragType dragType, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(428400562, i, -1, "com.android.systemui.qs.panels.ui.compose.dragAndDropTileSource (DragAndDropState.kt:191)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(dragAndDropState, composer, (i >> 6) & 14);
        boolean zChanged = composer.changed(stateRememberUpdatedState) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changedInstance(sizedTile)) || (i & 48) == 32) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(dragType.ordinal())) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && composer.changed(function0)) || (i & 24576) == 16384);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            Object dragAndDropStateKt$dragAndDropTileSource$1$1 = new DragAndDropStateKt$dragAndDropTileSource$1$1(sizedTile, dragType, function0, stateRememberUpdatedState, null);
            composer.updateRememberedValue(dragAndDropStateKt$dragAndDropTileSource$1$1);
            objRememberedValue = dragAndDropStateKt$dragAndDropTileSource$1$1;
        }
        Modifier modifierDragAndDropSource = AndroidDragAndDropSource_androidKt.dragAndDropSource(modifier, (Function2) objRememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierDragAndDropSource;
    }
}
