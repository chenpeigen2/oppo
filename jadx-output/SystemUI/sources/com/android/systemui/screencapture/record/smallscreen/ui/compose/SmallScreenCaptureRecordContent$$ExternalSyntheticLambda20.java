package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda20 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ SmallScreenCaptureRecordViewModel f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CoroutineScope coroutineScope = this.f$0;
        MutableState mutableState = this.f$1;
        SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.f$2;
        if (((Job) mutableState.getValue()) == null) {
            mutableState.setValue(BuildersKt.launch$default(coroutineScope, null, null, new SmallScreenCaptureRecordContent$Content$3$4$1$1$1$8$1$1(smallScreenCaptureRecordViewModel, mutableState, null), 3));
        }
        return Unit.INSTANCE;
    }
}
