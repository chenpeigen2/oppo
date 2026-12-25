package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextUndoOperation$Companion$Saver$1 implements Saver {
    @Override // androidx.compose.runtime.saveable.Saver
    public final Object restore(Object obj) {
        List list = (List) obj;
        return new TextUndoOperation(((Integer) list.get(0)).intValue(), (String) list.get(1), (String) list.get(2), TextRangeKt.TextRange(((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue()), TextRangeKt.TextRange(((Integer) list.get(5)).intValue(), ((Integer) list.get(6)).intValue()), ((Long) list.get(7)).longValue(), false, 64);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object save(SaverScope saverScope, Object obj) {
        TextUndoOperation textUndoOperation = (TextUndoOperation) obj;
        Integer numValueOf = Integer.valueOf(textUndoOperation.getIndex());
        String preText = textUndoOperation.getPreText();
        String postText = textUndoOperation.getPostText();
        long jM920getPreSelectiond9O1mEE = textUndoOperation.m920getPreSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        return CollectionsKt__CollectionsKt.listOf(numValueOf, preText, postText, Integer.valueOf((int) (jM920getPreSelectiond9O1mEE >> 32)), Integer.valueOf((int) (textUndoOperation.m920getPreSelectiond9O1mEE() & 4294967295L)), Integer.valueOf((int) (textUndoOperation.m919getPostSelectiond9O1mEE() >> 32)), Integer.valueOf((int) (4294967295L & textUndoOperation.m919getPostSelectiond9O1mEE())), Long.valueOf(textUndoOperation.getTimeInMillis()));
    }
}
