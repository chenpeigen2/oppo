package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState_androidKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BuildersKt.launch$default(this.f$0, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1(this.f$1, null), 1);
        return Unit.INSTANCE;
    }
}
