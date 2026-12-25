package com.oplus.systemui.volume;

import android.app.ActivityManager;
import android.app.StatusBarManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.anim.SingleAppVolumeButtonAnimationController;
import com.oplus.systemui.volume.repository.SingleAppVolumeButtonConfigRepository;
import com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository;
import com.oplus.systemui.volume.touch.SingleAppVolumeButtonTouchHandler;
import com.oplus.systemui.volume.utils.MultiVolumeKeyStateListener;
import com.oplus.systemui.volume.utils.ScreenUtils;
import com.oplus.systemui.volume.view.SingleAppVolumeButtonContainer;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSingleAppVolumeButtonViewController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SingleAppVolumeButtonVC";
    private SingleAppVolumeButtonAnimationController animationController;
    private ImageButton buttonView;
    private SingleAppVolumeButtonCallback callback;
    private final SingleAppVolumeButtonConfigRepository config;
    private SingleAppVolumeButtonContainer containerView;
    private final Context context;
    private SingleAppVolumeButtonInfoRepository.Edge currentEdge;
    public Rect draggableBounds;
    private final SingleAppVolumeButtonInfoRepository infoRepository;
    public boolean isInitialized;
    public boolean isVisible;
    public int screenWidth;
    private final Lazy statusBarManager$delegate;
    public Rect stickableBounds;
    private SingleAppVolumeButtonTouchHandler touchHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SingleAppVolumeButtonCallback {
    }

    public static Unit $r8$lambda$8lhrL_QuKpH8he6bKK9EDTZvKQQ(OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController) {
        SingleAppVolumeButtonCallback singleAppVolumeButtonCallback = oplusSingleAppVolumeButtonViewController.callback;
        if (singleAppVolumeButtonCallback != null) {
            ((OplusVolumeDialogImpl.AnonymousClass2) singleAppVolumeButtonCallback).this$0.rescheduleTimeoutH();
        }
        return Unit.INSTANCE;
    }

    public static StatusBarManager $r8$lambda$C9AjzqSJWZrKyctfsJjxyrkwj8Y(OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController) {
        return (StatusBarManager) oplusSingleAppVolumeButtonViewController.context.getSystemService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR);
    }

    public static Unit $r8$lambda$lk58g7dlyhsdvI37NX4GgVMUqnE(OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController, float f, float f2) {
        oplusSingleAppVolumeButtonViewController.updateCurrentEdge();
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = oplusSingleAppVolumeButtonViewController.containerView;
        if (singleAppVolumeButtonContainer != null) {
            singleAppVolumeButtonContainer.notifyPositionChanged(oplusSingleAppVolumeButtonViewController.currentEdge, f, f2);
        }
        SingleAppVolumeButtonCallback singleAppVolumeButtonCallback = oplusSingleAppVolumeButtonViewController.callback;
        if (singleAppVolumeButtonCallback != null) {
            ((OplusVolumeDialogImpl.AnonymousClass2) singleAppVolumeButtonCallback).this$0.rescheduleTimeoutH();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$y7UOe4Vd7fHtlsTA2nPL8yghXZw(OplusSingleAppVolumeButtonViewController oplusSingleAppVolumeButtonViewController) {
        oplusSingleAppVolumeButtonViewController.isVisible = false;
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = oplusSingleAppVolumeButtonViewController.containerView;
        if (singleAppVolumeButtonContainer != null) {
            singleAppVolumeButtonContainer.setVisibility(8);
        }
        SingleAppVolumeButtonCallback singleAppVolumeButtonCallback = oplusSingleAppVolumeButtonViewController.callback;
        if (singleAppVolumeButtonCallback != null) {
            OplusVolumeDialogImpl oplusVolumeDialogImpl = ((OplusVolumeDialogImpl.AnonymousClass2) singleAppVolumeButtonCallback).this$0;
            oplusVolumeDialogImpl.mOplusVolumeDialogView.endGfxSceneIfActive(oplusVolumeDialogImpl.mContext, HierarchySnapshot.CHANGED_INSETS);
            oplusVolumeDialogImpl.mOplusVolumeDialogView.dismissH(1);
            oplusVolumeDialogImpl.setHasTopUi(false);
        }
        return Unit.INSTANCE;
    }

    public OplusSingleAppVolumeButtonViewController(Context context) {
        this.context = context;
        this.config = new SingleAppVolumeButtonConfigRepository(context);
        this.infoRepository = new SingleAppVolumeButtonInfoRepository(context);
        OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0 oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0 = new OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0(1);
        oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarManager$delegate = LazyKt__LazyJVMKt.lazy(oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0);
        this.currentEdge = SingleAppVolumeButtonInfoRepository.Edge.LEFT;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$performSnapToEdge(com.oplus.systemui.volume.OplusSingleAppVolumeButtonViewController r8, float r9, float r10) {
        /*
            android.widget.ImageButton r0 = r8.buttonView
            if (r0 == 0) goto La2
            float r0 = r0.getX()
            r8.updateCurrentEdge()
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository$Edge r1 = r8.currentEdge
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository$Edge r2 = com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository.Edge.LEFT
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonConfigRepository r3 = r8.config
            if (r1 != r2) goto L20
            float r1 = r3.getEscapeVelocity()
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 >= 0) goto L1d
        L1b:
            r1 = r2
            goto L2c
        L1d:
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository$Edge r1 = com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository.Edge.RIGHT
            goto L2c
        L20:
            float r1 = r3.getEscapeVelocity()
            float r1 = -r1
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 >= 0) goto L2a
            goto L1b
        L2a:
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository$Edge r1 = com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository.Edge.RIGHT
        L2c:
            int r3 = r1.ordinal()
            if (r3 == 0) goto L3e
            r4 = 1
            if (r3 != r4) goto L3a
            float r3 = r8.getRightEdgeX()
            goto L42
        L3a:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        L3e:
            float r3 = r8.getLeftEdgeX()
        L42:
            float r0 = r3 - r0
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonConfigRepository r4 = r8.config
            float r4 = r4.getFlingFriction()
            float r4 = r4 * r0
            r0 = 1082549862(0x40866666, float:4.2)
            float r4 = r4 * r0
            if (r1 != r2) goto L56
            float r9 = java.lang.Math.min(r4, r9)
            goto L5a
        L56:
            float r9 = java.lang.Math.max(r4, r9)
        L5a:
            kotlin.Triple r0 = new kotlin.Triple
            java.lang.Float r2 = java.lang.Float.valueOf(r3)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r0.<init>(r2, r9, r1)
            java.lang.Object r9 = r0.component1()
            java.lang.Number r9 = (java.lang.Number) r9
            float r2 = r9.floatValue()
            java.lang.Object r9 = r0.component2()
            java.lang.Number r9 = (java.lang.Number) r9
            float r3 = r9.floatValue()
            java.lang.Object r9 = r0.component3()
            com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository$Edge r9 = (com.oplus.systemui.volume.repository.SingleAppVolumeButtonInfoRepository.Edge) r9
            com.oplus.systemui.volume.anim.SingleAppVolumeButtonAnimationController r1 = r8.animationController
            if (r1 == 0) goto La2
            android.graphics.Rect r9 = r8.stickableBounds
            r0 = 0
            if (r9 != 0) goto L8c
            r5 = r0
            goto L8d
        L8c:
            r5 = r9
        L8d:
            android.graphics.Rect r9 = r8.draggableBounds
            if (r9 != 0) goto L93
            r6 = r0
            goto L94
        L93:
            r6 = r9
        L94:
            com.oplus.systemui.volume.OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda3 r7 = new com.oplus.systemui.volume.OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda3
            r7.<init>()
            r7.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = r10
            r1.flingThenSpring(r2, r3, r4, r5, r6, r7)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.OplusSingleAppVolumeButtonViewController.access$performSnapToEdge(com.oplus.systemui.volume.OplusSingleAppVolumeButtonViewController, float, float):void");
    }

    private final float getFlyInStartX() {
        int iOrdinal = this.currentEdge.ordinal();
        if (iOrdinal == 0) {
            return (-this.config.getButtonSize()) * 2.0f;
        }
        if (iOrdinal == 1) {
            return this.screenWidth + this.config.getButtonSize();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    private final float getFlyOutTargetX() {
        return getFlyInStartX();
    }

    private final float getLeftEdgeX() {
        return this.config.getEdgeMargin();
    }

    private final float getRightEdgeX() {
        return (this.screenWidth - this.config.getButtonSize()) - this.config.getEdgeMargin();
    }

    private final StatusBarManager getStatusBarManager() {
        return (StatusBarManager) this.statusBarManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarExpandable(boolean z) {
        try {
            getStatusBarManager().disable(z ? 0 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        } catch (Exception e) {
            LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("Failed to set status bar expandable: ", e), null, 8);
        }
    }

    public final void destroy() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->destroy()");
        }
        SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = this.animationController;
        if (singleAppVolumeButtonAnimationController != null) {
            singleAppVolumeButtonAnimationController.cancelAll();
        }
        SingleAppVolumeButtonTouchHandler singleAppVolumeButtonTouchHandler = this.touchHandler;
        if (singleAppVolumeButtonTouchHandler != null) {
            singleAppVolumeButtonTouchHandler.release();
        }
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = this.containerView;
        if (singleAppVolumeButtonContainer != null) {
            singleAppVolumeButtonContainer.setVisibility(8);
        }
        this.animationController = null;
        this.touchHandler = null;
        this.isInitialized = false;
    }

    public final FrameLayout getContainerView() {
        return this.containerView;
    }

    public final ViewTreeObserver.OnComputeInternalInsetsListener getInsetsListener() {
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = this.containerView;
        if (singleAppVolumeButtonContainer != null) {
            return singleAppVolumeButtonContainer.getInsetsListener();
        }
        return null;
    }

    public final ImageButton getView() {
        return this.buttonView;
    }

    public final void hide() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->hide()");
        }
        if (!this.isVisible) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->Already hidden");
                return;
            }
            return;
        }
        SingleAppVolumeButtonTouchHandler singleAppVolumeButtonTouchHandler = this.touchHandler;
        int i = 0;
        if (singleAppVolumeButtonTouchHandler != null) {
            singleAppVolumeButtonTouchHandler.setEnabled(false);
        }
        MultiVolumeKeyStateListener.Companion.getInstance(this.context).setKeyEventState(false);
        OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0 oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0 = new OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0(i);
        oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (this.buttonView != null) {
            savePosition();
            float flyOutTargetX = getFlyOutTargetX();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("performFlyOut: targetX=", flyOutTargetX, "SingleAppVolumeButtonVC-->", "SystemUi--Volume");
            }
            SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = this.animationController;
            if (singleAppVolumeButtonAnimationController != null) {
                singleAppVolumeButtonAnimationController.flyOut(flyOutTargetX, oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void hideImmediately(boolean z) {
        if (this.isVisible) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->hideImmediately()");
            }
            SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = this.animationController;
            if (singleAppVolumeButtonAnimationController != null) {
                singleAppVolumeButtonAnimationController.cancelAll();
            }
            savePosition();
            this.isVisible = false;
            if (z) {
                MultiVolumeKeyStateListener.Companion.getInstance(this.context).setKeyEventState(false);
            }
        }
        SingleAppVolumeButtonTouchHandler singleAppVolumeButtonTouchHandler = this.touchHandler;
        if (singleAppVolumeButtonTouchHandler != null) {
            singleAppVolumeButtonTouchHandler.setEnabled(false);
        }
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = this.containerView;
        if (singleAppVolumeButtonContainer != null) {
            singleAppVolumeButtonContainer.setVisibility(8);
        }
    }

    public final void init() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->init()");
        }
        ImageButton imageButton = (ImageButton) LayoutInflater.from(this.context).inflate(R.layout.oplus_single_volume_app_adjust_button, (ViewGroup) null);
        imageButton.setLayoutParams(new FrameLayout.LayoutParams(this.config.getButtonSize(), this.config.getButtonSize()));
        SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = new SingleAppVolumeButtonAnimationController(imageButton, this.config.getSpringStiffness(), this.config.getSpringDamping(), this.config.getFlingFriction());
        this.animationController = singleAppVolumeButtonAnimationController;
        SingleAppVolumeButtonTouchHandler singleAppVolumeButtonTouchHandler = new SingleAppVolumeButtonTouchHandler(this.config.getTouchSlop(), this.config.getVelocityTimeUnit(), singleAppVolumeButtonAnimationController);
        OplusSingleAppVolumeButtonViewController$createDragCallback$1 oplusSingleAppVolumeButtonViewController$createDragCallback$1 = new OplusSingleAppVolumeButtonViewController$createDragCallback$1();
        oplusSingleAppVolumeButtonViewController$createDragCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        singleAppVolumeButtonTouchHandler.setDragCallback(oplusSingleAppVolumeButtonViewController$createDragCallback$1);
        this.touchHandler = singleAppVolumeButtonTouchHandler;
        OplusSingleAppVolumeButtonViewController$init$imageButtonView$1$2 oplusSingleAppVolumeButtonViewController$init$imageButtonView$1$2 = new OplusSingleAppVolumeButtonViewController$init$imageButtonView$1$2();
        oplusSingleAppVolumeButtonViewController$init$imageButtonView$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnTouchListener(oplusSingleAppVolumeButtonViewController$init$imageButtonView$1$2);
        OplusSingleAppVolumeButtonViewController$init$imageButtonView$1$3 oplusSingleAppVolumeButtonViewController$init$imageButtonView$1$3 = new OplusSingleAppVolumeButtonViewController$init$imageButtonView$1$3();
        oplusSingleAppVolumeButtonViewController$init$imageButtonView$1$3.this$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(oplusSingleAppVolumeButtonViewController$init$imageButtonView$1$3);
        this.buttonView = imageButton;
        this.containerView = new SingleAppVolumeButtonContainer(this.context, imageButton, this.config.getGestureExclusionPadding());
        onConfigurationChanged();
        this.isInitialized = true;
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = this.containerView;
        if (singleAppVolumeButtonContainer != null) {
            singleAppVolumeButtonContainer.setVisibility(8);
        }
    }

    public final boolean isShowing() {
        return this.isVisible && this.isInitialized;
    }

    public final void onConfigurationChanged() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->onConfigurationChanged");
        }
        this.draggableBounds = ScreenUtils.getDraggableBounds(this.context, this.config.getButtonSize());
        this.stickableBounds = ScreenUtils.getStickableBounds(this.context, this.config.getButtonSize(), (int) this.config.getEdgeMargin());
        this.screenWidth = ScreenUtils.getScreenWidth(this.context);
        SingleAppVolumeButtonConfigRepository singleAppVolumeButtonConfigRepository = this.config;
        singleAppVolumeButtonConfigRepository.edgeMargin = singleAppVolumeButtonConfigRepository.calculateEdgeMargin();
    }

    public final void onUserSwitched() {
        int currentUser = ActivityManager.getCurrentUser();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            KeyguardService$$ExternalSyntheticOutline0.m(currentUser, "onUserSwitched, userId=", "SingleAppVolumeButtonVC-->", "SystemUi--Volume");
        }
        this.infoRepository.onUserSwitched(this.context.createContextAsUser(UserHandle.of(currentUser), 0));
    }

    public final void savePosition() {
        updateCurrentEdge();
        ImageButton imageButton = this.buttonView;
        if (imageButton != null) {
            Rect rect = this.stickableBounds;
            if (rect == null) {
                rect = null;
            }
            int iHeight = rect.height();
            if (iHeight <= 0) {
                LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, "savePosition: invalid stickableBounds height", null, 8);
                return;
            }
            float fCoerceIn = RangesKt___RangesKt.coerceIn((imageButton.getY() - (this.stickableBounds != null ? r5 : null).top) / iHeight, 0.0f, 1.0f);
            this.infoRepository.save(fCoerceIn, this.currentEdge);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                float x = imageButton.getX();
                float y = imageButton.getY();
                SingleAppVolumeButtonInfoRepository.Edge edge = this.currentEdge;
                int i = this.screenWidth;
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("savePosition: x=", x, ", y=", y, ", percentY=");
                sbM.append(fCoerceIn);
                sbM.append(", edge=");
                sbM.append(edge);
                sbM.append(", screenWidth=");
                MobileInputLogger$$ExternalSyntheticOutline0.m(i, "SingleAppVolumeButtonVC-->", "SystemUi--Volume", sbM);
            }
        }
    }

    public final void setCallback(SingleAppVolumeButtonCallback singleAppVolumeButtonCallback) {
        this.callback = singleAppVolumeButtonCallback;
    }

    public final void show() {
        float leftEdgeX;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->show()");
        }
        if (!this.isInitialized) {
            LogUtil.e$default(LogUtil.TAG_VOLUME, TAG, "Not initialized, call init() first", null, 8);
            return;
        }
        if (this.isVisible) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->Already showing");
                return;
            }
            return;
        }
        SingleAppVolumeButtonCallback singleAppVolumeButtonCallback = this.callback;
        if (singleAppVolumeButtonCallback != null) {
            OplusVolumeDialogImpl oplusVolumeDialogImpl = ((OplusVolumeDialogImpl.AnonymousClass2) singleAppVolumeButtonCallback).this$0;
            oplusVolumeDialogImpl.setHasTopUi(true);
            oplusVolumeDialogImpl.mOplusVolumeDialogView.beforeShowSingleAppVolumeButton(oplusVolumeDialogImpl.mSingleAppVolumeButtonViewController.getInsetsListener());
        }
        this.isVisible = true;
        float fLoadPositionY = this.infoRepository.loadPositionY();
        SingleAppVolumeButtonInfoRepository.Edge edgeLoadAttachedEdge = this.infoRepository.loadAttachedEdge();
        this.currentEdge = edgeLoadAttachedEdge;
        ImageButton imageButton = this.buttonView;
        if (imageButton != null) {
            int iOrdinal = edgeLoadAttachedEdge.ordinal();
            if (iOrdinal == 0) {
                leftEdgeX = getLeftEdgeX();
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                leftEdgeX = getRightEdgeX();
            }
            imageButton.setX(leftEdgeX);
        }
        ImageButton imageButton2 = this.buttonView;
        if (imageButton2 != null) {
            Rect rect = this.stickableBounds;
            if (rect == null) {
                rect = null;
            }
            float fHeight = rect.height() * fLoadPositionY;
            Rect rect2 = this.stickableBounds;
            if (rect2 == null) {
                rect2 = null;
            }
            imageButton2.setY(fHeight + rect2.top);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            ImageButton imageButton3 = this.buttonView;
            Float fValueOf = imageButton3 != null ? Float.valueOf(imageButton3.getX()) : null;
            ImageButton imageButton4 = this.buttonView;
            Float fValueOf2 = imageButton4 != null ? Float.valueOf(imageButton4.getY()) : null;
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonVC-->".concat("loadPosition: x=" + fValueOf + ", y=" + fValueOf2 + ", percentY=" + fLoadPositionY + ", edge=" + this.currentEdge));
        }
        SingleAppVolumeButtonTouchHandler singleAppVolumeButtonTouchHandler = this.touchHandler;
        if (singleAppVolumeButtonTouchHandler != null) {
            singleAppVolumeButtonTouchHandler.setEnabled(true);
        }
        ImageButton imageButton5 = this.buttonView;
        if (imageButton5 != null) {
            imageButton5.setAlpha(1.0f);
        }
        SingleAppVolumeButtonContainer singleAppVolumeButtonContainer = this.containerView;
        if (singleAppVolumeButtonContainer != null) {
            singleAppVolumeButtonContainer.setVisibility(0);
        }
        ImageButton imageButton6 = this.buttonView;
        if (imageButton6 != null) {
            float flyInStartX = getFlyInStartX();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("performFlyIn: startX=", flyInStartX, ", targetX=", imageButton6.getX(), ", targetY="), imageButton6.getY(), "SingleAppVolumeButtonVC-->", "SystemUi--Volume");
            }
            SingleAppVolumeButtonContainer singleAppVolumeButtonContainer2 = this.containerView;
            if (singleAppVolumeButtonContainer2 != null) {
                singleAppVolumeButtonContainer2.notifyPositionChanged(this.currentEdge, imageButton6.getX(), imageButton6.getY());
            }
            SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = this.animationController;
            if (singleAppVolumeButtonAnimationController != null) {
                float x = imageButton6.getX();
                float y = imageButton6.getY();
                OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0 oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0 = new OplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0(2);
                oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                singleAppVolumeButtonAnimationController.flyIn(flyInStartX, x, y, oplusSingleAppVolumeButtonViewController$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void updateCurrentEdge() {
        float f = this.screenWidth / 2.0f;
        ImageButton imageButton = this.buttonView;
        if (imageButton != null) {
            this.currentEdge = (((float) this.config.getButtonSize()) / 2.0f) + imageButton.getX() < f ? SingleAppVolumeButtonInfoRepository.Edge.LEFT : SingleAppVolumeButtonInfoRepository.Edge.RIGHT;
        }
    }
}
