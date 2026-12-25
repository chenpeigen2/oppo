package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.TextInputSession;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDelegate$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ EditProcessor f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Ref$ObjectRef f$2;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditProcessor editProcessor = this.f$0;
        Function1 function1 = this.f$1;
        Ref$ObjectRef ref$ObjectRef = this.f$2;
        TextFieldDelegate.Companion.onEditCommand$foundation((List) obj, editProcessor, function1, (TextInputSession) ref$ObjectRef.element);
        return Unit.INSTANCE;
    }
}
