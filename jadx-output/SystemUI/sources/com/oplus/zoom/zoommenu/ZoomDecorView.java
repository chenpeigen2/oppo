package com.oplus.zoom.zoommenu;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomDecorView extends FrameLayout implements View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    private static final int BUTTON_REGION_BOTTOM_OFFSET = 10;
    private static final int BUTTON_REGION_LEFT_OFFSET = 30;
    private static final int BUTTON_REGION_RIGHT_OFFSET = 30;
    private static final int BUTTON_REGION_TOP_OFFSET = 30;
    public static final int CENTER_SCALE_EVENT = 8;
    public static final int CLOSE_EVENT = 2;
    public static final int DEFAULT_EVENT = 0;
    public static final int DEFAULT_MODE = 1;
    public static final int FULL_EVENT = 3;
    public static final int HANDLE_EVENT = 1;
    private static final float HAS_FOCUS_ALPHA = 1.0f;
    public static final int LEFT_CORNER_SCALE_EVENT = 4;
    public static final int LEFT_EDGE_SCALE_EVENT = 5;
    public static final int MINI_STATE = 1;
    private static final float NO_FOCUS_ALPHA = 0.4f;
    public static final int RIGHT_CORNER_SCALE_EVENT = 6;
    public static final int RIGHT_EDGE_SCALE_EVENT = 7;
    private static final int SCALE_REGION_BOTTOM_OFFSET = 30;
    private static final int SCALE_REGION_CIRCLE_RADIUS_DP = 12;
    private static final int SCALE_REGION_HEIGHT_A_DP = 45;
    private static final int SCALE_REGION_INSIDE_DP = 10;
    private static final int SCALE_REGION_LEFT_OFFSET = 30;
    private static final int SCALE_REGION_OUTSIDE_DP = 20;
    private static final int SCALE_REGION_RIGHT_OFFSET = 30;
    private static final int SCALE_REGION_TOP_OFFSET = 30;
    private static final int SCALE_REGION_WIDTH_B_DP = 70;
    private static final int SCALE_TABLET_REGION_INSIDE_DP = 15;
    private static final int SCALE_TABLET_REGION_OUTSIDE_DP = 25;
    private static final int SCALE_TABLET_REGION_WIDTH_B_DP = 85;
    public static final int SIMPLE_MODE = 2;
    public static final int SUPER_MINI_STATE = 5;
    private static final String TAG = "ZoomDecor";
    public static final int UNDEFINED_MODE = 0;
    public static final int UNDEFINED_STATE = 0;
    public static final int ZOOM_STATE = 2;
    private int mActionFlag;
    private ZoomDecorAnimationHelper mAnimHelper;
    private boolean mBackgroundShow;
    private Region mCenterScaleRegion;
    private Rect mCloseButtonRegion;
    private ImageView mCloseView;
    private Context mContext;
    private int mCurrentMode;
    private int mCurrentState;
    private Rect mFullButtonRegion;
    private ImageView mFullView;
    private GestureDetector mGestureDetector;
    private ImageView mHandleBackgroundView;
    private Rect mHandleButtonRegion;
    private ImageView mHandleView;
    private boolean mHasFocus;
    private boolean mIsImeShow;
    private Region mLeftCornerScaleRegion;
    private boolean mNightMode;
    private Region mRegion;
    private Region mRightCornerScaleRegion;
    private boolean mScaleBoundShow;
    private View mScaleBoundView;
    private boolean mSupportZoomMenu;
    private boolean mThreeButtonShow;
    private View mThreeButtonView;
    private Button mTipView;
    private ZoomDecorManager mZoomDecorManager;
    private ZoomDecorPointerHelper mZoomDecorPointerHelper;
    private boolean mZoomTipShow;

    public ZoomDecorView(Context context, ZoomDecorPointerHelper zoomDecorPointerHelper, boolean z, ZoomDecorManager zoomDecorManager) {
        super(context, null, 0);
        this.mRegion = new Region();
        this.mFullButtonRegion = new Rect();
        this.mCloseButtonRegion = new Rect();
        this.mHandleButtonRegion = new Rect();
        this.mRightCornerScaleRegion = new Region();
        this.mLeftCornerScaleRegion = new Region();
        this.mCenterScaleRegion = new Region();
        this.mActionFlag = 0;
        this.mCurrentMode = 0;
        this.mCurrentState = 0;
        this.mIsImeShow = false;
        FrameLayout.inflate(context, R.layout.zoom_decor, this);
        this.mZoomDecorPointerHelper = zoomDecorPointerHelper;
        this.mContext = context;
        this.mNightMode = isNightMode(context.getResources().getConfiguration());
        this.mGestureDetector = new GestureDetector(context, this);
        this.mZoomDecorManager = zoomDecorManager;
        this.mAnimHelper = new ZoomDecorAnimationHelper();
        this.mHandleView = (ImageView) findViewById(R.id.control_zoom);
        this.mFullView = (ImageView) findViewById(R.id.full_zoom);
        this.mCloseView = (ImageView) findViewById(R.id.closed_zoom);
        this.mScaleBoundView = findViewById(R.id.scale_bound);
        this.mHandleBackgroundView = (ImageView) findViewById(R.id.control_zoom_bg);
        this.mThreeButtonView = findViewById(R.id.button_zoom);
        this.mTipView = (Button) findViewById(R.id.zoom_tip);
        initZoomDecorState(z);
    }

    private void addTouchRegion(Rect rect) {
        this.mRegion.op(rect, Region.Op.UNION);
    }

    private void calculateActionFlag(MotionEvent motionEvent) {
        this.mActionFlag = 0;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (isInTouchRegion(this.mLeftCornerScaleRegion, x, y)) {
            this.mActionFlag = 4;
            return;
        }
        if (isInTouchRegion(this.mRightCornerScaleRegion, x, y)) {
            this.mActionFlag = 6;
            return;
        }
        if (isInTouchRegion(this.mCenterScaleRegion, x, y)) {
            this.mActionFlag = 8;
            return;
        }
        if (isInTouchRegion(this.mHandleButtonRegion, x, y)) {
            this.mActionFlag = 1;
        } else if (isInTouchRegion(this.mCloseButtonRegion, x, y)) {
            this.mActionFlag = 2;
        } else if (isInTouchRegion(this.mFullButtonRegion, x, y)) {
            this.mActionFlag = 3;
        }
    }

    private void clearTouchRegion() {
        this.mRegion.setEmpty();
    }

    private Region getCenterScaleRegion(float f, int i, int i2, boolean z) {
        int i3;
        int i4;
        if (z) {
            i3 = 15;
            i4 = 25;
        } else {
            i3 = 10;
            i4 = 20;
        }
        return new Region(i2 / 3, i - ZoomUtil.dip2px(f, i3), (i2 * 2) / 3, ZoomUtil.dip2px(f, i4) + i);
    }

    private Region getLeftCornerScaleRegion(float f, int i, int i2, boolean z) {
        int i3;
        int i4;
        if (z) {
            i3 = 15;
            i4 = 25;
        } else {
            i3 = 10;
            i4 = 20;
        }
        float f2 = i4;
        float f3 = i3;
        Region region = new Region(-ZoomUtil.dip2px(f, f2), i - ZoomUtil.dip2px(f, i3 + 45), ZoomUtil.dip2px(f, f3), i - ZoomUtil.dip2px(f, f3));
        Region region2 = new Region(-ZoomUtil.dip2px(f, f2), i - ZoomUtil.dip2px(f, f3), i2 / 3, ZoomUtil.dip2px(f, f2) + i);
        float f4 = i3 + 12;
        Region region3 = new Region(ZoomUtil.dip2px(f, f3), i - ZoomUtil.dip2px(f, f4), ZoomUtil.dip2px(f, f4), i - ZoomUtil.dip2px(f, f3));
        Path path = new Path();
        path.addCircle(ZoomUtil.dip2px(f, f4), i - ZoomUtil.dip2px(f, f4), ZoomUtil.dip2px(f, 12.0f), Path.Direction.CW);
        Region region4 = new Region();
        region4.setPath(path, region3);
        Region.Op op = Region.Op.UNION;
        region.op(region2, op);
        region3.op(region4, Region.Op.XOR);
        region.op(region3, op);
        return region;
    }

    private Region getRightCornerScaleRegion(float f, int i, int i2, boolean z) {
        int i3;
        int i4;
        if (z) {
            i3 = 15;
            i4 = 25;
        } else {
            i3 = 10;
            i4 = 20;
        }
        float f2 = i3;
        float f3 = i4;
        Region region = new Region(i2 - ZoomUtil.dip2px(f, f2), i - ZoomUtil.dip2px(f, i3 + 45), ZoomUtil.dip2px(f, f3) + i2, i - ZoomUtil.dip2px(f, f2));
        Region region2 = new Region((i2 * 2) / 3, i - ZoomUtil.dip2px(f, f2), ZoomUtil.dip2px(f, f3) + i2, ZoomUtil.dip2px(f, f3) + i);
        float f4 = i3 + 12;
        Region region3 = new Region(i2 - ZoomUtil.dip2px(f, f4), i - ZoomUtil.dip2px(f, f4), i2 - ZoomUtil.dip2px(f, f2), i - ZoomUtil.dip2px(f, f2));
        Path path = new Path();
        path.addCircle(i2 - ZoomUtil.dip2px(f, f4), i - ZoomUtil.dip2px(f, f4), ZoomUtil.dip2px(f, 12.0f), Path.Direction.CW);
        Region region4 = new Region();
        region4.setPath(path, region3);
        Region.Op op = Region.Op.UNION;
        region.op(region2, op);
        region3.op(region4, Region.Op.XOR);
        region.op(region3, op);
        return region;
    }

    private Region getTouchRegion() {
        return this.mRegion;
    }

    private void initZoomDecorState(boolean z) {
        if (this.mHandleView == null || this.mCloseView == null || this.mFullView == null) {
            return;
        }
        initThreeButtonView(this.mNightMode);
        this.mHandleView.setAlpha(0.4f);
        this.mCloseView.setAlpha(0.4f);
        this.mFullView.setAlpha(0.4f);
        this.mSupportZoomMenu = this.mZoomDecorManager.isTopActivitySupportZoomMenu();
        switchMode(z ? 2 : 1);
    }

    private boolean isInTouchRegion(Rect rect, int i, int i2) {
        return !rect.isEmpty() && rect.contains(i, i2);
    }

    private boolean isNightMode(Configuration configuration) {
        return (configuration.uiMode & 48) == 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHandleBackgroundWithAnim$3() {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateScaleBoundWithAnim$1() {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateThreeButtonWithAnim$0() {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateZoomTipWithAnim$2() {
        invalidate();
    }

    private void switchMode(int i) {
        if (this.mCurrentMode == i) {
            return;
        }
        ExifInterface$$ExternalSyntheticOutline1.m(i, "switchMode nextMode = ", "ZoomDecor");
        this.mCurrentMode = i;
        this.mZoomDecorPointerHelper.switchMode(i);
        updateThreeButtonVisibility();
        updateTouchRegion(false);
    }

    private void switchState(int i) {
        if (this.mCurrentState == i) {
            return;
        }
        updateLocale();
        ExifInterface$$ExternalSyntheticOutline1.m(i, "switchState nextState = ", "ZoomDecor");
        if (i == 2) {
            updateThreeButtonState(true);
            updateZoomTipText(R.string.oplus_zoom_tip_zoom);
        } else if (i == 1) {
            updateThreeButtonState(false);
            updateZoomTipText(R.string.oplus_zoom_tip_mini);
        } else if (i == 5) {
            updateThreeButtonState(false);
        }
        this.mCurrentState = i;
        this.mZoomDecorPointerHelper.switchState(i);
        updateTouchRegion(false);
    }

    private void updateHandleBackgroundWithAnim(boolean z) {
        if (this.mBackgroundShow == z) {
            Log.d("ZoomDecor", "updateHandleBackgroundWithAnim current state is " + z + ", just return");
            return;
        }
        ZoomDecorAnimationHelper zoomDecorAnimationHelper = this.mAnimHelper;
        ImageView imageView = this.mHandleBackgroundView;
        ZoomDecorView$$ExternalSyntheticLambda0 zoomDecorView$$ExternalSyntheticLambda0 = new ZoomDecorView$$ExternalSyntheticLambda0(0);
        zoomDecorView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        zoomDecorAnimationHelper.updateHandleBackgroundWithAnim(imageView, z, zoomDecorView$$ExternalSyntheticLambda0);
        this.mBackgroundShow = z;
    }

    private void updateLocale() {
        Locale locale = Locale.getDefault();
        Configuration configuration = getResources().getConfiguration();
        if (locale != configuration.locale) {
            configuration.locale = locale;
            getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
        }
    }

    private void updateScaleBoundState(boolean z) {
        updateScaleBoundWithAnim(z);
    }

    private void updateScaleBoundWithAnim(boolean z) {
        if (this.mScaleBoundShow == z) {
            Log.d("ZoomDecor", "updateScaleBoundWithAnim current state is " + z + ", just return");
            return;
        }
        ZoomDecorAnimationHelper zoomDecorAnimationHelper = this.mAnimHelper;
        View view = this.mScaleBoundView;
        ZoomDecorView$$ExternalSyntheticLambda0 zoomDecorView$$ExternalSyntheticLambda0 = new ZoomDecorView$$ExternalSyntheticLambda0(1);
        zoomDecorView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        zoomDecorAnimationHelper.updateScaleBoundWithAnim(view, z, zoomDecorView$$ExternalSyntheticLambda0);
        this.mScaleBoundShow = z;
    }

    private void updateThreeButtonState(boolean z) {
        updateThreeButtonWithAnim(z);
    }

    private void updateThreeButtonVisibility() {
        if (!this.mSupportZoomMenu) {
            this.mHandleView.setVisibility(4);
            this.mCloseView.setVisibility(4);
            this.mFullView.setVisibility(4);
            return;
        }
        int i = this.mCurrentMode;
        if (i == 1) {
            this.mHandleView.setVisibility(0);
            this.mCloseView.setVisibility(0);
            this.mFullView.setVisibility(0);
        } else if (i == 2) {
            this.mHandleView.setVisibility(0);
            this.mCloseView.setVisibility(4);
            this.mFullView.setVisibility(4);
        }
    }

    private void updateThreeButtonWithAnim(boolean z) {
        if (this.mThreeButtonShow == z) {
            Log.d("ZoomDecor", "updateThreeButtonWithAnim current state is " + z + ", just return");
            return;
        }
        ZoomDecorAnimationHelper zoomDecorAnimationHelper = this.mAnimHelper;
        View view = this.mThreeButtonView;
        ZoomDecorView$$ExternalSyntheticLambda0 zoomDecorView$$ExternalSyntheticLambda0 = new ZoomDecorView$$ExternalSyntheticLambda0(3);
        zoomDecorView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        zoomDecorAnimationHelper.updateThreeButtonWithAnim(view, z, zoomDecorView$$ExternalSyntheticLambda0);
        this.mThreeButtonShow = z;
    }

    private void updateTouchRegionInMiniState(int i, int i2, boolean z) {
        float density = ZoomDisplayController.getInstance().getDensity();
        this.mHandleButtonRegion = new Rect(-ZoomUtil.dip2px(density, 30.0f), -ZoomUtil.dip2px(density, 30.0f), ZoomUtil.dip2px(density, 30.0f) + i2, ZoomUtil.dip2px(density, 10.0f) + i);
        this.mLeftCornerScaleRegion = getLeftCornerScaleRegion(density, i, i2, z);
        this.mRightCornerScaleRegion = getRightCornerScaleRegion(density, i, i2, z);
        this.mCenterScaleRegion = getCenterScaleRegion(density, i, i2, z);
    }

    private void updateTouchRegionInZoomState(int i, int i2, boolean z, boolean z2) {
        if (!this.mSupportZoomMenu) {
            Log.w("ZoomDecor", "updateTouchRegionInZoomState current package unsupport zoom menu");
            return;
        }
        float density = ZoomDisplayController.getInstance().getDensity();
        if (this.mCurrentMode == 1) {
            this.mFullButtonRegion = new Rect(-ZoomUtil.dip2px(density, 30.0f), -ZoomUtil.dip2px(density, 30.0f), ZoomUtil.dip2px(density, 30.0f) + this.mFullView.getRight(), ZoomUtil.dip2px(density, 10.0f) + this.mFullView.getBottom());
            this.mCloseButtonRegion = new Rect(this.mCloseView.getLeft() - ZoomUtil.dip2px(density, 30.0f), -ZoomUtil.dip2px(density, 30.0f), ZoomUtil.dip2px(density, 30.0f) + this.mCloseView.getRight(), ZoomUtil.dip2px(density, 10.0f) + this.mCloseView.getBottom());
        }
        this.mHandleButtonRegion = new Rect(this.mHandleBackgroundView.getLeft() - ZoomUtil.dip2px(density, 30.0f), -ZoomUtil.dip2px(density, 30.0f), ZoomUtil.dip2px(density, 30.0f) + this.mHandleBackgroundView.getRight(), this.mHandleView.getBottom());
        if (z) {
            this.mRightCornerScaleRegion.setEmpty();
            this.mLeftCornerScaleRegion.setEmpty();
            this.mCenterScaleRegion.setEmpty();
        } else {
            this.mLeftCornerScaleRegion = getLeftCornerScaleRegion(density, i, i2, z2);
            this.mRightCornerScaleRegion = getRightCornerScaleRegion(density, i, i2, z2);
            this.mCenterScaleRegion = getCenterScaleRegion(density, i, i2, z2);
        }
    }

    private void updateZoomTipText(int i) {
        Button button = this.mTipView;
        if (button == null) {
            return;
        }
        button.setText(i);
    }

    private void updateZoomTipWithAnim(boolean z) {
        if (this.mZoomTipShow == z) {
            Log.d("ZoomDecor", "updateZoomTipWithAnim current state is " + z + ", just return");
            return;
        }
        ZoomDecorAnimationHelper zoomDecorAnimationHelper = this.mAnimHelper;
        Button button = this.mTipView;
        ZoomDecorView$$ExternalSyntheticLambda0 zoomDecorView$$ExternalSyntheticLambda0 = new ZoomDecorView$$ExternalSyntheticLambda0(2);
        zoomDecorView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        zoomDecorAnimationHelper.updateZoomTipWithAnim(button, z, zoomDecorView$$ExternalSyntheticLambda0);
        this.mZoomTipShow = z;
    }

    private void updateZoomTipsState(boolean z) {
        updateZoomTipWithAnim(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            calculateActionFlag(motionEvent);
        } else if (actionMasked != 2) {
            updateHandleBackgroundWithAnim(false);
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        this.mZoomDecorPointerHelper.onTouchEvent(motionEvent, this.mActionFlag);
        return true;
    }

    public void initThreeButtonView(boolean z) {
        ImageView imageView = this.mCloseView;
        if (z) {
            imageView.setImageResource(R.drawable.decor_zoom_closed_button_dark);
            this.mFullView.setImageResource(R.drawable.decor_zoom_full_screen_button_dark);
            this.mHandleView.setImageResource(R.drawable.decor_zoom_control_button_dark);
            this.mHandleBackgroundView.setImageResource(R.drawable.decor_zoom_control_button_bg_dark);
            return;
        }
        imageView.setImageResource(R.drawable.decor_zoom_closed_button);
        this.mFullView.setImageResource(R.drawable.decor_zoom_full_screen_button);
        this.mHandleView.setImageResource(R.drawable.decor_zoom_control_button);
        this.mHandleBackgroundView.setImageResource(R.drawable.decor_zoom_control_button_bg);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return this.mZoomDecorPointerHelper.onDoubleTap(motionEvent, this.mActionFlag);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    public void onFocusChanged(boolean z) {
        if (this.mHandleView == null || this.mCloseView == null || this.mFullView == null || z == this.mHasFocus) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("onFocusChanged  mHasFocus = ", "ZoomDecor", z);
        float f = z ? 1.0f : 0.4f;
        this.mHandleView.setAlpha(f);
        this.mCloseView.setAlpha(f);
        this.mFullView.setAlpha(f);
        this.mHasFocus = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateTouchRegion(this.mIsImeShow);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return this.mZoomDecorPointerHelper.onScroll(motionEvent, motionEvent2, this.mActionFlag);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return this.mZoomDecorPointerHelper.onSingleTapConfirmed(motionEvent, this.mActionFlag);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.mZoomDecorPointerHelper.onSingleTapUp(motionEvent, this.mActionFlag);
    }

    public void onTopActivityChanged() {
        if (this.mZoomDecorManager.isTopActivitySupportZoomMenu() != this.mSupportZoomMenu) {
            this.mSupportZoomMenu = this.mZoomDecorManager.isTopActivitySupportZoomMenu();
            updateThreeButtonVisibility();
            updateTouchRegion(false);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return true;
    }

    public void processDecorationChange(int i) {
        switch (i) {
            case 0:
                switchState(2);
                break;
            case 1:
                switchState(1);
                break;
            case 3:
                switchMode(1);
                break;
            case 4:
                switchMode(2);
                break;
            case 5:
                updateScaleBoundState(true);
                break;
            case 6:
                updateScaleBoundState(false);
                break;
            case 7:
                updateZoomTipsState(true);
                break;
            case 8:
                updateZoomTipsState(false);
                break;
            case 9:
                updateHandleBackgroundWithAnim(true);
                break;
            case 10:
                updateHandleBackgroundWithAnim(false);
                break;
            case 11:
                switchState(5);
                break;
        }
    }

    public void updateThreeButtonView(Configuration configuration) {
        initThreeButtonView(isNightMode(configuration));
    }

    public void updateTouchRegion(boolean z) {
        int height = getHeight();
        int width = getWidth();
        this.mIsImeShow = z;
        this.mFullButtonRegion = new Rect();
        this.mCloseButtonRegion = new Rect();
        this.mHandleButtonRegion = new Rect();
        this.mLeftCornerScaleRegion = new Region();
        this.mRightCornerScaleRegion = new Region();
        boolean z2 = (ZoomUtil.isFoldDevice() && !ZoomUtil.isFlipDevice() && ZoomUtil.isFoldOpenMode(getContext())) || ZoomUtil.isTabletDevice();
        int i = this.mCurrentState;
        if (i == 2) {
            updateTouchRegionInZoomState(height, width, z, z2);
        } else if (i == 1) {
            updateTouchRegionInMiniState(height, width, z2);
        }
        clearTouchRegion();
        addTouchRegion(this.mFullButtonRegion);
        addTouchRegion(this.mCloseButtonRegion);
        addTouchRegion(this.mHandleButtonRegion);
        addTouchRegion(this.mLeftCornerScaleRegion);
        addTouchRegion(this.mRightCornerScaleRegion);
        addTouchRegion(this.mCenterScaleRegion);
        this.mZoomDecorManager.setTouchRegion(getTouchRegion());
    }

    private void addTouchRegion(Region region) {
        this.mRegion.op(region, Region.Op.UNION);
    }

    private boolean isInTouchRegion(Region region, int i, int i2) {
        return !region.isEmpty() && region.contains(i, i2);
    }
}
