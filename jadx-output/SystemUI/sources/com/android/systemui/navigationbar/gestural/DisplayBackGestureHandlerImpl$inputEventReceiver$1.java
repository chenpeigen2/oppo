package com.android.systemui.navigationbar.gestural;

import android.view.InputEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayBackGestureHandlerImpl$inputEventReceiver$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ DisplayBackGestureHandlerImpl this$0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        Function1 function1 = this.this$0.onInputEvent;
        inputEvent.getClass();
        function1.invoke(inputEvent);
    }
}
