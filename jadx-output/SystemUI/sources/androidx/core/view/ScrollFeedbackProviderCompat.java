package androidx.core.view;

import android.view.ScrollFeedbackProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrollFeedbackProviderCompat {
    public ScrollFeedbackProviderApi35Impl mImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScrollFeedbackProviderApi35Impl {
        public ScrollFeedbackProvider mProvider;
    }

    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.mImpl.mProvider.onScrollLimit(i, i2, i3, z);
    }
}
