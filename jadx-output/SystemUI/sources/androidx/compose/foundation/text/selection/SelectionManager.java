package androidx.compose.foundation.text.selection;

import androidx.collection.LongIntMapKt;
import androidx.collection.LongObjectMap;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongIntMap;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.internal.InlineClassHelperKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGesturesModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequester;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionManager {
    private LayoutCoordinates containerLayoutCoordinates;
    private CoroutineScope coroutineScope;
    private final MutableState currentDragPosition$delegate;
    private final State derivedContentRect$delegate;
    private final MutableState dragBeginPosition$delegate;
    private final MutableState dragTotalDistance$delegate;
    private final MutableState draggingHandle$delegate;
    private final MutableState endHandlePosition$delegate;
    private FocusRequester focusRequester;
    private HapticFeedback hapticFeedBack;
    private final MutableState hasFocus$delegate;
    public boolean isLongPressOrClickSelection;
    private Function1 onCopyHandler;
    private Function1 onSelectionChange;
    private PlatformSelectionBehaviors platformSelectionBehaviors;
    private final MutableState positionChangeState$delegate;
    private Offset previousPosition;
    private SelectionLayout previousSelectionLayout;
    private final SelectionRegistrarImpl selectionRegistrar;
    public boolean shouldIgnoreCopyKeyEvent;
    public boolean showToolbar;
    private final MutableState startHandlePosition$delegate;
    private TextToolbar textToolbar;
    private ToolbarRequester toolbarRequester;
    private final MutableState _selection = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState _isInTouchMode = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.selection.SelectionManager$handleDragObserver$1, reason: invalid class name */
    public final class AnonymousClass1 implements TextDragObserver {
        public /* synthetic */ boolean $isStartHandle;
        public /* synthetic */ SelectionManager this$0;

        @Override // androidx.compose.foundation.text.TextDragObserver
        public final void onCancel() {
            SelectionManager selectionManager = this.this$0;
            selectionManager.setShowToolbar$foundation(true);
            selectionManager.setDraggingHandle(null);
            selectionManager.m986setCurrentDragPosition_kEHs6E(null);
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onDown-k-4lQ0M */
        public final void mo761onDownk4lQ0M() {
            Selection selection;
            LayoutCoordinates layoutCoordinates;
            boolean z = this.$isStartHandle;
            SelectionManager selectionManager = this.this$0;
            if ((z ? selectionManager.m996getStartHandlePosition_m7T9E() : selectionManager.m995getEndHandlePosition_m7T9E()) == null || (selection = selectionManager.getSelection()) == null) {
                return;
            }
            Selectable anchorSelectable$foundation = selectionManager.getAnchorSelectable$foundation(z ? selection.getStart() : selection.getEnd());
            if (anchorSelectable$foundation == null || (layoutCoordinates = anchorSelectable$foundation.getLayoutCoordinates()) == null) {
                return;
            }
            long jMo962getHandlePositiondBAh8RU = anchorSelectable$foundation.mo962getHandlePositiondBAh8RU(selection, z);
            if ((9223372034707292159L & jMo962getHandlePositiondBAh8RU) == 9205357640488583168L) {
                return;
            }
            selectionManager.m986setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(selectionManager.requireContainerCoordinates$foundation().mo3829localPositionOfR5De75A(layoutCoordinates, SelectionHandlesKt.m976getAdjustedCoordinatesk4lQ0M(jMo962getHandlePositiondBAh8RU))));
            selectionManager.setDraggingHandle(z ? Handle.SelectionStart : Handle.SelectionEnd);
            selectionManager.setShowToolbar$foundation(false);
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onDrag-k-4lQ0M */
        public final void mo762onDragk4lQ0M(long j) {
            SelectionManager selectionManager = this.this$0;
            if (selectionManager.getDraggingHandle() == null) {
                return;
            }
            selectionManager.m988setDragTotalDistancek4lQ0M(Offset.m2835plusMKHz9U(selectionManager.m994getDragTotalDistanceF1C5BW0$foundation(), j));
            long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(selectionManager.m993getDragBeginPositionF1C5BW0$foundation(), selectionManager.m994getDragTotalDistanceF1C5BW0$foundation());
            if (selectionManager.m998updateSelectionqNKwrvQ$foundation(Offset.m2828boximpl(jM2835plusMKHz9U), selectionManager.m993getDragBeginPositionF1C5BW0$foundation(), this.$isStartHandle, SelectionAdjustment.Companion.getCharacterWithWordAccelerate())) {
                selectionManager.m987setDragBeginPositionk4lQ0M(jM2835plusMKHz9U);
                selectionManager.m988setDragTotalDistancek4lQ0M(Offset.Companion.m2843getZeroF1C5BW0());
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onStart-3MmeM6k */
        public final void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
            boolean z = this.$isStartHandle;
            SelectionManager selectionManager = this.this$0;
            if (selectionManager.getDraggingHandle() == null) {
                return;
            }
            Selection selection = selectionManager.getSelection();
            selection.getClass();
            Object obj = selectionManager.selectionRegistrar.getSelectableMap$foundation().get((z ? selection.getStart() : selection.getEnd()).getSelectableId());
            if (obj == null) {
                InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("SelectionRegistrar should contain the current selection's selectableIds");
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
            Selectable selectable = (Selectable) obj;
            LayoutCoordinates layoutCoordinates = selectable.getLayoutCoordinates();
            if (layoutCoordinates == null) {
                InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Current selectable should have layout coordinates.");
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
            long jMo962getHandlePositiondBAh8RU = selectable.mo962getHandlePositiondBAh8RU(selection, z);
            if ((9223372034707292159L & jMo962getHandlePositiondBAh8RU) == 9205357640488583168L) {
                return;
            }
            selectionManager.m987setDragBeginPositionk4lQ0M(selectionManager.requireContainerCoordinates$foundation().mo3829localPositionOfR5De75A(layoutCoordinates, SelectionHandlesKt.m976getAdjustedCoordinatesk4lQ0M(jMo962getHandlePositiondBAh8RU)));
            selectionManager.m988setDragTotalDistancek4lQ0M(Offset.Companion.m2843getZeroF1C5BW0());
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public final void onStop() {
            SelectionManager selectionManager = this.this$0;
            selectionManager.setShowToolbar$foundation(true);
            selectionManager.setDraggingHandle(null);
            selectionManager.m986setCurrentDragPosition_kEHs6E(null);
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public final void onUp() {
            SelectionManager selectionManager = this.this$0;
            selectionManager.setShowToolbar$foundation(true);
            selectionManager.setDraggingHandle(null);
            selectionManager.m986setCurrentDragPosition_kEHs6E(null);
        }
    }

    /* renamed from: $r8$lambda$5f2BeCr-smvP3ZGhSZHlQnu7jEc, reason: not valid java name */
    public static Unit m980$r8$lambda$5f2BeCrsmvP3ZGhSZHlQnu7jEc(SelectionManager selectionManager, boolean z, LayoutCoordinates layoutCoordinates, Offset offset, SelectionAdjustment selectionAdjustment) {
        long jMo3828getSizeYbymL2g = layoutCoordinates.mo3828getSizeYbymL2g();
        Rect rect = new Rect(0.0f, 0.0f, (int) (jMo3828getSizeYbymL2g >> 32), (int) (jMo3828getSizeYbymL2g & 4294967295L));
        boolean zM1000containsInclusiveUv8p0NA = SelectionManagerKt.m1000containsInclusiveUv8p0NA(rect, offset.packedValue);
        long jM877coerceIn3MmeM6k = offset.packedValue;
        if (!zM1000containsInclusiveUv8p0NA) {
            jM877coerceIn3MmeM6k = TextLayoutStateKt.m877coerceIn3MmeM6k(jM877coerceIn3MmeM6k, rect);
        }
        long jM991convertToContainerCoordinatesR5De75A = selectionManager.m991convertToContainerCoordinatesR5De75A(layoutCoordinates, jM877coerceIn3MmeM6k);
        if ((9223372034707292159L & jM991convertToContainerCoordinatesR5De75A) != 9205357640488583168L) {
            selectionManager.setInTouchMode(z);
            selectionManager.previousSelectionLayout = null;
            selectionManager.m997updateSelectionjyLRC_s$foundation(jM991convertToContainerCoordinatesR5De75A, Offset.Companion.m2842getUnspecifiedF1C5BW0(), false, selectionAdjustment);
            FocusRequester.m2779requestFocus3ESFkO8$default(selectionManager.focusRequester);
            selectionManager.setShowToolbar$foundation(false);
            selectionManager.isLongPressOrClickSelection = true;
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$E_0HSgRgRDdl7OTVFmqFi0XwOAM(SelectionManager selectionManager, long j) {
        if (selectionManager.selectionRegistrar.getSubselections().containsKey(j)) {
            selectionManager.setPositionChangeState(Unit.INSTANCE);
            selectionManager.updateHandleOffsets();
            selectionManager.updateSelectionToolbar();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$FPk4fbwLO4YoFCte0tZdHKz59eM(SelectionManager selectionManager, long j) {
        if (selectionManager.selectionRegistrar.getSubselections().containsKey(j)) {
            selectionManager.onRelease();
            selectionManager.setSelection(null);
        }
        return Unit.INSTANCE;
    }

    public static Rect $r8$lambda$HfsDaoxQYROn8cgaTeCYnXFj2kc(SelectionManager selectionManager, LayoutCoordinates layoutCoordinates) {
        Rect derivedContentRect = selectionManager.getDerivedContentRect();
        if (derivedContentRect == null) {
            return null;
        }
        LayoutCoordinates layoutCoordinates2 = selectionManager.containerLayoutCoordinates;
        if (layoutCoordinates2 != null) {
            return TextContextMenuToolbarHandlerModifierKt.translateRootToDestination(derivedContentRect, layoutCoordinates2, layoutCoordinates);
        }
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public static Unit $r8$lambda$UAuHUUGChDaxd8XveM5GxC3ntM4(SelectionManager selectionManager, long j) {
        Selection.AnchorInfo end;
        Selection.AnchorInfo start;
        Selection selection = selectionManager.getSelection();
        if (selection != null && (start = selection.getStart()) != null && j == start.getSelectableId()) {
            selectionManager.m990setStartHandlePosition_kEHs6E(null);
        }
        Selection selection2 = selectionManager.getSelection();
        if (selection2 != null && (end = selection2.getEnd()) != null && j == end.getSelectableId()) {
            selectionManager.m989setEndHandlePosition_kEHs6E(null);
        }
        if (selectionManager.selectionRegistrar.getSubselections().containsKey(j)) {
            selectionManager.updateSelectionToolbar();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.compose.ui.text.TextRange] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, androidx.compose.ui.text.AnnotatedString] */
    /* renamed from: $r8$lambda$WWLHP3A8nr6wjF-ajrgdRrSF4-E, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m981$r8$lambda$WWLHP3A8nr6wjFajrgdRrSF4E(androidx.compose.foundation.text.selection.SelectionManager r14) {
        /*
            r0 = 1
            r14.setShowToolbar$foundation(r0)
            r1 = 0
            r14.setDraggingHandle(r1)
            r14.m986setCurrentDragPosition_kEHs6E(r1)
            boolean r2 = r14.isLongPressOrClickSelection
            r3 = 0
            if (r2 == 0) goto Lea
            boolean r2 = r14.isNonEmptySelection$foundation()
            if (r2 == 0) goto Lea
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            kotlin.jvm.internal.Ref$LongRef r8 = new kotlin.jvm.internal.Ref$LongRef
            r8.<init>()
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r2 = r14.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r4 = r14.requireContainerCoordinates$foundation()
            java.util.List r2 = r2.sort(r4)
            int r4 = r2.size()
            java.util.ListIterator r4 = r2.listIterator(r4)
        L37:
            boolean r5 = r4.hasPrevious()
            r9 = -1
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r4.previous()
            androidx.compose.foundation.text.selection.Selectable r5 = (androidx.compose.foundation.text.selection.Selectable) r5
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r10 = r14.selectionRegistrar
            androidx.collection.LongObjectMap r10 = r10.getSubselections()
            long r11 = r5.getSelectableId()
            java.lang.Object r5 = r10.get(r11)
            androidx.compose.foundation.text.selection.Selection r5 = (androidx.compose.foundation.text.selection.Selection) r5
            if (r5 == 0) goto L37
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r10 = r5.getStart()
            int r10 = r10.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getEnd()
            int r5 = r5.getOffset()
            if (r10 == r5) goto L37
            int r4 = r4.nextIndex()
            goto L6e
        L6d:
            r4 = r9
        L6e:
            if (r4 == r9) goto Lc2
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r9 = r3
        L78:
            if (r9 >= r5) goto Lc2
            java.lang.Object r10 = r2.get(r9)
            androidx.compose.foundation.text.selection.Selectable r10 = (androidx.compose.foundation.text.selection.Selectable) r10
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r11 = r14.selectionRegistrar
            androidx.collection.LongObjectMap r11 = r11.getSubselections()
            long r12 = r10.getSelectableId()
            java.lang.Object r11 = r11.get(r12)
            androidx.compose.foundation.text.selection.Selection r11 = (androidx.compose.foundation.text.selection.Selection) r11
            if (r11 == 0) goto Lbf
            androidx.compose.ui.text.AnnotatedString r2 = r10.getText()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r11.getStart()
            int r5 = r5.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r11 = r11.getEnd()
            int r11 = r11.getOffset()
            long r11 = androidx.compose.ui.text.TextRangeKt.TextRange(r5, r11)
            if (r9 < r4) goto Lad
            goto Lae
        Lad:
            r0 = r3
        Lae:
            long r4 = r10.getSelectableId()
            if (r0 == 0) goto Lc2
            r6.element = r2
            androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.m4211boximpl(r11)
            r7.element = r0
            r8.element = r4
            goto Lc2
        Lbf:
            int r9 = r9 + 1
            goto L78
        Lc2:
            T r0 = r6.element
            if (r0 == 0) goto Lea
            T r2 = r7.element
            if (r2 == 0) goto Lea
            long r4 = r8.element
            r9 = 0
            int r2 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r2 == 0) goto Lea
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto Lea
            kotlinx.coroutines.CoroutineScope r0 = r14.coroutineScope
            if (r0 == 0) goto Lea
            androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2 r4 = new androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2
            r9 = 0
            r5 = r14
            r4.<init>(r5, r6, r7, r8, r9)
            r14 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r1, r4, r14)
            goto Leb
        Lea:
            r5 = r14
        Leb:
            r5.isLongPressOrClickSelection = r3
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionManager.m981$r8$lambda$WWLHP3A8nr6wjFajrgdRrSF4E(androidx.compose.foundation.text.selection.SelectionManager):kotlin.Unit");
    }

    /* renamed from: $r8$lambda$a8wsMTgWHRSHwyUY5v51-TfiVMU, reason: not valid java name */
    public static Unit m982$r8$lambda$a8wsMTgWHRSHwyUY5v51TfiVMU(SelectionManager selectionManager, boolean z, long j) {
        Pair<Selection, LongObjectMap> pairSelectAllInSelectable$foundation = selectionManager.selectAllInSelectable$foundation(j, selectionManager.getSelection());
        Selection selection = (Selection) pairSelectAllInSelectable$foundation.component1();
        LongObjectMap longObjectMap = (LongObjectMap) pairSelectAllInSelectable$foundation.component2();
        if (!Intrinsics.areEqual(selection, selectionManager.getSelection())) {
            selectionManager.selectionRegistrar.setSubselections(longObjectMap);
            selectionManager.onSelectionChange.invoke(selection);
        }
        selectionManager.setInTouchMode(z);
        FocusRequester.m2779requestFocus3ESFkO8$default(selectionManager.focusRequester);
        selectionManager.setShowToolbar$foundation(false);
        return Unit.INSTANCE;
    }

    public SelectionManager(SelectionRegistrarImpl selectionRegistrarImpl) {
        this.selectionRegistrar = selectionRegistrarImpl;
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda1 = new SelectionManager$$ExternalSyntheticLambda1(6);
        selectionManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.onSelectionChange = selectionManager$$ExternalSyntheticLambda1;
        this.toolbarRequester = new ToolbarRequesterImpl();
        this.focusRequester = new FocusRequester();
        this.hasFocus$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        int i = 2;
        SelectionManager$$ExternalSyntheticLambda0 selectionManager$$ExternalSyntheticLambda0 = new SelectionManager$$ExternalSyntheticLambda0(i);
        selectionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.derivedContentRect$delegate = SnapshotStateKt.derivedStateOf(selectionManager$$ExternalSyntheticLambda0);
        this.positionChangeState$delegate = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
        Offset.Companion companion = Offset.Companion;
        this.dragBeginPosition$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.dragTotalDistance$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.startHandlePosition$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.endHandlePosition$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.draggingHandle$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.currentDragPosition$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda12 = new SelectionManager$$ExternalSyntheticLambda1(7);
        selectionManager$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setOnPositionChangeCallback$foundation(selectionManager$$ExternalSyntheticLambda12);
        SelectionManager$$ExternalSyntheticLambda8 selectionManager$$ExternalSyntheticLambda8 = new SelectionManager$$ExternalSyntheticLambda8();
        selectionManager$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setOnSelectionUpdateStartCallback$foundation(selectionManager$$ExternalSyntheticLambda8);
        SelectionManager$$ExternalSyntheticLambda9 selectionManager$$ExternalSyntheticLambda9 = new SelectionManager$$ExternalSyntheticLambda9();
        selectionManager$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setOnSelectionUpdateSelectAll$foundation(selectionManager$$ExternalSyntheticLambda9);
        SelectionManager$$ExternalSyntheticLambda10 selectionManager$$ExternalSyntheticLambda10 = new SelectionManager$$ExternalSyntheticLambda10();
        selectionManager$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setOnSelectionUpdateCallback$foundation(selectionManager$$ExternalSyntheticLambda10);
        int i2 = 1;
        SelectionManager$$ExternalSyntheticLambda0 selectionManager$$ExternalSyntheticLambda02 = new SelectionManager$$ExternalSyntheticLambda0(i2);
        selectionManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setOnSelectionUpdateEndCallback$foundation(selectionManager$$ExternalSyntheticLambda02);
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda13 = new SelectionManager$$ExternalSyntheticLambda1(i2);
        selectionManager$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setOnSelectableChangeCallback$foundation(selectionManager$$ExternalSyntheticLambda13);
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda14 = new SelectionManager$$ExternalSyntheticLambda1(i);
        selectionManager$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        selectionRegistrarImpl.setAfterSelectableUnsubscribe$foundation(selectionManager$$ExternalSyntheticLambda14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    public final Rect getContentRect() {
        LayoutCoordinates layoutCoordinates;
        getPositionChangeState();
        if (getSelection() != null && (layoutCoordinates = this.containerLayoutCoordinates) != null && layoutCoordinates.isAttached$1()) {
            List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
            ArrayList arrayList = new ArrayList(listSort.size());
            int size = listSort.size();
            for (int i = 0; i < size; i++) {
                Selectable selectable = listSort.get(i);
                Selection selection = (Selection) this.selectionRegistrar.getSubselections().get(selectable.getSelectableId());
                Pair pair = selection != null ? TuplesKt.to(selectable, selection) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            int size2 = arrayList.size();
            ArrayList arrayListListOf = arrayList;
            if (size2 != 0) {
                arrayListListOf = arrayList;
                if (size2 != 1) {
                    arrayListListOf = CollectionsKt__CollectionsKt.listOf(CollectionsKt___CollectionsKt.first((List) arrayList), CollectionsKt___CollectionsKt.last((List) arrayList));
                }
            }
            if (!arrayListListOf.isEmpty()) {
                Rect selectedRegionRect = SelectionManagerKt.getSelectedRegionRect(arrayListListOf, layoutCoordinates);
                if (!Intrinsics.areEqual(selectedRegionRect, SelectionManagerKt.invertedInfiniteRect)) {
                    Rect rectIntersect = SelectionManagerKt.visibleBounds(layoutCoordinates).intersect(selectedRegionRect);
                    if (rectIntersect.getRight() - rectIntersect.getLeft() >= 0.0f && rectIntersect.getBottom() - rectIntersect.getTop() >= 0.0f) {
                        Rect rectM2858translatek4lQ0M = rectIntersect.m2858translatek4lQ0M(LayoutCoordinatesKt.positionInRoot(layoutCoordinates));
                        return Rect.copy$default(rectM2858translatek4lQ0M, 0.0f, 0.0f, (SelectionHandlesKt.getHandleHeight() * 4.0f) + rectM2858translatek4lQ0M.getBottom(), 7);
                    }
                }
            }
        }
        return null;
    }

    private final Rect getDerivedContentRect() {
        return (Rect) this.derivedContentRect$delegate.getValue();
    }

    private final Unit getPositionChangeState() {
        this.positionChangeState$delegate.getValue();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getPreviousSelectionLayout$foundation$annotations() {
    }

    private final boolean getShouldShowMagnifier() {
        if (getDraggingHandle() == null || !isInTouchMode()) {
            return false;
        }
        Selection selection = getSelection();
        return !(selection == null ? true : Intrinsics.areEqual(selection.getStart(), selection.getEnd()));
    }

    public static /* synthetic */ void getToolbarRequester$foundation$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    public final void m986setCurrentDragPosition_kEHs6E(Offset offset) {
        this.currentDragPosition$delegate.setValue(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setDragBeginPosition-k-4lQ0M, reason: not valid java name */
    public final void m987setDragBeginPositionk4lQ0M(long j) {
        this.dragBeginPosition$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setDragTotalDistance-k-4lQ0M, reason: not valid java name */
    public final void m988setDragTotalDistancek4lQ0M(long j) {
        this.dragTotalDistance$delegate.setValue(Offset.m2828boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingHandle(Handle handle) {
        this.draggingHandle$delegate.setValue(handle);
    }

    /* renamed from: setEndHandlePosition-_kEHs6E, reason: not valid java name */
    private final void m989setEndHandlePosition_kEHs6E(Offset offset) {
        this.endHandlePosition$delegate.setValue(offset);
    }

    private final void setPositionChangeState(Unit unit) {
        this.positionChangeState$delegate.setValue(unit);
    }

    /* renamed from: setStartHandlePosition-_kEHs6E, reason: not valid java name */
    private final void m990setStartHandlePosition_kEHs6E(Offset offset) {
        this.startHandlePosition$delegate.setValue(offset);
    }

    /* renamed from: convertToContainerCoordinates-R5De75A, reason: not valid java name */
    public final long m991convertToContainerCoordinatesR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        LayoutCoordinates layoutCoordinates2 = this.containerLayoutCoordinates;
        return (layoutCoordinates2 == null || !layoutCoordinates2.isAttached$1()) ? Offset.Companion.m2842getUnspecifiedF1C5BW0() : requireContainerCoordinates$foundation().mo3829localPositionOfR5De75A(layoutCoordinates, j);
    }

    public final void copy$foundation() {
        Function1 function1;
        AnnotatedString selectedText$foundation = getSelectedText$foundation();
        if (selectedText$foundation != null) {
            if (selectedText$foundation.length() <= 0) {
                selectedText$foundation = null;
            }
            if (selectedText$foundation == null || (function1 = this.onCopyHandler) == null) {
                return;
            }
            function1.invoke(selectedText$foundation);
        }
    }

    public final void forEachSelectableWithSelection$foundation(Function4 function4) {
        int iNextIndex;
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        ListIterator<Selectable> listIterator = listSort.listIterator(listSort.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            Selection selection = (Selection) this.selectionRegistrar.getSubselections().get(listIterator.previous().getSelectableId());
            if (selection != null && selection.getStart().getOffset() != selection.getEnd().getOffset()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return;
        }
        int size = listSort.size();
        int i = 0;
        while (i < size) {
            Selectable selectable = listSort.get(i);
            Selection selection2 = (Selection) this.selectionRegistrar.getSubselections().get(selectable.getSelectableId());
            if (selection2 != null) {
                if (!((Boolean) function4.invoke(Long.valueOf(selectable.getSelectableId()), selectable.getText(), TextRange.m4211boximpl(TextRangeKt.TextRange(selection2.getStart().getOffset(), selection2.getEnd().getOffset())), Boolean.valueOf(i >= iNextIndex))).booleanValue()) {
                    return;
                }
            }
            i++;
        }
    }

    public final Selectable getAnchorSelectable$foundation(Selection.AnchorInfo anchorInfo) {
        return (Selectable) this.selectionRegistrar.getSelectableMap$foundation().get(anchorInfo.getSelectableId());
    }

    public final LayoutCoordinates getContainerLayoutCoordinates() {
        return this.containerLayoutCoordinates;
    }

    public final Modifier getContextMenuAreaModifier() {
        Modifier modifierShowTextContextMenuOnSecondaryClick = TextContextMenuGesturesModifierKt.showTextContextMenuOnSecondaryClick(Modifier.Companion, new SelectionManager$contextMenuAreaModifier$1(this, null));
        ToolbarRequester toolbarRequester = this.toolbarRequester;
        SelectionManager$contextMenuAreaModifier$2 selectionManager$contextMenuAreaModifier$2 = new SelectionManager$contextMenuAreaModifier$2(this, null);
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda1 = new SelectionManager$$ExternalSyntheticLambda1(5);
        selectionManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return TextContextMenuToolbarHandlerModifierKt.textContextMenuToolbarHandler(modifierShowTextContextMenuOnSecondaryClick, toolbarRequester, selectionManager$contextMenuAreaModifier$2, null, selectionManager$$ExternalSyntheticLambda1);
    }

    public final Pair<AnnotatedString, TextRange> getContextTextAndSelection$foundation() {
        int iNextIndex;
        int iM4218getMinimpl;
        int length;
        if (getSelection() == null || this.selectionRegistrar.getSelectables$foundation().isEmpty()) {
            return null;
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder();
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        ListIterator<Selectable> listIterator = listSort.listIterator(listSort.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            Selection selection = (Selection) this.selectionRegistrar.getSubselections().get(listIterator.previous().getSelectableId());
            if (selection != null && selection.getStart().getOffset() != selection.getEnd().getOffset()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = listSort.size();
            iM4218getMinimpl = -1;
            length = -1;
            int i = 0;
            while (i < size) {
                Selectable selectable = listSort.get(i);
                Selection selection2 = (Selection) this.selectionRegistrar.getSubselections().get(selectable.getSelectableId());
                if (selection2 != null) {
                    AnnotatedString text = selectable.getText();
                    long jTextRange = TextRangeKt.TextRange(selection2.getStart().getOffset(), selection2.getEnd().getOffset());
                    boolean z = i >= iNextIndex;
                    selectable.getSelectableId();
                    if (iM4218getMinimpl == -1) {
                        iM4218getMinimpl = TextRange.m4218getMinimpl(jTextRange);
                        builder.append(text, 0, TextRange.m4218getMinimpl(jTextRange));
                    }
                    builder.append(text, TextRange.m4218getMinimpl(jTextRange), TextRange.m4217getMaximpl(jTextRange));
                    if (z) {
                        length = builder.getLength();
                        builder.append(text, TextRange.m4217getMaximpl(jTextRange), text.getLength());
                    } else {
                        builder.append('\n');
                    }
                }
                i++;
            }
        } else {
            iM4218getMinimpl = -1;
            length = -1;
        }
        AnnotatedString annotatedString = builder.toAnnotatedString();
        if (iM4218getMinimpl == -1 || length == -1) {
            return null;
        }
        return new Pair<>(annotatedString, TextRange.m4211boximpl(TextRangeKt.TextRange(iM4218getMinimpl, length)));
    }

    public final CoroutineScope getCoroutineScope$foundation() {
        return this.coroutineScope;
    }

    /* renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final Offset m992getCurrentDragPosition_m7T9E() {
        return (Offset) this.currentDragPosition$delegate.getValue();
    }

    /* renamed from: getDragBeginPosition-F1C5BW0$foundation, reason: not valid java name */
    public final long m993getDragBeginPositionF1C5BW0$foundation() {
        return ((Offset) this.dragBeginPosition$delegate.getValue()).packedValue;
    }

    /* renamed from: getDragTotalDistance-F1C5BW0$foundation, reason: not valid java name */
    public final long m994getDragTotalDistanceF1C5BW0$foundation() {
        return ((Offset) this.dragTotalDistance$delegate.getValue()).packedValue;
    }

    public final Handle getDraggingHandle() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final float getEndHandleLineHeight() {
        Selectable anchorSelectable$foundation;
        Selection selection = getSelection();
        if (selection == null || (anchorSelectable$foundation = getAnchorSelectable$foundation(selection.getEnd())) == null) {
            return 0.0f;
        }
        return ((MultiWidgetSelectionDelegate) anchorSelectable$foundation).getLineHeight(selection.getEnd().getOffset());
    }

    /* renamed from: getEndHandlePosition-_m7T9-E, reason: not valid java name */
    public final Offset m995getEndHandlePosition_m7T9E() {
        return (Offset) this.endHandlePosition$delegate.getValue();
    }

    public final FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    public final HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public final boolean getHasFocus() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final Modifier getModifier() {
        Modifier modifierSelectionMagnifier = Modifier.Companion;
        int i = 0;
        SelectionManager$$ExternalSyntheticLambda0 selectionManager$$ExternalSyntheticLambda0 = new SelectionManager$$ExternalSyntheticLambda0(i);
        selectionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Unit unit = Unit.INSTANCE;
        SelectionManager$onClearSelectionRequested$1 selectionManager$onClearSelectionRequested$1 = new SelectionManager$onClearSelectionRequested$1();
        selectionManager$onClearSelectionRequested$1.this$0 = this;
        selectionManager$onClearSelectionRequested$1.$block = selectionManager$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSelectionMagnifier, unit, selectionManager$onClearSelectionRequested$1);
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda1 = new SelectionManager$$ExternalSyntheticLambda1(i);
        selectionManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(OnGloballyPositionedModifierKt.onGloballyPositioned(modifierPointerInput, selectionManager$$ExternalSyntheticLambda1), this.focusRequester);
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda12 = new SelectionManager$$ExternalSyntheticLambda1(3);
        selectionManager$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, selectionManager$$ExternalSyntheticLambda12), false, null, 3);
        SelectionManager$$ExternalSyntheticLambda1 selectionManager$$ExternalSyntheticLambda13 = new SelectionManager$$ExternalSyntheticLambda1(4);
        selectionManager$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        Modifier modifierUpdateSelectionTouchMode = SelectionGesturesKt.updateSelectionTouchMode(modifierFocusable$default, selectionManager$$ExternalSyntheticLambda13);
        SelectionManager$modifier$5 selectionManager$modifier$5 = new SelectionManager$modifier$5();
        selectionManager$modifier$5.this$0 = this;
        VarHandle.storeStoreFence();
        Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(modifierUpdateSelectionTouchMode, selectionManager$modifier$5);
        if (getShouldShowMagnifier()) {
            modifierSelectionMagnifier = SelectionManager_androidKt.selectionMagnifier(modifierSelectionMagnifier, this);
        }
        return SelectionManager_androidKt.addSelectionContainerTextContextMenuComponents(modifierOnKeyEvent.then(modifierSelectionMagnifier), this);
    }

    public final Function1 getOnCopyHandler() {
        return this.onCopyHandler;
    }

    public final Function1 getOnSelectionChange() {
        return this.onSelectionChange;
    }

    public final PlatformSelectionBehaviors getPlatformSelectionBehaviors$foundation() {
        return this.platformSelectionBehaviors;
    }

    public final SelectionLayout getPreviousSelectionLayout$foundation() {
        return this.previousSelectionLayout;
    }

    public final AnnotatedString getSelectedText$foundation() {
        int iNextIndex;
        if (getSelection() == null || this.selectionRegistrar.getSubselections()._size == 0) {
            return null;
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder();
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        ListIterator<Selectable> listIterator = listSort.listIterator(listSort.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            Selection selection = (Selection) this.selectionRegistrar.getSubselections().get(listIterator.previous().getSelectableId());
            if (selection != null && selection.getStart().getOffset() != selection.getEnd().getOffset()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = listSort.size();
            int i = 0;
            while (i < size) {
                Selectable selectable = listSort.get(i);
                Selection selection2 = (Selection) this.selectionRegistrar.getSubselections().get(selectable.getSelectableId());
                if (selection2 != null) {
                    AnnotatedString text = selectable.getText();
                    long jTextRange = TextRangeKt.TextRange(selection2.getStart().getOffset(), selection2.getEnd().getOffset());
                    boolean z = i >= iNextIndex;
                    selectable.getSelectableId();
                    builder.append(text, TextRange.m4218getMinimpl(jTextRange), TextRange.m4217getMaximpl(jTextRange));
                    if (!z) {
                        builder.append('\n');
                    }
                }
                i++;
            }
        }
        return builder.toAnnotatedString();
    }

    public final Selection getSelection() {
        return (Selection) this._selection.getValue();
    }

    public final boolean getShouldIgnoreCopyKeyEvent$foundation() {
        return this.shouldIgnoreCopyKeyEvent;
    }

    public final boolean getShowToolbar$foundation() {
        return this.showToolbar;
    }

    public final float getStartHandleLineHeight() {
        Selectable anchorSelectable$foundation;
        Selection selection = getSelection();
        if (selection == null || (anchorSelectable$foundation = getAnchorSelectable$foundation(selection.getStart())) == null) {
            return 0.0f;
        }
        return ((MultiWidgetSelectionDelegate) anchorSelectable$foundation).getLineHeight(selection.getStart().getOffset());
    }

    /* renamed from: getStartHandlePosition-_m7T9-E, reason: not valid java name */
    public final Offset m996getStartHandlePosition_m7T9E() {
        return (Offset) this.startHandlePosition$delegate.getValue();
    }

    public final TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    public final ToolbarRequester getToolbarRequester$foundation() {
        return this.toolbarRequester;
    }

    public final TextDragObserver handleDragObserver(boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$isStartHandle = z;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final boolean isEntireContainerSelected$foundation() {
        Selection selection;
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        if (listSort.isEmpty()) {
            return true;
        }
        int size = listSort.size();
        for (int i = 0; i < size; i++) {
            Selectable selectable = listSort.get(i);
            AnnotatedString text = selectable.getText();
            if (text.length() != 0 && ((selection = (Selection) this.selectionRegistrar.getSubselections().get(selectable.getSelectableId())) == null || Math.abs(selection.getStart().getOffset() - selection.getEnd().getOffset()) != text.getLength())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isInTouchMode() {
        return ((Boolean) this._isInTouchMode.getValue()).booleanValue();
    }

    public final boolean isNonEmptySelection$foundation() {
        Selection selection = getSelection();
        if (selection == null || Intrinsics.areEqual(selection.getStart(), selection.getEnd())) {
            return false;
        }
        if (selection.getStart().getSelectableId() == selection.getEnd().getSelectableId()) {
            return true;
        }
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        int size = listSort.size();
        for (int i = 0; i < size; i++) {
            Selection selection2 = (Selection) this.selectionRegistrar.getSubselections().get(listSort.get(i).getSelectableId());
            if (selection2 != null && selection2.getStart().getOffset() != selection2.getEnd().getOffset()) {
                return true;
            }
        }
        return false;
    }

    public final void onRelease() {
        HapticFeedback hapticFeedback;
        this.selectionRegistrar.setSubselections(LongObjectMapKt.emptyLongObjectMap());
        setShowToolbar$foundation(false);
        if (getSelection() != null) {
            this.onSelectionChange.invoke(null);
            if (!isInTouchMode() || (hapticFeedback = this.hapticFeedBack) == null) {
                return;
            }
            ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI());
        }
    }

    public final LayoutCoordinates requireContainerCoordinates$foundation() {
        LayoutCoordinates layoutCoordinates = this.containerLayoutCoordinates;
        if (layoutCoordinates == null) {
            throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null coordinates");
        }
        if (!layoutCoordinates.isAttached$1()) {
            InlineClassHelperKt.throwIllegalArgumentException("unattached coordinates");
        }
        return layoutCoordinates;
    }

    public final void selectAll$foundation() {
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        if (listSort.isEmpty()) {
            return;
        }
        MutableLongObjectMap mutableLongObjectMapMutableLongObjectMapOf = LongObjectMapKt.mutableLongObjectMapOf();
        int size = listSort.size();
        Selection selection = null;
        Selection selection2 = null;
        for (int i = 0; i < size; i++) {
            Selectable selectable = listSort.get(i);
            Selection selectAllSelection = selectable.getSelectAllSelection();
            if (selectAllSelection != null) {
                if (selection == null) {
                    selection = selectAllSelection;
                }
                mutableLongObjectMapMutableLongObjectMapOf.put(selectable.getSelectableId(), selectAllSelection);
                selection2 = selectAllSelection;
            }
        }
        if (mutableLongObjectMapMutableLongObjectMapOf._size == 0) {
            return;
        }
        if (selection != selection2) {
            selection.getClass();
            Selection.AnchorInfo start = selection.getStart();
            selection2.getClass();
            selection = new Selection(start, selection2.getEnd(), false);
        }
        this.selectionRegistrar.setSubselections(mutableLongObjectMapMutableLongObjectMapOf);
        this.onSelectionChange.invoke(selection);
        this.previousSelectionLayout = null;
    }

    public final Pair<Selection, LongObjectMap> selectAllInSelectable$foundation(long j, Selection selection) {
        HapticFeedback hapticFeedback;
        MutableLongObjectMap mutableLongObjectMapMutableLongObjectMapOf = LongObjectMapKt.mutableLongObjectMapOf();
        List<Selectable> listSort = this.selectionRegistrar.sort(requireContainerCoordinates$foundation());
        int size = listSort.size();
        Selection selectionMerge = null;
        for (int i = 0; i < size; i++) {
            Selectable selectable = listSort.get(i);
            Selection selectAllSelection = selectable.getSelectableId() == j ? selectable.getSelectAllSelection() : null;
            if (selectAllSelection != null) {
                mutableLongObjectMapMutableLongObjectMapOf.set(selectable.getSelectableId(), selectAllSelection);
            }
            selectionMerge = SelectionManagerKt.merge(selectionMerge, selectAllSelection);
        }
        if (isInTouchMode() && !Intrinsics.areEqual(selectionMerge, selection) && (hapticFeedback = this.hapticFeedBack) != null) {
            ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI());
        }
        return new Pair<>(selectionMerge, mutableLongObjectMapMutableLongObjectMapOf);
    }

    public final void setContainerLayoutCoordinates(LayoutCoordinates layoutCoordinates) {
        this.containerLayoutCoordinates = layoutCoordinates;
        if (!getHasFocus() || getSelection() == null) {
            return;
        }
        Offset offsetM2828boximpl = layoutCoordinates != null ? Offset.m2828boximpl(LayoutCoordinatesKt.positionInWindow(layoutCoordinates)) : null;
        if (Intrinsics.areEqual(this.previousPosition, offsetM2828boximpl)) {
            return;
        }
        this.previousPosition = offsetM2828boximpl;
        updateHandleOffsets();
        updateSelectionToolbar();
    }

    public final void setCoroutineScope$foundation(CoroutineScope coroutineScope) {
        this.coroutineScope = coroutineScope;
    }

    public final void setFocusRequester(FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    public final void setHapticFeedBack(HapticFeedback hapticFeedback) {
        this.hapticFeedBack = hapticFeedback;
    }

    public final void setHasFocus(boolean z) {
        this.hasFocus$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setInTouchMode(boolean z) {
        if (((Boolean) this._isInTouchMode.getValue()).booleanValue() != z) {
            this._isInTouchMode.setValue(Boolean.valueOf(z));
            updateSelectionToolbar();
        }
    }

    public final void setOnCopyHandler(Function1 function1) {
        this.onCopyHandler = function1;
    }

    public final void setOnSelectionChange(Function1 function1) {
        SelectionManager$$ExternalSyntheticLambda14 selectionManager$$ExternalSyntheticLambda14 = new SelectionManager$$ExternalSyntheticLambda14();
        selectionManager$$ExternalSyntheticLambda14.f$0 = this;
        selectionManager$$ExternalSyntheticLambda14.f$1 = function1;
        VarHandle.storeStoreFence();
        this.onSelectionChange = selectionManager$$ExternalSyntheticLambda14;
    }

    public final void setPlatformSelectionBehaviors$foundation(PlatformSelectionBehaviors platformSelectionBehaviors) {
        this.platformSelectionBehaviors = platformSelectionBehaviors;
    }

    public final void setPreviousSelectionLayout$foundation(SelectionLayout selectionLayout) {
        this.previousSelectionLayout = selectionLayout;
    }

    public final void setSelection(Selection selection) {
        this._selection.setValue(selection);
        if (selection != null) {
            updateHandleOffsets();
        }
    }

    public final void setShouldIgnoreCopyKeyEvent$foundation(boolean z) {
        this.shouldIgnoreCopyKeyEvent = z;
    }

    public final void setShowToolbar$foundation(boolean z) {
        this.showToolbar = z;
        updateSelectionToolbar();
    }

    public final void setTextToolbar(TextToolbar textToolbar) {
        this.textToolbar = textToolbar;
    }

    public final void setToolbarRequester$foundation(ToolbarRequester toolbarRequester) {
        this.toolbarRequester = toolbarRequester;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateHandleOffsets() {
        /*
            r17 = this;
            r0 = r17
            androidx.compose.foundation.text.selection.Selection r1 = r0.getSelection()
            androidx.compose.ui.layout.LayoutCoordinates r2 = r0.containerLayoutCoordinates
            r3 = 0
            if (r1 == 0) goto L16
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = r1.getStart()
            if (r4 == 0) goto L16
            androidx.compose.foundation.text.selection.Selectable r4 = r0.getAnchorSelectable$foundation(r4)
            goto L17
        L16:
            r4 = r3
        L17:
            if (r1 == 0) goto L24
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r1.getEnd()
            if (r5 == 0) goto L24
            androidx.compose.foundation.text.selection.Selectable r5 = r0.getAnchorSelectable$foundation(r5)
            goto L25
        L24:
            r5 = r3
        L25:
            if (r4 == 0) goto L2c
            androidx.compose.ui.layout.LayoutCoordinates r6 = r4.getLayoutCoordinates()
            goto L2d
        L2c:
            r6 = r3
        L2d:
            if (r5 == 0) goto L34
            androidx.compose.ui.layout.LayoutCoordinates r7 = r5.getLayoutCoordinates()
            goto L35
        L34:
            r7 = r3
        L35:
            if (r1 == 0) goto La7
            if (r2 == 0) goto La7
            boolean r8 = r2.isAttached$1()
            if (r8 == 0) goto La7
            if (r6 != 0) goto L44
            if (r7 != 0) goto L44
            goto La7
        L44:
            androidx.compose.ui.geometry.Rect r8 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r2)
            r9 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r11 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            if (r6 == 0) goto L79
            r13 = 1
            long r13 = r4.mo962getHandlePositiondBAh8RU(r1, r13)
            long r15 = r13 & r11
            int r4 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r4 != 0) goto L60
            goto L79
        L60:
            long r13 = r2.mo3829localPositionOfR5De75A(r6, r13)
            androidx.compose.ui.geometry.Offset r4 = androidx.compose.ui.geometry.Offset.m2828boximpl(r13)
            long r13 = r4.packedValue
            androidx.compose.foundation.text.Handle r6 = r0.getDraggingHandle()
            androidx.compose.foundation.text.Handle r15 = androidx.compose.foundation.text.Handle.SelectionStart
            if (r6 == r15) goto L7a
            boolean r6 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1000containsInclusiveUv8p0NA(r8, r13)
            if (r6 == 0) goto L79
            goto L7a
        L79:
            r4 = r3
        L7a:
            r0.m990setStartHandlePosition_kEHs6E(r4)
            if (r7 == 0) goto La3
            r4 = 0
            long r4 = r5.mo962getHandlePositiondBAh8RU(r1, r4)
            long r11 = r11 & r4
            int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r1 != 0) goto L8a
            goto La3
        L8a:
            long r1 = r2.mo3829localPositionOfR5De75A(r7, r4)
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m2828boximpl(r1)
            long r4 = r1.packedValue
            androidx.compose.foundation.text.Handle r2 = r0.getDraggingHandle()
            androidx.compose.foundation.text.Handle r6 = androidx.compose.foundation.text.Handle.SelectionEnd
            if (r2 == r6) goto La2
            boolean r2 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1000containsInclusiveUv8p0NA(r8, r4)
            if (r2 == 0) goto La3
        La2:
            r3 = r1
        La3:
            r0.m989setEndHandlePosition_kEHs6E(r3)
            return
        La7:
            r0.m990setStartHandlePosition_kEHs6E(r3)
            r0.m989setEndHandlePosition_kEHs6E(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionManager.updateHandleOffsets():void");
    }

    /* renamed from: updateSelection-jyLRC_s$foundation, reason: not valid java name */
    public final boolean m997updateSelectionjyLRC_s$foundation(long j, long j2, boolean z, SelectionAdjustment selectionAdjustment) {
        setDraggingHandle(z ? Handle.SelectionStart : Handle.SelectionEnd);
        m986setCurrentDragPosition_kEHs6E(Offset.m2828boximpl(j));
        LayoutCoordinates layoutCoordinatesRequireContainerCoordinates$foundation = requireContainerCoordinates$foundation();
        List<Selectable> listSort = this.selectionRegistrar.sort(layoutCoordinatesRequireContainerCoordinates$foundation);
        MutableLongIntMap mutableLongIntMapMutableLongIntMapOf = LongIntMapKt.mutableLongIntMapOf();
        List<Selectable> list = listSort;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mutableLongIntMapMutableLongIntMapOf.set(i, listSort.get(i).getSelectableId());
        }
        SelectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1 selectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1 = new SelectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1();
        selectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1.$idToIndexMap$inlined = mutableLongIntMapMutableLongIntMapOf;
        VarHandle.storeStoreFence();
        SelectionLayoutBuilder selectionLayoutBuilder = new SelectionLayoutBuilder(j, j2, layoutCoordinatesRequireContainerCoordinates$foundation, z, (9223372034707292159L & j2) == 9205357640488583168L ? null : getSelection(), selectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1);
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            listSort.get(i2).appendSelectableInfoToBuilder(selectionLayoutBuilder);
        }
        SelectionLayout selectionLayoutBuild = selectionLayoutBuilder.build();
        if (selectionLayoutBuild == null || !selectionLayoutBuild.shouldRecomputeSelection(this.previousSelectionLayout)) {
            return false;
        }
        Selection selectionAdjust = selectionAdjustment.adjust(selectionLayoutBuild);
        if (!Intrinsics.areEqual(selectionAdjust, getSelection())) {
            if (isInTouchMode()) {
                List<Selectable> selectables$foundation = this.selectionRegistrar.getSelectables$foundation();
                int size3 = selectables$foundation.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        break;
                    }
                    if (selectables$foundation.get(i3).getText().getLength() > 0) {
                        HapticFeedback hapticFeedback = this.hapticFeedBack;
                        if (hapticFeedback != null) {
                            ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3361getTextHandleMove5zf0vsI());
                        }
                    } else {
                        i3++;
                    }
                }
            }
            this.selectionRegistrar.setSubselections(selectionLayoutBuild.createSubSelections(selectionAdjust));
            this.onSelectionChange.invoke(selectionAdjust);
            this.isLongPressOrClickSelection = false;
        }
        this.previousSelectionLayout = selectionLayoutBuild;
        return true;
    }

    /* renamed from: updateSelection-qNKwrvQ$foundation, reason: not valid java name */
    public final boolean m998updateSelectionqNKwrvQ$foundation(Offset offset, long j, boolean z, SelectionAdjustment selectionAdjustment) {
        if (offset == null) {
            return false;
        }
        return m997updateSelectionjyLRC_s$foundation(offset.packedValue, j, z, selectionAdjustment);
    }

    public final void updateSelectionToolbar() {
        TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNodeRequireInitialized$foundation;
        if (getHasFocus()) {
            if (this.showToolbar && isInTouchMode()) {
                if (getDerivedContentRect() == null || (textContextMenuToolbarHandlerNodeRequireInitialized$foundation = ((ToolbarRequesterImpl) this.toolbarRequester).requireInitialized$foundation()) == null) {
                    return;
                }
                textContextMenuToolbarHandlerNodeRequireInitialized$foundation.show();
                return;
            }
            TextContextMenuToolbarHandlerNode toolbarHandlerNode$foundation = ((ToolbarRequesterImpl) this.toolbarRequester).getToolbarHandlerNode$foundation();
            if (toolbarHandlerNode$foundation != null) {
                toolbarHandlerNode$foundation.hide();
            }
        }
    }
}
