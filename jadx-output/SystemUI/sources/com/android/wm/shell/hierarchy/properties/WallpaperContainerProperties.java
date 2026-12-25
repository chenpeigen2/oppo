package com.android.wm.shell.hierarchy.properties;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WallpaperContainerProperties extends ContainerProperties {
    public WallpaperContainerProperties() {
        super(0, 1, null);
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String getTypeName() {
        return LogUtil.TAG_WALLPAPER;
    }
}
