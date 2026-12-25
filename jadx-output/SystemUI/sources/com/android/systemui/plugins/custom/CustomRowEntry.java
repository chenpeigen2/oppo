package com.android.systemui.plugins.custom;

import android.animation.Animator;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CustomRowEntry {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_ANIM_TYPE = "animType";
    public static final String KEY_CARD_SIZE = "cardSize";
    public static final String KEY_FROM_STATE = "fromState";
    public static final String KEY_TO_STATE = "toState";
    private final View customView;
    private final Bundle extras;
    private View immersiveBgView;
    private View immersiveCardView;
    private final boolean isColorCard;
    private final boolean isShowDeleteMenu;
    private final boolean isShowSettingMenu;
    private final String key;
    private boolean miniCardRemind;
    private View miniCardView;
    private int miniCardViewIndex;
    private final String packageName;
    private List<? extends CustomRowMenuData> popupMenuList;
    private String popupMenuTitle;
    private int primaryColor;
    private final String serviceId;
    private final int userId;

    public CustomRowEntry(String str, View view, List<? extends CustomRowMenuData> list, int i, String str2, String str3, boolean z, boolean z2, String str4, boolean z3) {
        this.key = str;
        this.customView = view;
        this.popupMenuList = list;
        this.userId = i;
        this.packageName = str2;
        this.serviceId = str3;
        this.isShowSettingMenu = z;
        this.isShowDeleteMenu = z2;
        this.popupMenuTitle = str4;
        this.isColorCard = z3;
        this.miniCardViewIndex = -1;
        this.extras = new Bundle();
    }

    public Animator getAnimator(Bundle bundle) {
        return null;
    }

    public Bundle getBundle(Bundle bundle) {
        return null;
    }

    public final View getCustomView() {
        return this.customView;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final View getImmersiveBgView() {
        return this.immersiveBgView;
    }

    public final View getImmersiveCardView() {
        return this.immersiveCardView;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getMiniCardRemind() {
        return this.miniCardRemind;
    }

    public final View getMiniCardView() {
        return this.miniCardView;
    }

    public final int getMiniCardViewIndex() {
        return this.miniCardViewIndex;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<CustomRowMenuData> getPopupMenuList() {
        return this.popupMenuList;
    }

    public final String getPopupMenuTitle() {
        return this.popupMenuTitle;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public List<Object> getSpringAnimations(Bundle bundle) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public SpringAnimWrapper getSpringAnimator(Bundle bundle) {
        return null;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final boolean isColorCard() {
        return this.isColorCard;
    }

    public final boolean isShowDeleteMenu() {
        return this.isShowDeleteMenu;
    }

    public final boolean isShowSettingMenu() {
        return this.isShowSettingMenu;
    }

    public final void setImmersiveBgView(View view) {
        this.immersiveBgView = view;
    }

    public final void setImmersiveCardView(View view) {
        this.immersiveCardView = view;
    }

    public final void setMiniCardRemind(boolean z) {
        this.miniCardRemind = z;
    }

    public final void setMiniCardView(View view) {
        this.miniCardView = view;
    }

    public final void setMiniCardViewIndex(int i) {
        this.miniCardViewIndex = i;
    }

    public final void setPopupMenuList(List<? extends CustomRowMenuData> list) {
        this.popupMenuList = list;
    }

    public final void setPopupMenuTitle(String str) {
        this.popupMenuTitle = str;
    }

    public final void setPrimaryColor(int i) {
        this.primaryColor = i;
    }

    public void updateBundle(Bundle bundle) {
    }

    public void updateContentRect(Rect rect) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ CustomRowEntry(String str, View view, List list, int i, String str2, String str3, boolean z, boolean z2, String str4, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, view, (i2 & 4) != 0 ? null : list, i, str2, str3, z, z2, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? false : z3);
    }
}
