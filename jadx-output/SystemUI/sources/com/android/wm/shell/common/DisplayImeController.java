package com.android.wm.shell.common;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.ComponentName;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.EventLog;
import android.util.Slog;
import android.util.SparseArray;
import android.view.IWindowManager;
import android.view.InsetsSource;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.ImeTracker;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DisplayImeController implements DisplayController.OnDisplaysChangedListener {
    public static final int ANIMATION_DURATION_HIDE_MS = 340;
    public static final int ANIMATION_DURATION_SHOW_MS = 275;
    private static final int DIRECTION_HIDE = 2;
    private static final int DIRECTION_NONE = 0;
    private static final int DIRECTION_SHOW = 1;
    private static final int FLOATING_IME_BOTTOM_INSET = -80;
    private static final String TAG = "DisplayImeController";
    private final DisplayController mDisplayController;
    private final DisplayInsetsController mDisplayInsetsController;
    protected final Executor mMainExecutor;
    private final TransactionPool mTransactionPool;
    protected final IWindowManager mWmService;
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final Interpolator INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    private final SparseArray<PerDisplay> mImePerDisplay = new SparseArray<>();
    private final ArrayList<ImePositionProcessor> mPositionProcessors = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ImePositionProcessor {
        public static final int IME_ANIMATION_DEFAULT = 0;
        public static final int IME_ANIMATION_NO_ALPHA = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public @interface ImeAnimationFlags {
        }

        default void onImeControlTargetChanged(int i, boolean z) {
        }

        default void onImeEndPositioning(int i, boolean z, SurfaceControl.Transaction transaction) {
        }

        default void onImePositionChanged(int i, int i2, SurfaceControl.Transaction transaction) {
        }

        default void onImeRequested(int i, boolean z) {
        }

        @ImeAnimationFlags
        default int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2, SurfaceControl.Transaction transaction) {
            return 0;
        }

        default void onImeVisibilityChanged(int i, boolean z) {
        }
    }

    public DisplayImeController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, DisplayInsetsController displayInsetsController, TransactionPool transactionPool, Executor executor) {
        this.mWmService = iWindowManager;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mMainExecutor = executor;
        this.mTransactionPool = transactionPool;
        DisplayImeController$$ExternalSyntheticLambda0 displayImeController$$ExternalSyntheticLambda0 = new DisplayImeController$$ExternalSyntheticLambda0();
        displayImeController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayImeController$$ExternalSyntheticLambda0, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchEndPositioning(int i, boolean z, SurfaceControl.Transaction transaction) {
        synchronized (this.mPositionProcessors) {
            try {
                ArrayList<ImePositionProcessor> arrayList = this.mPositionProcessors;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    ImePositionProcessor imePositionProcessor = arrayList.get(i2);
                    i2++;
                    imePositionProcessor.onImeEndPositioning(i, z, transaction);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchImeControlTargetChanged(int i, boolean z) {
        synchronized (this.mPositionProcessors) {
            try {
                ArrayList<ImePositionProcessor> arrayList = this.mPositionProcessors;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    ImePositionProcessor imePositionProcessor = arrayList.get(i2);
                    i2++;
                    imePositionProcessor.onImeControlTargetChanged(i, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchImeRequested(int i, boolean z) {
        synchronized (this.mPositionProcessors) {
            try {
                ArrayList<ImePositionProcessor> arrayList = this.mPositionProcessors;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    ImePositionProcessor imePositionProcessor = arrayList.get(i2);
                    i2++;
                    imePositionProcessor.onImeRequested(i, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchPositionChanged(int i, int i2, SurfaceControl.Transaction transaction) {
        synchronized (this.mPositionProcessors) {
            try {
                ArrayList<ImePositionProcessor> arrayList = this.mPositionProcessors;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ImePositionProcessor imePositionProcessor = arrayList.get(i3);
                    i3++;
                    imePositionProcessor.onImePositionChanged(i, i2, transaction);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ImePositionProcessor.ImeAnimationFlags
    public int dispatchStartPositioning(int i, int i2, int i3, boolean z, boolean z2, SurfaceControl.Transaction transaction) {
        int iOnImeStartPositioning;
        synchronized (this.mPositionProcessors) {
            try {
                ArrayList<ImePositionProcessor> arrayList = this.mPositionProcessors;
                int size = arrayList.size();
                iOnImeStartPositioning = 0;
                int i4 = 0;
                while (i4 < size) {
                    ImePositionProcessor imePositionProcessor = arrayList.get(i4);
                    i4++;
                    iOnImeStartPositioning |= imePositionProcessor.onImeStartPositioning(i, i2, i3, z, z2, transaction);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iOnImeStartPositioning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchVisibilityChanged(int i, boolean z) {
        synchronized (this.mPositionProcessors) {
            try {
                ArrayList<ImePositionProcessor> arrayList = this.mPositionProcessors;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    ImePositionProcessor imePositionProcessor = arrayList.get(i2);
                    i2++;
                    imePositionProcessor.onImeVisibilityChanged(i, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean haveSameLeash(InsetsSourceControl insetsSourceControl, InsetsSourceControl insetsSourceControl2) {
        if (insetsSourceControl == insetsSourceControl2) {
            return true;
        }
        if (insetsSourceControl != null && insetsSourceControl2 != null) {
            if (insetsSourceControl.getLeash() == insetsSourceControl2.getLeash()) {
                return true;
            }
            if (insetsSourceControl.getLeash() != null && insetsSourceControl2.getLeash() != null) {
                return insetsSourceControl.getLeash().isSameSurface(insetsSourceControl2.getLeash());
            }
        }
        return false;
    }

    private boolean isImeShowing(int i) {
        InsetsSource insetsSourcePeekSource;
        PerDisplay perDisplay = this.mImePerDisplay.get(i);
        return (perDisplay == null || (insetsSourcePeekSource = perDisplay.mInsetsState.peekSource(InsetsSource.ID_IME)) == null || perDisplay.mImeSourceControl == null || !insetsSourcePeekSource.isVisible()) ? false : true;
    }

    public void addPositionProcessor(ImePositionProcessor imePositionProcessor) {
        synchronized (this.mPositionProcessors) {
            try {
                if (this.mPositionProcessors.contains(imePositionProcessor)) {
                    return;
                }
                this.mPositionProcessors.add(imePositionProcessor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void hideImeForBubblesWhenLocked(int i) {
        PerDisplay perDisplay = this.mImePerDisplay.get(i);
        if (perDisplay.getImeSourceControl() != null) {
            perDisplay.setImeInputTargetRequestedVisibility(false, ImeTracker.forLogging().onStart(2, 8, 60, false, -10000, i));
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        PerDisplay perDisplay = new PerDisplay(i, this.mDisplayController.getDisplayLayout(i).rotation());
        perDisplay.register();
        this.mImePerDisplay.put(i, perDisplay);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        PerDisplay perDisplay = this.mImePerDisplay.get(i);
        if (perDisplay == null || this.mDisplayController.getDisplayLayout(i).rotation() == perDisplay.mRotation || !isImeShowing(i)) {
            return;
        }
        perDisplay.startAnimation(true, false, 47);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        PerDisplay perDisplay = this.mImePerDisplay.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.unregister();
        this.mImePerDisplay.remove(i);
    }

    public void onInit() {
        this.mDisplayController.addDisplayWindowListener(this);
    }

    public void removePositionProcessor(ImePositionProcessor imePositionProcessor) {
        synchronized (this.mPositionProcessors) {
            this.mPositionProcessors.remove(imePositionProcessor);
        }
    }

    public void setImeInsetsUpdatesPaused(int i, boolean z) {
        PerDisplay perDisplay = this.mImePerDisplay.get(i);
        if (perDisplay != null) {
            perDisplay.setImeInsetsUpdatesPaused(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public class PerDisplay implements DisplayInsetsController.OnInsetsChangedListener {
        boolean mAnimateAlpha;
        ValueAnimator mAnimation;
        int mAnimationDirection;
        InsetsSourceControl[] mCachedActiveControls;
        InsetsState mCachedInsetsState;
        final int mDisplayId;
        final Rect mImeFrame;
        boolean mImeInsetsUpdatesPaused;
        boolean mImeRequestedVisible;
        boolean mImeShowing;
        InsetsSourceControl mImeSourceControl;
        final InsetsState mInsetsState = new InsetsState();
        int mRotation;

        public PerDisplay(int i, int i2) {
            this.mImeRequestedVisible = (WindowInsets.Type.defaultVisible() & WindowInsets.Type.ime()) != 0;
            this.mImeSourceControl = null;
            this.mAnimationDirection = 0;
            this.mAnimation = null;
            this.mRotation = 0;
            this.mImeShowing = false;
            this.mImeFrame = new Rect();
            this.mAnimateAlpha = true;
            this.mImeInsetsUpdatesPaused = false;
            this.mCachedInsetsState = null;
            this.mCachedActiveControls = null;
            this.mDisplayId = i;
            this.mRotation = i2;
        }

        private void applyVisibilityToLeash(InsetsSourceControl insetsSourceControl) {
            SurfaceControl leash = insetsSourceControl.getLeash();
            if (leash != null) {
                SurfaceControl.Transaction transactionAcquire = DisplayImeController.this.mTransactionPool.acquire();
                if (this.mImeShowing) {
                    transactionAcquire.show(leash);
                } else {
                    transactionAcquire.hide(leash);
                }
                transactionAcquire.apply();
                DisplayImeController.this.mTransactionPool.release(transactionAcquire);
            }
        }

        private boolean calcIsFloating(InsetsSource insetsSource) {
            Rect frame = insetsSource.getFrame();
            return frame.height() == 0 || frame.height() <= DisplayImeController.this.mDisplayController.getDisplayLayout(this.mDisplayId).navBarFrameHeight();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int imeTop(float f, float f2) {
            return this.mImeFrame.top + ((int) (f - f2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startAnimation$0(SurfaceControl surfaceControl, boolean z, ValueAnimator valueAnimator) {
            SurfaceControl.Transaction transactionAcquire = DisplayImeController.this.mTransactionPool.acquire();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = this.mImeSourceControl.getSurfacePosition().x;
            float f = this.mImeSourceControl.getSurfacePosition().y;
            float fHeight = (int) (((1.0f - fFloatValue) * this.mImeFrame.height()) + f);
            transactionAcquire.setPosition(surfaceControl, i, fHeight);
            if (!this.mAnimateAlpha && !z) {
                fFloatValue = 1.0f;
            }
            transactionAcquire.setAlpha(surfaceControl, fFloatValue);
            DisplayImeController.this.dispatchPositionChanged(this.mDisplayId, imeTop(fHeight, f), transactionAcquire);
            transactionAcquire.apply();
            DisplayImeController.this.mTransactionPool.release(transactionAcquire);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnimating(boolean z, @Nullable ImeTracker.Token token) {
            try {
                DisplayImeController.this.mWmService.updateDisplayWindowAnimatingTypes(this.mDisplayId, z ? WindowInsets.Type.ime() : 0, token);
            } catch (RemoteException unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVisibleDirectly(boolean z, @Nullable ImeTracker.Token token) {
            this.mInsetsState.setSourceVisible(InsetsSource.ID_IME, z);
            try {
                DisplayImeController.this.mWmService.updateDisplayWindowRequestedVisibleTypes(this.mDisplayId, z ? WindowInsets.Type.ime() : 0, WindowInsets.Type.ime(), token);
            } catch (RemoteException unused) {
            }
        }

        private void startAnimation(boolean z, boolean z2, @NonNull ImeTracker.Token token) {
            boolean z3;
            float fFloatValue;
            InsetsSourceControl insetsSourceControl = this.mImeSourceControl;
            if (insetsSourceControl == null || insetsSourceControl.getLeash() == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -4371721565661021157L, 0L, null);
                    return;
                }
                return;
            }
            if (!this.mImeRequestedVisible && z) {
                Slog.e(DisplayImeController.TAG, "IME was not requested visible, not starting the show animation.");
                return;
            }
            InsetsSource insetsSourcePeekSource = this.mInsetsState.peekSource(InsetsSource.ID_IME);
            if (insetsSourcePeekSource == null) {
                ImeTracker.forLogging().onFailed(token, 26);
                return;
            }
            Rect frame = insetsSourcePeekSource.getFrame();
            boolean z4 = calcIsFloating(insetsSourcePeekSource) && z;
            if (z4) {
                this.mImeFrame.set(frame);
                this.mImeFrame.bottom -= (int) (DisplayImeController.this.mDisplayController.getDisplayLayout(this.mDisplayId).density() * (-80.0f));
            } else if (frame.height() != 0) {
                this.mImeFrame.set(frame);
            }
            int i = this.mAnimationDirection;
            String str = i == 1 ? "SHOW" : i == 2 ? "HIDE" : "NONE";
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -6149940445186345667L, 3L, Boolean.valueOf(z), str);
            }
            if ((!z2 && this.mAnimationDirection == 1 && z) || (this.mAnimationDirection == 2 && !z)) {
                ImeTracker.forLogging().onCancelled(token, 26);
                return;
            }
            ValueAnimator valueAnimator = this.mAnimation;
            if (valueAnimator != null) {
                if (valueAnimator.isRunning()) {
                    fFloatValue = (this.mAnimationDirection != 1 || z) ? ((Float) this.mAnimation.getAnimatedValue()).floatValue() : 1.0f - ((Float) this.mAnimation.getAnimatedValue()).floatValue();
                    z3 = true;
                } else {
                    z3 = false;
                    fFloatValue = 0.0f;
                }
                this.mAnimation.cancel();
            } else {
                z3 = false;
                fFloatValue = 0.0f;
            }
            InsetsSourceControl insetsSourceControl2 = new InsetsSourceControl(this.mImeSourceControl);
            SurfaceControl leash = insetsSourceControl2.getLeash();
            float f = insetsSourceControl2.getSurfacePosition().y;
            float f2 = insetsSourceControl2.getSurfacePosition().x;
            float fHeight = this.mImeFrame.height() + f;
            float f3 = z ? fHeight : f;
            float f4 = z ? f : fHeight;
            if (this.mAnimationDirection == 0 && this.mImeShowing && z) {
                fFloatValue = 1.0f;
                z3 = true;
            }
            boolean z5 = fFloatValue == 1.0f;
            this.mAnimationDirection = z ? 1 : 2;
            updateImeVisibility(z);
            ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
            this.mAnimation = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(z ? 275L : 340L);
            ValueAnimator valueAnimator2 = this.mAnimation;
            if (z3) {
                valueAnimator2.setCurrentFraction(fFloatValue);
            } else {
                valueAnimator2.setCurrentFraction(0.0f);
            }
            ValueAnimator valueAnimator3 = this.mAnimation;
            DisplayImeController$PerDisplay$$ExternalSyntheticLambda1 displayImeController$PerDisplay$$ExternalSyntheticLambda1 = new DisplayImeController$PerDisplay$$ExternalSyntheticLambda1();
            displayImeController$PerDisplay$$ExternalSyntheticLambda1.f$0 = this;
            displayImeController$PerDisplay$$ExternalSyntheticLambda1.f$1 = leash;
            displayImeController$PerDisplay$$ExternalSyntheticLambda1.f$2 = z4;
            VarHandle.storeStoreFence();
            valueAnimator3.addUpdateListener(displayImeController$PerDisplay$$ExternalSyntheticLambda1);
            this.mAnimation.setInterpolator(DisplayImeController.INTERPOLATOR);
            ImeTracker.forLogging().onProgress(token, 26);
            this.mAnimation.addListener(new AnimatorListenerAdapter(token, z5, leash, f2, f3, fHeight, f, f, z4, f4, insetsSourceControl2, z) { // from class: com.android.wm.shell.common.DisplayImeController.PerDisplay.1
                private boolean mCancelled = false;

                @NonNull
                private final ImeTracker.Token mStatsToken;
                final /* synthetic */ InsetsSourceControl val$animatingControl;
                final /* synthetic */ SurfaceControl val$animatingLeash;
                final /* synthetic */ float val$defaultY;
                final /* synthetic */ float val$endY;
                final /* synthetic */ float val$hiddenY;
                final /* synthetic */ float val$initialX;
                final /* synthetic */ boolean val$isFloating;
                final /* synthetic */ boolean val$seekToEnd;
                final /* synthetic */ boolean val$show;
                final /* synthetic */ float val$shownY;
                final /* synthetic */ float val$startY;
                final /* synthetic */ ImeTracker.Token val$statsToken;

                {
                    this.val$statsToken = token;
                    this.val$seekToEnd = z5;
                    this.val$animatingLeash = leash;
                    this.val$initialX = f2;
                    this.val$startY = f3;
                    this.val$hiddenY = fHeight;
                    this.val$defaultY = f;
                    this.val$shownY = f;
                    this.val$isFloating = z4;
                    this.val$endY = f4;
                    this.val$animatingControl = insetsSourceControl2;
                    this.val$show = z;
                    this.mStatsToken = token;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.mCancelled = true;
                    if (ImeTracker.DEBUG_IME_VISIBILITY) {
                        ImeTracker.Token token2 = this.mStatsToken;
                        EventLog.writeEvent(32011, token2 != null ? token2.getTag() : "TOKEN_NONE", Integer.valueOf(PerDisplay.this.mDisplayId), Objects.toString(this.val$animatingControl.getInsetsHint()));
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -8871637275878543141L, 3L, Boolean.valueOf(this.mCancelled));
                    }
                    SurfaceControl.Transaction transactionAcquire = DisplayImeController.this.mTransactionPool.acquire();
                    if (!this.mCancelled) {
                        transactionAcquire.setPosition(this.val$animatingLeash, PerDisplay.this.mImeSourceControl.getSurfacePosition().x, PerDisplay.this.mImeSourceControl.getSurfacePosition().y + (this.val$show ? 0 : PerDisplay.this.mImeFrame.height()));
                        transactionAcquire.setAlpha(this.val$animatingLeash, 1.0f);
                    }
                    PerDisplay perDisplay = PerDisplay.this;
                    perDisplay.setAnimating(false, perDisplay.mAnimationDirection == 2 ? this.val$statsToken : null);
                    int i2 = PerDisplay.this.mAnimationDirection;
                    if (i2 == 2 && !this.mCancelled) {
                        ImeTracker.forLogging().onProgress(this.mStatsToken, 27);
                        transactionAcquire.hide(this.val$animatingLeash);
                        PerDisplay.this.setVisibleDirectly(false, null);
                    } else if (i2 == 1 && !this.mCancelled) {
                        ImeTracker.forLogging().onShown(this.mStatsToken);
                    } else if (this.mCancelled) {
                        ImeTracker.forLogging().onCancelled(this.mStatsToken, 27);
                    }
                    PerDisplay perDisplay2 = PerDisplay.this;
                    DisplayImeController.this.dispatchEndPositioning(perDisplay2.mDisplayId, this.mCancelled, transactionAcquire);
                    if (ImeTracker.DEBUG_IME_VISIBILITY) {
                        ImeTracker.Token token2 = this.mStatsToken;
                        EventLog.writeEvent(32010, token2 != null ? token2.getTag() : "TOKEN_NONE", Integer.valueOf(PerDisplay.this.mDisplayId), Integer.valueOf(PerDisplay.this.mAnimationDirection), Float.valueOf(this.val$endY), Objects.toString(this.val$animatingLeash), Objects.toString(this.val$animatingControl.getInsetsHint()), Objects.toString(this.val$animatingControl.getSurfacePosition()), Objects.toString(PerDisplay.this.mImeFrame));
                    }
                    transactionAcquire.apply();
                    DisplayImeController.this.mTransactionPool.release(transactionAcquire);
                    PerDisplay perDisplay3 = PerDisplay.this;
                    perDisplay3.mAnimationDirection = 0;
                    perDisplay3.mAnimation = null;
                    this.val$animatingControl.release(new DisplayImeController$PerDisplay$$ExternalSyntheticLambda0());
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    Float f5 = (Float) ((ValueAnimator) animator).getAnimatedValue();
                    float fFloatValue2 = f5.floatValue();
                    SurfaceControl.Transaction transactionAcquire = DisplayImeController.this.mTransactionPool.acquire();
                    if (!this.val$seekToEnd) {
                        transactionAcquire.setPosition(this.val$animatingLeash, this.val$initialX, this.val$startY);
                    }
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                        PerDisplay perDisplay = PerDisplay.this;
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 4345350589903811190L, 213L, Long.valueOf(perDisplay.mDisplayId), Long.valueOf(perDisplay.imeTop(this.val$hiddenY, this.val$defaultY)), Long.valueOf(PerDisplay.this.imeTop(this.val$shownY, this.val$defaultY)), Boolean.valueOf(PerDisplay.this.mAnimationDirection == 1));
                    }
                    PerDisplay.this.setAnimating(true, null);
                    PerDisplay perDisplay2 = PerDisplay.this;
                    int iDispatchStartPositioning = DisplayImeController.this.dispatchStartPositioning(perDisplay2.mDisplayId, perDisplay2.imeTop(this.val$hiddenY, this.val$defaultY), PerDisplay.this.imeTop(this.val$shownY, this.val$defaultY), PerDisplay.this.mAnimationDirection == 1, this.val$isFloating, transactionAcquire);
                    PerDisplay perDisplay3 = PerDisplay.this;
                    boolean z6 = (iDispatchStartPositioning & 1) == 0;
                    perDisplay3.mAnimateAlpha = z6;
                    if (!z6 && !this.val$isFloating) {
                        fFloatValue2 = 1.0f;
                    }
                    transactionAcquire.setAlpha(this.val$animatingLeash, fFloatValue2);
                    if (PerDisplay.this.mAnimationDirection == 1) {
                        ImeTracker.forLogging().onProgress(this.mStatsToken, 27);
                        transactionAcquire.show(this.val$animatingLeash);
                    }
                    if (ImeTracker.DEBUG_IME_VISIBILITY) {
                        ImeTracker.Token token2 = this.mStatsToken;
                        EventLog.writeEvent(32009, token2 != null ? token2.getTag() : "TOKEN_NONE", Integer.valueOf(PerDisplay.this.mDisplayId), Integer.valueOf(PerDisplay.this.mAnimationDirection), Float.valueOf(fFloatValue2), f5, Float.valueOf(this.val$endY), Objects.toString(this.val$animatingLeash), Objects.toString(this.val$animatingControl.getInsetsHint()), Objects.toString(this.val$animatingControl.getSurfacePosition()), Objects.toString(PerDisplay.this.mImeFrame));
                    }
                    transactionAcquire.apply();
                    DisplayImeController.this.mTransactionPool.release(transactionAcquire);
                }
            });
            this.mAnimation.start();
        }

        private void updateImeVisibility(boolean z) {
            if (this.mImeShowing != z) {
                this.mImeShowing = z;
                DisplayImeController.this.dispatchVisibilityChanged(this.mDisplayId, z);
            }
        }

        public InsetsSourceControl getImeSourceControl() {
            return this.mImeSourceControl;
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void hideInsets(int i, @Nullable ImeTracker.Token token) {
            if ((i & WindowInsets.Type.ime()) == 0) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 5757341477325586039L, 0L, String.valueOf(token));
            }
            startAnimation(false, false, token);
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(InsetsState insetsState) {
            if (this.mImeInsetsUpdatesPaused) {
                this.mCachedInsetsState = new InsetsState(insetsState, true);
                return;
            }
            if (this.mInsetsState.equals(insetsState)) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 878148114213320015L, 0L, String.valueOf(insetsState));
            }
            int i = InsetsSource.ID_IME;
            InsetsSource insetsSourcePeekSource = insetsState.peekSource(i);
            Rect frame = insetsSourcePeekSource != null ? insetsSourcePeekSource.getFrame() : null;
            boolean z = insetsSourcePeekSource != null && insetsSourcePeekSource.isVisible();
            InsetsSource insetsSourcePeekSource2 = this.mInsetsState.peekSource(i);
            Rect frame2 = insetsSourcePeekSource2 != null ? insetsSourcePeekSource2.getFrame() : null;
            this.mInsetsState.set(insetsState, true);
            if (this.mImeShowing && !Objects.equals(frame2, frame) && z) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 3223343917100055317L, 0L, null);
                }
                startAnimation(this.mImeShowing, true, 48);
            }
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
            InsetsSourceControl insetsSourceControl;
            boolean z;
            InsetsSourceControl insetsSourceControl2;
            ValueAnimator valueAnimator;
            if (this.mImeInsetsUpdatesPaused) {
                this.mCachedInsetsState = new InsetsState(insetsState, true);
                this.mCachedActiveControls = insetsSourceControlArr;
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, 170001075863763289L, 0L, String.valueOf(insetsState), String.valueOf(insetsSourceControlArr != null ? TextUtils.join(", ", insetsSourceControlArr) : "null"));
            }
            insetsChanged(insetsState);
            boolean z2 = false;
            if (insetsSourceControlArr != null) {
                insetsSourceControl = null;
                for (InsetsSourceControl insetsSourceControl3 : insetsSourceControlArr) {
                    if (insetsSourceControl3 != null && insetsSourceControl3.getType() == WindowInsets.Type.ime()) {
                        insetsSourceControl = insetsSourceControl3;
                    }
                }
            } else {
                insetsSourceControl = null;
            }
            boolean z3 = this.mImeSourceControl != null;
            boolean z4 = insetsSourceControl != null;
            if (z3 != z4) {
                DisplayImeController.this.dispatchImeControlTargetChanged(this.mDisplayId, z4);
            }
            boolean z5 = z3 && this.mImeSourceControl.getLeash() != null;
            boolean z6 = z4 && insetsSourceControl.getLeash() != null;
            if (z6) {
                boolean zEquals = insetsSourceControl.getSurfacePosition().equals(z3 ? this.mImeSourceControl.getSurfacePosition() : null);
                z = !zEquals;
                if (this.mAnimation != null) {
                    if (!zEquals) {
                        z2 = true;
                    }
                } else if (!DisplayImeController.haveSameLeash(this.mImeSourceControl, insetsSourceControl)) {
                    updateImeVisibility(insetsSourceControl.isInitiallyVisible());
                    applyVisibilityToLeash(insetsSourceControl);
                    z2 = true;
                }
            } else {
                if (this.mImeShowing && this.mAnimation == null) {
                    updateImeVisibility(false);
                }
                z = false;
            }
            if (z3 && (insetsSourceControl2 = this.mImeSourceControl) != insetsSourceControl) {
                insetsSourceControl2.release(new DisplayImeController$PerDisplay$$ExternalSyntheticLambda0());
                if (!z6 && (valueAnimator = this.mAnimation) != null) {
                    valueAnimator.cancel();
                }
            }
            this.mImeSourceControl = insetsSourceControl;
            if (this.mAnimationDirection == 0 && this.mImeRequestedVisible && !z5 && z6) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[2]) {
                    ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -5960742035877448497L, 0L, null);
                }
                z2 = true;
            }
            if (z2) {
                startAnimation(this.mImeRequestedVisible, true);
                return;
            }
            if (z) {
                SurfaceControl.Transaction transactionAcquire = DisplayImeController.this.mTransactionPool.acquire();
                Point surfacePosition = this.mImeSourceControl.getSurfacePosition();
                transactionAcquire.setPosition(this.mImeSourceControl.getLeash(), surfacePosition.x, surfacePosition.y);
                transactionAcquire.apply();
                DisplayImeController.this.mTransactionPool.release(transactionAcquire);
            }
        }

        public void register() {
            DisplayImeController.this.mDisplayInsetsController.addInsetsChangedListener(this.mDisplayId, this);
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void setImeInputTargetRequestedVisibility(boolean z, @NonNull ImeTracker.Token token) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -8413051489790380764L, 3L, Boolean.valueOf(z), String.valueOf(token));
            }
            ImeTracker.forLogging().onProgress(token, 68);
            this.mImeRequestedVisible = z;
            DisplayImeController.this.dispatchImeRequested(this.mDisplayId, z);
            if (z || this.mImeShowing) {
                startAnimation(this.mImeRequestedVisible, false, token);
            }
            setVisibleDirectly(this.mImeRequestedVisible, token);
        }

        public void setImeInsetsUpdatesPaused(boolean z) {
            this.mImeInsetsUpdatesPaused = z;
            if (z) {
                return;
            }
            InsetsState insetsState = this.mCachedInsetsState;
            if (insetsState != null) {
                insetsChanged(insetsState);
                this.mCachedInsetsState = null;
            }
            InsetsSourceControl[] insetsSourceControlArr = this.mCachedActiveControls;
            if (insetsSourceControlArr != null) {
                insetsControlChanged(this.mInsetsState, insetsSourceControlArr);
                this.mCachedActiveControls = null;
            }
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void showInsets(int i, @Nullable ImeTracker.Token token) {
            if ((i & WindowInsets.Type.ime()) == 0) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_IME_CONTROLLER_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER, -1699661870381516017L, 0L, String.valueOf(token));
            }
            startAnimation(true, false, token);
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void topFocusedWindowChanged(ComponentName componentName, int i) {
        }

        public void unregister() {
            DisplayImeController.this.mDisplayInsetsController.removeInsetsChangedListener(this.mDisplayId, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startAnimation(boolean z, boolean z2, int i) {
            InsetsSourceControl insetsSourceControl;
            ImeTracker.Token tokenOnStart;
            if (this.mInsetsState.peekSource(InsetsSource.ID_IME) == null || (insetsSourceControl = this.mImeSourceControl) == null) {
                return;
            }
            if (insetsSourceControl.getImeStatsToken() != null) {
                tokenOnStart = this.mImeSourceControl.getImeStatsToken();
            } else {
                tokenOnStart = ImeTracker.forLogging().onStart(z ? 1 : 2, 8, i, false, -10000, this.mDisplayId);
            }
            startAnimation(z, z2, tokenOnStart);
        }

        private void startAnimation(boolean z, boolean z2) {
            InsetsSourceControl insetsSourceControl;
            if (this.mInsetsState.peekSource(InsetsSource.ID_IME) == null || (insetsSourceControl = this.mImeSourceControl) == null) {
                return;
            }
            startAnimation(z, z2, insetsSourceControl.getImeStatsToken());
        }
    }
}
