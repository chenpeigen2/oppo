package com.android.systemui.controls.panels;

import android.os.UserHandle;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AuthorizedPanelsRepository {
    void addAuthorizedPanels(Set<String> set);

    Set<String> getAuthorizedPanels();

    Set<String> getPreferredPackages();

    Flow observeAuthorizedPanels(UserHandle userHandle);

    void removeAuthorizedPanels(Set<String> set);
}
