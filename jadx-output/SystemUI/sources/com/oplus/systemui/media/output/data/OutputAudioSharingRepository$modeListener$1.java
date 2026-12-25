package com.oplus.systemui.media.output.data;

import android.media.AudioManager;
import com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OutputAudioSharingRepository$modeListener$1 implements AudioManager.OnModeChangedListener {
    public /* synthetic */ OutputAudioSharingRepository this$0;

    @Override // android.media.AudioManager.OnModeChangedListener
    public final void onModeChanged(int i) {
        this.this$0.phoneMode = i;
        OplusMediaOutputSwitchingPage.OnDataChangeListener listener = this.this$0.getListener();
        if (listener != null) {
            OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = ((OplusMediaOutputSwitchingPage.AnonymousClass2) listener).this$0;
            OplusMediaOutputSwitchingPage.AnonymousClass2.AnonymousClass1 anonymousClass1 = new OplusMediaOutputSwitchingPage.AnonymousClass2.AnonymousClass1(0);
            anonymousClass1.this$0 = oplusMediaOutputSwitchingPage;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        }
    }
}
