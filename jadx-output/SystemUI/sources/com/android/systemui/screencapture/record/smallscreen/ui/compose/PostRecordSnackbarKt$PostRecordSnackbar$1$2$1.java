package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class PostRecordSnackbarKt$PostRecordSnackbar$1$2$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((SnackbarHostState.SnackbarDataImpl) ((SnackbarData) this.receiver)).performAction();
        return Unit.INSTANCE;
    }
}
