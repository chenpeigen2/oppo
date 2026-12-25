package com.android.systemui.keyboard.shortcut.data.source;

import android.view.KeyboardShortcutInfo;
import java.util.Comparator;
import java.util.Locale;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppCategoriesShortcutsSource$shortcutGroups$2$invokeSuspend$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        CharSequence label = ((KeyboardShortcutInfo) obj).getLabel();
        label.getClass();
        String string = label.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        CharSequence label2 = ((KeyboardShortcutInfo) obj2).getLabel();
        label2.getClass();
        return ComparisonsKt__ComparisonsKt.compareValues(lowerCase, label2.toString().toLowerCase(locale));
    }
}
