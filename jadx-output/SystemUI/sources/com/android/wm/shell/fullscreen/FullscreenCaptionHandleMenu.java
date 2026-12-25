package com.android.wm.shell.fullscreen;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.windowdecor.FullScreenCornerGuideTipManager;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.coui.appcompat.poplist.COUIIsolatedPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import com.oplus.zoom.common.ZoomDisplayController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullscreenCaptionHandleMenu implements CloseSystemDialogObserver.OnCloseSystemDialogListener, DisplayConfigurationObserver.OnDisplayConfigChangeListener {
    private final int mCaptionHeight;
    private final int mCaptionWidth;
    private final Context mContext;
    private OnMenuDismissListener mDismissListener;
    private final Handler mMainHandler;
    private final int mMarginMenuTop;
    private final MenuHandler mMenuHandler;
    private final MenuPolicy mMenuPolicy;
    private COUIIsolatedPopupListWindow mPopupWindow;
    private final int mTaskId;
    private final Point mMenuPosition = new Point();
    private final ArrayList<PopupListItem> mPopupListItems = new ArrayList<>();
    private volatile boolean mIsShowing = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MenuHandler {
        default void onCloseBtnClick(int i) {
        }

        default void onFreeformBtnClick(int i) {
        }

        default void onHandleMenuClosed() {
        }

        default void onHandleMenuOpened() {
        }

        default void onNewWindowBtnClick(int i) {
        }

        default void onSingleSplitBtnClick(int i) {
        }

        default void onSplitScreenBtnClick(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MenuPolicy {
        default boolean shouldEnableFreeformBtn() {
            return false;
        }

        default boolean shouldEnableSplitscreenBtn() {
            return false;
        }

        default boolean shouldShowNewWindowBtn() {
            return false;
        }

        default boolean shouldShowSingleSplitBtn() {
            return false;
        }

        default boolean shouldShowSplitscreenBtn() {
            return false;
        }

        default boolean shouldSingleSplitBtnHighLight() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMenuDismissListener {
        default void onHandleMenuDismiss(FullscreenCaptionHandleMenu fullscreenCaptionHandleMenu) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PopupDecorView extends FrameLayout {
        private View mDeformTarget;
        private COUITouchMotionAnimator mTouchMotionAnimator;

        public PopupDecorView(Context context) {
            super(context);
        }

        private void ensureTouchMotionAnimator() {
            if (this.mTouchMotionAnimator != null) {
                return;
            }
            COUITouchMotionAnimator cOUITouchMotionAnimator = new COUITouchMotionAnimator(getContext());
            this.mTouchMotionAnimator = cOUITouchMotionAnimator;
            COUITouchMotionAnimator pressScaleEnable = cOUITouchMotionAnimator.setDeformationCollectorOnly(true).setRubberCollectorOnly(true).setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(true);
            pressScaleEnable.config(new TouchMotionParamConfig().setDragDirection(DragDirection.XY));
            FullscreenCaptionHandleMenu$PopupDecorView$$ExternalSyntheticLambda0 fullscreenCaptionHandleMenu$PopupDecorView$$ExternalSyntheticLambda0 = new FullscreenCaptionHandleMenu$PopupDecorView$$ExternalSyntheticLambda0();
            fullscreenCaptionHandleMenu$PopupDecorView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            pressScaleEnable.addOnAnimationUpdateCallback(fullscreenCaptionHandleMenu$PopupDecorView$$ExternalSyntheticLambda0);
            this.mTouchMotionAnimator.mAnimationEndListener = new FullscreenCaptionHandleMenu$PopupDecorView$$ExternalSyntheticLambda1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$ensureTouchMotionAnimator$0(COUIIComposeMotionUnit.ContributeSink contributeSink) {
            COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
            setTranslationX(touchMotionCollector.getTranslateX());
            setTranslationY(touchMotionCollector.getTranslateY());
            setScaleX(touchMotionCollector.getScaleX());
            setScaleY(touchMotionCollector.getScaleY());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$ensureTouchMotionAnimator$1(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            KeyEvent.DispatcherState keyDispatcherState;
            if ((keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) && getKeyDispatcherState() != null) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent)) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                FullscreenCaptionHandleMenu.this.close();
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            COUITouchMotionAnimator cOUITouchMotionAnimator;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (zDispatchTouchEvent && (cOUITouchMotionAnimator = this.mTouchMotionAnimator) != null) {
                cOUITouchMotionAnimator.handleTouchEvent(motionEvent);
            }
            return zDispatchTouchEvent;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            COUITouchMotionAnimator cOUITouchMotionAnimator = this.mTouchMotionAnimator;
            if (cOUITouchMotionAnimator != null) {
                cOUITouchMotionAnimator.cancel();
                this.mTouchMotionAnimator = null;
            }
            this.mDeformTarget = null;
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            View view;
            super.onSizeChanged(i, i2, i3, i4);
            setPivotY(0.0f);
            setPivotX(i * 0.5f);
            COUITouchMotionAnimator cOUITouchMotionAnimator = this.mTouchMotionAnimator;
            if (cOUITouchMotionAnimator == null || (view = this.mDeformTarget) == null) {
                return;
            }
            cOUITouchMotionAnimator.onSizeChange(view.getWidth(), this.mDeformTarget.getHeight());
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            FullscreenCaptionHandleMenu.this.close();
            return true;
        }

        public void setDeformTarget(View view) {
            this.mDeformTarget = view;
            ensureTouchMotionAnimator();
        }
    }

    public FullscreenCaptionHandleMenu(Context context, int i, int i2, int i3, MenuPolicy menuPolicy, MenuHandler menuHandler) {
        this.mContext = context;
        this.mMenuPolicy = menuPolicy;
        this.mMenuHandler = menuHandler;
        this.mMainHandler = new Handler(context.getMainLooper());
        this.mTaskId = i;
        this.mCaptionWidth = i2;
        this.mCaptionHeight = i3;
        this.mMarginMenuTop = loadDimensionPixelSize(context.getResources(), R.dimen.fullscreen_caption_handle_menu_margin_top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeInner() {
        SurfaceControl surfaceControl;
        if (this.mIsShowing) {
            COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = this.mPopupWindow;
            if (cOUIIsolatedPopupListWindow != null) {
                if (cOUIIsolatedPopupListWindow.getContentView() != null && this.mPopupWindow.getContentView().getViewRootImpl() != null && (surfaceControl = this.mPopupWindow.getContentView().getViewRootImpl().getSurfaceControl()) != null && surfaceControl.isValid()) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    transaction.hide(surfaceControl).apply();
                    transaction.close();
                }
                this.mPopupWindow.dismiss();
            }
            this.mIsShowing = false;
        }
    }

    private WindowManager.LayoutParams getWindowParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        layoutParams.format = -2;
        layoutParams.flags |= 262920;
        layoutParams.setTitle("Handle Menu of Task=" + this.mTaskId);
        layoutParams.setTrustedOverlay();
        layoutParams.privateFlags = 16;
        layoutParams.gravity = 8388659;
        layoutParams.width = ZoomDisplayController.getInstance().getScreenWidth(this.mContext.getDisplayId());
        layoutParams.height = ZoomDisplayController.getInstance().getScreenHeight(this.mContext.getDisplayId());
        return layoutParams;
    }

    private void initPopupListWindow() throws Resources.NotFoundException {
        if (this.mPopupWindow != null) {
            return;
        }
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = new COUIIsolatedPopupListWindow(new ContextThemeWrapper(this.mContext, com.android.systemui.R.style.Theme_COUI));
        this.mPopupWindow = cOUIIsolatedPopupListWindow;
        cOUIIsolatedPopupListWindow.setUseBackgroundBlur(true);
        this.mPopupListItems.clear();
        PopupListItem.Builder builder = new PopupListItem.Builder();
        if (this.mMenuPolicy.shouldShowSplitscreenBtn()) {
            ArrayList<PopupListItem> arrayList = this.mPopupListItems;
            builder.reset();
            arrayList.add(builder.setIconId(R.drawable.fullscreen_caption_handle_menu_icon_split).setIcon(this.mContext.getDrawable(R.drawable.fullscreen_caption_handle_menu_icon_split)).setTitle(this.mContext.getResources().getString(R.string.caption_menu_text_split)).setIsEnable(this.mMenuPolicy.shouldEnableSplitscreenBtn()).setGroupId(0).build());
        }
        ArrayList<PopupListItem> arrayList2 = this.mPopupListItems;
        builder.reset();
        arrayList2.add(builder.setIconId(R.drawable.fullscreen_caption_handle_menu_icon_freeform).setIcon(this.mContext.getDrawable(R.drawable.fullscreen_caption_handle_menu_icon_freeform)).setTitle(this.mContext.getResources().getString(R.string.caption_menu_text_zoom)).setIsEnable(this.mMenuPolicy.shouldEnableFreeformBtn()).setGroupId(0).build());
        ArrayList<PopupListItem> arrayList3 = this.mPopupListItems;
        builder.reset();
        arrayList3.add(builder.setIconId(R.drawable.flexible_close_icon).setIcon(this.mContext.getDrawable(R.drawable.flexible_close_icon)).setTitle(this.mContext.getResources().getString(R.string.zoom_close)).setIsEnable(true).setGroupId(0).build());
        if (this.mMenuPolicy.shouldShowNewWindowBtn()) {
            ArrayList<PopupListItem> arrayList4 = this.mPopupListItems;
            builder.reset();
            arrayList4.add(builder.setIconId(R.drawable.fullscreen_caption_handle_menu_icon_new_window).setIcon(this.mContext.getDrawable(R.drawable.fullscreen_caption_handle_menu_icon_new_window)).setTitle(this.mContext.getResources().getString(R.string.create_new_window)).setIsEnable(true).setGroupId(1).build());
        }
        if (this.mMenuPolicy.shouldShowSingleSplitBtn()) {
            boolean zShouldSingleSplitBtnHighLight = this.mMenuPolicy.shouldSingleSplitBtnHighLight();
            ArrayList<PopupListItem> arrayList5 = this.mPopupListItems;
            builder.reset();
            arrayList5.add(builder.setIconId(R.drawable.fullscreen_caption_handle_menu_icon_inner_split).setIcon(this.mContext.getDrawable(R.drawable.fullscreen_caption_handle_menu_icon_inner_split)).setTitle(this.mContext.getResources().getString(R.string.caption_menu_text_inner_split)).setIsEnable(true).setHintType(zShouldSingleSplitBtnHighLight ? 0 : -1).setRedDotAmount(zShouldSingleSplitBtnHighLight ? 0 : -1).setGroupId(1).build());
        }
        this.mPopupWindow.setItemList(this.mPopupListItems);
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow2 = this.mPopupWindow;
        FullscreenCaptionHandleMenu$$ExternalSyntheticLambda0 fullscreenCaptionHandleMenu$$ExternalSyntheticLambda0 = new FullscreenCaptionHandleMenu$$ExternalSyntheticLambda0();
        fullscreenCaptionHandleMenu$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIIsolatedPopupListWindow2.setIsolatedOnDismissListener(fullscreenCaptionHandleMenu$$ExternalSyntheticLambda0);
        ViewTreeObserver viewTreeObserver = this.mPopupWindow.getContentView().getViewTreeObserver();
        FullscreenCaptionHandleMenu$$ExternalSyntheticLambda1 fullscreenCaptionHandleMenu$$ExternalSyntheticLambda1 = new FullscreenCaptionHandleMenu$$ExternalSyntheticLambda1();
        fullscreenCaptionHandleMenu$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnWindowFocusChangeListener(fullscreenCaptionHandleMenu$$ExternalSyntheticLambda1);
        FullscreenCaptionHandleMenu$$ExternalSyntheticLambda2 fullscreenCaptionHandleMenu$$ExternalSyntheticLambda2 = new FullscreenCaptionHandleMenu$$ExternalSyntheticLambda2();
        fullscreenCaptionHandleMenu$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPopupWindow.setOnItemClickListener(fullscreenCaptionHandleMenu$$ExternalSyntheticLambda2);
        ListView mainMenuListView = this.mPopupWindow.getMainMenuListView();
        if (mainMenuListView == null) {
            return;
        }
        mainMenuListView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view == null || FullscreenCaptionHandleMenu.this.mPopupWindow == null) {
                    return;
                }
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                if (LogUtils.DEBUG) {
                    Slog.d("FullscreenCaptionHandleMenu", "getGlobalVisibleRect = " + rect);
                }
                FullscreenCaptionHandleMenu.this.mPopupWindow.getContentView().getViewRootImpl().setTouchableRegion(new Region(rect));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initPopupListWindow$2(boolean z) {
        if (z) {
            return;
        }
        close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initPopupListWindow$3(AdapterView adapterView, View view, int i, long j) {
        PopupListItem popupListItem;
        if (this.mMenuHandler == null || (popupListItem = this.mPopupListItems.get(i)) == null || !popupListItem.mIsEnable) {
            return;
        }
        FullScreenCornerGuideTipManager.getsInstance().postHideTips("CaptionMenuClick");
        int iconId = popupListItem.getIconId();
        if (iconId == R.drawable.fullscreen_caption_handle_menu_icon_split) {
            this.mMenuHandler.onSplitScreenBtnClick(this.mTaskId);
        } else if (iconId == R.drawable.fullscreen_caption_handle_menu_icon_freeform) {
            this.mMenuHandler.onFreeformBtnClick(this.mTaskId);
        } else if (iconId == R.drawable.flexible_close_icon) {
            this.mMenuHandler.onCloseBtnClick(this.mTaskId);
        } else if (iconId == R.drawable.fullscreen_caption_handle_menu_icon_new_window) {
            this.mMenuHandler.onNewWindowBtnClick(this.mTaskId);
        } else if (iconId == R.drawable.fullscreen_caption_handle_menu_icon_inner_split) {
            this.mMenuHandler.onSingleSplitBtnClick(this.mTaskId);
        }
        close();
    }

    private int loadDimensionPixelSize(Resources resources, int i) {
        if (i == 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onPopupWindowDismiss, reason: merged with bridge method [inline-methods] */
    public void lambda$initPopupListWindow$1() {
        reset();
        OnMenuDismissListener onMenuDismissListener = this.mDismissListener;
        if (onMenuDismissListener != null) {
            onMenuDismissListener.onHandleMenuDismiss(this);
        }
        MenuHandler menuHandler = this.mMenuHandler;
        if (menuHandler != null) {
            menuHandler.onHandleMenuClosed();
        }
    }

    private void onPopupWindowShown() {
        MenuHandler menuHandler = this.mMenuHandler;
        if (menuHandler != null) {
            menuHandler.onHandleMenuOpened();
        }
    }

    private void reset() {
        this.mIsShowing = false;
        try {
            CloseSystemDialogObserver.getInstance().removeListener(this);
            DisplayConfigurationObserver.getInstance().removeListener(this);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showInner, reason: merged with bridge method [inline-methods] */
    public void lambda$show$0(int i) throws Resources.NotFoundException {
        this.mMenuPosition.set((this.mCaptionWidth / 2) + i, this.mMarginMenuTop);
        initPopupListWindow();
        showPopupListWindow();
        try {
            CloseSystemDialogObserver.getInstance().addListener(this);
            DisplayConfigurationObserver.getInstance().addListener(this);
        } catch (Exception unused) {
        }
    }

    private void showPopupListWindow() throws Resources.NotFoundException {
        if (this.mPopupWindow == null || this.mIsShowing) {
            return;
        }
        View contentView = this.mPopupWindow.getContentView();
        PopupDecorView popupDecorView = new PopupDecorView(contentView.getContext());
        popupDecorView.setDeformTarget(contentView);
        popupDecorView.addView(contentView);
        this.mPopupWindow.setContentView(popupDecorView);
        WindowManager.LayoutParams windowParams = getWindowParams();
        COUIIsolatedPopupListWindow cOUIIsolatedPopupListWindow = this.mPopupWindow;
        Context context = this.mContext;
        Point point = this.mMenuPosition;
        int i = point.x;
        int i2 = point.y;
        cOUIIsolatedPopupListWindow.getClass();
        cOUIIsolatedPopupListWindow.prepareShowMainMenu(0, 0, COUIIsolatedPopupListWindow.buildDummyAnchor(i, i2, context), false);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowParams.windowAnimations = com.android.systemui.R.style.Animation_COUI_IsolatedPopupListWindow;
        windowManager.addView(cOUIIsolatedPopupListWindow.getContentView(), windowParams);
        this.mIsShowing = true;
        onPopupWindowShown();
    }

    public void close() {
        Handler handler = this.mMainHandler;
        FullscreenCaptionHandleMenu$$ExternalSyntheticLambda4 fullscreenCaptionHandleMenu$$ExternalSyntheticLambda4 = new FullscreenCaptionHandleMenu$$ExternalSyntheticLambda4();
        fullscreenCaptionHandleMenu$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(fullscreenCaptionHandleMenu$$ExternalSyntheticLambda4);
    }

    @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
    public void onCloseSystemDialog() {
        close();
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    @ShellMainThread
    public void onDisplayRotationChange(int i, int i2) {
        close();
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    @ShellMainThread
    public /* bridge */ /* synthetic */ void onDisplayUiModeChange(int i, int i2) {
    }

    public void setIsolatedOnDismissListener(OnMenuDismissListener onMenuDismissListener) {
        this.mDismissListener = onMenuDismissListener;
    }

    public void show(int i) {
        Handler handler = this.mMainHandler;
        FullscreenCaptionHandleMenu$$ExternalSyntheticLambda3 fullscreenCaptionHandleMenu$$ExternalSyntheticLambda3 = new FullscreenCaptionHandleMenu$$ExternalSyntheticLambda3();
        fullscreenCaptionHandleMenu$$ExternalSyntheticLambda3.f$0 = this;
        fullscreenCaptionHandleMenu$$ExternalSyntheticLambda3.f$1 = i;
        VarHandle.storeStoreFence();
        handler.post(fullscreenCaptionHandleMenu$$ExternalSyntheticLambda3);
    }
}
