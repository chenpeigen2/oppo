package com.android.systemui.screencapture.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1 implements Function3 {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ DrawableLoaderViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$4, reason: invalid class name */
    public final class AnonymousClass4 implements Function2 {
        public /* synthetic */ DrawableLoaderViewModel $viewModel;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-810620221, iIntValue, -1, "com.android.systemui.screencapture.ui.postRecordingConfirmDeletion.<anonymous>.<anonymous>.<anonymous> (ConfirmDeletionDialog.kt:63)");
                }
                LoadingIconKt.m6584LoadingIconFNF3uiM((Icon) LoadIconKt.loadIcon(this.$viewModel, R.drawable.ic_screenshot_delete, null, composer, 384).getValue(), null, 0L, composer, 0, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            com.android.systemui.statusbar.phone.SystemUIDialog r5 = (com.android.systemui.statusbar.phone.SystemUIDialog) r5
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            kotlinx.coroutines.CancellableContinuationImpl r0 = r4.$continuation
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1b
            r1 = -1
            java.lang.String r2 = "com.android.systemui.screencapture.ui.postRecordingConfirmDeletion.<anonymous>.<anonymous> (ConfirmDeletionDialog.kt:51)"
            r3 = 826778801(0x3147a4b1, float:2.9051928E-9)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r7, r1, r2)
        L1b:
            boolean r1 = r6.changedInstance(r5)
            boolean r2 = r6.changedInstance(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r6.rememberedValue()
            if (r1 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L3b
        L32:
            com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1 r2 = new com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1
            r1 = 0
            r2.<init>(r5, r0, r1)
            r6.updateRememberedValue(r2)
        L3b:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r7 = r7 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r5, r2, r6, r7)
            boolean r7 = r6.changedInstance(r0)
            boolean r1 = r6.changedInstance(r5)
            r7 = r7 | r1
            java.lang.Object r1 = r6.rememberedValue()
            if (r7 != 0) goto L59
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r1 != r7) goto L68
        L59:
            com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$2$1 r1 = new com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$2$1
            r1.<init>()
            r1.$continuation = r0
            r1.$dialog = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r1)
        L68:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            boolean r7 = r6.changedInstance(r5)
            java.lang.Object r0 = r6.rememberedValue()
            if (r7 != 0) goto L7c
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r0 != r7) goto L89
        L7c:
            com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$3$1 r0 = new com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$3$1
            r0.<init>()
            r0.$dialog = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        L89:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$4 r5 = new com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$4
            com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel r4 = r4.$viewModel
            r5.<init>()
            r5.$viewModel = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = 54
            r7 = -810620221(0xffffffffcfaeeac3, float:-5.869242E9)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r2, r5, r6, r4)
            r5 = 384(0x180, float:5.38E-43)
            com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt.ConfirmDeletionDialogContent(r1, r0, r4, r6, r5)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Laf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Laf:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
