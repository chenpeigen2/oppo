package com.android.wm.shell.activityembedding;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransitionUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class ActivityEmbeddingAnimationAdapter {
    private static final int LAYER_NO_OVERRIDE = -1;
    final Animation mAnimation;
    final TransitionInfo.Change mChange;
    private final Rect mContentBounds;
    final Point mContentRelOffset;
    final SurfaceControl mLeash;
    final float[] mMatrix;
    private int mOverrideLayer;
    final Rect mRect;
    final Transformation mTransformation;
    final float[] mVecs;
    final Rect mWholeAnimationBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BoundsChangeAdapter extends ActivityEmbeddingAnimationAdapter {
        public BoundsChangeAdapter(Animation animation, TransitionInfo.Change change, TransitionInfo.Root root) {
            super(animation, change, root);
        }

        @Override // com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationAdapter
        public void onAnimationUpdateInner(SurfaceControl.Transaction transaction) {
            Matrix matrix = this.mTransformation.getMatrix();
            Point point = this.mContentRelOffset;
            matrix.postTranslate(point.x, point.y);
            transaction.setMatrix(this.mLeash, this.mTransformation.getMatrix(), this.mMatrix);
            transaction.setAlpha(this.mLeash, this.mTransformation.getAlpha());
            transaction.setWindowCrop(this.mLeash, this.mWholeAnimationBounds.width(), this.mWholeAnimationBounds.height());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SnapshotAdapter extends ActivityEmbeddingAnimationAdapter {
        public SnapshotAdapter(Animation animation, TransitionInfo.Change change, SurfaceControl surfaceControl, TransitionInfo.Root root) {
            super(animation, change, surfaceControl, change.getEndAbsBounds(), root);
        }

        @Override // com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationAdapter
        public void onAnimationEnd(SurfaceControl.Transaction transaction) {
            super.onAnimationEnd(transaction);
            if (this.mLeash.isValid()) {
                transaction.remove(this.mLeash);
            }
        }

        @Override // com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationAdapter
        public void onAnimationUpdateInner(SurfaceControl.Transaction transaction) {
            this.mTransformation.getMatrix().postTranslate(0.0f, 0.0f);
            transaction.setMatrix(this.mLeash, this.mTransformation.getMatrix(), this.mMatrix);
            transaction.setAlpha(this.mLeash, this.mTransformation.getAlpha());
        }
    }

    public ActivityEmbeddingAnimationAdapter(Animation animation, TransitionInfo.Change change, SurfaceControl surfaceControl, Rect rect, TransitionInfo.Root root) {
        Rect rect2 = new Rect();
        this.mWholeAnimationBounds = rect2;
        Rect rect3 = new Rect();
        this.mContentBounds = rect3;
        Point point = new Point();
        this.mContentRelOffset = point;
        this.mTransformation = new Transformation();
        this.mMatrix = new float[9];
        this.mVecs = new float[4];
        this.mRect = new Rect();
        this.mOverrideLayer = -1;
        this.mAnimation = animation;
        this.mChange = change;
        this.mLeash = surfaceControl;
        rect2.set(rect);
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (change.getParent() != null) {
            point.set(change.getEndRelOffset());
        } else {
            Point offset = root.getOffset();
            point.set(endAbsBounds.left - offset.x, endAbsBounds.top - offset.y);
        }
        if (!TransitionUtil.isClosingType(change.getMode())) {
            rect3.set(change.getEndAbsBounds());
        } else {
            rect3.set(startAbsBounds);
            point.offset(startAbsBounds.left - endAbsBounds.left, startAbsBounds.top - endAbsBounds.top);
        }
    }

    public final long getDurationHint() {
        return this.mAnimation.computeDurationHint();
    }

    public void onAnimationEnd(SurfaceControl.Transaction transaction) {
        onAnimationUpdate(transaction, this.mAnimation.getDuration());
        if (this.mAnimation.getExtensionEdges() != 0) {
            transaction.setEdgeExtensionEffect(this.mLeash, 0);
        }
    }

    public final void onAnimationUpdate(SurfaceControl.Transaction transaction, long j) {
        this.mTransformation.clear();
        Animation animation = this.mAnimation;
        animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
        onAnimationUpdateInner(transaction);
    }

    public void onAnimationUpdateInner(SurfaceControl.Transaction transaction) {
        if (this.mAnimation.getExtensionEdges() != 0 && (!this.mChange.hasFlags(4) || this.mChange.getActivityComponent() == null)) {
            transaction.setEdgeExtensionEffect(this.mLeash, this.mAnimation.getExtensionEdges());
        }
        Matrix matrix = this.mTransformation.getMatrix();
        Point point = this.mContentRelOffset;
        matrix.postTranslate(point.x, point.y);
        transaction.setMatrix(this.mLeash, this.mTransformation.getMatrix(), this.mMatrix);
        transaction.setAlpha(this.mLeash, this.mTransformation.getAlpha());
        int iRound = Math.round(this.mMatrix[2]);
        int iRound2 = Math.round(this.mMatrix[5]);
        Rect rect = new Rect(this.mContentBounds);
        Point point2 = this.mContentRelOffset;
        rect.offset(iRound - point2.x, iRound2 - point2.y);
        int i = rect.left;
        int i2 = rect.top;
        if (!rect.intersect(this.mWholeAnimationBounds)) {
            transaction.setAlpha(this.mLeash, 0.0f);
        } else if (this.mAnimation.getExtensionEdges() != 0) {
            rect.union(this.mContentBounds);
        }
        rect.offset(-i, -i2);
        if (OplusActivityEmbeddingAnimationRunner.getInstance().shouldResetCropAnimLeashInEmbedding(this.mChange)) {
            rect.set(new Rect());
        }
        transaction.setCrop(this.mLeash, rect);
    }

    public final void overrideLayer(int i) {
        this.mOverrideLayer = i;
    }

    public final void prepareForFirstFrame(SurfaceControl.Transaction transaction) {
        transaction.show(this.mLeash);
        int i = this.mOverrideLayer;
        if (i != -1) {
            transaction.setLayer(this.mLeash, i);
        }
        this.mAnimation.getTransformationAt(0.0f, this.mTransformation);
        onAnimationUpdateInner(transaction);
    }

    public ActivityEmbeddingAnimationAdapter(Animation animation, TransitionInfo.Change change, TransitionInfo.Root root) {
        this(animation, change, change.getLeash(), change.getEndAbsBounds(), root);
    }
}
