package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionKeyTutorialScreenKt$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return SnapshotStateKt.mutableStateOf(TutorialActionState.NotStarted.INSTANCE, SnapshotStateKt.structuralEqualityPolicy());
    }
}
