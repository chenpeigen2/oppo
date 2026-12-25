package com.android.systemui.desktop;

import com.android.wm.shell.desktopmode.data.DesktopRepository;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DesktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1 implements DesktopRepository.DeskChangeListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ DesktopModeRepository this$0;

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onActiveDeskChanged(int i, int i2, int i3) {
        DesktopModeRepository desktopModeRepository = this.this$0;
        if (desktopModeRepository.isDisplayInDesktopMode(i) != null) {
            this.$$this$callbackFlow.mo11133trySendJP2dKIU(desktopModeRepository.displayDesktopState);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onCanCreateDesksChanged(boolean z) {
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onDeskAdded(int i, int i2) {
        DesktopModeRepository desktopModeRepository = this.this$0;
        if (desktopModeRepository.isDisplayInDesktopMode(i) != null) {
            this.$$this$callbackFlow.mo11133trySendJP2dKIU(desktopModeRepository.displayDesktopState);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onDeskRemoved(int i, int i2) {
        DesktopModeRepository desktopModeRepository = this.this$0;
        if (desktopModeRepository.isDisplayInDesktopMode(i) != null) {
            this.$$this$callbackFlow.mo11133trySendJP2dKIU(desktopModeRepository.displayDesktopState);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onTaskAppearingInDesk(int i, int i2, int i3) {
    }
}
