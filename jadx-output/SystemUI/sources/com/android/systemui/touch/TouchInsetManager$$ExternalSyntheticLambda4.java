package com.android.systemui.touch;

import com.android.systemui.touch.TouchInsetManager;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchInsetManager$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ TouchInsetManager f$0;
    public /* synthetic */ TouchInsetManager.TouchInsetSession f$1;
    public /* synthetic */ HashMap f$2;

    @Override // java.lang.Runnable
    public final void run() {
        TouchInsetManager touchInsetManager = this.f$0;
        TouchInsetManager.TouchInsetSession touchInsetSession = this.f$1;
        HashMap map = this.f$2;
        touchInsetManager.recycleRegions(touchInsetSession);
        touchInsetManager.mSessionRegions.put(touchInsetSession, map);
        touchInsetManager.updateTouchInsets();
    }
}
