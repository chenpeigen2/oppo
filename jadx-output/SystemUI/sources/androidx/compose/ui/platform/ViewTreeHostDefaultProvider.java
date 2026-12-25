package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.HostDefaultKey;
import androidx.compose.runtime.HostDefaultProvider;
import androidx.compose.runtime.ViewTreeHostDefaultKey;
import androidx.core.viewtree.ViewTree;
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner_androidKt$NavigationEventDispatcherOwnerHostDefaultKey$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewTreeHostDefaultProvider implements HostDefaultProvider {
    private final View view;

    public ViewTreeHostDefaultProvider(View view) {
        this.view = view;
    }

    @Override // androidx.compose.runtime.HostDefaultProvider
    public <T> T getHostDefault(HostDefaultKey hostDefaultKey) {
        if (!(hostDefaultKey instanceof ViewTreeHostDefaultKey)) {
            return null;
        }
        View view = this.view;
        while (view != null) {
            T t = (T) view.getTag(((LocalNavigationEventDispatcherOwner_androidKt$NavigationEventDispatcherOwnerHostDefaultKey$1) ((ViewTreeHostDefaultKey) hostDefaultKey)).getTagKey());
            if (t != null) {
                return t;
            }
            Object parentOrViewTreeDisjointParent = ViewTree.getParentOrViewTreeDisjointParent(view);
            view = parentOrViewTreeDisjointParent instanceof View ? (View) parentOrViewTreeDisjointParent : null;
        }
        return null;
    }
}
