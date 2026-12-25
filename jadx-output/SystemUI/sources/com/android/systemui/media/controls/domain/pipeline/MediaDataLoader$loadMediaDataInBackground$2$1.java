package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.shared.model.MediaButton;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaDataLoader$loadMediaDataInBackground$2$1 implements Callable {
    public /* synthetic */ MediaButton $semanticActions;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return "loadMediaDataInBackground Semantic actions: " + this.$semanticActions;
    }
}
