package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.graphics.Rect;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HomeStatusBarViewModelImpl$areaDark$2 implements IsAreaDark {
    public static final HomeStatusBarViewModelImpl$areaDark$2 INSTANCE = new HomeStatusBarViewModelImpl$areaDark$2();

    @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
    public final boolean isDarkTheme(Rect rect) {
        return true;
    }
}
