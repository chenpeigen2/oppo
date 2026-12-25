package com.android.systemui.statusbar.phone;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.notetask.NoteTaskController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda28 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda28(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CentralSurfacesImpl centralSurfacesImpl = this.f$0;
                centralSurfacesImpl.mTopUiController.setRequestTopUi(this.f$1, this.f$2);
                break;
            default:
                CentralSurfacesImpl centralSurfacesImpl2 = this.f$0;
                boolean z = this.f$1;
                String str = this.f$2;
                UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
                centralSurfacesImpl2.updateScrimController();
                ((NoteTaskController) centralSurfacesImpl2.mNoteTaskControllerLazy.get()).onBubbleExpandChanged(z, str);
                break;
        }
    }
}
