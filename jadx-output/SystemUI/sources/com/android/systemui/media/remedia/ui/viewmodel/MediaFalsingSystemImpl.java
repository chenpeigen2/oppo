package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.plugins.FalsingManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaFalsingSystemImpl implements MediaFalsingSystem {
    private final FalsingManager falsingManager;

    public MediaFalsingSystemImpl(FalsingManager falsingManager) {
        this.falsingManager = falsingManager;
    }

    public final boolean isFalseTouch(int i) {
        return this.falsingManager.isFalseTouch(i);
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaFalsingSystem
    public void runIfNotFalseTap(int i, Function0 function0) {
        if (this.falsingManager.isFalseTap(i)) {
            return;
        }
        function0.invoke();
    }
}
