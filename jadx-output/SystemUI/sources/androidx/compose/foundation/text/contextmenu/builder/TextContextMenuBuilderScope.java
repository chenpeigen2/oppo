package androidx.compose.foundation.text.contextmenu.builder;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextContextMenuBuilderScope {
    private final MutableObjectList components = new MutableObjectList();
    private final MutableObjectList filters = new MutableObjectList();

    public final void addComponent$foundation(TextContextMenuComponent textContextMenuComponent) {
        this.components.add(textContextMenuComponent);
    }

    public final void addFilter$foundation(Function1 function1) {
        this.filters.add(function1);
    }

    public final TextContextMenuData build$foundation() {
        MutableObjectList mutableObjectList = new MutableObjectList();
        MutableObjectList mutableObjectList2 = this.components;
        Object[] objArr = mutableObjectList2.content;
        int i = mutableObjectList2._size;
        boolean z = true;
        TextContextMenuComponent textContextMenuComponent = null;
        for (int i2 = 0; i2 < i; i2++) {
            TextContextMenuComponent textContextMenuComponent2 = (TextContextMenuComponent) objArr[i2];
            if (!z || textContextMenuComponent2 != TextContextMenuSeparator.INSTANCE) {
                if (TextContextMenuBuilderScopeKt.isSeparator(textContextMenuComponent2) && TextContextMenuBuilderScopeKt.isSeparator(textContextMenuComponent)) {
                    z = false;
                    break;
                    break;
                }
                if (!TextContextMenuBuilderScopeKt.isSeparator(textContextMenuComponent2)) {
                    MutableObjectList mutableObjectList3 = this.filters;
                    Object[] objArr2 = mutableObjectList3.content;
                    int i3 = mutableObjectList3._size;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (!((Boolean) ((Function1) objArr2[i4]).invoke(textContextMenuComponent2)).booleanValue()) {
                            z = false;
                            break;
                        }
                    }
                }
                mutableObjectList.add(textContextMenuComponent2);
                z = false;
                textContextMenuComponent = textContextMenuComponent2;
            }
        }
        if (TextContextMenuBuilderScopeKt.isSeparator((TextContextMenuComponent) (mutableObjectList.isEmpty() ? null : mutableObjectList.content[mutableObjectList._size - 1]))) {
            mutableObjectList.removeAt(mutableObjectList._size - 1);
        }
        return new TextContextMenuData(mutableObjectList.asList());
    }

    public final void separator() {
        this.components.add(TextContextMenuSeparator.INSTANCE);
    }
}
