package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.os.Handler;
import android.view.SurfaceControl;
import com.android.internal.jank.InteractionJankMonitor;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipInteractionHandler {
    private static final long DEFAULT_TIMEOUT_MS = 4000;
    public static final int INTERACTION_BOUNDS_CHANGE_TRANSITION = 4;
    public static final int INTERACTION_DRAG_PIP = 6;
    public static final int INTERACTION_ENTER_PIP = 2;
    public static final int INTERACTION_EXIT_PIP = 0;
    public static final int INTERACTION_EXIT_PIP_TO_SPLIT = 1;
    public static final int INTERACTION_FLING_TO_SNAP_PIP = 7;
    public static final int INTERACTION_PINCHING_PIP = 5;
    public static final int INTERACTION_REMOVE_PIP = 3;
    private final Context mContext;
    private final Handler mHandler;
    private final InteractionJankMonitor mInteractionJankMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface Interaction {
    }

    public PipInteractionHandler(Context context, Handler handler, InteractionJankMonitor interactionJankMonitor) {
        this.mContext = context;
        this.mHandler = handler;
        this.mInteractionJankMonitor = interactionJankMonitor;
    }

    public static String pipInteractionToString(int i) {
        switch (i) {
            case 0:
                return "EXIT_PIP";
            case 1:
                return "EXIT_PIP_TO_SPLIT";
            case 2:
                return "ENTER_PIP";
            case 3:
                return "REMOVE_PIP";
            case 4:
                return "BOUNDS_CHANGE_TRANSITION";
            case 5:
                return "PINCHING_PIP";
            case 6:
                return "DRAG_PIP";
            case 7:
                return "FLING_TO_SNAP_PIP";
            default:
                return "";
        }
    }

    public void begin(SurfaceControl surfaceControl, int i) {
        this.mInteractionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withSurface(35, this.mContext, surfaceControl, this.mHandler).setTag(pipInteractionToString(i)).setTimeout(DEFAULT_TIMEOUT_MS));
    }

    public void end() {
        this.mInteractionJankMonitor.end(35);
    }
}
