package com.oplusos.systemui.aod.mediapanel;

import android.graphics.Rect;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.keyguard.OplusBlackScreenGestureControllEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.notification.mediapanel.widget.AodMediaPanelView;
import com.oplus.systemui.view.orientation.OrientationHelper;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaViewHolder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodMediaViewHolder";
    private final LinearLayout action0;
    public OplusBlackScreenGestureCallback action0BSCb;
    private final ImageView action0Iv;
    private final TextView action0Tv;
    private final LinearLayout action1;
    public OplusBlackScreenGestureCallback action1BSCb;
    private final ImageView action1Iv;
    private final TextView action1Tv;
    private final LinearLayout action2;
    public OplusBlackScreenGestureCallback action2BSCb;
    private final ImageView action2Iv;
    private final TextView action2Tv;
    private final LinearLayout action3;
    public OplusBlackScreenGestureCallback action3BSCb;
    private final ImageView action3Iv;
    private final TextView action3Tv;
    private final ImageButton actionNext;
    public OplusBlackScreenGestureCallback actionNextBSCb;
    private final ImageButton actionPlayPause;
    public OplusBlackScreenGestureCallback actionPlayPauseBSCb;
    private final ImageButton actionPrev;
    public OplusBlackScreenGestureCallback actionPrevBSCb;
    private final ImageView albumView;
    private final AodMediaViewStateController aodMediaViewStateController;
    private final ImageView appIcon;
    private final TextView artistText;
    private IBackSreenCallBack blackScreenCallBack;
    private final ImageView icGuideView;
    private final ImageButton like;
    public OplusBlackScreenGestureCallback likeBSCb;
    private final AodMediaPanelView player;
    private final ConstraintLayout playerContainer;
    public OplusBlackScreenGestureCallback playerContainerBSCb;
    private final ImageView recommendIcon;
    private final TextView titleText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodMediaGestureCallback extends OplusBlackScreenGestureCallback {
        public final int resId;
        private final View viewTarget;

        public AodMediaGestureCallback(int i) {
            this.resId = i;
            AodMediaPanelView player = AodMediaViewHolder.this.getPlayer();
            this.viewTarget = player != null ? player.findViewById(i) : null;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public Rect getCallbackRect() {
            View view = this.viewTarget;
            if (view == null || !view.isEnabled() || this.viewTarget.getVisibility() == 8) {
                OplusNotificationLogger.logAodMediaPanel(OplusBlackScreenGestureCallback.TAG, "ERROR: getCallbackRect: NULL!!");
                return new Rect(0, 0, 0, 0);
            }
            if (AodMediaViewHolder.this.aodMediaViewStateController.curMode == 0 && !AodMediaViewHolder.this.aodMediaViewStateController.getRehearsing()) {
                OplusNotificationLogger.logAodMediaPanel(OplusBlackScreenGestureCallback.TAG, "Aod media does not support expanded in capsule mode.");
                return new Rect(0, 0, 0, 0);
            }
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isVideoModeAodSupport()) {
                AodMediaPanelView player = AodMediaViewHolder.this.getPlayer();
                if (!AodData.getInstance(AodUtils.getFixContext(player != null ? player.getContext() : null)).mAodIsInShow) {
                    OplusNotificationLogger.logAodMediaPanel(OplusBlackScreenGestureCallback.TAG, "Aod media does not support when Aod is not in show.");
                    return new Rect(0, 0, 0, 0);
                }
            }
            Rect locationRectOnScreen = OrientationHelper.Companion.getLocationRectOnScreen(this.viewTarget);
            OplusNotificationLogger.logAodMediaPanel(OplusBlackScreenGestureCallback.TAG, "getCallbackRect: " + this.viewTarget + " rect = " + locationRectOnScreen.toShortString());
            return locationRectOnScreen;
        }

        public final View getViewTarget() {
            return this.viewTarget;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isEnable() {
            int i = this.resId;
            if (i == R.id.aod_media_container) {
                return i == R.id.aod_media_container;
            }
            AodMediaViewHolder aodMediaViewHolder = AodMediaViewHolder.this;
            AodMediaViewStateController aodMediaViewStateController = aodMediaViewHolder.aodMediaViewStateController;
            int curState = aodMediaViewHolder.aodMediaViewStateController.getCurState();
            aodMediaViewStateController.getClass();
            return curState == 1;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isSupportGesture(int i) {
            int i2 = this.resId;
            return i != 1 ? i == 16 && i2 != R.id.aod_media_container : i2 == R.id.aod_media_container;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            OplusNotificationLogger.logAodMediaPanel(OplusBlackScreenGestureCallback.TAG, "AodMediaGestureCallback--onclick = " + this.viewTarget);
            boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
            AodMediaViewHolder aodMediaViewHolder = AodMediaViewHolder.this;
            if (zAreEqual) {
                IBackSreenCallBack iBackSreenCallBack = aodMediaViewHolder.blackScreenCallBack;
                if (iBackSreenCallBack != null) {
                    ((AodMediaControlPanel) iBackSreenCallBack).onElementClick(this.resId);
                    return;
                }
                return;
            }
            View view = this.viewTarget;
            if (view != null) {
                AodMediaViewHolder$AodMediaGestureCallback$onClick$1 aodMediaViewHolder$AodMediaGestureCallback$onClick$1 = new AodMediaViewHolder$AodMediaGestureCallback$onClick$1(0);
                aodMediaViewHolder$AodMediaGestureCallback$onClick$1.this$0 = aodMediaViewHolder;
                aodMediaViewHolder$AodMediaGestureCallback$onClick$1.this$1 = this;
                VarHandle.storeStoreFence();
                view.post(aodMediaViewHolder$AodMediaGestureCallback$onClick$1);
            }
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            OplusNotificationLogger.logAodMediaPanel(OplusBlackScreenGestureCallback.TAG, "AodMediaGestureCallback--onDoubleClick = " + this.viewTarget);
            boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
            AodMediaViewHolder aodMediaViewHolder = AodMediaViewHolder.this;
            if (zAreEqual) {
                IBackSreenCallBack iBackSreenCallBack = aodMediaViewHolder.blackScreenCallBack;
                if (iBackSreenCallBack != null) {
                    ((AodMediaControlPanel) iBackSreenCallBack).onElementClick(this.resId);
                    return;
                }
                return;
            }
            View view = this.viewTarget;
            if (view != null) {
                AodMediaViewHolder$AodMediaGestureCallback$onClick$1 aodMediaViewHolder$AodMediaGestureCallback$onClick$1 = new AodMediaViewHolder$AodMediaGestureCallback$onClick$1(1);
                aodMediaViewHolder$AodMediaGestureCallback$onClick$1.this$0 = aodMediaViewHolder;
                aodMediaViewHolder$AodMediaGestureCallback$onClick$1.this$1 = this;
                VarHandle.storeStoreFence();
                view.post(aodMediaViewHolder$AodMediaGestureCallback$onClick$1);
            }
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodMediaViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, AodMediaViewStateController aodMediaViewStateController) {
            View viewInflate = layoutInflater.inflate(R.layout.aod_media_view, viewGroup, false);
            viewInflate.setLayerType(2, null);
            viewInflate.setLayoutDirection(3);
            return new AodMediaViewHolder(viewInflate, aodMediaViewStateController);
        }
    }

    public AodMediaViewHolder(View view, AodMediaViewStateController aodMediaViewStateController) {
        this.aodMediaViewStateController = aodMediaViewStateController;
        this.player = view instanceof AodMediaPanelView ? (AodMediaPanelView) view : null;
        this.playerContainer = (ConstraintLayout) view.requireViewById(R.id.media_view_container);
        this.albumView = (ImageView) view.requireViewById(R.id.album_art);
        this.appIcon = (ImageView) view.requireViewById(R.id.icon);
        this.titleText = (TextView) view.requireViewById(R.id.header_title);
        this.artistText = (TextView) view.requireViewById(R.id.header_artist);
        this.icGuideView = (ImageView) view.requireViewById(R.id.ic_guide);
        this.recommendIcon = (ImageView) view.requireViewById(R.id.recommend_icon);
        this.action0 = (LinearLayout) view.requireViewById(R.id.action0);
        this.action1 = (LinearLayout) view.requireViewById(R.id.action1);
        this.action2 = (LinearLayout) view.requireViewById(R.id.action2);
        this.action3 = (LinearLayout) view.requireViewById(R.id.action3);
        this.action0Iv = (ImageView) view.requireViewById(R.id.action0_iv);
        this.action1Iv = (ImageView) view.requireViewById(R.id.action1_iv);
        this.action2Iv = (ImageView) view.requireViewById(R.id.action2_iv);
        this.action3Iv = (ImageView) view.requireViewById(R.id.action3_iv);
        this.action0Tv = (TextView) view.requireViewById(R.id.action0_tv);
        this.action1Tv = (TextView) view.requireViewById(R.id.action1_tv);
        this.action2Tv = (TextView) view.requireViewById(R.id.action2_tv);
        this.action3Tv = (TextView) view.requireViewById(R.id.action3_tv);
        this.actionPlayPause = (ImageButton) view.requireViewById(R.id.actionPlayPause);
        this.actionNext = (ImageButton) view.requireViewById(R.id.actionNext);
        this.actionPrev = (ImageButton) view.requireViewById(R.id.actionPrev);
        this.like = (ImageButton) view.requireViewById(R.id.like);
        setPlayerContainerBSCb(new AodMediaGestureCallback(R.id.aod_media_container));
        setActionNextBSCb(new AodMediaGestureCallback(R.id.actionNext));
        setActionPrevBSCb(new AodMediaGestureCallback(R.id.actionPrev));
        setLikeBSCb(new AodMediaGestureCallback(R.id.like));
        setActionPlayPauseBSCb(new AodMediaGestureCallback(R.id.actionPlayPause));
        setAction0BSCb(new AodMediaGestureCallback(R.id.action0));
        setAction1BSCb(new AodMediaGestureCallback(R.id.action1));
        setAction2BSCb(new AodMediaGestureCallback(R.id.action2));
        setAction3BSCb(new AodMediaGestureCallback(R.id.action3));
    }

    public static final AodMediaViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, AodMediaViewStateController aodMediaViewStateController) {
        return Companion.create(layoutInflater, viewGroup, aodMediaViewStateController);
    }

    public final LinearLayout getAction0() {
        return this.action0;
    }

    public final OplusBlackScreenGestureCallback getAction0BSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.action0BSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageView getAction0Iv() {
        return this.action0Iv;
    }

    public final TextView getAction0Tv() {
        return this.action0Tv;
    }

    public final LinearLayout getAction1() {
        return this.action1;
    }

    public final OplusBlackScreenGestureCallback getAction1BSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.action1BSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageView getAction1Iv() {
        return this.action1Iv;
    }

    public final TextView getAction1Tv() {
        return this.action1Tv;
    }

    public final LinearLayout getAction2() {
        return this.action2;
    }

    public final OplusBlackScreenGestureCallback getAction2BSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.action2BSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageView getAction2Iv() {
        return this.action2Iv;
    }

    public final TextView getAction2Tv() {
        return this.action2Tv;
    }

    public final LinearLayout getAction3() {
        return this.action3;
    }

    public final OplusBlackScreenGestureCallback getAction3BSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.action3BSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageView getAction3Iv() {
        return this.action3Iv;
    }

    public final TextView getAction3Tv() {
        return this.action3Tv;
    }

    public final ImageButton getActionButton(int i) {
        if (i == R.id.actionNext) {
            return this.actionNext;
        }
        if (i == R.id.actionPlayPause) {
            return this.actionPlayPause;
        }
        if (i == R.id.actionPrev) {
            return this.actionPrev;
        }
        if (i == R.id.like) {
            return this.like;
        }
        Path$$ExternalSyntheticBUOutline0.m("getActionButton Id error");
        return null;
    }

    public final ImageButton getActionNext() {
        return this.actionNext;
    }

    public final OplusBlackScreenGestureCallback getActionNextBSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.actionNextBSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageButton getActionPlayPause() {
        return this.actionPlayPause;
    }

    public final OplusBlackScreenGestureCallback getActionPlayPauseBSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.actionPlayPauseBSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageButton getActionPrev() {
        return this.actionPrev;
    }

    public final OplusBlackScreenGestureCallback getActionPrevBSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.actionPrevBSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageView getAlbumView() {
        return this.albumView;
    }

    public final ImageView getAppIcon() {
        return this.appIcon;
    }

    public final TextView getArtistText() {
        return this.artistText;
    }

    public final ImageView getCustomButtonImageViewById(int i) {
        if (i == R.id.action0_iv) {
            return this.action0Iv;
        }
        if (i == R.id.action1_iv) {
            return this.action1Iv;
        }
        if (i == R.id.action2_iv) {
            return this.action2Iv;
        }
        if (i == R.id.action3_iv) {
            return this.action3Iv;
        }
        Path$$ExternalSyntheticBUOutline0.m("getCustomButtonImageViewById Id error");
        return null;
    }

    public final LinearLayout getCustomButtonLayoutById(int i) {
        if (i == R.id.action0) {
            return this.action0;
        }
        if (i == R.id.action1) {
            return this.action1;
        }
        if (i == R.id.action2) {
            return this.action2;
        }
        if (i == R.id.action3) {
            return this.action3;
        }
        Path$$ExternalSyntheticBUOutline0.m("getCustomButtonLayoutById Id error");
        return null;
    }

    public final TextView getCustomButtonTextById(int i) {
        if (i == R.id.action0_tv) {
            return this.action0Tv;
        }
        if (i == R.id.action1_tv) {
            return this.action1Tv;
        }
        if (i == R.id.action2_tv) {
            return this.action2Tv;
        }
        if (i == R.id.action3_tv) {
            return this.action3Tv;
        }
        Path$$ExternalSyntheticBUOutline0.m("getCustomButtonTextById Id error");
        return null;
    }

    public final ImageView getIcGuideView() {
        return this.icGuideView;
    }

    public final ImageButton getLike() {
        return this.like;
    }

    public final OplusBlackScreenGestureCallback getLikeBSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.likeBSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final AodMediaPanelView getPlayer() {
        return this.player;
    }

    public final ConstraintLayout getPlayerContainer() {
        return this.playerContainer;
    }

    public final OplusBlackScreenGestureCallback getPlayerContainerBSCb() {
        OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = this.playerContainerBSCb;
        if (oplusBlackScreenGestureCallback != null) {
            return oplusBlackScreenGestureCallback;
        }
        return null;
    }

    public final ImageView getRecommendIcon() {
        return this.recommendIcon;
    }

    public final TextView getTitleText() {
        return this.titleText;
    }

    public final void registerBSCb(IBackSreenCallBack iBackSreenCallBack) {
        this.blackScreenCallBack = iBackSreenCallBack;
        OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getPlayerContainerBSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getActionNextBSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getActionPrevBSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getLikeBSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getActionPlayPauseBSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getAction0BSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getAction1BSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getAction2BSCb());
        oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(getAction3BSCb());
    }

    public final void setAction0BSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.action0BSCb = oplusBlackScreenGestureCallback;
    }

    public final void setAction1BSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.action1BSCb = oplusBlackScreenGestureCallback;
    }

    public final void setAction2BSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.action2BSCb = oplusBlackScreenGestureCallback;
    }

    public final void setAction3BSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.action3BSCb = oplusBlackScreenGestureCallback;
    }

    public final void setActionNextBSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.actionNextBSCb = oplusBlackScreenGestureCallback;
    }

    public final void setActionPlayPauseBSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.actionPlayPauseBSCb = oplusBlackScreenGestureCallback;
    }

    public final void setActionPrevBSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.actionPrevBSCb = oplusBlackScreenGestureCallback;
    }

    public final void setLikeBSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.likeBSCb = oplusBlackScreenGestureCallback;
    }

    public final void setPlayerContainerBSCb(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        this.playerContainerBSCb = oplusBlackScreenGestureCallback;
    }

    public String toString() {
        String string = super.toString();
        return "AodMediaViewHolder(player=" + this.player + ")---" + string;
    }

    public final void unRegisterBSCb() {
        this.blackScreenCallBack = null;
        OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getAction0BSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getAction1BSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getAction2BSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getAction3BSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getActionNextBSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getActionPrevBSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getLikeBSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getActionPlayPauseBSCb());
        oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(getPlayerContainerBSCb());
    }
}
