package com.android.systemui.accessibility.floatingmenu;

import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuTargetsCallback extends DiffUtil.Callback {
    public List mNewTargets;
    public List mOldTargets;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return TextUtils.equals(((AccessibilityTarget) ((ArrayList) this.mOldTargets).get(i)).getLabel(), ((AccessibilityTarget) ((ArrayList) this.mNewTargets).get(i2)).getLabel()) && TextUtils.equals(((AccessibilityTarget) ((ArrayList) this.mOldTargets).get(i)).getStateDescription(), ((AccessibilityTarget) ((ArrayList) this.mNewTargets).get(i2)).getStateDescription());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return ((AccessibilityTarget) ((ArrayList) this.mOldTargets).get(i)).getId().equals(((AccessibilityTarget) ((ArrayList) this.mNewTargets).get(i2)).getId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return ((ArrayList) this.mNewTargets).size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return ((ArrayList) this.mOldTargets).size();
    }
}
