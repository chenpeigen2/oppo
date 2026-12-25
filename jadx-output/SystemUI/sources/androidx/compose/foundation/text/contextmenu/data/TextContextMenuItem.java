package androidx.compose.foundation.text.contextmenu.data;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextContextMenuItem extends TextContextMenuComponent {
    private final String label;
    public final int leadingIcon;
    private final Function1 onClick;

    public TextContextMenuItem(Object obj, String str, int i, Function1 function1) {
        super(obj);
        this.label = str;
        this.leadingIcon = i;
        this.onClick = function1;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getLeadingIcon() {
        return this.leadingIcon;
    }

    public final Function1 getOnClick() {
        return this.onClick;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(getKey());
        sb.append(", label=\"");
        sb.append(this.label);
        sb.append("\", leadingIcon=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.leadingIcon, ')');
    }
}
