package com.android.systemui.unfold.compat;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.unfold.updates.FoldProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScreenSizeFoldProvider implements FoldProvider {
    private List<FoldProvider.FoldCallback> callbacks = new ArrayList();
    public boolean isFolded;

    public ScreenSizeFoldProvider(Context context) {
        onConfigurationChange(context.getResources().getConfiguration());
    }

    public final void onConfigurationChange(Configuration configuration) {
        boolean z = configuration.smallestScreenWidthDp < 600;
        if (z == this.isFolded) {
            return;
        }
        this.isFolded = z;
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((FoldProvider.FoldCallback) it.next()).onFoldUpdated(this.isFolded);
        }
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider
    public void registerCallback(FoldProvider.FoldCallback foldCallback, Executor executor) {
        this.callbacks.add(foldCallback);
        foldCallback.onFoldUpdated(this.isFolded);
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider
    public void unregisterCallback(FoldProvider.FoldCallback foldCallback) {
        this.callbacks.remove(foldCallback);
    }
}
