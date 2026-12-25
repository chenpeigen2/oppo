package com.android.systemui.selectiontoolbar.app.ui;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RemoteSelectionToolbar$sam$java_lang_Runnable$0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object function;

    public /* synthetic */ RemoteSelectionToolbar$sam$java_lang_Runnable$0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Function0) this.function).invoke();
                break;
            default:
                ((RemoteSelectionToolbar) this.function).setPanelsStatesAtRestingPosition();
                RemoteSelectionToolbar remoteSelectionToolbar = (RemoteSelectionToolbar) this.function;
                if (remoteSelectionToolbar.state == 1) {
                    remoteSelectionToolbar.callbackWrapper.onWidgetUpdated(((RemoteSelectionToolbar) this.function).createWidgetInfo());
                    break;
                }
                break;
        }
    }
}
