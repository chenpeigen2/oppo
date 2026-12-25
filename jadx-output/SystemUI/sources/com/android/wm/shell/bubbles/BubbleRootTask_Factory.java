package com.android.wm.shell.bubbles;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleRootTask_Factory implements Factory {
    private final Provider bubbleFeatureConfigProvider;
    private final Provider contextProvider;
    private final Provider shellInitProvider;
    private final Provider taskOrganizerProvider;

    private BubbleRootTask_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.taskOrganizerProvider = provider3;
        this.bubbleFeatureConfigProvider = provider4;
    }

    public static BubbleRootTask_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new BubbleRootTask_Factory(provider, provider2, provider3, provider4);
    }

    public static BubbleRootTask newInstance(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, BubbleFeatureConfig bubbleFeatureConfig) {
        return new BubbleRootTask(context, shellInit, shellTaskOrganizer, bubbleFeatureConfig);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleRootTask get() {
        return newInstance((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.taskOrganizerProvider.get(), (BubbleFeatureConfig) this.bubbleFeatureConfigProvider.get());
    }
}
