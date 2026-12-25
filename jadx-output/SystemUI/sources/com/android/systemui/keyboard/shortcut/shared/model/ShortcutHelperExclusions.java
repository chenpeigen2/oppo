package com.android.systemui.keyboard.shortcut.shared.model;

import android.content.Context;
import com.android.systemui.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperExclusions {
    private final Context context;

    public ShortcutHelperExclusions(Context context) {
        this.context = context;
    }

    private final List<String> getNonCustomizableShortcutsLabels() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{this.context.getString(R.string.group_system_cycle_forward), this.context.getString(R.string.group_system_cycle_back), this.context.getString(R.string.system_multiple_desktop_mode_switch_between_desks)});
    }

    public final boolean isShortcutCustomizable(String str) {
        return !getNonCustomizableShortcutsLabels().contains(str);
    }
}
