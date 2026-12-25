package com.android.wm.shell.pip.phone;

import android.annotation.Nullable;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Rect;
import android.os.Debug;
import android.os.Handler;
import android.util.Size;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ImeListener;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PhonePipMenuController implements PipMenuController {
    private static final boolean DEBUG = LogUtil.DEBUG;
    public static final int MENU_STATE_FULL = 1;
    public static final int MENU_STATE_NONE = 0;
    private static final String TAG = "PhonePipMenuController";
    private List<RemoteAction> mAppActions;
    private RemoteAction mCloseAction;
    private final Context mContext;
    private boolean mHasEmbeddedWindowFocus;
    private boolean mIsImeVisible;
    private SurfaceControl mLeash;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private List<RemoteAction> mMediaActions;
    private final PipMediaController mMediaController;
    private int mMenuState;
    private final PipBoundsState mPipBoundsState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private PipMenuView mPipMenuView;
    private final PipUiEventLogger mPipUiEventLogger;
    private final SystemWindows mSystemWindows;
    private final float[] mTmpTransform = new float[9];
    private final ArrayList<Listener> mListeners = new ArrayList<>();
    private PipMediaController.ActionListener mMediaActionListener = new PipMediaController.ActionListener() { // from class: com.android.wm.shell.pip.phone.PhonePipMenuController.1
        @Override // com.android.wm.shell.common.pip.PipMediaController.ActionListener
        public void onMediaActionsChanged(List<RemoteAction> list) {
            PhonePipMenuController.this.mMediaActions = new ArrayList(list);
            PhonePipMenuController.this.updateMenuActions();
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Listener {
        void onPipDismiss();

        void onPipExpand();

        void onPipMenuStateChangeFinish(int i);

        void onPipMenuStateChangeStart(int i, boolean z, Runnable runnable);

        void onPipShowMenu();
    }

    public PhonePipMenuController(Context context, PipBoundsState pipBoundsState, PipMediaController pipMediaController, SystemWindows systemWindows, DisplayController displayController, DisplayInsetsController displayInsetsController, PipDisplayLayoutState pipDisplayLayoutState, PipUiEventLogger pipUiEventLogger, ShellExecutor shellExecutor, Handler handler) {
        this.mContext = context;
        this.mPipBoundsState = pipBoundsState;
        this.mMediaController = pipMediaController;
        this.mSystemWindows = systemWindows;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mPipUiEventLogger = pipUiEventLogger;
        displayInsetsController.addInsetsChangedListener(pipDisplayLayoutState.getDisplayId(), new ImeListener(displayController, pipDisplayLayoutState.getDisplayId()) { // from class: com.android.wm.shell.pip.phone.PhonePipMenuController.2
            @Override // com.android.wm.shell.common.ImeListener
            public void onImeVisibilityChanged(boolean z, int i) {
                PhonePipMenuController.this.mIsImeVisible = z;
            }
        });
    }

    private boolean checkPipMenuState() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null && pipMenuView.getViewRootImpl() != null) {
            return true;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1781819382020650963L, 0L, TAG);
        }
        return false;
    }

    private void detachPipMenuView() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView == null) {
            return;
        }
        this.mSystemWindows.removeView(pipMenuView);
        this.mPipMenuView = null;
    }

    private void fadeOutMenu() {
        boolean zIsMenuVisible = isMenuVisible();
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1487408910745847354L, 12L, TAG, Boolean.valueOf(zIsMenuVisible));
        }
        if (zIsMenuVisible) {
            this.mPipMenuView.fadeOutMenu();
        }
    }

    private static boolean isValidActions(List<?> list) {
        return list != null && list.size() > 0;
    }

    private List<RemoteAction> resolveMenuActions() {
        return isValidActions(this.mAppActions) ? this.mAppActions : this.mMediaActions;
    }

    private void setShellRootAccessibilityWindow() {
        int i = this.mMenuState;
        SystemWindows systemWindows = this.mSystemWindows;
        if (i != 0) {
            systemWindows.setShellRootAccessibilityWindow(0, 1, this.mPipMenuView);
        } else {
            systemWindows.setShellRootAccessibilityWindow(0, 1, null);
        }
    }

    private void showMenuInternal(int i, Rect rect, boolean z, boolean z2, boolean z3) {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6600266708753266595L, 4084L, TAG, Long.valueOf(i), Boolean.valueOf(isMenuVisible()), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (checkPipMenuState()) {
            movePipMenu(null, null, rect, -1.0f);
            updateMenuBounds(rect);
            this.mPipMenuView.showMenu(i, rect, z, z2, z3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMenuActions() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null) {
            pipMenuView.setActions(this.mPipBoundsState.getBounds(), resolveMenuActions(), this.mCloseAction);
        }
    }

    public void addListener(Listener listener) {
        if (this.mListeners.contains(listener)) {
            return;
        }
        this.mListeners.add(listener);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void attach(SurfaceControl surfaceControl) {
        this.mLeash = new SurfaceControl(surfaceControl, TAG);
        attachPipMenuView();
    }

    public void attachPipMenuView() {
        if (this.mPipMenuView != null) {
            detachPipMenuView();
        }
        PipMenuView pipMenuView = new PipMenuView(this.mContext, this, this.mMainExecutor, this.mMainHandler, this.mPipUiEventLogger);
        this.mPipMenuView = pipMenuView;
        pipMenuView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.android.wm.shell.pip.phone.PhonePipMenuController.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                view.getViewRootImpl().addSurfaceChangedCallback(new ViewRootImpl.SurfaceChangedCallback() { // from class: com.android.wm.shell.pip.phone.PhonePipMenuController.3.1
                    public void surfaceCreated(SurfaceControl.Transaction transaction) {
                        SurfaceControl surfaceControl = PhonePipMenuController.this.getSurfaceControl();
                        if (surfaceControl != null) {
                            transaction.reparent(surfaceControl, PhonePipMenuController.this.mLeash);
                            transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
                        }
                    }

                    public void surfaceDestroyed() {
                    }

                    public void surfaceReplaced(SurfaceControl.Transaction transaction) {
                    }
                });
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        });
        this.mSystemWindows.addView(this.mPipMenuView, getPipMenuLayoutParams(this.mContext, PipMenuController.MENU_WINDOW_TITLE, 0, 0), 0, 1);
        setShellRootAccessibilityWindow();
        updateMenuActions();
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void detach() {
        hideMenu();
        detachPipMenuView();
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null) {
            surfaceControl.release();
            this.mLeash = null;
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mMenuState=");
        StringBuilder sbM = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mMenuState, printWriter, strM, "mPipMenuView=");
        sbM.append(this.mPipMenuView);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mListeners=" + this.mListeners.size());
    }

    public void exitSplitScreenAndGoHome() {
    }

    @Nullable
    public Size getEstimatedMinMenuSize() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView == null) {
            return null;
        }
        return pipMenuView.getEstimatedMinMenuSize();
    }

    public SurfaceControl getSurfaceControl() {
        return this.mSystemWindows.getViewSurface(this.mPipMenuView);
    }

    public void handlePointerEvent(MotionEvent motionEvent) {
        if (this.mPipMenuView == null) {
            return;
        }
        boolean zIsTouchEvent = motionEvent.isTouchEvent();
        PipMenuView pipMenuView = this.mPipMenuView;
        if (zIsTouchEvent) {
            pipMenuView.dispatchTouchEvent(motionEvent);
        } else {
            pipMenuView.dispatchGenericMotionEvent(motionEvent);
        }
    }

    public void hideMenu(int i, boolean z) {
        boolean zIsMenuVisible = isMenuVisible();
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6916029569580413988L, 884L, TAG, Long.valueOf(this.mMenuState), Boolean.valueOf(zIsMenuVisible), Long.valueOf(i), Boolean.valueOf(z), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (zIsMenuVisible) {
            this.mPipMenuView.hideMenu(z, i);
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public boolean isMenuVisible() {
        return (this.mPipMenuView == null || this.mMenuState == 0) ? false : true;
    }

    public boolean isMinimized() {
        return false;
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void movePipMenu(@Nullable SurfaceControl surfaceControl, @Nullable SurfaceControl.Transaction transaction, Rect rect, float f) {
        if (rect.isEmpty() || !checkPipMenuState() || surfaceControl == null || transaction == null) {
            return;
        }
        transaction.apply();
    }

    public void onMenuStateChangeFinish(int i) {
        if (i != this.mMenuState) {
            ArrayList<Listener> arrayList = this.mListeners;
            PhonePipMenuController$$ExternalSyntheticLambda1 phonePipMenuController$$ExternalSyntheticLambda1 = new PhonePipMenuController$$ExternalSyntheticLambda1();
            phonePipMenuController$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            arrayList.forEach(phonePipMenuController$$ExternalSyntheticLambda1);
        }
        this.mMenuState = i;
        setShellRootAccessibilityWindow();
    }

    public void onMenuStateChangeStart(int i, boolean z, Runnable runnable) {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4677094395845526453L, 212L, TAG, Long.valueOf(this.mMenuState), Long.valueOf(i), Boolean.valueOf(z), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (i != this.mMenuState) {
            ArrayList<Listener> arrayList = this.mListeners;
            PhonePipMenuController$$ExternalSyntheticLambda0 phonePipMenuController$$ExternalSyntheticLambda0 = new PhonePipMenuController$$ExternalSyntheticLambda0();
            phonePipMenuController$$ExternalSyntheticLambda0.f$0 = i;
            phonePipMenuController$$ExternalSyntheticLambda0.f$1 = z;
            phonePipMenuController$$ExternalSyntheticLambda0.f$2 = runnable;
            VarHandle.storeStoreFence();
            arrayList.forEach(phonePipMenuController$$ExternalSyntheticLambda0);
            PipMediaController pipMediaController = this.mMediaController;
            if (i == 1) {
                pipMediaController.addActionListener(this.mMediaActionListener);
            } else {
                pipMediaController.removeActionListener(this.mMediaActionListener);
            }
            if (!this.mSystemWindows.requestInputFocus(this.mPipMenuView, (this.mIsImeVisible || i == 0) ? false : true) && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1045690845973497430L, 0L, TAG);
            }
            if (this.mPipBoundsState.getFadeOutPipMenu()) {
                this.mPipBoundsState.setFadeOutPipMenu(false);
            }
        }
    }

    public void onPipDismiss() {
        this.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(0));
    }

    public void onPipExpand() {
        this.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(2));
    }

    public void pokeMenu() {
        boolean zIsMenuVisible = isMenuVisible();
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6426659562702778548L, 12L, TAG, Boolean.valueOf(zIsMenuVisible));
        }
        if (zIsMenuVisible) {
            this.mPipMenuView.pokeMenu();
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void resizePipMenu(@Nullable SurfaceControl surfaceControl, @Nullable SurfaceControl.Transaction transaction, Rect rect) {
        if (rect.isEmpty() || !checkPipMenuState() || surfaceControl == null || transaction == null) {
            return;
        }
        transaction.apply();
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void setAppActions(List<RemoteAction> list, RemoteAction remoteAction) {
        this.mAppActions = list;
        this.mCloseAction = remoteAction;
        updateMenuActions();
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void showMenu() {
        this.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(1));
    }

    public void showMenuWithPossibleDelay(int i, Rect rect, boolean z, boolean z2) {
        if (z2) {
            this.mPipBoundsState.setFadeOutPipMenu(true);
            fadeOutMenu();
        }
        showMenuInternal(i, rect, z, z2, z2);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void updateMenuBounds(Rect rect) {
        this.mSystemWindows.updateViewLayout(this.mPipMenuView, getPipMenuLayoutParams(this.mContext, PipMenuController.MENU_WINDOW_TITLE, rect.width(), rect.height()));
    }

    public void showMenu(int i, Rect rect, boolean z, boolean z2) {
        showMenuInternal(i, rect, z, z2, false);
    }

    public void hideMenu() {
        if (isMenuVisible()) {
            this.mPipMenuView.hideMenu();
            if (this.mSystemWindows.requestInputFocus(this.mPipMenuView, false) || !ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                return;
            }
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -34397851697204238L, 0L, TAG);
        }
    }

    public void hideMenu(Runnable runnable, Runnable runnable2) {
        if (isMenuVisible()) {
            if (runnable != null) {
                runnable.run();
            }
            this.mPipMenuView.hideMenu(runnable2);
        }
    }
}
