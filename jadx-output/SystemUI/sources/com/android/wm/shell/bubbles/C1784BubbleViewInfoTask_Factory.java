package com.android.wm.shell.bubbles;

import android.annotation.Nullable;
import android.content.Context;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.user.data.BubbleUserResolver;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.wm.shell.bubbles.BubbleViewInfoTask_Factory, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C1784BubbleViewInfoTask_Factory {
    private final Provider appInfoProvider;
    private final Provider bgExecutorProvider;
    private final Provider mainExecutorProvider;
    private final Provider positionerProvider;
    private final Provider userResolverProvider;

    private C1784BubbleViewInfoTask_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.positionerProvider = provider;
        this.appInfoProvider = provider2;
        this.mainExecutorProvider = provider3;
        this.bgExecutorProvider = provider4;
        this.userResolverProvider = provider5;
    }

    public static C1784BubbleViewInfoTask_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new C1784BubbleViewInfoTask_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static BubbleViewInfoTask newInstance(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, @Nullable BubbleStackView bubbleStackView, @Nullable BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, BubbleViewInfoTask.Callback callback, BubblePositioner bubblePositioner, BubbleAppInfoProvider bubbleAppInfoProvider, Executor executor, Executor executor2, BubbleUserResolver bubbleUserResolver) {
        return new BubbleViewInfoTask(bubble, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, callback, bubblePositioner, bubbleAppInfoProvider, executor, executor2, bubbleUserResolver);
    }

    public BubbleViewInfoTask get(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, @Nullable BubbleStackView bubbleStackView, @Nullable BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, BubbleViewInfoTask.Callback callback) {
        return newInstance(bubble, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, callback, (BubblePositioner) this.positionerProvider.get(), (BubbleAppInfoProvider) this.appInfoProvider.get(), (Executor) this.mainExecutorProvider.get(), (Executor) this.bgExecutorProvider.get(), (BubbleUserResolver) this.userResolverProvider.get());
    }
}
