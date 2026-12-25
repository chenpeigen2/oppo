package androidx.compose.foundation;

import android.graphics.Rect;
import androidx.compose.runtime.collection.MutableVector;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExcludeFromSystemGestureNode extends RectListNode {
    public ExcludeFromSystemGestureNode(Function1 function1) {
        super(function1);
    }

    @Override // androidx.compose.foundation.RectListNode
    public MutableVector currentRects() {
        MutableVector mutableVector = new MutableVector(new Rect[16], 0);
        mutableVector.addAll(mutableVector.getSize(), (List<Object>) getView().getSystemGestureExclusionRects());
        return mutableVector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.RectListNode
    public void updateRects(MutableVector mutableVector) {
        getView().setSystemGestureExclusionRects(mutableVector.asMutableList());
    }
}
