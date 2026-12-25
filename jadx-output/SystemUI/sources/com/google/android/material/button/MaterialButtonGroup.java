package com.google.android.material.button;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.widget.PopupMenu;
import com.android.systemui.R;
import com.google.android.material.R$styleable;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.StateListCornerSize;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import com.google.android.material.shape.StateListSizeChange;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class MaterialButtonGroup extends LinearLayout {
    public static final Object OVERFLOW_BUTTON_TAG = new Object();
    public final boolean buttonOverflowInitialized;
    public StateListSizeChange buttonSizeChange;
    public final Map buttonToMenuItemMapping;
    public Integer[] childOrder;
    public final MaterialButtonGroup$$ExternalSyntheticLambda0 childOrderComparator;
    public boolean childShapesDirty;
    public StateListShapeAppearanceModel groupStateListShapeAppearance;
    public StateListCornerSize innerCornerSize;
    public final List originalChildShapeAppearanceModels;
    public final List originalChildStateListShapeAppearanceModels;
    public final MaterialButton overflowButton;
    public final List overflowButtonsList;
    public final int overflowMenuItemIconPadding;
    public int overflowMode;
    public final PopupMenu popupMenu;
    public final Map popupMenuItemToButtonMapping;
    public final PressedStateTracker pressedStateTracker;
    public int spacing;
    public final List tempOverflowButtonsList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PressedStateTracker implements MaterialButton.OnPressedChangeListener {
        public /* synthetic */ MaterialButtonGroup this$0;
    }

    public MaterialButtonGroup(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        StateListCornerSize stateListCornerSizeCreate;
        XmlResourceParser xml;
        int next;
        int next2;
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, R.style.Widget_Material3_MaterialButtonGroup), attributeSet, i);
        this.overflowMode = 0;
        this.originalChildShapeAppearanceModels = new ArrayList();
        this.originalChildStateListShapeAppearanceModels = new ArrayList();
        PressedStateTracker pressedStateTracker = new PressedStateTracker();
        pressedStateTracker.this$0 = this;
        VarHandle.storeStoreFence();
        this.pressedStateTracker = pressedStateTracker;
        MaterialButtonGroup$$ExternalSyntheticLambda0 materialButtonGroup$$ExternalSyntheticLambda0 = new MaterialButtonGroup$$ExternalSyntheticLambda0();
        materialButtonGroup$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.childOrderComparator = materialButtonGroup$$ExternalSyntheticLambda0;
        this.childShapesDirty = true;
        this.popupMenuItemToButtonMapping = new HashMap();
        this.buttonToMenuItemMapping = new HashMap();
        this.tempOverflowButtonsList = new ArrayList();
        this.overflowButtonsList = new ArrayList();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialButtonGroup, i, R.style.Widget_Material3_MaterialButtonGroup, new int[0]);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            StateListSizeChange stateListSizeChange = null;
            if (resourceId != 0 && context2.getResources().getResourceTypeName(resourceId).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId);
                    try {
                        StateListSizeChange stateListSizeChange2 = new StateListSizeChange();
                        stateListSizeChange2.stateSpecs = new int[10][];
                        stateListSizeChange2.sizeChanges = new StateListSizeChange.SizeChange[10];
                        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                        do {
                            next2 = xml.next();
                            if (next2 == 2) {
                                break;
                            }
                        } while (next2 != 1);
                        if (next2 != 2) {
                            throw new XmlPullParserException("No start tag found");
                        }
                        if (xml.getName().equals("selector")) {
                            stateListSizeChange2.loadSizeChangeFromItems(context2, xml, attributeSetAsAttributeSet, context2.getTheme());
                        }
                        xml.close();
                        stateListSizeChange = stateListSizeChange2;
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                }
            }
            this.buttonSizeChange = stateListSizeChange;
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            StateListShapeAppearanceModel stateListShapeAppearanceModelCreate = StateListShapeAppearanceModel.create(context2, typedArrayObtainStyledAttributes, 6);
            this.groupStateListShapeAppearance = stateListShapeAppearanceModelCreate;
            if (stateListShapeAppearanceModelCreate == null) {
                this.groupStateListShapeAppearance = new StateListShapeAppearanceModel.Builder(ShapeAppearanceModel.builder(typedArrayObtainStyledAttributes.getResourceId(6, 0), typedArrayObtainStyledAttributes.getResourceId(7, 0), context2).build()).build();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(0.0f);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 != 0 && context2.getResources().getResourceTypeName(resourceId2).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId2);
                    try {
                        StateListCornerSize stateListCornerSize = new StateListCornerSize();
                        AttributeSet attributeSetAsAttributeSet2 = Xml.asAttributeSet(xml);
                        do {
                            next = xml.next();
                            if (next == 2) {
                                break;
                            }
                        } while (next != 1);
                        if (next != 2) {
                            throw new XmlPullParserException("No start tag found");
                        }
                        if (xml.getName().equals("selector")) {
                            stateListCornerSize.loadCornerSizesFromItems(context2, xml, attributeSetAsAttributeSet2, context2.getTheme());
                        }
                        xml.close();
                        stateListCornerSizeCreate = stateListCornerSize;
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused2) {
                    stateListCornerSizeCreate = StateListCornerSize.create(absoluteCornerSize);
                }
            } else {
                stateListCornerSizeCreate = StateListCornerSize.create(ShapeAppearanceModel.getCornerSize(typedArrayObtainStyledAttributes, 3, absoluteCornerSize));
            }
            this.innerCornerSize = stateListCornerSizeCreate;
        }
        this.spacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        setOverflowMode(typedArrayObtainStyledAttributes.getInt(5, 0));
        this.overflowMenuItemIconPadding = getResources().getDimensionPixelOffset(R.dimen.m3_btn_group_overflow_item_icon_horizontal_padding);
        if (!(this instanceof MaterialButtonToggleGroup)) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(4);
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(context2).inflate(R.layout.m3_button_group_overflow_button, (ViewGroup) this, false);
            this.overflowButton = materialButton;
            materialButton.setTag(OVERFLOW_BUTTON_TAG);
            setOverflowButtonIcon(drawable);
            if (this.overflowButton.getContentDescription() == null) {
                this.overflowButton.setContentDescription(getResources().getString(R.string.mtrl_button_overflow_icon_content_description));
            }
            this.overflowButton.setVisibility(8);
            int i2 = MaterialAttributes.resolveTypedValueOrThrow(R.attr.materialButtonGroupPopupMenuStyle, this).data;
            Context context3 = getContext();
            MaterialButton materialButton2 = this.overflowButton;
            PopupMenu popupMenu = new PopupMenu();
            popupMenu.mContext = context3;
            popupMenu.mAnchor = materialButton2;
            MenuBuilder menuBuilder = new MenuBuilder(context3);
            popupMenu.mMenu = menuBuilder;
            PopupMenu.AnonymousClass1 anonymousClass1 = new PopupMenu.AnonymousClass1();
            VarHandle.storeStoreFence();
            menuBuilder.setCallback(anonymousClass1);
            MenuPopupHelper menuPopupHelper = new MenuPopupHelper(context3, menuBuilder, materialButton2, false, 0, i2);
            popupMenu.mPopup = menuPopupHelper;
            menuPopupHelper.setGravity(17);
            PopupMenu.AnonymousClass2 anonymousClass2 = new PopupMenu.AnonymousClass2();
            VarHandle.storeStoreFence();
            menuPopupHelper.setOnDismissListener(anonymousClass2);
            VarHandle.storeStoreFence();
            this.popupMenu = popupMenu;
            popupMenu.setForceShowIcon(true);
            MaterialButton materialButton3 = this.overflowButton;
            MaterialButtonGroup$$ExternalSyntheticLambda2 materialButtonGroup$$ExternalSyntheticLambda2 = new MaterialButtonGroup$$ExternalSyntheticLambda2();
            materialButtonGroup$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            materialButton3.setOnClickListener(materialButtonGroup$$ExternalSyntheticLambda2);
            addView(this.overflowButton);
            this.buttonOverflowInitialized = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LayoutParams layoutParams2 = new LayoutParams((LinearLayout.LayoutParams) layoutParams);
            layoutParams2.overflowIcon = null;
            layoutParams2.overflowText = null;
            return layoutParams2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams3 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams3.overflowIcon = null;
            layoutParams3.overflowText = null;
            return layoutParams3;
        }
        LayoutParams layoutParams4 = new LayoutParams(layoutParams);
        layoutParams4.overflowIcon = null;
        layoutParams4.overflowText = null;
        return layoutParams4;
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (isChildVisible$1(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (isChildVisible$1(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        recoverAllChildrenLayoutParams();
        this.childShapesDirty = true;
        int iIndexOfChild = indexOfChild(this.overflowButton);
        if (iIndexOfChild < 0 || i != -1) {
            super.addView(view, i, layoutParams);
        } else {
            super.addView(view, iIndexOfChild, layoutParams);
        }
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.pressedStateTracker);
        this.originalChildShapeAppearanceModels.add(materialButton.getShapeAppearanceModel());
        this.originalChildStateListShapeAppearanceModels.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    public final void adjustChildMarginsAndUpdateLayout() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            MaterialButton materialButton2 = (MaterialButton) getChildAt(i - 1);
            if (this.spacing <= 0) {
                iMin = Math.min(materialButton.getStrokeWidth(), materialButton2.getStrokeWidth());
                materialButton.setShouldDrawSurfaceColorStroke(true);
                materialButton2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButton.setShouldDrawSurfaceColorStroke(false);
                materialButton2.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(this.spacing - iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = this.spacing - iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : new LayoutParams(layoutParams3.width, layoutParams3.height);
        if (getOrientation() == 1) {
            layoutParams4.topMargin = 0;
            layoutParams4.bottomMargin = 0;
        } else {
            layoutParams4.setMarginEnd(0);
            layoutParams4.setMarginStart(0);
            layoutParams4.leftMargin = 0;
            layoutParams4.rightMargin = 0;
        }
    }

    public final void adjustChildSizeChange() {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        float fMax;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        if (firstVisibleChildIndex == -1 || this.buttonSizeChange == null || getChildCount() == 0) {
            return;
        }
        int iMin = Integer.MAX_VALUE;
        for (int i = firstVisibleChildIndex; i <= lastVisibleChildIndex; i++) {
            if (isChildVisible$1(i)) {
                if (isChildVisible$1(i) && this.buttonSizeChange != null) {
                    MaterialButton materialButton3 = (MaterialButton) getChildAt(i);
                    StateListSizeChange stateListSizeChange = this.buttonSizeChange;
                    int width = materialButton3.getWidth();
                    int i2 = -width;
                    for (int i3 = 0; i3 < stateListSizeChange.stateCount; i3++) {
                        StateListSizeChange.SizeChangeAmount sizeChangeAmount = stateListSizeChange.sizeChanges[i3].widthChange;
                        StateListSizeChange.SizeChangeType sizeChangeType = sizeChangeAmount.type;
                        float f = sizeChangeAmount.amount;
                        if (sizeChangeType == StateListSizeChange.SizeChangeType.PIXELS) {
                            fMax = Math.max(i2, f);
                        } else if (sizeChangeType == StateListSizeChange.SizeChangeType.PERCENT) {
                            fMax = Math.max(i2, width * f);
                        }
                        i2 = (int) fMax;
                    }
                    int iMax = Math.max(0, i2);
                    int i4 = i - 1;
                    while (true) {
                        materialButton = null;
                        if (i4 < 0) {
                            materialButton2 = null;
                            break;
                        } else {
                            if (isChildVisible$1(i4)) {
                                materialButton2 = (MaterialButton) getChildAt(i4);
                                break;
                            }
                            i4--;
                        }
                    }
                    int allowedWidthDecrease = materialButton2 == null ? 0 : materialButton2.getAllowedWidthDecrease();
                    int childCount = getChildCount();
                    int i5 = i + 1;
                    while (true) {
                        if (i5 >= childCount) {
                            break;
                        }
                        if (isChildVisible$1(i5)) {
                            materialButton = (MaterialButton) getChildAt(i5);
                            break;
                        }
                        i5++;
                    }
                    iMin = Math.min(iMax, allowedWidthDecrease + (materialButton != null ? materialButton.getAllowedWidthDecrease() : 0));
                }
                if (i != firstVisibleChildIndex && i != lastVisibleChildIndex) {
                    iMin /= 2;
                }
                iMin = Math.min(iMin, iMin);
            }
        }
        int i6 = firstVisibleChildIndex;
        while (i6 <= lastVisibleChildIndex) {
            if (isChildVisible$1(i6)) {
                ((MaterialButton) getChildAt(i6)).setSizeChange(this.buttonSizeChange);
                ((MaterialButton) getChildAt(i6)).setWidthChangeMax((i6 == firstVisibleChildIndex || i6 == lastVisibleChildIndex) ? iMin : iMin * 2);
            }
            i6++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.childOrderComparator);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put((MaterialButton) getChildAt(i), Integer.valueOf(i));
        }
        this.childOrder = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public StateListSizeChange getButtonSizeChange() {
        return this.buttonSizeChange;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.childOrder;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public CornerSize getInnerCornerSize() {
        return this.innerCornerSize.getDefaultCornerSize();
    }

    public StateListCornerSize getInnerCornerSizeStateList() {
        return this.innerCornerSize;
    }

    public Drawable getOverflowButtonIcon() {
        return this.overflowButton.getIcon();
    }

    public int getOverflowMode() {
        return this.overflowMode;
    }

    public ShapeAppearanceModel getShapeAppearance() {
        StateListShapeAppearanceModel stateListShapeAppearanceModel = this.groupStateListShapeAppearance;
        if (stateListShapeAppearanceModel == null) {
            return null;
        }
        return stateListShapeAppearanceModel.getDefaultShape();
    }

    public int getSpacing() {
        return this.spacing;
    }

    public StateListShapeAppearanceModel getStateListShapeAppearance() {
        return this.groupStateListShapeAppearance;
    }

    public final boolean isChildVisible$1(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    public final int measureAndGetChildButtonSize(boolean z, Button button, int i, int i2) {
        int i3;
        int i4;
        measureChild(button, i, i2);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        int measuredWidth = z ? button.getMeasuredWidth() : button.getMeasuredHeight();
        if (z) {
            i3 = layoutParams.leftMargin;
            i4 = layoutParams.rightMargin;
        } else {
            i3 = layoutParams.topMargin;
            i4 = layoutParams.bottomMargin;
        }
        int i5 = i3 + i4;
        if (measuredWidth == 0) {
            measuredWidth = z ? button.getMinimumWidth() : button.getMinimumHeight();
        }
        return measuredWidth + i5;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            recoverAllChildrenLayoutParams();
            adjustChildSizeChange();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonGroup.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.originalChildShapeAppearanceModels.remove(iIndexOfChild);
            this.originalChildStateListShapeAppearanceModels.remove(iIndexOfChild);
        }
        this.childShapesDirty = true;
        updateChildShapes();
        recoverAllChildrenLayoutParams();
        adjustChildMarginsAndUpdateLayout();
    }

    public final void recoverAllChildrenLayoutParams() {
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            LinearLayout.LayoutParams layoutParams = materialButton.originalLayoutParams;
            if (layoutParams != null) {
                materialButton.setLayoutParams(layoutParams);
                materialButton.originalLayoutParams = null;
                materialButton.originalWidth = -1.0f;
            }
        }
    }

    public void setButtonSizeChange(StateListSizeChange stateListSizeChange) {
        if (this.buttonSizeChange != stateListSizeChange) {
            this.buttonSizeChange = stateListSizeChange;
            adjustChildSizeChange();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setEnabled(z);
        }
    }

    public void setInnerCornerSize(CornerSize cornerSize) {
        this.innerCornerSize = StateListCornerSize.create(cornerSize);
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    public void setInnerCornerSizeStateList(StateListCornerSize stateListCornerSize) {
        this.innerCornerSize = stateListCornerSize;
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            this.childShapesDirty = true;
        }
        super.setOrientation(i);
    }

    public void setOverflowButtonIcon(Drawable drawable) {
        this.overflowButton.setIcon(drawable);
    }

    public void setOverflowButtonIconResource(int i) {
        this.overflowButton.setIconResource(i);
    }

    public void setOverflowMode(int i) {
        if (this.overflowMode != i) {
            this.overflowMode = i;
            requestLayout();
            invalidate();
        }
    }

    public void setShapeAppearance(ShapeAppearanceModel shapeAppearanceModel) {
        this.groupStateListShapeAppearance = new StateListShapeAppearanceModel.Builder(shapeAppearanceModel).build();
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    public void setSpacing(int i) {
        this.spacing = i;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(StateListShapeAppearanceModel stateListShapeAppearanceModel) {
        this.groupStateListShapeAppearance = stateListShapeAppearanceModel;
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    public void updateChildShapes() {
        boolean z;
        StateListShapeAppearanceModel.Builder builder;
        int i;
        if (!(this.innerCornerSize == null && this.groupStateListShapeAppearance == null) && this.childShapesDirty) {
            this.childShapesDirty = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i2 = 0;
            while (i2 < childCount) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i2);
                if (materialButton.getVisibility() != 8) {
                    boolean z2 = i2 == firstVisibleChildIndex;
                    boolean z3 = i2 == lastVisibleChildIndex;
                    StateListShapeAppearanceModel stateListShapeAppearanceModel = this.groupStateListShapeAppearance;
                    if (stateListShapeAppearanceModel == null || (!z2 && !z3)) {
                        stateListShapeAppearanceModel = (StateListShapeAppearanceModel) ((ArrayList) this.originalChildStateListShapeAppearanceModels).get(i2);
                    }
                    if (stateListShapeAppearanceModel == null) {
                        builder = new StateListShapeAppearanceModel.Builder((ShapeAppearanceModel) ((ArrayList) this.originalChildShapeAppearanceModels).get(i2));
                        z = true;
                    } else {
                        StateListShapeAppearanceModel.Builder builder2 = new StateListShapeAppearanceModel.Builder();
                        int i3 = stateListShapeAppearanceModel.stateCount;
                        builder2.stateCount = i3;
                        builder2.defaultShape = stateListShapeAppearanceModel.defaultShape;
                        int[][] iArr = stateListShapeAppearanceModel.stateSpecs;
                        int[][] iArr2 = new int[iArr.length][];
                        builder2.stateSpecs = iArr2;
                        ShapeAppearanceModel[] shapeAppearanceModelArr = stateListShapeAppearanceModel.shapeAppearanceModels;
                        z = true;
                        builder2.shapeAppearanceModels = new ShapeAppearanceModel[shapeAppearanceModelArr.length];
                        System.arraycopy(iArr, 0, iArr2, 0, i3);
                        System.arraycopy(shapeAppearanceModelArr, 0, builder2.shapeAppearanceModels, 0, builder2.stateCount);
                        builder2.topLeftCornerSizeOverride = stateListShapeAppearanceModel.topLeftCornerSizeOverride;
                        builder2.topRightCornerSizeOverride = stateListShapeAppearanceModel.topRightCornerSizeOverride;
                        builder2.bottomLeftCornerSizeOverride = stateListShapeAppearanceModel.bottomLeftCornerSizeOverride;
                        builder2.bottomRightCornerSizeOverride = stateListShapeAppearanceModel.bottomRightCornerSizeOverride;
                        builder = builder2;
                    }
                    boolean z4 = getOrientation() == 0 ? z : false;
                    boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
                    if (z4) {
                        i = z2 ? 5 : 0;
                        if (z3) {
                            i |= 10;
                        }
                        if (zIsLayoutRtl) {
                            i = ((i & 10) >> 1) | ((i & 5) << 1);
                        }
                    } else {
                        i = z2 ? 3 : 0;
                        if (z3) {
                            i |= 12;
                        }
                    }
                    int i4 = ~i;
                    StateListCornerSize stateListCornerSize = this.innerCornerSize;
                    if ((i4 | 1) == i4) {
                        builder.topLeftCornerSizeOverride = stateListCornerSize;
                    }
                    if ((i4 | 2) == i4) {
                        builder.topRightCornerSizeOverride = stateListCornerSize;
                    }
                    if ((i4 | 4) == i4) {
                        builder.bottomLeftCornerSizeOverride = stateListCornerSize;
                    }
                    if ((i4 | 8) == i4) {
                        builder.bottomRightCornerSizeOverride = stateListCornerSize;
                    }
                    StateListShapeAppearanceModel stateListShapeAppearanceModelBuild = builder.build();
                    if (stateListShapeAppearanceModelBuild.isStateful()) {
                        materialButton.setStateListShapeAppearanceModel(stateListShapeAppearanceModelBuild);
                    } else {
                        materialButton.setShapeAppearanceModel(stateListShapeAppearanceModelBuild.getDefaultShape());
                    }
                }
                i2++;
            }
        }
    }

    public final void updateOverflowMenuItemsState() {
        for (Map.Entry entry : ((HashMap) this.buttonToMenuItemMapping).entrySet()) {
            Button button = (Button) entry.getKey();
            MenuItem menuItem = (MenuItem) entry.getValue();
            if (entry.getKey() instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) button;
                menuItem.setCheckable(materialButton.isCheckable());
                menuItem.setChecked(materialButton.checked);
            }
            menuItem.setEnabled(button.isEnabled());
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LayoutParams extends LinearLayout.LayoutParams {
        public Drawable overflowIcon;
        public CharSequence overflowText;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.overflowIcon = null;
            this.overflowText = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialButtonGroup_Layout);
            this.overflowIcon = typedArrayObtainStyledAttributes.getDrawable(0);
            this.overflowText = typedArrayObtainStyledAttributes.getText(1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.overflowIcon = null;
            this.overflowText = null;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateLayoutParams(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateLayoutParams(layoutParams);
    }

    public MaterialButtonGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonGroupStyle);
    }

    public MaterialButtonGroup(Context context) {
        this(context, null);
    }
}
