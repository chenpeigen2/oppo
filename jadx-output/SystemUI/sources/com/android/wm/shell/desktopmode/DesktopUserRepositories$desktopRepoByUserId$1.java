package com.android.wm.shell.desktopmode;

import android.util.SparseArray;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopUserRepositories$desktopRepoByUserId$1 extends SparseArray<DesktopRepository> {
    final /* synthetic */ DesktopConfig $desktopConfig;
    final /* synthetic */ DesktopUserRepositories this$0;

    public DesktopUserRepositories$desktopRepoByUserId$1(DesktopUserRepositories desktopUserRepositories, DesktopConfig desktopConfig) {
        this.this$0 = desktopUserRepositories;
        this.$desktopConfig = desktopConfig;
    }

    public final DesktopRepository getOrCreate(int i) {
        DesktopRepository desktopRepository = get(i);
        if (desktopRepository != null) {
            return desktopRepository;
        }
        DesktopRepository desktopRepository2 = new DesktopRepository(this.this$0.persistentRepository, this.this$0.mainCoroutineScope, this.this$0.bgCoroutineScope, i, this.$desktopConfig);
        set(i, desktopRepository2);
        return desktopRepository2;
    }
}
