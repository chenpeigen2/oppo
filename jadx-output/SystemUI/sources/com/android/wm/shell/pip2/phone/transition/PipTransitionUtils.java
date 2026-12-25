package com.android.wm.shell.pip2.phone.transition;

import android.annotation.NonNull;
import android.app.PictureInPictureParams;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.internal.util.Preconditions;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipTransitionUtils {
    public static TransitionInfo.Change findFixedRotationChange(@NonNull TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getEndFixedRotation() != -1) {
                return change;
            }
        }
        return null;
    }

    public static TransitionInfo.Change getChangeByToken(TransitionInfo transitionInfo, WindowContainerToken windowContainerToken) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null && change.getTaskInfo().getToken().equals(windowContainerToken)) {
                return change;
            }
        }
        return null;
    }

    public static TransitionInfo.Change getDeferConfigActivityChange(TransitionInfo transitionInfo, @NonNull WindowContainerToken windowContainerToken) {
        TransitionInfo.Change changeByToken = getChangeByToken(transitionInfo, windowContainerToken);
        if (changeByToken == null) {
            return null;
        }
        TransitionInfo.Change change = changeByToken;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change2 != changeByToken && change2.getParent() != null && change2.getParent().equals(change.getContainer())) {
                if (change2.getTaskInfo() == null && change2.hasFlags(4194304)) {
                    return change2;
                }
                change = change2;
            }
        }
        return null;
    }

    public static int getFixedRotationDelta(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, @NonNull PipDisplayLayoutState pipDisplayLayoutState) {
        TransitionInfo.Change changeFindFixedRotationChange = findFixedRotationChange(transitionInfo);
        int startRotation = change.getStartRotation();
        if (change.getEndRotation() != -1 && startRotation != change.getEndRotation()) {
            return 0;
        }
        int endFixedRotation = changeFindFixedRotationChange != null ? changeFindFixedRotationChange.getEndFixedRotation() : pipDisplayLayoutState.getRotation();
        if (endFixedRotation == -1) {
            return 0;
        }
        return startRotation - endFixedRotation;
    }

    @NonNull
    public static SurfaceControl getLeash(TransitionInfo.Change change) {
        SurfaceControl leash = change.getLeash();
        Preconditions.checkNotNull(leash, "Leash is null for change=%s", new Object[]{change});
        return leash;
    }

    public static TransitionInfo.Change getPipChange(TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null && change.getTaskInfo().getWindowingMode() == 2) {
                return change;
            }
        }
        return null;
    }

    @NonNull
    public static PictureInPictureParams getPipParams(@NonNull TransitionInfo.Change change) {
        return change.getTaskInfo().pictureInPictureParams != null ? change.getTaskInfo().pictureInPictureParams : new PictureInPictureParams.Builder().build();
    }
}
