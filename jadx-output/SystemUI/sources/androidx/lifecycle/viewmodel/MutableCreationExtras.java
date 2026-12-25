package androidx.lifecycle.viewmodel;

import androidx.lifecycle.viewmodel.CreationExtras;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableCreationExtras extends CreationExtras {
    public MutableCreationExtras(Map<CreationExtras.Key, ? extends Object> map) {
        getExtras$lifecycle_viewmodel().putAll(map);
    }

    @Override // androidx.lifecycle.viewmodel.CreationExtras
    public <T> T get(CreationExtras.Key key) {
        return (T) getExtras$lifecycle_viewmodel().get(key);
    }

    public final <T> void set(CreationExtras.Key key, T t) {
        getExtras$lifecycle_viewmodel().put(key, t);
    }

    public /* synthetic */ MutableCreationExtras(int i) {
        this(CreationExtras.Empty.INSTANCE);
    }

    public MutableCreationExtras(CreationExtras creationExtras) {
        this((Map<CreationExtras.Key, ? extends Object>) creationExtras.getExtras$lifecycle_viewmodel());
    }
}
