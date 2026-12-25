package androidx.compose.runtime;

import androidx.collection.IntList;
import androidx.collection.ObjectList;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ComposePausableCompositionException extends RuntimeException {
    private final ObjectList instances;
    private final int lastOperation;
    private final IntList operations;
    private final ObjectList reused;

    public ComposePausableCompositionException(ObjectList objectList, ObjectList objectList2, IntList intList, int i, Throwable th) {
        super(th);
        this.instances = objectList;
        this.reused = objectList2;
        this.operations = intList;
        this.lastOperation = i;
    }

    public static /* synthetic */ void getMessage$annotations() {
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return StringsKt__IndentKt.trimMargin("\n            |Failed to execute op number " + this.lastOperation + ":\n            |" + CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.takeLast(SequencesKt___SequencesKt.toList(SequencesKt__SequenceBuilderKt.sequence(new ComposePausableCompositionException$operationsSequence$1(this, null))), 50), OplusKeyguardSimInputViewController.LINE_BREAKS, null, null, null, 62) + "\n            ", "|");
    }
}
