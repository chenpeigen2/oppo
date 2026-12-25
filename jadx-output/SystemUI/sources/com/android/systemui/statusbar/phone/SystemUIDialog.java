package com.android.systemui.statusbar.phone;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.DialogKt;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SystemUIDialog extends AlertDialog {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final WindowRootViewBlurInteractor mBlurInteractor;
    public final Context mContext;
    public final DialogDelegate mDelegate;
    public final SystemUIDialogManager mDialogManager;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final DismissReceiver mDismissReceiver;
    public final boolean mIsTransient;
    public int mLastConfigurationHeightDp;
    public int mLastConfigurationWidthDp;
    public int mLastHeight;
    public int mLastNightMode;
    public int mLastWidth;
    public final List mOnCreateRunnables;
    public final boolean mRefreshBackgroundOnThemeChange;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.SystemUIDialog$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements DialogDelegate {
        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.dispatchTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
            return super.getHeight(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
            return super.getWidth(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
            super.onCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
            super.onStart(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
            super.onStop(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.onTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class ConfigurationListenerView extends View {
        public SystemUIDialog$$ExternalSyntheticLambda2 mConfigChangedCallback;

        @Override // android.view.View
        public final void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            this.mConfigChangedCallback.accept(configuration);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Delegate extends DialogDelegate {
        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        SystemUIDialog createDialog();

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.dispatchTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default int getHeight(Dialog dialog) {
            return super.getHeight(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default int getWidth(Dialog dialog) {
            return super.getWidth(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onCreate(Dialog dialog, Bundle bundle) {
            super.onCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onStart(Dialog dialog) {
            super.onStart(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onStop(Dialog dialog) {
            super.onStop(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.onTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DismissReceiver extends BroadcastReceiver {
        public final BroadcastDispatcher mBroadcastDispatcher;
        public final Dialog mDialog;
        public final DialogTransitionAnimator mDialogTransitionAnimator;
        public final IntentFilter mIntentFilter;
        public boolean mRegistered;

        public DismissReceiver(Dialog dialog, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator, boolean z) {
            IntentFilter intentFilter = new IntentFilter();
            this.mIntentFilter = intentFilter;
            this.mDialog = dialog;
            this.mBroadcastDispatcher = broadcastDispatcher;
            this.mDialogTransitionAnimator = dialogTransitionAnimator;
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            if (z) {
                intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            this.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
            this.mDialog.dismiss();
        }

        public final void register() {
            this.mBroadcastDispatcher.registerReceiver(this, this.mIntentFilter, null, UserHandle.CURRENT);
            this.mRegistered = true;
        }

        public final void unregister() {
            if (this.mRegistered) {
                this.mBroadcastDispatcher.unregisterReceiver(this);
                this.mRegistered = false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OplusDelegate extends Delegate {
        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        void beforeCreate(COUIAlertDialogBuilder cOUIAlertDialogBuilder);

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        androidx.appcompat.app.AlertDialog createOplusDialog(Runnable runnable);

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.dispatchTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default int getHeight(Dialog dialog) {
            return super.getHeight(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default int getWidth(Dialog dialog) {
            return super.getWidth(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onCreate(Dialog dialog, Bundle bundle) {
            super.onCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onStart(Dialog dialog) {
            super.onStart(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onStop(Dialog dialog) {
            super.onStop(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.onTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        /* bridge */ /* synthetic */ default void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }
    }

    public SystemUIDialog(Context context, int i, boolean z, boolean z2, SystemUIDialogManager systemUIDialogManager, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator, WindowRootViewBlurInteractor windowRootViewBlurInteractor, DialogDelegate dialogDelegate, boolean z3, boolean z4) {
        super(context, i);
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mLastConfigurationWidthDp = -1;
        this.mLastConfigurationHeightDp = -1;
        this.mLastNightMode = -1;
        this.mOnCreateRunnables = new ArrayList();
        this.mContext = context;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mBlurInteractor = windowRootViewBlurInteractor;
        this.mDelegate = dialogDelegate;
        this.mIsTransient = z4;
        applyFlags(this, true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.setTitle(getClass().getSimpleName());
        getWindow().setAttributes(attributes);
        this.mLastNightMode = context.getResources().getConfiguration().uiMode & 48;
        this.mDismissReceiver = z ? new DismissReceiver(this, broadcastDispatcher, dialogTransitionAnimator, z3) : null;
        this.mDialogManager = systemUIDialogManager;
        this.mRefreshBackgroundOnThemeChange = z2;
    }

    public static void applyFlags(Dialog dialog, boolean z) {
        Window window = dialog.getWindow();
        window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        window.addFlags(131072);
        if (z) {
            window.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        }
        window.getAttributes().setFitInsetsTypes(window.getAttributes().getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
    }

    public static int calculateDialogWidthWithInsets(Dialog dialog, int i) {
        View decorView;
        int i2;
        float fApplyDimension = TypedValue.applyDimension(1, i, dialog.getContext().getResources().getDisplayMetrics());
        Window window = dialog.getWindow();
        if (window == null) {
            decorView = null;
        } else {
            decorView = window.getDecorView();
            Objects.requireNonNull(decorView, "DecorView should not be null");
            View viewFindViewByPredicate = decorView.findViewByPredicate(new SystemUIDialog$$ExternalSyntheticLambda4());
            if (viewFindViewByPredicate != null) {
                decorView = viewFindViewByPredicate;
            }
        }
        if (decorView == null) {
            i2 = 0;
        } else {
            Drawable background = decorView.getBackground();
            Insets opticalInsets = background != null ? background.getOpticalInsets() : Insets.NONE;
            i2 = opticalInsets.right + opticalInsets.left;
        }
        return Math.round(fApplyDimension + i2);
    }

    public static int getDefaultDialogHeight() {
        return -2;
    }

    public static int getDefaultDialogWidth(Dialog dialog) throws Resources.NotFoundException {
        View decorView;
        Context context = dialog.getContext();
        int i = 0;
        int i2 = SystemProperties.getInt("persist.systemui.flag_tablet_dialog_width", 0);
        if (i2 == -1) {
            return calculateDialogWidthWithInsets(dialog, 624);
        }
        if (i2 == -2) {
            return calculateDialogWidthWithInsets(dialog, 348);
        }
        if (i2 > 0) {
            return calculateDialogWidthWithInsets(dialog, i2);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.large_dialog_width);
        if (dimensionPixelSize <= 0) {
            return dimensionPixelSize;
        }
        Window window = dialog.getWindow();
        if (window == null) {
            decorView = null;
        } else {
            decorView = window.getDecorView();
            Objects.requireNonNull(decorView, "DecorView should not be null");
            View viewFindViewByPredicate = decorView.findViewByPredicate(new SystemUIDialog$$ExternalSyntheticLambda4());
            if (viewFindViewByPredicate != null) {
                decorView = viewFindViewByPredicate;
            }
        }
        if (decorView != null) {
            Drawable background = decorView.getBackground();
            Insets opticalInsets = background != null ? background.getOpticalInsets() : Insets.NONE;
            i = opticalInsets.left + opticalInsets.right;
        }
        return i + dimensionPixelSize;
    }

    public static void registerDismissListener(Dialog dialog, Runnable runnable) {
        DismissReceiver dismissReceiver = new DismissReceiver(dialog, (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), (DialogTransitionAnimator) Dependency.sDependency.getDependencyInner(DialogTransitionAnimator.class), true);
        SystemUIDialog$$ExternalSyntheticLambda0 systemUIDialog$$ExternalSyntheticLambda0 = new SystemUIDialog$$ExternalSyntheticLambda0();
        systemUIDialog$$ExternalSyntheticLambda0.f$0 = dismissReceiver;
        systemUIDialog$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(systemUIDialog$$ExternalSyntheticLambda0);
        dismissReceiver.register();
    }

    public static void setDialogSize(Dialog dialog) {
        dialog.create();
        dialog.getWindow().setLayout(getDefaultDialogWidth(dialog), getDefaultDialogHeight());
    }

    public static void setShowForAllUsers(Dialog dialog, boolean z) {
        if (z) {
            dialog.getWindow().getAttributes().privateFlags |= 16;
        } else {
            dialog.getWindow().getAttributes().privateFlags &= -17;
        }
    }

    public static void setWindowOnTop(Dialog dialog, boolean z) {
        Window window = dialog.getWindow();
        window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        if (z) {
            window.getAttributes().setFitInsetsTypes(window.getAttributes().getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.mDelegate.beforeDismiss(this);
        super.dismiss();
    }

    public final void dismissWithoutAnimation() {
        this.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mDelegate.dispatchTouchEvent(this, motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public WindowRootViewBlurInteractor getBlurInteractor() {
        return this.mBlurInteractor;
    }

    public int getHeight() {
        return this.mDelegate.getHeight(this);
    }

    public int getWidth() {
        return this.mDelegate.getWidth(this);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        this.mDelegate.beforeCreate(this, bundle);
        super.onCreate(bundle);
        this.mDelegate.onCreate(this, bundle);
        Configuration configuration = getContext().getResources().getConfiguration();
        this.mLastConfigurationWidthDp = configuration.screenWidthDp;
        this.mLastConfigurationHeightDp = configuration.screenHeightDp;
        Window window = getWindow();
        int width = getWidth();
        int height = getHeight();
        if (width != this.mLastWidth || height != this.mLastHeight) {
            this.mLastWidth = width;
            this.mLastHeight = height;
            window.setLayout(width, height);
        }
        for (int i = 0; i < ((ArrayList) this.mOnCreateRunnables).size(); i++) {
            ((Runnable) ((ArrayList) this.mOnCreateRunnables).get(i)).run();
        }
        View decorView = window.getDecorView();
        if (decorView instanceof ViewGroup) {
            Context context = getContext();
            SystemUIDialog$$ExternalSyntheticLambda2 systemUIDialog$$ExternalSyntheticLambda2 = new SystemUIDialog$$ExternalSyntheticLambda2();
            systemUIDialog$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            ConfigurationListenerView configurationListenerView = new ConfigurationListenerView(context);
            configurationListenerView.setWillNotDraw(true);
            configurationListenerView.setVisibility(8);
            configurationListenerView.mConfigChangedCallback = systemUIDialog$$ExternalSyntheticLambda2;
            VarHandle.storeStoreFence();
            ((ViewGroup) decorView).addView(configurationListenerView);
        }
        DialogDelegate dialogDelegate = this.mDelegate;
        SystemUIDialog$$ExternalSyntheticLambda3 systemUIDialog$$ExternalSyntheticLambda3 = new SystemUIDialog$$ExternalSyntheticLambda3();
        systemUIDialog$$ExternalSyntheticLambda3.f$0 = decorView;
        VarHandle.storeStoreFence();
        DialogKt.registerAnimationOnBackInvoked(this, decorView, dialogDelegate.getBackAnimationSpec(systemUIDialog$$ExternalSyntheticLambda3));
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        DismissReceiver dismissReceiver = this.mDismissReceiver;
        if (dismissReceiver != null) {
            dismissReceiver.register();
        }
        if (!this.mIsTransient) {
            this.mDialogManager.setShowing(this, true);
        }
        this.mDelegate.onStart(this);
        start();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        DismissReceiver dismissReceiver = this.mDismissReceiver;
        if (dismissReceiver != null) {
            dismissReceiver.unregister();
        }
        if (!this.mIsTransient) {
            this.mDialogManager.setShowing(this, false);
        }
        this.mDelegate.onStop(this);
        stop();
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mDelegate.onTouchEvent(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.mDelegate.onWindowFocusChanged(this, z);
        if (!z || this.mIsTransient) {
            return;
        }
        this.mDialogManager.setShowing(this, true);
    }

    public final void setButton(int i, int i2, DialogInterface.OnClickListener onClickListener, boolean z) {
        Context context = this.mContext;
        if (z) {
            setButton(i, context.getString(i2), onClickListener);
            return;
        }
        setButton(i, context.getString(i2), (DialogInterface.OnClickListener) null);
        List list = this.mOnCreateRunnables;
        SystemUIDialog$$ExternalSyntheticLambda1 systemUIDialog$$ExternalSyntheticLambda1 = new SystemUIDialog$$ExternalSyntheticLambda1();
        systemUIDialog$$ExternalSyntheticLambda1.f$0 = this;
        systemUIDialog$$ExternalSyntheticLambda1.f$1 = i;
        systemUIDialog$$ExternalSyntheticLambda1.f$2 = onClickListener;
        VarHandle.storeStoreFence();
        list.add(systemUIDialog$$ExternalSyntheticLambda1);
    }

    public void setMessage(int i) {
        setMessage(this.mContext.getString(i));
    }

    public final void setNegativeButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        setButton(-2, i, onClickListener, z);
    }

    public final void setNeutralButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        setButton(-3, i, onClickListener, z);
    }

    public final void setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        setButton(-1, i, onClickListener, true);
    }

    public void start() {
    }

    public void stop() {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Factory {
        public final WindowRootViewBlurInteractor mBlurInteractor;
        public final BroadcastDispatcher mBroadcastDispatcher;
        public final Context mContext;
        public final DialogTransitionAnimator mDialogTransitionAnimator;
        public final SystemUIDialogManager mSystemUIDialogManager;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.SystemUIDialog$Factory$1, reason: invalid class name */
        /* loaded from: classes7.dex */
        public final class AnonymousClass1 implements DialogDelegate {
            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
                super.beforeCreate(dialog, bundle);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
                super.beforeDismiss(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
                return super.dispatchTouchEvent(dialog, motionEvent);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
                return super.getBackAnimationSpec(function0);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
                return super.getHeight(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
                return super.getWidth(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
                super.onConfigurationChanged(dialog, configuration);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
                super.onCreate(dialog, bundle);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
                super.onStart(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
                super.onStop(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
                return super.onTouchEvent(dialog, motionEvent);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
                super.onWindowFocusChanged(dialog, z);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.SystemUIDialog$Factory$2, reason: invalid class name */
        /* loaded from: classes7.dex */
        public final class AnonymousClass2 implements DialogDelegate {
            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
                super.beforeCreate(dialog, bundle);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
                super.beforeDismiss(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
                return super.dispatchTouchEvent(dialog, motionEvent);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
                return super.getBackAnimationSpec(function0);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
                return super.getHeight(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
                return super.getWidth(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
                super.onConfigurationChanged(dialog, configuration);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
                super.onCreate(dialog, bundle);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
                super.onStart(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
                super.onStop(dialog);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
                return super.onTouchEvent(dialog, motionEvent);
            }

            @Override // com.android.systemui.statusbar.phone.DialogDelegate
            public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
                super.onWindowFocusChanged(dialog, z);
            }
        }

        public Factory(Context context, SystemUIDialogManager systemUIDialogManager, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
            this.mContext = context;
            this.mSystemUIDialogManager = systemUIDialogManager;
            this.mBroadcastDispatcher = broadcastDispatcher;
            this.mDialogTransitionAnimator = dialogTransitionAnimator;
            this.mBlurInteractor = windowRootViewBlurInteractor;
        }

        public final SystemUIDialog create(DialogDelegate dialogDelegate, Context context, int i, boolean z, boolean z2) {
            return new SystemUIDialog(context, i, z, false, this.mSystemUIDialogManager, this.mBroadcastDispatcher, this.mDialogTransitionAnimator, this.mBlurInteractor, dialogDelegate, z2, false);
        }

        public final SystemUIDialog create(Context context) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            int i = SystemUIDialog.$r8$clinit;
            return create(anonymousClass2, context, R.style.Theme_SystemUI_Dialog, true, true);
        }

        public final SystemUIDialog create(Context context, Delegate delegate) {
            int i = SystemUIDialog.$r8$clinit;
            return create(delegate, context, R.style.Theme_SystemUI_Dialog, true, true);
        }

        public final SystemUIDialog create() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            Context context = this.mContext;
            int i = SystemUIDialog.$r8$clinit;
            return create(anonymousClass1, context, R.style.Theme_SystemUI_Dialog, true, true);
        }
    }

    public void setShowForAllUsers(boolean z) {
        setShowForAllUsers(this, z);
    }

    @Deprecated
    public SystemUIDialog(Context context) {
        this(context, R.style.Theme_SystemUI_Dialog, true, false, (SystemUIDialogManager) Dependency.sDependency.getDependencyInner(SystemUIDialogManager.class), (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), (DialogTransitionAnimator) Dependency.sDependency.getDependencyInner(DialogTransitionAnimator.class), null, new AnonymousClass1(), true, false);
    }
}
