package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsAppSelectorKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ ScreenCaptureRecentTask f$3;
    public /* synthetic */ CoroutineScope f$4;
    public /* synthetic */ PagerState f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        int i2 = this.f$1;
        Function1 function1 = this.f$2;
        ScreenCaptureRecentTask screenCaptureRecentTask = this.f$3;
        CoroutineScope coroutineScope = this.f$4;
        PagerState pagerState = this.f$5;
        if (i == i2) {
            function1.invoke(screenCaptureRecentTask);
        } else {
            BuildersKt.launch$default(coroutineScope, null, null, new RecordDetailsAppSelectorKt$RecordDetailsAppSelector$1$3$1$1$1(pagerState, i, null), 3);
        }
        return Unit.INSTANCE;
    }
}
