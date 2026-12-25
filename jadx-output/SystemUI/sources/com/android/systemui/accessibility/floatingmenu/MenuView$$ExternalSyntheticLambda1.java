package com.android.systemui.accessibility.floatingmenu;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Trace;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DiffUtil;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.internal.util.Preconditions;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.MenuView;
import com.android.systemui.util.PluralMessageFormaterKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuView$$ExternalSyntheticLambda1 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuView f$0;

    public /* synthetic */ MenuView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        int i = this.$r8$classId;
        MenuView menuView = this.f$0;
        switch (i) {
            case 0:
                MenuFadeEffectInfo menuFadeEffectInfo = (MenuFadeEffectInfo) obj;
                MenuAnimationController menuAnimationController = menuView.mMenuAnimationController;
                boolean z2 = menuFadeEffectInfo.isFadeEffectEnabled;
                float opacity = menuFadeEffectInfo.getOpacity();
                menuAnimationController.mIsFadeEffectEnabled = z2;
                Handler handler = menuAnimationController.mHandler;
                handler.removeCallbacksAndMessages(null);
                menuAnimationController.mFadeOutAnimator.cancel();
                menuAnimationController.mFadeOutAnimator.setFloatValues(1.0f, opacity);
                MenuAnimationController$$ExternalSyntheticLambda3 menuAnimationController$$ExternalSyntheticLambda3 = new MenuAnimationController$$ExternalSyntheticLambda3();
                menuAnimationController$$ExternalSyntheticLambda3.f$0 = menuAnimationController;
                menuAnimationController$$ExternalSyntheticLambda3.f$1 = opacity;
                VarHandle.storeStoreFence();
                handler.post(menuAnimationController$$ExternalSyntheticLambda3);
                break;
            case 1:
                menuView.mIsMoveToTucked = ((Boolean) obj).booleanValue();
                menuView.onPositionChanged(false);
                break;
            case 2:
                menuView.mMenuViewAppearance.setPercentagePosition((Position) obj);
                menuView.onPositionChanged(false);
                menuView.mAdapter.setBadgeOnLeftSide(!menuView.mMenuViewAppearance.isMenuOnLeftSide());
                menuView.mAdapter.notifyDataSetChanged();
                break;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                menuView.mMenuAnimationController.fadeInNowIfEnabled();
                menuView.mMenuViewAppearance.setSizeType(iIntValue);
                menuView.mAdapter.setItemPadding(menuView.mMenuViewAppearance.getMenuPadding());
                menuView.mAdapter.setIconWidthHeight(menuView.mMenuViewAppearance.getMenuIconSize());
                menuView.mAdapter.setBadgeWidthHeight(menuView.mMenuViewAppearance.getBadgeIconSize());
                menuView.mAdapter.notifyDataSetChanged();
                menuView.onSizeChanged();
                menuView.onEdgeChanged();
                menuView.onPositionChanged(false);
                menuView.mMenuAnimationController.fadeOutIfEnabled();
                break;
            case 4:
                List list = (List) obj;
                menuView.mMenuAnimationController.fadeInNowIfEnabled();
                Trace.traceBegin(8L, "MenuView#onTargetFeaturesChanged");
                List listUnmodifiableList = Collections.unmodifiableList(menuView.mTargetFeatures.stream().toList());
                menuView.mTargetFeatures.clear();
                menuView.mTargetFeatures.addAll(list);
                menuView.mMenuViewAppearance.setTargetFeaturesSize(list.size());
                menuView.mTargetFeaturesView.setOverScrollMode(menuView.mMenuViewAppearance.getMenuScrollMode());
                MenuTargetsCallback menuTargetsCallback = new MenuTargetsCallback();
                ArrayList arrayList = new ArrayList();
                menuTargetsCallback.mOldTargets = arrayList;
                ArrayList arrayList2 = new ArrayList();
                menuTargetsCallback.mNewTargets = arrayList2;
                arrayList.addAll(listUnmodifiableList);
                arrayList2.addAll(list);
                VarHandle.storeStoreFence();
                DiffUtil.calculateDiff(menuTargetsCallback).dispatchUpdatesTo(menuView.mAdapter);
                menuView.onSizeChanged();
                menuView.onEdgeChanged();
                menuView.onPositionChanged(false);
                if (listUnmodifiableList.size() != list.size()) {
                    z = false;
                } else {
                    for (int i2 = 0; i2 < listUnmodifiableList.size(); i2++) {
                        if (((AccessibilityTarget) listUnmodifiableList.get(i2)).getUid() != ((AccessibilityTarget) list.get(i2)).getUid()) {
                            z = false;
                        }
                    }
                    z = true;
                }
                MenuView.OnTargetFeaturesChangeListener onTargetFeaturesChangeListener = menuView.mFeaturesChangeListener;
                if (onTargetFeaturesChangeListener != null && !z) {
                    MenuViewLayer menuViewLayer = ((MenuViewLayer$$ExternalSyntheticLambda10) onTargetFeaturesChangeListener).f$0;
                    if (list.size() >= 1) {
                        if (menuViewLayer.mMessageView.getVisibility() == 0) {
                            menuViewLayer.undo();
                        }
                        TextView textView = (TextView) menuViewLayer.mMessageView.getChildAt(0);
                        Preconditions.checkArgument(list.size() > 0, "The list should at least have one feature.");
                        int size = list.size();
                        Resources resources = menuViewLayer.getResources();
                        textView.setText(size == 1 ? resources.getString(R.string.accessibility_floating_button_undo_message_label_text, ((AccessibilityTarget) list.get(0)).getLabel()) : PluralMessageFormaterKt.icuMessageFormat(resources, R.string.accessibility_floating_button_undo_message_number_text, size));
                    }
                }
                menuView.mMenuAnimationController.fadeOutIfEnabled();
                Trace.traceEnd(8L);
                break;
            case 5:
                ((Integer) obj).getClass();
                MenuView.m5439$r8$lambda$GUIj9OveGEj5Em8JIyeQGgytE(menuView);
                break;
            default:
                ((Integer) obj).getClass();
                MenuView.$r8$lambda$I0zxf9TDdcGmEJvEDSfzXX0AjDA(menuView);
                break;
        }
    }
}
