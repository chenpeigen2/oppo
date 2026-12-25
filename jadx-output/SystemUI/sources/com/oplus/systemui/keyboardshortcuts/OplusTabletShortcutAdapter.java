package com.oplus.systemui.keyboardshortcuts;

import android.content.Context;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model.OplusShortcutDoubleInfo;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusTabletShortcutAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TabletShortcutAdapter";
    private List<Object> combinationList = new ArrayList();
    public Context context;
    private final PackageIconListener listener;
    public final int spanCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupCategoryTitleVH extends RecyclerView.ViewHolder {
        private final TextView categoryTitle;
        private View gapView;

        public GroupCategoryTitleVH(OplusTabletShortcutAdapter oplusTabletShortcutAdapter, View view) {
            super(view);
            this.categoryTitle = (TextView) view.requireViewById(R.id.tv_keyboard_shortcuts_category_title);
            this.gapView = view.requireViewById(R.id.keyboard_shortcuts_gap);
        }

        public final void onBind(int i, KeyboardShortcutGroup keyboardShortcutGroup) {
            this.categoryTitle.setText(keyboardShortcutGroup.getLabel());
            this.gapView.setVisibility(i > 0 ? 0 : 8);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PackageIconListener {
        void setPackageIcon(ImageView imageView, String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShortcutKeyAccessibilityDelegate extends View.AccessibilityDelegate {
        private final String mContentDescription;

        public ShortcutKeyAccessibilityDelegate(OplusTabletShortcutAdapter oplusTabletShortcutAdapter, String str) {
            this.mContentDescription = str;
        }

        public final String getMContentDescription() {
            return this.mContentDescription;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            String str = this.mContentDescription;
            if (str != null) {
                accessibilityNodeInfo.setContentDescription(str.toLowerCase(Locale.getDefault()));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShortcutVH extends RecyclerView.ViewHolder {
        private final View dividerLine;
        private final View leftShortcutsView;

        public ShortcutVH(View view) {
            super(view);
            this.leftShortcutsView = view.requireViewById(R.id.ll_keyboard_shortcuts_item);
            this.dividerLine = view.requireViewById(R.id.divider_line);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBind(com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model.OplusShortcutDoubleInfo r13) {
            /*
                Method dump skipped, instructions count: 332
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.OplusTabletShortcutAdapter.ShortcutVH.onBind(com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model.OplusShortcutDoubleInfo):void");
        }
    }

    public OplusTabletShortcutAdapter(PackageIconListener packageIconListener, int i) {
        this.listener = packageIconListener;
        this.spanCount = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.combinationList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.combinationList.get(i) instanceof KeyboardShortcutGroup ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object obj = this.combinationList.get(i);
        if (obj instanceof KeyboardShortcutGroup) {
            ((GroupCategoryTitleVH) viewHolder).onBind(i, (KeyboardShortcutGroup) obj);
        } else if (obj instanceof OplusShortcutDoubleInfo) {
            ((ShortcutVH) viewHolder).onBind((OplusShortcutDoubleInfo) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 2) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.oplus_keyboard_shortcuts_tablet_item, viewGroup, false);
            viewInflate.getClass();
            return new ShortcutVH(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.oplus_keyboard_shortcuts_tablet_category_title, viewGroup, false);
        viewInflate2.getClass();
        return new GroupCategoryTitleVH(this, viewInflate2);
    }

    public final void setData(List<Object> list) {
        this.combinationList.clear();
        this.combinationList.addAll(list);
        for (Object obj : this.combinationList) {
            if (obj instanceof OplusShortcutDoubleInfo) {
                ((OplusShortcutDoubleInfo) obj).setShouldDrawDivider(true);
            }
        }
        int size = this.combinationList.size();
        int i = -1;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj2 = this.combinationList.get(i3);
            if (obj2 instanceof KeyboardShortcutGroup) {
                if (i != -1) {
                    setDividerVisibilityForGroup(i, i2);
                }
                i = i3 + 1;
                Object obj3 = this.combinationList.get(i3);
                OplusShortcutDoubleInfo oplusShortcutDoubleInfo = obj3 instanceof OplusShortcutDoubleInfo ? (OplusShortcutDoubleInfo) obj3 : null;
                if (oplusShortcutDoubleInfo != null) {
                    oplusShortcutDoubleInfo.setShouldDrawDivider(false);
                }
                i2 = 0;
            } else if (obj2 instanceof OplusShortcutDoubleInfo) {
                i2++;
            }
        }
        if (i != -1) {
            setDividerVisibilityForGroup(i, i2);
        }
        notifyDataSetChanged();
    }

    public final void setDividerVisibilityForGroup(int i, int i2) {
        int i3;
        int i4;
        if (i2 <= 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i2, "setDividerVisibilityForGroup, itemCount =", "TabletShortcutAdapter-->", "SystemUi--KeyBoard");
                return;
            }
            return;
        }
        int i5 = this.spanCount;
        if (i2 % i5 == 0) {
            int i6 = i2 + i;
            int i7 = i6 - i5;
            if (i7 < i || i7 > i6 - 1) {
                return;
            }
            while (true) {
                if (i7 < this.combinationList.size()) {
                    Object obj = this.combinationList.get(i7);
                    OplusShortcutDoubleInfo oplusShortcutDoubleInfo = obj instanceof OplusShortcutDoubleInfo ? (OplusShortcutDoubleInfo) obj : null;
                    if (oplusShortcutDoubleInfo != null) {
                        oplusShortcutDoubleInfo.setShouldDrawDivider(false);
                    }
                }
                if (i7 == i4) {
                    return;
                } else {
                    i7++;
                }
            }
        } else {
            int i8 = i2 % i5;
            int i9 = i2 + i;
            int i10 = i9 - i8;
            if (i10 < i || i10 > i9 - 1) {
                return;
            }
            while (true) {
                if (i10 < this.combinationList.size()) {
                    Object obj2 = this.combinationList.get(i10);
                    OplusShortcutDoubleInfo oplusShortcutDoubleInfo2 = obj2 instanceof OplusShortcutDoubleInfo ? (OplusShortcutDoubleInfo) obj2 : null;
                    if (oplusShortcutDoubleInfo2 != null) {
                        oplusShortcutDoubleInfo2.setShouldDrawDivider(false);
                    }
                }
                if (i10 == i3) {
                    return;
                } else {
                    i10++;
                }
            }
        }
    }
}
