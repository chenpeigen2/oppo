package com.oplus.systemui.statusbar.notification.stack;

import android.util.Log;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.rendercache.RenderBoosterStagger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationStackScrollLayoutExtImpl$elementShowStateChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ NotificationStackScrollLayoutExtImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl$elementShowStateChangeListener$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements OnAfterRenderListListener {
        public /* synthetic */ NotificationStackScrollLayoutExtImpl this$0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener
        public final void onAfterRenderList(List list) {
            NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = this.this$0;
            if (notificationStackScrollLayoutExtImpl.needDeferredRenderBooster) {
                if (notificationStackScrollLayoutExtImpl.shouldApplyRenderBooster()) {
                    notificationStackScrollLayoutExtImpl.applyRenderBoosterForVisibleChildren("onAfterRenderList", false);
                }
                notificationStackScrollLayoutExtImpl.needDeferredRenderBooster = false;
            }
        }
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = this.this$0;
        SysuiStatusBarStateController sysuiStatusBarStateController = notificationStackScrollLayoutExtImpl.statusBarStateController;
        NotificationStackScrollLayout view = notificationStackScrollLayoutExtImpl.getView();
        if (view != null) {
            view.requestChildrenUpdate$1();
        }
        if (sysuiStatusBarStateController.getState() == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationStackScrollLayoutExtImpl-->".concat("onElementShowingChanged " + notificationStackScrollLayoutExtImpl.getPanelAnimationEx().isElementShowing() + " , startScaleAnimation "));
            }
            NotificationStackScrollLayoutExtImpl.access$updateViewScale(notificationStackScrollLayoutExtImpl);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            boolean zIsElementShowing = notificationStackScrollLayoutExtImpl.getPanelAnimationEx().isElementShowing();
            float rawFraction = notificationStackScrollLayoutExtImpl.getPanelAnimationEx().getPanelExpandFraction().getRawFraction();
            int state = sysuiStatusBarStateController.getState();
            boolean separateMode = SeparateModeHelper.INSTANCE.getSeparateMode();
            NotificationStackScrollLayout view2 = notificationStackScrollLayoutExtImpl.getView();
            Float fValueOf = view2 != null ? Float.valueOf(view2.getScaleX()) : null;
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("onElementShowingChanged ", zIsElementShowing, " , no startScaleAnimation rawFraction=", rawFraction, " state=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(state, " separateMode=", " scaleX=", sbM, separateMode);
            sbM.append(fValueOf);
            Log.d("SystemUi--Notification", "NotificationStackScrollLayoutExtImpl-->".concat(sbM.toString()));
        }
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onFirstElementShowingChanged() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationStackScrollLayoutExtImpl-->onFirstElementShowingChanged");
        }
        NotificationStackScrollLayout view = this.this$0.getView();
        if (view != null) {
            view.requestChildrenUpdate$1();
        }
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onShadeShowingChanged(int i, boolean z) {
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = this.this$0;
        if (z) {
            NotificationStackScrollLayoutExtImpl.Companion companion = NotificationStackScrollLayoutExtImpl.Companion;
            notificationStackScrollLayoutExtImpl.ensureNsslHiddenWhenElementNotShowing();
            notificationStackScrollLayoutExtImpl.tryRequestRenderBoosterAfterRenderList("onShadeShowingChanged");
            return;
        }
        NotificationStackScrollLayout view = notificationStackScrollLayoutExtImpl.getView();
        if (view != null) {
            RenderBoosterStagger.INSTANCE.cancel(view);
        }
        notificationStackScrollLayoutExtImpl.rowBoosterBuffer.clear();
        notificationStackScrollLayoutExtImpl.hasBoosted = false;
        OplusMergedAnimator.Companion companion2 = OplusMergedAnimator.Companion;
        NotificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda0 notificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda0 = new NotificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda0(1);
        notificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda0.f$0 = notificationStackScrollLayoutExtImpl;
        VarHandle.storeStoreFence();
        companion2.clearAll(notificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda0);
    }
}
