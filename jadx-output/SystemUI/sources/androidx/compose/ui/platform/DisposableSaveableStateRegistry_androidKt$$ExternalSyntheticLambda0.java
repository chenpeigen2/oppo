package androidx.compose.ui.platform;

import android.os.Bundle;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.savedstate.SavedStateRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DisposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0 implements SavedStateRegistry.SavedStateProvider {
    public /* synthetic */ SaveableStateRegistry f$0;

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public final Bundle saveState() {
        Map<String, List<Object>> mapPerformSave = this.f$0.performSave();
        Bundle bundle = new Bundle();
        for (Map.Entry<String, List<Object>> entry : mapPerformSave.entrySet()) {
            String key = entry.getKey();
            List<Object> value = entry.getValue();
            bundle.putParcelableArrayList(key, value instanceof ArrayList ? (ArrayList) value : new ArrayList<>(value));
        }
        return bundle;
    }
}
