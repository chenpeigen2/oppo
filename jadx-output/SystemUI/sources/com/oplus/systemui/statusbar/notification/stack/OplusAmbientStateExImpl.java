package com.oplus.systemui.statusbar.notification.stack;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx;
import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import dagger.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAmbientStateExImpl extends OplusAmbientStateEx {
    private final Lazy aodRepository;
    private final Context context;
    private final kotlin.Lazy lockscreenShadeTransitionControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new OplusAmbientStateExImpl$$ExternalSyntheticLambda0());
    public float mHeaderTrackingHeight;
    public boolean mIsShadeOpening;
    public boolean mIsSpringBackAnimation;
    public int mMaxPullHeight;

    public OplusAmbientStateExImpl(Context context, Lazy lazy) {
        this.context = context;
        this.aodRepository = lazy;
    }

    private final OplusLockscreenShadeTransitionControllerEx getLockscreenShadeTransitionControllerEx() {
        return (OplusLockscreenShadeTransitionControllerEx) this.lockscreenShadeTransitionControllerEx$delegate.getValue();
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public float getHeadTrackingHeight() {
        return this.mHeaderTrackingHeight;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public int getMaxHeadsUpPullHeight() {
        return this.mMaxPullHeight;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public final boolean isNotAodUiState() {
        return (((OplusPanoramicAodCoreStartable) ((OplusPanoramicAodRepository) this.aodRepository.get())).isPanoramicAod && ((OplusPanoramicAodRepository) this.aodRepository.get()).getShouldUpdateUi()) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public final boolean isOnLockscreenNtfCenter() {
        return getLockscreenShadeTransitionControllerEx().isOnLockscreenNtfCenter();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public final void reload() {
        this.mMaxPullHeight = this.context.getResources().getDimensionPixelSize(R.dimen.notification_head_up_max_pull_height);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public void setHeadTrackingHeight(float f) {
        this.mHeaderTrackingHeight = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public void setIsShadeOpening(boolean z) {
        this.mIsShadeOpening = z;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx
    public void setSpringBackAnimation(boolean z) {
        this.mIsSpringBackAnimation = z;
    }
}
