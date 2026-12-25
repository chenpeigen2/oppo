package com.oplus.zoom.pointerhandler;

import android.graphics.Rect;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.zoommenu.ZoomFullBoundManager;
import com.oplus.zoom.zoomstate.ZoomBaseState;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomScalePointerHandler extends ZoomBasePointerHandler {
    private static final int CENTENR_REGION = 5;
    private static final float DAMP_PARAM = ((float) Math.sqrt(2.0d)) - 1.0f;
    private static final float DIFF_MAX_DAMP_SCALE = 0.13f;
    private static final int FULL_MODE = 3;
    private static final int LEFT_CORNER = 1;
    private static final int LEFT_EDGE = 2;
    private static final int MINI_MODE = 1;
    private static final int MIN_OFFSET_TO_EDGE = 5;
    private static final int RIGHT_CORNER = 3;
    private static final int RIGHT_EDGE = 4;
    private static final int SMALL_LIMIT_MODE = 4;
    private static final int UNDEFINED = 0;
    private static final int UNDEFINED_SIDE = 0;
    private static final int ZOOM_MODE = 2;
    private int mActivePointerId;
    private Rect mBound;
    private int mCurrentMode;
    private float mDragScale;
    private Rect mDragScaleRect;
    private int mDragSide;
    private ZoomFullBoundManager mFullBoundManager;
    private boolean mLandScape;
    private float mMaxDampScale;
    private float mMaxScaleInFuLL;
    private float mMaxScaleInZoom;
    private float mMaxScaleMiniToZoom;
    private float mMinDampScale;
    private int mMinDistanceToScreen;
    private float mMinScaleInMini;
    private ArrayList<Integer> mPointerIds;
    private int mRotation;
    private int mScreenLimitX;
    private int mScreenLimitY;
    private int mScreenWidth;
    private int mStartDragX;
    private int mStartDragY;
    private boolean mStartFromMini;
    private Rect mStartRect;
    private float mStartScale;

    public ZoomScalePointerHandler(ZoomBaseState zoomBaseState) {
        super(zoomBaseState);
        this.mDragSide = 0;
        this.mStartRect = new Rect();
        this.mBound = new Rect();
        this.mDragScaleRect = new Rect();
        this.mCurrentMode = 0;
        this.mActivePointerId = Integer.MAX_VALUE;
        this.mPointerIds = new ArrayList<>();
        this.mFullBoundManager = new ZoomFullBoundManager(this.mState.getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private float computeDampScale(float r9) {
        /*
            r8 = this;
            float r0 = r8.mMaxScaleInZoom
            int r1 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            if (r1 <= 0) goto L2a
            float r1 = r8.mMaxDampScale
            int r6 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r6 > 0) goto L2a
            float r6 = r9 - r0
            float r1 = r0 - r1
            float r6 = r6 / r1
            float r6 = java.lang.Math.abs(r6)
            double r6 = (double) r6
            double r6 = r6 - r2
            double r6 = java.lang.Math.pow(r6, r4)
            double r6 = r4 - r6
            double r6 = java.lang.Math.sqrt(r6)
            double r6 = r6 - r2
            float r6 = (float) r6
            float r6 = r6 * r1
            float r0 = r0 - r6
            goto L2b
        L2a:
            r0 = r9
        L2b:
            boolean r1 = r8.mStartFromMini
            if (r1 != 0) goto L53
            float r1 = r8.mMaxScaleMiniToZoom
            int r6 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r6 >= 0) goto L53
            float r8 = r8.mMinDampScale
            int r6 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r6 < 0) goto L53
            float r9 = r9 - r1
            float r8 = r1 - r8
            float r9 = r9 / r8
            float r9 = java.lang.Math.abs(r9)
            double r6 = (double) r9
            double r6 = r6 - r2
            double r6 = java.lang.Math.pow(r6, r4)
            double r4 = r4 - r6
            double r4 = java.lang.Math.sqrt(r4)
            double r4 = r4 - r2
            float r9 = (float) r4
            float r9 = r9 * r8
            float r1 = r1 - r9
            return r1
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.pointerhandler.ZoomScalePointerHandler.computeDampScale(float):float");
    }

    private float computeDefalutMaxScaleInFull() {
        ZoomPositionInfo defaultMiniPositionInfo = ZoomParameterHelper.getInstance().getDefaultMiniPositionInfo(this.mLandScape, ZoomParameterHelper.getInstance().isPortScreen(this.mRotation));
        Rect scaleRect = defaultMiniPositionInfo.getScaleRect();
        float scale = defaultMiniPositionInfo.getScale();
        float fWidth = (scaleRect.left / this.mBound.width()) + scale;
        float fHeight = (((this.mScreenLimitY - scaleRect.top) - (this.mBound.height() * scale)) / this.mBound.height()) + scale;
        float f = this.mMaxScaleInZoom;
        return Math.min(MonoSpline$$ExternalSyntheticOutline0.m(f, this.mMaxDampScale, DAMP_PARAM, f), Math.min(fWidth, fHeight));
    }

    private float computeDragScale(int i, int i2) {
        float f;
        int iHeight;
        float f2 = this.mStartScale;
        int i3 = this.mDragSide;
        if (i3 == 3 || i3 == 1 || i3 == 5) {
            f = i2 - this.mStartDragY;
            iHeight = this.mBound.height();
        } else {
            if (i3 != 4) {
                if (i3 == 2) {
                    f = this.mStartDragX - i;
                    iHeight = this.mBound.width();
                }
                return computeDampScale(f2);
            }
            f = i - this.mStartDragX;
            iHeight = this.mBound.width();
        }
        f2 += f / iHeight;
        return computeDampScale(f2);
    }

    private Rect computeDragScaleRect(float f) {
        Rect rect = new Rect();
        int i = this.mDragSide;
        if (i == 3 || i == 4) {
            int iWidth = ((int) (this.mBound.width() * f)) + this.mStartRect.left;
            int iHeight = (int) (f * this.mBound.height());
            Rect rect2 = this.mStartRect;
            int i2 = rect2.top;
            rect.set(rect2.left, i2, iWidth, iHeight + i2);
            return rect;
        }
        if (i != 1 && i != 2) {
            if (i == 5) {
                int iWidth2 = this.mStartRect.left - ((((int) (this.mBound.width() * f)) - this.mStartRect.width()) / 2);
                rect.set(iWidth2, this.mStartRect.top, ((int) (this.mBound.width() * f)) + iWidth2, this.mStartRect.top + ((int) (f * this.mBound.height())));
            }
            return rect;
        }
        int iWidth3 = (int) (this.mStartRect.right - (this.mBound.width() * f));
        int iHeight2 = (int) (f * this.mBound.height());
        Rect rect3 = this.mStartRect;
        int i3 = rect3.top;
        rect.set(iWidth3, i3, rect3.right, iHeight2 + i3);
        return rect;
    }

    private float computeMaxScaleInFull() {
        int i = this.mDragSide;
        if (i == 3 || i == 4) {
            float fWidth = (((this.mScreenLimitX - this.mStartRect.left) - (this.mBound.width() * this.mStartScale)) / this.mBound.width()) + this.mStartScale;
            float fHeight = (((this.mScreenLimitY - this.mStartRect.top) - (this.mBound.height() * this.mStartScale)) / this.mBound.height()) + this.mStartScale;
            float f = this.mMaxScaleInZoom;
            return Math.min(MonoSpline$$ExternalSyntheticOutline0.m(f, this.mMaxDampScale, DAMP_PARAM, f), Math.min(fWidth, fHeight));
        }
        if (i == 1 || i == 2) {
            float fWidth2 = (this.mStartRect.left / this.mBound.width()) + this.mStartScale;
            float fHeight2 = (((this.mScreenLimitY - this.mStartRect.top) - (this.mBound.height() * this.mStartScale)) / this.mBound.height()) + this.mStartScale;
            float f2 = this.mMaxScaleInZoom;
            return Math.min(MonoSpline$$ExternalSyntheticOutline0.m(f2, this.mMaxDampScale, DAMP_PARAM, f2), Math.min(fWidth2, fHeight2));
        }
        if (i != 5) {
            return 1.0f;
        }
        float fMin = Math.min((((this.mScreenLimitX - this.mStartRect.left) - (this.mBound.width() * this.mStartScale)) / this.mBound.width()) + this.mStartScale, (this.mStartRect.left / this.mBound.width()) + this.mStartScale) * 2.0f;
        float fHeight3 = (((this.mScreenLimitY - this.mStartRect.top) - (this.mBound.height() * this.mStartScale)) / this.mBound.height()) + this.mStartScale;
        float f3 = this.mMaxScaleInZoom;
        return Math.min(MonoSpline$$ExternalSyntheticOutline0.m(f3, this.mMaxDampScale, DAMP_PARAM, f3), Math.min(fMin, fHeight3));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean isCloseToBorder(float r8) {
        /*
            r7 = this;
            float r0 = r7.mMinScaleInMini
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 0
            if (r0 >= 0) goto L8
            return r1
        L8:
            android.graphics.Rect r8 = r7.computeDragScaleRect(r8)
            int r0 = r7.mDragSide
            r2 = 3
            r3 = 1
            if (r0 == r2) goto L15
            r2 = 4
            if (r0 != r2) goto L20
        L15:
            int r2 = r8.right
            int r4 = r7.mScreenLimitX
            int r5 = r7.mMinDistanceToScreen
            int r4 = r4 - r5
            if (r2 < r4) goto L20
            r2 = r3
            goto L21
        L20:
            r2 = r1
        L21:
            if (r0 == r3) goto L26
            r4 = 2
            if (r0 != r4) goto L2e
        L26:
            int r4 = r8.left
            int r5 = r7.mMinDistanceToScreen
            if (r4 >= r5) goto L2e
            r4 = r3
            goto L2f
        L2e:
            r4 = r1
        L2f:
            r5 = 5
            if (r0 != r5) goto L4b
            android.graphics.Rect r0 = r7.mStartRect
            int r5 = r0.right
            int r6 = r7.mScreenLimitX
            if (r5 > r6) goto L4b
            int r0 = r0.left
            if (r0 < 0) goto L4b
            int r0 = r8.right
            int r5 = r7.mMinDistanceToScreen
            int r6 = r6 - r5
            if (r0 >= r6) goto L49
            int r0 = r8.left
            if (r0 >= r5) goto L4b
        L49:
            r0 = r3
            goto L4c
        L4b:
            r0 = r1
        L4c:
            int r8 = r8.bottom
            int r5 = r7.mScreenLimitY
            int r7 = r7.mMinDistanceToScreen
            int r5 = r5 - r7
            if (r8 <= r5) goto L57
            r7 = r3
            goto L58
        L57:
            r7 = r1
        L58:
            if (r4 != 0) goto L62
            if (r2 != 0) goto L62
            if (r7 != 0) goto L62
            if (r0 == 0) goto L61
            goto L62
        L61:
            return r1
        L62:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.pointerhandler.ZoomScalePointerHandler.isCloseToBorder(float):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUp$0() {
        this.mState.getZoomStateManager().switchState(2, this.mState.getZoomPositionInfo(), 200, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUp$1(ZoomPositionInfo zoomPositionInfo) {
        this.mState.getZoomStateManager().switchState(2, zoomPositionInfo, 201, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUp$2() {
        this.mState.getZoomStateManager().switchState(1, this.mState.getZoomPositionInfo(), 200, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUp$3() {
        this.mState.getZoomStateManager().fullZoom();
    }

    private void onDown(int i, int i2, int i3) {
        this.mStartDragX = i;
        this.mStartDragY = i2;
        this.mStartRect.set(this.mState.getCurrentScaleRect());
        float currentScale = this.mState.getCurrentScale();
        this.mStartScale = currentScale;
        if (i3 == 4) {
            this.mDragSide = 1;
        } else if (i3 == 5) {
            this.mDragSide = 2;
        } else if (i3 == 6) {
            this.mDragSide = 3;
        } else if (i3 == 7) {
            this.mDragSide = 4;
        } else if (i3 == 8) {
            this.mDragSide = 5;
        }
        this.mDragScale = currentScale;
        this.mDragScaleRect.set(this.mStartRect);
        prepareParameter();
    }

    private void onScale(int i, int i2) {
        int i3;
        float fComputeDragScale = computeDragScale(i, i2);
        float f = this.mMaxScaleInZoom;
        if (fComputeDragScale > f) {
            i3 = 3;
        } else {
            float f2 = this.mMaxScaleMiniToZoom;
            i3 = (fComputeDragScale <= f2 || fComputeDragScale > f) ? (fComputeDragScale <= this.mMinScaleInMini || fComputeDragScale > f2) ? 4 : 1 : 2;
        }
        float fMin = Math.min(Math.max(this.mMinScaleInMini, fComputeDragScale), this.mMaxScaleInFuLL);
        this.mDragScale = fMin;
        this.mDragScaleRect.set(computeDragScaleRect(fMin));
        this.mState.setZoomPositionInfo(new ZoomPositionInfo(this.mDragScaleRect, this.mDragScale));
        this.mState.updateSurfacePosition();
        switchMode(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onUp(int r10, int r11) {
        /*
            r9 = this;
            com.oplus.zoom.zoommenu.ZoomFullBoundManager r10 = r9.mFullBoundManager
            r10.removeFullBound()
            int r10 = r9.mCurrentMode
            r11 = 3
            r0 = 4
            r1 = 2
            r2 = 1
            if (r10 == r2) goto L44
            if (r10 != r0) goto L10
            goto L44
        L10:
            if (r10 != r1) goto L2a
            com.oplus.zoom.zoomstate.ZoomBaseState r10 = r9.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r10 = r10.getZoomStateManager()
            com.android.wm.shell.common.ShellExecutor r10 = r10.getMainExecutor()
            com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda0 r11 = new com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda0
            r11.<init>(r2)
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.execute(r11)
            return
        L2a:
            if (r10 != r11) goto L43
            com.oplus.zoom.zoomstate.ZoomBaseState r10 = r9.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r10 = r10.getZoomStateManager()
            com.android.wm.shell.common.ShellExecutor r10 = r10.getMainExecutor()
            com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda0 r11 = new com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda0
            r11.<init>(r1)
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.execute(r11)
        L43:
            return
        L44:
            boolean r10 = r9.mStartFromMini
            com.oplus.zoom.zoomstate.ZoomBaseState r3 = r9.mState
            r4 = 0
            if (r10 == 0) goto L61
            com.oplus.zoom.zoomstate.ZoomStateManager r10 = r3.getZoomStateManager()
            com.android.wm.shell.common.ShellExecutor r10 = r10.getMainExecutor()
            com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda0 r11 = new com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda0
            r11.<init>(r4)
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.execute(r11)
            return
        L61:
            com.oplus.zoom.common.ZoomPositionInfo r10 = r3.getZoomPositionInfo()
            android.graphics.Rect r3 = r10.getScaleRect()
            com.oplus.zoom.common.ZoomDisplayController r5 = com.oplus.zoom.common.ZoomDisplayController.getInstance()
            int r5 = r5.getScreenWidth()
            int r6 = r9.mDragSide
            if (r6 == r2) goto La9
            if (r6 == r1) goto La9
            r2 = 5
            r7 = 1056964608(0x3f000000, float:0.5)
            if (r6 != r2) goto L8d
            int r6 = r3.left
            float r6 = (float) r6
            int r8 = r3.width()
            float r8 = (float) r8
            float r8 = r8 * r7
            float r8 = r8 + r6
            float r6 = (float) r5
            float r6 = r6 * r7
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 < 0) goto L8d
            goto La9
        L8d:
            int r6 = r9.mDragSide
            if (r6 == r11) goto La5
            if (r6 == r0) goto La5
            if (r6 != r2) goto Lb1
            int r11 = r3.left
            float r11 = (float) r11
            int r0 = r3.width()
            float r0 = (float) r0
            float r0 = r0 * r7
            float r0 = r0 + r11
            float r11 = (float) r5
            float r11 = r11 * r7
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto Lb1
        La5:
            r3.offsetTo(r4, r4)
            goto Lb1
        La9:
            int r11 = r3.width()
            int r5 = r5 - r11
            r3.offsetTo(r5, r4)
        Lb1:
            com.oplus.zoom.zoomstate.ZoomBaseState r11 = r9.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r11 = r11.getZoomStateManager()
            com.oplus.zoom.common.ZoomPositionInfo r0 = new com.oplus.zoom.common.ZoomPositionInfo
            float r10 = r10.getScale()
            r0.<init>(r3, r10)
            com.oplus.zoom.common.ZoomPositionInfo r10 = r11.getAdjustedPosition(r1, r0)
            com.oplus.zoom.zoomstate.ZoomBaseState r11 = r9.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r11 = r11.getZoomStateManager()
            com.android.wm.shell.common.ShellExecutor r11 = r11.getMainExecutor()
            com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda1 r0 = new com.oplus.zoom.pointerhandler.ZoomScalePointerHandler$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.execute(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.pointerhandler.ZoomScalePointerHandler.onUp(int, int):void");
    }

    private void prepareParameter() {
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        this.mScreenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        float density = ZoomDisplayController.getInstance().getDensity();
        this.mRotation = ZoomDisplayController.getInstance().getRotation();
        this.mScreenLimitX = this.mScreenWidth;
        this.mScreenLimitY = screenHeight;
        this.mLandScape = this.mState.isLandScape();
        this.mBound.set(this.mState.getCurrentBound());
        boolean zIsMiniState = this.mState.getLastState(true).isMiniState();
        this.mStartFromMini = zIsMiniState;
        this.mCurrentMode = zIsMiniState ? 1 : 2;
        this.mMaxScaleInZoom = ZoomParameterHelper.getInstance().getMaxZoomScale(this.mLandScape);
        this.mMaxScaleMiniToZoom = ZoomParameterHelper.getInstance().getMaxMiniZoomScale(this.mLandScape);
        float minMiniZoomScale = ZoomParameterHelper.getInstance().getMinMiniZoomScale(this.mLandScape);
        this.mMinScaleInMini = minMiniZoomScale;
        this.mMaxDampScale = this.mMaxScaleInZoom + DIFF_MAX_DAMP_SCALE;
        float f = this.mMaxScaleMiniToZoom;
        this.mMinDampScale = f - ((f - minMiniZoomScale) / DAMP_PARAM);
        this.mMaxScaleInFuLL = computeDefalutMaxScaleInFull();
        this.mMinDistanceToScreen = ZoomUtil.dip2px(density, 5.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void switchMode(int r7) {
        /*
            r6 = this;
            int r0 = r6.mCurrentMode
            if (r0 != r7) goto L5
            return
        L5:
            r0 = 7
            r1 = 5
            r2 = 0
            r3 = 2
            r4 = 1
            if (r7 == r4) goto L4c
            if (r7 == r3) goto L27
            r5 = 3
            if (r7 == r5) goto L15
            r5 = 4
            if (r7 == r5) goto L4c
            goto L70
        L15:
            com.oplus.zoom.zoommenu.ZoomFullBoundManager r0 = r6.mFullBoundManager
            android.graphics.Rect r1 = r6.mDragScaleRect
            r0.showFullBound(r1)
            com.oplus.zoom.zoomstate.ZoomBaseState r0 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r0 = r0.getZoomStateManager()
            r1 = 6
            r0.notifyZoomDecorChange(r1)
            goto L70
        L27:
            com.oplus.zoom.zoommenu.ZoomFullBoundManager r3 = r6.mFullBoundManager
            r3.hideFullBound()
            com.oplus.zoom.zoomstate.ZoomBaseState r3 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r3 = r3.getZoomStateManager()
            r3.notifyZoomDecorChange(r2)
            com.oplus.zoom.zoomstate.ZoomBaseState r3 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r3 = r3.getZoomStateManager()
            r3.notifyZoomDecorChange(r1)
            int r1 = r6.mCurrentMode
            if (r1 != r4) goto L70
            com.oplus.zoom.zoomstate.ZoomBaseState r1 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r1 = r1.getZoomStateManager()
            r1.notifyZoomDecorChange(r0)
            goto L70
        L4c:
            com.oplus.zoom.zoommenu.ZoomFullBoundManager r5 = r6.mFullBoundManager
            r5.hideFullBound()
            com.oplus.zoom.zoomstate.ZoomBaseState r5 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r5 = r5.getZoomStateManager()
            r5.notifyZoomDecorChange(r4)
            com.oplus.zoom.zoomstate.ZoomBaseState r5 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r5 = r5.getZoomStateManager()
            r5.notifyZoomDecorChange(r1)
            int r1 = r6.mCurrentMode
            if (r1 != r3) goto L70
            com.oplus.zoom.zoomstate.ZoomBaseState r1 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r1 = r1.getZoomStateManager()
            r1.notifyZoomDecorChange(r0)
        L70:
            com.oplus.zoom.zoomstate.ZoomBaseState r0 = r6.mState
            android.content.Context r0 = r0.getContext()
            com.oplus.zoom.common.ZoomUtil.performHapticFeedback(r0, r2, r4)
            r6.mCurrentMode = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.pointerhandler.ZoomScalePointerHandler.switchMode(int):void");
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomBasePointerHandler
    public void clearState() {
        this.mZoomDecorPointerHelper.unRegisterInputListener(this);
        this.mFullBoundManager.removeFullBound();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    @Override // com.oplus.zoom.pointerhandler.ZoomBasePointerHandler, com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper.InputHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInputEvent(android.view.MotionEvent r7, int r8) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            float r1 = r7.getRawX()
            int r1 = (int) r1
            float r2 = r7.getRawY()
            int r2 = (int) r2
            int r3 = r7.getActionIndex()
            int r3 = r7.getPointerId(r3)
            java.lang.String r4 = "ZoomPointerHandler"
            r5 = 1
            if (r0 == 0) goto La0
            if (r0 == r5) goto L92
            r8 = 2
            if (r0 == r8) goto L89
            r8 = 3
            if (r0 == r8) goto L92
            r8 = 5
            if (r0 == r8) goto L7f
            r8 = 6
            if (r0 == r8) goto L2b
            goto Lce
        L2b:
            java.util.ArrayList<java.lang.Integer> r8 = r6.mPointerIds
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            int r8 = r8.indexOf(r0)
            if (r8 < 0) goto L3c
            java.util.ArrayList<java.lang.Integer> r0 = r6.mPointerIds
            r0.remove(r8)
        L3c:
            java.util.ArrayList<java.lang.Integer> r8 = r6.mPointerIds
            int r8 = r8.size()
            if (r8 != r5) goto Lce
            java.util.ArrayList<java.lang.Integer> r8 = r6.mPointerIds
            r0 = 0
            java.lang.Object r8 = r8.get(r0)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r6.mActivePointerId = r8
            int r8 = r7.findPointerIndex(r8)
            r0 = -1
            if (r8 != r0) goto L71
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid pointerId="
            r6.<init>(r7)
            r6.append(r8)
            java.lang.String r7 = " in onInputEvent"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.zoom.common.LogD.d(r4, r6)
            goto Lce
        L71:
            float r0 = r7.getRawX(r8)
            int r0 = (int) r0
            float r7 = r7.getRawY(r8)
            int r7 = (int) r7
            r6.onScale(r0, r7)
            goto Lce
        L7f:
            java.util.ArrayList<java.lang.Integer> r6 = r6.mPointerIds
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6.add(r7)
            goto Lce
        L89:
            int r7 = r6.mActivePointerId
            if (r3 == r7) goto L8e
            return r5
        L8e:
            r6.onScale(r1, r2)
            goto Lce
        L92:
            r7 = 2147483647(0x7fffffff, float:NaN)
            r6.mActivePointerId = r7
            java.util.ArrayList<java.lang.Integer> r7 = r6.mPointerIds
            r7.clear()
            r6.onUp(r1, r2)
            goto Lce
        La0:
            java.lang.String r7 = "onInputEvent down"
            com.oplus.zoom.common.LogD.d(r4, r7)
            r6.mActivePointerId = r3
            java.util.ArrayList<java.lang.Integer> r7 = r6.mPointerIds
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r7.add(r0)
            com.oplus.zoom.zoomstate.ZoomBaseState r7 = r6.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r7 = r7.getZoomStateManager()
            com.oplus.zoom.ui.IZoomUiManager r7 = r7.getUiManager()
            r7.hideAllTipsView()
            com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper r7 = r6.mZoomDecorPointerHelper
            r7.registerInputListener(r6)
            r6.onDown(r1, r2, r8)
            com.oplus.zoom.zoomstate.ZoomBaseState r6 = r6.mState
            com.oplus.zoom.common.ZoomPositionInfo r7 = r6.getZoomPositionInfo()
            r6.setPositionInfoBeforeInput(r7)
        Lce:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.pointerhandler.ZoomScalePointerHandler.onInputEvent(android.view.MotionEvent, int):boolean");
    }
}
