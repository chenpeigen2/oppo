package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaKt$CardGuts$1$1 implements PointerInputEventHandler {
    public /* synthetic */ MediaCardGutsViewModel $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        MediaCardGutsViewModel mediaCardGutsViewModel = this.$viewModel;
        MediaKt$$ExternalSyntheticLambda45 mediaKt$$ExternalSyntheticLambda45 = new MediaKt$$ExternalSyntheticLambda45(3);
        mediaKt$$ExternalSyntheticLambda45.f$0 = mediaCardGutsViewModel;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, mediaKt$$ExternalSyntheticLambda45, null, new MediaKt$$ExternalSyntheticLambda26(3), continuation, 5);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
