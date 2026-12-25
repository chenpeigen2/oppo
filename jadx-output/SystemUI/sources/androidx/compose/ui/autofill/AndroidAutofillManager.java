package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.collection.MutableIntSet;
import androidx.compose.ui.focus.FocusListener;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.coreshims.ViewCompatShims;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsInfo;
import androidx.compose.ui.semantics.SemanticsListener;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.spatial.RectList;
import androidx.compose.ui.spatial.RectManager;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AndroidAutofillManager extends AutofillManager implements SemanticsListener, FocusListener {
    private MutableIntSet currentlyDisplayedIDs;
    private final String packageName;
    public boolean pendingAutofillCommit;
    private PlatformAutofillManager platformAutofillManager;
    private final RectManager rectManager;
    private Rect reusableRect = new Rect();
    private AutofillId rootAutofillId;
    private final SemanticsOwner semanticsOwner;
    private final View view;

    public AndroidAutofillManager(PlatformAutofillManager platformAutofillManager, SemanticsOwner semanticsOwner, View view, RectManager rectManager, String str) {
        this.platformAutofillManager = platformAutofillManager;
        this.semanticsOwner = semanticsOwner;
        this.view = view;
        this.rectManager = rectManager;
        this.packageName = str;
        view.setImportantForAutofill(1);
        AutofillId autofillId = (AutofillId) ViewCompatShims.getAutofillId(view).mWrappedObj;
        if (autofillId == null) {
            throw AndroidAutofill$$ExternalSyntheticOutline0.m("Required value was null.");
        }
        this.rootAutofillId = autofillId;
        this.currentlyDisplayedIDs = new MutableIntSet();
    }

    public final PlatformAutofillManager getPlatformAutofillManager() {
        return this.platformAutofillManager;
    }

    public final void onDetach$ui(SemanticsInfo semanticsInfo) {
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        if (this.currentlyDisplayedIDs.remove(layoutNode.getSemanticsId())) {
            this.platformAutofillManager.notifyViewVisibilityChanged(this.view, layoutNode.getSemanticsId(), false);
        }
    }

    public final void onEndApplyChanges$ui() {
        if (this.currentlyDisplayedIDs._size == 0 && this.pendingAutofillCommit) {
            ((PlatformAutofillManagerImpl) this.platformAutofillManager).commit();
            this.pendingAutofillCommit = false;
        }
        if (this.currentlyDisplayedIDs._size != 0) {
            this.pendingAutofillCommit = true;
        }
    }

    @Override // androidx.compose.ui.focus.FocusListener
    public void onFocusChanged(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2) {
        SemanticsInfo semanticsInfoRequireSemanticsInfo;
        LayoutNode layoutNode;
        SemanticsConfiguration semanticsConfiguration;
        SemanticsInfo semanticsInfoRequireSemanticsInfo2;
        LayoutNode layoutNode2;
        SemanticsConfiguration semanticsConfiguration2;
        if (focusTargetModifierNode != null && (semanticsInfoRequireSemanticsInfo2 = DelegatableNodeKt.requireSemanticsInfo(focusTargetModifierNode)) != null && (semanticsConfiguration2 = (layoutNode2 = (LayoutNode) semanticsInfoRequireSemanticsInfo2).getSemanticsConfiguration()) != null && AndroidAutofillManager_androidKt.access$isAutofillable(semanticsConfiguration2)) {
            this.platformAutofillManager.notifyViewExited(this.view, layoutNode2.getSemanticsId());
        }
        if (focusTargetModifierNode2 == null || (semanticsInfoRequireSemanticsInfo = DelegatableNodeKt.requireSemanticsInfo(focusTargetModifierNode2)) == null || (semanticsConfiguration = (layoutNode = (LayoutNode) semanticsInfoRequireSemanticsInfo).getSemanticsConfiguration()) == null || !AndroidAutofillManager_androidKt.access$isAutofillable(semanticsConfiguration)) {
            return;
        }
        int semanticsId = layoutNode.getSemanticsId();
        RectManager rectManager = this.rectManager;
        LayoutNode layoutNode3 = (LayoutNode) rectManager.layoutNodes.get(semanticsId);
        if (layoutNode3 == null || !RectManager.inRectList(layoutNode3)) {
            return;
        }
        RectList rects = rectManager.getRects();
        int iFindIndexInRectList = rectManager.findIndexInRectList(layoutNode3);
        long[] jArr = rects.items;
        long j = jArr[iFindIndexInRectList];
        long j2 = jArr[iFindIndexInRectList + 1];
        this.platformAutofillManager.notifyViewEntered(this.view, semanticsId, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }

    public final void onLayoutNodeDeactivated$ui(SemanticsInfo semanticsInfo) {
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        if (this.currentlyDisplayedIDs.remove(layoutNode.getSemanticsId())) {
            this.platformAutofillManager.notifyViewVisibilityChanged(this.view, layoutNode.getSemanticsId(), false);
        }
    }

    public final void onPostAttach$ui(SemanticsInfo semanticsInfo) {
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
        if (semanticsConfiguration == null || !semanticsConfiguration.getProps$ui().contains(SemanticsProperties.INSTANCE.getContentType())) {
            return;
        }
        this.currentlyDisplayedIDs.add(layoutNode.getSemanticsId());
        this.platformAutofillManager.notifyViewVisibilityChanged(this.view, layoutNode.getSemanticsId(), true);
    }

    public final void onPostLayoutNodeReused$ui(SemanticsInfo semanticsInfo, int i) {
        if (this.currentlyDisplayedIDs.remove(i)) {
            this.platformAutofillManager.notifyViewVisibilityChanged(this.view, i, false);
        }
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
        if (semanticsConfiguration == null || !semanticsConfiguration.getProps$ui().contains(SemanticsProperties.INSTANCE.getContentType())) {
            return;
        }
        this.currentlyDisplayedIDs.add(layoutNode.getSemanticsId());
        this.platformAutofillManager.notifyViewVisibilityChanged(this.view, layoutNode.getSemanticsId(), true);
    }

    @Override // androidx.compose.ui.semantics.SemanticsListener
    public void onSemanticsChanged(SemanticsInfo semanticsInfo, SemanticsConfiguration semanticsConfiguration) {
        AnnotatedString annotatedString;
        AnnotatedString annotatedString2;
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        SemanticsConfiguration semanticsConfiguration2 = layoutNode.getSemanticsConfiguration();
        int semanticsId = layoutNode.getSemanticsId();
        String text = (semanticsConfiguration == null || (annotatedString2 = (AnnotatedString) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.INSTANCE.getInputText())) == null) ? null : annotatedString2.getText();
        String text2 = (semanticsConfiguration2 == null || (annotatedString = (AnnotatedString) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.INSTANCE.getInputText())) == null) ? null : annotatedString.getText();
        boolean z = false;
        if (text != text2) {
            if (text == null) {
                this.platformAutofillManager.notifyViewVisibilityChanged(this.view, semanticsId, true);
            } else if (text2 == null) {
                this.platformAutofillManager.notifyViewVisibilityChanged(this.view, semanticsId, false);
            } else if (Intrinsics.areEqual((ContentDataType) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.INSTANCE.getContentDataType()), ContentDataType.Companion.getText())) {
                this.platformAutofillManager.notifyValueChanged(this.view, semanticsId, AutofillApi26Helper.INSTANCE.getAutofillTextValue(text2));
            }
        }
        ToggleableState toggleableState = semanticsConfiguration != null ? (ToggleableState) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.INSTANCE.getToggleableState()) : null;
        ToggleableState toggleableState2 = semanticsConfiguration2 != null ? (ToggleableState) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.INSTANCE.getToggleableState()) : null;
        if (toggleableState != toggleableState2) {
            if (toggleableState == null) {
                this.platformAutofillManager.notifyViewVisibilityChanged(this.view, semanticsId, true);
            } else if (toggleableState2 == null) {
                this.platformAutofillManager.notifyViewVisibilityChanged(this.view, semanticsId, false);
            } else if (Intrinsics.areEqual((ContentDataType) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.INSTANCE.getContentDataType()), ContentDataType.Companion.getToggle())) {
                int iOrdinal = toggleableState2.ordinal();
                Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                if (bool != null) {
                    this.platformAutofillManager.notifyValueChanged(this.view, semanticsId, AutofillApi26Helper.INSTANCE.getAutofillToggleValue(bool.booleanValue()));
                }
            }
        }
        FillableData fillableData = semanticsConfiguration != null ? (FillableData) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.INSTANCE.getFillableData()) : null;
        FillableData fillableData2 = semanticsConfiguration2 != null ? (FillableData) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.INSTANCE.getFillableData()) : null;
        if (!Intrinsics.areEqual(fillableData, fillableData2)) {
            PlatformAutofillManager platformAutofillManager = this.platformAutofillManager;
            if (fillableData == null) {
                platformAutofillManager.notifyViewVisibilityChanged(this.view, semanticsId, true);
            } else {
                View view = this.view;
                if (fillableData2 == null) {
                    platformAutofillManager.notifyViewVisibilityChanged(view, semanticsId, false);
                } else {
                    platformAutofillManager.notifyValueChanged(view, semanticsId, ((AndroidFillableData) fillableData2).getAutofillValue$ui());
                }
            }
        }
        boolean z2 = semanticsConfiguration != null && semanticsConfiguration.getProps$ui().contains(SemanticsProperties.INSTANCE.getContentType());
        if (semanticsConfiguration2 != null && semanticsConfiguration2.getProps$ui().contains(SemanticsProperties.INSTANCE.getContentType())) {
            z = true;
        }
        if (z2 != z) {
            MutableIntSet mutableIntSet = this.currentlyDisplayedIDs;
            if (z) {
                mutableIntSet.add(semanticsId);
            } else {
                mutableIntSet.remove(semanticsId);
            }
        }
    }

    public final void performAutofill(SparseArray<AutofillValue> sparseArray) {
        SemanticsConfiguration semanticsConfiguration;
        Function1 function1;
        Function1 function12;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValue = sparseArray.get(iKeyAt);
            SemanticsInfo semanticsInfo = this.semanticsOwner.get$ui(iKeyAt);
            if (semanticsInfo != null && (semanticsConfiguration = ((LayoutNode) semanticsInfo).getSemanticsConfiguration()) != null) {
                SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, semanticsActions.getOnAutofillText());
                if (accessibilityAction != null && (function12 = (Function1) accessibilityAction.getAction()) != null) {
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, semanticsActions.getOnFillData());
                if (accessibilityAction2 != null && (function1 = (Function1) accessibilityAction2.getAction()) != null) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void populateViewStructure(android.view.ViewStructure r12) {
        /*
            r11 = this;
            androidx.compose.ui.autofill.AutofillApi26Helper r0 = androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE
            androidx.compose.ui.semantics.SemanticsOwner r1 = r11.semanticsOwner
            androidx.compose.ui.semantics.SemanticsInfo r1 = r1.getRootInfo$ui()
            android.view.autofill.AutofillId r2 = r11.rootAutofillId
            java.lang.String r3 = r11.packageName
            androidx.compose.ui.spatial.RectManager r4 = r11.rectManager
            androidx.compose.ui.autofill.PopulateViewStructure_androidKt.populate(r12, r1, r2, r3, r4)
            androidx.collection.MutableObjectList r12 = androidx.collection.ObjectListKt.mutableObjectListOf(r1, r12)
        L15:
            boolean r1 = r12.isNotEmpty()
            if (r1 == 0) goto Lc1
            int r1 = r12._size
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object r1 = r12.removeAt(r1)
            android.view.ViewStructure r1 = (android.view.ViewStructure) r1
            int r3 = r12._size
            int r3 = r3 - r2
            java.lang.Object r3 = r12.removeAt(r3)
            androidx.compose.ui.semantics.SemanticsInfo r3 = (androidx.compose.ui.semantics.SemanticsInfo) r3
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            java.util.List r3 = r3.getChildrenInfo()
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L3c:
            if (r5 >= r4) goto L15
            java.lang.Object r6 = r3.get(r5)
            androidx.compose.ui.semantics.SemanticsInfo r6 = (androidx.compose.ui.semantics.SemanticsInfo) r6
            r7 = r6
            androidx.compose.ui.node.LayoutNode r7 = (androidx.compose.ui.node.LayoutNode) r7
            boolean r7 = r7.isDeactivated
            if (r7 != 0) goto Lbd
            r7 = r6
            androidx.compose.ui.node.LayoutNode r7 = (androidx.compose.ui.node.LayoutNode) r7
            boolean r8 = r7.isAttached$1()
            if (r8 == 0) goto Lbd
            androidx.compose.ui.node.MeasurePassDelegate r8 = r7.getMeasurePassDelegate$ui()
            boolean r8 = r8.isPlaced
            if (r8 != 0) goto L5d
            goto Lbd
        L5d:
            androidx.compose.ui.semantics.SemanticsConfiguration r7 = r7.getSemanticsConfiguration()
            if (r7 == 0) goto Lb7
            androidx.collection.MutableScatterMap r8 = r7.getProps$ui()
            androidx.compose.ui.semantics.SemanticsActions r9 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r9.getOnAutofillText()
            boolean r8 = r8.contains(r10)
            if (r8 != 0) goto L9f
            androidx.collection.MutableScatterMap r8 = r7.getProps$ui()
            androidx.compose.ui.semantics.SemanticsPropertyKey r9 = r9.getOnFillData()
            boolean r8 = r8.contains(r9)
            if (r8 != 0) goto L9f
            androidx.collection.MutableScatterMap r8 = r7.getProps$ui()
            androidx.compose.ui.semantics.SemanticsProperties r9 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r9.getContentType()
            boolean r8 = r8.contains(r10)
            if (r8 != 0) goto L9f
            androidx.collection.MutableScatterMap r7 = r7.getProps$ui()
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r9.getContentDataType()
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto Lb7
        L9f:
            int r7 = r0.addChildCount(r1, r2)
            android.view.ViewStructure r7 = r0.newChild(r1, r7)
            android.view.autofill.AutofillId r8 = r11.rootAutofillId
            java.lang.String r9 = r11.packageName
            androidx.compose.ui.spatial.RectManager r10 = r11.rectManager
            androidx.compose.ui.autofill.PopulateViewStructure_androidKt.populate(r7, r6, r8, r9, r10)
            r12.add(r6)
            r12.add(r7)
            goto Lbd
        Lb7:
            r12.add(r6)
            r12.add(r1)
        Lbd:
            int r5 = r5 + 1
            goto L3c
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.autofill.AndroidAutofillManager.populateViewStructure(android.view.ViewStructure):void");
    }

    public final void requestAutofill$ui(SemanticsInfo semanticsInfo) {
        RectManager rectManager = this.rectManager;
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        LayoutNode layoutNode2 = (LayoutNode) rectManager.layoutNodes.get(layoutNode.getSemanticsId());
        if (layoutNode2 == null || !RectManager.inRectList(layoutNode2)) {
            return;
        }
        RectList rects = rectManager.getRects();
        int iFindIndexInRectList = rectManager.findIndexInRectList(layoutNode2);
        long[] jArr = rects.items;
        long j = jArr[iFindIndexInRectList];
        long j2 = jArr[iFindIndexInRectList + 1];
        this.reusableRect.set((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2);
        this.platformAutofillManager.requestAutofill(this.view, layoutNode.getSemanticsId(), this.reusableRect);
    }

    public final void setPlatformAutofillManager(PlatformAutofillManager platformAutofillManager) {
        this.platformAutofillManager = platformAutofillManager;
    }
}
