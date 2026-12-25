package com.oplus.systemui.qs.widget;

import com.oplus.systemui.qs.widget.OplusFgsManagerController;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusFgsManagerController$getRunningApps$lambda$12$$inlined$sortedByDescending$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusFgsManagerController$getRunningApps$lambda$12$$inlined$sortedByDescending$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
        }
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((OplusFgsManagerController.RunningApp) obj2).getTimeStarted()), Long.valueOf(((OplusFgsManagerController.RunningApp) obj).getTimeStarted()));
    }
}
