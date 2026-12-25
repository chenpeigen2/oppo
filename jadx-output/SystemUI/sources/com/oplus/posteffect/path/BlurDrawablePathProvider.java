package com.oplus.posteffect.path;

import android.graphics.Path;
import com.oplus.graphics.OplusPath;
import com.oplus.posteffect.drawable.BaseDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BlurDrawablePathProvider {
    void getPath(BaseDrawable baseDrawable, Path path, OplusPath oplusPath, Object obj, boolean z);
}
