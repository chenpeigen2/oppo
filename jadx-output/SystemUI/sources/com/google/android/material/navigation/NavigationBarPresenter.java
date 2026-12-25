package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.Xml;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.android.systemui.R;
import com.google.android.material.R$styleable;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NavigationBarPresenter implements MenuPresenter {
    public int id;
    public NavigationBarMenuView menuView;
    public boolean updateSuspended;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public ParcelableSparseArray badgeSavedStates;
        public int selectedItemId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.android.material.navigation.NavigationBarPresenter$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.selectedItemId = parcel.readInt();
                savedState.badgeSavedStates = (ParcelableSparseArray) parcel.readParcelable(SavedState.class.getClassLoader());
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.selectedItemId);
            parcel.writeParcelable(this.badgeSavedStates, 0);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.id;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final MenuView getMenuView(ViewGroup viewGroup) {
        return this.menuView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.menuView.initialize(menuBuilder);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int styleAttribute;
        int i;
        int iIntValue;
        int next;
        if (parcelable instanceof SavedState) {
            NavigationBarMenuView navigationBarMenuView = this.menuView;
            SavedState savedState = (SavedState) parcelable;
            int i2 = savedState.selectedItemId;
            int size = ((ArrayList) navigationBarMenuView.menu.items).size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                MenuItem itemAt = navigationBarMenuView.menu.getItemAt(i3);
                if (i2 == itemAt.getItemId()) {
                    navigationBarMenuView.selectedItemId = i2;
                    navigationBarMenuView.selectedItemPosition = i3;
                    navigationBarMenuView.setCheckedItem(itemAt);
                    break;
                }
                i3++;
            }
            Context context = this.menuView.getContext();
            ParcelableSparseArray parcelableSparseArray = savedState.badgeSavedStates;
            SparseArray sparseArray = new SparseArray(parcelableSparseArray.size());
            for (int i4 = 0; i4 < parcelableSparseArray.size(); i4++) {
                int iKeyAt = parcelableSparseArray.keyAt(i4);
                BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i4);
                AttributeSet attributeSetAsAttributeSet = null;
                if (state != null) {
                    BadgeDrawable badgeDrawable = new BadgeDrawable();
                    badgeDrawable.contextRef = new WeakReference(context);
                    ThemeEnforcement.checkMaterialTheme(context);
                    badgeDrawable.badgeBounds = new Rect();
                    TextDrawableHelper textDrawableHelper = new TextDrawableHelper(badgeDrawable);
                    badgeDrawable.textDrawableHelper = textDrawableHelper;
                    textDrawableHelper.getTextPaint().setTextAlign(Paint.Align.CENTER);
                    BadgeState badgeState = new BadgeState();
                    BadgeState.State state2 = new BadgeState.State();
                    state2.alpha = 255;
                    state2.number = -2;
                    state2.maxCharacterCount = -2;
                    state2.maxNumber = -2;
                    state2.isVisible = Boolean.TRUE;
                    badgeState.currentState = state2;
                    int i5 = state.badgeResId;
                    if (i5 != 0) {
                        try {
                            XmlResourceParser xml = context.getResources().getXml(i5);
                            do {
                                next = xml.next();
                                if (next == 2) {
                                    break;
                                }
                            } while (next != 1);
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found");
                            }
                            if (!TextUtils.equals(xml.getName(), "badge")) {
                                throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                            }
                            attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                            styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
                        } catch (IOException | XmlPullParserException e) {
                            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i5));
                            notFoundException.initCause(e);
                            throw notFoundException;
                        }
                    } else {
                        styleAttribute = 0;
                    }
                    if (styleAttribute == 0) {
                        styleAttribute = R.style.Widget_MaterialComponents_Badge;
                    }
                    TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSetAsAttributeSet, R$styleable.Badge, R.attr.badgeStyle, styleAttribute, new int[0]);
                    Resources resources = context.getResources();
                    badgeState.badgeRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
                    badgeState.horizontalInset = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
                    badgeState.horizontalInsetWithText = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
                    badgeState.badgeWithTextRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, -1);
                    badgeState.badgeWidth = typedArrayObtainStyledAttributes.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
                    badgeState.badgeWithTextWidth = typedArrayObtainStyledAttributes.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
                    badgeState.badgeHeight = typedArrayObtainStyledAttributes.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
                    badgeState.badgeWithTextHeight = typedArrayObtainStyledAttributes.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
                    badgeState.offsetAlignmentMode = typedArrayObtainStyledAttributes.getInt(25, 1);
                    badgeState.badgeFixedEdge = typedArrayObtainStyledAttributes.getInt(2, 0);
                    int i6 = state.alpha;
                    if (i6 == -2) {
                        i6 = 255;
                    }
                    state2.alpha = i6;
                    int i7 = state.number;
                    if (i7 != -2) {
                        state2.number = i7;
                    } else if (typedArrayObtainStyledAttributes.hasValue(24)) {
                        state2.number = typedArrayObtainStyledAttributes.getInt(24, 0);
                    } else {
                        state2.number = -1;
                    }
                    String str = state.text;
                    if (str != null) {
                        state2.text = str;
                    } else if (typedArrayObtainStyledAttributes.hasValue(8)) {
                        state2.text = typedArrayObtainStyledAttributes.getString(8);
                    }
                    state2.contentDescriptionForText = state.contentDescriptionForText;
                    CharSequence string = state.contentDescriptionNumberless;
                    if (string == null) {
                        string = context.getString(R.string.mtrl_badge_numberless_content_description);
                    }
                    state2.contentDescriptionNumberless = string;
                    int i8 = state.contentDescriptionQuantityStrings;
                    if (i8 == 0) {
                        i8 = R.plurals.mtrl_badge_content_description;
                    }
                    state2.contentDescriptionQuantityStrings = i8;
                    int i9 = state.contentDescriptionExceedsMaxBadgeNumberRes;
                    if (i9 == 0) {
                        i9 = R.string.mtrl_exceed_max_badge_number_content_description;
                    }
                    state2.contentDescriptionExceedsMaxBadgeNumberRes = i9;
                    Boolean bool = state.isVisible;
                    state2.isVisible = Boolean.valueOf(bool == null || bool.booleanValue());
                    int i10 = state.maxCharacterCount;
                    if (i10 == -2) {
                        i10 = typedArrayObtainStyledAttributes.getInt(22, -2);
                    }
                    state2.maxCharacterCount = i10;
                    int i11 = state.maxNumber;
                    if (i11 == -2) {
                        i11 = typedArrayObtainStyledAttributes.getInt(23, -2);
                    }
                    state2.maxNumber = i11;
                    Integer num = state.badgeShapeAppearanceResId;
                    state2.badgeShapeAppearanceResId = Integer.valueOf(num == null ? typedArrayObtainStyledAttributes.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
                    Integer num2 = state.badgeShapeAppearanceOverlayResId;
                    state2.badgeShapeAppearanceOverlayResId = Integer.valueOf(num2 == null ? typedArrayObtainStyledAttributes.getResourceId(7, 0) : num2.intValue());
                    Integer num3 = state.badgeWithTextShapeAppearanceResId;
                    state2.badgeWithTextShapeAppearanceResId = Integer.valueOf(num3 == null ? typedArrayObtainStyledAttributes.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
                    Integer num4 = state.badgeWithTextShapeAppearanceOverlayResId;
                    state2.badgeWithTextShapeAppearanceOverlayResId = Integer.valueOf(num4 == null ? typedArrayObtainStyledAttributes.getResourceId(17, 0) : num4.intValue());
                    Integer num5 = state.backgroundColor;
                    state2.backgroundColor = Integer.valueOf(num5 == null ? MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 1).getDefaultColor() : num5.intValue());
                    Integer num6 = state.badgeTextAppearanceResId;
                    state2.badgeTextAppearanceResId = Integer.valueOf(num6 == null ? typedArrayObtainStyledAttributes.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
                    Integer num7 = state.badgeTextColor;
                    if (num7 != null) {
                        state2.badgeTextColor = num7;
                    } else if (typedArrayObtainStyledAttributes.hasValue(10)) {
                        state2.badgeTextColor = Integer.valueOf(MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 10).getDefaultColor());
                    } else {
                        state2.badgeTextColor = Integer.valueOf(new TextAppearance(context, state2.badgeTextAppearanceResId.intValue()).getTextColor().getDefaultColor());
                    }
                    Integer num8 = state.badgeGravity;
                    state2.badgeGravity = Integer.valueOf(num8 == null ? typedArrayObtainStyledAttributes.getInt(3, 8388661) : num8.intValue());
                    Integer num9 = state.badgeHorizontalPadding;
                    state2.badgeHorizontalPadding = Integer.valueOf(num9 == null ? typedArrayObtainStyledAttributes.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
                    Integer num10 = state.badgeVerticalPadding;
                    state2.badgeVerticalPadding = Integer.valueOf(num10 == null ? typedArrayObtainStyledAttributes.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
                    Integer num11 = state.horizontalOffsetWithoutText;
                    if (num11 == null) {
                        i = 0;
                        iIntValue = typedArrayObtainStyledAttributes.getDimensionPixelOffset(19, 0);
                    } else {
                        i = 0;
                        iIntValue = num11.intValue();
                    }
                    state2.horizontalOffsetWithoutText = Integer.valueOf(iIntValue);
                    Integer num12 = state.verticalOffsetWithoutText;
                    state2.verticalOffsetWithoutText = Integer.valueOf(num12 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, i) : num12.intValue());
                    Integer num13 = state.horizontalOffsetWithText;
                    state2.horizontalOffsetWithText = Integer.valueOf(num13 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(20, state2.horizontalOffsetWithoutText.intValue()) : num13.intValue());
                    Integer num14 = state.verticalOffsetWithText;
                    state2.verticalOffsetWithText = Integer.valueOf(num14 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(27, state2.verticalOffsetWithoutText.intValue()) : num14.intValue());
                    Integer num15 = state.largeFontVerticalOffsetAdjustment;
                    state2.largeFontVerticalOffsetAdjustment = Integer.valueOf(num15 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(21, 0) : num15.intValue());
                    Integer num16 = state.additionalHorizontalOffset;
                    state2.additionalHorizontalOffset = Integer.valueOf(num16 == null ? 0 : num16.intValue());
                    Integer num17 = state.additionalVerticalOffset;
                    state2.additionalVerticalOffset = Integer.valueOf(num17 == null ? 0 : num17.intValue());
                    Boolean bool2 = state.autoAdjustToWithinGrandparentBounds;
                    state2.autoAdjustToWithinGrandparentBounds = Boolean.valueOf(bool2 == null ? typedArrayObtainStyledAttributes.getBoolean(0, false) : bool2.booleanValue());
                    typedArrayObtainStyledAttributes.recycle();
                    Locale locale = state.numberLocale;
                    if (locale == null) {
                        state2.numberLocale = Locale.getDefault(Locale.Category.FORMAT);
                    } else {
                        state2.numberLocale = locale;
                    }
                    badgeState.overridingState = state;
                    VarHandle.storeStoreFence();
                    badgeDrawable.state = badgeState;
                    MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.builder(badgeDrawable.hasBadgeContent() ? badgeState.getBadgeWithTextShapeAppearanceResId() : badgeState.getBadgeShapeAppearanceResId(), badgeDrawable.hasBadgeContent() ? badgeState.getBadgeWithTextShapeAppearanceOverlayResId() : badgeState.getBadgeShapeAppearanceOverlayResId(), context).build());
                    badgeDrawable.shapeDrawable = materialShapeDrawable;
                    badgeDrawable.onBadgeShapeAppearanceUpdated();
                    badgeDrawable.onBadgeTextAppearanceUpdated();
                    badgeDrawable.onMaxBadgeLengthUpdated();
                    badgeDrawable.textDrawableHelper.setTextSizeDirty(true);
                    badgeDrawable.onBadgeShapeAppearanceUpdated();
                    badgeDrawable.updateCenterAndBounds();
                    badgeDrawable.invalidateSelf();
                    badgeDrawable.textDrawableHelper.getTextPaint().setAlpha(badgeDrawable.getAlpha());
                    badgeDrawable.invalidateSelf();
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(badgeState.getBackgroundColor());
                    if (materialShapeDrawable.getFillColor() != colorStateListValueOf) {
                        materialShapeDrawable.setFillColor(colorStateListValueOf);
                        badgeDrawable.invalidateSelf();
                    }
                    badgeDrawable.onBadgeTextColorUpdated();
                    badgeDrawable.onBadgeGravityUpdated();
                    badgeDrawable.updateCenterAndBounds();
                    badgeDrawable.setVisible(badgeState.currentState.isVisible.booleanValue(), false);
                    VarHandle.storeStoreFence();
                    attributeSetAsAttributeSet = badgeDrawable;
                }
                sparseArray.put(iKeyAt, attributeSetAsAttributeSet);
            }
            NavigationBarMenuView navigationBarMenuView2 = this.menuView;
            navigationBarMenuView2.getClass();
            for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                int iKeyAt2 = sparseArray.keyAt(i12);
                if (navigationBarMenuView2.badgeDrawables.indexOfKey(iKeyAt2) < 0) {
                    navigationBarMenuView2.badgeDrawables.append(iKeyAt2, (BadgeDrawable) sparseArray.get(iKeyAt2));
                }
            }
            NavigationBarMenuItemView[] navigationBarMenuItemViewArr = navigationBarMenuView2.buttons;
            if (navigationBarMenuItemViewArr != null) {
                for (NavigationBarMenuItemView navigationBarMenuItemView : navigationBarMenuItemViewArr) {
                    if (navigationBarMenuItemView instanceof NavigationBarItemView) {
                        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) navigationBarMenuItemView;
                        BadgeDrawable badgeDrawable2 = (BadgeDrawable) navigationBarMenuView2.badgeDrawables.get(navigationBarItemView.getId());
                        if (badgeDrawable2 != null) {
                            navigationBarItemView.setBadge(badgeDrawable2);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.selectedItemId = this.menuView.getSelectedItemId();
        SparseArray<BadgeDrawable> badgeDrawables = this.menuView.getBadgeDrawables();
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int iKeyAt = badgeDrawables.keyAt(i);
            BadgeDrawable badgeDrawableValueAt = badgeDrawables.valueAt(i);
            parcelableSparseArray.put(iKeyAt, badgeDrawableValueAt != null ? badgeDrawableValueAt.getSavedState() : null);
        }
        savedState.badgeSavedStates = parcelableSparseArray;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(MenuPresenter.Callback callback) {
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setMenuView(NavigationBarMenuView navigationBarMenuView) {
        this.menuView = navigationBarMenuView;
    }

    public void setUpdateSuspended(boolean z) {
        this.updateSuspended = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z) {
        NavigationBarMenuBuilder navigationBarMenuBuilder;
        AutoTransition autoTransition;
        if (this.updateSuspended) {
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.menuView;
        if (z) {
            navigationBarMenuView.buildMenuView();
            return;
        }
        if (navigationBarMenuView.menu == null || navigationBarMenuView.buttons == null) {
            return;
        }
        navigationBarMenuView.presenter.setUpdateSuspended(true);
        navigationBarMenuView.menu.refreshItems();
        navigationBarMenuView.presenter.setUpdateSuspended(false);
        if (navigationBarMenuView.buttons != null && (navigationBarMenuBuilder = navigationBarMenuView.menu) != null && ((ArrayList) navigationBarMenuBuilder.items).size() == navigationBarMenuView.buttons.length) {
            for (int i = 0; i < navigationBarMenuView.buttons.length; i++) {
                if (!(navigationBarMenuView.menu.getItemAt(i) instanceof DividerMenuItem) || (navigationBarMenuView.buttons[i] instanceof NavigationBarDividerView)) {
                    boolean z2 = navigationBarMenuView.menu.getItemAt(i).hasSubMenu() && !(navigationBarMenuView.buttons[i] instanceof NavigationBarSubheaderView);
                    boolean z3 = (navigationBarMenuView.menu.getItemAt(i).hasSubMenu() || (navigationBarMenuView.buttons[i] instanceof NavigationBarItemView)) ? false : true;
                    if ((navigationBarMenuView.menu.getItemAt(i) instanceof DividerMenuItem) || (!z2 && !z3)) {
                    }
                }
            }
            int i2 = navigationBarMenuView.selectedItemId;
            int size = ((ArrayList) navigationBarMenuView.menu.items).size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItem itemAt = navigationBarMenuView.menu.getItemAt(i3);
                if (itemAt.isChecked()) {
                    navigationBarMenuView.setCheckedItem(itemAt);
                    navigationBarMenuView.selectedItemId = itemAt.getItemId();
                    navigationBarMenuView.selectedItemPosition = i3;
                }
            }
            if (i2 != navigationBarMenuView.selectedItemId && (autoTransition = navigationBarMenuView.set) != null) {
                TransitionManager.beginDelayedTransition(navigationBarMenuView, autoTransition);
            }
            int i4 = navigationBarMenuView.labelVisibilityMode;
            boolean z4 = i4 != -1 ? i4 == 0 : navigationBarMenuView.getCurrentVisibleContentItemCount() > 3;
            for (int i5 = 0; i5 < size; i5++) {
                navigationBarMenuView.presenter.setUpdateSuspended(true);
                navigationBarMenuView.buttons[i5].setExpanded(navigationBarMenuView.expanded);
                NavigationBarMenuItemView navigationBarMenuItemView = navigationBarMenuView.buttons[i5];
                if (navigationBarMenuItemView instanceof NavigationBarItemView) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) navigationBarMenuItemView;
                    navigationBarItemView.setLabelVisibilityMode(navigationBarMenuView.labelVisibilityMode);
                    navigationBarItemView.setItemIconGravity(navigationBarMenuView.itemIconGravity);
                    navigationBarItemView.setItemGravity(navigationBarMenuView.itemGravity);
                    navigationBarItemView.setShifting(z4);
                }
                if (navigationBarMenuView.menu.getItemAt(i5) instanceof MenuItemImpl) {
                    navigationBarMenuView.buttons[i5].initialize((MenuItemImpl) navigationBarMenuView.menu.getItemAt(i5), 0);
                }
                navigationBarMenuView.presenter.setUpdateSuspended(false);
            }
            return;
        }
        navigationBarMenuView.buildMenuView();
    }
}
