package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import com.android.systemui.R;
import com.android.systemui.privacy.PrivacyConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1 implements SystemStatusAnimationCallback {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onHidePersistentDot() {
        PrivacyDotViewControllerImpl.access$removeWakefulnessObserverIfNeeded(this.this$0);
        Object obj = this.this$0.lock;
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        synchronized (obj) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, R.color.privacy_chip_background, false, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388593));
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemEventAnimationBegin() {
        return super.onSystemEventAnimationBegin();
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemEventAnimationFinish(boolean z) {
        return super.onSystemEventAnimationFinish(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
        List listEmptyList = list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
        PrivacyConfig.Companion companion = PrivacyConfig.Companion;
        int privacyColorRes = companion.getPrivacyColorRes(listEmptyList);
        PrivacyDotViewControllerImpl.access$addWakefulnessObserverIfNeeded(this.this$0);
        Object obj = this.this$0.lock;
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        synchronized (obj) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, true, companion.privacyItemsAreLocationOnly(listEmptyList), privacyColorRes, false, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, str, 0, 0, 7340017));
        }
        return null;
    }
}
