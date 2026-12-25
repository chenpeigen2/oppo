package com.android.systemui.accessibility.floatingmenu;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.Magnification;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.hearingaid.HearingDeviceStatusDrawableInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AccessibilityTargetAdapter extends RecyclerView.Adapter {
    static final int PAYLOAD_HEARING_STATUS_DRAWABLE = 1;
    public boolean mBadgeOnLeftSide;
    public int mBadgeWidthHeight;
    public Context mContext;
    public int mHearingDeviceStatus;
    public int mIconWidthHeight;
    public int mItemPadding;
    public Magnification mMagnification;
    public AccessibilityTargetAdapter$$ExternalSyntheticLambda0 mMagnificationEnabledListener;
    public MoreOptionsClickListener mMoreOptionsClickListener;
    public List mTargets;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface MoreOptionsClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public View mIconView;
        public View mLeftBadgeView;
        public View mRightBadgeView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mTargets.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 2;
        }
        return i == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        int intrinsicWidth;
        int i2;
        final AccessibilityTarget accessibilityTarget = (AccessibilityTarget) ((ArrayList) this.mTargets).get(i);
        Drawable icon = accessibilityTarget.getIcon();
        if ((accessibilityTarget instanceof MoreOptionsTarget) && (i2 = this.mIconWidthHeight) > (intrinsicWidth = icon.getIntrinsicWidth()) && intrinsicWidth > 0) {
            icon = new InsetDrawable(icon, (i2 - intrinsicWidth) / 2);
        }
        viewHolder.mIconView.setBackground(icon);
        viewHolder.mRightBadgeView.setBackground(null);
        viewHolder.mLeftBadgeView.setBackground(null);
        int i3 = this.mIconWidthHeight;
        ViewGroup.LayoutParams layoutParams = viewHolder.mIconView.getLayoutParams();
        if (layoutParams.width != i3) {
            layoutParams.width = i3;
            layoutParams.height = i3;
            viewHolder.mIconView.setLayoutParams(layoutParams);
        }
        int i4 = this.mItemPadding;
        getItemCount();
        viewHolder.itemView.setPaddingRelative(i4, i4, i4, i4);
        View view = viewHolder.itemView;
        AccessibilityTargetAdapter$$ExternalSyntheticLambda1 accessibilityTargetAdapter$$ExternalSyntheticLambda1 = new AccessibilityTargetAdapter$$ExternalSyntheticLambda1();
        accessibilityTargetAdapter$$ExternalSyntheticLambda1.f$0 = this;
        accessibilityTargetAdapter$$ExternalSyntheticLambda1.f$1 = accessibilityTarget;
        VarHandle.storeStoreFence();
        view.setOnClickListener(accessibilityTargetAdapter$$ExternalSyntheticLambda1);
        viewHolder.itemView.setContentDescription(accessibilityTarget.getLabel());
        if ("com.android.server.accessibility.MagnificationController".equals(accessibilityTarget.getId())) {
            viewHolder.itemView.setStateDescription(this.mContext.getString(((MagnificationImpl) this.mMagnification).isAnyMagnificationActivated(this.mContext.getDisplayId()) ? R.string.accessibility_system_action_on_screen_a11y_shortcut_chooser_label : R.string.accessibility_system_action_notifications_label));
        } else {
            viewHolder.itemView.setStateDescription(accessibilityTarget.getStateDescription());
        }
        ViewCompat.replaceAccessibilityAction(viewHolder.itemView, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, accessibilityTarget.getFragmentType() == 2 ? viewHolder.itemView.getResources().getString(com.android.systemui.R.string.accessibility_floating_button_action_double_tap_to_toggle) : null, null);
        ViewCompat.setAccessibilityDelegate(viewHolder.itemView, new AccessibilityDelegateCompat() { // from class: com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (accessibilityTarget instanceof MoreOptionsTarget) {
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                }
            }
        });
        String id = accessibilityTarget.getId();
        if (id == null || !AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_COMPONENT_NAME.equals(ComponentName.unflattenFromString(id))) {
            return;
        }
        updateHearingDeviceStatusDrawable(viewHolder, this.mHearingDeviceStatus);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, com.android.systemui.R.layout.accessibility_floating_menu_item, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(viewM);
        viewHolder.mIconView = viewM.findViewById(com.android.systemui.R.id.icon_view);
        viewHolder.mRightBadgeView = viewM.findViewById(com.android.systemui.R.id.right_badge_view);
        viewHolder.mLeftBadgeView = viewM.findViewById(com.android.systemui.R.id.left_badge_view);
        VarHandle.storeStoreFence();
        return viewHolder;
    }

    public void setBadgeOnLeftSide(boolean z) {
        this.mBadgeOnLeftSide = z;
    }

    public void setBadgeWidthHeight(int i) {
        this.mBadgeWidthHeight = i;
    }

    public void setIconWidthHeight(int i) {
        this.mIconWidthHeight = i;
    }

    public void setItemPadding(int i) {
        this.mItemPadding = i;
    }

    public void setMoreOptionsClickListener(MoreOptionsClickListener moreOptionsClickListener) {
        this.mMoreOptionsClickListener = moreOptionsClickListener;
    }

    public final void updateHearingDeviceStatusDrawable(ViewHolder viewHolder, int i) {
        Context context = viewHolder.itemView.getContext();
        HearingDeviceStatusDrawableInfo.StatusDrawableInfo statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_DEFAULT_INFO;
        if (i != -1) {
            if (i == 0) {
                statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_DISCONNECTED_INFO;
            } else if (i == 1) {
                statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_CONNECTED_INFO;
            } else if (i != 2 && i == 3) {
                statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_ACTIVE_INFO;
            }
        }
        int i2 = statusDrawableInfo.baseDrawableId;
        int i3 = statusDrawableInfo.stateDescriptionId;
        int i4 = statusDrawableInfo.indicatorDrawableId;
        viewHolder.mIconView.setBackground(context.getDrawable(i2));
        viewHolder.mRightBadgeView.setBackground(i4 != 0 ? context.getDrawable(i4) : null);
        viewHolder.mLeftBadgeView.setBackground(i4 != 0 ? context.getDrawable(i4) : null);
        viewHolder.itemView.setStateDescription(i3 != 0 ? context.getString(i3) : null);
        int i5 = this.mBadgeWidthHeight;
        ViewGroup.LayoutParams layoutParams = viewHolder.mRightBadgeView.getLayoutParams();
        if (layoutParams.width != i5) {
            layoutParams.width = i5;
            layoutParams.height = i5;
            ViewGroup.LayoutParams layoutParams2 = viewHolder.mLeftBadgeView.getLayoutParams();
            if (layoutParams2.width != i5) {
                layoutParams2.width = i5;
                layoutParams2.height = i5;
                viewHolder.mRightBadgeView.setLayoutParams(layoutParams);
                viewHolder.mLeftBadgeView.setLayoutParams(layoutParams2);
            }
        }
        boolean z = this.mBadgeOnLeftSide;
        View view = viewHolder.mRightBadgeView;
        if (z) {
            view.setVisibility(4);
            viewHolder.mLeftBadgeView.setVisibility(0);
        } else {
            view.setVisibility(0);
            viewHolder.mLeftBadgeView.setVisibility(4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder2, i);
            return;
        }
        AccessibilityTargetAdapter$$ExternalSyntheticLambda2 accessibilityTargetAdapter$$ExternalSyntheticLambda2 = new AccessibilityTargetAdapter$$ExternalSyntheticLambda2();
        accessibilityTargetAdapter$$ExternalSyntheticLambda2.f$0 = this;
        accessibilityTargetAdapter$$ExternalSyntheticLambda2.f$1 = viewHolder2;
        VarHandle.storeStoreFence();
        list.forEach(accessibilityTargetAdapter$$ExternalSyntheticLambda2);
    }
}
