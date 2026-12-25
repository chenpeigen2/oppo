package com.oplus.systemui.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardBottomAreaController$initStudySpace$1 implements View.OnClickListener {
    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusKeyguardStudySpace.Companion.getInstance().launchStudySpaceApp(this.this$0.context);
    }
}
