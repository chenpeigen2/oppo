package com.android.wm.shell.bubbles.bar;

import com.android.wm.shell.bubbles.logging.BubbleLogger;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleBarExpandedView_MembersInjector implements MembersInjector {
    private final Provider bubbleLoggerProvider;

    private BubbleBarExpandedView_MembersInjector(Provider provider) {
        this.bubbleLoggerProvider = provider;
    }

    public static MembersInjector create(Provider provider) {
        return new BubbleBarExpandedView_MembersInjector(provider);
    }

    public static void injectBubbleLogger(BubbleBarExpandedView bubbleBarExpandedView, BubbleLogger bubbleLogger) {
        bubbleBarExpandedView.bubbleLogger = bubbleLogger;
    }

    public void injectMembers(BubbleBarExpandedView bubbleBarExpandedView) {
        injectBubbleLogger(bubbleBarExpandedView, (BubbleLogger) this.bubbleLoggerProvider.get());
    }
}
