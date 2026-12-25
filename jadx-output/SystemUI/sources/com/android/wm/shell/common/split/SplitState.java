package com.android.wm.shell.common.split;

import android.annotation.NonNull;
import android.graphics.Rect;
import android.graphics.RectF;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitState {
    private SplitSpec mSplitSpec;

    @SplitScreenConstants.SplitScreenState
    private int mState = -1;

    @SplitScreenConstants.SplitScreenState
    public int mAnimatingToState = -1;
    private final Set<SplitStateChangeListener> mListeners = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SplitStateChangeListener {
        void onSplitStateChanged(@SplitScreenConstants.SplitScreenState int i);
    }

    private void notifyListeners() {
        Iterator<SplitStateChangeListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onSplitStateChanged(this.mState);
        }
    }

    public boolean currentOrAnimatingToStateWithOffscreenApps() {
        int i;
        return currentStateHasOffscreenApps() || (i = this.mAnimatingToState) == 4 || i == 3 || i == 7 || i == 6;
    }

    public boolean currentStateHasOffscreenApps() {
        int i = this.mState;
        return i == 4 || i == 3 || i == 7 || i == 6;
    }

    public void exit() {
        set(-1);
    }

    @SplitScreenConstants.SplitScreenState
    public int get() {
        return this.mState;
    }

    public List<RectF> getCurrentLayout() {
        return getLayout(this.mState);
    }

    public List<RectF> getLayout(@SplitScreenConstants.SplitScreenState int i) {
        return this.mSplitSpec.getSpec(i);
    }

    public boolean isOffscreen(Rect rect) {
        return this.mSplitSpec.isOffscreen(rect);
    }

    public void populateLayouts(Rect rect, int i, boolean z, Rect rect2) {
        this.mSplitSpec = new SplitSpec(rect, i, z, rect2);
    }

    public void registerSplitStateChangeListener(@NonNull SplitStateChangeListener splitStateChangeListener) {
        this.mListeners.add(splitStateChangeListener);
    }

    public void set(@SplitScreenConstants.SplitScreenState int i) {
        this.mState = i;
        this.mAnimatingToState = -1;
        notifyListeners();
    }

    public void setAnimatingToState(@SplitScreenConstants.SplitScreenState int i) {
        this.mAnimatingToState = i;
    }

    public void unregisterSplitStateChangeListener(@NonNull SplitStateChangeListener splitStateChangeListener) {
        this.mListeners.remove(splitStateChangeListener);
    }
}
