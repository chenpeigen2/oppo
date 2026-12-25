package com.android.systemui.navigationbar.gestural;

import android.graphics.Region;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.pip.Pip;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        switch (i) {
            case 0:
                edgeBackGestureHandler.mIsInPip = ((Boolean) obj).booleanValue();
                break;
            case 1:
                ((Pip) obj).removeOnIsInPipStateChangedListener(edgeBackGestureHandler.mOnIsInPipStateChangedListener);
                break;
            case 2:
                ((Pip) obj).addOnIsInPipStateChangedListener(edgeBackGestureHandler.mUiThreadContext.getExecutor(), edgeBackGestureHandler.mOnIsInPipStateChangedListener);
                break;
            case 3:
                ((DesktopMode) obj).addDesktopGestureExclusionRegionListener(edgeBackGestureHandler.mDesktopCornersChangedListener, edgeBackGestureHandler.mUiThreadContext.getExecutor());
                break;
            case 4:
                edgeBackGestureHandler.mGestureBlockingActivityRunning.set(((Boolean) obj).booleanValue());
                break;
            default:
                edgeBackGestureHandler.mDesktopModeExcludeRegion.set((Region) obj);
                break;
        }
    }
}
