package androidx.compose.foundation.text;

import android.content.res.Resources;
import androidx.compose.foundation.text.ContextMenuIcons;
import androidx.compose.foundation.text.ContextMenuStrings;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuKeys;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextContextMenuItems {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextContextMenuItems[] $VALUES;
    public static final TextContextMenuItems Autofill;
    public static final TextContextMenuItems Copy;
    public static final TextContextMenuItems Cut;
    public static final TextContextMenuItems Paste;
    public static final TextContextMenuItems SelectAll;
    private final int drawableId;
    private final Object key;
    private final int stringId;

    static {
        TextContextMenuKeys textContextMenuKeys = TextContextMenuKeys.INSTANCE;
        Object cutKey = textContextMenuKeys.getCutKey();
        ContextMenuStrings.Companion companion = ContextMenuStrings.Companion;
        int iM690getCut9Hzcbyc = companion.m690getCut9Hzcbyc();
        ContextMenuIcons.Companion companion2 = ContextMenuIcons.Companion;
        TextContextMenuItems textContextMenuItems = new TextContextMenuItems(0, iM690getCut9Hzcbyc, companion2.m684getActionModeCutDrawable3I4p1mQ(), cutKey, "Cut");
        Cut = textContextMenuItems;
        TextContextMenuItems textContextMenuItems2 = new TextContextMenuItems(1, companion.m689getCopy9Hzcbyc(), companion2.m683getActionModeCopyDrawable3I4p1mQ(), textContextMenuKeys.getCopyKey(), "Copy");
        Copy = textContextMenuItems2;
        TextContextMenuItems textContextMenuItems3 = new TextContextMenuItems(2, companion.m691getPaste9Hzcbyc(), companion2.m685getActionModePasteDrawable3I4p1mQ(), textContextMenuKeys.getPasteKey(), "Paste");
        Paste = textContextMenuItems3;
        TextContextMenuItems textContextMenuItems4 = new TextContextMenuItems(3, companion.m692getSelectAll9Hzcbyc(), companion2.m686getActionModeSelectAllDrawable3I4p1mQ(), textContextMenuKeys.getSelectAllKey(), "SelectAll");
        SelectAll = textContextMenuItems4;
        TextContextMenuItems textContextMenuItems5 = new TextContextMenuItems(4, companion.m688getAutofill9Hzcbyc(), companion2.m687getID_NULL3I4p1mQ(), textContextMenuKeys.getAutofillKey(), "Autofill");
        Autofill = textContextMenuItems5;
        TextContextMenuItems[] textContextMenuItemsArr = {textContextMenuItems, textContextMenuItems2, textContextMenuItems3, textContextMenuItems4, textContextMenuItems5};
        $VALUES = textContextMenuItemsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textContextMenuItemsArr);
    }

    public TextContextMenuItems(int i, int i2, int i3, Object obj, String str) {
        this.key = obj;
        this.stringId = i2;
        this.drawableId = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TextContextMenuItems valueOf(String str) {
        return (TextContextMenuItems) Enum.valueOf(TextContextMenuItems.class, str);
    }

    public static TextContextMenuItems[] values() {
        return (TextContextMenuItems[]) $VALUES.clone();
    }

    /* renamed from: getDrawableId-3I4p1mQ, reason: not valid java name */
    public final int m756getDrawableId3I4p1mQ() {
        return this.drawableId;
    }

    public final Object getKey() {
        return this.key;
    }

    /* renamed from: getStringId-9Hzcbyc, reason: not valid java name */
    public final int m757getStringId9Hzcbyc() {
        return this.stringId;
    }

    public final String resolvedString(Composer composer, int i) throws Resources.NotFoundException {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(479426150, i, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (CommonContextMenuArea.kt:178)");
        }
        String strM693getStringtk4Tqcs = ContextMenuStrings_androidKt.m693getStringtk4Tqcs(this.stringId, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strM693getStringtk4Tqcs;
    }
}
