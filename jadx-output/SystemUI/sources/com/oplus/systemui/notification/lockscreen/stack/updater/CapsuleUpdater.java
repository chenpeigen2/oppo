package com.oplus.systemui.notification.lockscreen.stack.updater;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater;
import com.oplus.systemui.notification.lockscreen.stack.StackCardControl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl;
import dagger.Lazy;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleUpdater implements IStackViewUpdater {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CapsuleUpdater";
    private final Lazy capsuleCardControl;
    private final Lazy capsuleContainer;
    private StackCardControl.StackType stackType = StackCardControl.StackType.NOT_STACK;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CapsuleUpdater(Lazy lazy, Lazy lazy2) {
        this.capsuleCardControl = lazy;
        this.capsuleContainer = lazy2;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public boolean getHasNotificationStacked() {
        return false;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public StackCardControl.StackType getStackType() {
        return this.stackType;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public int getToExtState() {
        return 1;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public void setStackType(StackCardControl.StackType stackType) {
        this.stackType = stackType;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public void updateToExt(List<? extends ExpandableView> list) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            ExpandableView expandableView = (ExpandableView) obj;
            CapsuleConfig.INSTANCE.getClass();
            if (CapsuleConfig.isLightOs) {
                ExpandableViewState viewState = expandableView.getViewState();
                if (((NotificationCapsuleContainer) this.capsuleContainer.get()).isBindToStackView()) {
                    viewState.hidden = false;
                    viewState.setYTranslation(expandableView.getTranslationY(), "CapsuleUpdater.handleStackViewForCapsuleLightOS");
                } else {
                    viewState.hidden = true;
                }
            } else {
                ExpandableViewState viewState2 = expandableView.getViewState();
                float stackViewScaleInCapsuleState = StackCardControl.Companion.getStackViewScaleInCapsuleState(expandableView, i);
                viewState2.hidden = true;
                viewState2.setAlpha(1.0f, "CapsuleUpdater.hideExpandView");
                viewState2.setYTranslation(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, stackViewScaleInCapsuleState, ((CapsuleCardControl) this.capsuleCardControl.get()).getItemHeight(), ((CapsuleCardControl) this.capsuleCardControl.get()).getCapsuleTop()), "TAG.handleStackViewForCapsule");
                int width = (int) (expandableView.getWidth() - (((CapsuleCardControl) this.capsuleCardControl.get()).getItemWidth() * stackViewScaleInCapsuleState));
                int itemHeight = (int) (((CapsuleCardControl) this.capsuleCardControl.get()).getItemHeight() * stackViewScaleInCapsuleState);
                expandableView.mExpandableViewEx.setTargetClipHeight(viewState2.height - itemHeight);
                expandableView.mExpandableViewEx.setTargetClipWidth(width);
                ExpandableNotificationRow expandableNotificationRow = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
                if (expandableNotificationRow != null && ((CapsuleCardControl) this.capsuleCardControl.get()).isLockScreenExtStateAnimRunning() && ((OplusExpandableViewExImpl) expandableNotificationRow.mExpandableViewEx).canUseTargetShowHeight()) {
                    expandableView.mExpandableViewEx.setTargetShowHeight(itemHeight);
                } else {
                    expandableView.mExpandableViewEx.setTargetShowHeight(0);
                }
                viewState2.mExpandableViewStateEx.setClipWidth(width);
                viewState2.mExpandableViewStateEx.setBlurRadio(70.0f);
                viewState2.mExpandableViewStateEx.setAnimationCornerRadius(((CapsuleCardControl) this.capsuleCardControl.get()).getItemHeight() / 2.0f);
            }
            expandableView.getViewState().mExpandableViewStateEx.setCapsuleProgress(1.0f);
            i = i2;
        }
    }
}
