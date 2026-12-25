package com.android.wm.shell.bubbles;

import android.annotation.Nullable;
import android.content.Context;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleViewInfoTask_Factory_Impl implements BubbleViewInfoTask.Factory {
    private final C1784BubbleViewInfoTask_Factory delegateFactory;

    public BubbleViewInfoTask_Factory_Impl(C1784BubbleViewInfoTask_Factory c1784BubbleViewInfoTask_Factory) {
        this.delegateFactory = c1784BubbleViewInfoTask_Factory;
    }

    public static Provider create(C1784BubbleViewInfoTask_Factory c1784BubbleViewInfoTask_Factory) {
        return new InstanceFactory(new BubbleViewInfoTask_Factory_Impl(c1784BubbleViewInfoTask_Factory));
    }

    public static dagger.internal.Provider createFactoryProvider(C1784BubbleViewInfoTask_Factory c1784BubbleViewInfoTask_Factory) {
        return new InstanceFactory(new BubbleViewInfoTask_Factory_Impl(c1784BubbleViewInfoTask_Factory));
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Factory
    public BubbleViewInfoTask create(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, @Nullable BubbleStackView bubbleStackView, @Nullable BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, BubbleViewInfoTask.Callback callback) {
        return this.delegateFactory.get(bubble, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, callback);
    }
}
