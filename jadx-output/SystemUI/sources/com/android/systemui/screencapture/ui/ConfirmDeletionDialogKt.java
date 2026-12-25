package com.android.systemui.screencapture.ui;

import android.content.Context;
import android.view.Display;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.dialog.AlertDialogContentKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ConfirmDeletionDialogKt {
    public static final void ConfirmDeletionDialogContent(Function0 function0, Function0 function02, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1061773371);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function02) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1061773371, i2, -1, "com.android.systemui.screencapture.ui.ConfirmDeletionDialogContent (ConfirmDeletionDialog.kt:85)");
            }
            ComposableSingletons$ConfirmDeletionDialogKt composableSingletons$ConfirmDeletionDialogKt = ComposableSingletons$ConfirmDeletionDialogKt.INSTANCE;
            Function2 lambda$651291997$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = composableSingletons$ConfirmDeletionDialogKt.getLambda$651291997$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            Function2 lambda$661062558$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = composableSingletons$ConfirmDeletionDialogKt.getLambda$661062558$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            ConfirmDeletionDialogKt$$ExternalSyntheticLambda0 confirmDeletionDialogKt$$ExternalSyntheticLambda0 = new ConfirmDeletionDialogKt$$ExternalSyntheticLambda0(i3);
            confirmDeletionDialogKt$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(690374241, true, confirmDeletionDialogKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54);
            ConfirmDeletionDialogKt$$ExternalSyntheticLambda0 confirmDeletionDialogKt$$ExternalSyntheticLambda02 = new ConfirmDeletionDialogKt$$ExternalSyntheticLambda0(i4);
            confirmDeletionDialogKt$$ExternalSyntheticLambda02.f$0 = function02;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(lambda$651291997$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, lambda$661062558$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, null, function2, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(700144802, true, confirmDeletionDialogKt$$ExternalSyntheticLambda02, composerStartRestartGroup, 54), null, 0.0f, 0.0f, composerStartRestartGroup, 224310, 452);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ConfirmDeletionDialogKt$$ExternalSyntheticLambda2 confirmDeletionDialogKt$$ExternalSyntheticLambda2 = new ConfirmDeletionDialogKt$$ExternalSyntheticLambda2();
            confirmDeletionDialogKt$$ExternalSyntheticLambda2.f$0 = function0;
            confirmDeletionDialogKt$$ExternalSyntheticLambda2.f$1 = function02;
            confirmDeletionDialogKt$$ExternalSyntheticLambda2.f$2 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(confirmDeletionDialogKt$$ExternalSyntheticLambda2);
        }
    }

    public static final Object postRecordingConfirmDeletion(SystemUIDialogFactory systemUIDialogFactory, Context context, DrawableLoaderViewModel drawableLoaderViewModel, Display display, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (display != null) {
            context = context.createWindowContext(display, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, null);
            context.getClass();
        }
        Context context2 = context;
        ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1 confirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1 = new ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1();
        confirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1.$continuation = cancellableContinuationImpl;
        confirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1.$viewModel = drawableLoaderViewModel;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context2, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(826778801, true, confirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1), 126);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        if (window != null) {
            window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        }
        componentSystemUIDialogCreate$default.show();
        ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$1 confirmDeletionDialogKt$postRecordingConfirmDeletion$2$1 = new ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$1();
        confirmDeletionDialogKt$postRecordingConfirmDeletion$2$1.$dialog = componentSystemUIDialogCreate$default;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(confirmDeletionDialogKt$postRecordingConfirmDeletion$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
