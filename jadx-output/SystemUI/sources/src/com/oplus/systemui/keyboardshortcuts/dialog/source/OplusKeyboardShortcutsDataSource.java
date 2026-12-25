package src.com.oplus.systemui.keyboardshortcuts.dialog.source;

import android.content.Context;
import android.content.pm.IPackageManager;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.KeyboardShortcutGroup;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OplusKeyboardShortcutsDataSource {
    void buildSpecialCharactersAndModifiers(Context context, SparseArray<Drawable> sparseArray, SparseArray<Drawable> sparseArray2, SparseArray<String> sparseArray3, SparseArray<String> sparseArray4);

    List<KeyboardShortcutGroup> getShortcutGroups(Context context, List<KeyboardShortcutGroup> list, List<KeyboardShortcutGroup> list2, IPackageManager iPackageManager);
}
