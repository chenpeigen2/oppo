package com.android.systemui.fold.ui.composable;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import com.android.systemui.fold.ui.helper.FoldPosture;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FoldPostureKt {
    public static final State foldPosture(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(406385970, i, -1, "com.android.systemui.fold.ui.composable.foldPosture (FoldPosture.kt:31)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        boolean zChanged = composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = WindowInfoTracker.Companion.getOrCreate(context);
            composer.updateRememberedValue(objRememberedValue);
        }
        State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(((WindowInfoTracker) objRememberedValue).windowLayoutInfo(context), (Object) null, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 48, 14);
        FoldPosture.Folded folded = FoldPosture.Folded.INSTANCE;
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) stateCollectAsStateWithLifecycle.getValue();
        boolean zChanged2 = composer.changed(stateCollectAsStateWithLifecycle);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new FoldPostureKt$foldPosture$1$1(stateCollectAsStateWithLifecycle, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        State stateProduceState = SnapshotStateKt.produceState(folded, windowLayoutInfo, (Function2) objRememberedValue2, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateProduceState;
    }
}
