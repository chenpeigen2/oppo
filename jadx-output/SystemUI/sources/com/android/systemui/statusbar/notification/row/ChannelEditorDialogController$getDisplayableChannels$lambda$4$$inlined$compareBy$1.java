package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannelGroup;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ NotificationChannelGroup $group$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String id;
        String id2;
        CharSequence name = this.$group$inlined.getName();
        if (name == null || (id = name.toString()) == null) {
            id = this.$group$inlined.getId();
        }
        CharSequence name2 = this.$group$inlined.getName();
        if (name2 == null || (id2 = name2.toString()) == null) {
            id2 = this.$group$inlined.getId();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(id, id2);
    }
}
