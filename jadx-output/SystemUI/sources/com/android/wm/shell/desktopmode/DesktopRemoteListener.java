package com.android.wm.shell.desktopmode;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.transition.TransitionStateHolder;
import com.android.wm.shell.dagger.DynamicOverride;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellController;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class DesktopRemoteListener {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopRemoteListener";
    private DesktopRepository.DeskChangeListener deskChangeListener;
    private final ShellExecutor mainExecutor;
    private SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> remoteListener;
    private final ShellController shellController;
    private final TransitionStateHolder transitionStateHolder;
    private final DesktopUserRepositories userRepositories;
    private final DesktopRepository.VisibleTasksListener visibleTasksListener = new DesktopRepository.VisibleTasksListener() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$visibleTasksListener$1
        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.VisibleTasksListener
        public void onTasksVisibilityChanged(final int i, final int i2) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(DesktopRemoteListener.TAG, ": onVisibilityChanged display=%d visible=%d"), new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
            SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.remoteListener;
            if (singleInstanceRemoteListener != null) {
                singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$visibleTasksListener$1$onTasksVisibilityChanged$1
                    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                    public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                        iDesktopTaskListener.onTasksVisibilityChanged(i, i2);
                    }
                });
            }
        }
    };

    public DesktopRemoteListener(@ShellMainThread ShellExecutor shellExecutor, @DynamicOverride DesktopUserRepositories desktopUserRepositories, ShellController shellController, TransitionStateHolder transitionStateHolder) {
        this.mainExecutor = shellExecutor;
        this.userRepositories = desktopUserRepositories;
        this.shellController = shellController;
        this.transitionStateHolder = transitionStateHolder;
    }

    private final DesktopRepository.DeskChangeListener createDeskChangeListener() {
        return new DesktopRepository.DeskChangeListener() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener.createDeskChangeListener.1
            @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
            public void onActiveDeskChanged(final int i, final int i2, final int i3) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(DesktopRemoteListener.TAG, ": onActiveDeskChanged display=%d new=%d old=%d"), new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
                SingleInstanceRemoteListener singleInstanceRemoteListener = DesktopRemoteListener.this.remoteListener;
                if (singleInstanceRemoteListener != null) {
                    singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$createDeskChangeListener$1$onActiveDeskChanged$1
                        @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                        public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                            iDesktopTaskListener.onActiveDeskChanged(i, i2, i3);
                        }
                    });
                }
            }

            @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
            public void onCanCreateDesksChanged(final boolean z) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(DesktopRemoteListener.TAG, ": onCanCreateDesksChanged canCreateDesks=%b"), new Object[]{Boolean.valueOf(z)});
                SingleInstanceRemoteListener singleInstanceRemoteListener = DesktopRemoteListener.this.remoteListener;
                if (singleInstanceRemoteListener != null) {
                    singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$createDeskChangeListener$1$onCanCreateDesksChanged$1
                        @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                        public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                            iDesktopTaskListener.onCanCreateDesksChanged(z);
                        }
                    });
                }
            }

            @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
            public void onDeskAdded(final int i, final int i2) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(DesktopRemoteListener.TAG, ": onDeskAdded display=%d deskId=%d"), new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
                SingleInstanceRemoteListener singleInstanceRemoteListener = DesktopRemoteListener.this.remoteListener;
                if (singleInstanceRemoteListener != null) {
                    singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$createDeskChangeListener$1$onDeskAdded$1
                        @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                        public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                            iDesktopTaskListener.onDeskAdded(i, i2);
                        }
                    });
                }
            }

            @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
            public void onDeskRemoved(final int i, final int i2) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(DesktopRemoteListener.TAG, ": onDeskRemoved display=%d deskId=%d"), new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
                SingleInstanceRemoteListener singleInstanceRemoteListener = DesktopRemoteListener.this.remoteListener;
                if (singleInstanceRemoteListener != null) {
                    singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$createDeskChangeListener$1$onDeskRemoved$1
                        @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                        public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                            iDesktopTaskListener.onDeskRemoved(i, i2);
                        }
                    });
                }
            }

            @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
            public void onTaskAppearingInDesk(final int i, final int i2, final int i3) {
                if (DesktopRemoteListener.this.shellController.isOverviewVisible(i2) && !DesktopRemoteListener.this.transitionStateHolder.isRecentsTransitionRunning()) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(DesktopRemoteListener.TAG, ": onTaskAppearingInDesk taskId=%d displayId=%d deskId=%d"), new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
                    SingleInstanceRemoteListener singleInstanceRemoteListener = DesktopRemoteListener.this.remoteListener;
                    if (singleInstanceRemoteListener != null) {
                        singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener$createDeskChangeListener$1$onTaskAppearingInDesk$1
                            @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                            public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                                iDesktopTaskListener.onTaskAppearingInDeskWithOverviewShowing(i, i2, i3);
                            }
                        });
                    }
                }
            }
        };
    }

    public final void onEnterDesktopModeTransitionStarted(final int i) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(TAG, ": onEnterDesktopModeTransitionStarted transitionTime=%d remoteListener running=%b"), new Object[]{Integer.valueOf(i), Boolean.valueOf(this.remoteListener != null)});
        SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener = this.remoteListener;
        if (singleInstanceRemoteListener != null) {
            singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener.onEnterDesktopModeTransitionStarted.1
                @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                    iDesktopTaskListener.onEnterDesktopModeTransitionStarted(i);
                }
            });
        }
    }

    public final void onExitDesktopModeTransitionStarted(final int i, final boolean z) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(TAG, ": onExitDesktopModeTransitionStarted transitionTime=%d shouldEndUpAtHome=%b  remoteListener running=%b"), new Object[]{Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(this.remoteListener != null)});
        SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener = this.remoteListener;
        if (singleInstanceRemoteListener != null) {
            singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener.onExitDesktopModeTransitionStarted.1
                @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                    iDesktopTaskListener.onExitDesktopModeTransitionStarted(i, z);
                }
            });
        }
    }

    public final void onTaskbarCornerRoundingUpdate(final boolean z, final int i) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(TAG, ": onTaskbarCornerRoundingUpdate doesAnyTaskRequireTaskbarRounding=%b, displayId=%d"), new Object[]{Boolean.valueOf(z), Integer.valueOf(i)});
        SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener = this.remoteListener;
        if (singleInstanceRemoteListener != null) {
            singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopRemoteListener.onTaskbarCornerRoundingUpdate.1
                @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                    iDesktopTaskListener.onTaskbarCornerRoundingUpdate(z, i);
                }
            });
        }
    }

    public final void register(SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener) {
        this.remoteListener = singleInstanceRemoteListener;
        if (this.deskChangeListener == null) {
            this.deskChangeListener = createDeskChangeListener();
        }
        DesktopRepository current = this.userRepositories.getCurrent();
        DesktopRepository.DeskChangeListener deskChangeListener = this.deskChangeListener;
        if (deskChangeListener == null) {
            deskChangeListener = null;
        }
        current.addDeskChangeListener(deskChangeListener, this.mainExecutor);
        current.addVisibleTasksListener(this.visibleTasksListener, this.mainExecutor);
    }

    public final void unregister() {
        if (this.deskChangeListener != null) {
            DesktopRepository current = this.userRepositories.getCurrent();
            DesktopRepository.DeskChangeListener deskChangeListener = this.deskChangeListener;
            if (deskChangeListener == null) {
                deskChangeListener = null;
            }
            current.removeDeskChangeListener(deskChangeListener);
        } else {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, Bundler$$ExternalSyntheticOutline0.m(TAG, ": unregister() invoked with uninitialized deskChangeListener"), new Object[0]);
        }
        this.userRepositories.getCurrent().removeVisibleTasksListener(this.visibleTasksListener);
        this.remoteListener = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
