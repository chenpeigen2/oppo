package com.android.wm.shell.bubbles.fold;

import com.android.internal.policy.FoldLockSettingsObserver;
import com.android.wm.shell.dagger.Bubbles;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class BubblesFoldLockSettingsObserverImpl implements BubblesFoldLockSettingsObserver {
    private final FoldLockSettingsObserver foldLockSettingsObserver;

    public BubblesFoldLockSettingsObserverImpl(@Bubbles FoldLockSettingsObserver foldLockSettingsObserver) {
        this.foldLockSettingsObserver = foldLockSettingsObserver;
    }

    @Override // com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserver
    public boolean isStayAwakeOnFold() {
        return this.foldLockSettingsObserver.isStayAwakeOnFold();
    }
}
