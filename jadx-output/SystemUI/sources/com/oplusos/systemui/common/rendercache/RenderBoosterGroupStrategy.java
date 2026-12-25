package com.oplusos.systemui.common.rendercache;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface RenderBoosterGroupStrategy {
    int getTotalFrames();

    int getViewsPerGroup();

    List<List<RenderBooster>> partition(List<RenderBooster> list);
}
