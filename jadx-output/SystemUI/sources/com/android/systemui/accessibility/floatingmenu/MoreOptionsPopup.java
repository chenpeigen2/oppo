package com.android.systemui.accessibility.floatingmenu;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListPopupWindow;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.lifecycle.MutableLiveData;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.MenuViewLayer;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MoreOptionsPopup {
    private final OnItemClickListener listener;
    private final String nextMovePositionHint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MoreOptionsItem {
        public final int actionId;
        private final String customActionLabel;
        public final int iconResId;
        private final String text;

        public MoreOptionsItem(String str, int i, int i2, String str2) {
            this.text = str;
            this.iconResId = i;
            this.actionId = i2;
            this.customActionLabel = str2;
        }

        public final String component1() {
            return this.text;
        }

        public final String component4() {
            return this.customActionLabel;
        }

        public final MoreOptionsItem copy(String str, int i, int i2, String str2) {
            return new MoreOptionsItem(str, i, i2, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MoreOptionsItem)) {
                return false;
            }
            MoreOptionsItem moreOptionsItem = (MoreOptionsItem) obj;
            return Intrinsics.areEqual(this.text, moreOptionsItem.text) && this.iconResId == moreOptionsItem.iconResId && this.actionId == moreOptionsItem.actionId && Intrinsics.areEqual(this.customActionLabel, moreOptionsItem.customActionLabel);
        }

        public final int getActionId() {
            return this.actionId;
        }

        public final String getCustomActionLabel() {
            return this.customActionLabel;
        }

        public final int getIconResId() {
            return this.iconResId;
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.actionId, MonoSpline$$ExternalSyntheticOutline0.m(this.iconResId, this.text.hashCode() * 31, 31), 31);
            String str = this.customActionLabel;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.text;
            String str2 = this.customActionLabel;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.iconResId, "MoreOptionsItem(text=", str, ", iconResId=", ", actionId=");
            sbM4621m.append(this.actionId);
            sbM4621m.append(", customActionLabel=");
            sbM4621m.append(str2);
            sbM4621m.append(")");
            return sbM4621m.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnItemClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.MoreOptionsPopup$show$1, reason: invalid class name */
    public final class AnonymousClass1 implements AdapterView.OnItemClickListener {
        public /* synthetic */ List $items;
        public /* synthetic */ ListPopupWindow $popup;
        public /* synthetic */ MoreOptionsPopup this$0;

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
            MoreOptionsPopup.access$onMoreOptionsItemClicked(this.this$0, (MoreOptionsItem) this.$items.get(i));
            this.$popup.dismiss();
        }
    }

    public MoreOptionsPopup(Context context, String str, OnItemClickListener onItemClickListener) {
        this.nextMovePositionHint = str;
        this.listener = onItemClickListener;
    }

    public static final void access$onMoreOptionsItemClicked(MoreOptionsPopup moreOptionsPopup, MoreOptionsItem moreOptionsItem) {
        MenuPosition menuPosition;
        int actionId = moreOptionsItem.getActionId();
        if (actionId == R.id.action_edit) {
            ((MenuViewLayer.AnonymousClass4) moreOptionsPopup.listener).this$0.gotoEditScreen();
            return;
        }
        if (actionId != R.id.action_move) {
            if (actionId == R.id.action_remove_all) {
                ((MenuViewLayer.AnonymousClass4) moreOptionsPopup.listener).this$0.mDismissMenuAction.run();
                return;
            }
            return;
        }
        MenuViewModel menuViewModel = ((MenuViewLayer.AnonymousClass4) moreOptionsPopup.listener).this$0.mMenuViewModel;
        MutableLiveData mutableLiveData = menuViewModel.mPositionData;
        MenuPosition menuPosition2 = (MenuPosition) mutableLiveData.getValue();
        if (menuPosition2 == null) {
            menuPosition2 = menuViewModel.mLastMenuPosition;
        }
        Objects.checkIndex(0, 5);
        if (menuPosition2 == null) {
            menuPosition = MenuPosition.BOTTOM_RIGHT;
        } else {
            MenuPosition menuPosition3 = MenuPosition.BOTTOM_RIGHT;
            if (menuPosition3 == menuPosition2) {
                menuPosition = MenuPosition.BOTTOM_LEFT;
            } else if (MenuPosition.BOTTOM_LEFT == menuPosition2) {
                menuPosition = MenuPosition.TOP_LEFT;
            } else if (MenuPosition.TOP_LEFT == menuPosition2) {
                menuPosition = MenuPosition.TOP_RIGHT;
            } else {
                if (MenuPosition.TOP_RIGHT != menuPosition2) {
                    throw new RuntimeException(null, null);
                }
                menuPosition = menuPosition3;
            }
        }
        menuViewModel.mLastMenuPosition = menuPosition;
        mutableLiveData.setValue(menuPosition);
    }

    @VisibleForTesting
    public final ListPopupWindow createListPopupWindow(Context context) {
        return new ListPopupWindow(context);
    }

    public final void show(View view) {
        Context context = view.getContext();
        context.getClass();
        View view2 = null;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new MoreOptionsItem[]{new MoreOptionsItem(context.getString(R.string.more_options_edit), R.drawable.ic_edit, R.id.action_edit, null), new MoreOptionsItem(context.getString(R.string.more_options_move), R.drawable.ic_move, R.id.action_move, this.nextMovePositionHint), new MoreOptionsItem(context.getString(R.string.more_options_remove_all), R.drawable.ic_close, R.id.action_remove_all, null)});
        MoreOptionsPopup$createMoreOptionsAdapter$1 moreOptionsPopup$createMoreOptionsAdapter$1 = new MoreOptionsPopup$createMoreOptionsAdapter$1(context, R.layout.floating_menu_item, listListOf);
        ListPopupWindow listPopupWindowCreateListPopupWindow = createListPopupWindow(context);
        Context context2 = view.getContext();
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.accessibility_floating_menu_margin);
        FrameLayout frameLayout = new FrameLayout(context2);
        int count = moreOptionsPopup$createMoreOptionsAdapter$1.getCount();
        View view3 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < count) {
            int itemViewType = moreOptionsPopup$createMoreOptionsAdapter$1.getItemViewType(i);
            if (itemViewType != i3) {
                view3 = view2;
                i3 = itemViewType;
            }
            view3 = moreOptionsPopup$createMoreOptionsAdapter$1.getView(i, view3, frameLayout);
            view3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredWidth = view3.getMeasuredWidth();
            if (i2 < measuredWidth) {
                i2 = measuredWidth;
            }
            i++;
            view2 = null;
        }
        listPopupWindowCreateListPopupWindow.setAnchorView(view);
        listPopupWindowCreateListPopupWindow.setAdapter(moreOptionsPopup$createMoreOptionsAdapter$1);
        listPopupWindowCreateListPopupWindow.setWidth(i2 + dimensionPixelSize);
        listPopupWindowCreateListPopupWindow.setHeight(-2);
        listPopupWindowCreateListPopupWindow.setBackgroundDrawable(context2.getDrawable(R.drawable.floating_menu_background));
        listPopupWindowCreateListPopupWindow.setModal(true);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if ((view.getWidth() / 2) + iArr[0] > rect.centerX()) {
            listPopupWindowCreateListPopupWindow.setDropDownGravity(5);
        } else {
            listPopupWindowCreateListPopupWindow.setDropDownGravity(3);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$items = listListOf;
        anonymousClass1.$popup = listPopupWindowCreateListPopupWindow;
        VarHandle.storeStoreFence();
        listPopupWindowCreateListPopupWindow.setOnItemClickListener(anonymousClass1);
        listPopupWindowCreateListPopupWindow.show();
    }
}
