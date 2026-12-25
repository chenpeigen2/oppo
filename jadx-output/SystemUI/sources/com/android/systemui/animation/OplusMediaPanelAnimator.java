package com.android.systemui.animation;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.media.session.MediaSession;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.GhostView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.animation.TransitionAnimator;
import com.oplus.systemui.qs.media.multilight.OplusMediaItemBackgroundDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusMediaPanelAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusMediaPanelAnimator";
    public static final String TYPE_APP_ICON = "TYPE_APP_ICON";
    public static final String TYPE_BG_VIEW = "TYPE_BG_VIEW";
    public static final String TYPE_BLUR_OVERLAY = "TYPE_BLUR_OVERLAY";
    public static final String TYPE_COUI_SEEKBAR = "TYPE_COUI_SEEKBAR";
    public static final String TYPE_COVER_ICON = "TYPE_COVER_ICON";
    public static final String TYPE_COVER_IMG = "TYPE_COVER_IMG";
    public static final String TYPE_DEFAULT_TIP = "TYPE_DEFAULT_TIP";
    public static final String TYPE_FAVORITE = "TYPE_FAVORITE";
    public static final String TYPE_LYRIC = "TYPE_LYRIC";
    public static final String TYPE_MEDIA_OUTPUT_BTN = "TYPE_MEDIA_OUTPUT_BTN";
    public static final String TYPE_NEXT_BUTTON = "TYPE_NEXT_BUTTON";
    public static final String TYPE_PAUSE_OR_PLAY = "TYPE_PAUSE_OR_PLAY";
    public static final String TYPE_PRE_BUTTON = "TYPE_PRE_BUTTON";
    public static final String TYPE_ROOT_VIEW = "TYPE_ROOT_VIEW";
    public static final String TYPE_SEEKBAR = "TYPE_SEEKBAR";
    public static final String TYPE_TEXT = "TYPE_TEXT";
    public static final String TYPE_TITLE = "TYPE_TITLE";
    public static final String TYPE_VOLUME_SEEKBAR = "TYPE_VOLUME_SEEKBAR";
    private MediaAnimValue currentAnimValue;
    private View detailAppIcon;
    private View detailBgView;
    private View detailBlurOverlayPlaceholder;
    private View detailContainer;
    private View detailCouiSeekBar;
    private View detailCoverIcon;
    private View detailCoverImg;
    private View detailDefaultTip;
    private View detailFavoritePlaceholder;
    private View detailLyricPlaceholder;
    private View detailMediaOutputBtn;
    private View detailNextButton;
    private View detailPlayOrPauseButton;
    private View detailPreButton;
    private View detailSeekBarPlaceholder;
    private View detailText;
    private View detailTitle;
    private View detailVolumeSeekBarPlaceholder;
    private final GestureDetector gestureDetector;
    private final Matrix ghostViewMatrix;
    public boolean isManualFinish;
    private Boolean isRtl;
    private View mediaCarouselLayout;
    private List<View> mediaChildViews;
    public MediaAnimValue mediaDetailAnimValue;
    private MediaSession.Token mediaDetailToken;
    private final ViewGroup mediaDetailViewContainer;
    private final MediaViewProvider mediaDetailViewProvider;
    private final ViewGroup mediaDetailViewRootView;
    public MediaAnimValue mediaOriginDetailAnimValue;
    public MediaAnimValue mediaOriginSimpleAnimValue;
    private View mediaPageIndicator;
    public MediaAnimValue mediaSimpleAnimValue;
    private final MediaViewProvider mediaSimpleViewProvider;
    private final ViewGroup mediaSimpleViewRootContainer;
    private View progressiveBlurOverlay;
    private View simpleAppIcon;
    private View simpleBgView;
    private View simpleBlurOverlayPlaceholder;
    private View simpleCouiSeekBar;
    private View simpleCoverIcon;
    private View simpleCoverImg;
    private View simpleDefaultTip;
    private View simpleFavoritePlaceholder;
    private View simpleLyricPlaceholder;
    private View simpleMediaOutputBtn;
    private View simpleNextButton;
    private View simplePlayOrPauseButton;
    private View simplePreButton;
    private View simpleSeekBarPlaceholder;
    private View simpleText;
    private View simpleTitle;
    public float simpleViewPressScale;
    private View simpleVolumeSeekBarPlaceholder;
    private final MediaViewAnimProperty tempDetailViewAnimProperty;
    private final MediaViewLocValueInfo tempDetailViewLocValueInfo;
    private final MediaViewAnimProperty tempSimpleViewAnimProperty;
    private final MediaViewLocValueInfo tempSimpleViewLocValueInfo;
    private final View.OnTouchListener touchListener;
    private MediaTransitionCornerRadii transitionCornerRadii;
    private final int[] viewLocation;
    private final Rect viewRect;
    private Map<View, TransitionAnimator.State> viewStateMap;
    public boolean isLaunching = true;
    public float carouselScaleX = 1.0f;
    public float carouselScaleY = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LimitWidthOutlineProvider extends ViewOutlineProvider {
        public int limitWidth;
        public final boolean originClip;
        private final ViewOutlineProvider originOutline;

        public LimitWidthOutlineProvider(View view, int i) {
            this.limitWidth = i;
            this.originClip = view.getClipToOutline();
            this.originOutline = view.getOutlineProvider();
            view.setClipToOutline(true);
        }

        public final int getLimitWidth() {
            return this.limitWidth;
        }

        public final boolean getOriginClip() {
            return this.originClip;
        }

        public final ViewOutlineProvider getOriginOutline() {
            return this.originOutline;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, this.limitWidth, view.getHeight());
        }

        public final void setLimitWidth(int i) {
            this.limitWidth = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaPanelState extends TransitionAnimator.State {
        public int realLeft;
        public int realTop;

        public MediaPanelState() {
            super(0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 127);
        }

        public final int getRealLeft() {
            return this.realLeft;
        }

        public final int getRealTop() {
            return this.realTop;
        }

        public final void setRealLeft(int i) {
            this.realLeft = i;
        }

        public final void setRealTop(int i) {
            this.realTop = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaViewLocValueInfo {
        private TransitionAnimator.State locValue;
        private TransitionAnimator.State originLocValue;
        private View view;

        public MediaViewLocValueInfo(View view, TransitionAnimator.State state, TransitionAnimator.State state2) {
            this.view = view;
            this.locValue = state;
            this.originLocValue = state2;
        }

        public final View component1() {
            return this.view;
        }

        public final TransitionAnimator.State component2() {
            return this.locValue;
        }

        public final TransitionAnimator.State component3() {
            return this.originLocValue;
        }

        public final MediaViewLocValueInfo copy(View view, TransitionAnimator.State state, TransitionAnimator.State state2) {
            return new MediaViewLocValueInfo(view, state, state2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaViewLocValueInfo)) {
                return false;
            }
            MediaViewLocValueInfo mediaViewLocValueInfo = (MediaViewLocValueInfo) obj;
            return Intrinsics.areEqual(this.view, mediaViewLocValueInfo.view) && Intrinsics.areEqual(this.locValue, mediaViewLocValueInfo.locValue) && Intrinsics.areEqual(this.originLocValue, mediaViewLocValueInfo.originLocValue);
        }

        public final TransitionAnimator.State getLocValue() {
            return this.locValue;
        }

        public final TransitionAnimator.State getOriginLocValue() {
            return this.originLocValue;
        }

        public final View getView() {
            return this.view;
        }

        public final int hashCode() {
            View view = this.view;
            int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
            TransitionAnimator.State state = this.locValue;
            int iHashCode2 = (iHashCode + (state == null ? 0 : state.hashCode())) * 31;
            TransitionAnimator.State state2 = this.originLocValue;
            return iHashCode2 + (state2 != null ? state2.hashCode() : 0);
        }

        public final void setLocValue(TransitionAnimator.State state) {
            this.locValue = state;
        }

        public final void setOriginLocValue(TransitionAnimator.State state) {
            this.originLocValue = state;
        }

        public final void setView(View view) {
            this.view = view;
        }

        public String toString() {
            return "MediaViewLocValueInfo(view=" + this.view + ", locValue=" + this.locValue + ", originLocValue=" + this.originLocValue + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusMediaPanelAnimator(MediaViewProvider mediaViewProvider, MediaViewProvider mediaViewProvider2) {
        this.mediaSimpleViewProvider = mediaViewProvider;
        this.mediaDetailViewProvider = mediaViewProvider2;
        ViewGroup viewGroup = mediaViewProvider2 instanceof ViewGroup ? (ViewGroup) mediaViewProvider2 : null;
        this.mediaDetailViewContainer = viewGroup;
        View view = mediaViewProvider instanceof View ? (View) mediaViewProvider : null;
        View rootView = view != null ? view.getRootView() : null;
        this.mediaSimpleViewRootContainer = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        this.mediaDetailViewRootView = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        this.ghostViewMatrix = new Matrix();
        this.simpleViewPressScale = 1.0f;
        this.isRtl = Boolean.FALSE;
        this.tempSimpleViewLocValueInfo = new MediaViewLocValueInfo(null, null, null);
        this.tempDetailViewLocValueInfo = new MediaViewLocValueInfo(null, null, null);
        this.tempSimpleViewAnimProperty = new MediaViewAnimProperty();
        this.tempDetailViewAnimProperty = new MediaViewAnimProperty();
        OplusMediaPanelAnimator$touchListener$1 oplusMediaPanelAnimator$touchListener$1 = new OplusMediaPanelAnimator$touchListener$1();
        oplusMediaPanelAnimator$touchListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchListener = oplusMediaPanelAnimator$touchListener$1;
        this.viewStateMap = new LinkedHashMap();
        this.gestureDetector = new GestureDetector(viewGroup != null ? viewGroup.getContext() : null, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.animation.OplusMediaPanelAnimator$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                LogUtil.i$default(LogUtil.TAG_QS, OplusMediaPanelAnimator.TAG, "onSingleTapUp: " + motionEvent, null, 8);
                return OplusMediaPanelAnimator.access$findClickView(this.this$0, motionEvent);
            }
        });
        this.viewRect = new Rect();
        this.viewLocation = new int[2];
    }

    public static final boolean access$findClickView(OplusMediaPanelAnimator oplusMediaPanelAnimator, MotionEvent motionEvent) {
        for (View view : oplusMediaPanelAnimator.viewStateMap.keySet()) {
            TransitionAnimator.State state = oplusMediaPanelAnimator.viewStateMap.get(view);
            if (state != null) {
                oplusMediaPanelAnimator.viewRect.set(state.getLeft(), state.getTop(), state.getRight(), state.getBottom());
                if (oplusMediaPanelAnimator.viewRect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(view, "findClickView: it "), null, 8);
                    view.performClick();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.systemui.animation.TransitionAnimator.State calculateLocValue$default(com.android.systemui.animation.OplusMediaPanelAnimator r19, android.view.View r20, com.android.systemui.animation.OplusMediaPanelAnimator.MediaPanelState r21, int r22) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.OplusMediaPanelAnimator.calculateLocValue$default(com.android.systemui.animation.OplusMediaPanelAnimator, android.view.View, com.android.systemui.animation.OplusMediaPanelAnimator$MediaPanelState, int):com.android.systemui.animation.TransitionAnimator$State");
    }

    public static float computeCoverLocalRadiusByAxis(float f, float f2, int i) {
        if (i <= 0 || f <= 0.0f) {
            return 0.0f;
        }
        if (f2 <= 0.0f || Math.abs(f2) > Float.MAX_VALUE) {
            f2 = 1.0f;
        }
        return RangesKt___RangesKt.coerceIn(f / f2, 0.0f, i / 2.0f);
    }

    public static boolean isViewOrAncestorGone(View view) {
        if (view == null) {
            return false;
        }
        if (view.getVisibility() == 8) {
            return true;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return isViewOrAncestorGone((View) parent);
        }
        return false;
    }

    public static void restoreView(View view) {
        GhostView.removeGhost(view);
        ViewOutlineProvider outlineProvider = view.getOutlineProvider();
        LimitWidthOutlineProvider limitWidthOutlineProvider = outlineProvider instanceof LimitWidthOutlineProvider ? (LimitWidthOutlineProvider) outlineProvider : null;
        if (limitWidthOutlineProvider != null) {
            view.setOutlineProvider(limitWidthOutlineProvider.getOriginOutline());
            view.setClipToOutline(limitWidthOutlineProvider.getOriginClip());
        }
    }

    public final void applyLightOverlayCornerRadius(View view, float f, float f2, float f3, float f4) {
        if (view == null || f <= 0.0f) {
            return;
        }
        if (f3 <= 0.0f) {
            f3 = this.carouselScaleX;
        }
        if (f4 <= 0.0f) {
            f4 = this.carouselScaleY;
        }
        MediaTransitionCornerRadii.Companion.getClass();
        float fMin = Math.min(f3, f4);
        if (fMin < 0.01f) {
            fMin = 0.01f;
        }
        float f5 = f / fMin;
        Object background = view.getBackground();
        if (!(background instanceof AnimCornerRadiusDrawable)) {
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setCornerRadius(f5);
            }
        } else if (f2 > 0.0f) {
            ((OplusMediaItemBackgroundDrawable) ((AnimCornerRadiusDrawable) background)).setCornerParams(f5, f2);
        } else {
            ((AnimCornerRadiusDrawable) background).setAnimCornerRadius(f5);
        }
    }

    public final TransitionAnimator.State doAnimation(String str, MediaViewLocValueInfo mediaViewLocValueInfo, MediaViewLocValueInfo mediaViewLocValueInfo2, float f, TransitionAnimator.State state) {
        View view;
        float f2;
        float f3;
        float f4;
        View view2;
        TransitionAnimator.State locValue = mediaViewLocValueInfo.getLocValue();
        TransitionAnimator.State locValue2 = mediaViewLocValueInfo2.getLocValue();
        View view3 = mediaViewLocValueInfo.getView();
        View view4 = mediaViewLocValueInfo2.getView();
        if (view3 == null || view4 == null || locValue == null || locValue2 == null) {
            return null;
        }
        if (str.equals(TYPE_PAUSE_OR_PLAY)) {
            Object parent = view4.getParent();
            view = parent instanceof View ? (View) parent : null;
        } else {
            view = view4;
        }
        if (view != null && view.getVisibility() == 8) {
            GhostView.removeGhost(view4);
            view4.setVisibility(8);
            return null;
        }
        GhostView.getGhost(view3);
        float offsetPixels = this.mediaDetailViewProvider.getOffsetPixels();
        if (Intrinsics.areEqual(this.isRtl, Boolean.TRUE)) {
            offsetPixels = -offsetPixels;
        }
        float betweenInt = getBetweenInt(f, locValue.getLeft(), locValue2.getLeft()) - offsetPixels;
        float betweenInt2 = getBetweenInt(f, locValue.getRight(), locValue2.getRight()) - offsetPixels;
        float betweenInt3 = getBetweenInt(f, locValue.getTop(), locValue2.getTop());
        float betweenInt4 = getBetweenInt(f, locValue.getBottom(), locValue2.getBottom());
        float betweenInt5 = getBetweenInt(f, locValue.getHeight(), locValue2.getHeight());
        float betweenInt6 = getBetweenInt(f, locValue.getWidth(), locValue2.getWidth());
        float alpha = locValue.getAlpha();
        float alpha2 = locValue2.getAlpha();
        float fLerp = this.isLaunching ? MathUtils.lerp(alpha, alpha2, f) : MathUtils.lerp(alpha2, alpha, f);
        float panelAlpha = locValue.getPanelAlpha();
        float panelAlpha2 = locValue2.getPanelAlpha();
        float fLerp2 = this.isLaunching ? MathUtils.lerp(panelAlpha, panelAlpha2, f) : MathUtils.lerp(panelAlpha2, panelAlpha, f);
        float topCornerRadius = locValue.getTopCornerRadius();
        float topCornerRadius2 = locValue2.getTopCornerRadius();
        float fLerp3 = this.isLaunching ? MathUtils.lerp(topCornerRadius, topCornerRadius2, f) : MathUtils.lerp(topCornerRadius2, topCornerRadius, f);
        float bottomCornerRadius = locValue.getBottomCornerRadius();
        float bottomCornerRadius2 = locValue2.getBottomCornerRadius();
        float fLerp4 = this.isLaunching ? MathUtils.lerp(bottomCornerRadius, bottomCornerRadius2, f) : MathUtils.lerp(bottomCornerRadius2, bottomCornerRadius, f);
        TransitionAnimator.State originLocValue = mediaViewLocValueInfo.getOriginLocValue();
        if (originLocValue != null) {
            MediaViewAnimProperty mediaViewAnimProperty = this.tempSimpleViewAnimProperty;
            mediaViewAnimProperty.setLeft(betweenInt);
            mediaViewAnimProperty.setTop(betweenInt3);
            mediaViewAnimProperty.setWidth(betweenInt6);
            mediaViewAnimProperty.setHeight(betweenInt5);
            mediaViewAnimProperty.setAlpha(fLerp);
            mediaViewAnimProperty.setAlphaPanel(fLerp2);
            mediaViewAnimProperty.setRadius(fLerp3);
            mediaViewAnimProperty.setBottomRadius(fLerp4);
            f2 = fLerp2;
            f3 = betweenInt2;
            f4 = fLerp3;
            doViewAnimation(str, view3, mediaViewAnimProperty, originLocValue, false);
        } else {
            f2 = fLerp2;
            f3 = betweenInt2;
            f4 = fLerp3;
        }
        TransitionAnimator.State originLocValue2 = mediaViewLocValueInfo2.getOriginLocValue();
        if (originLocValue2 != null) {
            MediaViewAnimProperty mediaViewAnimProperty2 = this.tempDetailViewAnimProperty;
            mediaViewAnimProperty2.setLeft(betweenInt);
            mediaViewAnimProperty2.setTop(betweenInt3);
            mediaViewAnimProperty2.setWidth(betweenInt6);
            mediaViewAnimProperty2.setHeight(betweenInt5);
            mediaViewAnimProperty2.setAlpha(fLerp);
            mediaViewAnimProperty2.setAlphaPanel(f2);
            mediaViewAnimProperty2.setRadius(f4);
            mediaViewAnimProperty2.setBottomRadius(fLerp4);
            view2 = view4;
            doViewAnimation(str, view2, mediaViewAnimProperty2, originLocValue2, true);
        } else {
            view2 = view4;
        }
        if (state != null) {
            state.setTop((int) betweenInt3);
            state.setBottom((int) betweenInt4);
            state.setLeft((int) betweenInt);
            state.setRight((int) f3);
            state.setAlpha(fLerp);
            state.setPanelAlpha(f2);
            state.setTopCornerRadius(f4);
        }
        if (view2.isClickable()) {
            this.viewStateMap.put(view2, state);
        }
        return state;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x027d, code lost:
    
        if (r29.equals(com.android.systemui.animation.OplusMediaPanelAnimator.TYPE_SEEKBAR) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c7, code lost:
    
        if (r29.equals(com.android.systemui.animation.OplusMediaPanelAnimator.TYPE_VOLUME_SEEKBAR) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01cb, code lost:
    
        r13 = r13;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ff, code lost:
    
        if (r29.equals(com.android.systemui.animation.OplusMediaPanelAnimator.TYPE_COUI_SEEKBAR) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x020a, code lost:
    
        if (r29.equals(com.android.systemui.animation.OplusMediaPanelAnimator.TYPE_APP_ICON) == false) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0253 A[PHI: r0
  0x0253: PHI (r0v12 android.view.View) = (r0v4 android.view.View), (r0v13 android.view.View) binds: [B:105:0x0250, B:68:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x028c A[PHI: r0
  0x028c: PHI (r0v10 android.view.View) = (r0v2 android.view.View), (r0v11 android.view.View) binds: [B:116:0x0289, B:71:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x029d A[PHI: r0 r4
  0x029d: PHI (r0v24 android.view.View) = 
  (r0v1 android.view.View)
  (r0v2 android.view.View)
  (r0v3 android.view.View)
  (r0v4 android.view.View)
  (r0v5 android.view.View)
  (r0v6 android.view.View)
  (r0v7 android.view.View)
  (r0v9 android.view.View)
  (r0v11 android.view.View)
  (r0v13 android.view.View)
  (r0v25 android.view.View)
 binds: [B:120:0x029b, B:116:0x0289, B:113:0x027d, B:105:0x0250, B:86:0x020a, B:83:0x01ff, B:78:0x01da, B:74:0x01c7, B:71:0x01ba, B:68:0x01ad, B:20:0x0099] A[DONT_GENERATE, DONT_INLINE]
  0x029d: PHI (r4v20 com.android.systemui.animation.OplusMediaPanelAnimator) = 
  (r4v2 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v3 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v4 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v5 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v6 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v7 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v8 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v9 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v10 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v11 com.android.systemui.animation.OplusMediaPanelAnimator)
  (r4v22 com.android.systemui.animation.OplusMediaPanelAnimator)
 binds: [B:120:0x029b, B:116:0x0289, B:113:0x027d, B:105:0x0250, B:86:0x020a, B:83:0x01ff, B:78:0x01da, B:74:0x01c7, B:71:0x01ba, B:68:0x01ad, B:20:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doViewAnimation(java.lang.String r29, android.view.View r30, com.android.systemui.animation.OplusMediaPanelAnimator.MediaViewAnimProperty r31, com.android.systemui.animation.TransitionAnimator.State r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.OplusMediaPanelAnimator.doViewAnimation(java.lang.String, android.view.View, com.android.systemui.animation.OplusMediaPanelAnimator$MediaViewAnimProperty, com.android.systemui.animation.TransitionAnimator$State, boolean):void");
    }

    public final void expand(float f) {
        OplusMediaPanelAnimator oplusMediaPanelAnimator;
        float f2;
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleCoverImg);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getCoverImgLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getCoverImgLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailCoverImg);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getCoverImgLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getCoverImgLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            TransitionAnimator.State coverImgLocValue = mediaAnimValue6 != null ? mediaAnimValue6.getCoverImgLocValue() : null;
            oplusMediaPanelAnimator = this;
            f2 = f;
            mediaAnimValue.setCoverImgLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_COVER_IMG, mediaViewLocValueInfo, mediaViewLocValueInfo2, f2, coverImgLocValue));
        } else {
            oplusMediaPanelAnimator = this;
            f2 = f;
        }
        MediaAnimValue mediaAnimValue7 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue7 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo3 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo3.setView(oplusMediaPanelAnimator.simpleMediaOutputBtn);
            MediaAnimValue mediaAnimValue8 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue8 == null) {
                mediaAnimValue8 = null;
            }
            mediaViewLocValueInfo3.setLocValue(mediaAnimValue8.getMediaOutputBtnLocValue());
            MediaAnimValue mediaAnimValue9 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue9 == null) {
                mediaAnimValue9 = null;
            }
            mediaViewLocValueInfo3.setOriginLocValue(mediaAnimValue9.getMediaOutputBtnLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo4 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo4.setView(oplusMediaPanelAnimator.detailMediaOutputBtn);
            MediaAnimValue mediaAnimValue10 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue10 == null) {
                mediaAnimValue10 = null;
            }
            mediaViewLocValueInfo4.setLocValue(mediaAnimValue10.getMediaOutputBtnLocValue());
            MediaAnimValue mediaAnimValue11 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue11 == null) {
                mediaAnimValue11 = null;
            }
            mediaViewLocValueInfo4.setOriginLocValue(mediaAnimValue11.getMediaOutputBtnLocValue());
            MediaAnimValue mediaAnimValue12 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue7.setMediaOutputBtnLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_MEDIA_OUTPUT_BTN, mediaViewLocValueInfo3, mediaViewLocValueInfo4, f2, mediaAnimValue12 != null ? mediaAnimValue12.getMediaOutputBtnLocValue() : null));
        }
        MediaAnimValue mediaAnimValue13 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue13 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo5 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo5.setView(oplusMediaPanelAnimator.simpleAppIcon);
            MediaAnimValue mediaAnimValue14 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue14 == null) {
                mediaAnimValue14 = null;
            }
            mediaViewLocValueInfo5.setLocValue(mediaAnimValue14.getAppIconLocValue());
            MediaAnimValue mediaAnimValue15 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue15 == null) {
                mediaAnimValue15 = null;
            }
            mediaViewLocValueInfo5.setOriginLocValue(mediaAnimValue15.getAppIconLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo6 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo6.setView(oplusMediaPanelAnimator.detailAppIcon);
            MediaAnimValue mediaAnimValue16 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue16 == null) {
                mediaAnimValue16 = null;
            }
            mediaViewLocValueInfo6.setLocValue(mediaAnimValue16.getAppIconLocValue());
            MediaAnimValue mediaAnimValue17 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue17 == null) {
                mediaAnimValue17 = null;
            }
            mediaViewLocValueInfo6.setOriginLocValue(mediaAnimValue17.getAppIconLocValue());
            MediaAnimValue mediaAnimValue18 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue13.setAppIconLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_APP_ICON, mediaViewLocValueInfo5, mediaViewLocValueInfo6, f2, mediaAnimValue18 != null ? mediaAnimValue18.getAppIconLocValue() : null));
        }
        MediaAnimValue mediaAnimValue19 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue19 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo7 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo7.setView(oplusMediaPanelAnimator.simpleCoverIcon);
            MediaAnimValue mediaAnimValue20 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue20 == null) {
                mediaAnimValue20 = null;
            }
            mediaViewLocValueInfo7.setLocValue(mediaAnimValue20.getCoverIconLocValue());
            MediaAnimValue mediaAnimValue21 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue21 == null) {
                mediaAnimValue21 = null;
            }
            mediaViewLocValueInfo7.setOriginLocValue(mediaAnimValue21.getCoverIconLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo8 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo8.setView(oplusMediaPanelAnimator.detailCoverIcon);
            MediaAnimValue mediaAnimValue22 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue22 == null) {
                mediaAnimValue22 = null;
            }
            mediaViewLocValueInfo8.setLocValue(mediaAnimValue22.getCoverIconLocValue());
            MediaAnimValue mediaAnimValue23 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue23 == null) {
                mediaAnimValue23 = null;
            }
            mediaViewLocValueInfo8.setOriginLocValue(mediaAnimValue23.getCoverIconLocValue());
            MediaAnimValue mediaAnimValue24 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue19.setCoverIconLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_COVER_ICON, mediaViewLocValueInfo7, mediaViewLocValueInfo8, f2, mediaAnimValue24 != null ? mediaAnimValue24.getCoverIconLocValue() : null));
        }
        if (oplusMediaPanelAnimator.isLaunching && f2 > 0.999f) {
            oplusMediaPanelAnimator.finishExpandEarly("manual_finish progress=" + f2, true);
        } else {
            if (oplusMediaPanelAnimator.isManualFinish) {
                return;
            }
            oplusMediaPanelAnimator.expandTexts(f2);
            oplusMediaPanelAnimator.expandButtons(f2);
            oplusMediaPanelAnimator.expandBlurOverlay(f2);
            oplusMediaPanelAnimator.expandBgView(f2);
            oplusMediaPanelAnimator.expandVolumeSeekBar(f2);
            oplusMediaPanelAnimator.expandSeekBar(f2);
            oplusMediaPanelAnimator.expandCouiSeekBar(f2);
            oplusMediaPanelAnimator.expandFavorite(f2);
            oplusMediaPanelAnimator.expandLyric(f2);
        }
    }

    public final void expandBgView(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleBgView);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getBgViewLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getBgViewLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailBgView);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getBgViewLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getBgViewLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setBgViewLocValue(doAnimation(TYPE_BG_VIEW, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getBgViewLocValue() : null));
        }
    }

    public final void expandBlurOverlay(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleBlurOverlayPlaceholder);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getBlurOverlayLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getBlurOverlayLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailBlurOverlayPlaceholder);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getBlurOverlayLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getBlurOverlayLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setBlurOverlayLocValue(doAnimation(TYPE_BLUR_OVERLAY, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getBlurOverlayLocValue() : null));
        }
    }

    public final void expandButtons(float f) {
        OplusMediaPanelAnimator oplusMediaPanelAnimator;
        float f2;
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simplePreButton);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getPreButtonLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getPreButtonLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailPreButton);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getPreButtonLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getPreButtonLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            TransitionAnimator.State preButtonLocValue = mediaAnimValue6 != null ? mediaAnimValue6.getPreButtonLocValue() : null;
            oplusMediaPanelAnimator = this;
            f2 = f;
            mediaAnimValue.setPreButtonLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_PRE_BUTTON, mediaViewLocValueInfo, mediaViewLocValueInfo2, f2, preButtonLocValue));
        } else {
            oplusMediaPanelAnimator = this;
            f2 = f;
        }
        MediaAnimValue mediaAnimValue7 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue7 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo3 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo3.setView(oplusMediaPanelAnimator.simplePlayOrPauseButton);
            MediaAnimValue mediaAnimValue8 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue8 == null) {
                mediaAnimValue8 = null;
            }
            mediaViewLocValueInfo3.setLocValue(mediaAnimValue8.getPauseOrPlayLocValue());
            MediaAnimValue mediaAnimValue9 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue9 == null) {
                mediaAnimValue9 = null;
            }
            mediaViewLocValueInfo3.setOriginLocValue(mediaAnimValue9.getPauseOrPlayLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo4 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo4.setView(oplusMediaPanelAnimator.detailPlayOrPauseButton);
            MediaAnimValue mediaAnimValue10 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue10 == null) {
                mediaAnimValue10 = null;
            }
            mediaViewLocValueInfo4.setLocValue(mediaAnimValue10.getPauseOrPlayLocValue());
            MediaAnimValue mediaAnimValue11 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue11 == null) {
                mediaAnimValue11 = null;
            }
            mediaViewLocValueInfo4.setOriginLocValue(mediaAnimValue11.getPauseOrPlayLocValue());
            MediaAnimValue mediaAnimValue12 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue7.setPauseOrPlayLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_PAUSE_OR_PLAY, mediaViewLocValueInfo3, mediaViewLocValueInfo4, f2, mediaAnimValue12 != null ? mediaAnimValue12.getPauseOrPlayLocValue() : null));
        }
        MediaAnimValue mediaAnimValue13 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue13 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo5 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo5.setView(oplusMediaPanelAnimator.simpleNextButton);
            MediaAnimValue mediaAnimValue14 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue14 == null) {
                mediaAnimValue14 = null;
            }
            mediaViewLocValueInfo5.setLocValue(mediaAnimValue14.getNextButtonLocValue());
            MediaAnimValue mediaAnimValue15 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue15 == null) {
                mediaAnimValue15 = null;
            }
            mediaViewLocValueInfo5.setOriginLocValue(mediaAnimValue15.getNextButtonLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo6 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo6.setView(oplusMediaPanelAnimator.detailNextButton);
            MediaAnimValue mediaAnimValue16 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue16 == null) {
                mediaAnimValue16 = null;
            }
            mediaViewLocValueInfo6.setLocValue(mediaAnimValue16.getNextButtonLocValue());
            MediaAnimValue mediaAnimValue17 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue17 == null) {
                mediaAnimValue17 = null;
            }
            mediaViewLocValueInfo6.setOriginLocValue(mediaAnimValue17.getNextButtonLocValue());
            MediaAnimValue mediaAnimValue18 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue13.setNextButtonLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_NEXT_BUTTON, mediaViewLocValueInfo5, mediaViewLocValueInfo6, f2, mediaAnimValue18 != null ? mediaAnimValue18.getNextButtonLocValue() : null));
        }
    }

    public final void expandCouiSeekBar(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleCouiSeekBar);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getCouiSeekBarLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getCouiSeekBarLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailCouiSeekBar);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getCouiSeekBarLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getCouiSeekBarLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setCouiSeekBarLocValue(doAnimation(TYPE_COUI_SEEKBAR, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getCouiSeekBarLocValue() : null));
        }
    }

    public final void expandFavorite(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleFavoritePlaceholder);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getFavoriteLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getFavoriteLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailFavoritePlaceholder);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getFavoriteLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getFavoriteLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setFavoriteLocValue(doAnimation(TYPE_FAVORITE, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getFavoriteLocValue() : null));
        }
    }

    public final void expandLyric(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleLyricPlaceholder);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getLyricLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getLyricLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailLyricPlaceholder);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getLyricLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getLyricLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setLyricLocValue(doAnimation(TYPE_LYRIC, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getLyricLocValue() : null));
        }
    }

    public final void expandSeekBar(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleSeekBarPlaceholder);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getSeekBarLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getSeekBarLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailSeekBarPlaceholder);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getSeekBarLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getSeekBarLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setSeekBarLocValue(doAnimation(TYPE_SEEKBAR, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getSeekBarLocValue() : null));
        }
    }

    public final void expandTexts(float f) {
        OplusMediaPanelAnimator oplusMediaPanelAnimator;
        float f2;
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleDefaultTip);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getDefaultTipLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getDefaultTipLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailDefaultTip);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getDefaultTipLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getDefaultTipLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            TransitionAnimator.State defaultTipLocValue = mediaAnimValue6 != null ? mediaAnimValue6.getDefaultTipLocValue() : null;
            oplusMediaPanelAnimator = this;
            f2 = f;
            mediaAnimValue.setDefaultTipLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_DEFAULT_TIP, mediaViewLocValueInfo, mediaViewLocValueInfo2, f2, defaultTipLocValue));
        } else {
            oplusMediaPanelAnimator = this;
            f2 = f;
        }
        MediaAnimValue mediaAnimValue7 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue7 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo3 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo3.setView(oplusMediaPanelAnimator.simpleText);
            MediaAnimValue mediaAnimValue8 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue8 == null) {
                mediaAnimValue8 = null;
            }
            mediaViewLocValueInfo3.setLocValue(mediaAnimValue8.getTextLocValue());
            MediaAnimValue mediaAnimValue9 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue9 == null) {
                mediaAnimValue9 = null;
            }
            mediaViewLocValueInfo3.setOriginLocValue(mediaAnimValue9.getTextLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo4 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo4.setView(oplusMediaPanelAnimator.detailText);
            MediaAnimValue mediaAnimValue10 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue10 == null) {
                mediaAnimValue10 = null;
            }
            mediaViewLocValueInfo4.setLocValue(mediaAnimValue10.getTextLocValue());
            MediaAnimValue mediaAnimValue11 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue11 == null) {
                mediaAnimValue11 = null;
            }
            mediaViewLocValueInfo4.setOriginLocValue(mediaAnimValue11.getTextLocValue());
            MediaAnimValue mediaAnimValue12 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue7.setTextLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_TEXT, mediaViewLocValueInfo3, mediaViewLocValueInfo4, f2, mediaAnimValue12 != null ? mediaAnimValue12.getTextLocValue() : null));
        }
        MediaAnimValue mediaAnimValue13 = oplusMediaPanelAnimator.currentAnimValue;
        if (mediaAnimValue13 != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo5 = oplusMediaPanelAnimator.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo5.setView(oplusMediaPanelAnimator.simpleTitle);
            MediaAnimValue mediaAnimValue14 = oplusMediaPanelAnimator.mediaSimpleAnimValue;
            if (mediaAnimValue14 == null) {
                mediaAnimValue14 = null;
            }
            mediaViewLocValueInfo5.setLocValue(mediaAnimValue14.getTitleLocValue());
            MediaAnimValue mediaAnimValue15 = oplusMediaPanelAnimator.mediaOriginSimpleAnimValue;
            if (mediaAnimValue15 == null) {
                mediaAnimValue15 = null;
            }
            mediaViewLocValueInfo5.setOriginLocValue(mediaAnimValue15.getTitleLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo6 = oplusMediaPanelAnimator.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo6.setView(oplusMediaPanelAnimator.detailTitle);
            MediaAnimValue mediaAnimValue16 = oplusMediaPanelAnimator.mediaDetailAnimValue;
            if (mediaAnimValue16 == null) {
                mediaAnimValue16 = null;
            }
            mediaViewLocValueInfo6.setLocValue(mediaAnimValue16.getTitleLocValue());
            MediaAnimValue mediaAnimValue17 = oplusMediaPanelAnimator.mediaOriginDetailAnimValue;
            if (mediaAnimValue17 == null) {
                mediaAnimValue17 = null;
            }
            mediaViewLocValueInfo6.setOriginLocValue(mediaAnimValue17.getTitleLocValue());
            MediaAnimValue mediaAnimValue18 = oplusMediaPanelAnimator.currentAnimValue;
            mediaAnimValue13.setTitleLocValue(oplusMediaPanelAnimator.doAnimation(TYPE_TITLE, mediaViewLocValueInfo5, mediaViewLocValueInfo6, f2, mediaAnimValue18 != null ? mediaAnimValue18.getTitleLocValue() : null));
        }
    }

    public final void expandVolumeSeekBar(float f) {
        MediaAnimValue mediaAnimValue = this.currentAnimValue;
        if (mediaAnimValue != null) {
            MediaViewLocValueInfo mediaViewLocValueInfo = this.tempSimpleViewLocValueInfo;
            mediaViewLocValueInfo.setView(this.simpleVolumeSeekBarPlaceholder);
            MediaAnimValue mediaAnimValue2 = this.mediaSimpleAnimValue;
            if (mediaAnimValue2 == null) {
                mediaAnimValue2 = null;
            }
            mediaViewLocValueInfo.setLocValue(mediaAnimValue2.getVolumeSeekBarLocValue());
            MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue3 == null) {
                mediaAnimValue3 = null;
            }
            mediaViewLocValueInfo.setOriginLocValue(mediaAnimValue3.getVolumeSeekBarLocValue());
            MediaViewLocValueInfo mediaViewLocValueInfo2 = this.tempDetailViewLocValueInfo;
            mediaViewLocValueInfo2.setView(this.detailVolumeSeekBarPlaceholder);
            MediaAnimValue mediaAnimValue4 = this.mediaDetailAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            mediaViewLocValueInfo2.setLocValue(mediaAnimValue4.getVolumeSeekBarLocValue());
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            mediaViewLocValueInfo2.setOriginLocValue(mediaAnimValue5.getVolumeSeekBarLocValue());
            MediaAnimValue mediaAnimValue6 = this.currentAnimValue;
            mediaAnimValue.setVolumeSeekBarLocValue(doAnimation(TYPE_VOLUME_SEEKBAR, mediaViewLocValueInfo, mediaViewLocValueInfo2, f, mediaAnimValue6 != null ? mediaAnimValue6.getVolumeSeekBarLocValue() : null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r13v4, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    public final void finishExpand(boolean z) {
        String str;
        String str2;
        char c;
        boolean z2;
        String str3;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("finishExpand: isLaunching=", " isManualFinish=", " tearDownLaunchClip=", this.isLaunching, this.isManualFinish);
        sbM.append(z);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        View view = this.detailDefaultTip;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            c = 1;
            ?? parent = view.getParent();
            z2 = 0;
            z2 = 0;
            View view2 = parent instanceof View ? (View) parent : null;
            int[] iArr2 = new int[2];
            if (view2 != null) {
                view2.getLocationOnScreen(iArr2);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                int i = iArr[0];
                int i2 = iArr[1];
                int top = view.getTop();
                float translationY = view.getTranslationY();
                if (view2 != null) {
                    String simpleName = view2.getClass().getSimpleName();
                    str = LogUtil.TAG_QS;
                    str3 = simpleName;
                } else {
                    str = LogUtil.TAG_QS;
                    str3 = null;
                }
                View view3 = view2;
                int i3 = iArr2[0];
                int i4 = iArr2[1];
                Float fValueOf = view3 != null ? Float.valueOf(view3.getTranslationY()) : null;
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("[FINISH_EXPAND] TYPE_DEFAULT_TIP viewLoc=[", i, i2, ",", "] view.top=");
                IconProvider$$ExternalSyntheticOutline0.m(translationY, top, " view.tY=", " parent.class=", sbM2);
                ConstraintWidget$$ExternalSyntheticOutline0.m(i3, str3, " parentLoc=[", ",", sbM2);
                sbM2.append(i4);
                sbM2.append("] parent.tY=");
                sbM2.append(fValueOf);
                str2 = "SystemUi--QuickSettings";
                Log.d(str2, "OplusMediaPanelAnimator-->".concat(sbM2.toString()));
            } else {
                str = LogUtil.TAG_QS;
                str2 = "SystemUi--QuickSettings";
            }
        } else {
            str = LogUtil.TAG_QS;
            str2 = "SystemUi--QuickSettings";
            c = 1;
            z2 = 0;
        }
        View view4 = this.detailPlayOrPauseButton;
        if (view4 != null) {
            int[] iArr3 = new int[2];
            view4.getLocationOnScreen(iArr3);
            ?? parent2 = view4.getParent();
            View view5 = parent2 instanceof View ? (View) parent2 : null;
            int[] iArr4 = new int[2];
            if (view5 != null) {
                view5.getLocationOnScreen(iArr4);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str)) {
                int i5 = iArr3[z2];
                int i6 = iArr3[c];
                int top2 = view4.getTop();
                float translationY2 = view4.getTranslationY();
                String simpleName2 = view5 != null ? view5.getClass().getSimpleName() : null;
                int i7 = iArr4[z2];
                View view6 = view5;
                int i8 = iArr4[c];
                Float fValueOf2 = view6 != null ? Float.valueOf(view6.getTranslationY()) : null;
                String str4 = str2;
                StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("[FINISH_EXPAND] TYPE_PAUSE_OR_PLAY viewLoc=[", i5, i6, ",", "] view.top=");
                IconProvider$$ExternalSyntheticOutline0.m(translationY2, top2, " view.tY=", " parent.class=", sbM3);
                ConstraintWidget$$ExternalSyntheticOutline0.m(i7, simpleName2, " parentLoc=[", ",", sbM3);
                sbM3.append(i8);
                sbM3.append("] parent.tY=");
                sbM3.append(fValueOf2);
                Log.d(str4, "OplusMediaPanelAnimator-->".concat(sbM3.toString()));
            }
        }
        View view7 = this.detailContainer;
        if (view7 != null) {
            view7.setClickable(z2);
        }
        View view8 = this.detailContainer;
        if (view8 != null) {
            ViewExtKt.removeOnTouchListener(view8, this.touchListener);
        }
        View view9 = this.simpleCoverImg;
        if (view9 != null) {
            restoreView(view9);
            if (z) {
                this.mediaSimpleViewProvider.resetCoverImgCornerRadius();
            }
        }
        View view10 = this.simpleMediaOutputBtn;
        if (view10 != null) {
            restoreView(view10);
        }
        View view11 = this.simpleDefaultTip;
        if (view11 != null) {
            restoreView(view11);
        }
        View view12 = this.simpleTitle;
        if (view12 != null) {
            restoreView(view12);
        }
        View view13 = this.simpleText;
        if (view13 != null) {
            restoreView(view13);
        }
        View view14 = this.simplePreButton;
        if (view14 != null) {
            restoreView(view14);
        }
        View view15 = this.simplePlayOrPauseButton;
        if (view15 != null) {
            restoreView(view15);
            View dotLoadingView = this.mediaSimpleViewProvider.getDotLoadingView();
            if (dotLoadingView != null && this.mediaSimpleViewProvider.isMediaLoading(dotLoadingView)) {
                view15.setVisibility(4);
            }
        }
        View view16 = this.simpleNextButton;
        if (view16 != null) {
            restoreView(view16);
        }
        View view17 = this.simpleBlurOverlayPlaceholder;
        if (view17 != null) {
            restoreView(view17);
        }
        View view18 = this.simpleVolumeSeekBarPlaceholder;
        if (view18 != null) {
            restoreView(view18);
        }
        View view19 = this.simpleSeekBarPlaceholder;
        if (view19 != null) {
            restoreView(view19);
        }
        View view20 = this.simpleCouiSeekBar;
        if (view20 != null) {
            restoreView(view20);
        }
        View view21 = this.simpleFavoritePlaceholder;
        if (view21 != null) {
            restoreView(view21);
        }
        View view22 = this.simpleLyricPlaceholder;
        if (view22 != null) {
            restoreView(view22);
        }
        View view23 = this.simpleBgView;
        if (view23 != null) {
            restoreView(view23);
        }
        View view24 = this.simpleAppIcon;
        if (view24 != null) {
            restoreView(view24);
            view24.setVisibility(0);
            view24.setAlpha(1.0f);
        }
        View view25 = this.simpleCoverIcon;
        if (view25 != null) {
            restoreView(view25);
        }
        View view26 = this.detailCoverImg;
        if (view26 != null) {
            restoreView(view26);
            if (z) {
                this.mediaDetailViewProvider.resetCoverImgCornerRadius();
            }
        }
        View view27 = this.detailMediaOutputBtn;
        if (view27 != null) {
            restoreView(view27);
        }
        View view28 = this.detailDefaultTip;
        if (view28 != null) {
            restoreView(view28);
        }
        View view29 = this.detailTitle;
        if (view29 != null) {
            restoreView(view29);
        }
        View view30 = this.detailText;
        if (view30 != null) {
            restoreView(view30);
        }
        View view31 = this.detailPreButton;
        if (view31 != null) {
            restoreView(view31);
        }
        View view32 = this.detailPlayOrPauseButton;
        if (view32 != null) {
            restoreView(view32);
            View dotLoadingView2 = this.mediaDetailViewProvider.getDotLoadingView();
            if (dotLoadingView2 != null && this.mediaDetailViewProvider.isMediaLoading(dotLoadingView2)) {
                view32.setVisibility(4);
            }
        }
        View view33 = this.detailNextButton;
        if (view33 != null) {
            restoreView(view33);
        }
        View view34 = this.detailBlurOverlayPlaceholder;
        if (view34 != null) {
            restoreView(view34);
        }
        View view35 = this.detailVolumeSeekBarPlaceholder;
        if (view35 != null) {
            restoreView(view35);
        }
        View view36 = this.detailSeekBarPlaceholder;
        if (view36 != null) {
            restoreView(view36);
        }
        View view37 = this.detailCouiSeekBar;
        if (view37 != null) {
            restoreView(view37);
        }
        View view38 = this.detailFavoritePlaceholder;
        if (view38 != null) {
            restoreView(view38);
        }
        View view39 = this.detailLyricPlaceholder;
        if (view39 != null) {
            restoreView(view39);
        }
        View view40 = this.detailBgView;
        if (view40 != null) {
            restoreView(view40);
        }
        View view41 = this.detailAppIcon;
        if (view41 != null) {
            restoreView(view41);
            this.mediaDetailViewProvider.resetAppIconCornerRadius();
        }
        View view42 = this.detailCoverIcon;
        if (view42 != null) {
            restoreView(view42);
        }
        if (z) {
            this.mediaSimpleViewProvider.setLaunchingAnimating(false);
            this.mediaDetailViewProvider.setLaunchingAnimating(false);
        }
    }

    public final void finishExpandEarly(String str, boolean z) {
        if (this.isManualFinish) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("finishExpandEarly: reason=", str), null, 8);
        expandTexts(1.0f);
        expandButtons(1.0f);
        expandBlurOverlay(1.0f);
        expandBgView(1.0f);
        expandVolumeSeekBar(1.0f);
        expandSeekBar(1.0f);
        expandCouiSeekBar(1.0f);
        expandFavorite(1.0f);
        expandLyric(1.0f);
        finishExpand(false);
        if (z) {
            this.mediaDetailViewProvider.delegateCoverClipToMasterClip();
        }
        this.isManualFinish = true;
    }

    public final float getBetweenInt(float f, int i, int i2) {
        return this.isLaunching ? MathUtils.lerp(i, i2, f) : MathUtils.lerp(i2, i, f);
    }

    public final float getCarouselScaleX() {
        return this.carouselScaleX;
    }

    public final float getCarouselScaleY() {
        return this.carouselScaleY;
    }

    public final MediaAnimValue getCurrentAnimValue() {
        return this.currentAnimValue;
    }

    public final MediaAnimValue getInterruptedAnimValue() {
        MediaAnimValue mediaAnimValue;
        if (this.isManualFinish || (mediaAnimValue = this.currentAnimValue) == null) {
            return null;
        }
        return mediaAnimValue.copy();
    }

    public final List<View> getMediaChildViews() {
        return this.mediaChildViews;
    }

    public final View getMediaPageIndicator() {
        return this.mediaPageIndicator;
    }

    public final View getProgressiveBlurOverlay() {
        return this.progressiveBlurOverlay;
    }

    public final MediaTransitionCornerRadii getTransitionCornerRadii() {
        return this.transitionCornerRadii;
    }

    public final void prepareExpand(boolean z, MediaAnimValue mediaAnimValue) {
        TransitionAnimator.State state;
        TransitionAnimator.State stateCalculateLocValue$default;
        TransitionAnimator.State state2;
        TransitionAnimator.State state3;
        TransitionAnimator.State state4;
        int i;
        this.mediaSimpleViewProvider.setLaunchingAnimating(true);
        this.mediaDetailViewProvider.setLaunchingAnimating(true);
        this.mediaDetailToken = this.mediaDetailViewProvider.getToken();
        if (!z) {
            this.mediaSimpleViewProvider.getClass();
        }
        this.isLaunching = z;
        this.isManualFinish = false;
        this.currentAnimValue = mediaAnimValue;
        MediaViewProvider mediaViewProvider = this.mediaSimpleViewProvider;
        this.simpleViewPressScale = mediaViewProvider.getPressScale();
        this.simpleCoverImg = mediaViewProvider.getCoverImg();
        this.simpleMediaOutputBtn = mediaViewProvider.getMediaOutputBtn();
        this.simpleDefaultTip = mediaViewProvider.getDefaultTip();
        this.simpleTitle = mediaViewProvider.getTitle();
        this.simpleText = mediaViewProvider.getText();
        this.simplePreButton = mediaViewProvider.getPreButton();
        this.simplePlayOrPauseButton = mediaViewProvider.getPlayOrPauseButton();
        this.simpleNextButton = mediaViewProvider.getNextButton();
        this.simpleBlurOverlayPlaceholder = mediaViewProvider.getBlurOverlayPlaceholder();
        this.simpleVolumeSeekBarPlaceholder = mediaViewProvider.getVolumeSeekBarPlaceholder();
        this.simpleSeekBarPlaceholder = mediaViewProvider.getSeekBarPlaceholder();
        this.simpleCouiSeekBar = mediaViewProvider.getCouiSeekBar();
        this.simpleFavoritePlaceholder = mediaViewProvider.getFavoritePlaceholder();
        this.simpleLyricPlaceholder = mediaViewProvider.getLyricPlaceholder();
        this.simpleAppIcon = mediaViewProvider.getAppIcon();
        this.simpleCoverIcon = mediaViewProvider.getCoverIconOverlay();
        this.simpleBgView = mediaViewProvider.getBgView();
        MediaViewProvider mediaViewProvider2 = this.mediaDetailViewProvider;
        this.mediaChildViews = mediaViewProvider2.getChildViews();
        this.mediaPageIndicator = mediaViewProvider2.getMediaPageIndicator();
        this.progressiveBlurOverlay = mediaViewProvider2.getProgressiveBlurOverlay();
        this.detailBlurOverlayPlaceholder = mediaViewProvider2.getBlurOverlayPlaceholder();
        this.detailVolumeSeekBarPlaceholder = mediaViewProvider2.getVolumeSeekBarPlaceholder();
        this.detailSeekBarPlaceholder = mediaViewProvider2.getSeekBarPlaceholder();
        this.detailCouiSeekBar = mediaViewProvider2.getCouiSeekBar();
        this.detailFavoritePlaceholder = mediaViewProvider2.getFavoritePlaceholder();
        this.detailLyricPlaceholder = mediaViewProvider2.getLyricPlaceholder();
        this.mediaCarouselLayout = mediaViewProvider2.getCarouselLayout();
        View container = mediaViewProvider2.getContainer();
        this.detailContainer = container;
        this.isRtl = Boolean.valueOf(container != null && container.getLayoutDirection() == 1);
        this.detailCoverImg = mediaViewProvider2.getCoverImg();
        this.detailMediaOutputBtn = mediaViewProvider2.getMediaOutputBtn();
        this.detailAppIcon = mediaViewProvider2.getAppIcon();
        this.detailCoverIcon = mediaViewProvider2.getCoverIconOverlay();
        this.detailDefaultTip = mediaViewProvider2.getDefaultTip();
        this.detailTitle = mediaViewProvider2.getTitle();
        this.detailText = mediaViewProvider2.getText();
        this.detailPreButton = mediaViewProvider2.getPreButton();
        this.detailPlayOrPauseButton = mediaViewProvider2.getPlayOrPauseButton();
        this.detailNextButton = mediaViewProvider2.getNextButton();
        this.detailBgView = mediaViewProvider2.getBgView();
        MediaViewProvider mediaViewProvider3 = this.mediaSimpleViewProvider;
        this.simpleViewPressScale = mediaViewProvider3.getPressScale();
        View view = this.simpleCoverImg;
        if (view != null) {
            TransitionAnimator.State stateCalculateLocValue$default2 = calculateLocValue$default(this, view, null, 30);
            if (stateCalculateLocValue$default2 != null) {
                Float coverImgRadius = mediaViewProvider3.getCoverImgRadius();
                if (coverImgRadius != null) {
                    stateCalculateLocValue$default2.setTopCornerRadius(coverImgRadius.floatValue());
                }
                Float coverImgBottomRadius = mediaViewProvider3.getCoverImgBottomRadius();
                if (coverImgBottomRadius != null) {
                    stateCalculateLocValue$default2.setBottomCornerRadius(coverImgBottomRadius.floatValue());
                }
            } else {
                stateCalculateLocValue$default2 = null;
            }
            state = stateCalculateLocValue$default2;
        } else {
            state = null;
        }
        View view2 = this.simpleMediaOutputBtn;
        TransitionAnimator.State stateCalculateLocValue$default3 = view2 != null ? calculateLocValue$default(this, view2, new MediaPanelState(), 26) : null;
        View view3 = this.simpleDefaultTip;
        if (view3 != null) {
            boolean z2 = view3.getVisibility() == 8;
            if (z2) {
                view3.setVisibility(4);
            }
            stateCalculateLocValue$default = calculateLocValue$default(this, view3, new MediaPanelState(), 26);
            if (z2) {
                view3.setVisibility(8);
            }
        } else {
            stateCalculateLocValue$default = null;
        }
        View view4 = this.simpleTitle;
        TransitionAnimator.State stateCalculateLocValue$default4 = view4 != null ? calculateLocValue$default(this, view4, new MediaPanelState(), 18) : null;
        View view5 = this.simpleText;
        TransitionAnimator.State stateCalculateLocValue$default5 = view5 != null ? calculateLocValue$default(this, view5, new MediaPanelState(), 18) : null;
        View view6 = this.simplePreButton;
        TransitionAnimator.State stateCalculateLocValue$default6 = view6 != null ? calculateLocValue$default(this, view6, new MediaPanelState(), 26) : null;
        View view7 = this.simplePlayOrPauseButton;
        TransitionAnimator.State stateCalculateLocValue$default7 = view7 != null ? calculateLocValue$default(this, view7, new MediaPanelState(), 26) : null;
        View view8 = this.simpleNextButton;
        TransitionAnimator.State stateCalculateLocValue$default8 = view8 != null ? calculateLocValue$default(this, view8, new MediaPanelState(), 26) : null;
        View view9 = this.simpleBlurOverlayPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default9 = view9 != null ? calculateLocValue$default(this, view9, new MediaPanelState(), 26) : null;
        View view10 = this.simpleVolumeSeekBarPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default10 = view10 != null ? calculateLocValue$default(this, view10, new MediaPanelState(), 26) : null;
        View view11 = this.simpleSeekBarPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default11 = view11 != null ? calculateLocValue$default(this, view11, new MediaPanelState(), 26) : null;
        View view12 = this.simpleCouiSeekBar;
        TransitionAnimator.State stateCalculateLocValue$default12 = view12 != null ? calculateLocValue$default(this, view12, new MediaPanelState(), 26) : null;
        View view13 = this.simpleFavoritePlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default13 = view13 != null ? calculateLocValue$default(this, view13, new MediaPanelState(), 26) : null;
        View view14 = this.simpleLyricPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default14 = view14 != null ? calculateLocValue$default(this, view14, new MediaPanelState(), 26) : null;
        View view15 = this.simpleBgView;
        TransitionAnimator.State stateCalculateLocValue$default15 = view15 != null ? calculateLocValue$default(this, view15, new MediaPanelState(), 26) : null;
        View view16 = this.simpleAppIcon;
        if (view16 != null) {
            TransitionAnimator.State stateCalculateLocValue$default16 = calculateLocValue$default(this, view16, new MediaPanelState(), 26);
            if (stateCalculateLocValue$default16 != null) {
                Float appIconRadius = mediaViewProvider3.getAppIconRadius();
                if (appIconRadius != null) {
                    stateCalculateLocValue$default16.setTopCornerRadius(appIconRadius.floatValue());
                }
            } else {
                stateCalculateLocValue$default16 = null;
            }
            state2 = stateCalculateLocValue$default16;
        } else {
            state2 = null;
        }
        View view17 = this.simpleCoverIcon;
        this.mediaOriginSimpleAnimValue = new MediaAnimValue(state, stateCalculateLocValue$default3, stateCalculateLocValue$default, stateCalculateLocValue$default4, stateCalculateLocValue$default5, stateCalculateLocValue$default6, stateCalculateLocValue$default7, stateCalculateLocValue$default8, stateCalculateLocValue$default9, stateCalculateLocValue$default10, stateCalculateLocValue$default11, stateCalculateLocValue$default12, stateCalculateLocValue$default13, stateCalculateLocValue$default14, stateCalculateLocValue$default15, state2, view17 != null ? calculateLocValue$default(this, view17, new MediaPanelState(), 10) : null);
        MediaViewProvider mediaViewProvider4 = this.mediaDetailViewProvider;
        View view18 = this.detailCoverImg;
        if (view18 != null) {
            TransitionAnimator.State stateCalculateLocValue$default17 = calculateLocValue$default(this, view18, null, 28);
            if (stateCalculateLocValue$default17 != null) {
                Float containerCornerRadius = mediaViewProvider4.getContainerCornerRadius();
                if (containerCornerRadius == null) {
                    containerCornerRadius = mediaViewProvider4.getCoverImgRadius();
                }
                if (containerCornerRadius != null) {
                    stateCalculateLocValue$default17.setTopCornerRadius(containerCornerRadius.floatValue());
                }
                Float coverImgBottomRadius2 = mediaViewProvider4.getCoverImgBottomRadius();
                if (coverImgBottomRadius2 != null) {
                    stateCalculateLocValue$default17.setBottomCornerRadius(coverImgBottomRadius2.floatValue());
                }
            } else {
                stateCalculateLocValue$default17 = null;
            }
            state3 = stateCalculateLocValue$default17;
        } else {
            state3 = null;
        }
        View view19 = this.detailMediaOutputBtn;
        TransitionAnimator.State stateCalculateLocValue$default18 = view19 != null ? calculateLocValue$default(this, view19, null, 28) : null;
        View view20 = this.detailDefaultTip;
        TransitionAnimator.State stateCalculateLocValue$default19 = view20 != null ? calculateLocValue$default(this, view20, null, 28) : null;
        View view21 = this.detailTitle;
        TransitionAnimator.State stateCalculateLocValue$default20 = view21 != null ? calculateLocValue$default(this, view21, null, 20) : null;
        View view22 = this.detailText;
        TransitionAnimator.State stateCalculateLocValue$default21 = view22 != null ? calculateLocValue$default(this, view22, null, 20) : null;
        View view23 = this.detailPreButton;
        TransitionAnimator.State stateCalculateLocValue$default22 = view23 != null ? calculateLocValue$default(this, view23, null, 28) : null;
        View view24 = this.detailPlayOrPauseButton;
        TransitionAnimator.State stateCalculateLocValue$default23 = view24 != null ? calculateLocValue$default(this, view24, null, 28) : null;
        View view25 = this.detailNextButton;
        TransitionAnimator.State stateCalculateLocValue$default24 = view25 != null ? calculateLocValue$default(this, view25, null, 28) : null;
        View view26 = this.detailBlurOverlayPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default25 = view26 != null ? calculateLocValue$default(this, view26, null, 28) : null;
        View view27 = this.detailVolumeSeekBarPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default26 = view27 != null ? calculateLocValue$default(this, view27, null, 28) : null;
        View view28 = this.detailSeekBarPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default27 = view28 != null ? calculateLocValue$default(this, view28, null, 28) : null;
        View view29 = this.detailCouiSeekBar;
        TransitionAnimator.State stateCalculateLocValue$default28 = view29 != null ? calculateLocValue$default(this, view29, null, 28) : null;
        View view30 = this.detailFavoritePlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default29 = view30 != null ? calculateLocValue$default(this, view30, null, 28) : null;
        View view31 = this.detailLyricPlaceholder;
        TransitionAnimator.State stateCalculateLocValue$default30 = view31 != null ? calculateLocValue$default(this, view31, null, 28) : null;
        View view32 = this.detailBgView;
        TransitionAnimator.State stateCalculateLocValue$default31 = view32 != null ? calculateLocValue$default(this, view32, null, 28) : null;
        View view33 = this.detailAppIcon;
        if (view33 != null) {
            boolean z3 = view33.getVisibility() == 8;
            if (z3) {
                view33.setVisibility(4);
            }
            TransitionAnimator.State stateCalculateLocValue$default32 = calculateLocValue$default(this, view33, null, 28);
            if (stateCalculateLocValue$default32 != null) {
                Float appIconRadius2 = mediaViewProvider4.getAppIconRadius();
                if (appIconRadius2 != null) {
                    stateCalculateLocValue$default32.setTopCornerRadius(appIconRadius2.floatValue());
                }
            } else {
                stateCalculateLocValue$default32 = null;
            }
            if (z3) {
                view33.setVisibility(8);
            }
            state4 = stateCalculateLocValue$default32;
        } else {
            state4 = null;
        }
        View view34 = this.detailCoverIcon;
        MediaAnimValue mediaAnimValue2 = new MediaAnimValue(state3, stateCalculateLocValue$default18, stateCalculateLocValue$default19, stateCalculateLocValue$default20, stateCalculateLocValue$default21, stateCalculateLocValue$default22, stateCalculateLocValue$default23, stateCalculateLocValue$default24, stateCalculateLocValue$default25, stateCalculateLocValue$default26, stateCalculateLocValue$default27, stateCalculateLocValue$default28, stateCalculateLocValue$default29, stateCalculateLocValue$default30, stateCalculateLocValue$default31, state4, view34 != null ? calculateLocValue$default(this, view34, null, 28) : null);
        this.mediaOriginDetailAnimValue = mediaAnimValue2;
        if (mediaAnimValue == null) {
            if (z) {
                MediaAnimValue mediaAnimValue3 = this.mediaOriginSimpleAnimValue;
                if (mediaAnimValue3 == null) {
                    mediaAnimValue3 = null;
                }
                this.currentAnimValue = mediaAnimValue3.copy();
            } else {
                this.currentAnimValue = mediaAnimValue2.copy();
            }
            MediaAnimValue mediaAnimValue4 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue4 == null) {
                mediaAnimValue4 = null;
            }
            this.mediaSimpleAnimValue = mediaAnimValue4.copy();
            MediaAnimValue mediaAnimValue5 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue5 == null) {
                mediaAnimValue5 = null;
            }
            this.mediaDetailAnimValue = mediaAnimValue5.copy();
        } else if (z) {
            this.mediaSimpleAnimValue = mediaAnimValue.copy();
            MediaAnimValue mediaAnimValue6 = this.mediaOriginDetailAnimValue;
            if (mediaAnimValue6 == null) {
                mediaAnimValue6 = null;
            }
            this.mediaDetailAnimValue = mediaAnimValue6.copy();
        } else {
            this.mediaDetailAnimValue = mediaAnimValue.copy();
            MediaAnimValue mediaAnimValue7 = this.mediaOriginSimpleAnimValue;
            if (mediaAnimValue7 == null) {
                mediaAnimValue7 = null;
            }
            this.mediaSimpleAnimValue = mediaAnimValue7.copy();
            this.currentAnimValue = mediaAnimValue.copy();
        }
        View view35 = this.simpleCoverImg;
        if (view35 != null) {
            View view36 = this.detailCoverImg;
            MediaAnimValue mediaAnimValue8 = this.mediaSimpleAnimValue;
            if (mediaAnimValue8 == null) {
                mediaAnimValue8 = null;
            }
            TransitionAnimator.State coverImgLocValue = mediaAnimValue8.getCoverImgLocValue();
            MediaAnimValue mediaAnimValue9 = this.mediaDetailAnimValue;
            if (mediaAnimValue9 == null) {
                mediaAnimValue9 = null;
            }
            i = 8;
            viewAddGhostView(view35, true, view36, coverImgLocValue, mediaAnimValue9.getCoverImgLocValue());
        } else {
            i = 8;
        }
        View view37 = this.simpleBlurOverlayPlaceholder;
        if (view37 != null) {
            View view38 = this.detailBlurOverlayPlaceholder;
            MediaAnimValue mediaAnimValue10 = this.mediaSimpleAnimValue;
            if (mediaAnimValue10 == null) {
                mediaAnimValue10 = null;
            }
            TransitionAnimator.State blurOverlayLocValue = mediaAnimValue10.getBlurOverlayLocValue();
            MediaAnimValue mediaAnimValue11 = this.mediaDetailAnimValue;
            if (mediaAnimValue11 == null) {
                mediaAnimValue11 = null;
            }
            viewAddGhostView(view37, true, view38, blurOverlayLocValue, mediaAnimValue11.getBlurOverlayLocValue());
        }
        View view39 = this.simpleVolumeSeekBarPlaceholder;
        if (view39 != null) {
            View view40 = this.detailVolumeSeekBarPlaceholder;
            MediaAnimValue mediaAnimValue12 = this.mediaSimpleAnimValue;
            if (mediaAnimValue12 == null) {
                mediaAnimValue12 = null;
            }
            TransitionAnimator.State volumeSeekBarLocValue = mediaAnimValue12.getVolumeSeekBarLocValue();
            MediaAnimValue mediaAnimValue13 = this.mediaDetailAnimValue;
            if (mediaAnimValue13 == null) {
                mediaAnimValue13 = null;
            }
            viewAddGhostView(view39, true, view40, volumeSeekBarLocValue, mediaAnimValue13.getVolumeSeekBarLocValue());
        }
        View view41 = this.simpleMediaOutputBtn;
        if (view41 != null) {
            View view42 = this.detailMediaOutputBtn;
            MediaAnimValue mediaAnimValue14 = this.mediaSimpleAnimValue;
            if (mediaAnimValue14 == null) {
                mediaAnimValue14 = null;
            }
            TransitionAnimator.State mediaOutputBtnLocValue = mediaAnimValue14.getMediaOutputBtnLocValue();
            MediaAnimValue mediaAnimValue15 = this.mediaDetailAnimValue;
            if (mediaAnimValue15 == null) {
                mediaAnimValue15 = null;
            }
            viewAddGhostView(view41, true, view42, mediaOutputBtnLocValue, mediaAnimValue15.getMediaOutputBtnLocValue());
        }
        View view43 = this.simpleDefaultTip;
        if (view43 != null) {
            View view44 = this.detailDefaultTip;
            MediaAnimValue mediaAnimValue16 = this.mediaSimpleAnimValue;
            if (mediaAnimValue16 == null) {
                mediaAnimValue16 = null;
            }
            TransitionAnimator.State defaultTipLocValue = mediaAnimValue16.getDefaultTipLocValue();
            MediaAnimValue mediaAnimValue17 = this.mediaDetailAnimValue;
            if (mediaAnimValue17 == null) {
                mediaAnimValue17 = null;
            }
            viewAddGhostView(view43, true, view44, defaultTipLocValue, mediaAnimValue17.getDefaultTipLocValue());
        }
        View view45 = this.simpleSeekBarPlaceholder;
        if (view45 != null) {
            View view46 = this.detailSeekBarPlaceholder;
            MediaAnimValue mediaAnimValue18 = this.mediaSimpleAnimValue;
            if (mediaAnimValue18 == null) {
                mediaAnimValue18 = null;
            }
            TransitionAnimator.State seekBarLocValue = mediaAnimValue18.getSeekBarLocValue();
            MediaAnimValue mediaAnimValue19 = this.mediaDetailAnimValue;
            if (mediaAnimValue19 == null) {
                mediaAnimValue19 = null;
            }
            viewAddGhostView(view45, true, view46, seekBarLocValue, mediaAnimValue19.getSeekBarLocValue());
        }
        View view47 = this.simpleCouiSeekBar;
        if (view47 != null) {
            View view48 = this.detailCouiSeekBar;
            MediaAnimValue mediaAnimValue20 = this.mediaSimpleAnimValue;
            if (mediaAnimValue20 == null) {
                mediaAnimValue20 = null;
            }
            TransitionAnimator.State couiSeekBarLocValue = mediaAnimValue20.getCouiSeekBarLocValue();
            MediaAnimValue mediaAnimValue21 = this.mediaDetailAnimValue;
            if (mediaAnimValue21 == null) {
                mediaAnimValue21 = null;
            }
            viewAddGhostView(view47, true, view48, couiSeekBarLocValue, mediaAnimValue21.getCouiSeekBarLocValue());
        }
        View view49 = this.simpleFavoritePlaceholder;
        if (view49 != null) {
            View view50 = this.detailFavoritePlaceholder;
            MediaAnimValue mediaAnimValue22 = this.mediaSimpleAnimValue;
            if (mediaAnimValue22 == null) {
                mediaAnimValue22 = null;
            }
            TransitionAnimator.State favoriteLocValue = mediaAnimValue22.getFavoriteLocValue();
            MediaAnimValue mediaAnimValue23 = this.mediaDetailAnimValue;
            if (mediaAnimValue23 == null) {
                mediaAnimValue23 = null;
            }
            viewAddGhostView(view49, true, view50, favoriteLocValue, mediaAnimValue23.getFavoriteLocValue());
        }
        View view51 = this.simpleTitle;
        if (view51 != null) {
            View view52 = this.detailTitle;
            MediaAnimValue mediaAnimValue24 = this.mediaSimpleAnimValue;
            if (mediaAnimValue24 == null) {
                mediaAnimValue24 = null;
            }
            TransitionAnimator.State titleLocValue = mediaAnimValue24.getTitleLocValue();
            MediaAnimValue mediaAnimValue25 = this.mediaDetailAnimValue;
            if (mediaAnimValue25 == null) {
                mediaAnimValue25 = null;
            }
            viewAddGhostView(view51, true, view52, titleLocValue, mediaAnimValue25.getTitleLocValue());
        }
        View view53 = this.simpleText;
        if (view53 != null) {
            View view54 = this.detailText;
            MediaAnimValue mediaAnimValue26 = this.mediaSimpleAnimValue;
            if (mediaAnimValue26 == null) {
                mediaAnimValue26 = null;
            }
            TransitionAnimator.State textLocValue = mediaAnimValue26.getTextLocValue();
            MediaAnimValue mediaAnimValue27 = this.mediaDetailAnimValue;
            if (mediaAnimValue27 == null) {
                mediaAnimValue27 = null;
            }
            viewAddGhostView(view53, true, view54, textLocValue, mediaAnimValue27.getTextLocValue());
        }
        View view55 = this.simplePreButton;
        if (view55 != null) {
            View view56 = this.detailPreButton;
            MediaAnimValue mediaAnimValue28 = this.mediaSimpleAnimValue;
            if (mediaAnimValue28 == null) {
                mediaAnimValue28 = null;
            }
            TransitionAnimator.State preButtonLocValue = mediaAnimValue28.getPreButtonLocValue();
            MediaAnimValue mediaAnimValue29 = this.mediaDetailAnimValue;
            if (mediaAnimValue29 == null) {
                mediaAnimValue29 = null;
            }
            viewAddGhostView(view55, true, view56, preButtonLocValue, mediaAnimValue29.getPreButtonLocValue());
        }
        View view57 = this.simplePlayOrPauseButton;
        if (view57 != null) {
            View view58 = this.detailPlayOrPauseButton;
            MediaAnimValue mediaAnimValue30 = this.mediaSimpleAnimValue;
            if (mediaAnimValue30 == null) {
                mediaAnimValue30 = null;
            }
            TransitionAnimator.State pauseOrPlayLocValue = mediaAnimValue30.getPauseOrPlayLocValue();
            MediaAnimValue mediaAnimValue31 = this.mediaDetailAnimValue;
            if (mediaAnimValue31 == null) {
                mediaAnimValue31 = null;
            }
            viewAddGhostView(view57, true, view58, pauseOrPlayLocValue, mediaAnimValue31.getPauseOrPlayLocValue());
        }
        View view59 = this.simpleNextButton;
        if (view59 != null) {
            View view60 = this.detailNextButton;
            MediaAnimValue mediaAnimValue32 = this.mediaSimpleAnimValue;
            if (mediaAnimValue32 == null) {
                mediaAnimValue32 = null;
            }
            TransitionAnimator.State nextButtonLocValue = mediaAnimValue32.getNextButtonLocValue();
            MediaAnimValue mediaAnimValue33 = this.mediaDetailAnimValue;
            if (mediaAnimValue33 == null) {
                mediaAnimValue33 = null;
            }
            viewAddGhostView(view59, true, view60, nextButtonLocValue, mediaAnimValue33.getNextButtonLocValue());
        }
        View view61 = this.simpleLyricPlaceholder;
        if (view61 != null) {
            View view62 = this.detailLyricPlaceholder;
            MediaAnimValue mediaAnimValue34 = this.mediaSimpleAnimValue;
            if (mediaAnimValue34 == null) {
                mediaAnimValue34 = null;
            }
            TransitionAnimator.State lyricLocValue = mediaAnimValue34.getLyricLocValue();
            MediaAnimValue mediaAnimValue35 = this.mediaDetailAnimValue;
            if (mediaAnimValue35 == null) {
                mediaAnimValue35 = null;
            }
            viewAddGhostView(view61, true, view62, lyricLocValue, mediaAnimValue35.getLyricLocValue());
        }
        View view63 = this.simpleBgView;
        if (view63 != null) {
            View view64 = this.detailBgView;
            MediaAnimValue mediaAnimValue36 = this.mediaSimpleAnimValue;
            if (mediaAnimValue36 == null) {
                mediaAnimValue36 = null;
            }
            TransitionAnimator.State bgViewLocValue = mediaAnimValue36.getBgViewLocValue();
            MediaAnimValue mediaAnimValue37 = this.mediaDetailAnimValue;
            if (mediaAnimValue37 == null) {
                mediaAnimValue37 = null;
            }
            viewAddGhostView(view63, true, view64, bgViewLocValue, mediaAnimValue37.getBgViewLocValue());
        }
        View view65 = this.simpleAppIcon;
        if (view65 != null) {
            if (view65.getVisibility() == 0 && !isViewOrAncestorGone(view65)) {
                view65.setAlpha(1.0f);
            }
            View view66 = this.detailAppIcon;
            MediaAnimValue mediaAnimValue38 = this.mediaSimpleAnimValue;
            if (mediaAnimValue38 == null) {
                mediaAnimValue38 = null;
            }
            TransitionAnimator.State appIconLocValue = mediaAnimValue38.getAppIconLocValue();
            MediaAnimValue mediaAnimValue39 = this.mediaDetailAnimValue;
            if (mediaAnimValue39 == null) {
                mediaAnimValue39 = null;
            }
            viewAddGhostView(view65, true, view66, appIconLocValue, mediaAnimValue39.getAppIconLocValue());
        }
        View view67 = this.simpleCoverIcon;
        if (view67 != null) {
            View view68 = this.detailCoverIcon;
            MediaAnimValue mediaAnimValue40 = this.mediaSimpleAnimValue;
            if (mediaAnimValue40 == null) {
                mediaAnimValue40 = null;
            }
            TransitionAnimator.State coverIconLocValue = mediaAnimValue40.getCoverIconLocValue();
            MediaAnimValue mediaAnimValue41 = this.mediaDetailAnimValue;
            if (mediaAnimValue41 == null) {
                mediaAnimValue41 = null;
            }
            viewAddGhostView(view67, true, view68, coverIconLocValue, mediaAnimValue41.getCoverIconLocValue());
        }
        View view69 = this.detailCoverImg;
        if (view69 != null) {
            View view70 = this.simpleCoverImg;
            MediaAnimValue mediaAnimValue42 = this.mediaDetailAnimValue;
            if (mediaAnimValue42 == null) {
                mediaAnimValue42 = null;
            }
            TransitionAnimator.State coverImgLocValue2 = mediaAnimValue42.getCoverImgLocValue();
            MediaAnimValue mediaAnimValue43 = this.mediaSimpleAnimValue;
            if (mediaAnimValue43 == null) {
                mediaAnimValue43 = null;
            }
            viewAddGhostView(view69, false, view70, coverImgLocValue2, mediaAnimValue43.getCoverImgLocValue());
        }
        View view71 = this.detailBlurOverlayPlaceholder;
        if (view71 != null) {
            View view72 = this.simpleBlurOverlayPlaceholder;
            MediaAnimValue mediaAnimValue44 = this.mediaDetailAnimValue;
            if (mediaAnimValue44 == null) {
                mediaAnimValue44 = null;
            }
            TransitionAnimator.State blurOverlayLocValue2 = mediaAnimValue44.getBlurOverlayLocValue();
            MediaAnimValue mediaAnimValue45 = this.mediaSimpleAnimValue;
            if (mediaAnimValue45 == null) {
                mediaAnimValue45 = null;
            }
            viewAddGhostView(view71, false, view72, blurOverlayLocValue2, mediaAnimValue45.getBlurOverlayLocValue());
        }
        View view73 = this.detailVolumeSeekBarPlaceholder;
        if (view73 != null) {
            View view74 = this.simpleVolumeSeekBarPlaceholder;
            MediaAnimValue mediaAnimValue46 = this.mediaDetailAnimValue;
            if (mediaAnimValue46 == null) {
                mediaAnimValue46 = null;
            }
            TransitionAnimator.State volumeSeekBarLocValue2 = mediaAnimValue46.getVolumeSeekBarLocValue();
            MediaAnimValue mediaAnimValue47 = this.mediaSimpleAnimValue;
            if (mediaAnimValue47 == null) {
                mediaAnimValue47 = null;
            }
            viewAddGhostView(view73, false, view74, volumeSeekBarLocValue2, mediaAnimValue47.getVolumeSeekBarLocValue());
        }
        View view75 = this.detailMediaOutputBtn;
        if (view75 != null) {
            View view76 = this.simpleMediaOutputBtn;
            MediaAnimValue mediaAnimValue48 = this.mediaDetailAnimValue;
            if (mediaAnimValue48 == null) {
                mediaAnimValue48 = null;
            }
            TransitionAnimator.State mediaOutputBtnLocValue2 = mediaAnimValue48.getMediaOutputBtnLocValue();
            MediaAnimValue mediaAnimValue49 = this.mediaSimpleAnimValue;
            if (mediaAnimValue49 == null) {
                mediaAnimValue49 = null;
            }
            viewAddGhostView(view75, false, view76, mediaOutputBtnLocValue2, mediaAnimValue49.getMediaOutputBtnLocValue());
        }
        View view77 = this.detailDefaultTip;
        if (view77 != null) {
            View view78 = this.simpleDefaultTip;
            MediaAnimValue mediaAnimValue50 = this.mediaDetailAnimValue;
            if (mediaAnimValue50 == null) {
                mediaAnimValue50 = null;
            }
            TransitionAnimator.State defaultTipLocValue2 = mediaAnimValue50.getDefaultTipLocValue();
            MediaAnimValue mediaAnimValue51 = this.mediaSimpleAnimValue;
            if (mediaAnimValue51 == null) {
                mediaAnimValue51 = null;
            }
            viewAddGhostView(view77, false, view78, defaultTipLocValue2, mediaAnimValue51.getDefaultTipLocValue());
        }
        View view79 = this.detailSeekBarPlaceholder;
        if (view79 != null) {
            View view80 = this.simpleSeekBarPlaceholder;
            MediaAnimValue mediaAnimValue52 = this.mediaDetailAnimValue;
            if (mediaAnimValue52 == null) {
                mediaAnimValue52 = null;
            }
            TransitionAnimator.State seekBarLocValue2 = mediaAnimValue52.getSeekBarLocValue();
            MediaAnimValue mediaAnimValue53 = this.mediaSimpleAnimValue;
            if (mediaAnimValue53 == null) {
                mediaAnimValue53 = null;
            }
            viewAddGhostView(view79, false, view80, seekBarLocValue2, mediaAnimValue53.getSeekBarLocValue());
        }
        View view81 = this.detailCouiSeekBar;
        if (view81 != null) {
            View view82 = this.simpleCouiSeekBar;
            MediaAnimValue mediaAnimValue54 = this.mediaDetailAnimValue;
            if (mediaAnimValue54 == null) {
                mediaAnimValue54 = null;
            }
            TransitionAnimator.State couiSeekBarLocValue2 = mediaAnimValue54.getCouiSeekBarLocValue();
            MediaAnimValue mediaAnimValue55 = this.mediaSimpleAnimValue;
            if (mediaAnimValue55 == null) {
                mediaAnimValue55 = null;
            }
            viewAddGhostView(view81, false, view82, couiSeekBarLocValue2, mediaAnimValue55.getCouiSeekBarLocValue());
        }
        View view83 = this.detailFavoritePlaceholder;
        if (view83 != null) {
            View view84 = this.simpleFavoritePlaceholder;
            MediaAnimValue mediaAnimValue56 = this.mediaDetailAnimValue;
            if (mediaAnimValue56 == null) {
                mediaAnimValue56 = null;
            }
            TransitionAnimator.State favoriteLocValue2 = mediaAnimValue56.getFavoriteLocValue();
            MediaAnimValue mediaAnimValue57 = this.mediaSimpleAnimValue;
            if (mediaAnimValue57 == null) {
                mediaAnimValue57 = null;
            }
            viewAddGhostView(view83, false, view84, favoriteLocValue2, mediaAnimValue57.getFavoriteLocValue());
        }
        View view85 = this.detailTitle;
        if (view85 != null) {
            View view86 = this.simpleTitle;
            MediaAnimValue mediaAnimValue58 = this.mediaDetailAnimValue;
            if (mediaAnimValue58 == null) {
                mediaAnimValue58 = null;
            }
            TransitionAnimator.State titleLocValue2 = mediaAnimValue58.getTitleLocValue();
            MediaAnimValue mediaAnimValue59 = this.mediaSimpleAnimValue;
            if (mediaAnimValue59 == null) {
                mediaAnimValue59 = null;
            }
            viewAddGhostView(view85, false, view86, titleLocValue2, mediaAnimValue59.getTitleLocValue());
        }
        View view87 = this.detailText;
        if (view87 != null) {
            View view88 = this.simpleText;
            MediaAnimValue mediaAnimValue60 = this.mediaDetailAnimValue;
            if (mediaAnimValue60 == null) {
                mediaAnimValue60 = null;
            }
            TransitionAnimator.State textLocValue2 = mediaAnimValue60.getTextLocValue();
            MediaAnimValue mediaAnimValue61 = this.mediaSimpleAnimValue;
            if (mediaAnimValue61 == null) {
                mediaAnimValue61 = null;
            }
            viewAddGhostView(view87, false, view88, textLocValue2, mediaAnimValue61.getTextLocValue());
        }
        View view89 = this.detailPreButton;
        if (view89 != null) {
            View view90 = this.simplePreButton;
            MediaAnimValue mediaAnimValue62 = this.mediaDetailAnimValue;
            if (mediaAnimValue62 == null) {
                mediaAnimValue62 = null;
            }
            TransitionAnimator.State preButtonLocValue2 = mediaAnimValue62.getPreButtonLocValue();
            MediaAnimValue mediaAnimValue63 = this.mediaSimpleAnimValue;
            if (mediaAnimValue63 == null) {
                mediaAnimValue63 = null;
            }
            viewAddGhostView(view89, false, view90, preButtonLocValue2, mediaAnimValue63.getPreButtonLocValue());
        }
        View view91 = this.detailPlayOrPauseButton;
        if (view91 != null) {
            View view92 = this.simplePlayOrPauseButton;
            MediaAnimValue mediaAnimValue64 = this.mediaDetailAnimValue;
            if (mediaAnimValue64 == null) {
                mediaAnimValue64 = null;
            }
            TransitionAnimator.State pauseOrPlayLocValue2 = mediaAnimValue64.getPauseOrPlayLocValue();
            MediaAnimValue mediaAnimValue65 = this.mediaSimpleAnimValue;
            if (mediaAnimValue65 == null) {
                mediaAnimValue65 = null;
            }
            viewAddGhostView(view91, false, view92, pauseOrPlayLocValue2, mediaAnimValue65.getPauseOrPlayLocValue());
        }
        View view93 = this.detailNextButton;
        if (view93 != null) {
            View view94 = this.simpleNextButton;
            MediaAnimValue mediaAnimValue66 = this.mediaDetailAnimValue;
            if (mediaAnimValue66 == null) {
                mediaAnimValue66 = null;
            }
            TransitionAnimator.State nextButtonLocValue2 = mediaAnimValue66.getNextButtonLocValue();
            MediaAnimValue mediaAnimValue67 = this.mediaSimpleAnimValue;
            if (mediaAnimValue67 == null) {
                mediaAnimValue67 = null;
            }
            viewAddGhostView(view93, false, view94, nextButtonLocValue2, mediaAnimValue67.getNextButtonLocValue());
        }
        View view95 = this.detailLyricPlaceholder;
        if (view95 != null) {
            View view96 = this.simpleLyricPlaceholder;
            MediaAnimValue mediaAnimValue68 = this.mediaDetailAnimValue;
            if (mediaAnimValue68 == null) {
                mediaAnimValue68 = null;
            }
            TransitionAnimator.State lyricLocValue2 = mediaAnimValue68.getLyricLocValue();
            MediaAnimValue mediaAnimValue69 = this.mediaSimpleAnimValue;
            if (mediaAnimValue69 == null) {
                mediaAnimValue69 = null;
            }
            viewAddGhostView(view95, false, view96, lyricLocValue2, mediaAnimValue69.getLyricLocValue());
        }
        View view97 = this.detailBgView;
        if (view97 != null) {
            View view98 = this.simpleBgView;
            MediaAnimValue mediaAnimValue70 = this.mediaDetailAnimValue;
            if (mediaAnimValue70 == null) {
                mediaAnimValue70 = null;
            }
            TransitionAnimator.State bgViewLocValue2 = mediaAnimValue70.getBgViewLocValue();
            MediaAnimValue mediaAnimValue71 = this.mediaSimpleAnimValue;
            if (mediaAnimValue71 == null) {
                mediaAnimValue71 = null;
            }
            viewAddGhostView(view97, false, view98, bgViewLocValue2, mediaAnimValue71.getBgViewLocValue());
        }
        View view99 = this.detailAppIcon;
        if (view99 != null) {
            View view100 = this.simpleAppIcon;
            MediaAnimValue mediaAnimValue72 = this.mediaDetailAnimValue;
            if (mediaAnimValue72 == null) {
                mediaAnimValue72 = null;
            }
            TransitionAnimator.State appIconLocValue2 = mediaAnimValue72.getAppIconLocValue();
            MediaAnimValue mediaAnimValue73 = this.mediaSimpleAnimValue;
            if (mediaAnimValue73 == null) {
                mediaAnimValue73 = null;
            }
            viewAddGhostView(view99, false, view100, appIconLocValue2, mediaAnimValue73.getAppIconLocValue());
        }
        View view101 = this.detailCoverIcon;
        if (view101 != null) {
            View view102 = this.simpleCoverIcon;
            MediaAnimValue mediaAnimValue74 = this.mediaDetailAnimValue;
            if (mediaAnimValue74 == null) {
                mediaAnimValue74 = null;
            }
            TransitionAnimator.State coverIconLocValue2 = mediaAnimValue74.getCoverIconLocValue();
            MediaAnimValue mediaAnimValue75 = this.mediaSimpleAnimValue;
            if (mediaAnimValue75 == null) {
                mediaAnimValue75 = null;
            }
            viewAddGhostView(view101, false, view102, coverIconLocValue2, mediaAnimValue75.getCoverIconLocValue());
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "prepareExpand isLaunching" + z + " currentAnimValue" + mediaAnimValue + " ", null, i);
        View view103 = this.detailContainer;
        if (view103 != null) {
            view103.setClickable(true);
        }
        View view104 = this.detailContainer;
        if (view104 != null) {
            ViewExtKt.addOnTouchListener(view104, this.touchListener, false);
        }
    }

    public final void setCarouselScaleX(float f) {
        this.carouselScaleX = f;
    }

    public final void setCarouselScaleY(float f) {
        this.carouselScaleY = f;
    }

    public final void setCurrentAnimValue(MediaAnimValue mediaAnimValue) {
        this.currentAnimValue = mediaAnimValue;
    }

    public final void setTransitionCornerRadii(MediaTransitionCornerRadii mediaTransitionCornerRadii) {
        this.transitionCornerRadii = mediaTransitionCornerRadii;
    }

    public final void viewAddGhostView(View view, boolean z, View view2, TransitionAnimator.State state, TransitionAnimator.State state2) {
        if (view.getVisibility() != 0 || isViewOrAncestorGone(view2) || state == null || state2 == null) {
            return;
        }
        if (!z || this.isLaunching) {
            ViewGroup viewGroup = this.mediaDetailViewRootView;
            if (viewGroup != null) {
                GhostView.addGhost(view, viewGroup).forceHasOverlappingRendering(false);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.mediaSimpleViewRootContainer;
        if (viewGroup2 != null) {
            GhostView.addGhost(view, viewGroup2).forceHasOverlappingRendering(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaViewAnimProperty {
        public float alpha;
        public float alphaPanel;
        public float bottomRadius;
        public float height;
        public float left;
        public float radius;
        public float top;
        public float width;

        public MediaViewAnimProperty(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
            this.left = f;
            this.top = f2;
            this.width = f3;
            this.height = f4;
            this.alpha = f5;
            this.alphaPanel = f6;
            this.radius = f7;
            this.bottomRadius = f8;
        }

        public final MediaViewAnimProperty copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
            return new MediaViewAnimProperty(f, f2, f3, f4, f5, f6, f7, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaViewAnimProperty)) {
                return false;
            }
            MediaViewAnimProperty mediaViewAnimProperty = (MediaViewAnimProperty) obj;
            return Float.compare(this.left, mediaViewAnimProperty.left) == 0 && Float.compare(this.top, mediaViewAnimProperty.top) == 0 && Float.compare(this.width, mediaViewAnimProperty.width) == 0 && Float.compare(this.height, mediaViewAnimProperty.height) == 0 && Float.compare(this.alpha, mediaViewAnimProperty.alpha) == 0 && Float.compare(this.alphaPanel, mediaViewAnimProperty.alphaPanel) == 0 && Float.compare(this.radius, mediaViewAnimProperty.radius) == 0 && Float.compare(this.bottomRadius, mediaViewAnimProperty.bottomRadius) == 0;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final float getAlphaPanel() {
            return this.alphaPanel;
        }

        public final float getBottomRadius() {
            return this.bottomRadius;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getLeft() {
            return this.left;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final float getTop() {
            return this.top;
        }

        public final float getWidth() {
            return this.width;
        }

        public final int hashCode() {
            return Float.hashCode(this.bottomRadius) + ChangeSize$$ExternalSyntheticOutline0.m(this.radius, ChangeSize$$ExternalSyntheticOutline0.m(this.alphaPanel, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m(this.height, ChangeSize$$ExternalSyntheticOutline0.m(this.width, ChangeSize$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.left) * 31, 31), 31), 31), 31), 31), 31);
        }

        public final void setAlpha(float f) {
            this.alpha = f;
        }

        public final void setAlphaPanel(float f) {
            this.alphaPanel = f;
        }

        public final void setBottomRadius(float f) {
            this.bottomRadius = f;
        }

        public final void setHeight(float f) {
            this.height = f;
        }

        public final void setLeft(float f) {
            this.left = f;
        }

        public final void setRadius(float f) {
            this.radius = f;
        }

        public final void setTop(float f) {
            this.top = f;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public String toString() {
            float f = this.left;
            float f2 = this.top;
            float f3 = this.width;
            float f4 = this.height;
            float f5 = this.alpha;
            float f6 = this.alphaPanel;
            float f7 = this.radius;
            float f8 = this.bottomRadius;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("MediaViewAnimProperty(left=", f, ", top=", f2, ", width=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ", height=", f4, ", alpha=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f5, ", alphaPanel=", f6, ", radius=");
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, f7, ", bottomRadius=", f8, ")");
        }

        public /* synthetic */ MediaViewAnimProperty() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaAnimValue {
        private TransitionAnimator.State appIconLocValue;
        private TransitionAnimator.State bgViewLocValue;
        private TransitionAnimator.State blurOverlayLocValue;
        private TransitionAnimator.State couiSeekBarLocValue;
        private TransitionAnimator.State coverIconLocValue;
        private TransitionAnimator.State coverImgLocValue;
        private TransitionAnimator.State defaultTipLocValue;
        private TransitionAnimator.State favoriteLocValue;
        private TransitionAnimator.State lyricLocValue;
        private TransitionAnimator.State mediaOutputBtnLocValue;
        private TransitionAnimator.State nextButtonLocValue;
        private TransitionAnimator.State pauseOrPlayLocValue;
        private TransitionAnimator.State preButtonLocValue;
        private TransitionAnimator.State seekBarLocValue;
        private TransitionAnimator.State textLocValue;
        private TransitionAnimator.State titleLocValue;
        private TransitionAnimator.State volumeSeekBarLocValue;

        public MediaAnimValue(TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3, TransitionAnimator.State state4, TransitionAnimator.State state5, TransitionAnimator.State state6, TransitionAnimator.State state7, TransitionAnimator.State state8, TransitionAnimator.State state9, TransitionAnimator.State state10, TransitionAnimator.State state11, TransitionAnimator.State state12, TransitionAnimator.State state13, TransitionAnimator.State state14, TransitionAnimator.State state15, TransitionAnimator.State state16, TransitionAnimator.State state17) {
            this.coverImgLocValue = state;
            this.mediaOutputBtnLocValue = state2;
            this.defaultTipLocValue = state3;
            this.titleLocValue = state4;
            this.textLocValue = state5;
            this.preButtonLocValue = state6;
            this.pauseOrPlayLocValue = state7;
            this.nextButtonLocValue = state8;
            this.blurOverlayLocValue = state9;
            this.volumeSeekBarLocValue = state10;
            this.seekBarLocValue = state11;
            this.couiSeekBarLocValue = state12;
            this.favoriteLocValue = state13;
            this.lyricLocValue = state14;
            this.bgViewLocValue = state15;
            this.appIconLocValue = state16;
            this.coverIconLocValue = state17;
        }

        public final TransitionAnimator.State component1() {
            return this.coverImgLocValue;
        }

        public final TransitionAnimator.State component10() {
            return this.volumeSeekBarLocValue;
        }

        public final TransitionAnimator.State component11() {
            return this.seekBarLocValue;
        }

        public final TransitionAnimator.State component12() {
            return this.couiSeekBarLocValue;
        }

        public final TransitionAnimator.State component13() {
            return this.favoriteLocValue;
        }

        public final TransitionAnimator.State component14() {
            return this.lyricLocValue;
        }

        public final TransitionAnimator.State component15() {
            return this.bgViewLocValue;
        }

        public final TransitionAnimator.State component16() {
            return this.appIconLocValue;
        }

        public final TransitionAnimator.State component17() {
            return this.coverIconLocValue;
        }

        public final TransitionAnimator.State component2() {
            return this.mediaOutputBtnLocValue;
        }

        public final TransitionAnimator.State component3() {
            return this.defaultTipLocValue;
        }

        public final TransitionAnimator.State component4() {
            return this.titleLocValue;
        }

        public final TransitionAnimator.State component5() {
            return this.textLocValue;
        }

        public final TransitionAnimator.State component6() {
            return this.preButtonLocValue;
        }

        public final TransitionAnimator.State component7() {
            return this.pauseOrPlayLocValue;
        }

        public final TransitionAnimator.State component8() {
            return this.nextButtonLocValue;
        }

        public final TransitionAnimator.State component9() {
            return this.blurOverlayLocValue;
        }

        public final MediaAnimValue copy() {
            TransitionAnimator.State state;
            TransitionAnimator.State state2;
            TransitionAnimator.State state3;
            TransitionAnimator.State state4;
            TransitionAnimator.State state5;
            TransitionAnimator.State state6;
            TransitionAnimator.State state7;
            TransitionAnimator.State state8;
            TransitionAnimator.State state9;
            TransitionAnimator.State state10;
            TransitionAnimator.State state11;
            TransitionAnimator.State state12;
            TransitionAnimator.State state13;
            TransitionAnimator.State state14;
            TransitionAnimator.State state15;
            TransitionAnimator.State state16;
            TransitionAnimator.State state17;
            TransitionAnimator.State stateCopy;
            TransitionAnimator.State stateCopy2;
            TransitionAnimator.State stateCopy3;
            TransitionAnimator.State stateCopy4;
            TransitionAnimator.State stateCopy5;
            TransitionAnimator.State stateCopy6;
            TransitionAnimator.State stateCopy7;
            TransitionAnimator.State stateCopy8;
            TransitionAnimator.State stateCopy9;
            TransitionAnimator.State stateCopy10;
            TransitionAnimator.State stateCopy11;
            TransitionAnimator.State stateCopy12;
            TransitionAnimator.State stateCopy13;
            TransitionAnimator.State stateCopy14;
            TransitionAnimator.State stateCopy15;
            TransitionAnimator.State stateCopy16;
            TransitionAnimator.State stateCopy17;
            TransitionAnimator.State state18 = this.coverImgLocValue;
            if (state18 == null || (stateCopy17 = state18.copy()) == null) {
                state = null;
            } else {
                TransitionAnimator.State state19 = this.coverImgLocValue;
                stateCopy17.setAlpha(state19 != null ? state19.getAlpha() : 1.0f);
                stateCopy17.setPanelAlpha(state19 != null ? state19.getPanelAlpha() : 0.0f);
                state = stateCopy17;
            }
            TransitionAnimator.State state20 = this.mediaOutputBtnLocValue;
            if (state20 == null || (stateCopy16 = state20.copy()) == null) {
                state2 = null;
            } else {
                TransitionAnimator.State state21 = this.mediaOutputBtnLocValue;
                stateCopy16.setAlpha(state21 != null ? state21.getAlpha() : 1.0f);
                stateCopy16.setPanelAlpha(state21 != null ? state21.getPanelAlpha() : 0.0f);
                state2 = stateCopy16;
            }
            TransitionAnimator.State state22 = this.defaultTipLocValue;
            if (state22 == null || (stateCopy15 = state22.copy()) == null) {
                state3 = null;
            } else {
                TransitionAnimator.State state23 = this.defaultTipLocValue;
                stateCopy15.setAlpha(state23 != null ? state23.getAlpha() : 1.0f);
                stateCopy15.setPanelAlpha(state23 != null ? state23.getPanelAlpha() : 0.0f);
                state3 = stateCopy15;
            }
            TransitionAnimator.State state24 = this.titleLocValue;
            if (state24 == null || (stateCopy14 = state24.copy()) == null) {
                state4 = null;
            } else {
                TransitionAnimator.State state25 = this.titleLocValue;
                stateCopy14.setAlpha(state25 != null ? state25.getAlpha() : 1.0f);
                stateCopy14.setPanelAlpha(state25 != null ? state25.getPanelAlpha() : 0.0f);
                state4 = stateCopy14;
            }
            TransitionAnimator.State state26 = this.textLocValue;
            if (state26 == null || (stateCopy13 = state26.copy()) == null) {
                state5 = null;
            } else {
                TransitionAnimator.State state27 = this.textLocValue;
                stateCopy13.setAlpha(state27 != null ? state27.getAlpha() : 1.0f);
                stateCopy13.setPanelAlpha(state27 != null ? state27.getPanelAlpha() : 0.0f);
                state5 = stateCopy13;
            }
            TransitionAnimator.State state28 = this.preButtonLocValue;
            if (state28 == null || (stateCopy12 = state28.copy()) == null) {
                state6 = null;
            } else {
                TransitionAnimator.State state29 = this.preButtonLocValue;
                stateCopy12.setAlpha(state29 != null ? state29.getAlpha() : 1.0f);
                stateCopy12.setPanelAlpha(state29 != null ? state29.getPanelAlpha() : 0.0f);
                state6 = stateCopy12;
            }
            TransitionAnimator.State state30 = this.pauseOrPlayLocValue;
            if (state30 == null || (stateCopy11 = state30.copy()) == null) {
                state7 = null;
            } else {
                TransitionAnimator.State state31 = this.pauseOrPlayLocValue;
                stateCopy11.setAlpha(state31 != null ? state31.getAlpha() : 1.0f);
                stateCopy11.setPanelAlpha(state31 != null ? state31.getPanelAlpha() : 0.0f);
                state7 = stateCopy11;
            }
            TransitionAnimator.State state32 = this.nextButtonLocValue;
            if (state32 == null || (stateCopy10 = state32.copy()) == null) {
                state8 = null;
            } else {
                TransitionAnimator.State state33 = this.nextButtonLocValue;
                stateCopy10.setAlpha(state33 != null ? state33.getAlpha() : 1.0f);
                stateCopy10.setPanelAlpha(state33 != null ? state33.getPanelAlpha() : 0.0f);
                state8 = stateCopy10;
            }
            TransitionAnimator.State state34 = this.blurOverlayLocValue;
            if (state34 == null || (stateCopy9 = state34.copy()) == null) {
                state9 = null;
            } else {
                TransitionAnimator.State state35 = this.blurOverlayLocValue;
                stateCopy9.setAlpha(state35 != null ? state35.getAlpha() : 1.0f);
                stateCopy9.setPanelAlpha(state35 != null ? state35.getPanelAlpha() : 0.0f);
                state9 = stateCopy9;
            }
            TransitionAnimator.State state36 = this.volumeSeekBarLocValue;
            if (state36 == null || (stateCopy8 = state36.copy()) == null) {
                state10 = null;
            } else {
                TransitionAnimator.State state37 = this.volumeSeekBarLocValue;
                stateCopy8.setAlpha(state37 != null ? state37.getAlpha() : 1.0f);
                stateCopy8.setPanelAlpha(state37 != null ? state37.getPanelAlpha() : 0.0f);
                state10 = stateCopy8;
            }
            TransitionAnimator.State state38 = this.seekBarLocValue;
            if (state38 == null || (stateCopy7 = state38.copy()) == null) {
                state11 = null;
            } else {
                TransitionAnimator.State state39 = this.seekBarLocValue;
                stateCopy7.setAlpha(state39 != null ? state39.getAlpha() : 1.0f);
                stateCopy7.setPanelAlpha(state39 != null ? state39.getPanelAlpha() : 0.0f);
                state11 = stateCopy7;
            }
            TransitionAnimator.State state40 = this.couiSeekBarLocValue;
            if (state40 == null || (stateCopy6 = state40.copy()) == null) {
                state12 = null;
            } else {
                TransitionAnimator.State state41 = this.couiSeekBarLocValue;
                stateCopy6.setAlpha(state41 != null ? state41.getAlpha() : 1.0f);
                stateCopy6.setPanelAlpha(state41 != null ? state41.getPanelAlpha() : 0.0f);
                state12 = stateCopy6;
            }
            TransitionAnimator.State state42 = this.favoriteLocValue;
            if (state42 == null || (stateCopy5 = state42.copy()) == null) {
                state13 = null;
            } else {
                TransitionAnimator.State state43 = this.favoriteLocValue;
                stateCopy5.setAlpha(state43 != null ? state43.getAlpha() : 1.0f);
                stateCopy5.setPanelAlpha(state43 != null ? state43.getPanelAlpha() : 0.0f);
                state13 = stateCopy5;
            }
            TransitionAnimator.State state44 = this.lyricLocValue;
            if (state44 == null || (stateCopy4 = state44.copy()) == null) {
                state14 = null;
            } else {
                TransitionAnimator.State state45 = this.lyricLocValue;
                stateCopy4.setAlpha(state45 != null ? state45.getAlpha() : 1.0f);
                stateCopy4.setPanelAlpha(state45 != null ? state45.getPanelAlpha() : 0.0f);
                state14 = stateCopy4;
            }
            TransitionAnimator.State state46 = this.bgViewLocValue;
            if (state46 == null || (stateCopy3 = state46.copy()) == null) {
                state15 = null;
            } else {
                TransitionAnimator.State state47 = this.bgViewLocValue;
                stateCopy3.setAlpha(state47 != null ? state47.getAlpha() : 1.0f);
                stateCopy3.setPanelAlpha(state47 != null ? state47.getPanelAlpha() : 0.0f);
                state15 = stateCopy3;
            }
            TransitionAnimator.State state48 = this.appIconLocValue;
            if (state48 == null || (stateCopy2 = state48.copy()) == null) {
                state16 = null;
            } else {
                TransitionAnimator.State state49 = this.appIconLocValue;
                stateCopy2.setAlpha(state49 != null ? state49.getAlpha() : 1.0f);
                stateCopy2.setPanelAlpha(state49 != null ? state49.getPanelAlpha() : 0.0f);
                state16 = stateCopy2;
            }
            TransitionAnimator.State state50 = this.coverIconLocValue;
            if (state50 == null || (stateCopy = state50.copy()) == null) {
                state17 = null;
            } else {
                TransitionAnimator.State state51 = this.coverIconLocValue;
                stateCopy.setAlpha(state51 != null ? state51.getAlpha() : 1.0f);
                stateCopy.setPanelAlpha(state51 != null ? state51.getPanelAlpha() : 0.0f);
                state17 = stateCopy;
            }
            return new MediaAnimValue(state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12, state13, state14, state15, state16, state17);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaAnimValue)) {
                return false;
            }
            MediaAnimValue mediaAnimValue = (MediaAnimValue) obj;
            return Intrinsics.areEqual(this.coverImgLocValue, mediaAnimValue.coverImgLocValue) && Intrinsics.areEqual(this.mediaOutputBtnLocValue, mediaAnimValue.mediaOutputBtnLocValue) && Intrinsics.areEqual(this.defaultTipLocValue, mediaAnimValue.defaultTipLocValue) && Intrinsics.areEqual(this.titleLocValue, mediaAnimValue.titleLocValue) && Intrinsics.areEqual(this.textLocValue, mediaAnimValue.textLocValue) && Intrinsics.areEqual(this.preButtonLocValue, mediaAnimValue.preButtonLocValue) && Intrinsics.areEqual(this.pauseOrPlayLocValue, mediaAnimValue.pauseOrPlayLocValue) && Intrinsics.areEqual(this.nextButtonLocValue, mediaAnimValue.nextButtonLocValue) && Intrinsics.areEqual(this.blurOverlayLocValue, mediaAnimValue.blurOverlayLocValue) && Intrinsics.areEqual(this.volumeSeekBarLocValue, mediaAnimValue.volumeSeekBarLocValue) && Intrinsics.areEqual(this.seekBarLocValue, mediaAnimValue.seekBarLocValue) && Intrinsics.areEqual(this.couiSeekBarLocValue, mediaAnimValue.couiSeekBarLocValue) && Intrinsics.areEqual(this.favoriteLocValue, mediaAnimValue.favoriteLocValue) && Intrinsics.areEqual(this.lyricLocValue, mediaAnimValue.lyricLocValue) && Intrinsics.areEqual(this.bgViewLocValue, mediaAnimValue.bgViewLocValue) && Intrinsics.areEqual(this.appIconLocValue, mediaAnimValue.appIconLocValue) && Intrinsics.areEqual(this.coverIconLocValue, mediaAnimValue.coverIconLocValue);
        }

        public final TransitionAnimator.State getAppIconLocValue() {
            return this.appIconLocValue;
        }

        public final TransitionAnimator.State getBgViewLocValue() {
            return this.bgViewLocValue;
        }

        public final TransitionAnimator.State getBlurOverlayLocValue() {
            return this.blurOverlayLocValue;
        }

        public final TransitionAnimator.State getCouiSeekBarLocValue() {
            return this.couiSeekBarLocValue;
        }

        public final TransitionAnimator.State getCoverIconLocValue() {
            return this.coverIconLocValue;
        }

        public final TransitionAnimator.State getCoverImgLocValue() {
            return this.coverImgLocValue;
        }

        public final TransitionAnimator.State getDefaultTipLocValue() {
            return this.defaultTipLocValue;
        }

        public final TransitionAnimator.State getFavoriteLocValue() {
            return this.favoriteLocValue;
        }

        public final TransitionAnimator.State getLyricLocValue() {
            return this.lyricLocValue;
        }

        public final TransitionAnimator.State getMediaOutputBtnLocValue() {
            return this.mediaOutputBtnLocValue;
        }

        public final TransitionAnimator.State getNextButtonLocValue() {
            return this.nextButtonLocValue;
        }

        public final TransitionAnimator.State getPauseOrPlayLocValue() {
            return this.pauseOrPlayLocValue;
        }

        public final TransitionAnimator.State getPreButtonLocValue() {
            return this.preButtonLocValue;
        }

        public final TransitionAnimator.State getSeekBarLocValue() {
            return this.seekBarLocValue;
        }

        public final TransitionAnimator.State getTextLocValue() {
            return this.textLocValue;
        }

        public final TransitionAnimator.State getTitleLocValue() {
            return this.titleLocValue;
        }

        public final TransitionAnimator.State getVolumeSeekBarLocValue() {
            return this.volumeSeekBarLocValue;
        }

        public final int hashCode() {
            TransitionAnimator.State state = this.coverImgLocValue;
            int iHashCode = (state == null ? 0 : state.hashCode()) * 31;
            TransitionAnimator.State state2 = this.mediaOutputBtnLocValue;
            int iHashCode2 = (iHashCode + (state2 == null ? 0 : state2.hashCode())) * 31;
            TransitionAnimator.State state3 = this.defaultTipLocValue;
            int iHashCode3 = (iHashCode2 + (state3 == null ? 0 : state3.hashCode())) * 31;
            TransitionAnimator.State state4 = this.titleLocValue;
            int iHashCode4 = (iHashCode3 + (state4 == null ? 0 : state4.hashCode())) * 31;
            TransitionAnimator.State state5 = this.textLocValue;
            int iHashCode5 = (iHashCode4 + (state5 == null ? 0 : state5.hashCode())) * 31;
            TransitionAnimator.State state6 = this.preButtonLocValue;
            int iHashCode6 = (iHashCode5 + (state6 == null ? 0 : state6.hashCode())) * 31;
            TransitionAnimator.State state7 = this.pauseOrPlayLocValue;
            int iHashCode7 = (iHashCode6 + (state7 == null ? 0 : state7.hashCode())) * 31;
            TransitionAnimator.State state8 = this.nextButtonLocValue;
            int iHashCode8 = (iHashCode7 + (state8 == null ? 0 : state8.hashCode())) * 31;
            TransitionAnimator.State state9 = this.blurOverlayLocValue;
            int iHashCode9 = (iHashCode8 + (state9 == null ? 0 : state9.hashCode())) * 31;
            TransitionAnimator.State state10 = this.volumeSeekBarLocValue;
            int iHashCode10 = (iHashCode9 + (state10 == null ? 0 : state10.hashCode())) * 31;
            TransitionAnimator.State state11 = this.seekBarLocValue;
            int iHashCode11 = (iHashCode10 + (state11 == null ? 0 : state11.hashCode())) * 31;
            TransitionAnimator.State state12 = this.couiSeekBarLocValue;
            int iHashCode12 = (iHashCode11 + (state12 == null ? 0 : state12.hashCode())) * 31;
            TransitionAnimator.State state13 = this.favoriteLocValue;
            int iHashCode13 = (iHashCode12 + (state13 == null ? 0 : state13.hashCode())) * 31;
            TransitionAnimator.State state14 = this.lyricLocValue;
            int iHashCode14 = (iHashCode13 + (state14 == null ? 0 : state14.hashCode())) * 31;
            TransitionAnimator.State state15 = this.bgViewLocValue;
            int iHashCode15 = (iHashCode14 + (state15 == null ? 0 : state15.hashCode())) * 31;
            TransitionAnimator.State state16 = this.appIconLocValue;
            int iHashCode16 = (iHashCode15 + (state16 == null ? 0 : state16.hashCode())) * 31;
            TransitionAnimator.State state17 = this.coverIconLocValue;
            return iHashCode16 + (state17 != null ? state17.hashCode() : 0);
        }

        public final void setAppIconLocValue(TransitionAnimator.State state) {
            this.appIconLocValue = state;
        }

        public final void setBgViewLocValue(TransitionAnimator.State state) {
            this.bgViewLocValue = state;
        }

        public final void setBlurOverlayLocValue(TransitionAnimator.State state) {
            this.blurOverlayLocValue = state;
        }

        public final void setCouiSeekBarLocValue(TransitionAnimator.State state) {
            this.couiSeekBarLocValue = state;
        }

        public final void setCoverIconLocValue(TransitionAnimator.State state) {
            this.coverIconLocValue = state;
        }

        public final void setCoverImgLocValue(TransitionAnimator.State state) {
            this.coverImgLocValue = state;
        }

        public final void setDefaultTipLocValue(TransitionAnimator.State state) {
            this.defaultTipLocValue = state;
        }

        public final void setFavoriteLocValue(TransitionAnimator.State state) {
            this.favoriteLocValue = state;
        }

        public final void setLyricLocValue(TransitionAnimator.State state) {
            this.lyricLocValue = state;
        }

        public final void setMediaOutputBtnLocValue(TransitionAnimator.State state) {
            this.mediaOutputBtnLocValue = state;
        }

        public final void setNextButtonLocValue(TransitionAnimator.State state) {
            this.nextButtonLocValue = state;
        }

        public final void setPauseOrPlayLocValue(TransitionAnimator.State state) {
            this.pauseOrPlayLocValue = state;
        }

        public final void setPreButtonLocValue(TransitionAnimator.State state) {
            this.preButtonLocValue = state;
        }

        public final void setSeekBarLocValue(TransitionAnimator.State state) {
            this.seekBarLocValue = state;
        }

        public final void setTextLocValue(TransitionAnimator.State state) {
            this.textLocValue = state;
        }

        public final void setTitleLocValue(TransitionAnimator.State state) {
            this.titleLocValue = state;
        }

        public final void setVolumeSeekBarLocValue(TransitionAnimator.State state) {
            this.volumeSeekBarLocValue = state;
        }

        public String toString() {
            return "MediaAnimValue(coverImgLocValue=" + this.coverImgLocValue + ", mediaOutputBtnLocValue=" + this.mediaOutputBtnLocValue + ", defaultTipLocValue=" + this.defaultTipLocValue + ", titleLocValue=" + this.titleLocValue + ", textLocValue=" + this.textLocValue + ", preButtonLocValue=" + this.preButtonLocValue + ", pauseOrPlayLocValue=" + this.pauseOrPlayLocValue + ", nextButtonLocValue=" + this.nextButtonLocValue + ", blurOverlayLocValue=" + this.blurOverlayLocValue + ", volumeSeekBarLocValue=" + this.volumeSeekBarLocValue + ", seekBarLocValue=" + this.seekBarLocValue + ", couiSeekBarLocValue=" + this.couiSeekBarLocValue + ", favoriteLocValue=" + this.favoriteLocValue + ", lyricLocValue=" + this.lyricLocValue + ", bgViewLocValue=" + this.bgViewLocValue + ", appIconLocValue=" + this.appIconLocValue + ", coverIconLocValue=" + this.coverIconLocValue + ")";
        }

        public final MediaAnimValue copy(TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3, TransitionAnimator.State state4, TransitionAnimator.State state5, TransitionAnimator.State state6, TransitionAnimator.State state7, TransitionAnimator.State state8, TransitionAnimator.State state9, TransitionAnimator.State state10, TransitionAnimator.State state11, TransitionAnimator.State state12, TransitionAnimator.State state13, TransitionAnimator.State state14, TransitionAnimator.State state15, TransitionAnimator.State state16, TransitionAnimator.State state17) {
            return new MediaAnimValue(state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12, state13, state14, state15, state16, state17);
        }
    }
}
