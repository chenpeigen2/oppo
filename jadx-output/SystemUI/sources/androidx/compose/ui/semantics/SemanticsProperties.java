package androidx.compose.ui.semantics;

import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.autofill.ContentType;
import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.graphics.Shape;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SemanticsProperties {
    public static final SemanticsProperties INSTANCE = new SemanticsProperties();
    private static final SemanticsPropertyKey ContentDescription = new SemanticsPropertyKey("ContentDescription", true, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            List mutableList;
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }, null);
    private static final SemanticsPropertyKey StateDescription = new SemanticsPropertyKey("StateDescription", true);
    private static final SemanticsPropertyKey ProgressBarRangeInfo = new SemanticsPropertyKey("ProgressBarRangeInfo", true);
    private static final SemanticsPropertyKey PaneTitle = new SemanticsPropertyKey("PaneTitle", true, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }, null);
    private static final SemanticsPropertyKey SelectableGroup = new SemanticsPropertyKey("SelectableGroup", true);
    private static final SemanticsPropertyKey CollectionInfo = new SemanticsPropertyKey("CollectionInfo", true);
    private static final SemanticsPropertyKey CollectionItemInfo = new SemanticsPropertyKey("CollectionItemInfo", true);
    private static final SemanticsPropertyKey Heading = new SemanticsPropertyKey("Heading", true);
    private static final SemanticsPropertyKey TextEntryKey = new SemanticsPropertyKey("TextEntryKey", true);
    private static final SemanticsPropertyKey Disabled = new SemanticsPropertyKey("Disabled", true);
    private static final SemanticsPropertyKey LiveRegion = new SemanticsPropertyKey("LiveRegion", true);
    private static final SemanticsPropertyKey Focused = new SemanticsPropertyKey("Focused", true);
    private static final SemanticsPropertyKey IsContainer = new SemanticsPropertyKey("IsContainer", true);
    private static final SemanticsPropertyKey IsTraversalGroup = new SemanticsPropertyKey("IsTraversalGroup");
    private static final SemanticsPropertyKey IsSensitiveData = new SemanticsPropertyKey("IsSensitiveData");
    private static final SemanticsPropertyKey InvisibleToUser = new SemanticsPropertyKey("InvisibleToUser", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (Unit) obj;
        }
    });
    private static final SemanticsPropertyKey HideFromAccessibility = new SemanticsPropertyKey("HideFromAccessibility", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$HideFromAccessibility$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (Unit) obj;
        }
    });
    private static final SemanticsPropertyKey ContentType = new SemanticsPropertyKey("ContentType", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentType$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (ContentType) obj;
        }
    });
    private static final SemanticsPropertyKey ContentDataType = new SemanticsPropertyKey("ContentDataType", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDataType$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (ContentDataType) obj;
        }
    });
    private static final SemanticsPropertyKey FillableData = new SemanticsPropertyKey("FillableData", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$FillableData$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (FillableData) obj;
        }
    });
    private static final SemanticsPropertyKey TraversalIndex = new SemanticsPropertyKey("TraversalIndex", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Float f = (Float) obj;
            ((Number) obj2).floatValue();
            return f;
        }
    });
    private static final SemanticsPropertyKey HorizontalScrollAxisRange = new SemanticsPropertyKey("HorizontalScrollAxisRange", true);
    private static final SemanticsPropertyKey VerticalScrollAxisRange = new SemanticsPropertyKey("VerticalScrollAxisRange", true);
    private static final SemanticsPropertyKey IsPopup = new SemanticsPropertyKey("IsPopup", true, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }, null);
    private static final SemanticsPropertyKey IsDialog = new SemanticsPropertyKey("IsDialog", true, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }, null);
    private static final SemanticsPropertyKey Role = new SemanticsPropertyKey("Role", true, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Role$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Role role = (Role) obj;
            int i = ((Role) obj2).value;
            return role;
        }
    }, null);
    private static final SemanticsPropertyKey TestTag = new SemanticsPropertyKey("TestTag", false, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TestTag$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (String) obj;
        }
    }, null);
    private static final SemanticsPropertyKey LinkTestMarker = new SemanticsPropertyKey("LinkTestMarker", false, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$LinkTestMarker$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (Unit) obj;
        }
    }, null);
    private static final SemanticsPropertyKey Text = new SemanticsPropertyKey("Text", true, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Text$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            List mutableList;
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }, null);
    private static final SemanticsPropertyKey TextSubstitution = new SemanticsPropertyKey("TextSubstitution");
    private static final SemanticsPropertyKey IsShowingTextSubstitution = new SemanticsPropertyKey("IsShowingTextSubstitution");
    private static final SemanticsPropertyKey InputText = new SemanticsPropertyKey("InputText", true);
    private static final SemanticsPropertyKey EditableText = new SemanticsPropertyKey("EditableText", true);
    private static final SemanticsPropertyKey TextSelectionRange = new SemanticsPropertyKey("TextSelectionRange", true);
    private static final SemanticsPropertyKey TextCompositionRange = new SemanticsPropertyKey("TextCompositionRange", true);
    private static final SemanticsPropertyKey ImeAction = new SemanticsPropertyKey("ImeAction", true);
    private static final SemanticsPropertyKey Selected = new SemanticsPropertyKey("Selected", true);
    private static final SemanticsPropertyKey ToggleableState = new SemanticsPropertyKey("ToggleableState", true);
    private static final SemanticsPropertyKey InputTextSuggestionState = new SemanticsPropertyKey("InputTextSuggestionState", true);
    private static final SemanticsPropertyKey Password = new SemanticsPropertyKey("Password", true);
    private static final SemanticsPropertyKey Error = new SemanticsPropertyKey("Error", true);
    private static final SemanticsPropertyKey IndexForKey = new SemanticsPropertyKey("IndexForKey");
    private static final SemanticsPropertyKey IsEditable = new SemanticsPropertyKey("IsEditable");
    private static final SemanticsPropertyKey MaxTextLength = new SemanticsPropertyKey("MaxTextLength");
    private static final SemanticsPropertyKey Shape = new SemanticsPropertyKey("Shape", false, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Shape$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return (Shape) obj;
        }
    }, null);

    @Deprecated
    public static /* synthetic */ void getInvisibleToUser$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getIsContainer$annotations() {
    }

    public final SemanticsPropertyKey getCollectionInfo() {
        return CollectionInfo;
    }

    public final SemanticsPropertyKey getCollectionItemInfo() {
        return CollectionItemInfo;
    }

    public final SemanticsPropertyKey getContentDataType() {
        return ContentDataType;
    }

    public final SemanticsPropertyKey getContentDescription() {
        return ContentDescription;
    }

    public final SemanticsPropertyKey getContentType() {
        return ContentType;
    }

    public final SemanticsPropertyKey getDisabled() {
        return Disabled;
    }

    public final SemanticsPropertyKey getEditableText() {
        return EditableText;
    }

    public final SemanticsPropertyKey getError() {
        return Error;
    }

    public final SemanticsPropertyKey getFillableData() {
        return FillableData;
    }

    public final SemanticsPropertyKey getFocused() {
        return Focused;
    }

    public final SemanticsPropertyKey getHeading() {
        return Heading;
    }

    public final SemanticsPropertyKey getHideFromAccessibility() {
        return HideFromAccessibility;
    }

    public final SemanticsPropertyKey getHorizontalScrollAxisRange() {
        return HorizontalScrollAxisRange;
    }

    public final SemanticsPropertyKey getImeAction() {
        return ImeAction;
    }

    public final SemanticsPropertyKey getIndexForKey() {
        return IndexForKey;
    }

    public final SemanticsPropertyKey getInputText() {
        return InputText;
    }

    public final SemanticsPropertyKey getInputTextSuggestionState() {
        return InputTextSuggestionState;
    }

    public final SemanticsPropertyKey getInvisibleToUser() {
        return InvisibleToUser;
    }

    public final SemanticsPropertyKey getIsContainer() {
        return IsContainer;
    }

    public final SemanticsPropertyKey getIsDialog() {
        return IsDialog;
    }

    public final SemanticsPropertyKey getIsEditable() {
        return IsEditable;
    }

    public final SemanticsPropertyKey getIsPopup() {
        return IsPopup;
    }

    public final SemanticsPropertyKey getIsSensitiveData() {
        return IsSensitiveData;
    }

    public final SemanticsPropertyKey getIsShowingTextSubstitution() {
        return IsShowingTextSubstitution;
    }

    public final SemanticsPropertyKey getIsTraversalGroup() {
        return IsTraversalGroup;
    }

    public final SemanticsPropertyKey getLinkTestMarker() {
        return LinkTestMarker;
    }

    public final SemanticsPropertyKey getLiveRegion() {
        return LiveRegion;
    }

    public final SemanticsPropertyKey getMaxTextLength() {
        return MaxTextLength;
    }

    public final SemanticsPropertyKey getPaneTitle() {
        return PaneTitle;
    }

    public final SemanticsPropertyKey getPassword() {
        return Password;
    }

    public final SemanticsPropertyKey getProgressBarRangeInfo() {
        return ProgressBarRangeInfo;
    }

    public final SemanticsPropertyKey getRole() {
        return Role;
    }

    public final SemanticsPropertyKey getSelectableGroup() {
        return SelectableGroup;
    }

    public final SemanticsPropertyKey getSelected() {
        return Selected;
    }

    public final SemanticsPropertyKey getShape() {
        return Shape;
    }

    public final SemanticsPropertyKey getStateDescription() {
        return StateDescription;
    }

    public final SemanticsPropertyKey getTestTag() {
        return TestTag;
    }

    public final SemanticsPropertyKey getText() {
        return Text;
    }

    public final SemanticsPropertyKey getTextCompositionRange() {
        return TextCompositionRange;
    }

    public final SemanticsPropertyKey getTextEntryKey() {
        return TextEntryKey;
    }

    public final SemanticsPropertyKey getTextSelectionRange() {
        return TextSelectionRange;
    }

    public final SemanticsPropertyKey getTextSubstitution() {
        return TextSubstitution;
    }

    public final SemanticsPropertyKey getToggleableState() {
        return ToggleableState;
    }

    public final SemanticsPropertyKey getTraversalIndex() {
        return TraversalIndex;
    }

    public final SemanticsPropertyKey getVerticalScrollAxisRange() {
        return VerticalScrollAxisRange;
    }
}
