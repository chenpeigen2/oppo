package com.android.systemui.screencapture.record.largescreen.ui.compose;

import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class PreCaptureUIKt$PreCaptureUI$3$1$2$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((PreCaptureViewModel) this.receiver).updateCaptureRegion((ScreenCaptureRegion) obj);
        return Unit.INSTANCE;
    }
}
