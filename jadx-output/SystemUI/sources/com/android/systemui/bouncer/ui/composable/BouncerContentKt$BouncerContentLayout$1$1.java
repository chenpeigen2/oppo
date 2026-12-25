package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.input.key.KeyEvent;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class BouncerContentKt$BouncerContentLayout$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((BouncerOverlayContentViewModel) this.receiver).m5517onKeyEventZmokQxo(((KeyEvent) obj).m3704unboximpl()));
    }
}
