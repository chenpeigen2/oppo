package com.oplus.systemui.plugins.qs.dagger;

import android.content.Context;
import android.os.Handler;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SeparateQsGuideComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        SeparateQsGuideComponent build();

        Builder inject(Context context);

        Builder inject(Handler handler);
    }

    OplusQsGuideSpiritualManager getGuideManager();
}
