package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.draganddrop.DragAndDropTargetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DragAndDropTargetStateKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetStateKt$dragAndDropTarget$2, reason: invalid class name */
    public final class AnonymousClass2 implements DragAndDropTarget {
        public /* synthetic */ State $state$delegate;

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public /* bridge */ /* synthetic */ void onChanged(DragAndDropEvent dragAndDropEvent) {
            super.onChanged(dragAndDropEvent);
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
            return ((DragAndDropTargetState) this.$state$delegate.getValue()).onDrop(dragAndDropEvent);
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onEnded(DragAndDropEvent dragAndDropEvent) {
            ((DragAndDropTargetState) this.$state$delegate.getValue()).onEnded();
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public /* bridge */ /* synthetic */ void onEntered(DragAndDropEvent dragAndDropEvent) {
            super.onEntered(dragAndDropEvent);
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onExited(DragAndDropEvent dragAndDropEvent) {
            ((DragAndDropTargetState) this.$state$delegate.getValue()).onEnded();
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onMoved(DragAndDropEvent dragAndDropEvent) {
            ((DragAndDropTargetState) this.$state$delegate.getValue()).onMoved(dragAndDropEvent);
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onStarted(DragAndDropEvent dragAndDropEvent) {
            ((DragAndDropTargetState) this.$state$delegate.getValue()).onStarted();
        }
    }

    public static final Modifier dragAndDropTarget(Modifier modifier, DragAndDropTargetState dragAndDropTargetState, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2092996508, i, -1, "com.android.systemui.communal.ui.compose.dragAndDropTarget (DragAndDropTargetState.kt:104)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(dragAndDropTargetState, composer, (i >> 3) & 14);
        Modifier.Companion companion = Modifier.Companion;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new DragAndDropTargetStateKt$$ExternalSyntheticLambda0();
            composer.updateRememberedValue(objRememberedValue);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$state$delegate = stateRememberUpdatedState;
        VarHandle.storeStoreFence();
        Modifier modifierThen = modifier.then(DragAndDropTargetKt.dragAndDropTarget(companion, (Function1) objRememberedValue, anonymousClass2));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierThen;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[PHI: r2
  0x0071: PHI (r2v19 androidx.compose.foundation.lazy.grid.LazyGridState) = 
  (r2v12 androidx.compose.foundation.lazy.grid.LazyGridState)
  (r2v20 androidx.compose.foundation.lazy.grid.LazyGridState)
 binds: [B:19:0x006f, B:15:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc A[PHI: r8
  0x00bc: PHI (r8v8 kotlin.jvm.functions.Function1) = (r8v6 kotlin.jvm.functions.Function1), (r8v9 kotlin.jvm.functions.Function1) binds: [B:37:0x00ba, B:33:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db A[PHI: r5
  0x00db: PHI (r5v10 kotlin.jvm.functions.Function1) = (r5v7 kotlin.jvm.functions.Function1), (r5v11 kotlin.jvm.functions.Function1) binds: [B:47:0x00d9, B:43:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* renamed from: rememberDragAndDropTargetState-Liby8ZU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.communal.ui.compose.DragAndDropTargetState m5640rememberDragAndDropTargetStateLiby8ZU(androidx.compose.foundation.lazy.grid.LazyGridState r20, com.android.systemui.communal.ui.compose.SizeInfo r21, long r22, com.android.systemui.communal.ui.compose.ContentListState r24, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r25, kotlin.jvm.functions.Function1 r26, kotlin.jvm.functions.Function1 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.DragAndDropTargetStateKt.m5640rememberDragAndDropTargetStateLiby8ZU(androidx.compose.foundation.lazy.grid.LazyGridState, com.android.systemui.communal.ui.compose.SizeInfo, long, com.android.systemui.communal.ui.compose.ContentListState, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):com.android.systemui.communal.ui.compose.DragAndDropTargetState");
    }
}
