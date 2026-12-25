package com.oplus.zoom.feature;

import android.content.Context;
import android.graphics.Rect;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.zoomstate.ZoomBaseState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomGlobalDragAnimController {
    protected static final int GLOBAL_DRAG_BOTTOM_OFFSET = 80;
    protected static final int GLOBAL_DRAG_SIDE_OFFSET = 24;
    private static final String TAG = "ZoomAnimation";
    private final Context mContext;
    private final ZoomBaseState mState;
    private Rect mTmpRectBeforeGlobalDrag;
    private float mTmpScaleBeforeGlobalDrag;

    public ZoomGlobalDragAnimController(Context context, ZoomBaseState zoomBaseState) {
        this.mState = zoomBaseState;
        this.mContext = context;
    }

    public void startZoomAnimWhenGlobalDrag(int i) {
        ZoomAnimationInfo zoomAnimationInfoBuild;
        ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(false).getScale();
        Rect scaleRect = ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(false).getScaleRect();
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        float density = ZoomDisplayController.getInstance().getDensity();
        Rect rect = new Rect(scaleRect);
        if (i != 2) {
            if (i == 4) {
                LogD.d("ZoomAnimation", "Share has successfully sent, switch into mini");
                ZoomBaseState zoomBaseState = this.mState;
                zoomBaseState.setZoomPositionInfo(new ZoomPositionInfo(rect, zoomBaseState.getCurrentScale()));
                this.mState.getZoomStateManager().onSwitchToMini();
            }
            zoomAnimationInfoBuild = null;
        } else {
            this.mTmpRectBeforeGlobalDrag = this.mState.getCurrentScaleRect();
            Rect rect2 = new Rect(this.mTmpRectBeforeGlobalDrag);
            int i2 = rect2.left;
            if (i2 < 0) {
                rect2.offset(ZoomUtil.dip2px(density, 24.0f) - rect2.left, (screenHeight - ZoomUtil.dip2px(density, 24.0f)) - rect2.bottom);
            } else {
                int i3 = rect2.right;
                if (i3 > screenWidth) {
                    rect2.offset(-((rect2.right - screenWidth) + ZoomUtil.dip2px(density, 24.0f)), (screenHeight - ZoomUtil.dip2px(density, 24.0f)) - rect2.bottom);
                } else if (rect2.bottom > screenHeight) {
                    if (i2 < screenWidth - i3) {
                        rect2.offset(ZoomUtil.dip2px(density, 24.0f) - rect2.left, (screenHeight - ZoomUtil.dip2px(density, 24.0f)) - rect2.bottom);
                    } else {
                        rect2.offset(-((rect2.right - screenWidth) + ZoomUtil.dip2px(density, 24.0f)), (screenHeight - ZoomUtil.dip2px(density, 24.0f)) - rect2.bottom);
                    }
                }
            }
            zoomAnimationInfoBuild = new ZoomAnimationInfo.Builder().setType(200).setStartScale(this.mState.getCurrentScale()).setFinishScale(this.mState.getCurrentScale()).setStartRect(this.mTmpRectBeforeGlobalDrag).setFinishRect(rect2).setDuration(330L).setInterpolator(ZoomAnimationUtils.FAST_OUT_SLOW_IN).build();
        }
        if (zoomAnimationInfoBuild != null) {
            this.mState.setZoomPositionInfo(new ZoomPositionInfo(zoomAnimationInfoBuild.getFinishRect(), zoomAnimationInfoBuild.getFinishScale()));
            this.mState.getZoomStateManager().startTransition(zoomAnimationInfoBuild);
        }
    }
}
