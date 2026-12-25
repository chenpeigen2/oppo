package com.android.wm.shell.transition;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class MergeTransitionHelper {
    private static final int BUCKET_CHANGING = 200;
    private static final int BUCKET_CLOSING = 100;
    private static final int BUCKET_LAYER_SIZE = 100;
    private static final int BUCKET_OPENING = 300;
    private static final int BUCKET_OVERLAY = 400;
    private static final int BUCKET_WALLPAPER = 0;
    private static final int KNOWN_MERGEABLE_FLAGS = 77872;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class StateToRectAnimation extends Animation {
        private final Rect mEndRect;
        private final RectF mStartRect;

        public StateToRectAnimation(WindowAnimationState windowAnimationState, Rect rect, int i, Interpolator interpolator) {
            this.mStartRect = windowAnimationState.bounds;
            this.mEndRect = rect;
            setDuration(i);
            setInterpolator(interpolator);
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            RectF rectF = this.mStartRect;
            float f2 = rectF.left;
            Rect rect = this.mEndRect;
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.left, f2, f, f2);
            float f3 = rectF.top;
            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.top, f3, f, f3);
            float fWidth = ((this.mEndRect.width() - this.mStartRect.width()) * f) + rectF.width();
            float fHeight = ((this.mEndRect.height() - this.mStartRect.height()) * f) + this.mStartRect.height();
            float fWidth2 = fWidth / this.mEndRect.width();
            float fHeight2 = fHeight / this.mEndRect.height();
            transformation.getMatrix().setScale(fWidth2, fHeight2);
            transformation.getMatrix().postTranslate(fM, fM2);
            transformation.setAlpha(1.0f);
            if ((f == 0.0f || f == 1.0f) && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4079524964423710161L, 10922L, Double.valueOf(f), Double.valueOf(fM), Double.valueOf(fM2), Double.valueOf(fWidth), Double.valueOf(fHeight), Double.valueOf(fWidth2), Double.valueOf(fHeight2));
            }
        }
    }

    public static void arrangeStartTransactionLayers(TransitionInfo transitionInfo, List<TransitionInfo.Change> list, SurfaceControl.Transaction transaction) {
        for (int i = 0; i < transitionInfo.getRootCount(); i++) {
            transaction.show(transitionInfo.getRoot(i).getLeash());
        }
        for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
            int zBucket = getZBucket(change) + i2;
            if (!list.contains(change) || !TransitionUtil.isClosingType(change.getMode())) {
                transaction.reparent(change.getLeash(), TransitionUtil.getRootFor(change, transitionInfo).getLeash());
                transaction.setLayer(change.getLeash(), zBucket);
                transaction.show(change.getLeash());
            }
        }
    }

    public static boolean canCreateMergeAnimation(TransitionInfo transitionInfo) {
        if ((transitionInfo.getFlags() & (-77873)) != 0) {
            return false;
        }
        int type = transitionInfo.getType();
        return type == 2 || type == 4 || type == 1 || type == 3;
    }

    public static ArrayMap<WindowAnimation, TransitionInfo.Change> getMergeConflicts(List<WindowAnimation> list, TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayMap<WindowAnimation, TransitionInfo.Change> arrayMap = new ArrayMap<>();
        for (int i = 0; i < list.size(); i++) {
            WindowAnimation windowAnimation = list.get(i);
            WindowContainerToken container = windowAnimation.mChange.getContainer();
            if (container != null) {
                for (int i2 = 0; i2 < changes.size(); i2++) {
                    TransitionInfo.Change change = (TransitionInfo.Change) changes.get(i2);
                    WindowContainerToken container2 = change.getContainer();
                    if (container2 != null && TransitionInfo.isIndependent(change, transitionInfo) && container2.equals(container)) {
                        arrayMap.put(windowAnimation, change);
                    }
                }
            }
        }
        return arrayMap;
    }

    private static int getZBucket(TransitionInfo.Change change) {
        if (change.hasFlags(2)) {
            return 0;
        }
        if (change.hasFlags(16777216)) {
            return 400;
        }
        int mode = change.getMode();
        if (mode == 1) {
            return 300;
        }
        if (mode == 2) {
            return 100;
        }
        if (mode != 3) {
            return mode != 4 ? 200 : 100;
        }
        return 300;
    }
}
