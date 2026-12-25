package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PasswordBouncerKt$PasswordBouncer$4$1$1$3$1 implements Function1 {
    public /* synthetic */ PasswordBouncerViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        if (Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(((KeyEvent) obj).m3704unboximpl()), Key.Companion.m3416getBackEK5gGoQ())) {
            this.$viewModel.onImeDismissed();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
