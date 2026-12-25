package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.View;
import com.android.systemui.R;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ViewWithSizeChange {
    public static final Companion Companion = new Companion();
    private final CopyOnWriteArraySet<OnSizeChangeListener> _onSizeChangeListeners;
    private final Set<OnSizeChangeListener> onSizeChangeListeners;
    private final View targetView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ViewWithSizeChange injectOnSizeChange(View view, OnSizeChangeListener onSizeChangeListener) {
            Object tag = view.getTag(R.id.tag_qsedit_size_change);
            ViewWithSizeChange viewWithSizeChange = tag instanceof ViewWithSizeChange ? (ViewWithSizeChange) tag : null;
            if (viewWithSizeChange == null) {
                viewWithSizeChange = new ViewWithSizeChange(view);
                view.setTag(R.id.tag_qsedit_size_change, viewWithSizeChange);
            }
            if (onSizeChangeListener != null) {
                viewWithSizeChange.addListener(onSizeChangeListener);
            }
            return viewWithSizeChange;
        }

        public final void removeOnSizeChange(View view, OnSizeChangeListener onSizeChangeListener) {
            Object tag = view.getTag(R.id.tag_qsedit_size_change);
            ViewWithSizeChange viewWithSizeChange = tag instanceof ViewWithSizeChange ? (ViewWithSizeChange) tag : null;
            if (viewWithSizeChange == null) {
                return;
            }
            if (onSizeChangeListener != null) {
                viewWithSizeChange.removeListener(onSizeChangeListener);
            }
            if (viewWithSizeChange.getOnSizeChangeListeners().isEmpty()) {
                view.setTag(R.id.tag_qsedit_size_change, null);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnSizeChangeListener {
    }

    public ViewWithSizeChange(View view) {
        this.targetView = view;
        CopyOnWriteArraySet<OnSizeChangeListener> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this._onSizeChangeListeners = copyOnWriteArraySet;
        this.onSizeChangeListeners = copyOnWriteArraySet;
    }

    public final void addListener(OnSizeChangeListener onSizeChangeListener) {
        this._onSizeChangeListeners.add(onSizeChangeListener);
    }

    public final Set<OnSizeChangeListener> getOnSizeChangeListeners() {
        return this.onSizeChangeListeners;
    }

    public final View getTargetView() {
        return this.targetView;
    }

    public final void notifySizeChanged(int i, int i2, int i3, int i4) {
        Iterator<T> it = this._onSizeChangeListeners.iterator();
        while (it.hasNext()) {
            ((RecyclerViewHeightChangeAnimation) ((OnSizeChangeListener) it.next())).onSizeChange(i, i2, i3, i4);
        }
    }

    public final void removeListener(OnSizeChangeListener onSizeChangeListener) {
        this._onSizeChangeListeners.remove(onSizeChangeListener);
    }
}
