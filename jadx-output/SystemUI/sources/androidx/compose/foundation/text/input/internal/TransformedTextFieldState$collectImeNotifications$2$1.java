package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformedTextFieldState$collectImeNotifications$2$1 implements Function1 {
    public /* synthetic */ TextFieldState.NotifyImeListener $transformedNotifyImeListener;
    public /* synthetic */ TransformedTextFieldState this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.this$0.textFieldState.removeNotifyImeListener$foundation(this.$transformedNotifyImeListener);
        return Unit.INSTANCE;
    }
}
