package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface RowImageInflater {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final RowImageInflater newInstance(ImageModelIndex imageModelIndex, boolean z) {
            return new RowImageInflaterImpl(imageModelIndex, z);
        }
    }

    static RowImageInflater newInstance(ImageModelIndex imageModelIndex, boolean z) {
        return Companion.newInstance(imageModelIndex, z);
    }

    ImageModelIndex getNewImageIndex();

    void loadImagesSynchronously(Context context);

    String toDebugString();

    ImageModelProvider useForContentModel();
}
