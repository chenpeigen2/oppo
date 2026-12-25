package com.android.systemui.media.controls.ui;

import com.android.systemui.media.controls.ui.view.GutsViewHolder;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MediaViewControllerExt {
    public Set<Integer> getBackgroundIds() {
        return MediaViewHolder.Companion.getBackgroundIds();
    }

    public Set<Integer> getGutsViewHolderIds() {
        return GutsViewHolder.Companion.getIds();
    }
}
