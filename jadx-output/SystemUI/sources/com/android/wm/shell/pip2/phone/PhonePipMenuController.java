package com.android.wm.shell.pip2.phone;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.util.Size;
import android.util.SparseArray;
import android.view.InsetsState;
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
import com.android.wm.shell.pip2.phone.PipTaskListener;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PhonePipMenuController implements PipMenuController, PipTransitionState.PipTransitionStateChangedListener {
    private static final boolean DEBUG = true;
    public static final int MENU_STATE_FULL = 1;
    public static final int MENU_STATE_NONE = 0;
    private static final String TAG = "PhonePipMenuController";
    private List<RemoteAction> mAppActions;
    private RemoteAction mCloseAction;
    private final Context mContext;

    @NonNull
    private final DisplayController mDisplayController;
    private boolean mIsImeVisible;
    private SurfaceControl mLeash;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private List<RemoteAction> mMediaActions;
    private final PipMediaController mMediaController;
    private int mMenuState;
    private final PipBoundsState mPipBoundsState;

    @NonNull
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private PipMenuView mPipMenuView;
    private final PipTaskListener mPipTaskListener;

    @NonNull
    private final PipTransitionState mPipTransitionState;
    private final PipUiEventLogger mPipUiEventLogger;
    private final SystemWindows mSystemWindows;
    private final ArrayList<Listener> mListeners = new ArrayList<>();
    private final SparseArray<ImeListener> mImeListenersPerDisplay = new SparseArray<>();
    private PipMediaController.ActionListener mMediaActionListener = new PipMediaController.ActionListener() { // from class: com.android.wm.shell.pip2.phone.PhonePipMenuController.1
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

    public PhonePipMenuController(Context context, PipBoundsState pipBoundsState, PipMediaController pipMediaController, SystemWindows systemWindows, PipUiEventLogger pipUiEventLogger, PipTaskListener pipTaskListener, @NonNull PipTransitionState pipTransitionState, @NonNull DisplayController displayController, @NonNull DisplayInsetsController displayInsetsController, @NonNull PipDisplayLayoutState pipDisplayLayoutState, ShellExecutor shellExecutor, Handler handler) {
        this.mContext = context;
        this.mPipBoundsState = pipBoundsState;
        this.mMediaController = pipMediaController;
        this.mSystemWindows = systemWindows;
        this.mPipTaskListener = pipTaskListener;
        this.mPipTransitionState = pipTransitionState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mPipUiEventLogger = pipUiEventLogger;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        PhonePipMenuController$$ExternalSyntheticLambda1 phonePipMenuController$$ExternalSyntheticLambda1 = new PhonePipMenuController$$ExternalSyntheticLambda1();
        phonePipMenuController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.addOnPipComponentChangedListener(phonePipMenuController$$ExternalSyntheticLambda1);
        pipTaskListener.addParamsChangedListener(new PipTaskListener.PipParamsChangedCallback() { // from class: com.android.wm.shell.pip2.phone.PhonePipMenuController.2
            @Override // com.android.wm.shell.pip2.phone.PipTaskListener.PipParamsChangedCallback
            public void onActionsChanged(List<RemoteAction> list, RemoteAction remoteAction) {
                PhonePipMenuController.this.setAppActions(list, remoteAction);
            }
        });
        displayInsetsController.addGlobalInsetsChangedListener(new DisplayInsetsController.OnInsetsChangedListener() { // from class: com.android.wm.shell.pip2.phone.PhonePipMenuController.3
            @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
            public void insetsChanged(final int i, InsetsState insetsState) {
                boolean zContains = PhonePipMenuController.this.mImeListenersPerDisplay.contains(i);
                PhonePipMenuController phonePipMenuController = PhonePipMenuController.this;
                if (zContains) {
                    ((ImeListener) phonePipMenuController.mImeListenersPerDisplay.get(i)).insetsChanged(insetsState);
                    return;
                }
                ImeListener imeListener = new ImeListener(phonePipMenuController.mDisplayController, i) { // from class: com.android.wm.shell.pip2.phone.PhonePipMenuController.3.1
                    @Override // com.android.wm.shell.common.ImeListener
                    public void onImeVisibilityChanged(boolean z, int i2) {
                        if (i == PhonePipMenuController.this.mPipDisplayLayoutState.getDisplayId()) {
                            PhonePipMenuController.this.mIsImeVisible = z;
                        }
                    }
                };
                PhonePipMenuController.this.mImeListenersPerDisplay.put(i, imeListener);
                imeListener.insetsChanged(insetsState);
            }
        });
    }

    private boolean checkPipMenuState() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null && pipMenuView.getViewRootImpl() != null) {
            return true;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7716599426178299392L, 0L, TAG);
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
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5700508528785504810L, 12L, TAG, Boolean.valueOf(zIsMenuVisible));
        }
        if (zIsMenuVisible) {
            this.mPipMenuView.fadeOutMenu();
        }
    }

    private static boolean isValidActions(List<?> list) {
        return list != null && list.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ComponentName componentName, ComponentName componentName2) {
        List<RemoteAction> list = this.mAppActions;
        if (list != null) {
            list.clear();
        }
        this.mCloseAction = null;
    }

    private List<RemoteAction> resolveMenuActions() {
        if ((!PipFlags.isPipUmoExperienceEnabled() || !this.mMediaController.hasActiveMediaSession()) && isValidActions(this.mAppActions)) {
            return this.mAppActions;
        }
        return this.mMediaActions;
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
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4067742316153747374L, 4084L, TAG, Long.valueOf(i), Boolean.valueOf(isMenuVisible()), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), String.valueOf(Debug.getCallers(5, "    ")));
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
        this.mLeash = surfaceControl;
        attachPipMenuView();
    }

    public void attachPipMenuView() {
        if (this.mPipMenuView != null) {
            detachPipMenuView();
        }
        Context currentUiContext = this.mPipDisplayLayoutState.getCurrentUiContext();
        PipMenuView pipMenuView = new PipMenuView(currentUiContext, this, this.mMainExecutor, this.mMainHandler, this.mPipUiEventLogger);
        this.mPipMenuView = pipMenuView;
        pipMenuView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.android.wm.shell.pip2.phone.PhonePipMenuController.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                view.getViewRootImpl().addSurfaceChangedCallback(new ViewRootImpl.SurfaceChangedCallback() { // from class: com.android.wm.shell.pip2.phone.PhonePipMenuController.4.1
                    public void surfaceCreated(SurfaceControl.Transaction transaction) {
                        SurfaceControl surfaceControl = PhonePipMenuController.this.getSurfaceControl();
                        if (surfaceControl != null && PhonePipMenuController.this.mLeash.isValid()) {
                            transaction.reparent(surfaceControl, PhonePipMenuController.this.mLeash);
                            transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
                        }
                        LogUtil.logD(PhonePipMenuController.TAG, "onSurfaceCreated sc=" + surfaceControl + " mLeash=" + PhonePipMenuController.this.mLeash);
                    }

                    public void surfaceDestroyed() {
                        LogUtil.logD(PhonePipMenuController.TAG, "onSurfaceDestroyed");
                    }

                    public void surfaceReplaced(SurfaceControl.Transaction transaction) {
                    }
                });
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                LogUtil.logD(PhonePipMenuController.TAG, "onViewDetachedFromWindow");
            }
        });
        this.mSystemWindows.addView(this.mPipMenuView, getPipMenuLayoutParams(currentUiContext, PipMenuController.MENU_WINDOW_TITLE, 0, 0), this.mPipDisplayLayoutState.getDisplayId(), 1);
        setShellRootAccessibilityWindow();
        updateMenuActions();
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void detach() {
        hideMenu();
        detachPipMenuView();
        this.mLeash = null;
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
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3986693455564294572L, 884L, TAG, Long.valueOf(this.mMenuState), Boolean.valueOf(zIsMenuVisible), Long.valueOf(i), Boolean.valueOf(z), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (zIsMenuVisible) {
            this.mPipMenuView.hideMenu(z, i);
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public boolean isMenuVisible() {
        return (this.mPipMenuView == null || this.mMenuState == 0) ? false : true;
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
            PhonePipMenuController$$ExternalSyntheticLambda2 phonePipMenuController$$ExternalSyntheticLambda2 = new PhonePipMenuController$$ExternalSyntheticLambda2();
            phonePipMenuController$$ExternalSyntheticLambda2.f$0 = i;
            VarHandle.storeStoreFence();
            arrayList.forEach(phonePipMenuController$$ExternalSyntheticLambda2);
        }
        this.mMenuState = i;
        setShellRootAccessibilityWindow();
    }

    public void onMenuStateChangeStart(int i, boolean z, Runnable runnable) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 402360070455836296L, 212L, TAG, Long.valueOf(this.mMenuState), Long.valueOf(i), Boolean.valueOf(z), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (i != this.mMenuState) {
            ArrayList<Listener> arrayList = this.mListeners;
            PhonePipMenuController$$ExternalSyntheticLambda3 phonePipMenuController$$ExternalSyntheticLambda3 = new PhonePipMenuController$$ExternalSyntheticLambda3();
            phonePipMenuController$$ExternalSyntheticLambda3.f$0 = i;
            phonePipMenuController$$ExternalSyntheticLambda3.f$1 = z;
            phonePipMenuController$$ExternalSyntheticLambda3.f$2 = runnable;
            VarHandle.storeStoreFence();
            arrayList.forEach(phonePipMenuController$$ExternalSyntheticLambda3);
            PipMediaController pipMediaController = this.mMediaController;
            if (i == 1) {
                pipMediaController.addActionListener(this.mMediaActionListener);
            } else {
                pipMediaController.removeActionListener(this.mMediaActionListener);
            }
            boolean z2 = this.mIsImeVisible;
            boolean z3 = (z2 || i == 0) ? false : true;
            if (z2 || this.mSystemWindows.requestInputFocus(this.mPipMenuView, z3) || !ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                return;
            }
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6425509040872016507L, 0L, TAG);
        }
    }

    public void onPipDismiss() {
        this.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda0(0));
    }

    public void onPipExpand() {
        this.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda0(2));
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 == 4) {
            attach(this.mPipTransitionState.getPinnedTaskLeash());
            return;
        }
        if (i2 == 5) {
            hideMenu();
            return;
        }
        if (i2 == 6) {
            hideMenu();
        } else if (i2 == 7) {
            hideMenu();
        } else {
            if (i2 != 9) {
                return;
            }
            detach();
        }
    }

    public void pokeMenu() {
        boolean zIsMenuVisible = isMenuVisible();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4277626239815895396L, 12L, TAG, Boolean.valueOf(zIsMenuVisible));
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
        this.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda0(1));
    }

    public void showMenuWithPossibleDelay(int i, Rect rect, boolean z, boolean z2) {
        if (z2) {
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
