package com.android.wm.shell.windowdecor;

import android.app.assist.AssistContent;
import com.android.wm.shell.apptoweb.AssistContentRequester;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda8 implements AssistContentRequester.Callback {
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    @Override // com.android.wm.shell.apptoweb.AssistContentRequester.Callback
    public final void onAssistContentAvailable(AssistContent assistContent) {
        this.f$0.onAssistContentReceived(assistContent);
    }
}
