package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.shared.model.DisplayWindowProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayWindowPropertiesInteractor {
    DisplayWindowProperties getForBaseApplication(int i);

    DisplayWindowProperties getForStatusBar(int i);
}
