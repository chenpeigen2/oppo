package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.systemui.plugins.annotations.GeneratedImport;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@GeneratedImport(extraImport = "java.util.ArrayList")
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface LockscreenElementProvider {
    @ProtectedReturn(statement = "return new ArrayList<BaseLockscreenElement>();")
    List<BaseLockscreenElement> getElements();
}
