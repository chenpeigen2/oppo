package com.android.systemui.statusbar.notification;

import android.util.Pools;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.MessagingImageMessage;
import com.android.internal.widget.MessagingPropertyAnimator;
import com.android.internal.widget.ViewClippingUtil;
import com.android.systemui.R;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class TransformState {
    public boolean mAlignEnd;
    public boolean mSameAsAny;
    public TransformInfo mTransformInfo;
    public View mTransformedView;
    public static final Pools.SimplePool sInstancePool = new Pools.SimplePool(40);
    public static final AnonymousClass1 CLIPPING_PARAMETERS = new AnonymousClass1();
    public final int[] mOwnPosition = new int[2];
    public float mTransformationEndY = -1.0f;
    public float mTransformationEndX = -1.0f;
    public Interpolator mDefaultInterpolator = Interpolators.FAST_OUT_SLOW_IN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.TransformState$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ViewClippingUtil.ClippingParameters {
        public final void onClippingStateChanged(View view, boolean z) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (z) {
                    expandableNotificationRow.setClipToActualHeight(true);
                } else if (expandableNotificationRow.isChildInGroup()) {
                    expandableNotificationRow.setClipToActualHeight(false);
                }
            }
        }

        public final boolean shouldFinish(View view) {
            if (view instanceof ExpandableNotificationRow) {
                return !((ExpandableNotificationRow) view).isChildInGroup();
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface TransformInfo {
    }

    public static TransformState createFrom(View view, TransformInfo transformInfo) {
        if (view instanceof TextView) {
            TextViewTransformState textViewTransformState = (TextViewTransformState) TextViewTransformState.sInstancePool.acquire();
            if (textViewTransformState == null) {
                textViewTransformState = new TextViewTransformState();
            }
            textViewTransformState.initFrom(view, transformInfo);
            return textViewTransformState;
        }
        if (view.getId() == 16908802) {
            ActionListTransformState actionListTransformState = (ActionListTransformState) ActionListTransformState.sInstancePool.acquire();
            if (actionListTransformState == null) {
                actionListTransformState = new ActionListTransformState();
            }
            actionListTransformState.initFrom(view, transformInfo);
            return actionListTransformState;
        }
        if (view.getId() == 16909434) {
            MessagingLayoutTransformState messagingLayoutTransformState = (MessagingLayoutTransformState) MessagingLayoutTransformState.sInstancePool.acquire();
            if (messagingLayoutTransformState == null) {
                messagingLayoutTransformState = new MessagingLayoutTransformState();
                messagingLayoutTransformState.mGroupMap = new HashMap();
            }
            messagingLayoutTransformState.initFrom(view, transformInfo);
            return messagingLayoutTransformState;
        }
        if (view instanceof MessagingImageMessage) {
            MessagingImageTransformState messagingImageTransformState = (MessagingImageTransformState) MessagingImageTransformState.sInstancePool.acquire();
            if (messagingImageTransformState == null) {
                messagingImageTransformState = new MessagingImageTransformState();
            }
            messagingImageTransformState.initFrom(view, transformInfo);
            return messagingImageTransformState;
        }
        if (view instanceof ImageView) {
            ImageTransformState imageTransformState = (ImageTransformState) ImageTransformState.sInstancePool.acquire();
            if (imageTransformState == null) {
                imageTransformState = new ImageTransformState();
            }
            imageTransformState.initFrom(view, transformInfo);
            return imageTransformState;
        }
        if (view instanceof ProgressBar) {
            ProgressTransformState progressTransformState = (ProgressTransformState) ProgressTransformState.sInstancePool.acquire();
            if (progressTransformState == null) {
                progressTransformState = new ProgressTransformState();
            }
            progressTransformState.initFrom(view, transformInfo);
            return progressTransformState;
        }
        TransformState transformState = (TransformState) sInstancePool.acquire();
        if (transformState == null) {
            transformState = new TransformState();
        }
        transformState.initFrom(view, transformInfo);
        return transformState;
    }

    private float getFixTranslationY() {
        Object tag = this.mTransformedView.getTag(R.id.fix_translation_y);
        if (tag instanceof Float) {
            return ((Float) tag).floatValue();
        }
        return 0.0f;
    }

    public static void setClippingDeactivated(View view, boolean z) {
        ViewClippingUtil.setClippingDeactivated(view, z, CLIPPING_PARAMETERS);
    }

    public final void abortTransformation() {
        View view = this.mTransformedView;
        Float fValueOf = Float.valueOf(-1.0f);
        view.setTag(R.id.transformation_start_x_tag, fValueOf);
        this.mTransformedView.setTag(R.id.transformation_start_y_tag, fValueOf);
        this.mTransformedView.setTag(R.id.transformation_start_scale_x_tag, fValueOf);
        this.mTransformedView.setTag(R.id.transformation_start_scale_y_tag, fValueOf);
    }

    public void appear(TransformableView transformableView, float f) {
        if (f == 0.0f) {
            prepareFadeIn();
        }
        CrossFadeHelper.fadeIn(this.mTransformedView, f, true);
    }

    public void disappear(TransformableView transformableView, float f) {
        CrossFadeHelper.fadeOut(this.mTransformedView, f, true);
    }

    public final void ensureVisible() {
        if (this.mTransformedView.getVisibility() == 4 || this.mTransformedView.getAlpha() != 1.0f) {
            this.mTransformedView.setAlpha(1.0f);
            this.mTransformedView.setVisibility(0);
        }
    }

    public int getBaseline() {
        return 0;
    }

    public int getContentHeight() {
        return this.mTransformedView.getHeight();
    }

    public int getContentWidth() {
        return this.mTransformedView.getWidth();
    }

    public int[] getLaidOutLocationOnScreen() {
        int[] locationOnScreen = getLocationOnScreen();
        locationOnScreen[0] = (int) (locationOnScreen[0] - this.mTransformedView.getTranslationX());
        locationOnScreen[1] = (int) (locationOnScreen[1] - this.mTransformedView.getTranslationY());
        return locationOnScreen;
    }

    public int[] getLocationOnScreen() {
        View view = this.mTransformedView;
        int[] iArr = this.mOwnPosition;
        view.getLocationOnScreen(iArr);
        iArr[0] = (int) (iArr[0] - (this.mTransformedView.getPivotX() * (1.0f - this.mTransformedView.getScaleX())));
        int pivotY = (int) (iArr[1] - (this.mTransformedView.getPivotY() * (1.0f - this.mTransformedView.getScaleY())));
        iArr[1] = pivotY;
        iArr[1] = pivotY - (MessagingPropertyAnimator.getTop(this.mTransformedView) - MessagingPropertyAnimator.getLayoutTop(this.mTransformedView));
        return iArr;
    }

    public float getTransformationStartScaleX() {
        Object tag = this.mTransformedView.getTag(R.id.transformation_start_scale_x_tag);
        if (tag == null) {
            return -1.0f;
        }
        return ((Float) tag).floatValue();
    }

    public float getTransformationStartScaleY() {
        Object tag = this.mTransformedView.getTag(R.id.transformation_start_scale_y_tag);
        if (tag == null) {
            return -1.0f;
        }
        return ((Float) tag).floatValue();
    }

    public float getTransformationStartX() {
        Object tag = this.mTransformedView.getTag(R.id.transformation_start_x_tag);
        if (tag == null) {
            return -1.0f;
        }
        return ((Float) tag).floatValue();
    }

    public float getTransformationStartY() {
        Object tag = this.mTransformedView.getTag(R.id.transformation_start_y_tag);
        if (tag == null) {
            return -1.0f;
        }
        return ((Float) tag).floatValue();
    }

    public View getTransformedView() {
        return this.mTransformedView;
    }

    public void initFrom(View view, TransformInfo transformInfo) {
        this.mTransformedView = view;
        this.mTransformInfo = transformInfo;
        this.mAlignEnd = Boolean.TRUE.equals(view.getTag(R.id.align_transform_end_tag));
    }

    public void prepareFadeIn() {
        resetTransformedView();
    }

    public void recycle() {
        reset();
        if (getClass() == TransformState.class) {
            sInstancePool.release(this);
        }
    }

    public void reset() {
        this.mTransformedView = null;
        this.mTransformInfo = null;
        this.mSameAsAny = false;
        this.mTransformationEndX = -1.0f;
        this.mTransformationEndY = -1.0f;
        this.mAlignEnd = false;
        this.mDefaultInterpolator = Interpolators.FAST_OUT_SLOW_IN;
    }

    public void resetTransformedView() {
        this.mTransformedView.setTranslationX(0.0f);
        this.mTransformedView.setTranslationY(getFixTranslationY());
        this.mTransformedView.setScaleX(1.0f);
        this.mTransformedView.setScaleY(1.0f);
        setClippingDeactivated(this.mTransformedView, false);
        abortTransformation();
    }

    public boolean sameAs(TransformState transformState) {
        return this.mSameAsAny;
    }

    public void setDefaultInterpolator(Interpolator interpolator) {
        this.mDefaultInterpolator = interpolator;
    }

    public void setIsSameAsAnyView(boolean z) {
        this.mSameAsAny = z;
    }

    public void setTransformationEndX(float f) {
        this.mTransformationEndX = f;
    }

    public void setTransformationEndY(float f) {
        this.mTransformationEndY = f;
    }

    public void setTransformationStartScaleX(float f) {
        this.mTransformedView.setTag(R.id.transformation_start_scale_x_tag, Float.valueOf(f));
    }

    public void setTransformationStartScaleY(float f) {
        this.mTransformedView.setTag(R.id.transformation_start_scale_y_tag, Float.valueOf(f));
    }

    public void setTransformationStartX(float f) {
        this.mTransformedView.setTag(R.id.transformation_start_x_tag, Float.valueOf(f));
    }

    public void setTransformationStartY(float f) {
        this.mTransformedView.setTag(R.id.transformation_start_y_tag, Float.valueOf(f));
    }

    public void setVisible(boolean z, boolean z2) {
        if (z2 || this.mTransformedView.getVisibility() != 8) {
            if (this.mTransformedView.getVisibility() != 8) {
                this.mTransformedView.setVisibility(z ? 0 : 4);
            }
            this.mTransformedView.animate().cancel();
            this.mTransformedView.setAlpha(z ? 1.0f : 0.0f);
            resetTransformedView();
        }
    }

    public final boolean transformRightEdge(TransformState transformState) {
        boolean z = false;
        boolean z2 = this.mAlignEnd && transformState.mAlignEnd;
        if (this.mTransformedView.isLayoutRtl() && transformState.mTransformedView.isLayoutRtl()) {
            z = true;
        }
        return z2 ^ z;
    }

    public boolean transformScale(TransformState transformState) {
        return sameAs(transformState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    public void transformViewFrom(TransformState transformState, int i, ViewTransformationHelper.CustomTransformation customTransformation, float f) {
        float f2;
        Interpolator customInterpolator;
        Interpolator customInterpolator2;
        Interpolator customInterpolator3;
        Interpolator customInterpolator4;
        View view = this.mTransformedView;
        ?? r4 = 1;
        r4 = 1;
        r4 = 1;
        boolean z = (i & 1) != 0;
        int contentHeight = getContentHeight();
        int contentHeight2 = transformState.getContentHeight();
        boolean z2 = (contentHeight2 == contentHeight || contentHeight2 == 0 || contentHeight == 0) ? false : true;
        int contentWidth = getContentWidth();
        int contentWidth2 = transformState.getContentWidth();
        boolean z3 = (contentWidth2 == contentWidth || contentWidth2 == 0 || contentWidth == 0) ? false : true;
        boolean z4 = (z2 || z3) && transformScale(transformState);
        boolean zTransformRightEdge = transformRightEdge(transformState);
        float f3 = -1.0f;
        if (f == 0.0f || ((z && getTransformationStartX() == -1.0f) || getTransformationStartY() == -1.0f || ((z4 && getTransformationStartScaleX() == -1.0f && z3) || (z4 && getTransformationStartScaleY() == -1.0f && z2)))) {
            int[] laidOutLocationOnScreen = f != 0.0f ? transformState.getLaidOutLocationOnScreen() : transformState.getLocationOnScreen();
            int[] laidOutLocationOnScreen2 = getLaidOutLocationOnScreen();
            if (customTransformation == 0 || !customTransformation.initTransformation(this, transformState)) {
                if (!z) {
                    f2 = 0.0f;
                } else if (zTransformRightEdge) {
                    int width = transformState.getTransformedView().getWidth();
                    int width2 = view.getWidth();
                    int i2 = laidOutLocationOnScreen[0] + width;
                    int i3 = laidOutLocationOnScreen2[0] + width2;
                    f2 = 0.0f;
                    setTransformationStartX(i2 - i3);
                } else {
                    f2 = 0.0f;
                    setTransformationStartX(laidOutLocationOnScreen[0] - laidOutLocationOnScreen2[0]);
                }
                float baseline = transformState.getBaseline() - getBaseline();
                if (z4 && baseline != f2) {
                    float transformationStartScaleY = getTransformationStartScaleY();
                    if (transformationStartScaleY != -1.0f) {
                        baseline *= transformationStartScaleY;
                    }
                }
                setTransformationStartY((laidOutLocationOnScreen[1] - laidOutLocationOnScreen2[1]) + baseline);
                View transformedView = transformState.getTransformedView();
                if (z4 && z3) {
                    setTransformationStartScaleX((transformedView.getScaleX() * contentWidth2) / contentWidth);
                    view.setPivotX(zTransformRightEdge ? view.getWidth() : f2);
                } else {
                    setTransformationStartScaleX(-1.0f);
                }
                if (z4 && z2) {
                    setTransformationStartScaleY((transformedView.getScaleY() * contentHeight2) / contentHeight);
                    view.setPivotY(f2);
                    f3 = -1.0f;
                } else {
                    f3 = -1.0f;
                    setTransformationStartScaleY(-1.0f);
                }
            }
            if (!z) {
                setTransformationStartX(f3);
            }
            if (!z4) {
                setTransformationStartScaleX(f3);
                setTransformationStartScaleY(f3);
            }
            r4 = 1;
            setClippingDeactivated(view, true);
        }
        float interpolation = this.mDefaultInterpolator.getInterpolation(f);
        if (z) {
            view.setTranslationX(NotificationUtils.interpolate(getTransformationStartX(), 0.0f, (customTransformation == 0 || (customInterpolator4 = customTransformation.getCustomInterpolator(r4, r4)) == null) ? interpolation : customInterpolator4.getInterpolation(f)));
        }
        view.setTranslationY(NotificationUtils.interpolate(getTransformationStartY(), 0.0f, (customTransformation == 0 || (customInterpolator3 = customTransformation.getCustomInterpolator(16, true)) == null) ? interpolation : customInterpolator3.getInterpolation(f)));
        if (z4) {
            float transformationStartScaleX = getTransformationStartScaleX();
            if (transformationStartScaleX != -1.0f) {
                view.setScaleX(NotificationUtils.interpolate(transformationStartScaleX, 1.0f, (customTransformation == 0 || (customInterpolator2 = customTransformation.getCustomInterpolator(256, true)) == null) ? interpolation : customInterpolator2.getInterpolation(f)));
            }
            float transformationStartScaleY2 = getTransformationStartScaleY();
            if (transformationStartScaleY2 != -1.0f) {
                if (customTransformation != 0 && (customInterpolator = customTransformation.getCustomInterpolator(4096, true)) != null) {
                    interpolation = customInterpolator.getInterpolation(f);
                }
                view.setScaleY(NotificationUtils.interpolate(transformationStartScaleY2, 1.0f, interpolation));
            }
        }
    }

    public void transformViewFullyFrom(TransformState transformState, float f) {
        transformViewFrom(transformState, 17, null, f);
    }

    public void transformViewFullyTo(TransformState transformState, float f) {
        transformViewTo(transformState, 17, null, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb A[PHI: r6
  0x00cb: PHI (r6v24 float) = (r6v23 float), (r6v26 float) binds: [B:39:0x00b4, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9 A[PHI: r5
  0x00f9: PHI (r5v4 float) = (r5v3 float), (r5v12 float) binds: [B:50:0x00e2, B:55:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transformViewTo(com.android.systemui.statusbar.notification.TransformState r19, int r20, com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation r21, float r22) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.TransformState.transformViewTo(com.android.systemui.statusbar.notification.TransformState, int, com.android.systemui.statusbar.ViewTransformationHelper$CustomTransformation, float):void");
    }

    public boolean transformViewTo(TransformState transformState, float f) {
        this.mTransformedView.animate().cancel();
        boolean zSameAs = sameAs(transformState);
        View view = this.mTransformedView;
        if (zSameAs) {
            if (view.getVisibility() != 0) {
                return false;
            }
            this.mTransformedView.setAlpha(0.0f);
            this.mTransformedView.setVisibility(4);
            return false;
        }
        CrossFadeHelper.fadeOut(view, f, true);
        transformViewFullyTo(transformState, f);
        return true;
    }

    public void transformViewFrom(TransformState transformState, float f) {
        this.mTransformedView.animate().cancel();
        if (sameAs(transformState)) {
            ensureVisible();
        } else {
            CrossFadeHelper.fadeIn(this.mTransformedView, f, true);
        }
        transformViewFullyFrom(transformState, f);
    }
}
