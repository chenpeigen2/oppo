package com.android.systemui.qs.brightness;

import android.view.View;
import com.android.systemui.qs.brightness.MirrorController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BrightnessMirrorHandler$brightnessMirrorListener$1 implements MirrorController.BrightnessMirrorListener {
    public /* synthetic */ BrightnessMirrorHandler this$0;

    @Override // com.android.systemui.qs.brightness.MirrorController.BrightnessMirrorListener
    public final void onBrightnessMirrorReinflated(View view) {
        this.this$0.updateBrightnessMirror();
    }
}
