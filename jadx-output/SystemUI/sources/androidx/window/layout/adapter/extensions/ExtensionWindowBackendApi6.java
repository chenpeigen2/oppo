package androidx.window.layout.adapter.extensions;

import androidx.window.RequiresWindowSdkExtension;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.SupportedPosture;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@RequiresWindowSdkExtension
/* loaded from: classes5.dex */
public class ExtensionWindowBackendApi6 extends ExtensionWindowBackendApi2 {
    public ExtensionWindowBackendApi6(WindowLayoutComponent windowLayoutComponent, ConsumerAdapter consumerAdapter) {
        super(windowLayoutComponent, consumerAdapter);
    }

    @Override // androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi0, androidx.window.layout.adapter.WindowBackend
    public List<SupportedPosture> getSupportedPostures() {
        return ExtensionsWindowLayoutInfoAdapter.INSTANCE.translate$window(getComponent().getSupportedWindowFeatures());
    }
}
