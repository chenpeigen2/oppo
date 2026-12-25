package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.OplusScreenDragUtil;
import android.view.OplusWindowManager;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.gesture.subdisplay.ConfigurationOnSubDisplay;
import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplus.systemui.navigationbar.utils.DisplaySizeUtils;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.navigationbar.utils.SupportOutUtils;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InvalidRegionControl {
    public static final Companion Companion = new Companion();
    private static final String REGION_OPEN_CLOSE_TYPE = "region_open_close_type";
    private static final String SUBTAG = "InvalidRegionControl";
    public int mBottomGestureAreaHeight;
    private final BroadcastReceiver mBroadcastReceiver;
    private Context mContext;
    public final int mDisplayId;
    private String mDisplayIdTag;
    public final boolean mIsOnSubDisplayId;
    private final InvalidRegionControl$mNavStateListener$1 mNavStateListener;
    public int mRotation;
    public int mScreenHeight;
    public int mScreenWidth;
    public int mSideGestureAreaWidthLeft;
    public int mSideGestureAreaWidthRight;
    private SideGestureConfiguration mSideGestureConfiguration;
    private final ArrayList<RectF> mSwipeTouchRegions = new ArrayList<>();
    private final RectF mBottomRect = new RectF();
    private final RectF mLeftRect = new RectF();
    private final RectF mRightRect = new RectF();
    private Rect mSideBarSceneRegion = new Rect();
    private final RectF mFirstRegionAfterExcludeSmartSideBar = new RectF();
    private final RectF mSecondRegionAfterExcludeSmartSideBar = new RectF();
    private final Matrix mMatrix = new Matrix();
    private final RectF mRectF = new RectF();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.sidegesture.InvalidRegionControl$updateTouchBounds$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ InvalidRegionControl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            InvalidRegionControl invalidRegionControl = this.this$0;
            InvalidRegionControl.access$handleUpdateTouchBounds(invalidRegionControl, invalidRegionControl.mDisplayId);
        }
    }

    public InvalidRegionControl(Context context, SideGestureConfiguration sideGestureConfiguration, int i) {
        this.mContext = context;
        this.mSideGestureConfiguration = sideGestureConfiguration;
        this.mDisplayId = i;
        this.mDisplayIdTag = "display_id_";
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.navigationbar.gesture.sidegesture.InvalidRegionControl$mBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                this.this$0.updateTouchBounds();
            }
        };
        this.mBroadcastReceiver = broadcastReceiver;
        InvalidRegionControl$mNavStateListener$1 invalidRegionControl$mNavStateListener$1 = new InvalidRegionControl$mNavStateListener$1();
        invalidRegionControl$mNavStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNavStateListener = invalidRegionControl$mNavStateListener$1;
        this.mDisplayIdTag = this.mDisplayIdTag + i + " InvalidRegionControl";
        ConfigurationOnSubDisplay.Companion.getInstance(this.mContext).getClass();
        this.mIsOnSubDisplayId = ConfigurationOnSubDisplay.isSubDisplayId(i);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.oplus.intent.action.START_DRAG_WINDOW");
        intentFilter.addAction("com.oplus.intent.action.EXIT_DRAG_WINDOW");
        intentFilter.addAction("com.oplus.intent.action.DRAG_WINDOW_SWTICH_SIDE");
        BroadcastDispatcher.registerReceiver$default((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), broadcastReceiver, intentFilter, null, null, 0, 60);
        NavStateObserver.INSTANCE.addListener(invalidRegionControl$mNavStateListener$1);
        updateTouchBounds();
    }

    public static final void access$handleUpdateTouchBounds(InvalidRegionControl invalidRegionControl, int i) {
        OplusWindowManager oplusWindowManager;
        int i2;
        boolean z = invalidRegionControl.mIsOnSubDisplayId;
        if (!OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, "NoBackGesture", "handleUpdateTouchBounds: Skipping due to non-primary user", null, 8);
            return;
        }
        invalidRegionControl.mSwipeTouchRegions.clear();
        int navState = NavStateObserver.INSTANCE.getNavState();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "NoBackGesture-->".concat(invalidRegionControl.mDisplayIdTag + " handleUpdateTouchBounds, navState: " + navState + ", mIsOnSubDisplayId: " + z));
        }
        if (navState != 0) {
            if (navState == 2) {
                invalidRegionControl.mBottomRect.set(0.0f, r7 - invalidRegionControl.mBottomGestureAreaHeight, invalidRegionControl.mScreenWidth, invalidRegionControl.mScreenHeight);
                invalidRegionControl.offsetRect();
                if (!SupportOutUtils.isSystemUiSupportClearBottomGestureArea(invalidRegionControl.mContext)) {
                    invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mBottomRect);
                }
            } else if (navState == 3) {
                if (z) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                        Log.d("SystemUi--NavBar", "NoBackGesture-->update on sub display for SIDE_GESTURE");
                    }
                    invalidRegionControl.updateRegionOnSubDisplay();
                } else {
                    int statusBarHeight = SystemBarUtils.getStatusBarHeight(invalidRegionControl.mContext);
                    Rect rect = new Rect();
                    rect.set(invalidRegionControl.mSideBarSceneRegion);
                    if (rect.isEmpty() || rect.bottom < statusBarHeight || (i2 = rect.top) > invalidRegionControl.mScreenHeight - invalidRegionControl.mBottomGestureAreaHeight) {
                        int iConvertDpToPixel = NavBarUtils.isSupportHotZoneAvoid(invalidRegionControl.mContext) ? DisplaySizeUtils.convertDpToPixel(invalidRegionControl.mContext, 50.0f) : 0;
                        RectF rectF = invalidRegionControl.mBottomRect;
                        int i3 = invalidRegionControl.mScreenHeight;
                        rectF.set(0.0f, i3 - invalidRegionControl.mBottomGestureAreaHeight, invalidRegionControl.mScreenWidth, i3 - iConvertDpToPixel);
                        float f = statusBarHeight;
                        invalidRegionControl.mLeftRect.set(0.0f, f, invalidRegionControl.mSideGestureAreaWidthLeft, invalidRegionControl.mScreenHeight - Math.max(iConvertDpToPixel, invalidRegionControl.mBottomGestureAreaHeight));
                        invalidRegionControl.mRightRect.set(r9 - invalidRegionControl.mSideGestureAreaWidthRight, f, invalidRegionControl.mScreenWidth, invalidRegionControl.mScreenHeight - Math.max(iConvertDpToPixel, invalidRegionControl.mBottomGestureAreaHeight));
                        invalidRegionControl.offsetRect();
                        invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mBottomRect, invalidRegionControl.mRotation);
                        invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mLeftRect, invalidRegionControl.mRotation);
                        invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mRightRect, invalidRegionControl.mRotation);
                        if (!SupportOutUtils.isSystemUiSupportClearBottomGestureArea(invalidRegionControl.mContext)) {
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mBottomRect);
                        }
                        invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mLeftRect);
                        invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mRightRect);
                    } else {
                        rect.set(rect.left, Math.max(i2, statusBarHeight), rect.right, rect.bottom);
                        int i4 = rect.left;
                        int i5 = invalidRegionControl.mScreenWidth;
                        int i6 = i5 / 2;
                        RectF rectF2 = invalidRegionControl.mFirstRegionAfterExcludeSmartSideBar;
                        if (i4 < i6) {
                            float f2 = statusBarHeight;
                            rectF2.set(0.0f, f2, invalidRegionControl.mSideGestureAreaWidthLeft, rect.top);
                            invalidRegionControl.mSecondRegionAfterExcludeSmartSideBar.set(0.0f, rect.bottom, invalidRegionControl.mSideGestureAreaWidthLeft, invalidRegionControl.mScreenHeight - (NavBarUtils.isSupportHotZoneAvoid(invalidRegionControl.mContext) ? Math.max(DisplaySizeUtils.convertDpToPixel(invalidRegionControl.mContext, 50.0f), invalidRegionControl.mBottomGestureAreaHeight) : invalidRegionControl.mBottomGestureAreaHeight));
                            invalidRegionControl.mRightRect.set(r9 - invalidRegionControl.mSideGestureAreaWidthRight, f2, invalidRegionControl.mScreenWidth, invalidRegionControl.mScreenHeight - (NavBarUtils.isSupportHotZoneAvoid(invalidRegionControl.mContext) ? Math.max(DisplaySizeUtils.convertDpToPixel(invalidRegionControl.mContext, 50.0f), invalidRegionControl.mBottomGestureAreaHeight) : invalidRegionControl.mBottomGestureAreaHeight));
                            RectF rectF3 = invalidRegionControl.mBottomRect;
                            float f3 = invalidRegionControl.mScreenHeight - invalidRegionControl.mBottomGestureAreaHeight;
                            float f4 = invalidRegionControl.mScreenWidth;
                            boolean zIsSupportHotZoneAvoid = NavBarUtils.isSupportHotZoneAvoid(invalidRegionControl.mContext);
                            int iConvertDpToPixel2 = invalidRegionControl.mScreenHeight;
                            if (zIsSupportHotZoneAvoid) {
                                iConvertDpToPixel2 -= DisplaySizeUtils.convertDpToPixel(invalidRegionControl.mContext, 50.0f);
                            }
                            rectF3.set(0.0f, f3, f4, iConvertDpToPixel2);
                            invalidRegionControl.offsetRect();
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mBottomRect, invalidRegionControl.mRotation);
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mFirstRegionAfterExcludeSmartSideBar, invalidRegionControl.mRotation);
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mSecondRegionAfterExcludeSmartSideBar, invalidRegionControl.mRotation);
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mRightRect, invalidRegionControl.mRotation);
                            if (!SupportOutUtils.isSystemUiSupportClearBottomGestureArea(invalidRegionControl.mContext)) {
                                invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mBottomRect);
                            }
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mRightRect);
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mFirstRegionAfterExcludeSmartSideBar);
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mSecondRegionAfterExcludeSmartSideBar);
                        } else {
                            float f5 = statusBarHeight;
                            rectF2.set(i5 - invalidRegionControl.mSideGestureAreaWidthRight, f5, i5, rect.top);
                            invalidRegionControl.mSecondRegionAfterExcludeSmartSideBar.set(r11 - invalidRegionControl.mSideGestureAreaWidthRight, rect.bottom, invalidRegionControl.mScreenWidth, invalidRegionControl.mScreenHeight - (NavBarUtils.isSupportHotZoneAvoid(invalidRegionControl.mContext) ? Math.max(DisplaySizeUtils.convertDpToPixel(invalidRegionControl.mContext, 50.0f), invalidRegionControl.mBottomGestureAreaHeight) : invalidRegionControl.mBottomGestureAreaHeight));
                            invalidRegionControl.mLeftRect.set(0.0f, f5, invalidRegionControl.mSideGestureAreaWidthLeft, invalidRegionControl.mScreenHeight - (NavBarUtils.isSupportHotZoneAvoid(invalidRegionControl.mContext) ? Math.max(DisplaySizeUtils.convertDpToPixel(invalidRegionControl.mContext, 50.0f), invalidRegionControl.mBottomGestureAreaHeight) : invalidRegionControl.mBottomGestureAreaHeight));
                            invalidRegionControl.mBottomRect.set(0.0f, r7 - invalidRegionControl.mBottomGestureAreaHeight, invalidRegionControl.mScreenWidth, invalidRegionControl.mScreenHeight);
                            invalidRegionControl.offsetRect();
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mBottomRect, invalidRegionControl.mRotation);
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mLeftRect, invalidRegionControl.mRotation);
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mFirstRegionAfterExcludeSmartSideBar, invalidRegionControl.mRotation);
                            invalidRegionControl.rotationalCoordinateForWorkStation(invalidRegionControl.mSecondRegionAfterExcludeSmartSideBar, invalidRegionControl.mRotation);
                            if (!SupportOutUtils.isSystemUiSupportClearBottomGestureArea(invalidRegionControl.mContext)) {
                                invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mBottomRect);
                            }
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mLeftRect);
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mFirstRegionAfterExcludeSmartSideBar);
                            invalidRegionControl.mSwipeTouchRegions.add(invalidRegionControl.mSecondRegionAfterExcludeSmartSideBar);
                        }
                    }
                }
            }
        } else if (z) {
            LogUtil.i$default(LogUtil.TAG_NAVBAR, "NoBackGesture", "update on sub display for VIRTUAL_KEY", null, 8);
            invalidRegionControl.updateRegionOnSubDisplay();
        }
        LogUtil.i$default(LogUtil.TAG_NAVBAR, "NoBackGesture", " " + invalidRegionControl.mDisplayIdTag + "   mSwipeTouchRegions = " + invalidRegionControl.mSwipeTouchRegions, null, 8);
        EventInterceptManager eventInterceptManager = EventInterceptManager.getInstance();
        String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "gesture_displayid_");
        ArrayList<RectF> arrayList = invalidRegionControl.mSwipeTouchRegions;
        boolean zIsEmpty = arrayList.isEmpty();
        Bundle bundle = new Bundle();
        bundle.putFloat(REGION_OPEN_CLOSE_TYPE, 1.0f);
        eventInterceptManager.getClass();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("start updateInvalidRegion, regionKey: ", strM, ", region_size: ");
            sbM.append(arrayList.size());
            sbM.append(", disposable: false, isDelete: ");
            sbM.append(zIsEmpty);
            sbM.append(", bundle == null: false");
            LogUtil.d(LogUtil.TAG_NAVBAR, "EventInterceptManager", sbM.toString());
        }
        try {
            oplusWindowManager = eventInterceptManager.mOplusWindowManager;
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_NAVBAR, "EventInterceptManager", "updateInvalidRegion failed, err: " + e);
        }
        boolean zUpdateInvalidRegion = oplusWindowManager != null ? oplusWindowManager.updateInvalidRegion(strM, arrayList, false, zIsEmpty, bundle) : true;
        if (zUpdateInvalidRegion) {
            return;
        }
        if (navState == 3 || navState == 2) {
            OplusTrackProxyUtil.onCommon(invalidRegionControl.mContext, "20082002", "update_invalid_region_failed", OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("two_input_cache_event", ((EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get()).getCacheInputEvent(), "update_gesture_invalid_region_failed", "0"));
        }
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println(SUBTAG);
        printWriter.println("mRotation: " + this.mRotation + " mSwipeTouchRegions:");
        ArrayList<RectF> arrayList = this.mSwipeTouchRegions;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            RectF rectF = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            printWriter.println("index: " + i + " rectF:" + rectF);
            i = i3;
        }
        printWriter.println("mSideBarSceneRegion: " + this.mSideBarSceneRegion);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "NoBackGesture-->".concat("dump mRotation: " + this.mRotation + "  ,mSwipeTouchRegions: " + this.mSwipeTouchRegions));
        }
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final SideGestureConfiguration getMSideGestureConfiguration() {
        return this.mSideGestureConfiguration;
    }

    public final void notifyTouchBoundsChange(int i, int i2, int i3, int i4) {
        this.mSideGestureAreaWidthLeft = i;
        this.mSideGestureAreaWidthRight = i2;
        this.mBottomGestureAreaHeight = i3;
        this.mRotation = i4;
        String str = this.mDisplayIdTag;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" onTouchBoundsChange left: ");
        sb.append(i);
        sb.append(", right: ");
        sb.append(i2);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i3, i4, ", bottom: ", ",  mRotation: ", sb);
        sb.append(" ");
        LogUtil.i$default(LogUtil.TAG_NAVBAR, "NoBackGesture", sb.toString(), null, 8);
        updateTouchBounds();
    }

    public final void offsetRect() {
        if (OplusScreenDragUtil.isOffsetState()) {
            float scale = OplusScreenDragUtil.getScale();
            int offsetX = OplusScreenDragUtil.getOffsetX();
            int offsetY = OplusScreenDragUtil.getOffsetY();
            RectF rectF = new RectF();
            rectF.set(this.mLeftRect);
            float f = offsetX;
            float f2 = offsetY;
            this.mLeftRect.set((rectF.left * scale) + f, (rectF.top * scale) + f2, (rectF.right * scale) + f, (rectF.bottom * scale) + f2);
            rectF.set(this.mRightRect);
            this.mRightRect.set((rectF.left * scale) + f, (rectF.top * scale) + f2, (rectF.right * scale) + f, (rectF.bottom * scale) + f2);
            rectF.set(this.mBottomRect);
            this.mBottomRect.set((rectF.left * scale) + f, (rectF.top * scale) + f2, (rectF.right * scale) + f, (rectF.bottom * scale) + f2);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("OplusScreenDragUtil.isOffsetState() = ", "NoBackGesture-->", "SystemUi--NavBar", OplusScreenDragUtil.isOffsetState());
        }
    }

    public final void rotationalCoordinateForWorkStation(RectF rectF, int i) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        if (i == 1) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "InvalidRegionControl-->".concat("transCoordinateByRotationCommonV1 ROTATION_90  src rect = " + rectF));
            }
            this.mMatrix.reset();
            this.mMatrix.setRotate(90.0f);
            this.mMatrix.postTranslate(this.mScreenHeight, 0.0f);
            this.mRectF.set(f, f2, f3, f4);
            this.mMatrix.mapRect(this.mRectF);
            rectF.set(this.mRectF);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "InvalidRegionControl-->".concat("transCoordinateByRotationCommonV1 ROTATION_90 new rect " + this.mRectF));
                return;
            }
            return;
        }
        if (i == 2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "InvalidRegionControl-->".concat("transCoordinateByRotationCommonV1 ROTATION_180  src rect = " + rectF));
            }
            this.mMatrix.reset();
            this.mMatrix.setRotate(180.0f);
            this.mMatrix.postTranslate(this.mScreenWidth, this.mScreenHeight);
            this.mRectF.set(f, f2, f3, f4);
            this.mMatrix.mapRect(this.mRectF);
            rectF.set(this.mRectF);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "InvalidRegionControl-->".concat("transCoordinateByRotationCommonV1 ROTATION_180 new rect " + this.mRectF));
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "InvalidRegionControl-->".concat("transCoordinateByRotationCommonV1 ROTATION_270  src rect = " + rectF));
        }
        this.mMatrix.reset();
        this.mMatrix.setRotate(270.0f);
        this.mMatrix.postTranslate(0.0f, this.mScreenWidth);
        this.mRectF.set(f, f2, f3, f4);
        this.mMatrix.mapRect(this.mRectF);
        rectF.set(this.mRectF);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "InvalidRegionControl-->".concat("transCoordinateByRotationCommonV1 ROTATION_270 new rect " + this.mRectF));
        }
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMSideGestureConfiguration(SideGestureConfiguration sideGestureConfiguration) {
        this.mSideGestureConfiguration = sideGestureConfiguration;
    }

    public final void updateRegionOnSubDisplay() {
        this.mLeftRect.set(0.0f, 0.0f, this.mSideGestureAreaWidthLeft, this.mScreenHeight);
        this.mRightRect.set(r1 - this.mSideGestureAreaWidthLeft, 0.0f, this.mScreenWidth, this.mScreenHeight);
        rotationalCoordinateForWorkStation(this.mLeftRect, this.mRotation);
        rotationalCoordinateForWorkStation(this.mRightRect, this.mRotation);
        this.mSwipeTouchRegions.add(this.mLeftRect);
        this.mSwipeTouchRegions.add(this.mRightRect);
    }

    public final void updateSideBarSceneRegion(Region region) {
        this.mSideBarSceneRegion = region.getBounds();
    }

    public final void updateTouchBounds() {
        this.mScreenWidth = this.mSideGestureConfiguration.getScreenWidth(this.mRotation);
        this.mScreenHeight = this.mSideGestureConfiguration.getScreenHeight(this.mRotation);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "NoBackGesture-->".concat(this.mDisplayIdTag + " updateScreenSize, mScreenWidth: " + this.mScreenWidth + ", mScreenHeight: " + this.mScreenHeight + " , mRotation : " + this.mRotation));
        }
        Handler backgroundHandler = OplusSysUiSchedMgr.Companion.getInstance().getBackgroundHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        backgroundHandler.post(anonymousClass1);
    }
}
