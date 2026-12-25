package com.android.systemui.plugins.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TileDetailsViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @Deprecated
        public static boolean getRequiresAsyncLoading(TileDetailsViewModel tileDetailsViewModel) {
            return TileDetailsViewModel.super.getRequiresAsyncLoading();
        }
    }

    void clickOnSettingsButton();

    default boolean getRequiresAsyncLoading() {
        return false;
    }

    String getSubTitle();

    String getTitle();
}
