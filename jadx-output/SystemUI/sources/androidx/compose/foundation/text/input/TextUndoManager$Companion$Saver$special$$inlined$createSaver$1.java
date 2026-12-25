package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.undo.UndoManager;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextUndoManager$Companion$Saver$special$$inlined$createSaver$1 implements Saver {
    public /* synthetic */ Saver $itemSaver;

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object restore(Object obj) {
        List list = (List) obj;
        int iIntValue = ((Integer) list.get(0)).intValue();
        int iIntValue2 = ((Integer) list.get(1)).intValue();
        int iIntValue3 = ((Integer) list.get(2)).intValue();
        Saver saver = this.$itemSaver;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int i = 3;
        while (i < iIntValue2 + 3) {
            Object objRestore = saver.restore(list.get(i));
            objRestore.getClass();
            listCreateListBuilder.add(objRestore);
            i++;
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
        while (i < iIntValue2 + iIntValue3 + 3) {
            Object objRestore2 = saver.restore(list.get(i));
            objRestore2.getClass();
            listCreateListBuilder2.add(objRestore2);
            i++;
        }
        return new UndoManager(listBuild, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2), iIntValue);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object save(SaverScope saverScope, Object obj) {
        UndoManager undoManager = (UndoManager) obj;
        Saver saver = this.$itemSaver;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add(Integer.valueOf(undoManager.capacity));
        listCreateListBuilder.add(Integer.valueOf(undoManager.undoStack.getSize()));
        listCreateListBuilder.add(Integer.valueOf(undoManager.redoStack.getSize()));
        SnapshotStateList snapshotStateList = undoManager.undoStack;
        int size = snapshotStateList.getSize();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(saver.save(saverScope, snapshotStateList.get(i)));
        }
        SnapshotStateList snapshotStateList2 = undoManager.redoStack;
        int size2 = snapshotStateList2.getSize();
        for (int i2 = 0; i2 < size2; i2++) {
            listCreateListBuilder.add(saver.save(saverScope, snapshotStateList2.get(i2)));
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }
}
