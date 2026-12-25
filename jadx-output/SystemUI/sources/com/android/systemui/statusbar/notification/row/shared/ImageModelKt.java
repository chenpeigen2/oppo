package com.android.systemui.statusbar.notification.row.shared;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ImageModelKt {
    public static final boolean isNullOrEmpty(ImageModel imageModel) {
        return imageModel == null || imageModel.getDrawable() == null;
    }
}
