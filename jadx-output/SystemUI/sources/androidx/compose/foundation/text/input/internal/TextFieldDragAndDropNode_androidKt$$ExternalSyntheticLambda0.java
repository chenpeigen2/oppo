package androidx.compose.foundation.text.input.internal;

import android.content.ClipDescription;
import androidx.compose.foundation.content.MediaType;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Function0 function0 = this.f$0;
        ClipDescription clipDescription = DragAndDrop_androidKt.toAndroidDragEvent((DragAndDropEvent) obj).getClipDescription();
        Iterable<MediaType> iterable = (Iterable) function0.invoke();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            for (MediaType mediaType : iterable) {
                z = true;
                if (Intrinsics.areEqual(mediaType, MediaType.Companion.getAll()) || (clipDescription != null && clipDescription.hasMimeType(mediaType.getRepresentation()))) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
