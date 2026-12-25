package com.android.systemui.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IKeyguardTipsViewController {
    default float getKgdTipsBottomInset() {
        return 0.0f;
    }

    default void hideKgdTips(String str) {
    }

    void onStatusBarStateAnimtionStart(boolean z);

    default void setVisibleForAffordanceSwipe(boolean z) {
    }

    default void showAffordanceTip(String str, String str2, boolean z) {
    }

    void updateKgdTipsAlpha(float f);
}
